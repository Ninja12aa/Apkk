package R;

import B.AbstractC0025m0;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final EGLSurface f3890a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3891b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3892c;

    public c(EGLSurface eGLSurface, int i6, int i7) {
        if (eGLSurface != null) {
            this.f3890a = eGLSurface;
            this.f3891b = i6;
            this.f3892c = i7;
            return;
        }
        throw new NullPointerException("Null eglSurface");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f3890a.equals(cVar.f3890a) && this.f3891b == cVar.f3891b && this.f3892c == cVar.f3892c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3890a.hashCode() ^ 1000003) * 1000003) ^ this.f3891b) * 1000003) ^ this.f3892c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.f3890a);
        sb.append(", width=");
        sb.append(this.f3891b);
        sb.append(", height=");
        return AbstractC0025m0.n(sb, this.f3892c, "}");
    }
}
