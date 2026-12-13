package com.google.android.gms.internal.p002firebaseauthapi;

import B2.v;

/* loaded from: classes.dex */
final class zzag {
    public static int zza(int i9, String str) {
        if (i9 >= 0) {
            return i9;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i9);
    }

    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(v.k("null value in entry: ", String.valueOf(obj), "=null"));
        }
    }
}
