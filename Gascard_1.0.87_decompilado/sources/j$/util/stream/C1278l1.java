package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.l1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1278l1 extends C1273k1 implements L0 {
    @Override // j$.util.stream.O0
    public final /* bridge */ /* synthetic */ W0 build() {
        build();
        return this;
    }

    @Override // j$.util.stream.L0, j$.util.stream.O0
    public final Q0 build() {
        int i6 = this.f11208b;
        double[] dArr = this.f11207a;
        if (i6 >= dArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f11208b), Integer.valueOf(dArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        double[] dArr = this.f11207a;
        if (j != dArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j), Integer.valueOf(dArr.length)));
        }
        this.f11208b = 0;
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        int i6 = this.f11208b;
        double[] dArr = this.f11207a;
        if (i6 < dArr.length) {
            this.f11208b = i6 + 1;
            dArr[i6] = d6;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(dArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void end() {
        int i6 = this.f11208b;
        double[] dArr = this.f11207a;
        if (i6 < dArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f11208b), Integer.valueOf(dArr.length)));
        }
    }

    @Override // j$.util.stream.C1273k1
    public final String toString() {
        double[] dArr = this.f11207a;
        return String.format("DoubleFixedNodeBuilder[%d][%s]", Integer.valueOf(dArr.length - this.f11208b), Arrays.toString(dArr));
    }
}
