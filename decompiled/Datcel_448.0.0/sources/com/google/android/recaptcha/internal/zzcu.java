package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzcu extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcv zzb;
    int zzc;
    zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcu(zzcv zzcvVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzcvVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzj;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzj = this.zzb.zzj(null, 0, null, this);
        return zzj;
    }
}
