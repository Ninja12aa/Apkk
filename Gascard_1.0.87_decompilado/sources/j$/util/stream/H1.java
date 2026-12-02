package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class H1 extends J1 implements C2 {

    /* renamed from: h, reason: collision with root package name */
    public final long[] f10952h;

    public H1(Spliterator spliterator, N1 n12, long[] jArr) {
        super(spliterator, n12, jArr.length);
        this.f10952h = jArr;
    }

    public H1(H1 h1, Spliterator spliterator, long j, long j6) {
        super(h1, spliterator, j, j6, h1.f10952h.length);
        this.f10952h = h1.f10952h;
    }

    @Override // j$.util.stream.J1
    public final J1 a(Spliterator spliterator, long j, long j6) {
        return new H1(this, spliterator, j, j6);
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        int i6 = this.f10973f;
        if (i6 >= this.f10974g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10973f));
        }
        long[] jArr = this.f10952h;
        this.f10973f = i6 + 1;
        jArr[i6] = j;
    }
}
