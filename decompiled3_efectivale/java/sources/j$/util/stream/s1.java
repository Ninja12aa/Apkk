package j$.util.stream;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class s1 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final j$.util.concurrent.t f12796j;

    public s1(j$.util.concurrent.t tVar, a aVar, j$.util.i1 i1Var) {
        super(aVar, i1Var);
        this.f12796j = tVar;
    }

    public s1(s1 s1Var, j$.util.i1 i1Var) {
        super(s1Var, i1Var);
        this.f12796j = s1Var.f12796j;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new s1(this, i1Var);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        u3 u3Var = this.f12587a;
        q1 q1Var = (q1) ((Supplier) this.f12796j.f12431c).get();
        u3Var.E0(this.f12588b, q1Var);
        boolean z6 = q1Var.f12768b;
        if (z6 == ((r1) this.f12796j.f12430b).f12787b) {
            Boolean valueOf = Boolean.valueOf(z6);
            AtomicReference atomicReference = this.f12549h;
            while (!atomicReference.compareAndSet(null, valueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return Boolean.valueOf(!((r1) this.f12796j.f12430b).f12787b);
    }
}
