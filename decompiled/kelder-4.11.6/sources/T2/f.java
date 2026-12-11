package T2;

import X2.Y2;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: W, reason: collision with root package name */
    public static final f f3087W = new f(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3088U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3089V;

    public f(int i5, Object[] objArr) {
        this.f3088U = objArr;
        this.f3089V = i5;
    }

    @Override // T2.a
    public final Object[] a() {
        return this.f3088U;
    }

    @Override // T2.a
    public final int b() {
        return 0;
    }

    @Override // T2.a
    public final int c() {
        return this.f3089V;
    }

    @Override // T2.e, T2.a
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.f3088U;
        int i5 = this.f3089V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Y2.a(i5, this.f3089V);
        Object obj = this.f3088U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3089V;
    }
}
