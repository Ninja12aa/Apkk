package com.google.android.recaptcha.internal;

import A7.a;
import B7.c;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzq extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzv zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzq(zzv zzvVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzvVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object zzf = this.zzb.zzf(null, this);
        return zzf == a.f168a ? zzf : new C1498g(zzf);
    }
}
