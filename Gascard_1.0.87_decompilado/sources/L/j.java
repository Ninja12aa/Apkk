package L;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Map f1735a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1736b;

    public j(Map map, int i6) {
        G5.i.f("streamSpecs", map);
        this.f1735a = map;
        this.f1736b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (G5.i.a(this.f1735a, jVar.f1735a) && this.f1736b == jVar.f1736b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1736b) + (this.f1735a.hashCode() * 31);
    }

    public final String toString() {
        return "StreamSpecQueryResult(streamSpecs=" + this.f1735a + ", maxSupportedFrameRate=" + this.f1736b + ')';
    }
}
