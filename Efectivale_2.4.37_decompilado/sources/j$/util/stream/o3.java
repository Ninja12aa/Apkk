package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class o3 extends q3 implements j5 {

    /* renamed from: h, reason: collision with root package name */
    public final long[] f12747h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    public o3(j$.util.i1 i1Var, u3 u3Var, long[] jArr) {
        super(i1Var, u3Var, jArr.length);
        this.f12747h = jArr;
    }

    public o3(o3 o3Var, j$.util.i1 i1Var, long j6, long j7) {
        super(o3Var, i1Var, j6, j7, o3Var.f12747h.length);
        this.f12747h = o3Var.f12747h;
    }

    @Override // j$.util.stream.q3
    public final q3 a(j$.util.i1 i1Var, long j6, long j7) {
        return new o3(this, i1Var, j6, j7);
    }

    @Override // j$.util.stream.q3, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        int i6 = this.f12777f;
        if (i6 >= this.f12778g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f12777f));
        }
        long[] jArr = this.f12747h;
        this.f12777f = i6 + 1;
        jArr[i6] = j6;
    }
}
