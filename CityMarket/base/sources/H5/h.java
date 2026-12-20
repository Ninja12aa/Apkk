package H5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f2815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f2816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f2817e;

    public h(i iVar, int i10, int i11) {
        Objects.requireNonNull(iVar);
        this.f2817e = iVar;
        this.f2815c = i10;
        this.f2816d = i11;
    }

    @Override // H5.d
    public final Object[] c() {
        return this.f2817e.c();
    }

    @Override // H5.d
    public final int d() {
        return this.f2817e.d() + this.f2815c;
    }

    @Override // H5.d
    public final int e() {
        return this.f2817e.d() + this.f2815c + this.f2816d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        q.a(i10, this.f2816d);
        return this.f2817e.get(i10 + this.f2815c);
    }

    @Override // H5.i, java.util.List
    /* JADX INFO: renamed from: h */
    public final i subList(int i10, int i11) {
        q.b(i10, i11, this.f2816d);
        int i12 = this.f2815c;
        return this.f2817e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2816d;
    }
}
