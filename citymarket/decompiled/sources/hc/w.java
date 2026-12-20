package hc;

/* loaded from: classes3.dex */
public class w implements ic.i {

    /* renamed from: a, reason: collision with root package name */
    protected String f28831a;

    /* renamed from: b, reason: collision with root package name */
    protected String f28832b;

    /* renamed from: c, reason: collision with root package name */
    protected String f28833c;

    /* renamed from: d, reason: collision with root package name */
    protected String f28834d;

    /* renamed from: e, reason: collision with root package name */
    protected String f28835e;

    public w() {
    }

    public w(String str, String str2, String str3, String str4) {
        n(str, str2, str3, str4, null);
    }

    @Override // ic.i
    public String a() {
        return this.f28831a;
    }

    @Override // ic.i
    public String c() {
        return this.f28832b;
    }

    @Override // ic.i
    public String d() {
        return this.f28833c;
    }

    @Override // ic.i
    public String e() {
        return this.f28834d;
    }

    @Override // ic.i
    public void g(String str) {
        this.f28833c = str;
    }

    @Override // ic.i
    public void h(String str) {
        this.f28834d = str;
    }

    public int hashCode() {
        String str = this.f28831a;
        int hashCode = str != null ? str.hashCode() : 0;
        String str2 = this.f28832b;
        if (str2 != null) {
            hashCode += str2.hashCode();
        }
        String str3 = this.f28833c;
        if (str3 != null) {
            hashCode += str3.hashCode();
        }
        String str4 = this.f28834d;
        if (str4 != null) {
            hashCode += str4.hashCode();
        }
        String str5 = this.f28835e;
        return str5 != null ? hashCode + str5.hashCode() : hashCode;
    }

    public void j() {
        this.f28831a = null;
        this.f28832b = null;
        this.f28833c = null;
        this.f28834d = null;
        this.f28835e = null;
    }

    public void k(String str) {
        this.f28832b = str;
    }

    public void l(String str) {
        this.f28835e = str;
    }

    public void m(String str, String str2, String str3, String str4) {
        n(str, str2, str3, str4, null);
    }

    public void n(String str, String str2, String str3, String str4, String str5) {
        this.f28831a = str;
        this.f28832b = str2;
        this.f28833c = str3;
        this.f28834d = str4;
        this.f28835e = str5;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.f28831a;
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(':');
        String str2 = this.f28832b;
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        stringBuffer.append(':');
        String str3 = this.f28833c;
        if (str3 != null) {
            stringBuffer.append(str3);
        }
        stringBuffer.append(':');
        String str4 = this.f28834d;
        if (str4 != null) {
            stringBuffer.append(str4);
        }
        stringBuffer.append(':');
        String str5 = this.f28835e;
        if (str5 != null) {
            stringBuffer.append(str5);
        }
        return stringBuffer.toString();
    }
}
