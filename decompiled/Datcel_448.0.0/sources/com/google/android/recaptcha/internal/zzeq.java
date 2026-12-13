package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import java.util.Timer;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzeq extends i implements p {
    final /* synthetic */ zzes zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeq(zzes zzesVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zza = zzesVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzeq(this.zza, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeq) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzei zzeiVar;
        Timer timer;
        a aVar = a.f168a;
        p8.a.B(obj);
        zzes zzesVar = this.zza;
        synchronized (zzeo.class) {
            try {
                zzeiVar = zzesVar.zze;
                if (zzeiVar != null && zzeiVar.zzb() == 0) {
                    timer = zzes.zza;
                    if (timer != null) {
                        timer.cancel();
                    }
                    zzes.zza = null;
                }
                zzesVar.zzg();
            } catch (Throwable th) {
                throw th;
            }
        }
        return C1502k.f17666a;
    }
}
