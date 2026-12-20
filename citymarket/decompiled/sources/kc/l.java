package kc;

/* loaded from: classes3.dex */
public class l extends ic.k {

    /* renamed from: b, reason: collision with root package name */
    protected String f30306b;

    /* renamed from: c, reason: collision with root package name */
    protected String f30307c;

    /* renamed from: d, reason: collision with root package name */
    protected String f30308d;

    /* renamed from: e, reason: collision with root package name */
    protected String f30309e;

    /* renamed from: f, reason: collision with root package name */
    protected int f30310f;

    /* renamed from: g, reason: collision with root package name */
    protected int f30311g;

    /* renamed from: h, reason: collision with root package name */
    protected int f30312h;

    public l(ic.h hVar, String str) {
        super(str);
        this.f30310f = -1;
        this.f30311g = -1;
        this.f30312h = -1;
        if (hVar != null) {
            this.f30306b = hVar.a();
            this.f30307c = hVar.c();
            this.f30308d = hVar.e();
            this.f30309e = hVar.d();
            this.f30310f = hVar.f();
            this.f30311g = hVar.b();
            this.f30312h = hVar.g();
        }
    }

    public int b() {
        return this.f30311g;
    }

    public String c() {
        return this.f30308d;
    }

    public int d() {
        return this.f30310f;
    }

    public String e() {
        return this.f30306b;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Exception a10;
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.f30306b;
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(':');
        String str2 = this.f30307c;
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        stringBuffer.append(':');
        String str3 = this.f30308d;
        if (str3 != null) {
            stringBuffer.append(str3);
        }
        stringBuffer.append(':');
        String str4 = this.f30309e;
        if (str4 != null) {
            stringBuffer.append(str4);
        }
        stringBuffer.append(':');
        stringBuffer.append(this.f30310f);
        stringBuffer.append(':');
        stringBuffer.append(this.f30311g);
        stringBuffer.append(':');
        stringBuffer.append(this.f30312h);
        stringBuffer.append(':');
        String message = getMessage();
        if (message == null && (a10 = a()) != null) {
            message = a10.getMessage();
        }
        if (message != null) {
            stringBuffer.append(message);
        }
        return stringBuffer.toString();
    }

    public l(ic.h hVar, String str, Exception exc) {
        super(str, exc);
        this.f30310f = -1;
        this.f30311g = -1;
        this.f30312h = -1;
        if (hVar != null) {
            this.f30306b = hVar.a();
            this.f30307c = hVar.c();
            this.f30308d = hVar.e();
            this.f30309e = hVar.d();
            this.f30310f = hVar.f();
            this.f30311g = hVar.b();
            this.f30312h = hVar.g();
        }
    }
}
