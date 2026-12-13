package com.google.crypto.tink.internal;

/* loaded from: classes.dex */
public abstract class b {
    static {
        new JsonParser$JsonElementTypeAdapter(0);
    }

    public static boolean a(String str) {
        int length = str.length();
        int i9 = 0;
        while (i9 != length) {
            char charAt = str.charAt(i9);
            int i10 = i9 + 1;
            if (!Character.isSurrogate(charAt)) {
                i9 = i10;
            } else {
                if (Character.isLowSurrogate(charAt) || i10 == length || !Character.isLowSurrogate(str.charAt(i10))) {
                    return false;
                }
                i9 += 2;
            }
        }
        return true;
    }
}
