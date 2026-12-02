package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class m0 extends p0 implements i5 {

    /* renamed from: b, reason: collision with root package name */
    public final IntConsumer f12721b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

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

    public m0(IntConsumer intConsumer, boolean z6) {
        super(z6);
        this.f12721b = intConsumer;
    }

    @Override // j$.util.stream.p0, j$.util.stream.k5
    public final void accept(int i6) {
        this.f12721b.accept(i6);
    }
}
