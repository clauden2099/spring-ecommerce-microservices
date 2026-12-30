package com.ecommerce.product_service.exception;

import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException {

    private final String resourceName;
    private final String fieldName;
    private final Object fildValue;

    public ResourceNotFoundException(String resourceName, String fieldName, Object fildValue) {
        super(String.format("%s not found with %s: '%s'", fieldName, fieldName, fildValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fildValue = fildValue;
    }

}
