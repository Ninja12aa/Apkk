package com.google.firebase.platforminfo;

import F4.c;

/* loaded from: classes.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            c.f1642T.getClass();
            return "2.3.10";
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
