package P2;

import O2.AbstractC0389x5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W4 extends U4 {

    /* renamed from: X, reason: collision with root package name */
    public static final W4 f3495X = new W4(0, new Object[0]);

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f3496M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f3497Q;

    public W4(int i6, Object[] objArr) {
        this.f3496M = objArr;
        this.f3497Q = i6;
    }

    @Override // P2.U4, P2.AbstractC0503m4
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f3496M;
        int i6 = this.f3497Q;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // P2.AbstractC0503m4
    public final int e() {
        return this.f3497Q;
    }

    @Override // P2.AbstractC0503m4
    public final int f() {
        return 0;
    }

    @Override // P2.AbstractC0503m4
    public final Object[] g() {
        return this.f3496M;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC0389x5.a(i6, this.f3497Q);
        Object obj = this.f3496M[i6];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3497Q;
    }
}
