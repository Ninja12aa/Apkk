package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class a4 implements p4, h5 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12546a;

    /* renamed from: b, reason: collision with root package name */
    public double f12547b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DoubleBinaryOperator f12548c;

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

    public a4(DoubleBinaryOperator doubleBinaryOperator) {
        this.f12548c = doubleBinaryOperator;
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        a4 a4Var = (a4) p4Var;
        if (a4Var.f12546a) {
            return;
        }
        accept(a4Var.f12547b);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12546a = true;
        this.f12547b = 0.0d;
    }

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f12546a) {
            this.f12546a = false;
            this.f12547b = d6;
        } else {
            this.f12547b = this.f12548c.applyAsDouble(this.f12547b, d6);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f12546a ? j$.util.d0.f12447c : new j$.util.d0(this.f12547b);
    }
}
