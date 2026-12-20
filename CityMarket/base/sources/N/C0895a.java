package N;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: N.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0895a extends C0904j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.m<Bitmap> f4774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4775b;

    public C0895a(W.m<Bitmap> mVar, int i10) {
        if (mVar == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4774a = mVar;
        this.f4775b = i10;
    }

    @Override // N.C0904j.b
    public final int a() {
        return this.f4775b;
    }

    @Override // N.C0904j.b
    public final W.m<Bitmap> b() {
        return this.f4774a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0904j.b)) {
            return false;
        }
        C0904j.b bVar = (C0904j.b) obj;
        return this.f4774a.equals(bVar.b()) && this.f4775b == bVar.a();
    }

    public final int hashCode() {
        return ((this.f4774a.hashCode() ^ 1000003) * 1000003) ^ this.f4775b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("In{packet=");
        sb2.append(this.f4774a);
        sb2.append(", jpegQuality=");
        return p183l7.h.g(sb2, this.f4775b, "}");
    }
}
