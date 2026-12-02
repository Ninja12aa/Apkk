package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class z5 extends v5 {

    /* renamed from: c, reason: collision with root package name */
    public n6 f12904c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.n6] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        ?? r02;
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j6 <= 0) {
            r02 = new t6();
        } else {
            r02 = new t6((int) j6);
        }
        this.f12904c = r02;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void end() {
        double[] dArr = (double[]) this.f12904c.b();
        Arrays.sort(dArr);
        long length = dArr.length;
        k5 k5Var = this.f12602a;
        k5Var.c(length);
        int i6 = 0;
        if (!this.f12862b) {
            int length2 = dArr.length;
            while (i6 < length2) {
                k5Var.accept(dArr[i6]);
                i6++;
            }
        } else {
            int length3 = dArr.length;
            while (i6 < length3) {
                double d6 = dArr[i6];
                if (k5Var.e()) {
                    break;
                }
                k5Var.accept(d6);
                i6++;
            }
        }
        k5Var.end();
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12904c.accept(d6);
    }
}
