package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class D1 extends C1 implements N0 {
    @Override // j$.util.stream.O0
    public final /* bridge */ /* synthetic */ W0 build() {
        build();
        return this;
    }

    @Override // j$.util.stream.N0, j$.util.stream.O0
    public final U0 build() {
        int i6 = this.f10921b;
        long[] jArr = this.f10920a;
        if (i6 >= jArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f10921b), Integer.valueOf(jArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        long[] jArr = this.f10920a;
        if (j != jArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j), Integer.valueOf(jArr.length)));
        }
        this.f10921b = 0;
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        int i6 = this.f10921b;
        long[] jArr = this.f10920a;
        if (i6 < jArr.length) {
            this.f10921b = i6 + 1;
            jArr[i6] = j;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(jArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void end() {
        int i6 = this.f10921b;
        long[] jArr = this.f10920a;
        if (i6 < jArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f10921b), Integer.valueOf(jArr.length)));
        }
    }

    @Override // j$.util.stream.C1
    public final String toString() {
        long[] jArr = this.f10920a;
        return String.format("LongFixedNodeBuilder[%d][%s]", Integer.valueOf(jArr.length - this.f10921b), Arrays.toString(jArr));
    }
}
