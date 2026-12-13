package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzix extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;
    zzja zzd;
    String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzix(zzja zzjaVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzjaVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzG;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzG = this.zzb.zzG(null, this);
        return zzG;
    }
}
