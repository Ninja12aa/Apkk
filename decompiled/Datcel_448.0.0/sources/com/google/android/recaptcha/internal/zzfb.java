package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzfb extends i implements p {
    final /* synthetic */ zzff zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzto zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzff zzffVar, String str, zzto zztoVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zza = zzffVar;
        this.zzb = str;
        this.zzc = zztoVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzfb(this.zza, this.zzb, this.zzc, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzey zzg;
        a aVar = a.f168a;
        p8.a.B(obj);
        try {
            if (!zzff.zzb(this.zza).zzb(this.zzb)) {
                throw new zzbd(zzbb.zzc, zzba.zzQ, null);
            }
            zzg = this.zza.zzg();
            return zzg.zza(this.zzb, this.zzc);
        } catch (zzbd e9) {
            throw e9;
        } catch (Exception e10) {
            throw new zzbd(zzbb.zzb, zzba.zzaw, e10.getMessage());
        }
    }
}
