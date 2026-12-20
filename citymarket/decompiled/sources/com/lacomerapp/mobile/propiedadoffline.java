package com.lacomerapp.mobile;

import b2.g;
import b2.h;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.lacomerapp.lfirebasecrash;
import h2.d0;
import h2.u0;
import h2.y;
import m6.f;
import m6.n;

/* loaded from: classes3.dex */
public final class propiedadoffline extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19185i;

    /* renamed from: j, reason: collision with root package name */
    private String f19186j;

    /* renamed from: k, reason: collision with root package name */
    private String f19187k;

    /* renamed from: l, reason: collision with root package name */
    private String f19188l;

    /* renamed from: m, reason: collision with root package name */
    private String f19189m;

    /* renamed from: n, reason: collision with root package name */
    private String f19190n;

    /* renamed from: o, reason: collision with root package name */
    private String f19191o;

    /* renamed from: p, reason: collision with root package name */
    private String f19192p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f19193q;

    /* renamed from: r, reason: collision with root package name */
    private n f19194r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19195s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19196t;

    public propiedadoffline(int i10) {
        super(i10, new u0(propiedadoffline.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19188l = str;
        this.f19193q = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        String[] strArr = {""};
        j(hVar.k("ID_PROPIEDAD"), strArr);
        hVar.b("Valor", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19193q[0] = this.f19189m;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19189m = "";
        this.f19190n = "";
        this.f19195s = new String[]{""};
        this.f19196t = new String[]{""};
        this.f19191o = "";
        this.f19192p = "";
        this.f19187k = "";
        this.f19186j = "";
        this.f19194r = new f(this.f28599b, this.f28598a, new b(), new Object[]{new Object[]{this.f19195s, this.f19196t}});
        this.f19186j = "Mobile.PropiedadOffline";
    }

    protected void m() {
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("HM_TAB_FCH");
        this.f19190n = k10;
        if (d0.strcmp("", k10) != 0) {
            this.f19185i = (byte) 0;
            this.f19194r.f(0, new Object[]{this.f19188l});
            if (this.f19194r.a(0) != 101) {
                this.f19191o = this.f19195s[0];
                String str = this.f19196t[0];
                this.f19192p = str;
                this.f19185i = (byte) 1;
                this.f19189m = d0.trim(str);
            }
            this.f19194r.c(0);
            if (this.f19185i == 0) {
                this.f19187k = "Propiedad no encontrada: " + this.f19188l;
                new lfirebasecrash(this.f28598a, this.f28599b).j(this.f19186j, this.f19187k);
            }
        }
        i();
    }

    public propiedadoffline(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
