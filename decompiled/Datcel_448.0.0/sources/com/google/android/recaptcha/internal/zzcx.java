package com.google.android.recaptcha.internal;

import A7.a;
import B7.c;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzcx extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcx(zzdc zzdcVar, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = zzdcVar;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object mo3executegIAlus = this.zzb.mo3executegIAlus(null, this);
        return mo3executegIAlus == a.f168a ? mo3executegIAlus : new C1498g(mo3executegIAlus);
    }
}
