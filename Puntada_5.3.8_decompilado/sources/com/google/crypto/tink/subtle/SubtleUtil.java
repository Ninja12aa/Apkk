package com.google.crypto.tink.subtle;

/* loaded from: classes2.dex */
public abstract class SubtleUtil {
    public static boolean isAndroid() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }
}
