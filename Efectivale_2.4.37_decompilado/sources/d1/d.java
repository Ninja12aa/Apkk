package d1;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class d extends j {

    /* renamed from: a, reason: collision with root package name */
    private final List f11494a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(List list) {
        if (list != null) {
            this.f11494a = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }

    @Override // d1.j
    public List c() {
        return this.f11494a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f11494a.equals(((j) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f11494a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f11494a + "}";
    }
}
