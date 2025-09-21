package com.phoenix.refactor.model;

public class RefactorResponse {
    private String refactoredCode;
    private String documentation;
    private String testCase;

    public RefactorResponse(String refactoredCode, String documentation, String testCase) {
        this.refactoredCode = refactoredCode;
        this.documentation = documentation;
        this.testCase = testCase;
    }

    public String getRefactoredCode() {
        return refactoredCode;
    }

    public void setRefactoredCode(String refactoredCode) {
        this.refactoredCode = refactoredCode;
    }

    public String getDocumentation() {
        return documentation;
    }

    public void setDocumentation(String documentation) {
        this.documentation = documentation;
    }

    public String getTestCase() {
        return testCase;
    }

    public void setTestCase(String testCase) {
        this.testCase = testCase;
    }
}