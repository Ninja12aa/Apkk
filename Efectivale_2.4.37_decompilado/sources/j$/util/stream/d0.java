package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class d0 extends i0 implements h5 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f12596c;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f12597d;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.i0, j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        n(Double.valueOf(d6));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f12650a) {
            return new j$.util.d0(((Double) this.f12651b).doubleValue());
        }
        return null;
    }

    static {
        a7 a7Var = a7.DOUBLE_VALUE;
        j$.time.format.a aVar = new j$.time.format.a(28);
        j$.time.format.a aVar2 = new j$.time.format.a(29);
        j$.util.d0 d0Var = j$.util.d0.f12447c;
        f12596c = new c0(true, a7Var, d0Var, aVar, aVar2);
        f12597d = new c0(false, a7Var, d0Var, new j$.time.format.a(28), new j$.time.format.a(29));
    }
}
