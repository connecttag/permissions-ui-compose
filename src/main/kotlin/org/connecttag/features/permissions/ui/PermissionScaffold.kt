package org.connecttag.features.permissions.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Configuration for the top app bar in permission screens.
 */
public data class ScreenTopBarConfig(
    val title: String,
    val subtitle: String? = null,
    val navigationIcon: ImageVector? = null,
    val onNavigationClick: (() -> Unit)? = null
)

/**
 * Standard scaffold for permission screens.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun PermissionScaffold(
    modifier: Modifier = Modifier,
    topBar: ScreenTopBarConfig? = null,
    containerColor: Color = MaterialTheme.colorScheme.background,
    contentColor: Color = MaterialTheme.colorScheme.onBackground,
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        topBar = {
            topBar?.let { config ->
                TopAppBar(
                    title = {
                        Text(
                            text = config.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        val onNavigationClick = config.onNavigationClick
                        if (onNavigationClick != null) {
                            IconButton(onClick = onNavigationClick) {
                                val navIcon = config.navigationIcon
                                if (navIcon != null) {
                                    Icon(
                                        imageVector = navIcon,
                                        contentDescription = config.subtitle ?: config.title
                                    )
                                } else {
                                    Text(
                                        text = "✕",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        content(innerPadding)
    }
}
