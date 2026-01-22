package com.example.learningmanagementsystem.lms.domain.use_case.teacher

import com.example.learningmanagementsystem.core.domain.DataError
import com.example.learningmanagementsystem.core.domain.FileReader
import com.example.learningmanagementsystem.core.domain.Result
import com.example.learningmanagementsystem.lms.data.mappers.teacher.toDto
import com.example.learningmanagementsystem.lms.domain.model.teacher.CreatePostRequestModel
import com.example.learningmanagementsystem.lms.domain.repository.TeacherMaterialRepository
import com.example.learningmanagementsystem.lms.presentation.teacher_graph.material_screen.component.DataHolder

class CreatePostUseCase(
    private val teacherMaterialRepository: TeacherMaterialRepository,
    private val fileReader: FileReader
) {
    suspend operator fun invoke(dataHolder: DataHolder): Result<Unit, DataError.Remote> {
        val data = getModel(dataHolder)
        return teacherMaterialRepository
            .createPost(data.toDto())
    }

    private suspend fun getModel(dataHolder: DataHolder): CreatePostRequestModel {
        if (dataHolder.uri != null) {
            val fileInfo = fileReader.uriToFileInfo(dataHolder.uri)
            return CreatePostRequestModel(
                title = dataHolder.title,
                description = dataHolder.description,
                topic = dataHolder.topic,
                courseId = dataHolder.courseId,
                fileDataBase64 = fileInfo.file,
                fileName = fileInfo.name,
                contentType = fileInfo.contentType,
                attachmentUrl = dataHolder.attachmentUrl
            )
        }
        return CreatePostRequestModel(
            title = dataHolder.title,
            description = dataHolder.description,
            topic = dataHolder.topic,
            courseId = dataHolder.courseId,
            fileDataBase64 = null,
            fileName = null,
            contentType = null,
            attachmentUrl = dataHolder.attachmentUrl
        )
    }
}