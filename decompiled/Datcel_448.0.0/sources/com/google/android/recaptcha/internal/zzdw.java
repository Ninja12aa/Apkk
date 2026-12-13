package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzdw extends c {
    long zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzec zzc;
    int zzd;
    zzec zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdw(zzec zzecVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzc = zzecVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzm;
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        zzm = this.zzc.zzm(0L, this);
        return zzm;
    }
}
