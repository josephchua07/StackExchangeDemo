package com.example.stackexchangedemo.presentation.navigation

import android.net.Uri
import com.example.stackexchangedemo.domain.model.User

object NavRoutes {

    object Search {
        const val ROUTE = "search"
    }

    object UserDetail {
        const val ARG_USER_ID = "userId"
        const val ARG_DISPLAY_NAME = "displayName"
        const val ARG_REPUTATION = "reputation"
        const val ARG_CREATION_DATE = "creationDate"
        const val ARG_PROFILE_IMAGE_URL = "profileImageUrl"
        const val ARG_LOCATION = "location"

        const val ROUTE =
            "user_detail" +
            "?$ARG_USER_ID={$ARG_USER_ID}" +
            "&$ARG_DISPLAY_NAME={$ARG_DISPLAY_NAME}" +
            "&$ARG_REPUTATION={$ARG_REPUTATION}" +
            "&$ARG_CREATION_DATE={$ARG_CREATION_DATE}" +
            "&$ARG_PROFILE_IMAGE_URL={$ARG_PROFILE_IMAGE_URL}" +
            "&$ARG_LOCATION={$ARG_LOCATION}"

        fun createRoute(user: User): String = buildString {
            append("user_detail")
            append("?$ARG_USER_ID=${user.userId}")
            append("&$ARG_DISPLAY_NAME=${Uri.encode(user.displayName)}")
            append("&$ARG_REPUTATION=${user.reputation}")
            append("&$ARG_CREATION_DATE=${user.creationDate}")
            append("&$ARG_PROFILE_IMAGE_URL=${Uri.encode(user.profileImageUrl ?: "")}")
            append("&$ARG_LOCATION=${Uri.encode(user.location ?: "")}")
        }
    }
}