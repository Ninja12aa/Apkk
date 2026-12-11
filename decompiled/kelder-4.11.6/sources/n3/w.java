package n3;

import X2.E4;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w extends h {

    /* renamed from: W, reason: collision with root package name */
    public static final w f11380W = new w(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f11381U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f11382V;

    public w(int i5, Object[] objArr) {
        this.f11381U = objArr;
        this.f11382V = i5;
    }

    @Override // n3.h, n3.AbstractC1651b
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f11381U;
        int i5 = this.f11382V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // n3.AbstractC1651b
    public final Object[] c() {
        return this.f11381U;
    }

    @Override // n3.AbstractC1651b
    public final int f() {
        return this.f11382V;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        E4.d(i5, this.f11382V);
        Object obj = this.f11381U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // n3.AbstractC1651b
    public final int i() {
        return 0;
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11382V;
    }

    @Override // n3.h, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
