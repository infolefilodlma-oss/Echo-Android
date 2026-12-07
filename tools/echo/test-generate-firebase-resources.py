import json, subprocess, tempfile, unittest
import xml.etree.ElementTree as ET
from pathlib import Path
SCRIPT = Path(__file__).with_name("generate-firebase-resources.py")

def config(project="humhub-lefil", sender="914666467884", package="net.lefil.echo.debug"):
    return {"project_info": {"project_id": project, "project_number": sender}, "client": [{
        "client_info": {"mobilesdk_app_id": "1:914666467884:android:abcdef0123456789", "android_client_info": {"package_name": package}},
        "api_key": [{"current_key": "AIzaSyTestKey"}],}]}

class FirebaseResourceTests(unittest.TestCase):
    def run_case(self, data):
        with tempfile.TemporaryDirectory() as d:
            root = Path(d); source, output = root / "google-services.json", root / "firebase.xml"
            source.write_text(json.dumps(data))
            return subprocess.run(["python3", str(SCRIPT), "--input", str(source), "--output", str(output)], capture_output=True, text=True)
    def test_valid_and_resources(self):
        with tempfile.TemporaryDirectory() as d:
            root = Path(d); source, output = root / "google-services.json", root / "firebase.xml"
            source.write_text(json.dumps(config()))
            result = subprocess.run(["python3", str(SCRIPT), "--input", str(source), "--output", str(output)], capture_output=True, text=True)
            self.assertEqual(result.returncode, 0, result.stderr)
            xml = ET.parse(output).getroot()
            values = {node.attrib["name"]: node.text for node in xml.findall("string")}
            self.assertEqual(values["google_app_id"], "1:914666467884:android:abcdef0123456789")
            self.assertEqual(values["gcm_defaultSenderId"], "914666467884")
            self.assertEqual(values["project_id"], "humhub-lefil")
            self.assertNotIn("firebase_database_url", values)
            self.assertNotIn("google_storage_bucket", values)
    def test_missing_secret_document(self):
        with tempfile.TemporaryDirectory() as d:
            result = subprocess.run(["python3", str(SCRIPT), "--input", str(Path(d) / "missing"), "--output", str(Path(d) / "out")], capture_output=True)
        self.assertNotEqual(result.returncode, 0)
    def test_wrong_project(self): self.assertNotEqual(self.run_case(config(project="vector-alpha")).returncode, 0)
    def test_wrong_sender(self): self.assertNotEqual(self.run_case(config(sender="912726360885")).returncode, 0)
    def test_incoherent_app_id_sender(self):
        data = config(); data["client"][0]["client_info"]["mobilesdk_app_id"] = "1:912726360885:android:abcdef0123456789"
        self.assertNotEqual(self.run_case(data).returncode, 0)
    def test_base_package_is_rejected(self): self.assertNotEqual(self.run_case(config(package="net.lefil.echo")).returncode, 0)
    def test_wrong_package(self): self.assertNotEqual(self.run_case(config(package="io.element.android.x")).returncode, 0)

if __name__ == "__main__": unittest.main()
