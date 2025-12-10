package com.chi4pus.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.chi4pus.ui.screens.auth.*
import com.chi4pus.ui.screens.home.*
import com.chi4pus.ui.screens.learning.*
import com.chi4pus.ui.screens.routine.*
import com.chi4pus.ui.screens.notice.*
import com.chi4pus.ui.screens.profile.*

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    topPadding: Dp,
    isLoggedIn: Boolean,
    onLoginSuccess: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination =  if (isLoggedIn) Routes.HOME_GRAPH else Routes.AUTH_GRAPH ,
        modifier = modifier
    ) {
        navigation(startDestination = Routes.LOGIN, route = Routes.AUTH_GRAPH) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    onNavigateToSignup = { navController.navigate(Routes.SIGNUP) },
                    onNavigateToForgotPassword = { navController.navigate(Routes.FORGOT_PASSWORD) },
                    onLoginSuccess = {
                        onLoginSuccess()
                        navController.navigate(Routes.HOME_GRAPH) {
                            popUpTo(Routes.AUTH_GRAPH) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.SIGNUP) {
                SignupScreen(
                    onNavigateToLogin = { navController.popBackStack() },
                    onSignupSuccess = {
                        onLoginSuccess()
                        navController.navigate(Routes.HOME_GRAPH) {
                            popUpTo(Routes.AUTH_GRAPH) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.FORGOT_PASSWORD) {
                ForgotPasswordScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }


        navigation(startDestination = Routes.HOME, route = Routes.HOME_GRAPH) {
            composable(Routes.HOME) {
                HomeScreen(
                    topPadding = topPadding,
                    onNavigateToCourse = { courseId ->
                        navController.navigate(Routes.courseDetail(courseId))
                    }
                )
            }
        }


        navigation(startDestination = Routes.LEARNING, route = Routes.LEARNING_GRAPH) {
            composable(Routes.LEARNING) {
                LearningScreen(
                    topPadding = topPadding,
                    onNavigateToCourse = { courseId ->
                        navController.navigate(Routes.courseDetail(courseId))
                    }
                )
            }

            composable(
                route = Routes.COURSE_DETAIL,
                arguments = listOf(
                    navArgument("courseId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
                CourseDetailScreen(
                    courseId = courseId,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToLesson = { lessonId ->
                        navController.navigate(Routes.lessonDetail(lessonId))
                    }
                )
            }

            composable(
                route = Routes.LESSON_DETAIL,
                arguments = listOf(
                    navArgument("lessonId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                LessonDetailScreen(
                    lessonId = lessonId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }


        navigation(startDestination = Routes.ROUTINES, route = Routes.ROUTINES_GRAPH) {
            composable(Routes.ROUTINES) {
                RoutinesScreen(
                    topPadding = topPadding,
                    onNavigateToRoutineDetail = { routineId ->
                        navController.navigate(Routes.routineDetail(routineId))
                    },
                    onNavigateToAddRoutine = {
                        navController.navigate(Routes.ADD_ROUTINE)
                    }
                )
            }

            composable(
                route = Routes.ROUTINE_DETAIL,
                arguments = listOf(
                    navArgument("routineId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val routineId = backStackEntry.arguments?.getString("routineId") ?: ""
                RoutineDetailScreen(
                    routineId = routineId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Routes.ADD_ROUTINE) {
                AddRoutineScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onRoutineAdded = { navController.popBackStack() }
                )
            }
        }


        navigation(startDestination = Routes.NOTICE, route = Routes.NOTICE_GRAPH) {
            composable(Routes.NOTICE) {
                NoticeScreen(
                    topPadding = topPadding,
                    onNavigateToNoticeDetail = { noticeId ->
                        navController.navigate(Routes.noticeDetail(noticeId))
                    }
                )
            }

            composable(
                route = Routes.NOTICE_DETAIL,
                arguments = listOf(
                    navArgument("noticeId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val noticeId = backStackEntry.arguments?.getString("noticeId") ?: ""
                NoticeDetailScreen(
                    noticeId = noticeId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }


        navigation(startDestination = Routes.PROFILE, route = Routes.PROFILE_GRAPH) {
            composable(Routes.PROFILE) {
                ProfileScreen(
                    topPadding = topPadding,
                    onNavigateToEditProfile = {
                        navController.navigate(Routes.EDIT_PROFILE)
                    },
                    onNavigateToSettings = {
                        navController.navigate(Routes.SETTINGS)
                    },
                    onNavigateToChangePassword = {
                        navController.navigate(Routes.CHANGE_PASSWORD)
                    },
                    onLogout = {
                        navController.navigate(Routes.AUTH_GRAPH) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.EDIT_PROFILE) {
                EditProfileScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Routes.SETTINGS) {
                SettingsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Routes.CHANGE_PASSWORD) {
                ChangePasswordScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}