package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class m3 extends q3 implements h5 {

    /* renamed from: h, reason: collision with root package name */
    public final double[] f12724h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    public m3(j$.util.i1 i1Var, u3 u3Var, double[] dArr) {
        super(i1Var, u3Var, dArr.length);
        this.f12724h = dArr;
    }

    public m3(m3 m3Var, j$.util.i1 i1Var, long j6, long j7) {
        super(m3Var, i1Var, j6, j7, m3Var.f12724h.length);
        this.f12724h = m3Var.f12724h;
    }

    @Override // j$.util.stream.q3
    public final q3 a(j$.util.i1 i1Var, long j6, long j7) {
        return new m3(this, i1Var, j6, j7);
    }

    @Override // j$.util.stream.q3, j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        int i6 = this.f12777f;
        if (i6 >= this.f12778g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f12777f));
        }
        double[] dArr = this.f12724h;
        this.f12777f = i6 + 1;
        dArr[i6] = d6;
    }
}
