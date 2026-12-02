package q3;

import q3.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends f.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f14389a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14390b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14391c;

    /* renamed from: d, reason: collision with root package name */
    private final String f14392d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14393e;

    /* renamed from: f, reason: collision with root package name */
    private final String f14394f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, String str2, String str3, String str4, int i6, String str5) {
        if (str != null) {
            this.f14389a = str;
            if (str2 != null) {
                this.f14390b = str2;
                if (str3 != null) {
                    this.f14391c = str3;
                    if (str4 != null) {
                        this.f14392d = str4;
                        this.f14393e = i6;
                        this.f14394f = str5;
                        return;
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }

    @Override // q3.f.a
    public String a() {
        return this.f14389a;
    }

    @Override // q3.f.a
    public int c() {
        return this.f14393e;
    }

    @Override // q3.f.a
    public String d() {
        return this.f14392d;
    }

    @Override // q3.f.a
    public String e() {
        return this.f14394f;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.a) {
            f.a aVar = (f.a) obj;
            if (this.f14389a.equals(aVar.a()) && this.f14390b.equals(aVar.f()) && this.f14391c.equals(aVar.g()) && this.f14392d.equals(aVar.d()) && this.f14393e == aVar.c() && ((str = this.f14394f) != null ? str.equals(aVar.e()) : aVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // q3.f.a
    public String f() {
        return this.f14390b;
    }

    @Override // q3.f.a
    public String g() {
        return this.f14391c;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((this.f14389a.hashCode() ^ 1000003) * 1000003) ^ this.f14390b.hashCode()) * 1000003) ^ this.f14391c.hashCode()) * 1000003) ^ this.f14392d.hashCode()) * 1000003) ^ this.f14393e) * 1000003;
        String str = this.f14394f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f14389a + ", versionCode=" + this.f14390b + ", versionName=" + this.f14391c + ", installUuid=" + this.f14392d + ", deliveryMechanism=" + this.f14393e + ", unityVersion=" + this.f14394f + "}";
    }
}
