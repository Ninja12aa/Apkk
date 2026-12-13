package com.google.android.recaptcha.internal;

import I7.a;
import android.app.Application;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class zziw extends l implements a {
    public static final zziw zza = new zziw();

    public zziw() {
        super(0);
    }

    @Override // I7.a
    public final Object invoke() {
        int i9 = zzav.zza;
        Object zzb = zzau.zza().zzb(735120228);
        if (zzb != null) {
            return (Application) zzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
