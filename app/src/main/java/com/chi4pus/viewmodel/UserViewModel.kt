package com.chi4pus.viewmodel

import androidx.lifecycle.ViewModel
import com.chi4pus.model.UserModel
import com.chi4pus.repo.UserRepo
import com.google.firebase.auth.FirebaseUser

class UserViewModel(val repo: UserRepo) : ViewModel() {
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        repo.login(email, password, callback)

    }

    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) {
        repo.register(email, password, callback)
    }

    fun addUserToDatabase(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        repo.addUserToDatabase(userId, model, callback)

    }

    fun getUserById(userId: String, callback: (Boolean, String, UserModel?) -> Unit) {
        repo.getUserById(userId, callback)
    }

    fun getCurrentUser(): FirebaseUser? {
        TODO("Not yet implemented")
    }

    fun getAllUser(callback: (Boolean, String, List<UserModel>) -> Unit) {
        TODO("Not yet implemented")
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        repo.logout(callback)
    }

    fun deleteUser(userId: String, callback: (Boolean, String) -> Unit) {
        repo.deleteUser(userId, callback)
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        repo.forgetPassword(email, callback)

    }
}