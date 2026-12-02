package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.d3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1240d3 extends Q2 {

    /* renamed from: c, reason: collision with root package name */
    public long[] f11141c;

    /* renamed from: d, reason: collision with root package name */
    public int f11142d;

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void f(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11141c = new long[(int) j];
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f11141c, 0, this.f11142d);
        this.f11336a.f(this.f11142d);
        if (!this.f11025b) {
            while (i6 < this.f11142d) {
                this.f11336a.accept(this.f11141c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f11142d && !this.f11336a.h()) {
                this.f11336a.accept(this.f11141c[i6]);
                i6++;
            }
        }
        this.f11336a.end();
        this.f11141c = null;
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        long[] jArr = this.f11141c;
        int i6 = this.f11142d;
        this.f11142d = i6 + 1;
        jArr[i6] = j;
    }
}
