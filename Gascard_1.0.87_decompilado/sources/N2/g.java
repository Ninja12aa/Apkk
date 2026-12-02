package N2;

import O2.Z0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: X, reason: collision with root package name */
    public static final g f2217X = new g(0, new Object[0]);

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f2218M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2219Q;

    public g(int i6, Object[] objArr) {
        this.f2218M = objArr;
        this.f2219Q = i6;
    }

    @Override // N2.d, N2.a
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f2218M;
        int i6 = this.f2219Q;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // N2.a
    public final int e() {
        return this.f2219Q;
    }

    @Override // N2.a
    public final int f() {
        return 0;
    }

    @Override // N2.a
    public final Object[] g() {
        return this.f2218M;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Z0.a(i6, this.f2219Q);
        Object obj = this.f2218M[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2219Q;
    }
}
