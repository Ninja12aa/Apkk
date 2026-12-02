package s5;

import android.util.Size;
import android.view.Surface;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1683k implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Object f12848H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f12849L;

    /* renamed from: M, reason: collision with root package name */
    public final float[] f12850M;

    public C1683k(Surface surface, Size size, Object obj) {
        this.f12848H = surface;
        this.f12849L = size;
        this.f12850M = (float[]) obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1683k) {
                C1683k c1683k = (C1683k) obj;
                if (!G5.i.a(this.f12848H, c1683k.f12848H) || !G5.i.a(this.f12849L, c1683k.f12849L) || !this.f12850M.equals(c1683k.f12850M)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f12848H;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        Object obj2 = this.f12849L;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return this.f12850M.hashCode() + ((i7 + i6) * 31);
    }

    public final String toString() {
        return "(" + this.f12848H + ", " + this.f12849L + ", " + this.f12850M + ')';
    }
}
