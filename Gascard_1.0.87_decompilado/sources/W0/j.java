package W0;

import java.util.Collection;
import java.util.List;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4809a;

    public j(List list) {
        this.f4809a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class.equals(obj.getClass())) {
            return this.f4809a.equals(((j) obj).f4809a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4809a.hashCode();
    }

    public final String toString() {
        return AbstractC1729h.q((Collection) this.f4809a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
