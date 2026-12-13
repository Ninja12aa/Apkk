package com.google.android.recaptcha;

import A7.a;
import B7.c;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.zzb = recaptcha;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object m1getClientBWLJW6A = this.zzb.m1getClientBWLJW6A(null, null, 0L, this);
        return m1getClientBWLJW6A == a.f168a ? m1getClientBWLJW6A : new C1498g(m1getClientBWLJW6A);
    }
}
