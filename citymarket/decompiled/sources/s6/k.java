package s6;

import java.io.Serializable;

/* loaded from: classes.dex */
public class k implements Serializable, h {

    /* renamed from: a, reason: collision with root package name */
    protected String f33945a;

    /* renamed from: b, reason: collision with root package name */
    protected String f33946b;

    /* renamed from: c, reason: collision with root package name */
    protected int f33947c;

    /* renamed from: d, reason: collision with root package name */
    protected String f33948d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f33949e;

    /* renamed from: f, reason: collision with root package name */
    protected m9.e f33950f;

    public k(String str, String str2, int i10, String str3) {
        this.f33950f = new m9.e();
        this.f33945a = str;
        this.f33946b = str2;
        this.f33947c = i10;
        this.f33948d = str3;
        this.f33949e = false;
    }

    @Override // s6.h
    public void FromJSONObject(m9.b bVar) {
    }

    @Override // s6.h, s6.i
    public Object GetJSONObject() {
        f();
        return this.f33950f;
    }

    public void a(String str, Object obj) {
        try {
            this.f33950f.k(str, obj);
        } catch (Exception unused) {
        }
    }

    public String b() {
        return this.f33948d;
    }

    public String c() {
        return this.f33945a;
    }

    public String d() {
        return this.f33946b;
    }

    public int e() {
        return this.f33947c;
    }

    public void f() {
        a("id", d());
        a("text", c());
        a("type", new Integer(e()));
        a("att", b());
    }

    public k(String str, String str2, int i10, String str3, boolean z10) {
        this.f33950f = new m9.e();
        this.f33945a = str;
        this.f33946b = str2;
        this.f33947c = i10;
        this.f33948d = str3;
        this.f33949e = z10;
    }

    @Override // s6.h
    public Object GetJSONObject(boolean z10) {
        return GetJSONObject();
    }
}
