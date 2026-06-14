package com.coffeebliss.membership.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object AddMember : Screen("add_member")

    data object MemberCard : Screen("member_card/{memberId}") {
        fun createRoute(memberId: Int) = "member_card/$memberId"
    }
    data object Transaction : Screen("transaction/{memberId}") {
        fun createRoute(memberId: Int) = "transaction/$memberId"
    }
    data object Reward : Screen("reward/{memberId}") {
        fun createRoute(memberId: Int) = "reward/$memberId"
    }
}