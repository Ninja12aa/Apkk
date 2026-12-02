package kotlin.time;

import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class e {
    public static final long a(long j6, d dVar, d dVar2) {
        h.f(dVar, "sourceUnit");
        h.f(dVar2, "targetUnit");
        return dVar2.b().convert(j6, dVar.b());
    }

    public static final long b(long j6, d dVar, d dVar2) {
        h.f(dVar, "sourceUnit");
        h.f(dVar2, "targetUnit");
        return dVar2.b().convert(j6, dVar.b());
    }
}
