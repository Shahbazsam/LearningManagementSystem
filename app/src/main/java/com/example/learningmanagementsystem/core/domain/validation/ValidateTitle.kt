package com.example.learningmanagementsystem.core.domain.validation

class ValidateTitle {
    fun execute(title: String) : ValidationResult{
        if (title.isBlank()){
            return ValidationResult(
                successful = false,
                errorMessage = "title can't be empty"
            )
        }
        return ValidationResult(
            successful = true,

        )
    }
}