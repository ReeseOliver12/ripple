package com.example.ripple.ui.permissions

import com.example.ripple.model.AppPermission

data class PermissionItem(
    val permission: AppPermission,
    val granted: Boolean,
    /** Pass these to the Android permission request. */
    val androidPermissions: List<String>,
)

data class PermissionsUiState(
    val items: List<PermissionItem> = emptyList(),
) {
    val allGranted: Boolean get() = items.all { it.granted }
}

sealed interface PermissionsAction {
    /** Send after each permission dialog closes and when the screen resumes. */
    data object Refresh : PermissionsAction

    /** Moves on to Home, with or without every permission. */
    data object Continue : PermissionsAction
}
