package com.example.learningmanagementsystem.core.auth

import android.content.SharedPreferences
import androidx.core.content.edit

interface TokenProvider {
    fun getSession(): SessionData?
    fun saveSession(session : SessionData)
    fun clearSession()
}


class SharedPrefTokenProvider(
    private val sharedPreferences: SharedPreferences
) : TokenProvider {

    override fun getSession(): SessionData? {
        val token = sharedPreferences.getString("jwt", null)
        val role = sharedPreferences.getInt("role", -1)
        val canStudy = sharedPreferences.getBoolean("canStudy", false)
        val canTeach = sharedPreferences.getBoolean("canTeach", false)

        return if (token != null && role != -1) {
            SessionData(token,role, canTeach, canStudy)
        } else null
    }

    override fun saveSession(session: SessionData) {
        sharedPreferences.edit{
            putString("jwt", session.token)
            putInt("role", session.role )
            putBoolean("canStudy", session.canStudy )
            putBoolean("canTeach", session.canTeach)
        }
    }

    override fun clearSession() {
        sharedPreferences.edit {
            remove("jwt")
            remove("role")
            remove("canStudy")
            remove("canTeach")
        }
    }
}

data class SessionData(
    val token : String,
    val role : Int,
    val canTeach: Boolean,
    val canStudy: Boolean
)