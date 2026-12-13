package com.google.android.recaptcha.internal;

import B7.c;
import com.google.android.recaptcha.RecaptchaAction;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzed extends c {
    double zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzef zzc;
    int zzd;
    zzef zze;
    String zzf;
    RecaptchaAction zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzed(zzef zzefVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzc = zzefVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zza(null, null, 0L, this);
    }
}
