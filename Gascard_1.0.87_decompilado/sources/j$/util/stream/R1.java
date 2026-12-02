package j$.util.stream;

import java.util.function.DoubleBinaryOperator;

/* loaded from: classes2.dex */
public final class R1 implements InterfaceC1264i2, A2 {

    /* renamed from: a, reason: collision with root package name */
    public double f11032a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f11033b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DoubleBinaryOperator f11034c;

    public R1(double d6, DoubleBinaryOperator doubleBinaryOperator) {
        this.f11033b = d6;
        this.f11034c = doubleBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        accept(((R1) interfaceC1264i2).f11032a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11032a = this.f11033b;
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11032a = this.f11034c.applyAsDouble(this.f11032a, d6);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Double.valueOf(this.f11032a);
    }
}
