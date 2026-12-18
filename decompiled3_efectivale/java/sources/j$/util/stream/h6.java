package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class h6 extends v5 {

    /* renamed from: c, reason: collision with root package name */
    public double[] f12642c;

    /* renamed from: d, reason: collision with root package name */
    public int f12643d;

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12642c = new double[(int) j6];
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f12642c, 0, this.f12643d);
        long j6 = this.f12643d;
        k5 k5Var = this.f12599a;
        k5Var.c(j6);
        if (!this.f12859b) {
            while (i6 < this.f12643d) {
                k5Var.accept(this.f12642c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f12643d && !k5Var.e()) {
                k5Var.accept(this.f12642c[i6]);
                i6++;
            }
        }
        k5Var.end();
        this.f12642c = null;
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        double[] dArr = this.f12642c;
        int i6 = this.f12643d;
        this.f12643d = i6 + 1;
        dArr[i6] = d6;
    }
}
