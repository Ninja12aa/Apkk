package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.l;
import Q7.E;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzdy extends i implements l {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzec zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(long j9, zzec zzecVar, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.zzb = j9;
        this.zzc = zzecVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new zzdy(this.zzb, this.zzc, interfaceC1572f);
    }

    @Override // I7.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdy) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f168a;
        int i9 = this.zza;
        p8.a.B(obj);
        if (i9 == 0) {
            long j9 = this.zzb;
            zzdx zzdxVar = new zzdx(this.zzc, null);
            this.zza = 1;
            if (E.y(j9, zzdxVar, this) == aVar) {
                return aVar;
            }
        }
        return C1502k.f17666a;
    }
}
