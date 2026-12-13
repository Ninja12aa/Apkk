package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzdj extends c {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdt zzc;
    int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdj(zzdt zzdtVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzc = zzdtVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzv;
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        zzv = this.zzc.zzv(null, 0L, this);
        return zzv;
    }
}
