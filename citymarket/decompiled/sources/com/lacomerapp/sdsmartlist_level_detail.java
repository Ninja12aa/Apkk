package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdsmartlist_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22240i;

    /* renamed from: j, reason: collision with root package name */
    private int f22241j;

    /* renamed from: k, reason: collision with root package name */
    private long f22242k;

    /* renamed from: l, reason: collision with root package name */
    private String f22243l;

    /* renamed from: m, reason: collision with root package name */
    private String f22244m;

    /* renamed from: n, reason: collision with root package name */
    private String f22245n;

    /* renamed from: o, reason: collision with root package name */
    private String f22246o;

    /* renamed from: p, reason: collision with root package name */
    private String f22247p;

    /* renamed from: q, reason: collision with root package name */
    private String f22248q;

    /* renamed from: r, reason: collision with root package name */
    private String f22249r;

    /* renamed from: s, reason: collision with root package name */
    private String f22250s;

    /* renamed from: t, reason: collision with root package name */
    private SdtSDSmartList_Level_DetailSdt[] f22251t;

    /* renamed from: u, reason: collision with root package name */
    private b2.b f22252u;

    /* renamed from: v, reason: collision with root package name */
    private b0 f22253v;

    /* renamed from: w, reason: collision with root package name */
    private h2.p f22254w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDSmartList_Level_DetailSdt f22255x;

    public sdsmartlist_level_detail(int i10) {
        super(i10, new u0(sdsmartlist_level_detail.class), "");
    }

    private void k(String str, long j10, String str2, String str3, String str4, int i10, SdtSDSmartList_Level_DetailSdt[] sdtSDSmartList_Level_DetailSdtArr) {
        this.f22244m = str;
        this.f22242k = j10;
        this.f22245n = str2;
        this.f22246o = str3;
        this.f22247p = str4;
        this.f22240i = i10;
        this.f22251t = sdtSDSmartList_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSmartList_Level_DetailSdt[] sdtSDSmartList_Level_DetailSdtArr = {new SdtSDSmartList_Level_DetailSdt()};
        j(hVar.k("Formato"), d0.lval(hVar.k("ListaId")), hVar.k("ListaDesc"), hVar.k("JsonArticulos"), hVar.k("classViewAll"), (int) d0.lval(hVar.k("gxid")), sdtSDSmartList_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSmartList_Level_Detail", null);
        SdtSDSmartList_Level_DetailSdt sdtSDSmartList_Level_DetailSdt = sdtSDSmartList_Level_DetailSdtArr[0];
        if (sdtSDSmartList_Level_DetailSdt != null) {
            sdtSDSmartList_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22251t[0] = this.f22255x;
        h();
        g();
    }

    public void j(String str, long j10, String str2, String str3, String str4, int i10, SdtSDSmartList_Level_DetailSdt[] sdtSDSmartList_Level_DetailSdtArr) {
        k(str, j10, str2, str3, str4, i10, sdtSDSmartList_Level_DetailSdtArr);
    }

    public void l() {
        this.f22255x = new SdtSDSmartList_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22243l = "";
        this.f22252u = b2.a.f5233a.k();
        this.f22250s = "";
        this.f22248q = "";
        this.f22254w = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.f22249r = "";
        this.f22253v = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f22240i, 8, 0);
        this.f22243l = str3;
        if (d0.strcmp(this.f22252u.b(str3), "") == 0) {
            this.f22250s = this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g());
            this.f22248q = h2.r.d(this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22252u.setObject(this.f22243l + "gxvar_Articulos", this.f22254w);
            this.f22252u.c(this.f22243l + "gxvar_Iconocerrar", this.f22248q);
            this.f22252u.c(this.f22243l, "true");
        } else {
            this.f22254w = (h2.p) this.f22252u.getObject(this.f22243l + "gxvar_Articulos");
            this.f22248q = this.f22252u.b(this.f22243l + "gxvar_Iconocerrar");
            this.f22250s = "";
        }
        this.f22254w.H(this.f22246o, null);
        this.f22241j = 1;
        while (this.f22241j <= this.f22254w.size()) {
            h2.p pVar = this.f22254w;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f22241j - 1));
            if (d0.strcmp(((SdtSDTProducto) this.f22254w.E()).getgxTv_SdtSDTProducto_Artean(), "viewAll") == 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f22249r);
                sb4.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                sb4.append("[\"Tbviewall\",\"Visible\",\"True\"]");
                this.f22249r = sb4.toString();
                sb2 = new StringBuilder();
                sb2.append(this.f22249r);
                sb2.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtviewall\",\"Class\",\"");
                sb2.append(d0.encodeJSON(this.f22247p));
                str = "\"]";
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f22249r);
                sb2.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                str = "[\"Tbviewall\",\"Visible\",\"False\"]";
            }
            sb2.append(str);
            this.f22249r = sb2.toString();
            if (d0.strcmp("", ((SdtSDTProducto) this.f22254w.E()).getgxTv_SdtSDTProducto_Articulospromocion()) == 0 || d0.strcmp("", ((SdtSDTProducto) this.f22254w.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) == 0) {
                if (d0.strcmp("", ((SdtSDTProducto) this.f22254w.E()).getgxTv_SdtSDTProducto_Articulospromocion()) != 0) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.f22249r);
                    sb5.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    sb5.append("[\"Tbpromo1\",\"Visible\",\"False\"]");
                    this.f22249r = sb5.toString();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(this.f22249r);
                    sb6.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    sb6.append("[\"Tbpromo2\",\"Visible\",\"True\"]");
                    this.f22249r = sb6.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.f22249r);
                    sb3.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    str2 = "[\"Tbpromo3\",\"Visible\",\"False\"]";
                } else if (d0.strcmp("", ((SdtSDTProducto) this.f22254w.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(this.f22249r);
                    sb7.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    sb7.append("[\"Tbpromo1\",\"Visible\",\"False\"]");
                    this.f22249r = sb7.toString();
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.f22249r);
                    sb8.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    sb8.append("[\"Tbpromo2\",\"Visible\",\"False\"]");
                    this.f22249r = sb8.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.f22249r);
                    sb3.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                    str2 = "[\"Tbpromo3\",\"Visible\",\"True\"]";
                } else {
                    String str4 = "[" + this.f22249r + "]";
                    this.f22249r = str4;
                    this.f22253v.l(str4, 0);
                    this.f22249r = "";
                    this.f22241j++;
                }
                sb3.append(str2);
            } else {
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.f22249r);
                sb9.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                sb9.append("[\"Tbpromo1\",\"Visible\",\"True\"]");
                this.f22249r = sb9.toString();
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.f22249r);
                sb10.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                sb10.append("[\"Tbpromo2\",\"Visible\",\"False\"]");
                this.f22249r = sb10.toString();
                sb3 = new StringBuilder();
                sb3.append(this.f22249r);
                sb3.append(d0.strcmp(this.f22249r, "") == 0 ? "" : ", ");
                sb3.append("[\"Tbpromo1\",\"Visible\",\"False\"]");
            }
            this.f22249r = sb3.toString();
            String str42 = "[" + this.f22249r + "]";
            this.f22249r = str42;
            this.f22253v.l(str42, 0);
            this.f22249r = "";
            this.f22241j++;
        }
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Gxprops_articulos(this.f22253v.Z(false));
        this.f22253v.clear();
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Articulos(this.f22254w);
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar(this.f22250s);
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar_gxi(this.f22248q);
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Listaid(this.f22242k);
        this.f22255x.setgxTv_SdtSDSmartList_Level_DetailSdt_Listadesc(this.f22245n);
        this.f22252u.setObject(this.f22243l + "gxvar_Articulos", this.f22254w);
        i();
    }
}
