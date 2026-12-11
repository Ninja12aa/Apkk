package W2;

import X2.AbstractC0292n3;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k extends d {

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3591U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3592V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f3593W;

    public k(Object[] objArr, int i5, int i6) {
        this.f3591U = objArr;
        this.f3592V = i5;
        this.f3593W = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0292n3.a(i5, this.f3593W);
        Object obj = this.f3591U[i5 + i5 + this.f3592V];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3593W;
    }
}
