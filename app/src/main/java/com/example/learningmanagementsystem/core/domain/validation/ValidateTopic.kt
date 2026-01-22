package com.example.learningmanagementsystem.core.domain.validation

class ValidateTopic {
    fun execute(topic: String): ValidationResult {
        if (topic.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = "topic can't be empty"
            )
        }
        return ValidationResult(
            successful = true,
        )
    }
}