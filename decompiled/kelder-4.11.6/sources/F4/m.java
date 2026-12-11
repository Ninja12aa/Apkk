package F4;

import android.util.Size;
import android.view.Surface;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class m implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Surface f1656S;

    /* renamed from: T, reason: collision with root package name */
    public final Size f1657T;

    /* renamed from: U, reason: collision with root package name */
    public final float[] f1658U;

    public m(Surface surface, Size size, Object obj) {
        this.f1656S = surface;
        this.f1657T = size;
        this.f1658U = (float[]) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.l.a(this.f1656S, mVar.f1656S) && kotlin.jvm.internal.l.a(this.f1657T, mVar.f1657T) && this.f1658U.equals(mVar.f1658U);
    }

    public final int hashCode() {
        Surface surface = this.f1656S;
        int hashCode = (surface == null ? 0 : surface.hashCode()) * 31;
        Size size = this.f1657T;
        return this.f1658U.hashCode() + ((hashCode + (size != null ? size.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "(" + this.f1656S + ", " + this.f1657T + ", " + this.f1658U + ')';
    }
}
