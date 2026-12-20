package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2397v;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Hf extends AbstractC1836qf implements InterfaceC1920vf {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1903uf f17476g = new C1903uf();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Exception f17477f;

    private Hf(UUID uuid, String str, Exception exc, boolean z10, Uf uf) {
        super("<missing root>", uuid, str, uf);
        this.f17477f = exc;
    }

    public static Hf b(Uf uf) {
        final UUID uuidB = Df.f17367c.b();
        String strA = AbstractC1836qf.a(uuidB);
        AbstractC2397v abstractC2397v = (AbstractC2397v) Cf.f17330a.get();
        if (!abstractC2397v.isEmpty()) {
            final Exception exc = null;
            abstractC2397v.forEach(new Consumer(uuidB, exc) { // from class: com.google.android.gms.internal.measurement.Gf
                @Override // java.util.function.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    C1903uf c1903uf = Hf.f17476g;
                    ((Wf) obj).zza();
                }
            });
        }
        return new Hf(uuidB, strA, f17476g, false, uf);
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Vf O(String str, Pf pf, Uf uf) {
        AtomicReference atomicReference = Cf.f17330a;
        return n0(str, pf, true, uf);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1920vf
    public final Jf n0(String str, Pf pf, boolean z10, Uf uf) {
        if (z10) {
            AtomicReference atomicReference = Cf.f17330a;
        }
        return new Jf(str, this, pf, z10, uf);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1920vf
    public final Exception zzf() {
        return this.f17477f;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Pf zzh() {
        return Of.f17624e;
    }
}
