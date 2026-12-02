package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.c3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1235c3 extends P2 {

    /* renamed from: c, reason: collision with root package name */
    public int[] f11133c;

    /* renamed from: d, reason: collision with root package name */
    public int f11134d;

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void f(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11133c = new int[(int) j];
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f11133c, 0, this.f11134d);
        this.f11327a.f(this.f11134d);
        if (!this.f11020b) {
            while (i6 < this.f11134d) {
                this.f11327a.accept(this.f11133c[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f11134d && !this.f11327a.h()) {
                this.f11327a.accept(this.f11133c[i6]);
                i6++;
            }
        }
        this.f11327a.end();
        this.f11133c = null;
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        int[] iArr = this.f11133c;
        int i7 = this.f11134d;
        this.f11134d = i7 + 1;
        iArr[i7] = i6;
    }
}
