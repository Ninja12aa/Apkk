package j$.util.stream;

import java.util.function.Predicate;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class c0 implements f8 {

    /* renamed from: a, reason: collision with root package name */
    public final int f12575a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12576b;

    /* renamed from: c, reason: collision with root package name */
    public final Predicate f12577c;

    /* renamed from: d, reason: collision with root package name */
    public final Supplier f12578d;

    public c0(boolean z6, a7 a7Var, Object obj, Predicate predicate, Supplier supplier) {
        this.f12575a = (z6 ? 0 : z6.f12917r) | z6.f12920u;
        this.f12576b = obj;
        this.f12577c = predicate;
        this.f12578d = supplier;
    }

    @Override // j$.util.stream.f8
    public final int w() {
        return this.f12575a;
    }

    @Override // j$.util.stream.f8
    public final Object f(a aVar, j$.util.i1 i1Var) {
        g8 g8Var = (g8) this.f12578d.get();
        aVar.E0(i1Var, g8Var);
        Object obj = g8Var.get();
        return obj != null ? obj : this.f12576b;
    }

    @Override // j$.util.stream.f8
    public final Object j(u3 u3Var, j$.util.i1 i1Var) {
        a aVar = (a) u3Var;
        return new j0(this, z6.ORDERED.k(aVar.f12535m), aVar, i1Var).invoke();
    }
}
