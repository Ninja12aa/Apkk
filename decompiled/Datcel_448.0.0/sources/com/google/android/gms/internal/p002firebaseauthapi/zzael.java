package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import u3.g;

/* loaded from: classes.dex */
public final class zzael {
    private static Boolean zza;

    public static boolean zza(Context context) {
        if (zza == null) {
            int c3 = g.f16544b.c(context, 12451000);
            zza = Boolean.valueOf(c3 == 0 || c3 == 2);
        }
        return zza.booleanValue();
    }
}
