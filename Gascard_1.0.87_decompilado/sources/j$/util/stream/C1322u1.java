package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.u1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1322u1 extends C1317t1 implements M0 {
    @Override // j$.util.stream.O0
    public final /* bridge */ /* synthetic */ W0 build() {
        build();
        return this;
    }

    @Override // j$.util.stream.M0, j$.util.stream.O0
    public final S0 build() {
        int i6 = this.f11274b;
        int[] iArr = this.f11273a;
        if (i6 >= iArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f11274b), Integer.valueOf(iArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        int[] iArr = this.f11273a;
        if (j != iArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j), Integer.valueOf(iArr.length)));
        }
        this.f11274b = 0;
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        int i7 = this.f11274b;
        int[] iArr = this.f11273a;
        if (i7 < iArr.length) {
            this.f11274b = i7 + 1;
            iArr[i7] = i6;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(iArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void end() {
        int i6 = this.f11274b;
        int[] iArr = this.f11273a;
        if (i6 < iArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f11274b), Integer.valueOf(iArr.length)));
        }
    }

    @Override // j$.util.stream.C1317t1
    public final String toString() {
        int[] iArr = this.f11273a;
        return String.format("IntFixedNodeBuilder[%d][%s]", Integer.valueOf(iArr.length - this.f11274b), Arrays.toString(iArr));
    }
}
