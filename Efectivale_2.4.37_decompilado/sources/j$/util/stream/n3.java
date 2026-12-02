package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class n3 extends q3 implements i5 {

    /* renamed from: h, reason: collision with root package name */
    public final int[] f12735h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

    public n3(j$.util.i1 i1Var, u3 u3Var, int[] iArr) {
        super(i1Var, u3Var, iArr.length);
        this.f12735h = iArr;
    }

    public n3(n3 n3Var, j$.util.i1 i1Var, long j6, long j7) {
        super(n3Var, i1Var, j6, j7, n3Var.f12735h.length);
        this.f12735h = n3Var.f12735h;
    }

    @Override // j$.util.stream.q3
    public final q3 a(j$.util.i1 i1Var, long j6, long j7) {
        return new n3(this, i1Var, j6, j7);
    }

    @Override // j$.util.stream.q3, j$.util.stream.k5
    public final void accept(int i6) {
        int i7 = this.f12777f;
        if (i7 >= this.f12778g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f12777f));
        }
        int[] iArr = this.f12735h;
        this.f12777f = i7 + 1;
        iArr[i7] = i6;
    }
}
