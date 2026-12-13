package com.google.android.gms.internal.fido;

import h.e;

/* loaded from: classes.dex */
public final class zzbq {
    public static Object zza(Object obj, int i9) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(e.i(i9, "at index "));
    }

    public static Object[] zzb(Object[] objArr, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            zza(objArr[i10], i10);
        }
        return objArr;
    }
}
