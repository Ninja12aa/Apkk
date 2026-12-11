package X2;

/* loaded from: classes.dex */
public final class Y4 extends S4 {

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f3756U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3757V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f3758W = 1;

    public Y4(int i5, Object[] objArr) {
        this.f3756U = objArr;
        this.f3757V = i5;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0321s3.a(i5, this.f3758W);
        Object obj = this.f3756U[i5 + i5 + this.f3757V];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3758W;
    }
}
