package J5;

import com.google.android.gms.internal.mlkit_common.z8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B5 extends C5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f3418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5 f3420e;

    public B5(C5 c10, int i10, int i11) {
        this.f3420e = c10;
        this.f3418c = i10;
        this.f3419d = i11;
    }

    @Override // J5.C4
    public final int c() {
        return this.f3420e.d() + this.f3418c + this.f3419d;
    }

    @Override // J5.C4
    public final int d() {
        return this.f3420e.d() + this.f3418c;
    }

    @Override // J5.C4
    public final Object[] f() {
        return this.f3420e.f();
    }

    @Override // J5.C5, java.util.List
    /* JADX INFO: renamed from: g */
    public final C5 subList(int i10, int i11) {
        z8.m(i10, i11, this.f3419d);
        int i12 = this.f3418c;
        return this.f3420e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        z8.j(i10, this.f3419d);
        return this.f3420e.get(i10 + this.f3418c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3419d;
    }
}
