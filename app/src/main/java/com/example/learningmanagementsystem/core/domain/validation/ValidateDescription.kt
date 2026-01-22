package com.example.learningmanagementsystem.core.domain.validation

class ValidateDescription {
    fun execute(description: String): ValidationResult {
        if (description.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = "description can't be empty"
            )
        }
        return ValidationResult(
            successful = true,
            )
    }
}