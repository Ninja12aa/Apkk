package io.sentry.util;

/* loaded from: classes4.dex */
public final class Platform {
    static boolean isAndroid;
    static boolean isJavaNinePlus;

    static {
        try {
            isAndroid = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            isAndroid = false;
        }
        if (isAndroid) {
            isJavaNinePlus = false;
            return;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                isJavaNinePlus = Double.parseDouble(property) >= 9.0d;
            } else {
                isJavaNinePlus = false;
            }
        } catch (Throwable unused2) {
            isJavaNinePlus = false;
        }
    }

    public static boolean isAndroid() {
        return isAndroid;
    }

    public static boolean isJvm() {
        return !isAndroid;
    }

    public static boolean isJavaNinePlus() {
        return isJavaNinePlus;
    }
}
