import React, { useState } from 'react';
import { Prism as SyntaxHighlighter } from 'react-syntax-highlighter';
import { dracula } from 'react-syntax-highlighter/dist/esm/styles/prism';
import './App.css';

function App() {
    const [legacyCode, setLegacyCode] = useState('');
    const [refactoredData, setRefactoredData] = useState(null);
    const [isLoading, setIsLoading] = useState(false);
    const [error, setError] = useState(null);

    const supportedInputs = [
        { label: "Select a demo example...", value: "" },
        { label: "MOVE \"Y\" TO VALID-FLAG", value: "MOVE \"Y\" TO VALID-FLAG" },
        { label: "ADD 1 TO COUNTER", value: "ADD 1 TO COUNTER" },
        { label: "DISPLAY \"HELLO WORLD\"", value: "DISPLAY \"HELLO WORLD\"" },
        { label: "05 GREETING-MESSAGE PIC X(30).", value: "05 GREETING-MESSAGE PIC X(30)." },
        { label: "05 EMPLOYEE-ID PIC 9(5).", value: "05 EMPLOYEE-ID PIC 9(5)." },
        { label: "Hello, World! Program", value: "IDENTIFICATION DIVISION.\n       PROGRAM-ID. HELLO-WORLD.\n\n       PROCEDURE DIVISION.\n           DISPLAY \"Hello, World!\".\n           STOP RUN." }
    ];

    const handleFileChange = (e) => {
        const file = e.target.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = (event) => {
                setLegacyCode(event.target.result);
            };
            reader.readAsText(file);
        }
    };

    const handleRefactor = async () => {
        setIsLoading(true);
        setError(null);
        setRefactoredData(null);

        try {
            const response = await fetch('http://localhost:8080/api/refactor', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ legacyCode: legacyCode }),
            });

            if (!response.ok) {
                throw new Error('Network response was not ok');
            }

            const data = await response.json();
            setRefactoredData(data);
        } catch (err) {
            setError(err.message);
        } finally {
            setIsLoading(false);
        }
    };

    const handleClear = () => {
        setLegacyCode('');
        setRefactoredData(null);
        setError(null);
    };

    return (
        <div className="App">
            <header className="App-header">
                <h1>PhoenixRefactor Co-Pilot</h1>
                <p className="subtitle">Your AI-Powered Legacy Modernization Assistant</p>
            </header>
            <main className="main-container">
                <div className="input-section">
                    <h2>Provide Your Legacy Code</h2>
                    <p className="instructions">You can either browse for a `.cob` file, select a predefined example, or type the COBOL code directly into the input box below.</p>

                    <div className="input-options">
                        <div className="file-input-container">
                            <label htmlFor="file-upload" className="file-upload-button">Browse for a file...</label>
                            <input
                                id="file-upload"
                                type="file"
                                onChange={handleFileChange}
                                accept=".cob"
                            />
                        </div>

                        <span className="or-divider">OR</span>

                        <div className="dropdown-container">
                            <select
                                onChange={(e) => setLegacyCode(e.target.value)}
                                className="input-dropdown"
                            >
                                {supportedInputs.map((input, index) => (
                                    <option key={index} value={input.value}>
                                        {input.label}
                                    </option>
                                ))}
                            </select>
                        </div>
                    </div>

                    <textarea
                        value={legacyCode}
                        onChange={(e) => setLegacyCode(e.target.value)}
                        placeholder="Type or paste your COBOL code here..."
                        rows="15"
                    ></textarea>

                    <div className="button-container">
                        <button onClick={handleRefactor} disabled={isLoading || legacyCode === ""}>
                            {isLoading ? 'Refactoring...' : 'Refactor Code'}
                        </button>
                        <button onClick={handleClear} disabled={isLoading}>
                            Clear
                        </button>
                    </div>
                </div>

                <div className="output-section">
                    <h2>Refactored Code & Documentation</h2>
                    {isLoading && <div className="loading-message">Refactoring in progress...</div>}
                    {error && <div className="error-message">Error: {error}</div>}

                    {refactoredData && (
                        <>
                            <div className="code-display">
                                <h3>Refactored Code (Java)</h3>
                                <SyntaxHighlighter language="java" style={dracula}>
                                    {refactoredData.refactoredCode}
                                </SyntaxHighlighter>
                            </div>
                            <div className="documentation-display">
                                <h3>Documentation</h3>
                                <pre>{refactoredData.documentation}</pre>
                            </div>
                            <div className="test-case-display">
                                <h3>Test Case</h3>
                                <SyntaxHighlighter language="java" style={dracula}>
                                    {refactoredData.testCase}
                                </SyntaxHighlighter>
                            </div>
                        </>
                    )}
                </div>
            </main>
        </div>
    );
}

export default App;