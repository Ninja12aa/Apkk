package W4;

/* JADX INFO: compiled from: AutoValue_AndroidClientInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends W4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f8830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f8839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f8840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f8841l;

    /* JADX INFO: renamed from: W4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_AndroidClientInfo.java */
    public static final class C0121b extends W4.a.AbstractC0120a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f8842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f8845d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f8846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f8847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f8848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f8849h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f8850i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f8851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f8852k;
    }

    private b(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f8830a = num;
        this.f8831b = str;
        this.f8832c = str2;
        this.f8833d = str3;
        this.f8834e = str4;
        this.f8835f = str5;
        this.f8836g = str6;
        this.f8837h = str7;
        this.f8838i = str8;
        this.f8839j = str9;
        this.f8840k = str10;
        this.f8841l = str11;
    }

    @Override // W4.a
    public final String a() {
        return this.f8841l;
    }

    @Override // W4.a
    public final String b() {
        return this.f8839j;
    }

    @Override // W4.a
    public final String c() {
        return this.f8833d;
    }

    @Override // W4.a
    public final String d() {
        return this.f8837h;
    }

    @Override // W4.a
    public final String e() {
        return this.f8832c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof W4.a)) {
            return false;
        }
        W4.a aVar = (W4.a) obj;
        Integer num = this.f8830a;
        if (num != null ? num.equals(aVar.l()) : aVar.l() == null) {
            String str = this.f8831b;
            if (str != null ? str.equals(aVar.i()) : aVar.i() == null) {
                String str2 = this.f8832c;
                if (str2 != null ? str2.equals(aVar.e()) : aVar.e() == null) {
                    String str3 = this.f8833d;
                    if (str3 != null ? str3.equals(aVar.c()) : aVar.c() == null) {
                        String str4 = this.f8834e;
                        if (str4 != null ? str4.equals(aVar.k()) : aVar.k() == null) {
                            String str5 = this.f8835f;
                            if (str5 != null ? str5.equals(aVar.j()) : aVar.j() == null) {
                                String str6 = this.f8836g;
                                if (str6 != null ? str6.equals(aVar.g()) : aVar.g() == null) {
                                    String str7 = this.f8837h;
                                    if (str7 != null ? str7.equals(aVar.d()) : aVar.d() == null) {
                                        String str8 = this.f8838i;
                                        if (str8 != null ? str8.equals(aVar.f()) : aVar.f() == null) {
                                            String str9 = this.f8839j;
                                            if (str9 != null ? str9.equals(aVar.b()) : aVar.b() == null) {
                                                String str10 = this.f8840k;
                                                if (str10 != null ? str10.equals(aVar.h()) : aVar.h() == null) {
                                                    String str11 = this.f8841l;
                                                    if (str11 == null) {
                                                        if (aVar.a() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(aVar.a())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // W4.a
    public final String f() {
        return this.f8838i;
    }

    @Override // W4.a
    public final String g() {
        return this.f8836g;
    }

    @Override // W4.a
    public final String h() {
        return this.f8840k;
    }

    public final int hashCode() {
        Integer num = this.f8830a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f8831b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f8832c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f8833d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f8834e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f8835f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f8836g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f8837h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f8838i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f8839j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f8840k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f8841l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    @Override // W4.a
    public final String i() {
        return this.f8831b;
    }

    @Override // W4.a
    public final String j() {
        return this.f8835f;
    }

    @Override // W4.a
    public final String k() {
        return this.f8834e;
    }

    @Override // W4.a
    public final Integer l() {
        return this.f8830a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f8830a);
        sb2.append(", model=");
        sb2.append(this.f8831b);
        sb2.append(", hardware=");
        sb2.append(this.f8832c);
        sb2.append(", device=");
        sb2.append(this.f8833d);
        sb2.append(", product=");
        sb2.append(this.f8834e);
        sb2.append(", osBuild=");
        sb2.append(this.f8835f);
        sb2.append(", manufacturer=");
        sb2.append(this.f8836g);
        sb2.append(", fingerprint=");
        sb2.append(this.f8837h);
        sb2.append(", locale=");
        sb2.append(this.f8838i);
        sb2.append(", country=");
        sb2.append(this.f8839j);
        sb2.append(", mccMnc=");
        sb2.append(this.f8840k);
        sb2.append(", applicationBuild=");
        return p246p8.a.h(this.f8841l, "}", sb2);
    }
}
