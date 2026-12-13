package com.google.android.recaptcha.internal;

import B7.c;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzio extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;
    zzja zzd;
    String zze;
    String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzio(zzja zzjaVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzjaVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzF;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzF = this.zzb.zzF(null, this);
        return zzF;
    }
}
