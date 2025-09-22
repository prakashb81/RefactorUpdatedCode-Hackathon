# PhoenixRefactor: A COBOL to Java Modernization Co-Pilot

Note:
Gitk hub clone URL: https://github.com/prakashb81/RefactorUpdatedCode-Hackathon.git
Demo Video Link: https://youtu.be/nNkd9o4fY2A

## Project Overview
PhoenixRefactor is an AI-powered tool designed to streamline the modernization of legacy COBOL applications to a modern Java stack. This solution provides a comprehensive platform for developers to intelligently analyze, refactor, and document legacy code, reducing manual effort and accelerating the migration process.

## Features
- **Legacy Code Input:** Supports multiple input methods, including direct text input, file upload (`.cob` files), and predefined COBOL examples via a dropdown menu.
- **Dynamic Refactoring:** Analyzes and converts COBOL statements, including `DISPLAY` and `PIC`, into equivalent, idiomatic Java code.
- **Automated Documentation:** Generates clear, human-readable documentation for the refactored code.
- **JUnit Test Case Generation:** Provides a basic JUnit test case to validate the refactored Java code's functionality.
- **Modern UI:** A clean, two-column user interface built with React.js for an intuitive user experience.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8
- Node.js and npm (or yarn)
- A Git client

### Backend Setup (Spring Boot)
1. Navigate to the `backend` directory: `cd backend`
2. Build and run the application: `./mvnw spring-boot:run` (or `mvnw.cmd spring-boot:run` on Windows)
The backend will start on `http://localhost:8080`.

### Frontend Setup (React)
1. Navigate to the `frontend` directory: `cd frontend`
2. Install dependencies: `npm install`
3. Start the application: `npm start`
The frontend will open in your browser at `http://localhost:3000`.

## Video Demonstration
Watch a full walkthrough of the PhoenixRefactor tool in action(let me try video possible).

## Future Enhancements
- Support for more complex COBOL control flow, such as `IF-ELSE` and `PERFORM` loops.
- Integration with CI/CD pipelines for automated modernization.
- Expansion to other legacy languages like SAP ABAP and Oracle Forms.

### Sample COBOL Code
For your file upload demo, you can use a simple "Hello, World!" program. Save the following code into a file named `HelloWorld.cob` and use it to test the file upload feature.

```cobol
IDENTIFICATION DIVISION.
PROGRAM-ID. HELLO.
PROCEDURE DIVISION.
DISPLAY "Hello World!".
STOP RUN.
