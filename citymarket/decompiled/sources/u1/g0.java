package u1;

import v1.c;

/* loaded from: classes.dex */
public class g0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f34390a = new g0();

    private g0() {
    }

    @Override // u1.n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x1.d a(v1.c cVar, float f10) {
        boolean z10 = cVar.p() == c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.b();
        }
        float h10 = (float) cVar.h();
        float h11 = (float) cVar.h();
        while (cVar.f()) {
            cVar.w();
        }
        if (z10) {
            cVar.d();
        }
        return new x1.d((h10 / 100.0f) * f10, (h11 / 100.0f) * f10);
    }
}
