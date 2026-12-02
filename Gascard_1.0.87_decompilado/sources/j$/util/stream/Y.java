package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public abstract class Y implements b4, c4 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11074a;

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    public Y(boolean z3) {
        this.f11074a = z3;
    }

    @Override // j$.util.stream.b4
    public final int e() {
        if (this.f11074a) {
            return 0;
        }
        return EnumC1324u3.f11293r;
    }

    @Override // j$.util.stream.b4
    public final Object d(N1 n12, Spliterator spliterator) {
        if (this.f11074a) {
            new Z(n12, spliterator, this).invoke();
            return null;
        }
        new C1222a0(n12, spliterator, n12.N(this)).invoke();
        return null;
    }

    @Override // j$.util.stream.b4
    public final Object a(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        abstractC1231c.o(spliterator, abstractC1231c.N(this));
        return null;
    }
}
