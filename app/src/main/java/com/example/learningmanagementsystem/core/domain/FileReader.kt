package com.example.learningmanagementsystem.core.domain

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Base64
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FileReader(
    val context: Context,
    val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun uriToFileInfo( uri : Uri): FileInfo{
        return withContext(ioDispatcher){
            val contentResolver = context.contentResolver

            val contentType = contentResolver.getType(uri) ?: "application/octet-stream"

            val name = contentResolver
                .query(uri, null, null,null, null)?.use { cursor ->
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    cursor.moveToFirst()
                    if (index >= 0) cursor.getString(index) else null
            } ?: "attachment"

            val bytes = contentResolver
                .openInputStream(uri)
                ?.use { inputStream ->
                    inputStream.readBytes()
                } ?: byteArrayOf()

            val file = Base64.encodeToString(bytes, Base64.NO_WRAP)

            FileInfo(
                name = name,
                file = file,
                contentType = contentType
            )
        }
    }
}


data class FileInfo(
    val name: String,
    val file : String,
    val contentType: String
)