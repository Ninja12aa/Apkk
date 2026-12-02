package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class j4 implements p4, i5 {

    /* renamed from: a, reason: collision with root package name */
    public int f12678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12679b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntBinaryOperator f12680c;

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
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
        d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    public j4(int i6, IntBinaryOperator intBinaryOperator) {
        this.f12679b = i6;
        this.f12680c = intBinaryOperator;
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        accept(((j4) p4Var).f12678a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12678a = this.f12679b;
    }

    @Override // j$.util.stream.k5
    public final void accept(int i6) {
        this.f12678a = this.f12680c.applyAsInt(this.f12678a, i6);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Integer.valueOf(this.f12678a);
    }
}
