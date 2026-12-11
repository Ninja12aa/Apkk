package U2;

import X2.AbstractC0232d3;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w extends v {

    /* renamed from: W, reason: collision with root package name */
    public static final w f3188W = new w(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3189U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3190V;

    public w(int i5, Object[] objArr) {
        this.f3189U = objArr;
        this.f3190V = i5;
    }

    @Override // U2.s
    public final Object[] a() {
        return this.f3189U;
    }

    @Override // U2.s
    public final int b() {
        return 0;
    }

    @Override // U2.s
    public final int c() {
        return this.f3190V;
    }

    @Override // U2.s
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0232d3.a(i5, this.f3190V);
        Object obj = this.f3189U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // U2.v, U2.s
    public final int i(Object[] objArr) {
        Object[] objArr2 = this.f3189U;
        int i5 = this.f3190V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3190V;
    }
}
