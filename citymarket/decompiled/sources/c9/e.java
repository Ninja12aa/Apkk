package c9;

import java.util.List;

/* loaded from: classes3.dex */
final class e extends u {

    /* renamed from: a, reason: collision with root package name */
    private final List f5809a;

    e(List list) {
        if (list == null) {
            throw new NullPointerException("Null entries");
        }
        this.f5809a = list;
    }

    @Override // c9.u
    public List d() {
        return this.f5809a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return this.f5809a.equals(((u) obj).d());
        }
        return false;
    }

    public int hashCode() {
        return this.f5809a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Tracestate{entries=" + this.f5809a + "}";
    }
}
