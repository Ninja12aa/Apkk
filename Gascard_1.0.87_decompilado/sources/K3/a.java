package K3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1664a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1665b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1666c;

    /* renamed from: d, reason: collision with root package name */
    public final b f1667d;

    /* renamed from: e, reason: collision with root package name */
    public final d f1668e;

    public a(String str, String str2, String str3, b bVar, d dVar) {
        this.f1664a = str;
        this.f1665b = str2;
        this.f1666c = str3;
        this.f1667d = bVar;
        this.f1668e = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            d dVar = aVar.f1668e;
            b bVar = aVar.f1667d;
            String str = aVar.f1666c;
            String str2 = aVar.f1665b;
            String str3 = aVar.f1664a;
            String str4 = this.f1664a;
            if (str4 != null ? str4.equals(str3) : str3 == null) {
                String str5 = this.f1665b;
                if (str5 != null ? str5.equals(str2) : str2 == null) {
                    String str6 = this.f1666c;
                    if (str6 != null ? str6.equals(str) : str == null) {
                        b bVar2 = this.f1667d;
                        if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                            d dVar2 = this.f1668e;
                            if (dVar2 != null ? dVar2.equals(dVar) : dVar == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i6 = 0;
        String str = this.f1664a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f1665b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str3 = this.f1666c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        b bVar = this.f1667d;
        if (bVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bVar.hashCode();
        }
        int i10 = (i9 ^ hashCode4) * 1000003;
        d dVar = this.f1668e;
        if (dVar != null) {
            i6 = dVar.hashCode();
        }
        return i6 ^ i10;
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f1664a + ", fid=" + this.f1665b + ", refreshToken=" + this.f1666c + ", authToken=" + this.f1667d + ", responseCode=" + this.f1668e + "}";
    }
}
