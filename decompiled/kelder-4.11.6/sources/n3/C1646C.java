package n3;

import Y2.T;

/* renamed from: n3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1646C extends m {

    /* renamed from: a0, reason: collision with root package name */
    public static final Object[] f11333a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final C1646C f11334b0;

    /* renamed from: V, reason: collision with root package name */
    public final transient Object[] f11335V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f11336W;

    /* renamed from: X, reason: collision with root package name */
    public final transient Object[] f11337X;

    /* renamed from: Y, reason: collision with root package name */
    public final transient int f11338Y;

    /* renamed from: Z, reason: collision with root package name */
    public final transient int f11339Z;

    static {
        Object[] objArr = new Object[0];
        f11333a0 = objArr;
        f11334b0 = new C1646C(0, 0, 0, objArr, objArr);
    }

    public C1646C(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        this.f11335V = objArr;
        this.f11336W = i5;
        this.f11337X = objArr2;
        this.f11338Y = i6;
        this.f11339Z = i7;
    }

    @Override // n3.AbstractC1651b
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f11335V;
        int i5 = this.f11339Z;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // n3.AbstractC1651b
    public final Object[] c() {
        return this.f11335V;
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f11337X;
            if (objArr.length != 0) {
                int a3 = T.a(obj.hashCode());
                while (true) {
                    int i5 = a3 & this.f11338Y;
                    Object obj2 = objArr[i5];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    a3 = i5 + 1;
                }
            }
        }
        return false;
    }

    @Override // n3.AbstractC1651b
    public final int f() {
        return this.f11339Z;
    }

    @Override // n3.m, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f11336W;
    }

    @Override // n3.AbstractC1651b
    public final int i() {
        return 0;
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return false;
    }

    @Override // n3.AbstractC1651b
    public final T2.g l() {
        return a().listIterator(0);
    }

    @Override // n3.m
    public final h q() {
        return h.o(this.f11339Z, this.f11335V);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11339Z;
    }

    @Override // n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
