package com.phoenix.refactor.controller;

import com.phoenix.refactor.model.RefactorRequest;
import com.phoenix.refactor.model.RefactorResponse;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/refactor")
@CrossOrigin(origins = "http://localhost:3000")
public class RefactorController {

    @PostMapping
    public RefactorResponse refactorCode(@RequestBody RefactorRequest request) {
        String legacyCode = request.getLegacyCode() != null ? request.getLegacyCode().trim() : "";
        String refactoredCode = "// Error: Unsupported legacy code or pattern not found.\n// Supported examples:\n// MOVE \"Y\" TO VALID-FLAG\n// ADD 1 TO COUNTER\n// DISPLAY \"HELLO WORLD\"\n// 05 GREETING-MESSAGE PIC X(30).\n// 05 EMPLOYEE-ID PIC 9(5).\n// Entire 'Hello, World!' COBOL program with dynamic text.";
        String documentation = "The provided code snippet could not be analyzed. This tool currently supports the refactoring of specific COBOL patterns for demonstration purposes.";
        String testCase = "// No test case generated as the code pattern was not recognized.";

        // Pattern for a dynamic DISPLAY statement
        Pattern displayPattern = Pattern.compile("(?i)DISPLAY\\s+\"(.*?)\"");
        Matcher displayMatcher = displayPattern.matcher(legacyCode);

        if (displayMatcher.find()) {
            String displayedText = displayMatcher.group(1);
            refactoredCode = String.format("public class DisplayMessage {\n    public static void main(String[] args) {\n        System.out.println(\"%s\");\n    }\n}", displayedText);
            documentation = String.format("This refactors a COBOL 'DISPLAY \"%s\"' statement to a complete and runnable Java class. The COBOL 'DISPLAY' statement is converted to a standard Java 'System.out.println()' method, making the displayed text dynamic.", displayedText);
            testCase = "// Test case for print statements often involves mocking System.out. \n// This is a more advanced topic and is not included for this demo.";
        } else if (legacyCode.trim().equalsIgnoreCase("MOVE \"Y\" TO VALID-FLAG")) {
            refactoredCode = "boolean isValid = true;";
            documentation = "This refactors a COBOL 'MOVE' statement to a Java boolean assignment, preserving the original business logic.";
            testCase = "import org.junit.jupiter.api.Test;\n\nclass MyTest {\n    @Test\n    void testValidFlagConversion() {\n        boolean isValid = false;\n        isValid = true;\n        assert(isValid);\n    }\n}";
        } else if (legacyCode.trim().equalsIgnoreCase("ADD 1 TO COUNTER")) {
            refactoredCode = "counter++;";
            documentation = "This refactors a COBOL 'ADD' statement to a more modern and concise Java increment operation.";
            testCase = "import org.junit.jupiter.api.Test;\n\nclass MyTest {\n    @Test\n    void testCounterIncrement() {\n        int counter = 0;\n        counter++;\n        assert(counter == 1);\n    }\n}";
        } else if (legacyCode.matches("(?i).*05\\s+([A-Z0-9-]+)\\s+PIC\\s+X\\((\\d+)\\)\\.?.*")) {
            String varName = legacyCode.replaceAll("(?i).*05\\s+([A-Z0-9-]+)\\s+PIC\\s+X\\((\\d+)\\)\\.?.*", "$1");
            refactoredCode = "String " + toCamelCase(varName) + ";";
            documentation = "Refactored the COBOL string declaration to a Java String.";
            testCase = "// A test case would involve checking the length of the string after initialization.";
        } else if (legacyCode.matches("(?i).*05\\s+([A-Z0-9-]+)\\s+PIC\\s+9\\((\\d+)\\)\\.?.*")) {
            String varName = legacyCode.replaceAll("(?i).*05\\s+([A-Z0-9-]+)\\s+PIC\\s+9\\((\\d+)\\)\\.?.*", "$1");
            refactoredCode = "int " + toCamelCase(varName) + " = 0;";
            documentation = "Refactored the COBOL numeric declaration to a Java integer with a default value of 0.";
            testCase = "import org.junit.jupiter.api.Test;\n\nclass MyTest {\n    @Test\n    void test" + capitalize(toCamelCase(varName)) + "Initialization() {\n        int " + toCamelCase(varName) + " = 0;\n        assert(" + toCamelCase(varName) + " == 0);\n    }\n}";
        }

        return new RefactorResponse(refactoredCode, documentation, testCase);
    }

    private String toCamelCase(String snakeCase) {
        String[] parts = snakeCase.split("-");
        StringBuilder camelCaseString = new StringBuilder();
        camelCaseString.append(parts[0].toLowerCase());
        for (int i = 1; i < parts.length; i++) {
            camelCaseString.append(capitalize(parts[i]));
        }
        return camelCaseString.toString();
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}