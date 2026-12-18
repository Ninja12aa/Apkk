package q3;

import q3.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b extends f.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f14386a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14387b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14388c;

    /* renamed from: d, reason: collision with root package name */
    private final String f14389d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14390e;

    /* renamed from: f, reason: collision with root package name */
    private final String f14391f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, String str2, String str3, String str4, int i6, String str5) {
        if (str != null) {
            this.f14386a = str;
            if (str2 != null) {
                this.f14387b = str2;
                if (str3 != null) {
                    this.f14388c = str3;
                    if (str4 != null) {
                        this.f14389d = str4;
                        this.f14390e = i6;
                        this.f14391f = str5;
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
        return this.f14386a;
    }

    @Override // q3.f.a
    public int c() {
        return this.f14390e;
    }

    @Override // q3.f.a
    public String d() {
        return this.f14389d;
    }

    @Override // q3.f.a
    public String e() {
        return this.f14391f;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.a) {
            f.a aVar = (f.a) obj;
            if (this.f14386a.equals(aVar.a()) && this.f14387b.equals(aVar.f()) && this.f14388c.equals(aVar.g()) && this.f14389d.equals(aVar.d()) && this.f14390e == aVar.c() && ((str = this.f14391f) != null ? str.equals(aVar.e()) : aVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // q3.f.a
    public String f() {
        return this.f14387b;
    }

    @Override // q3.f.a
    public String g() {
        return this.f14388c;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((this.f14386a.hashCode() ^ 1000003) * 1000003) ^ this.f14387b.hashCode()) * 1000003) ^ this.f14388c.hashCode()) * 1000003) ^ this.f14389d.hashCode()) * 1000003) ^ this.f14390e) * 1000003;
        String str = this.f14391f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f14386a + ", versionCode=" + this.f14387b + ", versionName=" + this.f14388c + ", installUuid=" + this.f14389d + ", deliveryMechanism=" + this.f14390e + ", unityVersion=" + this.f14391f + "}";
    }
}
