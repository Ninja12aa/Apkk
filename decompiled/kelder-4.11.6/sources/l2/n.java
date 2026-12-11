package l2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n extends x {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f10670a;

    public n(ArrayList arrayList) {
        this.f10670a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        return this.f10670a.equals(((n) ((x) obj)).f10670a);
    }

    public final int hashCode() {
        return this.f10670a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f10670a + "}";
    }
}
