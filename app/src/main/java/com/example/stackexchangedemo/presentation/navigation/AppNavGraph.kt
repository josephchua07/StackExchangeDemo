package com.example.stackexchangedemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.presentation.search.SearchScreenRoot
import com.example.stackexchangedemo.presentation.userdetail.UserDetailScreenRoot

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Search.ROUTE
    ) {
        composable(route = NavRoutes.Search.ROUTE) {
            SearchScreenRoot(
                onNavigateToDetail = { user ->
                    navController.navigate(NavRoutes.UserDetail.createRoute(user))
                }
            )
        }

        composable(
            route = NavRoutes.UserDetail.ROUTE,
            arguments = listOf(
                navArgument(NavRoutes.UserDetail.ARG_USER_ID) { type = NavType.IntType },
                navArgument(NavRoutes.UserDetail.ARG_DISPLAY_NAME) { type = NavType.StringType },
                navArgument(NavRoutes.UserDetail.ARG_REPUTATION) { type = NavType.IntType },
                navArgument(NavRoutes.UserDetail.ARG_CREATION_DATE) { type = NavType.LongType },
                navArgument(NavRoutes.UserDetail.ARG_PROFILE_IMAGE_URL) {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument(NavRoutes.UserDetail.ARG_LOCATION) {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            val args = backStackEntry.arguments!!
            val profileImageUrl = args.getString(NavRoutes.UserDetail.ARG_PROFILE_IMAGE_URL)
                ?.takeIf { it.isNotEmpty() }
            val location = args.getString(NavRoutes.UserDetail.ARG_LOCATION)
                ?.takeIf { it.isNotEmpty() }
            val user = User(
                userId = args.getInt(NavRoutes.UserDetail.ARG_USER_ID),
                displayName = args.getString(NavRoutes.UserDetail.ARG_DISPLAY_NAME) ?: "",
                reputation = args.getInt(NavRoutes.UserDetail.ARG_REPUTATION),
                profileImageUrl = profileImageUrl,
                location = location,
                creationDate = args.getLong(NavRoutes.UserDetail.ARG_CREATION_DATE)
            )
            UserDetailScreenRoot(
                user = user,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}