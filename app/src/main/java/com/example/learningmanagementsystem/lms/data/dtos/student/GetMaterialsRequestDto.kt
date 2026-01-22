package com.example.learningmanagementsystem.lms.data.dtos.student

import kotlinx.serialization.Serializable


@Serializable
data class GetMaterialsRequestDto(
    val id: Int,
    val title : String,
    val description : String?,
    val type : Int,
    val topic: String?,
    val fileName : String?,
    val contentType : String?,
    val fileSize : Int?,
    val hasFileData : Boolean,
    val fileUrl : String?,
    val courseId : Int,
    val courseName : String,
    val uploadedBy: String,
    val uploadedAt : String,
    val isRead : Boolean?
)
