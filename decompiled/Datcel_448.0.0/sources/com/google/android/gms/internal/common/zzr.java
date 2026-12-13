package com.google.android.gms.internal.common;

import java.util.Objects;

/* loaded from: classes.dex */
public final class zzr {
    public static final CharSequence zza(Object obj, String str) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
