package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.s1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1312s1 extends Z0 implements O0 {
    @Override // j$.util.stream.O0
    public final W0 build() {
        int i6 = this.f11093b;
        Object[] objArr = this.f11092a;
        if (i6 >= objArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f11093b), Integer.valueOf(objArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        Object[] objArr = this.f11092a;
        if (j != objArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j), Integer.valueOf(objArr.length)));
        }
        this.f11093b = 0;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i6 = this.f11093b;
        Object[] objArr = this.f11092a;
        if (i6 < objArr.length) {
            this.f11093b = i6 + 1;
            objArr[i6] = obj;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(objArr.length)));
    }

    @Override // j$.util.stream.D2
    public final void end() {
        int i6 = this.f11093b;
        Object[] objArr = this.f11092a;
        if (i6 < objArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f11093b), Integer.valueOf(objArr.length)));
        }
    }

    @Override // j$.util.stream.Z0
    public final String toString() {
        Object[] objArr = this.f11092a;
        return String.format("FixedNodeBuilder[%d][%s]", Integer.valueOf(objArr.length - this.f11093b), Arrays.toString(objArr));
    }
}
