package j$.util.stream;

/* loaded from: classes2.dex */
public final class p3 extends q3 {

    /* renamed from: h, reason: collision with root package name */
    public final Object[] f12755h;

    public p3(j$.util.i1 i1Var, u3 u3Var, Object[] objArr) {
        super(i1Var, u3Var, objArr.length);
        this.f12755h = objArr;
    }

    public p3(p3 p3Var, j$.util.i1 i1Var, long j6, long j7) {
        super(p3Var, i1Var, j6, j7, p3Var.f12755h.length);
        this.f12755h = p3Var.f12755h;
    }

    @Override // j$.util.stream.q3
    public final q3 a(j$.util.i1 i1Var, long j6, long j7) {
        return new p3(this, i1Var, j6, j7);
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        int i6 = this.f12774f;
        if (i6 >= this.f12775g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f12774f));
        }
        Object[] objArr = this.f12755h;
        this.f12774f = i6 + 1;
        objArr[i6] = obj;
    }
}
