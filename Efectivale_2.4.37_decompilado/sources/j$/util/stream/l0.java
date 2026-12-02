package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class l0 extends p0 implements h5 {

    /* renamed from: b, reason: collision with root package name */
    public final DoubleConsumer f12701b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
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

    public l0(DoubleConsumer doubleConsumer, boolean z6) {
        super(z6);
        this.f12701b = doubleConsumer;
    }

    @Override // j$.util.stream.p0, j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12701b.accept(d6);
    }
}
