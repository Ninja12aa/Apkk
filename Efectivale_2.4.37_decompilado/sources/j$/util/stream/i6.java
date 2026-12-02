package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class i6 extends w5 {

    /* renamed from: c, reason: collision with root package name */
    public int[] f12663c;

    /* renamed from: d, reason: collision with root package name */
    public int f12664d;

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12663c = new int[(int) j6];
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f12663c, 0, this.f12664d);
        long j6 = this.f12664d;
        k5 k5Var = this.f12610a;
        k5Var.c(j6);
        if (!this.f12871b) {
            while (i6 < this.f12664d) {
                k5Var.accept(this.f12663c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f12664d && !k5Var.e()) {
                k5Var.accept(this.f12663c[i6]);
                i6++;
            }
        }
        k5Var.end();
        this.f12663c = null;
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        int[] iArr = this.f12663c;
        int i7 = this.f12664d;
        this.f12664d = i7 + 1;
        iArr[i7] = i6;
    }
}
