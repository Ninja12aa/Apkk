package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class i6 extends w5 {

    /* renamed from: c, reason: collision with root package name */
    public int[] f12660c;

    /* renamed from: d, reason: collision with root package name */
    public int f12661d;

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12660c = new int[(int) j6];
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f12660c, 0, this.f12661d);
        long j6 = this.f12661d;
        k5 k5Var = this.f12607a;
        k5Var.c(j6);
        if (!this.f12868b) {
            while (i6 < this.f12661d) {
                k5Var.accept(this.f12660c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f12661d && !k5Var.e()) {
                k5Var.accept(this.f12660c[i6]);
                i6++;
            }
        }
        k5Var.end();
        this.f12660c = null;
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        int[] iArr = this.f12660c;
        int i7 = this.f12661d;
        this.f12661d = i7 + 1;
        iArr[i7] = i6;
    }
}
