package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2397v;
import java.util.UUID;
import java.util.function.Consumer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ef extends Ff {
    public Ef() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.Ff
    public final Mf a(String str, zzze zzzeVar) {
        boolean z10;
        Vf vfN0;
        Pf pf = Of.f17624e;
        zzzeVar.getClass();
        Uf ufB = Cf.b();
        Vf vf = ufB.f17749b;
        final Exception exc = null;
        if (vf == Kf.f17535g) {
            Cf.a(ufB, null);
            z10 = true;
            vf = null;
        } else {
            z10 = false;
        }
        if (vf == null) {
            final UUID uuidB = Df.f17367c.b();
            String strA = AbstractC1836qf.a(uuidB);
            C1903uf c1903uf = Hf.f17476g;
            AbstractC2397v abstractC2397v = (AbstractC2397v) Cf.f17330a.get();
            if (!abstractC2397v.isEmpty()) {
                abstractC2397v.forEach(new Consumer(uuidB, exc) { // from class: com.google.android.gms.internal.measurement.If
                    @Override // java.util.function.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        ((Wf) obj).zza();
                    }
                });
            }
            vfN0 = new Jf(uuidB, strA, str, pf, c1903uf, false, false, ufB);
        } else {
            vfN0 = vf instanceof InterfaceC1920vf ? ((InterfaceC1920vf) vf).n0(str, pf, false, ufB) : vf.O(str, pf, ufB);
        }
        Cf.a(ufB, vfN0);
        return new Mf(vfN0, z10);
    }
}
