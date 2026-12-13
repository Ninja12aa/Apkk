package com.google.android.gms.internal.fido;

import B2.v;

/* loaded from: classes.dex */
final class zzas {
    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(v.k("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
