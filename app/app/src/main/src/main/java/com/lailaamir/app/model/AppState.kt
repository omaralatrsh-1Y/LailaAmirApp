package com.lailaamir.app.model

import com.lailaamir.app.ui.theme.Persona

data class ChatMessage(
    val id: String,
    val sender: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: String
)

data class FeatureItem(
    val number: Int,
    val title: String,
    val category: String,
    val enabled: Boolean = true
)

data class AppState(
    val activePersona: Persona = Persona.LAILA,
    val currentRoute: String = "home",
    val messages: List<ChatMessage> = emptyList(),
    val memoryNotes: List<String> = listOf("تفضيل العربية", "الثيم الليلي الأسود"),
    val voiceEnabled: Boolean = true,
    val cameraReady: Boolean = true,
    val vpnConnected: Boolean = false,
    val autoModeEnabled: Boolean = true,
    val selfImproveScore: Int = 92,
    val features: List<FeatureItem> = defaultFeatures()
)

fun defaultFeatures(): List<FeatureItem> = listOf(
    FeatureItem(1, "شخصية ليلى (أسود/أحمر)", "الهوية"),
    FeatureItem(2, "شخصية أمير (أسود/أزرق)", "الهوية"),
    FeatureItem(3, "تبديل فوري بين الشخصيتين", "الهوية"),
    FeatureItem(4, "واجهة رئيسية فخمة", "الواجهة"),
    FeatureItem(5, "شريط تنقل سفلي ذكي", "الواجهة"),
    FeatureItem(6, "دعم RTL واللغة العربية", "الواجهة"),
    FeatureItem(7, "محادثة فورية متعددة السياق", "المحادثة"),
    FeatureItem(8, "سجل محادثات محفوظ", "المحادثة"),
    FeatureItem(9, "ذاكرة طويلة المدى", "الذاكرة"),
    FeatureItem(10, "إدارة الملاحظات والتفضيلات", "الذاكرة"),
    FeatureItem(11, "الإدخال الصوتي المباشر", "الصوت"),
    FeatureItem(12, "القراءة الصوتية للردود", "الصوت"),
    FeatureItem(13, "تحليل الكاميرا المباشر", "الكاميرا"),
    FeatureItem(14, "التقاط وفحص الصور", "الكاميرا"),
    FeatureItem(15, "قراءة وتحليل الملفات", "الملفات"),
    FeatureItem(16, "تلخيص المستندات", "الملفات"),
    FeatureItem(17, "البحث الذكي في الويب", "البحث"),
    FeatureItem(18, "جلب المصادر والروابط", "البحث"),
    FeatureItem(19, "التحكم بإعدادات الجهاز", "الجهاز"),
    FeatureItem(20, "إدارة الصلاحيات والتنبيهات", "الجهاز"),
    FeatureItem(21, "مساعد كتابة الأكواد", "البرمجة"),
    FeatureItem(22, "مراجعة وتصحيح الأخطاء", "البرمجة"),
    FeatureItem(23, "قواعد الأتمتة اليومية", "الأتمتة"),
    FeatureItem(24, "تشغيل المهام المجدولة", "الأتمتة"),
    FeatureItem(25, "متجر المهارات والإضافات", "المهارات"),
    FeatureItem(26, "تفعيل/تعطيل المهارات", "المهارات"),
    FeatureItem(27, "وحدة VPN وحماية الاتصال", "الشبكة"),
    FeatureItem(28, "مراقبة حالة الشبكة", "الشبكة"),
    FeatureItem(29, "التحسين الذاتي وتقييم الأداء", "التطوير"),
    FeatureItem(30, "سجل التحديثات الذكية", "التطوير"),
    FeatureItem(31, "إعدادات بناء APK", "البناء"),
    FeatureItem(32, "تصدير ومشاركة النسخة", "البناء")
)
