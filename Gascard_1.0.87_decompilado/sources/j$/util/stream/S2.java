package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class S2 extends O2 {

    /* renamed from: c, reason: collision with root package name */
    public C1260h3 f11043c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.h3] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void f(long j) {
        ?? r02;
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j <= 0) {
            r02 = new AbstractC1290n3();
        } else {
            r02 = new AbstractC1290n3((int) j);
        }
        this.f11043c = r02;
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void end() {
        double[] dArr = (double[]) this.f11043c.e();
        Arrays.sort(dArr);
        this.f11312a.f(dArr.length);
        int i6 = 0;
        if (!this.f11013b) {
            int length = dArr.length;
            while (i6 < length) {
                this.f11312a.accept(dArr[i6]);
                i6++;
            }
        } else {
            int length2 = dArr.length;
            while (i6 < length2) {
                double d6 = dArr[i6];
                if (this.f11312a.h()) {
                    break;
                }
                this.f11312a.accept(d6);
                i6++;
            }
        }
        this.f11312a.end();
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11043c.accept(d6);
    }
}
