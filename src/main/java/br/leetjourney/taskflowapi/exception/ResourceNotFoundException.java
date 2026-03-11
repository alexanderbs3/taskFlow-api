package br.leetjourney.taskflowapi.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, Long id) {
        super("%s not found with id: %d".formatted(resource, id));
    }

    public ResourceNotFoundException(String message) {
        super(message);

    }
}
