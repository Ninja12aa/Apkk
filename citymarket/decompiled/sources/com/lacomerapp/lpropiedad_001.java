package com.lacomerapp;

import com.lacomerapp.mobile.propiedadoffline;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedad_001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18685i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18686j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18687k;

    /* renamed from: l, reason: collision with root package name */
    private String f18688l;

    /* renamed from: m, reason: collision with root package name */
    private String f18689m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18690n;

    public lpropiedad_001(int i10) {
        super(i10, new u0(lpropiedad_001.class), "");
    }

    private void k(String str, boolean z10, String[] strArr) {
        this.f18688l = str;
        this.f18687k = z10;
        this.f18690n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("Id_propiedad"), d0.boolval(hVar.k("IsCifra")), strArr);
        hVar.b("VALOR", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18690n[0] = this.f18689m;
        h();
        g();
    }

    public void j(String str, boolean z10, String[] strArr) {
        k(str, z10, strArr);
    }

    public void l() {
        this.f18689m = "";
        this.f18685i = "";
        this.f18686j = new String[1];
    }

    protected void m() {
        String str = this.f18689m;
        this.f18685i = str;
        this.f18686j[0] = str;
        new propiedadoffline(this.f28598a, this.f28599b).j(this.f18688l, this.f18686j);
        String[] strArr = this.f18686j;
        String str2 = strArr[0];
        this.f18685i = str2;
        this.f18689m = str2;
        if (this.f18687k) {
            this.f18685i = str2;
            strArr[0] = str2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f18689m, this.f18686j);
            String str3 = this.f18686j[0];
            this.f18685i = str3;
            this.f18689m = str3;
        }
        i();
    }

    public lpropiedad_001(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
