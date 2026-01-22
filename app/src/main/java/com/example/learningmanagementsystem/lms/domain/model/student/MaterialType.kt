package com.example.learningmanagementsystem.lms.domain.model.student



enum class MaterialType(val value: Int) {
    LECTURE(0),
    VIDEO(1),
    DOCUMENT(2),
    PRESENTATION(3),
    LINK(4),
    IMAGE(5),
    PDF(6),
    POST(7);

    companion object {
        fun fromInt(value: Int): MaterialType {
            return when (value) {
                0 -> LECTURE
                1 -> VIDEO
                2 -> DOCUMENT
                3 -> PRESENTATION
                4 -> LINK
                5 -> IMAGE
                6 -> PDF
                7 -> POST
                else -> LECTURE // Default fallback
            }
        }
    }
}