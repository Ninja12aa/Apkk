package n3;

import Y2.W;

/* renamed from: n3.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1648E extends m {

    /* renamed from: V, reason: collision with root package name */
    public final transient Object f11342V;

    public C1648E(Object obj) {
        obj.getClass();
        this.f11342V = obj;
    }

    @Override // n3.m, n3.AbstractC1651b
    public final h a() {
        C1653d c1653d = h.f11355T;
        Object[] objArr = {this.f11342V};
        W.a(1, objArr);
        return h.o(1, objArr);
    }

    @Override // n3.AbstractC1651b
    public final int b(Object[] objArr) {
        objArr[0] = this.f11342V;
        return 1;
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11342V.equals(obj);
    }

    @Override // n3.m, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f11342V.hashCode();
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return false;
    }

    @Override // n3.AbstractC1651b
    /* renamed from: l */
    public final T2.g iterator() {
        return new q(this.f11342V);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f11342V.toString() + ']';
    }

    @Override // n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
