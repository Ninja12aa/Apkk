package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sddepartamentos_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private SdtSDDepartamentos_Level_DetailSdt[] L;
    private b2.b M;
    private h2.p N;
    private h2.p O;
    private h2.p P;
    private h2.p[] Q;
    private SdtSDDepartamentos_Level_DetailSdt R;

    /* renamed from: i, reason: collision with root package name */
    private short[] f20825i;

    /* renamed from: j, reason: collision with root package name */
    private int f20826j;

    /* renamed from: k, reason: collision with root package name */
    private int f20827k;

    /* renamed from: l, reason: collision with root package name */
    private int f20828l;

    /* renamed from: m, reason: collision with root package name */
    private int f20829m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f20830n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal[] f20831o;

    /* renamed from: p, reason: collision with root package name */
    private String f20832p;

    /* renamed from: q, reason: collision with root package name */
    private String f20833q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f20834r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f20835s;

    /* renamed from: t, reason: collision with root package name */
    private boolean[] f20836t;

    /* renamed from: u, reason: collision with root package name */
    private String f20837u;

    /* renamed from: v, reason: collision with root package name */
    private String f20838v;

    /* renamed from: w, reason: collision with root package name */
    private String f20839w;

    /* renamed from: x, reason: collision with root package name */
    private String f20840x;

    /* renamed from: y, reason: collision with root package name */
    private String f20841y;

    /* renamed from: z, reason: collision with root package name */
    private String f20842z;

    public sddepartamentos_level_detail(int i10) {
        super(i10, new u0(sddepartamentos_level_detail.class), "");
    }

    private void k(String str, String str2, boolean z10, int i10, SdtSDDepartamentos_Level_DetailSdt[] sdtSDDepartamentos_Level_DetailSdtArr) {
        this.f20837u = str;
        this.f20838v = str2;
        this.f20834r = z10;
        this.f20826j = i10;
        this.L = sdtSDDepartamentos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDDepartamentos_Level_DetailSdt[] sdtSDDepartamentos_Level_DetailSdtArr = {new SdtSDDepartamentos_Level_DetailSdt()};
        j(hVar.k("AutBinW"), hVar.k("MenuSeccionSel"), d0.boolval(hVar.k("PedidoEditado")), (int) d0.lval(hVar.k("gxid")), sdtSDDepartamentos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDDepartamentos_Level_Detail", null);
        SdtSDDepartamentos_Level_DetailSdt sdtSDDepartamentos_Level_DetailSdt = sdtSDDepartamentos_Level_DetailSdtArr[0];
        if (sdtSDDepartamentos_Level_DetailSdt != null) {
            sdtSDDepartamentos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.L[0] = this.R;
        h();
        g();
    }

    public void j(String str, String str2, boolean z10, int i10, SdtSDDepartamentos_Level_DetailSdt[] sdtSDDepartamentos_Level_DetailSdtArr) {
        k(str, str2, z10, i10, sdtSDDepartamentos_Level_DetailSdtArr);
    }

    public void l() {
        this.R = new SdtSDDepartamentos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20832p = "";
        this.M = b2.a.f5233a.k();
        this.f20839w = "";
        this.f20840x = "";
        this.O = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20830n = h2.k.f28513a;
        this.f20825i = new short[1];
        this.f20831o = new BigDecimal[1];
        this.f20836t = new boolean[1];
        this.P = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.f28598a);
        this.Q = new h2.p[1];
        this.N = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20841y = "";
        this.H = "";
        this.f20842z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.I = "";
        this.D = "";
        this.J = "";
        this.E = "";
        this.K = "";
        this.F = "";
        this.G = "";
        this.f20833q = "SDDepartamentos";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20826j, 8, 0);
        this.f20832p = str;
        if (d0.strcmp(this.M.b(str), "") == 0) {
            this.f20839w = this.f20838v;
            if (this.f20834r) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f20840x);
                sb2.append(d0.strcmp(this.f20840x, "") == 0 ? "" : ", ");
                sb2.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                this.f20840x = sb2.toString();
            }
            this.M.setObject(this.f20832p + "gxvar_Sdtdepartamentooff", this.O);
            this.M.c(this.f20832p + "gxvar_Totalarticulos", d0.str(this.f20827k, 8, 0));
            this.M.c(this.f20832p + "gxvar_Importetotal", d0.str(this.f20830n, 12, 2));
            this.M.c(this.f20832p + "gxvar_Menuseccion", this.f20839w);
            this.M.c(this.f20832p, "true");
        } else {
            this.f20830n = h2.g.a0(this.M.b(this.f20832p + "gxvar_Importetotal"), ".");
            this.f20827k = (int) d0.lval(this.M.b(this.f20832p + "gxvar_Totalarticulos"));
            this.O = (h2.p) this.M.getObject(this.f20832p + "gxvar_Sdtdepartamentooff");
            this.f20839w = this.M.b(this.f20832p + "gxvar_Menuseccion");
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f20840x);
        sb3.append(d0.strcmp(this.f20840x, "") == 0 ? "" : ", ");
        sb3.append("[\"Header_tableimgglobo\",\"Visible\",\"False\"]");
        this.f20840x = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f20840x);
        sb4.append(d0.strcmp(this.f20840x, "") == 0 ? "" : ", ");
        sb4.append("[\"Header_tablaimporte\",\"Visible\",\"False\"]");
        this.f20840x = sb4.toString();
        this.f20825i[0] = (short) this.f20827k;
        this.f20831o[0] = this.f20830n;
        this.f20836t[0] = this.f20835s;
        new actualizacarritototal(this.f28598a, this.f28599b).j(this.f20837u, false, this.f20825i, this.f20831o, this.f20836t);
        this.f20827k = this.f20825i[0];
        BigDecimal bigDecimal = this.f20831o[0];
        this.f20830n = bigDecimal;
        this.f20835s = this.f20836t[0];
        if (bigDecimal.doubleValue() > 0.0d) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f20840x);
            sb5.append(d0.strcmp(this.f20840x, "") == 0 ? "" : ", ");
            sb5.append("[\"Header_tableimgglobo\",\"Visible\",\"");
            sb5.append(d0.encodeJSON(d0.booltostr(this.f20835s)));
            sb5.append("\"]");
            this.f20840x = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f20840x);
            sb6.append(d0.strcmp(this.f20840x, "") == 0 ? "" : ", ");
            sb6.append("[\"Header_tablaimporte\",\"Visible\",\"True\"]");
            this.f20840x = sb6.toString();
        }
        h2.p pVar = this.O;
        this.P = pVar;
        this.Q[0] = pVar;
        new consumeservdepartamentos(this.f28598a, this.f28599b).j(this.f20837u, this.Q);
        h2.p pVar2 = this.Q[0];
        this.P = pVar2;
        this.O = pVar2;
        this.f20828l = 1;
        while (this.f20828l <= this.O.size()) {
            h2.p pVar3 = this.O;
            pVar3.D((SdtSDTDepartamentoOff_SDTDepartamentoOffItem) pVar3.elementAt(this.f20828l - 1));
            this.f20828l++;
        }
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtdepartamentooff(this.O);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtsugerenciabusqueda(this.N);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Totalarticulos(this.f20827k);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sucursalnombre(this.f20841y);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion(this.H);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion_gxi(this.f20842z);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Importetotal(this.f20830n);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Titulo(this.A);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Campobusqueda(this.B);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Descripcionmensaje(this.C);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson(this.I);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson_gxi(this.D);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso(this.J);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso_gxi(this.E);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion(this.K);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion_gxi(this.F);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Timercarrito(this.f20829m);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Menuseccion(this.f20839w);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Formatoseleccionado(this.G);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Pgmname(this.f20833q);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Autbinw(this.f20837u);
        this.R.setgxTv_SdtSDDepartamentos_Level_DetailSdt_Gxdynprop("[ " + this.f20840x + " ]");
        this.f20840x = "";
        this.M.c(this.f20832p + "gxvar_Importetotal", d0.str(this.f20830n, 12, 2));
        this.M.c(this.f20832p + "gxvar_Totalarticulos", d0.str(this.f20827k, 8, 0));
        this.M.setObject(this.f20832p + "gxvar_Sdtdepartamentooff", this.O);
        i();
    }
}
