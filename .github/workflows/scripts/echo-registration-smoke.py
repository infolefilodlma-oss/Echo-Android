import re
import subprocess
import time
import xml.etree.ElementTree as ET
from pathlib import Path


EVIDENCE = Path("echo-registration-evidence")
EVIDENCE.mkdir(exist_ok=True)
APP = "net.lefil.echo.debug"


def adb(*args):
    return subprocess.check_output(("adb", *args), timeout=20)


def snapshot():
    adb("shell", "uiautomator", "dump", "/sdcard/echo-recette.xml")
    data = adb("shell", "cat", "/sdcard/echo-recette.xml")
    (EVIDENCE / "screen.xml").write_bytes(data)
    return list(ET.fromstring(data).iter("node"))


def labels(node):
    return " ".join(node.get(key, "") for key in ("text", "content-desc", "resource-id"))


def tap(node):
    x1, y1, x2, y2 = map(int, re.findall(r"\d+", node.get("bounds", "")))
    adb("shell", "input", "tap", str((x1 + x2) // 2), str((y1 + y2) // 2))


def wait_for(predicate, description):
    deadline = time.monotonic() + 85
    while time.monotonic() < deadline:
        try:
            nodes = snapshot()
        except (ET.ParseError, subprocess.SubprocessError):
            continue
        match = predicate(nodes)
        if match is not None and match is not False:
            return match
        time.sleep(2)
    raise AssertionError(description)


def find(nodes, pattern, package=None):
    return next(
        (node for node in nodes if (not package or node.get("package") == package)
         and pattern.search(labels(node))), None
    )


def registration_form(nodes):
    email = find(nodes, re.compile(r"\b(email|e-mail)\b", re.I))
    password = find(nodes, re.compile(r"password|mot de passe", re.I))
    signup = find(nodes, re.compile(r"create account|register|créer un compte|inscription", re.I))
    text = " ".join(map(labels, nodes))
    if email is not None and password is not None and signup is not None:
        assert not re.search(r"choose (a |an )?(provider|server)|choisir un (fournisseur|serveur)", text, re.I)
        return True

    chrome = "com.android.chrome"
    for pattern in (r"use without an account|continuer sans compte",
                    r"no thanks|non merci"):
        button = find(nodes, re.compile(pattern, re.I), chrome)
        if button is not None:
            tap(button)
            break
    return False


try:
    create = wait_for(
        lambda nodes: find(nodes, re.compile(r"create (an )?account|créer un compte|sign up|s.inscrire", re.I), APP),
        "The native Écho onboarding did not expose a Create account action.",
    )
    tap(create)
    def registration_or_browser_setup(nodes):
        if registration_form(nodes):
            return "form"
        consent = find(nodes, re.compile(r"accept & continue", re.I), "com.android.chrome")
        if consent is not None:
            return "browser_setup"
        return None

    observation = wait_for(
        registration_or_browser_setup,
        "Neither the Écho registration form nor Chrome setup was observed after tapping Create account.",
    )
    activities = adb("shell", "dumpsys", "activity", "activities").decode(errors="replace")
    android_log = adb("logcat", "-d", "-s", "ActivityTaskManager:I").decode(errors="replace")
    visible_url = any("echo.le-fil.net" in labels(node) for node in snapshot())
    intent_url = any("https://echo.le-fil.net" in line for line in (activities + android_log).splitlines())
    assert visible_url or intent_url, "Could not verify the Écho host in the browser or Android activity."
    print("PASS: Écho launched an Android browser intent for echo.le-fil.net.")
    if observation == "form":
        print("PASS: registration form appeared without a provider picker.")
    else:
        print("PENDING: fresh Chrome emulator profile requires acceptance of its terms before rendering the form.")
finally:
    (EVIDENCE / "screen.png").write_bytes(adb("exec-out", "screencap", "-p"))
