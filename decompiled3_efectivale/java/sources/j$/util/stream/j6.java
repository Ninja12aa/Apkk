package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class j6 extends x5 {

    /* renamed from: c, reason: collision with root package name */
    public long[] f12678c;

    /* renamed from: d, reason: collision with root package name */
    public int f12679d;

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12678c = new long[(int) j6];
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f12678c, 0, this.f12679d);
        long j6 = this.f12679d;
        k5 k5Var = this.f12619a;
        k5Var.c(j6);
        if (!this.f12880b) {
            while (i6 < this.f12679d) {
                k5Var.accept(this.f12678c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f12679d && !k5Var.e()) {
                k5Var.accept(this.f12678c[i6]);
                i6++;
            }
        }
        k5Var.end();
        this.f12678c = null;
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        long[] jArr = this.f12678c;
        int i6 = this.f12679d;
        this.f12679d = i6 + 1;
        jArr[i6] = j6;
    }
}
