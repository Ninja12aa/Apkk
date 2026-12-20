package com.genexus.xml;

/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: a, reason: collision with root package name */
    private String f7836a;

    /* renamed from: b, reason: collision with root package name */
    private String f7837b;

    public g(String str, String str2) {
        k(str);
        j(str2);
    }

    @Override // com.genexus.xml.e
    public String f() {
        return this.f7837b;
    }

    @Override // com.genexus.xml.e
    public String g() {
        return this.f7837b;
    }

    @Override // com.genexus.xml.e
    public int h() {
        return 64;
    }

    @Override // com.genexus.xml.e
    public String i() {
        return this.f7836a;
    }

    @Override // com.genexus.xml.e
    public void j(String str) {
        if (str == null) {
            str = "";
        }
        this.f7836a = str;
    }

    public void k(String str) {
        if (str == null) {
            str = "";
        }
        this.f7837b = str;
    }
}
