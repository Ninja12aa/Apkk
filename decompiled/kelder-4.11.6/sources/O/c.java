package O;

import B.AbstractC0020i;
import android.opengl.EGLSurface;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final EGLSurface f2778a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2779b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2780c;

    public c(EGLSurface eGLSurface, int i5, int i6) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f2778a = eGLSurface;
        this.f2779b = i5;
        this.f2780c = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f2778a.equals(cVar.f2778a) && this.f2779b == cVar.f2779b && this.f2780c == cVar.f2780c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2778a.hashCode() ^ 1000003) * 1000003) ^ this.f2779b) * 1000003) ^ this.f2780c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.f2778a);
        sb.append(", width=");
        sb.append(this.f2779b);
        sb.append(", height=");
        return AbstractC0020i.k(sb, this.f2780c, "}");
    }
}
