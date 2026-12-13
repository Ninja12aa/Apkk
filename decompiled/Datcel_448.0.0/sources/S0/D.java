package S0;

import java.util.Objects;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;

/* loaded from: classes.dex */
public final class D extends AbstractC0275z {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f5886e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Object f5887c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5888d;

    public D(AbstractC1352O abstractC1352O, Object obj, Object obj2) {
        super(abstractC1352O);
        this.f5887c = obj;
        this.f5888d = obj2;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final int b(Object obj) {
        Object obj2;
        if (f5886e.equals(obj) && (obj2 = this.f5888d) != null) {
            obj = obj2;
        }
        return this.f6200b.b(obj);
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        this.f6200b.f(i9, c1350m, z8);
        if (Objects.equals(c1350m.f16781b, this.f5888d) && z8) {
            c1350m.f16781b = f5886e;
        }
        return c1350m;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final Object l(int i9) {
        Object l = this.f6200b.l(i9);
        return Objects.equals(l, this.f5888d) ? f5886e : l;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        this.f6200b.m(i9, c1351n, j9);
        if (Objects.equals(c1351n.f16789a, this.f5887c)) {
            c1351n.f16789a = C1351N.f16787q;
        }
        return c1351n;
    }
}
