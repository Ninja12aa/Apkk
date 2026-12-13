package com.google.android.recaptcha.internal;

import Q7.E;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzcq {
    private static zzcv zza;

    public static final zzcv zza(Application application) {
        zzcv zzcvVar = zza;
        if (zzcvVar == null) {
            zzcvVar = new zzcv(application);
        }
        if (zza == null) {
            zza = zzcvVar;
        }
        return zzcvVar;
    }

    public static final Object zzb(Application application, String str, long j9, InterfaceC1572f interfaceC1572f) {
        return zzcv.zzh(zza(application), str, j9, null, null, null, interfaceC1572f, 28, null);
    }

    public static final Task zzc(Application application, String str, long j9) {
        return zzas.zza(E.c(zza(application).zzd().zza(), new zzco(application, str, j9, null)));
    }

    public static final Object zzd(Application application, String str, InterfaceC1572f interfaceC1572f) {
        Object zzh;
        zzh = zzcv.zzh(r0, str, 0L, null, zza(application).zzf, zzch.zzb, interfaceC1572f, 2, null);
        return zzh;
    }

    public static final Task zze(Application application, String str) {
        return zzas.zza(E.c(zza(application).zzd().zza(), new zzcp(application, str, null)));
    }
}
