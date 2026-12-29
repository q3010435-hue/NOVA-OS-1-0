# NOVA OS 1.0 — نسخة تجريبية

هذا المشروع تطبيق Android مستقل بواجهة NOVA، وليس ROM ولا نظام تشغيل بديلًا. لا يغيّر ملفات النظام ولا يحتاج إلى فتح البوتلودر أو صلاحيات root.

## الموجود في النسخة الأولى
- شاشة رئيسية بتصميم NOVA.
- ساعة وتاريخ.
- اختصارات لفتح تطبيقات موجودة على الهاتف.
- صفحات Explore وSettings داخل التطبيق.
- تصميم داكن مناسب لشاشة الهاتف.

## بناء APK
المشروع يستخدم Android Gradle Plugin 8.6.1 وJava 17. افتح المشروع في Android Studio ثم اختر:
Build → Build Bundle(s) / APK(s) → Build APK(s)

ملف APK الناتج سيكون داخل:
`app/build/outputs/apk/debug/app-debug.apk`

يمكن أيضًا تشغيل البناء عبر GitHub Actions بعد رفع المشروع إلى مستودع GitHub؛ ملف workflow موجود في `.github/workflows/android.yml`.

## التثبيت
انقل `app-debug.apk` إلى الهاتف، وافتحه، واسمح بالتثبيت من هذا المصدر إذا طلب Android ذلك. لا تثبّت APK من مصادر غير موثوقة.
