package com.chi4pus.repo

import com.chi4pus.model.UserModel
import com.google.firebase.auth.FirebaseUser

interface UserRepo {
    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    )

    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    )

    fun addUserToDatabase(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    )

    fun updateProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {


    }

    fun getUserById(
        userId: String,
        callback: (Boolean, String, UserModel?) -> Unit
    )

    fun getCurrentUser(): FirebaseUser?

    fun getAllUser(
        callback: (Boolean, String, List<UserModel>) -> Unit
    )

    fun logout(
        callback: (Boolean, String) -> Unit
    )

    fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    )

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)
}
