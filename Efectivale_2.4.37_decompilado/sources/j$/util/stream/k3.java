package j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class k3 extends j3 implements v1 {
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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    @Override // j$.util.stream.w1
    public final /* bridge */ /* synthetic */ e2 build() {
        build();
        return this;
    }

    @Override // j$.util.stream.v1, j$.util.stream.w1
    public final c2 build() {
        int i6 = this.f12677b;
        long[] jArr = this.f12676a;
        if (i6 >= jArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f12677b), Integer.valueOf(jArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        long[] jArr = this.f12676a;
        if (j6 != jArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j6), Integer.valueOf(jArr.length)));
        }
        this.f12677b = 0;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        int i6 = this.f12677b;
        long[] jArr = this.f12676a;
        if (i6 < jArr.length) {
            this.f12677b = i6 + 1;
            jArr[i6] = j6;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(jArr.length)));
    }

    @Override // j$.util.stream.k5
    public final void end() {
        int i6 = this.f12677b;
        long[] jArr = this.f12676a;
        if (i6 < jArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f12677b), Integer.valueOf(jArr.length)));
        }
    }

    @Override // j$.util.stream.j3
    public final String toString() {
        long[] jArr = this.f12676a;
        return String.format("LongFixedNodeBuilder[%d][%s]", Integer.valueOf(jArr.length - this.f12677b), Arrays.toString(jArr));
    }
}
