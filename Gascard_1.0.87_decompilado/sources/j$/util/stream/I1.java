package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class I1 extends J1 {

    /* renamed from: h, reason: collision with root package name */
    public final Object[] f10961h;

    public I1(Spliterator spliterator, N1 n12, Object[] objArr) {
        super(spliterator, n12, objArr.length);
        this.f10961h = objArr;
    }

    public I1(I1 i12, Spliterator spliterator, long j, long j6) {
        super(i12, spliterator, j, j6, i12.f10961h.length);
        this.f10961h = i12.f10961h;
    }

    @Override // j$.util.stream.J1
    public final J1 a(Spliterator spliterator, long j, long j6) {
        return new I1(this, spliterator, j, j6);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i6 = this.f10973f;
        if (i6 >= this.f10974g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10973f));
        }
        Object[] objArr = this.f10961h;
        this.f10973f = i6 + 1;
        objArr[i6] = obj;
    }
}
