package j$.util.stream;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class s1 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final j$.util.concurrent.t f12799j;

    public s1(j$.util.concurrent.t tVar, a aVar, j$.util.i1 i1Var) {
        super(aVar, i1Var);
        this.f12799j = tVar;
    }

    public s1(s1 s1Var, j$.util.i1 i1Var) {
        super(s1Var, i1Var);
        this.f12799j = s1Var.f12799j;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new s1(this, i1Var);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        u3 u3Var = this.f12590a;
        q1 q1Var = (q1) ((Supplier) this.f12799j.f12434c).get();
        u3Var.E0(this.f12591b, q1Var);
        boolean z6 = q1Var.f12771b;
        if (z6 == ((r1) this.f12799j.f12433b).f12790b) {
            Boolean valueOf = Boolean.valueOf(z6);
            AtomicReference atomicReference = this.f12552h;
            while (!atomicReference.compareAndSet(null, valueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return Boolean.valueOf(!((r1) this.f12799j.f12433b).f12790b);
    }
}
