# Permissions UI Compose

[![JitPack](https://jitpack.io/v/connecttag/permissions-ui-compose.svg)](https://jitpack.io/#connecttag/permissions-ui-compose)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

Modern, accessible, and highly customizable Jetpack Compose UI components for requesting, managing, and presenting Android runtime permissions.

---

## 📦 التثبيت والإضافة للمشروع (Installation)

### 1. إضافة مستودع JitPack في `settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

### 2. إضافة التبعية في `build.gradle.kts`:
```kotlin
dependencies {
    implementation("com.github.connecttag:permissions-ui-compose:1.0.0")
}
```

---

## 🚀 كيفية الاستخدام (Usage)

### استخدام المكون القياسي `PermissionRequestContent`:

```kotlin
import androidx.compose.runtime.*
import org.connecttag.features.permissions.ui.PermissionPresets
import org.connecttag.features.permissions.ui.PermissionRequestContent

@Composable
fun MyPermissionsScreen(
    onDismiss: () -> Unit
) {
    val permissions = remember {
        listOf(
            PermissionPresets.camera(),
            PermissionPresets.fineLocation(),
            PermissionPresets.postNotifications()
        )
    }

    PermissionRequestContent(
        permissions = permissions,
        onRequestPermission = { permission ->
            // Trigger Android permission launcher for permission.id
        },
        onRequestAll = {
            // Trigger multiple permissions launcher
        },
        onDismiss = onDismiss
    )
}
```

---

## 🌟 الميزات (Features)

- 🎨 **Jetpack Compose & Material 3**: مبنية بالكامل وفق معايير Material Design 3.
- 📱 **دعم الثنائية اللغوية والـ RTL**: نصوص وتخطيطات متوافقة أصلاً مع العربية والإنجليزية.
- 🧩 **عناصر معدة مسبقاً (Presets)**: قوالب جاهزة لأشهر أذونات النظام (`PermissionPresets.camera()`, `PermissionPresets.fineLocation()`, إلخ).
- 🔄 **تتبع تفاعلي للحالة**: تمييز الأذونات الممنوحة تلقائياً (`granted = true`).

---

## 🛡️ الترخيص (License)
مرخصة تحت رخصة [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt).
