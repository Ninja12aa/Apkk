package a2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends v {

    /* renamed from: a, reason: collision with root package name */
    public final u f5457a;

    /* renamed from: b, reason: collision with root package name */
    public final t f5458b;

    public n(u uVar, t tVar) {
        this.f5457a = uVar;
        this.f5458b = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            u uVar = this.f5457a;
            if (uVar != null ? uVar.equals(((n) vVar).f5457a) : ((n) vVar).f5457a == null) {
                t tVar = this.f5458b;
                if (tVar != null ? tVar.equals(((n) vVar).f5458b) : ((n) vVar).f5458b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        u uVar = this.f5457a;
        if (uVar == null) {
            hashCode = 0;
        } else {
            hashCode = uVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        t tVar = this.f5458b;
        if (tVar != null) {
            i6 = tVar.hashCode();
        }
        return i6 ^ i7;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f5457a + ", mobileSubtype=" + this.f5458b + "}";
    }
}
