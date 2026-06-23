package org.example;

public class EmptyPatchRequestException extends RuntimeException {

    public EmptyPatchRequestException() {
        super("At least one field must be provided for patch update");
    }
}
