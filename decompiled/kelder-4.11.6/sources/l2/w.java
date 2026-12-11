package l2;

/* loaded from: classes.dex */
public final class w extends J {

    /* renamed from: a, reason: collision with root package name */
    public final I f10693a;

    /* renamed from: b, reason: collision with root package name */
    public final H f10694b;

    public w(I i5, H h6) {
        this.f10693a = i5;
        this.f10694b = h6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J) {
            J j = (J) obj;
            I i5 = this.f10693a;
            if (i5 != null ? i5.equals(((w) j).f10693a) : ((w) j).f10693a == null) {
                H h6 = this.f10694b;
                if (h6 != null ? h6.equals(((w) j).f10694b) : ((w) j).f10694b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        I i5 = this.f10693a;
        int hashCode = ((i5 == null ? 0 : i5.hashCode()) ^ 1000003) * 1000003;
        H h6 = this.f10694b;
        return (h6 != null ? h6.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f10693a + ", mobileSubtype=" + this.f10694b + "}";
    }
}
