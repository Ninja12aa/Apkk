package Y2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class A extends AbstractC0535t {

    /* renamed from: W, reason: collision with root package name */
    public static final A f4167W = new A(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f4168U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f4169V;

    public A(int i5, Object[] objArr) {
        this.f4168U = objArr;
        this.f4169V = i5;
    }

    @Override // Y2.AbstractC0535t, Y2.AbstractC0500p
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f4168U;
        int i5 = this.f4169V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // Y2.AbstractC0500p
    public final int b() {
        return this.f4169V;
    }

    @Override // Y2.AbstractC0500p
    public final int c() {
        return 0;
    }

    @Override // Y2.AbstractC0500p
    public final Object[] f() {
        return this.f4168U;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        X2.C3.a(i5, this.f4169V);
        Object obj = this.f4168U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4169V;
    }
}
