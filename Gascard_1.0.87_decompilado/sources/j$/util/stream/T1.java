package j$.util.stream;

import j$.util.C1207e;
import java.util.function.DoubleBinaryOperator;

/* loaded from: classes2.dex */
public final class T1 implements InterfaceC1264i2, A2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11047a;

    /* renamed from: b, reason: collision with root package name */
    public double f11048b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DoubleBinaryOperator f11049c;

    public T1(DoubleBinaryOperator doubleBinaryOperator) {
        this.f11049c = doubleBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        T1 t12 = (T1) interfaceC1264i2;
        if (t12.f11047a) {
            return;
        }
        accept(t12.f11048b);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11047a = true;
        this.f11048b = 0.0d;
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f11047a) {
            this.f11047a = false;
            this.f11048b = d6;
        } else {
            this.f11048b = this.f11049c.applyAsDouble(this.f11048b, d6);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f11047a ? C1207e.f10881c : new C1207e(this.f11048b);
    }
}
