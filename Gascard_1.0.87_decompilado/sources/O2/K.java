package O2;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K extends G {

    /* renamed from: X, reason: collision with root package name */
    public static final K f2453X = new K(0, new Object[0]);

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f2454M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2455Q;

    public K(int i6, Object[] objArr) {
        this.f2454M = objArr;
        this.f2455Q = i6;
    }

    @Override // O2.G, O2.B
    public final int d(int i6, Object[] objArr) {
        Object[] objArr2 = this.f2454M;
        int i7 = this.f2455Q;
        System.arraycopy(objArr2, 0, objArr, i6, i7);
        return i6 + i7;
    }

    @Override // O2.B
    public final int e() {
        return this.f2455Q;
    }

    @Override // O2.B
    public final int f() {
        return 0;
    }

    @Override // O2.B
    public final Object[] g() {
        return this.f2454M;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC0236i1.a(i6, this.f2455Q);
        Object obj = this.f2454M[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2455Q;
    }
}
