package hc;

/* loaded from: classes3.dex */
public class v extends w implements ob.j {

    /* renamed from: f, reason: collision with root package name */
    protected String f28830f;

    public v(String str, String str2, String str3, String str4, String str5) {
        o(str, str2, str3, str4, str5);
    }

    @Override // hc.w
    public int hashCode() {
        int hashCode = super.hashCode();
        String str = this.f28830f;
        return str != null ? hashCode + str.hashCode() : hashCode;
    }

    @Override // ob.j
    public String i() {
        return this.f28830f;
    }

    @Override // hc.w
    public void j() {
        super.j();
        this.f28830f = null;
    }

    public void o(String str, String str2, String str3, String str4, String str5) {
        p(str, str2, str3, str4, str5, null);
    }

    public void p(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f28830f = str;
        n(str2, str3, str4, str5, str6);
    }

    @Override // hc.w
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.f28830f;
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(':');
        String str2 = this.f28831a;
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        stringBuffer.append(':');
        String str3 = this.f28832b;
        if (str3 != null) {
            stringBuffer.append(str3);
        }
        stringBuffer.append(':');
        String str4 = this.f28833c;
        if (str4 != null) {
            stringBuffer.append(str4);
        }
        stringBuffer.append(':');
        String str5 = this.f28834d;
        if (str5 != null) {
            stringBuffer.append(str5);
        }
        stringBuffer.append(':');
        String str6 = this.f28835e;
        if (str6 != null) {
            stringBuffer.append(str6);
        }
        return stringBuffer.toString();
    }
}
