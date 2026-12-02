package H;

import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1212a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1214c;

    public Q0(HashMap hashMap, HashMap hashMap2, int i6) {
        this.f1212a = hashMap;
        this.f1213b = hashMap2;
        this.f1214c = i6;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Q0) {
                Q0 q02 = (Q0) obj;
                if (!this.f1212a.equals(q02.f1212a) || !this.f1213b.equals(q02.f1213b) || this.f1214c != q02.f1214c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1214c) + ((this.f1213b.hashCode() + (this.f1212a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceStreamSpecQueryResult(useCaseStreamSpecs=" + this.f1212a + ", attachedSurfaceStreamSpecs=" + this.f1213b + ", maxSupportedFrameRate=" + this.f1214c + ')';
    }
}
