package L2;

import O2.V0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends q {

    /* renamed from: X, reason: collision with root package name */
    public static final r f1913X = new r(0, new Object[0]);

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f1914M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f1915Q;

    public r(int i6, Object[] objArr) {
        this.f1914M = objArr;
        this.f1915Q = i6;
    }

    @Override // L2.n
    public final Object[] d() {
        return this.f1914M;
    }

    @Override // L2.n
    public final int e() {
        return 0;
    }

    @Override // L2.n
    public final int f() {
        return this.f1915Q;
    }

    @Override // L2.n
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        V0.a(i6, this.f1915Q);
        Object obj = this.f1914M[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // L2.q, L2.n
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.f1914M;
        int i6 = this.f1915Q;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1915Q;
    }
}
