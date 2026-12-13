package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.B;
import Q7.C;
import Q7.InterfaceC0226g0;
import java.util.List;
import x7.C1502k;
import y7.g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzfq extends i implements p {
    int zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzft zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfq(zzgd zzgdVar, List list, zzft zzftVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = zzgdVar;
        this.zzc = list;
        this.zzd = zzftVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        zzfq zzfqVar = new zzfq(this.zzb, this.zzc, this.zzd, interfaceC1572f);
        zzfqVar.zze = obj;
        return zzfqVar;
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        a aVar = a.f168a;
        int i9 = this.zza;
        C1502k c1502k = C1502k.f17666a;
        p8.a.B(obj);
        if (i9 != 0) {
            return c1502k;
        }
        C c3 = (C) this.zze;
        while (true) {
            zzgd zzgdVar = this.zzb;
            if (zzgdVar.zza() < 0) {
                break;
            }
            if (zzgdVar.zza() < this.zzc.size()) {
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) c3.a().get(B.f5504b);
                if (!(interfaceC0226g0 != null ? interfaceC0226g0.isActive() : true)) {
                    break;
                }
                zzuf zzufVar = (zzuf) this.zzc.get(this.zzb.zza());
                try {
                    zzft.zzf(this.zzd, zzufVar, this.zzb);
                } catch (Exception e9) {
                    zzufVar.zzk();
                    new Integer(zzufVar.zzg());
                    g.T(zzufVar.zzj(), null, null, null, new zzfp(this.zzd), 31);
                    zzft zzftVar = this.zzd;
                    zzgd zzgdVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzftVar.zzh(e9, zzgdVar2, this);
                    if (zzh == aVar) {
                        return aVar;
                    }
                }
            } else {
                break;
            }
        }
        return c1502k;
    }
}
