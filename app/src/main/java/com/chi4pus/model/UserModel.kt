package com.chi4pus.model

data class UserModel(
    val id: String? = null,
    var fullName: String? = null,
    var email: String? = null,
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "id" to id,
            "fullName" to fullName,
            "email" to email,
        )
    }
}