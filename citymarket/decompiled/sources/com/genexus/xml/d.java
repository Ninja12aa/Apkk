package com.genexus.xml;

/* loaded from: classes.dex */
public abstract class d extends e {

    /* renamed from: a, reason: collision with root package name */
    private String f7830a;

    /* renamed from: b, reason: collision with root package name */
    private String f7831b;

    /* renamed from: c, reason: collision with root package name */
    private String f7832c;

    /* renamed from: d, reason: collision with root package name */
    private String f7833d;

    d(String str, String str2, String str3, String str4) {
        l(str);
        n(str2);
        k(str3);
        m(str4);
    }

    @Override // com.genexus.xml.e
    public String f() {
        return this.f7832c;
    }

    @Override // com.genexus.xml.e
    public String g() {
        return this.f7830a;
    }

    public void k(String str) {
        if (str == null) {
            str = "";
        }
        this.f7832c = str;
    }

    public void l(String str) {
        if (str == null) {
            str = "";
        }
        this.f7830a = str;
    }

    public void m(String str) {
        if (str == null) {
            str = "";
        }
        this.f7833d = str;
    }

    public void n(String str) {
        if (str == null) {
            str = "";
        }
        this.f7831b = str;
    }
}
