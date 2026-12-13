package X2;

/* loaded from: classes.dex */
public final class n extends v {

    /* renamed from: a, reason: collision with root package name */
    public final u f7402a;

    /* renamed from: b, reason: collision with root package name */
    public final t f7403b;

    public n(u uVar, t tVar) {
        this.f7402a = uVar;
        this.f7403b = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            u uVar = this.f7402a;
            if (uVar != null ? uVar.equals(((n) vVar).f7402a) : ((n) vVar).f7402a == null) {
                t tVar = this.f7403b;
                if (tVar != null ? tVar.equals(((n) vVar).f7403b) : ((n) vVar).f7403b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        u uVar = this.f7402a;
        int hashCode = ((uVar == null ? 0 : uVar.hashCode()) ^ 1000003) * 1000003;
        t tVar = this.f7403b;
        return (tVar != null ? tVar.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f7402a + ", mobileSubtype=" + this.f7403b + "}";
    }
}
