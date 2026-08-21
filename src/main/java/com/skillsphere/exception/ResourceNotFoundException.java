package com.skillsphere.exception;

public class ResourceNotFoundException extends RuntimeException {
    
    // Constructor with just a message
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    // Constructor with resource name and ID
    public ResourceNotFoundException(String resourceName, Long id) {
        super(String.format("%s not found with id: %d", resourceName, id));
    }
    
    // Constructor with resource name and field name
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s: %s", resourceName, fieldName, fieldValue));
    }
}