package com.example.learningmanagementsystem.core.presentation

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import com.example.learningmanagementsystem.lms.domain.model.admin.PendingCourseResponseModel
import kotlinx.serialization.json.Json

object CustomNavType {
    val orderType = object : NavType<PendingCourseResponseModel>(
        isNullableAllowed = false
    ) {
        override fun get(bundle: Bundle, key: String): PendingCourseResponseModel? {
            return Json.decodeFromString(bundle.getString(key) ?: return null)
        }

        override fun parseValue(value: String): PendingCourseResponseModel {
            return Json.decodeFromString(Uri.decode(value))
        }

        override fun serializeAsValue(value: PendingCourseResponseModel): String {
            return Uri.encode(Json.encodeToString(value))
        }

        override fun put(bundle: Bundle, key: String, value: PendingCourseResponseModel) {
            bundle.putString(key, Json.encodeToString(value))
        }
    }
}