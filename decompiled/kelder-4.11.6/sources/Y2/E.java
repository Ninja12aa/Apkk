package Y2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class E extends AbstractC0535t {

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f4466U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f4467V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f4468W = 1;

    public E(int i5, Object[] objArr) {
        this.f4466U = objArr;
        this.f4467V = i5;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        X2.C3.a(i5, this.f4468W);
        Object obj = this.f4466U[i5 + i5 + this.f4467V];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4468W;
    }
}
