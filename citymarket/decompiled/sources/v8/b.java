package v8;

import aa.k;
import aa.l;

/* loaded from: classes3.dex */
public abstract class b {

    static final class a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f34816b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f34817c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(double d10, float f10) {
            super(1);
            this.f34816b = d10;
            this.f34817c = f10;
        }

        public final boolean a(m8.f fVar) {
            k.g(fVar, "it");
            return ((double) Math.abs(this.f34817c - fVar.c())) <= this.f34816b;
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            return Boolean.valueOf(a((m8.f) obj));
        }
    }

    public static final z9.l a(float f10, z9.l lVar, double d10) {
        k.g(lVar, "selector");
        if (d10 < 0.0d || d10 > 1.0d) {
            throw new IllegalArgumentException("Tolerance must be between 0.0 and 1.0.");
        }
        return j.b(lVar, new a((f10 * d10) + 1.0E-4d, f10));
    }

    public static /* synthetic */ z9.l b(float f10, z9.l lVar, double d10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d10 = 0.0d;
        }
        return a(f10, lVar, d10);
    }
}
