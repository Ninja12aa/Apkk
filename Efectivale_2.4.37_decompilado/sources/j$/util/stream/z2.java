package j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class z2 extends i2 implements w1 {
    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.w1
    public final e2 build() {
        int i6 = this.f12654b;
        Object[] objArr = this.f12653a;
        if (i6 >= objArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f12654b), Integer.valueOf(objArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        Object[] objArr = this.f12653a;
        if (j6 != objArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j6), Integer.valueOf(objArr.length)));
        }
        this.f12654b = 0;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        int i6 = this.f12654b;
        Object[] objArr = this.f12653a;
        if (i6 < objArr.length) {
            this.f12654b = i6 + 1;
            objArr[i6] = obj;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(objArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void end() {
        int i6 = this.f12654b;
        Object[] objArr = this.f12653a;
        if (i6 < objArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f12654b), Integer.valueOf(objArr.length)));
        }
    }

    @Override // j$.util.stream.i2
    public final String toString() {
        Object[] objArr = this.f12653a;
        return String.format("FixedNodeBuilder[%d][%s]", Integer.valueOf(objArr.length - this.f12654b), Arrays.toString(objArr));
    }
}
