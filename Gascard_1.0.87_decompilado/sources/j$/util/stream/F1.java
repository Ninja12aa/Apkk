package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class F1 extends J1 implements A2 {

    /* renamed from: h, reason: collision with root package name */
    public final double[] f10939h;

    public F1(Spliterator spliterator, N1 n12, double[] dArr) {
        super(spliterator, n12, dArr.length);
        this.f10939h = dArr;
    }

    public F1(F1 f12, Spliterator spliterator, long j, long j6) {
        super(f12, spliterator, j, j6, f12.f10939h.length);
        this.f10939h = f12.f10939h;
    }

    @Override // j$.util.stream.J1
    public final J1 a(Spliterator spliterator, long j, long j6) {
        return new F1(this, spliterator, j, j6);
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        int i6 = this.f10973f;
        if (i6 >= this.f10974g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10973f));
        }
        double[] dArr = this.f10939h;
        this.f10973f = i6 + 1;
        dArr[i6] = d6;
    }
}
