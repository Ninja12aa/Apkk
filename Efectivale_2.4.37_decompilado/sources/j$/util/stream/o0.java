package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class o0 extends p0 {

    /* renamed from: b, reason: collision with root package name */
    public final Consumer f12746b;

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // j$.util.stream.f8
    public final Object f(a aVar, j$.util.i1 i1Var) {
        aVar.E0(i1Var, this);
        return null;
    }

    @Override // j$.util.stream.f8
    public final /* bridge */ /* synthetic */ Object j(u3 u3Var, j$.util.i1 i1Var) {
        a(u3Var, i1Var);
        return null;
    }

    public o0(Consumer consumer, boolean z6) {
        super(z6);
        this.f12746b = consumer;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12746b.n(obj);
    }
}
