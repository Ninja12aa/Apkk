package l2;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public final class m extends AbstractC1522a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10659a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10660b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10661c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10662d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10663e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10664f;

    /* renamed from: g, reason: collision with root package name */
    public final String f10665g;

    /* renamed from: h, reason: collision with root package name */
    public final String f10666h;

    /* renamed from: i, reason: collision with root package name */
    public final String f10667i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final String f10668k;

    /* renamed from: l, reason: collision with root package name */
    public final String f10669l;

    public m(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f10659a = num;
        this.f10660b = str;
        this.f10661c = str2;
        this.f10662d = str3;
        this.f10663e = str4;
        this.f10664f = str5;
        this.f10665g = str6;
        this.f10666h = str7;
        this.f10667i = str8;
        this.j = str9;
        this.f10668k = str10;
        this.f10669l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1522a) {
            AbstractC1522a abstractC1522a = (AbstractC1522a) obj;
            Integer num = this.f10659a;
            if (num != null ? num.equals(((m) abstractC1522a).f10659a) : ((m) abstractC1522a).f10659a == null) {
                String str = this.f10660b;
                if (str != null ? str.equals(((m) abstractC1522a).f10660b) : ((m) abstractC1522a).f10660b == null) {
                    String str2 = this.f10661c;
                    if (str2 != null ? str2.equals(((m) abstractC1522a).f10661c) : ((m) abstractC1522a).f10661c == null) {
                        String str3 = this.f10662d;
                        if (str3 != null ? str3.equals(((m) abstractC1522a).f10662d) : ((m) abstractC1522a).f10662d == null) {
                            String str4 = this.f10663e;
                            if (str4 != null ? str4.equals(((m) abstractC1522a).f10663e) : ((m) abstractC1522a).f10663e == null) {
                                String str5 = this.f10664f;
                                if (str5 != null ? str5.equals(((m) abstractC1522a).f10664f) : ((m) abstractC1522a).f10664f == null) {
                                    String str6 = this.f10665g;
                                    if (str6 != null ? str6.equals(((m) abstractC1522a).f10665g) : ((m) abstractC1522a).f10665g == null) {
                                        String str7 = this.f10666h;
                                        if (str7 != null ? str7.equals(((m) abstractC1522a).f10666h) : ((m) abstractC1522a).f10666h == null) {
                                            String str8 = this.f10667i;
                                            if (str8 != null ? str8.equals(((m) abstractC1522a).f10667i) : ((m) abstractC1522a).f10667i == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(((m) abstractC1522a).j) : ((m) abstractC1522a).j == null) {
                                                    String str10 = this.f10668k;
                                                    if (str10 != null ? str10.equals(((m) abstractC1522a).f10668k) : ((m) abstractC1522a).f10668k == null) {
                                                        String str11 = this.f10669l;
                                                        if (str11 != null ? str11.equals(((m) abstractC1522a).f10669l) : ((m) abstractC1522a).f10669l == null) {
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
        Integer num = this.f10659a;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f10660b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f10661c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10662d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f10663e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f10664f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f10665g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f10666h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f10667i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f10668k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f10669l;
        return (str11 != null ? str11.hashCode() : 0) ^ hashCode11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f10659a);
        sb.append(", model=");
        sb.append(this.f10660b);
        sb.append(", hardware=");
        sb.append(this.f10661c);
        sb.append(", device=");
        sb.append(this.f10662d);
        sb.append(", product=");
        sb.append(this.f10663e);
        sb.append(", osBuild=");
        sb.append(this.f10664f);
        sb.append(", manufacturer=");
        sb.append(this.f10665g);
        sb.append(", fingerprint=");
        sb.append(this.f10666h);
        sb.append(", locale=");
        sb.append(this.f10667i);
        sb.append(", country=");
        sb.append(this.j);
        sb.append(", mccMnc=");
        sb.append(this.f10668k);
        sb.append(", applicationBuild=");
        return AbstractC0020i.m(sb, this.f10669l, "}");
    }
}
