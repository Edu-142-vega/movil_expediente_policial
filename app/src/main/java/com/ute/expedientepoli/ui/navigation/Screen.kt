package com.ute.expedientepoli.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object ExpedienteList : Screen("expedientes")
    object ExpedienteForm : Screen("expediente_form")
    object ExpedienteDetail : Screen("expediente_detail/{id}") {
        fun createRoute(id: Int) = "expediente_detail/$id"
    }
    object UserList : Screen("users")
    object UserForm : Screen("user_form")
    object TipoExpedienteList : Screen("tipos_expediente")
}
