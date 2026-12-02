package j$.util.stream;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.x3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1339x3 extends A3 implements DoubleConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final double[] f11328c;

    public C1339x3(int i6) {
        this.f11328c = new double[i6];
    }

    @Override // j$.util.stream.A3
    public final void a(Object obj, long j) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i6 = 0; i6 < j; i6++) {
            doubleConsumer.accept(this.f11328c[i6]);
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        double[] dArr = this.f11328c;
        int i6 = this.f10905b;
        this.f10905b = i6 + 1;
        dArr[i6] = d6;
    }
}
