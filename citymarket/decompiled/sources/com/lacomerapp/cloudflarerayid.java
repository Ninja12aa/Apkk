package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cloudflarerayid extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f17778i;

    /* renamed from: j, reason: collision with root package name */
    private int f17779j;

    /* renamed from: k, reason: collision with root package name */
    private String f17780k;

    /* renamed from: l, reason: collision with root package name */
    private String f17781l;

    /* renamed from: m, reason: collision with root package name */
    private String f17782m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f17783n;

    public cloudflarerayid(int i10) {
        super(i10, new u0(cloudflarerayid.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f17780k = str;
        this.f17783n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("Data"), strArr);
        hVar.b("RayId", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17783n[0] = this.f17782m;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f17782m = "";
        this.f17781l = "";
    }

    protected void m() {
        int strSearch = d0.strSearch(this.f17780k, "Cloudflare Ray ID:", 1);
        this.f17778i = strSearch;
        if (strSearch > 0) {
            int strSearch2 = d0.strSearch(this.f17780k, "</strong>", strSearch + 1);
            this.f17779j = strSearch2;
            int i10 = this.f17778i;
            if (strSearch2 > i10) {
                String substring = d0.substring(this.f17780k, i10, strSearch2 - i10);
                this.f17781l = substring;
                String strReplace = d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(substring, "Cloudflare Ray ID:", ""), "</strong>", ""), "<strong class=\"font-semibold\">", ""), "<strong>", "");
                this.f17781l = strReplace;
                this.f17782m = d0.trim(strReplace);
            }
        }
        i();
    }

    public cloudflarerayid(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
