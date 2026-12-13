package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzak extends c {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzan zzc;
    int zzd;
    zzan zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzak(zzan zzanVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzc = zzanVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zze(this);
    }
}
