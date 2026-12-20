package com.lacomerapp;

import com.lacomerapp.mobile.propiedadoffline;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedadapp_01 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18726i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18727j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18728k;

    /* renamed from: l, reason: collision with root package name */
    private String f18729l;

    /* renamed from: m, reason: collision with root package name */
    private String f18730m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18731n;

    public lpropiedadapp_01(int i10) {
        super(i10, new u0(lpropiedadapp_01.class), "");
    }

    private void k(String str, boolean z10, String[] strArr) {
        this.f18729l = str;
        this.f18728k = z10;
        this.f18731n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("ID_PROPIEDAD"), d0.boolval(hVar.k("IsEncript")), strArr);
        hVar.b("VALOR", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18731n[0] = this.f18730m;
        h();
        g();
    }

    public void j(String str, boolean z10, String[] strArr) {
        k(str, z10, strArr);
    }

    public void l() {
        this.f18730m = "";
        this.f18726i = "";
        this.f18727j = new String[1];
    }

    protected void m() {
        String str = this.f18730m;
        this.f18726i = str;
        this.f18727j[0] = str;
        new propiedadoffline(this.f28598a, this.f28599b).j(this.f18729l, this.f18727j);
        String[] strArr = this.f18727j;
        String str2 = strArr[0];
        this.f18726i = str2;
        this.f18730m = str2;
        if (this.f18728k) {
            this.f18726i = str2;
            strArr[0] = str2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f18730m, this.f18727j);
            String str3 = this.f18727j[0];
            this.f18726i = str3;
            this.f18730m = str3;
        }
        i();
    }
}
