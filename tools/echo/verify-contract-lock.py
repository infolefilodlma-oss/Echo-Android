#!/usr/bin/env python3
"""Fail-closed contract gate: registry entries require real JUnit evidence."""
import argparse
import json
import sys
import tempfile
from pathlib import Path
import xml.etree.ElementTree as ET


def evaluate(registry_path: Path, results_dir: Path):
    data = json.loads(registry_path.read_text())
    obligations = data.get("obligations")
    if not isinstance(obligations, list) or not obligations:
        return False, ["obligations registry is missing or empty"]
    errors = []
    ids = set()
    testcases = []
    for report in results_dir.rglob("*.xml"):
        try:
            root = ET.parse(report).getroot()
        except ET.ParseError as exc:
            errors.append(f"invalid JUnit XML {report}: {exc}")
            continue
        for case in root.iter("testcase"):
            testcases.append((case.get("classname", ""), case.get("name", ""), case))
    for item in obligations:
        ident = item.get("id")
        if not ident or ident in ids:
            errors.append(f"missing or duplicate obligation id: {ident!r}")
        ids.add(ident)
        for key in ("reference", "implementation", "test", "proof", "status"):
            if not item.get(key):
                errors.append(f"{ident}: missing registry field {key}")
        if item.get("status") == "PENDING_DEVICE":
            if item.get("blocking"):
                errors.append(f"{ident}: device-pending obligation cannot be blocking")
            continue
        if item.get("status") != "AUTOMATED":
            errors.append(f"{ident}: unsupported or unapproved status {item.get('status')!r}")
            continue
        marker = ident
        matches = [(cn, name, case) for cn, name, case in testcases if marker in name]
        if not matches:
            errors.append(f"{ident}: no executed JUnit testcase evidence")
            continue
        for _, name, case in matches:
            if case.find("failure") is not None or case.find("error") is not None:
                errors.append(f"{ident}: failed testcase {name}")
            if case.find("skipped") is not None:
                errors.append(f"{ident}: skipped testcase {name}")
    return not errors, errors


def self_test(registry_path: Path):
    with tempfile.TemporaryDirectory() as directory:
        result = Path(directory) / "TEST-incomplete.xml"
        result.write_text('<testsuite><testcase classname="contract" name="T01"/></testsuite>')
        passed, errors = evaluate(registry_path, Path(directory))
        if passed or not any("T02" in error for error in errors):
            print("contract-lock self-test FAILED: incomplete evidence was accepted", file=sys.stderr)
            return 1
    print("contract-lock self-test: PASS (incomplete evidence rejected)")
    return 0


parser = argparse.ArgumentParser()
parser.add_argument("--registry", default="tools/echo/contract-obligations.json")
parser.add_argument("--results", default=None)
parser.add_argument("--self-test", action="store_true")
args = parser.parse_args()
registry = Path(args.registry)
if args.self_test:
    raise SystemExit(self_test(registry))
if not args.results:
    parser.error("--results is required unless --self-test is used")
passed, failures = evaluate(registry, Path(args.results))
for failure in failures:
    print(f"CONTRACT LOCK: {failure}", file=sys.stderr)
if not passed:
    raise SystemExit(1)
print("CONTRACT LOCK: PASS — all automatable obligations have executed evidence")
raise SystemExit(0)
