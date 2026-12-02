package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class J0 extends AbstractC1236d {
    public final j$.time.format.u j;

    public J0(j$.time.format.u uVar, AbstractC1231c abstractC1231c, Spliterator spliterator) {
        super(abstractC1231c, spliterator);
        this.j = uVar;
    }

    public J0(J0 j02, Spliterator spliterator) {
        super(j02, spliterator);
        this.j = j02.j;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new J0(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        N1 n12 = this.f11160a;
        H0 h0 = (H0) ((Supplier) this.j.f10640b).get();
        n12.M(this.f11161b, h0);
        boolean z3 = h0.f10951b;
        if (z3 == ((I0) this.j.f10639a).f10960b) {
            Boolean valueOf = Boolean.valueOf(z3);
            AtomicReference atomicReference = this.f11135h;
            while (!atomicReference.compareAndSet(null, valueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // j$.util.stream.AbstractC1236d
    public final Object h() {
        return Boolean.valueOf(!((I0) this.j.f10639a).f10960b);
    }
}
