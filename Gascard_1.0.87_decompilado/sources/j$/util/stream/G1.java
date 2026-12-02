package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class G1 extends J1 implements B2 {

    /* renamed from: h, reason: collision with root package name */
    public final int[] f10946h;

    public G1(Spliterator spliterator, N1 n12, int[] iArr) {
        super(spliterator, n12, iArr.length);
        this.f10946h = iArr;
    }

    public G1(G1 g1, Spliterator spliterator, long j, long j6) {
        super(g1, spliterator, j, j6, g1.f10946h.length);
        this.f10946h = g1.f10946h;
    }

    @Override // j$.util.stream.J1
    public final J1 a(Spliterator spliterator, long j, long j6) {
        return new G1(this, spliterator, j, j6);
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        int i7 = this.f10973f;
        if (i7 >= this.f10974g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10973f));
        }
        int[] iArr = this.f10946h;
        this.f10973f = i7 + 1;
        iArr[i7] = i6;
    }
}
