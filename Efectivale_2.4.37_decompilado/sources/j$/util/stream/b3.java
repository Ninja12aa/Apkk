package j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class b3 extends a3 implements u1 {
    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.w1
    public final /* bridge */ /* synthetic */ e2 build() {
        build();
        return this;
    }

    @Override // j$.util.stream.u1, j$.util.stream.w1
    public final a2 build() {
        int i6 = this.f12545b;
        int[] iArr = this.f12544a;
        if (i6 >= iArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f12545b), Integer.valueOf(iArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        int[] iArr = this.f12544a;
        if (j6 != iArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j6), Integer.valueOf(iArr.length)));
        }
        this.f12545b = 0;
    }

    @Override // j$.util.stream.k5
    public final void accept(int i6) {
        int i7 = this.f12545b;
        int[] iArr = this.f12544a;
        if (i7 < iArr.length) {
            this.f12545b = i7 + 1;
            iArr[i7] = i6;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(iArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void end() {
        int i6 = this.f12545b;
        int[] iArr = this.f12544a;
        if (i6 < iArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f12545b), Integer.valueOf(iArr.length)));
        }
    }

    @Override // j$.util.stream.a3
    public final String toString() {
        int[] iArr = this.f12544a;
        return String.format("IntFixedNodeBuilder[%d][%s]", Integer.valueOf(iArr.length - this.f12545b), Arrays.toString(iArr));
    }
}
