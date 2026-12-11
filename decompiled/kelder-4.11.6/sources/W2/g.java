package W2;

import X2.AbstractC0292n3;
import java.util.Objects;

/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: W, reason: collision with root package name */
    public static final g f3582W = new g(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3583U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3584V;

    public g(int i5, Object[] objArr) {
        this.f3583U = objArr;
        this.f3584V = i5;
    }

    @Override // W2.d, W2.a
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f3583U;
        int i5 = this.f3584V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // W2.a
    public final int b() {
        return this.f3584V;
    }

    @Override // W2.a
    public final int c() {
        return 0;
    }

    @Override // W2.a
    public final Object[] f() {
        return this.f3583U;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0292n3.a(i5, this.f3584V);
        Object obj = this.f3583U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3584V;
    }
}
