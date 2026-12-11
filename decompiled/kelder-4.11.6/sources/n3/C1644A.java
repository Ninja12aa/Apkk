package n3;

import X2.E4;
import java.util.Objects;

/* renamed from: n3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1644A extends h {

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f11326U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f11327V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f11328W;

    public C1644A(Object[] objArr, int i5, int i6) {
        this.f11326U = objArr;
        this.f11327V = i5;
        this.f11328W = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        E4.d(i5, this.f11328W);
        Object obj = this.f11326U[(i5 * 2) + this.f11327V];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11328W;
    }

    @Override // n3.h, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
