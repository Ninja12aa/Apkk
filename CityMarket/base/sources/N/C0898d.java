package N;

import androidx.camera.core.InterfaceC1414b0;

/* JADX INFO: renamed from: N.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0898d extends w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.m<InterfaceC1414b0> f4787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4788b;

    public C0898d(W.m<InterfaceC1414b0> mVar, int i10) {
        if (mVar == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4787a = mVar;
        this.f4788b = i10;
    }

    @Override // N.w.a
    public final int a() {
        return this.f4788b;
    }

    @Override // N.w.a
    public final W.m<InterfaceC1414b0> b() {
        return this.f4787a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w.a)) {
            return false;
        }
        w.a aVar = (w.a) obj;
        return this.f4787a.equals(aVar.b()) && this.f4788b == aVar.a();
    }

    public final int hashCode() {
        return ((this.f4787a.hashCode() ^ 1000003) * 1000003) ^ this.f4788b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("In{packet=");
        sb2.append(this.f4787a);
        sb2.append(", jpegQuality=");
        return p183l7.h.g(sb2, this.f4788b, "}");
    }
}
