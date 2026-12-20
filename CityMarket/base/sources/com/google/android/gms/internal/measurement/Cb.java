package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Cb extends O1 implements InterfaceC1823q2 {
    private static final Cb zzd;
    private C1721k2 zzb = C1721k2.f18110b;

    static {
        Cb cb2 = new Cb();
        zzd = cb2;
        O1.t(Cb.class, cb2);
    }

    private Cb() {
    }

    public static Cb z() {
        return zzd;
    }

    public final C1721k2 A() {
        C1721k2 c1721k2 = this.zzb;
        if (!c1721k2.f18111a) {
            this.zzb = c1721k2.c();
        }
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzd, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", C1704j2.a(zzaig.zzi, zzaig.zzk, Ab.z())});
        }
        if (i11 == 3) {
            return new Cb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Bb(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Cb.class);
    }

    public final Ab y(String str, Ab ab2) {
        Objects.requireNonNull(str);
        Ab ab3 = (Ab) this.zzb.get(str);
        return ab3 != null ? ab3 : ab2;
    }
}
