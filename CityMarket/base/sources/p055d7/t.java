package p055d7;

import V6.e;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MutablePrimitiveRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f26552b = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<D> f26553a = new AtomicReference<>(new D(new D.a(0), 0));

    public final <KeyT extends e, PrimitiveT> PrimitiveT a(KeyT keyt, Class<PrimitiveT> cls) {
        return (PrimitiveT) this.f26553a.get().a(keyt, cls);
    }

    public final synchronized <KeyT extends e, PrimitiveT> void b(C<KeyT, PrimitiveT> c10) {
        D.a aVar = new D.a(this.f26553a.get(), 0);
        aVar.a(c10);
        this.f26553a.set(new D(aVar, 0));
    }

    public final synchronized <InputPrimitiveT, WrapperPrimitiveT> void c(E<InputPrimitiveT, WrapperPrimitiveT> e10) {
        D.a aVar = new D.a(this.f26553a.get(), 0);
        aVar.b(e10);
        this.f26553a.set(new D(aVar, 0));
    }
}
