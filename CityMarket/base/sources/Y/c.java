package Y;

import android.opengl.EGLSurface;
import p183l7.h;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EGLSurface f9870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9872c;

    public c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f9870a = eGLSurface;
        this.f9871b = i10;
        this.f9872c = i11;
    }

    @Override // Y.f
    public final EGLSurface a() {
        return this.f9870a;
    }

    @Override // Y.f
    public final int b() {
        return this.f9872c;
    }

    @Override // Y.f
    public final int c() {
        return this.f9871b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f9870a.equals(fVar.a()) && this.f9871b == fVar.c() && this.f9872c == fVar.b();
    }

    public final int hashCode() {
        return ((((this.f9870a.hashCode() ^ 1000003) * 1000003) ^ this.f9871b) * 1000003) ^ this.f9872c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OutputSurface{eglSurface=");
        sb2.append(this.f9870a);
        sb2.append(", width=");
        sb2.append(this.f9871b);
        sb2.append(", height=");
        return h.g(sb2, this.f9872c, "}");
    }
}
