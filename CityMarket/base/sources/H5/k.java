package H5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f2819e = new k(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f2820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f2821d;

    public k(Object[] objArr, int i10) {
        this.f2820c = objArr;
        this.f2821d = i10;
    }

    @Override // H5.d
    public final Object[] c() {
        return this.f2820c;
    }

    @Override // H5.d
    public final int d() {
        return 0;
    }

    @Override // H5.d
    public final int e() {
        return this.f2821d;
    }

    @Override // H5.i, H5.d
    public final void f(Object[] objArr) {
        System.arraycopy(this.f2820c, 0, objArr, 0, this.f2821d);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        q.a(i10, this.f2821d);
        Object obj = this.f2820c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2821d;
    }
}
