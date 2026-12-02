package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class c4 extends q4 implements p4, h5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f12582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjDoubleConsumer f12583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f12584d;

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12779a = this.f12584d.apply(this.f12779a, ((c4) p4Var).f12779a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12779a = this.f12582b.get();
    }

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12583c.accept(this.f12779a, d6);
    }

    public c4(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, n nVar) {
        this.f12582b = supplier;
        this.f12583c = objDoubleConsumer;
        this.f12584d = nVar;
    }
}
