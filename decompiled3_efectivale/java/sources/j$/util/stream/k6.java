package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class k6 extends y5 {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f12693d;

    /* renamed from: e, reason: collision with root package name */
    public int f12694e;

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12693d = new Object[(int) j6];
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f12693d, 0, this.f12694e, this.f12888b);
        long j6 = this.f12694e;
        k5 k5Var = this.f12630a;
        k5Var.c(j6);
        if (!this.f12889c) {
            while (i6 < this.f12694e) {
                k5Var.accept((k5) this.f12693d[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f12694e && !k5Var.e()) {
                k5Var.accept((k5) this.f12693d[i6]);
                i6++;
            }
        }
        k5Var.end();
        this.f12693d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f12693d;
        int i6 = this.f12694e;
        this.f12694e = i6 + 1;
        objArr[i6] = obj;
    }
}
