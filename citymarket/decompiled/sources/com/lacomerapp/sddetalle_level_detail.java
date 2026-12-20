package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sddetalle_level_detail extends y implements b2.g {
    private h2.p A;
    private SdtSDDetalle_Level_DetailSdt B;

    /* renamed from: i, reason: collision with root package name */
    private short f20843i;

    /* renamed from: j, reason: collision with root package name */
    private int f20844j;

    /* renamed from: k, reason: collision with root package name */
    private int f20845k;

    /* renamed from: l, reason: collision with root package name */
    private String f20846l;

    /* renamed from: m, reason: collision with root package name */
    private String f20847m;

    /* renamed from: n, reason: collision with root package name */
    private String f20848n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f20849o;

    /* renamed from: p, reason: collision with root package name */
    private String f20850p;

    /* renamed from: q, reason: collision with root package name */
    private String f20851q;

    /* renamed from: r, reason: collision with root package name */
    private String f20852r;

    /* renamed from: s, reason: collision with root package name */
    private String f20853s;

    /* renamed from: t, reason: collision with root package name */
    private String f20854t;

    /* renamed from: u, reason: collision with root package name */
    private String f20855u;

    /* renamed from: v, reason: collision with root package name */
    private String f20856v;

    /* renamed from: w, reason: collision with root package name */
    private String f20857w;

    /* renamed from: x, reason: collision with root package name */
    private String f20858x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDDetalle_Level_DetailSdt[] f20859y;

    /* renamed from: z, reason: collision with root package name */
    private b2.b f20860z;

    public sddetalle_level_detail(int i10) {
        super(i10, new u0(sddetalle_level_detail.class), "");
    }

    private void k(boolean z10, int i10, SdtSDDetalle_Level_DetailSdt[] sdtSDDetalle_Level_DetailSdtArr) {
        this.f20849o = z10;
        this.f20844j = i10;
        this.f20859y = sdtSDDetalle_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDDetalle_Level_DetailSdt[] sdtSDDetalle_Level_DetailSdtArr = {new SdtSDDetalle_Level_DetailSdt()};
        j(d0.boolval(hVar.k("CalificaApp")), (int) d0.lval(hVar.k("gxid")), sdtSDDetalle_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDDetalle_Level_Detail", null);
        SdtSDDetalle_Level_DetailSdt sdtSDDetalle_Level_DetailSdt = sdtSDDetalle_Level_DetailSdtArr[0];
        if (sdtSDDetalle_Level_DetailSdt != null) {
            sdtSDDetalle_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20859y[0] = this.B;
        h();
        g();
    }

    public void j(boolean z10, int i10, SdtSDDetalle_Level_DetailSdt[] sdtSDDetalle_Level_DetailSdtArr) {
        k(z10, i10, sdtSDDetalle_Level_DetailSdtArr);
    }

    public void l() {
        this.B = new SdtSDDetalle_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20846l = "";
        this.f20860z = b2.a.f5233a.k();
        this.f20850p = "";
        this.A = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20851q = "";
        this.f20857w = "";
        this.f20852r = "";
        this.f20853s = "";
        this.f20854t = "";
        this.f20858x = "";
        this.f20855u = "";
        this.f20856v = "";
        this.f20847m = "";
        this.f20848n = "";
        this.f20848n = d0.time();
        this.f20847m = "SDDetalle";
        this.f20848n = d0.time();
        this.f20847m = "SDDetalle";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20844j, 8, 0);
        this.f20846l = str;
        if (d0.strcmp(this.f20860z.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20850p);
            sb2.append(d0.strcmp(this.f20850p, "") == 0 ? "" : ", ");
            sb2.append("[\"Tablacalificacion\",\"Visible\",\"");
            sb2.append(d0.encodeJSON(d0.booltostr(this.f20849o)));
            sb2.append("\"]");
            this.f20850p = sb2.toString();
            this.f20860z.c(this.f20846l, "true");
        }
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(this.A);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Totalarticulos(this.f20845k);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Sucursalnombre(this.f20851q);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion(this.f20857w);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion_gxi(this.f20852r);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Importetotal(this.f20843i);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Titulo(this.f20853s);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Campobusqueda(this.f20854t);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson(this.f20858x);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson_gxi(this.f20855u);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Formatoseleccionado(this.f20856v);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Pgmname(this.f20847m);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Time(this.f20848n);
        this.B.setgxTv_SdtSDDetalle_Level_DetailSdt_Gxdynprop("[ " + this.f20850p + " ]");
        this.f20850p = "";
        i();
    }
}
