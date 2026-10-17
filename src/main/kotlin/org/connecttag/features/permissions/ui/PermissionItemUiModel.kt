package org.connecttag.features.permissions.ui

import androidx.compose.runtime.Immutable

/**
 * Model representing a permission item in the UI.
 */
@Immutable
public data class PermissionItemUiModel(
    val id: String,
    val title: String,
    val description: String,
    val required: Boolean = true,
    val granted: Boolean = false,
    val iconVector: androidx.compose.ui.graphics.vector.ImageVector? = null
)
