package Y4;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public final String f7921a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7922b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7923c;

    public N(String str, String str2, String str3) {
        this.f7921a = str;
        this.f7922b = str2;
        this.f7923c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N) {
            N n2 = (N) obj;
            String str = this.f7921a;
            if (str != null ? str.equals(n2.f7921a) : n2.f7921a == null) {
                String str2 = this.f7922b;
                if (str2 != null ? str2.equals(n2.f7922b) : n2.f7922b == null) {
                    String str3 = this.f7923c;
                    if (str3 != null ? str3.equals(n2.f7923c) : n2.f7923c == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f7921a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f7922b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f7923c;
        return (str3 != null ? str3.hashCode() : 0) ^ hashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttestationResult{recaptchaV2Token=");
        sb.append(this.f7921a);
        sb.append(", playIntegrityToken=");
        sb.append(this.f7922b);
        sb.append(", recaptchaEnterpriseToken=");
        return B2.v.n(sb, this.f7923c, "}");
    }
}
