package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.b3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1230b3 extends O2 {

    /* renamed from: c, reason: collision with root package name */
    public double[] f11117c;

    /* renamed from: d, reason: collision with root package name */
    public int f11118d;

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void f(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11117c = new double[(int) j];
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f11117c, 0, this.f11118d);
        this.f11312a.f(this.f11118d);
        if (!this.f11013b) {
            while (i6 < this.f11118d) {
                this.f11312a.accept(this.f11117c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f11118d && !this.f11312a.h()) {
                this.f11312a.accept(this.f11117c[i6]);
                i6++;
            }
        }
        this.f11312a.end();
        this.f11117c = null;
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        double[] dArr = this.f11117c;
        int i6 = this.f11118d;
        this.f11118d = i6 + 1;
        dArr[i6] = d6;
    }
}
