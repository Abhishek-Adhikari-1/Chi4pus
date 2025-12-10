package com.chi4pus.navigation

import com.chi4pus.R

object Routes {
    // Auth Section
    const val AUTH_GRAPH = "auth_graph"
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val FORGOT_PASSWORD = "forgot_password"

    // Main Dashboard Graphs (with bottom bar)
    const val HOME_GRAPH = "home_graph"
    const val LEARNING_GRAPH = "learning_graph"
    const val ROUTINES_GRAPH = "routines_graph"
    const val NOTICE_GRAPH = "notice_graph"
    const val PROFILE_GRAPH = "profile_graph"

    // Dashboard Section Screens
    const val HOME = "home_screen"

    // Learning Section Screens
    const val LEARNING = "learning_screen"
    const val COURSE_DETAIL = "course_detail/{courseId}"
    const val LESSON_DETAIL = "lesson_detail/{lessonId}"

    // Routines Section Screens
    const val ROUTINES = "routines_screen"
    const val ROUTINE_DETAIL = "routine_detail/{routineId}"
    const val ADD_ROUTINE = "add_routine"

    // Notice Section Screens
    const val NOTICE = "notice_screen"
    const val NOTICE_DETAIL = "notice_detail/{noticeId}"

    // Profile Section Screens
    const val PROFILE = "profile_screen"
    const val EDIT_PROFILE = "edit_profile"
    const val SETTINGS = "settings"
    const val CHANGE_PASSWORD = "change_password"

    // Helper functions for navigation with arguments
    fun courseDetail(courseId: String) = "course_detail/$courseId"
    fun lessonDetail(lessonId: String) = "lesson_detail/$lessonId"
    fun routineDetail(routineId: String) = "routine_detail/$routineId"
    fun noticeDetail(noticeId: String) = "notice_detail/$noticeId"
}

data class BottomNavItem(
    val graph: String,
    val label: String,
    val icon: Int,
    val activeIcon: Int
)


val bottomNavItems = listOf(
    BottomNavItem(Routes.HOME_GRAPH, "Home", R.drawable.home, R.drawable.home_fill),
    BottomNavItem(Routes.ROUTINES_GRAPH, "Routine", R.drawable.calender, R.drawable.calender_fill),
    BottomNavItem(Routes.LEARNING_GRAPH, "Learn", R.drawable.book_close, R.drawable.book_open),
    BottomNavItem(Routes.NOTICE_GRAPH, "Notice", R.drawable.announcement, R.drawable.announcement_fill),
    BottomNavItem(Routes.PROFILE_GRAPH, "Profile", R.drawable.user, R.drawable.user_fill)
)

// Screens that should show the bottom bar
val screensWithBottomBar = listOf(
    Routes.HOME,
    Routes.ROUTINES,
    Routes.LEARNING,
    Routes.NOTICE,
    Routes.PROFILE
)
