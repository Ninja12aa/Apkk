package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import android.app.Application;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzcp extends i implements p {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcp(Application application, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzcp(this.zzb, this.zzc, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcp) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f168a;
        int i9 = this.zza;
        p8.a.B(obj);
        if (i9 != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzcq.zzd(application, str, this);
        return zzd == aVar ? aVar : zzd;
    }
}
