package N;

import androidx.camera.core.U;

/* JADX INFO: renamed from: N.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0899e extends A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.m<byte[]> f4789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.h f4790b;

    public C0899e(W.m<byte[]> mVar, U.h hVar) {
        if (mVar == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4789a = mVar;
        if (hVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f4790b = hVar;
    }

    @Override // N.A.a
    public final U.h a() {
        return this.f4790b;
    }

    @Override // N.A.a
    public final W.m<byte[]> b() {
        return this.f4789a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A.a)) {
            return false;
        }
        A.a aVar = (A.a) obj;
        return this.f4789a.equals(aVar.b()) && this.f4790b.equals(aVar.a());
    }

    public final int hashCode() {
        return ((this.f4789a.hashCode() ^ 1000003) * 1000003) ^ this.f4790b.hashCode();
    }

    public final String toString() {
        return "In{packet=" + this.f4789a + ", outputFileOptions=" + this.f4790b + "}";
    }
}
