package F3;

import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f979a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f980b;

    public a(String str, ArrayList arrayList) {
        if (str != null) {
            this.f979a = str;
            this.f980b = arrayList;
            return;
        }
        throw new NullPointerException("Null userAgent");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f979a.equals(aVar.f979a) && this.f980b.equals(aVar.f980b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f979a.hashCode() ^ 1000003) * 1000003) ^ this.f980b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f979a + ", usedDates=" + this.f980b + "}";
    }
}
