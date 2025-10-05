import React, { useState } from "react";
import axios from "axios";
import { jsPDF } from "jspdf";
import "./App.css";

function App() {
  const [file, setFile] = useState(null);
  const [jobDesc, setJobDesc] = useState("");
  const [result, setResult] = useState(null);

  const handleUpload = async () => {
    if (!file || !jobDesc) {
      alert("Please upload a file and enter job description.");
      return;
    }

    const formData = new FormData();
    formData.append("file", file);
    formData.append("jobDesc", jobDesc);

    try {
      const res = await axios.post(
        "http://localhost:8081/api/resume/upload",
        formData
      );
      setResult(res.data);
    } catch (err) {
      console.error(err);
      alert("Error uploading resume. Make sure backend is running on port 8081.");
    }
  };

  const downloadPDF = () => {
    if (!result) return;

    const doc = new jsPDF();
    doc.setFontSize(14);
    doc.text(`Resume Filename: ${result.filename}`, 10, 20);
    doc.text("Extracted Text:", 10, 30);
    doc.text(result.extractedText, 10, 40, { maxWidth: 180 });
    doc.text("Matched Keywords:", 10, 140);
    doc.text(result.matchedKeywords, 10, 150, { maxWidth: 180 });
    doc.save("ResumeAnalysis.pdf");
  };

  return (
    <div className="App">
      <h1>Smart Resume Analyzer</h1>

      <input
        type="file"
        onChange={(e) => setFile(e.target.files[0])}
      />

      <textarea
        placeholder="Paste job description here..."
        value={jobDesc}
        onChange={(e) => setJobDesc(e.target.value)}
        rows={5}
        cols={50}
      />

      <br />
      <button onClick={handleUpload}>Analyze Resume</button>

      {result && (
        <div className="results">
          <h2>Results</h2>
          <p><strong>Filename:</strong> {result.filename}</p>
          <p><strong>Matched Keywords:</strong> {result.matchedKeywords}</p>
          <button onClick={downloadPDF}>Download PDF</button>
        </div>
      )}
    </div>
  );
}

export default App;
