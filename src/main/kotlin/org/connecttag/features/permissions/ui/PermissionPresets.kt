package org.connecttag.features.permissions.ui

/**
 * Predefined standard permission configurations for Android applications.
 */
public object PermissionPresets {

    public fun camera(
        title: String = "إذن الكاميرا",
        description: String = "مطلوب لالتقاط الصور ومسح رموز QR وتسجيل الفيديو داخل التطبيق.",
        required: Boolean = true
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.CAMERA",
        title = title,
        description = description,
        required = required
    )

    public fun fineLocation(
        title: String = "الموقع الدقيق (GPS)",
        description: String = "مطلوب لتحديد الموقع بدقة وتقديم الخدمات المعتمدة على الخريطة.",
        required: Boolean = true
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.ACCESS_FINE_LOCATION",
        title = title,
        description = description,
        required = required
    )

    public fun coarseLocation(
        title: String = "الموقع التقريبي",
        description: String = "مطلوب لتقديم الخدمات المحلية التقريبية وتحديد الدولة أو المدينة.",
        required: Boolean = false
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.ACCESS_COARSE_LOCATION",
        title = title,
        description = description,
        required = required
    )

    public fun postNotifications(
        title: String = "إذن الإشعارات",
        description: String = "مطلوب لتنبيهك بالرسائل والتحديثات المهمة والمهام المكتملة في الوقت الفعلي.",
        required: Boolean = false
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.POST_NOTIFICATIONS",
        title = title,
        description = description,
        required = required
    )

    public fun recordAudio(
        title: String = "الميكروفون وتسجيل الصوت",
        description: String = "مطلوب لتسجيل الرسائل الصوتية وإجراء المكالمات التفاعلية.",
        required: Boolean = true
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.RECORD_AUDIO",
        title = title,
        description = description,
        required = required
    )

    public fun readContacts(
        title: String = "جهات الاتصال",
        description: String = "مطلوب لعرض جهات اتصالك وتسهيل التواصل ومشاركة المحتوى.",
        required: Boolean = false
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.READ_CONTACTS",
        title = title,
        description = description,
        required = required
    )

    public fun readMediaImages(
        title: String = "الصور والوسائط",
        description: String = "مطلوب لاختيار الصور ومقاطع الفيديو من معرض هاتفك.",
        required: Boolean = true
    ): PermissionItemUiModel = PermissionItemUiModel(
        id = "android.permission.READ_MEDIA_IMAGES",
        title = title,
        description = description,
        required = required
    )
}
