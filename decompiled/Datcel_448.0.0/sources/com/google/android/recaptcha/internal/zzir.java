package com.google.android.recaptcha.internal;

import A7.a;
import B7.c;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzir extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(zzja zzjaVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzjaVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object zzh = this.zzb.zzh(null, this);
        return zzh == a.f168a ? zzh : new C1498g(zzh);
    }
}
