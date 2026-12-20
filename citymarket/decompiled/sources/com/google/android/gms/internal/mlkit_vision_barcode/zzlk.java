package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.datatransport.Priority;

/* loaded from: classes.dex */
final /* synthetic */ class zzlk {
    static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[Priority.values().length];
        zza = iArr;
        try {
            iArr[Priority.HIGHEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zza[Priority.VERY_LOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zza[Priority.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
