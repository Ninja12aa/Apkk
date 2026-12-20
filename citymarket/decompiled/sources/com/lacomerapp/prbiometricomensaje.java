package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prbiometricomensaje extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19420i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f19421j;

    /* renamed from: k, reason: collision with root package name */
    private String f19422k;

    /* renamed from: l, reason: collision with root package name */
    private String f19423l;

    /* renamed from: m, reason: collision with root package name */
    private String f19424m;

    /* renamed from: n, reason: collision with root package name */
    private String f19425n;

    /* renamed from: o, reason: collision with root package name */
    private String f19426o;

    /* renamed from: p, reason: collision with root package name */
    private String f19427p;

    /* renamed from: q, reason: collision with root package name */
    private String f19428q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f19429r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19430s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19431t;

    public prbiometricomensaje(int i10) {
        super(i10, new u0(prbiometricomensaje.class), "");
    }

    private void k(String str, String[] strArr, String[] strArr2, String[] strArr3) {
        this.f19422k = str;
        this.f19429r = strArr;
        this.f19430s = strArr2;
        this.f19431t = strArr3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        j(hVar.k("bioDesc"), strArr, strArr2, strArr3);
        hVar.b("bioTitulo", d0.trim(strArr[0]));
        hVar.b("bioSubTitulo", d0.trim(strArr2[0]));
        hVar.b("bioDescripcion", d0.trim(strArr3[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19429r[0] = this.f19423l;
        this.f19430s[0] = this.f19424m;
        this.f19431t[0] = this.f19425n;
        h();
        g();
    }

    public void j(String str, String[] strArr, String[] strArr2, String[] strArr3) {
        k(str, strArr, strArr2, strArr3);
    }

    public void l() {
        this.f19423l = "";
        this.f19424m = "";
        this.f19425n = "";
        this.f19426o = "";
        this.f19427p = "";
        this.f19428q = "";
        this.f19420i = "";
        this.f19421j = new String[1];
    }

    protected void m() {
        String str = this.f19426o;
        this.f19420i = str;
        this.f19421j[0] = str;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_TITULO_TXT_1", false, this.f19421j);
        String[] strArr = this.f19421j;
        this.f19426o = strArr[0];
        String str2 = this.f19427p;
        this.f19420i = str2;
        strArr[0] = str2;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_TITULO_TXT_2", false, this.f19421j);
        String str3 = this.f19421j[0];
        this.f19420i = str3;
        this.f19427p = str3;
        String str4 = d0.trim(this.f19426o) + d0.trim(this.f19427p);
        this.f19423l = str4;
        this.f19423l = d0.strReplace(str4, "[[BIO_DESC]]", this.f19422k);
        String str5 = this.f19426o;
        this.f19420i = str5;
        this.f19421j[0] = str5;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_SUBTITULO_TXT_1", false, this.f19421j);
        String[] strArr2 = this.f19421j;
        this.f19426o = strArr2[0];
        String str6 = this.f19427p;
        this.f19420i = str6;
        strArr2[0] = str6;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_SUBTITULO_TXT_2", false, this.f19421j);
        String[] strArr3 = this.f19421j;
        this.f19427p = strArr3[0];
        String str7 = this.f19428q;
        this.f19420i = str7;
        strArr3[0] = str7;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_SUBTITULO_TXT_3", false, this.f19421j);
        String str8 = this.f19421j[0];
        this.f19420i = str8;
        this.f19428q = str8;
        String str9 = d0.trim(this.f19426o) + d0.trim(this.f19427p) + d0.trim(this.f19428q);
        this.f19424m = str9;
        this.f19424m = d0.strReplace(str9, "[[BIO_DESC]]", this.f19422k);
        String str10 = this.f19426o;
        this.f19420i = str10;
        this.f19421j[0] = str10;
        new lpropiedad_001(this.f28598a, this.f28599b).j("BIO_DESCRIPTION_TXT", false, this.f19421j);
        String str11 = this.f19421j[0];
        this.f19420i = str11;
        this.f19426o = str11;
        this.f19425n = str11;
        this.f19425n = d0.strReplace(str11, "[[BIO_DESC]]", this.f19422k);
        i();
    }
}
