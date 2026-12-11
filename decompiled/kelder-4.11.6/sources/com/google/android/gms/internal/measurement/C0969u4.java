package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0969u4 extends AbstractC0863j0 {
    private static final C0969u4 zze;
    private static volatile I0 zzf;
    private InterfaceC0956t0 zzb = L0.f7017W;

    static {
        C0969u4 c0969u4 = new C0969u4();
        zze = c0969u4;
        AbstractC0863j0.o(C0969u4.class, c0969u4);
    }

    public static C0942r4 u() {
        return (C0942r4) zze.j();
    }

    public static C0969u4 v() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C0960t4.class});
        }
        if (i6 == 3) {
            return new C0969u4();
        }
        if (i6 == 4) {
            return new C0942r4(zze);
        }
        if (i6 == 5) {
            return zze;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzf;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0969u4.class) {
            try {
                i02 = zzf;
                if (i02 == null) {
                    i02 = new C0853i0(zze);
                    zzf = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final List t() {
        return this.zzb;
    }

    public final void w(ArrayList arrayList) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzb;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzb = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(arrayList, this.zzb);
    }
}
