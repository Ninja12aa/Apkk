package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class n0 extends p0 implements j5 {

    /* renamed from: b, reason: collision with root package name */
    public final LongConsumer f12734b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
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

    public n0(LongConsumer longConsumer, boolean z6) {
        super(z6);
        this.f12734b = longConsumer;
    }

    @Override // j$.util.stream.p0, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12734b.accept(j6);
    }
}
