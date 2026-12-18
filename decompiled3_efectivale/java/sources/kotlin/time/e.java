package kotlin.time;

import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
