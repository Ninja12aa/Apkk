package X2;

/* loaded from: classes.dex */
public final class U4 extends S4 {

    /* renamed from: W, reason: collision with root package name */
    public static final U4 f3735W = new U4(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3736U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3737V;

    public U4(int i5, Object[] objArr) {
        this.f3736U = objArr;
        this.f3737V = i5;
    }

    @Override // X2.S4, X2.AbstractC0281l4
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f3736U;
        int i5 = this.f3737V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // X2.AbstractC0281l4
    public final int b() {
        return this.f3737V;
    }

    @Override // X2.AbstractC0281l4
    public final int c() {
        return 0;
    }

    @Override // X2.AbstractC0281l4
    public final Object[] f() {
        return this.f3736U;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0321s3.a(i5, this.f3737V);
        Object obj = this.f3736U[i5];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3737V;
    }
}
