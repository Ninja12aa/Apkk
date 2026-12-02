package kotlin.time;

import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j6) {
        return a.a((j6 << 1) + 1);
    }

    private static final long c(long j6) {
        return a.a(j6 << 1);
    }

    public static final long d(int i6, d dVar) {
        h.f(dVar, "unit");
        if (dVar.compareTo(d.f13399h) <= 0) {
            return c(e.b(i6, dVar, d.f13396e));
        }
        return e(i6, dVar);
    }

    public static final long e(long j6, d dVar) {
        h.f(dVar, "unit");
        d dVar2 = d.f13396e;
        long b7 = e.b(4611686018426999999L, dVar2, dVar);
        if ((-b7) <= j6 && j6 <= b7) {
            return c(e.b(j6, dVar, dVar2));
        }
        return b(v5.d.f(e.a(j6, dVar, d.f13398g), -4611686018427387903L, 4611686018427387903L));
    }
}
