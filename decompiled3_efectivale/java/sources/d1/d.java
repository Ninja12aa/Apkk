package d1;

import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class d extends j {

    /* renamed from: a, reason: collision with root package name */
    private final List f11491a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(List list) {
        if (list != null) {
            this.f11491a = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }

    @Override // d1.j
    public List c() {
        return this.f11491a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f11491a.equals(((j) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f11491a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f11491a + "}";
    }
}
