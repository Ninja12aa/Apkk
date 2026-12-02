package N2;

import O2.Z0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends d {

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f2226M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2227Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f2228X;

    public k(Object[] objArr, int i6, int i7) {
        this.f2226M = objArr;
        this.f2227Q = i6;
        this.f2228X = i7;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Z0.a(i6, this.f2228X);
        Object obj = this.f2226M[i6 + i6 + this.f2227Q];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2228X;
    }
}
