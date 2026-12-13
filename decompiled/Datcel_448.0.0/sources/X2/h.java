package X2;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f7375a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7376b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7377c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7378d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7379e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7380f;

    /* renamed from: g, reason: collision with root package name */
    public final String f7381g;

    /* renamed from: h, reason: collision with root package name */
    public final String f7382h;

    /* renamed from: i, reason: collision with root package name */
    public final String f7383i;

    /* renamed from: j, reason: collision with root package name */
    public final String f7384j;

    /* renamed from: k, reason: collision with root package name */
    public final String f7385k;
    public final String l;

    public h(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f7375a = num;
        this.f7376b = str;
        this.f7377c = str2;
        this.f7378d = str3;
        this.f7379e = str4;
        this.f7380f = str5;
        this.f7381g = str6;
        this.f7382h = str7;
        this.f7383i = str8;
        this.f7384j = str9;
        this.f7385k = str10;
        this.l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            Integer num = this.f7375a;
            if (num != null ? num.equals(((h) aVar).f7375a) : ((h) aVar).f7375a == null) {
                String str = this.f7376b;
                if (str != null ? str.equals(((h) aVar).f7376b) : ((h) aVar).f7376b == null) {
                    String str2 = this.f7377c;
                    if (str2 != null ? str2.equals(((h) aVar).f7377c) : ((h) aVar).f7377c == null) {
                        String str3 = this.f7378d;
                        if (str3 != null ? str3.equals(((h) aVar).f7378d) : ((h) aVar).f7378d == null) {
                            String str4 = this.f7379e;
                            if (str4 != null ? str4.equals(((h) aVar).f7379e) : ((h) aVar).f7379e == null) {
                                String str5 = this.f7380f;
                                if (str5 != null ? str5.equals(((h) aVar).f7380f) : ((h) aVar).f7380f == null) {
                                    String str6 = this.f7381g;
                                    if (str6 != null ? str6.equals(((h) aVar).f7381g) : ((h) aVar).f7381g == null) {
                                        String str7 = this.f7382h;
                                        if (str7 != null ? str7.equals(((h) aVar).f7382h) : ((h) aVar).f7382h == null) {
                                            String str8 = this.f7383i;
                                            if (str8 != null ? str8.equals(((h) aVar).f7383i) : ((h) aVar).f7383i == null) {
                                                String str9 = this.f7384j;
                                                if (str9 != null ? str9.equals(((h) aVar).f7384j) : ((h) aVar).f7384j == null) {
                                                    String str10 = this.f7385k;
                                                    if (str10 != null ? str10.equals(((h) aVar).f7385k) : ((h) aVar).f7385k == null) {
                                                        String str11 = this.l;
                                                        if (str11 != null ? str11.equals(((h) aVar).l) : ((h) aVar).l == null) {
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
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f7375a;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f7376b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f7377c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f7378d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f7379e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f7380f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f7381g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f7382h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f7383i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f7384j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f7385k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return (str11 != null ? str11.hashCode() : 0) ^ hashCode11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f7375a);
        sb.append(", model=");
        sb.append(this.f7376b);
        sb.append(", hardware=");
        sb.append(this.f7377c);
        sb.append(", device=");
        sb.append(this.f7378d);
        sb.append(", product=");
        sb.append(this.f7379e);
        sb.append(", osBuild=");
        sb.append(this.f7380f);
        sb.append(", manufacturer=");
        sb.append(this.f7381g);
        sb.append(", fingerprint=");
        sb.append(this.f7382h);
        sb.append(", locale=");
        sb.append(this.f7383i);
        sb.append(", country=");
        sb.append(this.f7384j);
        sb.append(", mccMnc=");
        sb.append(this.f7385k);
        sb.append(", applicationBuild=");
        return B2.v.n(sb, this.l, "}");
    }
}
