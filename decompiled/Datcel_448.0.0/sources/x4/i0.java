package x4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class i0 extends AbstractC1451L {

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f17552e = new i0(new Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f17553c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f17554d;

    public i0(Object[] objArr, int i9) {
        this.f17553c = objArr;
        this.f17554d = i9;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        u2.i.j(i9, this.f17554d);
        Object obj = this.f17553c[i9];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17554d;
    }

    @Override // x4.AbstractC1451L, x4.AbstractC1445F
    public final int v(int i9, Object[] objArr) {
        Object[] objArr2 = this.f17553c;
        int i10 = this.f17554d;
        System.arraycopy(objArr2, 0, objArr, i9, i10);
        return i9 + i10;
    }

    @Override // x4.AbstractC1445F
    public final Object[] w() {
        return this.f17553c;
    }

    @Override // x4.AbstractC1451L, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final int x() {
        return this.f17554d;
    }

    @Override // x4.AbstractC1445F
    public final int y() {
        return 0;
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return false;
    }
}
