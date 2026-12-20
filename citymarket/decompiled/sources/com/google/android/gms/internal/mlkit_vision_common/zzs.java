package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public final class zzs {
    static Object zza(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append("at index ");
        sb2.append(i10);
        throw new NullPointerException(sb2.toString());
    }
}
