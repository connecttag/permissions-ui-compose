package org.connecttag.features.permissions.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Standard content for presenting permission requests to the user in Jetpack Compose.
 */
@Composable
public fun PermissionRequestContent(
    permissions: List<PermissionItemUiModel>,
    onRequestPermission: (PermissionItemUiModel) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "الصلاحيات المطلوبة",
    onRequestAll: (() -> Unit)? = null
) {
    PermissionScaffold(
        modifier = modifier,
        topBar = ScreenTopBarConfig(title = title, onNavigationClick = onDismiss)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "يحتاج التطبيق إلى الصلاحيات التالية للمتابعة وتوفير تجربة متكاملة:",
                style = MaterialTheme.typography.bodyLarge
            )

            if (onRequestAll != null && permissions.any { !it.granted }) {
                Button(
                    onClick = onRequestAll,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("منح جميع الصلاحيات")
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(permissions, key = { it.id }) { permission ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (permission.granted) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = permission.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (permission.granted) {
                                    Text(
                                        text = "ممنوح ✓",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Text(
                                text = permission.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (!permission.granted) {
                                FilledTonalButton(
                                    onClick = { onRequestPermission(permission) },
                                    modifier = Modifier.align(Alignment.End)
                                ) {
                                    Text("منح الصلاحية")
                                }
                            }
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("إغلاق / لاحقاً")
            }
        }
    }
}
