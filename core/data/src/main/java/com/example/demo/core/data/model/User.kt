package com.example.demo.core.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    @SerialName("name") val name: UserName,
    @SerialName("email") val email: String,
    @SerialName("phone") val phone: String,
    @SerialName("picture") val picture: UserPicture
) {
    val displayName: String get() = "${name.first} ${name.last}"
    val largePictureUrl: String get() = picture.large
}

@Serializable
data class UserName(
    @SerialName("title") val title: String,
    @SerialName("first") val first: String,
    @SerialName("last") val last: String
)

@Serializable
data class UserPicture(
    @SerialName("large") val large: String,
    @SerialName("medium") val medium: String,
    @SerialName("thumbnail") val thumbnail: String
)
