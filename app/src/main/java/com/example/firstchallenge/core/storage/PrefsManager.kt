package com.example.firstchallenge.core.storage

import android.content.SharedPreferences
import com.example.firstchallenge.core.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PrefsManager @Inject constructor(
    private val prefs: SharedPreferences

) {

    companion object {
        private const val KEY_USER_NAME = "uoser_name"
        private const val KEY_USER_LASTNAME = "user_lastname"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_PASSWORD = "user_password"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }


    suspend fun login(user: User) = withContext(Dispatchers.IO) {
        prefs.edit().apply {
            putString(KEY_USER_NAME, user.firstName)
            putString(KEY_USER_LASTNAME, user.lastName)
            putString(KEY_USER_EMAIL, user.email)
            putString(KEY_USER_PASSWORD, user.password)
              putBoolean(KEY_IS_LOGGED_IN, true)
            apply()
        }
    }

    suspend fun logout() = withContext(Dispatchers.IO) {
        prefs.edit().apply {
            remove(KEY_USER_NAME)
            remove(KEY_USER_LASTNAME)
            remove(KEY_USER_EMAIL)
            remove(KEY_USER_PASSWORD)
            putBoolean(KEY_IS_LOGGED_IN, false)
            apply()
        }
    }


    suspend fun getUser(): User? = withContext(Dispatchers.IO) {
        val name = prefs.getString(KEY_USER_NAME, null)
        val lastName = prefs.getString(KEY_USER_LASTNAME, null)
        val email = prefs.getString(KEY_USER_EMAIL, null)
        val password = prefs.getString(KEY_USER_PASSWORD, null)
        if (!name.isNullOrEmpty() && !lastName.isNullOrEmpty() && !email.isNullOrEmpty() && !password.isNullOrEmpty()) {
            User(email, password, name, lastName)
        } else {
            null
        }
    }


    suspend fun checkLogin(): Boolean = withContext(Dispatchers.IO) {
        val isLoggedIn = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        val hasCredentials =
            !prefs.getString(KEY_USER_EMAIL, "").isNullOrEmpty() && !prefs.getString(
                KEY_USER_PASSWORD,
                ""
            ).isNullOrEmpty()
        isLoggedIn && hasCredentials
    }
}