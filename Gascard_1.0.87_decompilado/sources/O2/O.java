package O2;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O extends G {

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f2527M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2528Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f2529X = 1;

    public O(int i6, Object[] objArr) {
        this.f2527M = objArr;
        this.f2528Q = i6;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC0236i1.a(i6, this.f2529X);
        Object obj = this.f2527M[i6 + i6 + this.f2528Q];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2529X;
    }
}
