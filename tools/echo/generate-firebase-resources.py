#!/usr/bin/env python3
"""Validate a Firebase google-services document and render Android resources."""
import argparse, json, pathlib, re, sys, xml.etree.ElementTree as ET

EXPECTED_PROJECT = "humhub-lefil"
EXPECTED_SENDER = "914666467884"
EXPECTED_PACKAGE = "net.lefil.echo"

def read_config(path):
    try:
        data = json.loads(path.read_text())
    except (OSError, json.JSONDecodeError) as exc:
        raise ValueError(f"invalid Firebase JSON: {type(exc).__name__}")
    project = data.get("project_info", {})
    if project.get("project_id") != EXPECTED_PROJECT:
        raise ValueError("Firebase project mismatch")
    if str(project.get("project_number", "")) != EXPECTED_SENDER:
        raise ValueError("Firebase sender ID mismatch")
    matches = [c for c in data.get("client", []) if c.get("client_info", {}).get("android_client_info", {}).get("package_name") == EXPECTED_PACKAGE]
    if len(matches) != 1:
        raise ValueError("Firebase Android package does not match exactly one client")
    client = matches[0]
    app_id = client.get("client_info", {}).get("mobilesdk_app_id")
    keys = client.get("api_key", [])
    api_key = keys[0].get("current_key") if len(keys) == 1 else None
    if not re.fullmatch(r"1:\d+:android:[0-9a-f]+", str(app_id)):
        raise ValueError("missing or invalid Firebase app ID")
    if not api_key or not isinstance(api_key, str):
        raise ValueError("missing Firebase API key")
    return project["project_id"], EXPECTED_SENDER, app_id, api_key

def render(values, output):
    project_id, sender, app_id, api_key = values
    root = ET.Element("resources", {"xmlns:tools": "http://schemas.android.com/tools"})
    entries = {"google_app_id": app_id, "gcm_defaultSenderId": sender, "google_api_key": api_key,
               "google_crash_reporting_api_key": api_key, "project_id": project_id,
               "firebase_database_url": f"https://{project_id}.firebaseio.com",
               "google_storage_bucket": f"{project_id}.appspot.com"}
    for name, value in entries.items():
        attrs = {"name": name, "translatable": "false"}
        if name == "project_id": attrs["tools:ignore"] = "UnusedResources"
        ET.SubElement(root, "string", attrs).text = value
    ET.indent(root, space="    ")
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text('<?xml version="1.0" encoding="utf-8"?>\n' + ET.tostring(root, encoding="unicode") + "\n")

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--input", required=True, type=pathlib.Path)
    parser.add_argument("--output", required=True, type=pathlib.Path)
    args = parser.parse_args()
    render(read_config(args.input), args.output)
    print("PASS Firebase project, sender, package and resources validated")

if __name__ == "__main__":
    try: main()
    except ValueError as exc:
        print(f"FAIL: {exc}", file=sys.stderr); sys.exit(1)
