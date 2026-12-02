package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class c7 extends f7 implements DoubleConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final double[] f12586c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    public c7(int i6) {
        this.f12586c = new double[i6];
    }

    @Override // j$.util.stream.f7
    public final void a(Object obj, long j6) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i6 = 0; i6 < j6; i6++) {
            doubleConsumer.accept(this.f12586c[i6]);
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        int i6 = this.f12625b;
        this.f12625b = i6 + 1;
        this.f12586c[i6] = d6;
    }
}
