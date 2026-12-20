package com.google.firebase.platforminfo;

import n9.f;

/* loaded from: classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return f.f31747f.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
