package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mispedidos_dproductos_plantilla_level_detail extends y implements b2.g {
    private String A;
    private String A0;
    private String B;
    private String B0;
    private String C;
    private String C0;
    private String D;
    private String D0;
    private String E;
    private String E0;
    private String F;
    private String F0;
    private String G;
    private String G0;
    private String H;
    private String H0;
    private String I;
    private String I0;
    private String J;
    private String J0;
    private String K;
    private String K0;
    private String L;
    private String L0;
    private String M;
    private String M0;
    private String N;
    private String N0;
    private String O;
    private String O0;
    private String P;
    private String P0;
    private String Q;
    private String Q0;
    private String R;
    private b2.h R0;
    private String S;
    private b2.h S0;
    private String T;
    private SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt[] T0;
    private String U;
    private b2.b U0;
    private String V;
    private h2.p V0;
    private String W;
    private h2.p W0;
    private String X;
    private SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt X0;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f19867a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f19868b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f19869c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f19870d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f19871e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f19872f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f19873g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f19874h0;

    /* renamed from: i, reason: collision with root package name */
    private short f19875i;

    /* renamed from: i0, reason: collision with root package name */
    private String f19876i0;

    /* renamed from: j, reason: collision with root package name */
    private short f19877j;

    /* renamed from: j0, reason: collision with root package name */
    private String f19878j0;

    /* renamed from: k, reason: collision with root package name */
    private int f19879k;

    /* renamed from: k0, reason: collision with root package name */
    private String f19880k0;

    /* renamed from: l, reason: collision with root package name */
    private int f19881l;

    /* renamed from: l0, reason: collision with root package name */
    private String f19882l0;

    /* renamed from: m, reason: collision with root package name */
    private int f19883m;

    /* renamed from: m0, reason: collision with root package name */
    private boolean f19884m0;

    /* renamed from: n, reason: collision with root package name */
    private long f19885n;

    /* renamed from: n0, reason: collision with root package name */
    private String f19886n0;

    /* renamed from: o, reason: collision with root package name */
    private long f19887o;

    /* renamed from: o0, reason: collision with root package name */
    private String f19888o0;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f19889p;

    /* renamed from: p0, reason: collision with root package name */
    private String f19890p0;

    /* renamed from: q, reason: collision with root package name */
    private String f19891q;

    /* renamed from: q0, reason: collision with root package name */
    private String f19892q0;

    /* renamed from: r, reason: collision with root package name */
    private String[] f19893r;

    /* renamed from: r0, reason: collision with root package name */
    private String f19894r0;

    /* renamed from: s, reason: collision with root package name */
    private String f19895s;

    /* renamed from: s0, reason: collision with root package name */
    private String f19896s0;

    /* renamed from: t, reason: collision with root package name */
    private String f19897t;

    /* renamed from: t0, reason: collision with root package name */
    private String f19898t0;

    /* renamed from: u, reason: collision with root package name */
    private String f19899u;

    /* renamed from: u0, reason: collision with root package name */
    private String f19900u0;

    /* renamed from: v, reason: collision with root package name */
    private String f19901v;

    /* renamed from: v0, reason: collision with root package name */
    private String f19902v0;

    /* renamed from: w, reason: collision with root package name */
    private String f19903w;

    /* renamed from: w0, reason: collision with root package name */
    private String f19904w0;

    /* renamed from: x, reason: collision with root package name */
    private String f19905x;

    /* renamed from: x0, reason: collision with root package name */
    private String f19906x0;

    /* renamed from: y, reason: collision with root package name */
    private String f19907y;

    /* renamed from: y0, reason: collision with root package name */
    private String f19908y0;

    /* renamed from: z, reason: collision with root package name */
    private String f19909z;

    /* renamed from: z0, reason: collision with root package name */
    private String f19910z0;

    public sd_mispedidos_dproductos_plantilla_level_detail(int i10) {
        super(i10, new u0(sd_mispedidos_dproductos_plantilla_level_detail.class), "");
    }

    private void k(long j10, String str, String str2, String str3, boolean z10, int i10, SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt[] sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr) {
        this.f19885n = j10;
        this.f19888o0 = str;
        this.f19890p0 = str2;
        this.f19892q0 = str3;
        this.f19884m0 = z10;
        this.f19879k = i10;
        this.T0 = sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt[] sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr = {new SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt()};
        j(d0.lval(hVar.k("PedidoID")), hVar.k("EstatusDesc"), hVar.k("MenuSeccionSel"), hVar.k("FormatoSeleccionado"), d0.boolval(hVar.k("PedidoEditado")), (int) d0.lval(hVar.k("gxid")), sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_MisPedidos_DProductos_Plantilla_Level_Detail", null);
        SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt = sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr[0];
        if (sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt != null) {
            sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.T0[0] = this.X0;
        h();
        g();
    }

    public void j(long j10, String str, String str2, String str3, boolean z10, int i10, SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt[] sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr) {
        k(j10, str, str2, str3, z10, i10, sdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdtArr);
    }

    public void l() {
        this.X0 = new SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19891q = "";
        this.U0 = b2.a.f5233a.k();
        this.f19894r0 = "";
        this.f19893r = new String[1];
        this.f19896s0 = "";
        this.f19898t0 = "";
        this.f19895s = "";
        this.f19897t = "";
        this.f19899u = "";
        this.f19901v = "";
        this.f19903w = "";
        this.f19905x = "";
        this.L0 = "";
        this.f19900u0 = "";
        this.M0 = "";
        this.f19902v0 = "";
        this.f19907y = "";
        this.f19909z = "";
        this.A = "";
        this.N0 = "";
        this.f19904w0 = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f19867a0 = "";
        this.f19868b0 = "";
        this.f19869c0 = "";
        this.f19870d0 = "";
        this.f19871e0 = "";
        this.f19872f0 = "";
        this.f19873g0 = "";
        this.f19874h0 = "";
        this.f19876i0 = "";
        this.f19878j0 = "";
        this.f19880k0 = "";
        this.f19906x0 = "";
        this.f19908y0 = "";
        this.f19910z0 = "";
        this.W0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.V0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.A0 = "";
        this.f19889p = h2.k.f28513a;
        this.B0 = "";
        this.C0 = "";
        this.D0 = "";
        this.E0 = "";
        this.F0 = "";
        this.O0 = "";
        this.G0 = "";
        this.f19886n0 = "";
        this.P0 = "";
        this.H0 = "";
        this.Q0 = "";
        this.I0 = "";
        this.J0 = "";
        this.K0 = "";
        this.f19882l0 = "SD_MisPedidos_DProductos_Plantilla";
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0b81  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f19879k, 8, 0);
        this.f19891q = str2;
        if (d0.strcmp(this.U0.b(str2), "") == 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.R0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("N_MN_TIMEXESERV"));
            this.f19893r[0] = this.f19894r0;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.R0);
            this.S0 = c10;
            if (c10 != null) {
                this.f19894r0 = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f19887o = d0.lval(this.f19894r0);
            this.f19896s0 = this.f19890p0;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f19898t0);
            sb3.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
            sb3.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f19898t0 = sb3.toString();
            this.f19895s = "Att_R_13_Blanco";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f19898t0);
            sb4.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
            sb4.append("[\"&Mensajetitulo\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f19895s));
            sb4.append("\"]");
            this.f19898t0 = sb4.toString();
            this.f19897t = "Att_R_13_Blanco";
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f19898t0);
            sb5.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
            sb5.append("[\"&Mensajedescripcion\",\"Class\",\"");
            sb5.append(d0.encodeJSON(this.f19897t));
            sb5.append("\"]");
            this.f19898t0 = sb5.toString();
            this.f19899u = "BtnGris";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f19898t0);
            sb6.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
            sb6.append("[\"Mensajesalerta_opcancelar\",\"Class\",\"");
            sb6.append(d0.encodeJSON(this.f19899u));
            sb6.append("\"]");
            this.f19898t0 = sb6.toString();
            this.f19901v = "Att_R_13_Blanco";
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f19898t0);
            sb7.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
            sb7.append("[\"&Descripcionmensaje\",\"Class\",\"");
            sb7.append(d0.encodeJSON(this.f19901v));
            sb7.append("\"]");
            this.f19898t0 = sb7.toString();
            if (d0.strcmp(this.f19892q0, "LC") == 0) {
                this.f19903w = "TableFondoNaranja";
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.f19898t0);
                sb8.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb8.append("[\"Header\",\"Class\",\"");
                sb8.append(d0.encodeJSON(this.f19903w));
                sb8.append("\"]");
                this.f19898t0 = sb8.toString();
                this.f19905x = "TableFondoNaranjaObscuro";
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.f19898t0);
                sb9.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb9.append("[\"Header_tbl_sucursal\",\"Class\",\"");
                sb9.append(d0.encodeJSON(this.f19905x));
                sb9.append("\"]");
                this.f19898t0 = sb9.toString();
                this.L0 = this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g());
                this.f19900u0 = h2.r.d(this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g()), this.f28599b.j());
                this.M0 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f19902v0 = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19907y = "TableGloboVerde";
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.f19898t0);
                sb10.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb10.append("[\"Header_tableimgglobo\",\"Class\",\"");
                sb10.append(d0.encodeJSON(this.f19907y));
                sb10.append("\"]");
                this.f19898t0 = sb10.toString();
                this.f19909z = "TableIconoNaranja48";
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.f19898t0);
                sb11.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb11.append("[\"Tableescaneo\",\"Class\",\"");
                sb11.append(d0.encodeJSON(this.f19909z));
                sb11.append("\"]");
                this.f19898t0 = sb11.toString();
                this.A = "Txt_Logo_Bar_Comer";
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.f19898t0);
                sb12.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb12.append("[\"Header_txt_formato\",\"Class\",\"");
                sb12.append(d0.encodeJSON(this.A));
                sb12.append("\"]");
                this.f19898t0 = sb12.toString();
                this.N0 = this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g());
                this.f19904w0 = h2.r.d(this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g()), this.f28599b.j());
                this.B = "Tbl_FondoColor_Verde_Radio5";
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.f19898t0);
                sb13.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb13.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                sb13.append(d0.encodeJSON(this.B));
                sb13.append("\"]");
                this.f19898t0 = sb13.toString();
                this.C = "TableFondoMensajeLaComer";
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.f19898t0);
                sb14.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb14.append("[\"Popupmensaje_tableimagenfondo\",\"Class\",\"");
                sb14.append(d0.encodeJSON(this.C));
                sb14.append("\"]");
                this.f19898t0 = sb14.toString();
                this.D = "Btn_Redondo_Verde";
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.f19898t0);
                sb15.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb15.append("[\"Popupmensaje_confirmar\",\"Class\",\"");
                sb15.append(d0.encodeJSON(this.D));
                sb15.append("\"]");
                this.f19898t0 = sb15.toString();
                this.E = "Btn_Redondo_Verde";
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.f19898t0);
                sb16.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb16.append("[\"Popupmensaje_cancelar\",\"Class\",\"");
                sb16.append(d0.encodeJSON(this.E));
                sb16.append("\"]");
                this.f19898t0 = sb16.toString();
                this.F = "Btn_Redondo_Verde";
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.f19898t0);
                sb17.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb17.append("[\"Popupmensaje_btnaceptar\",\"Class\",\"");
                sb17.append(d0.encodeJSON(this.F));
                sb17.append("\"]");
                this.f19898t0 = sb17.toString();
                this.G = "Btn_Redondo_Verde";
                StringBuilder sb18 = new StringBuilder();
                sb18.append(this.f19898t0);
                sb18.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb18.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                sb18.append(d0.encodeJSON(this.G));
                sb18.append("\"]");
                this.f19898t0 = sb18.toString();
                this.H = "Btn_Redondo_Verde";
                StringBuilder sb19 = new StringBuilder();
                sb19.append(this.f19898t0);
                sb19.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb19.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                sb19.append(d0.encodeJSON(this.H));
                sb19.append("\"]");
                this.f19898t0 = sb19.toString();
                this.I = "TableFondoMensajeLaComer";
                sb2 = new StringBuilder();
                sb2.append(this.f19898t0);
                sb2.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb2.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                str = this.I;
            } else if (d0.strcmp(this.f19892q0, "CM") == 0) {
                this.J = "TableFondoCityMarket";
                StringBuilder sb20 = new StringBuilder();
                sb20.append(this.f19898t0);
                sb20.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb20.append("[\"Header\",\"Class\",\"");
                sb20.append(d0.encodeJSON(this.J));
                sb20.append("\"]");
                this.f19898t0 = sb20.toString();
                this.L0 = this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g());
                this.f19900u0 = h2.r.d(this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g()), this.f28599b.j());
                this.M0 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f19902v0 = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.K = "TableGloboRojo";
                StringBuilder sb21 = new StringBuilder();
                sb21.append(this.f19898t0);
                sb21.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb21.append("[\"Header_tableimgglobo\",\"Class\",\"");
                sb21.append(d0.encodeJSON(this.K));
                sb21.append("\"]");
                this.f19898t0 = sb21.toString();
                this.L = "TableIconoVino48";
                StringBuilder sb22 = new StringBuilder();
                sb22.append(this.f19898t0);
                sb22.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb22.append("[\"Tableescaneo\",\"Class\",\"");
                sb22.append(d0.encodeJSON(this.L));
                sb22.append("\"]");
                this.f19898t0 = sb22.toString();
                this.M = "Txt_Logo_Bar_CityMarket";
                StringBuilder sb23 = new StringBuilder();
                sb23.append(this.f19898t0);
                sb23.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb23.append("[\"Header_txt_formato\",\"Class\",\"");
                sb23.append(d0.encodeJSON(this.M));
                sb23.append("\"]");
                this.f19898t0 = sb23.toString();
                this.N0 = this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g());
                this.f19904w0 = h2.r.d(this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g()), this.f28599b.j());
                this.N = "Tbl_FondoColor_Vino_Radio5";
                StringBuilder sb24 = new StringBuilder();
                sb24.append(this.f19898t0);
                sb24.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb24.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                sb24.append(d0.encodeJSON(this.N));
                sb24.append("\"]");
                this.f19898t0 = sb24.toString();
                this.O = "Att_R_13_Negro";
                StringBuilder sb25 = new StringBuilder();
                sb25.append(this.f19898t0);
                sb25.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb25.append("[\"&Mensajetitulo\",\"Class\",\"");
                sb25.append(d0.encodeJSON(this.O));
                sb25.append("\"]");
                this.f19898t0 = sb25.toString();
                this.P = "Att_R_13_Negro";
                StringBuilder sb26 = new StringBuilder();
                sb26.append(this.f19898t0);
                sb26.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb26.append("[\"&Mensajedescripcion\",\"Class\",\"");
                sb26.append(d0.encodeJSON(this.P));
                sb26.append("\"]");
                this.f19898t0 = sb26.toString();
                this.Q = "TableFondoMensajeCityMarket";
                StringBuilder sb27 = new StringBuilder();
                sb27.append(this.f19898t0);
                sb27.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb27.append("[\"Popupmensaje_tableimagenfondo\",\"Class\",\"");
                sb27.append(d0.encodeJSON(this.Q));
                sb27.append("\"]");
                this.f19898t0 = sb27.toString();
                this.R = "Btn_Redondo_Vino";
                StringBuilder sb28 = new StringBuilder();
                sb28.append(this.f19898t0);
                sb28.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb28.append("[\"Popupmensaje_confirmar\",\"Class\",\"");
                sb28.append(d0.encodeJSON(this.R));
                sb28.append("\"]");
                this.f19898t0 = sb28.toString();
                this.S = "Btn_Redondo_Vino";
                StringBuilder sb29 = new StringBuilder();
                sb29.append(this.f19898t0);
                sb29.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb29.append("[\"Popupmensaje_cancelar\",\"Class\",\"");
                sb29.append(d0.encodeJSON(this.S));
                sb29.append("\"]");
                this.f19898t0 = sb29.toString();
                this.T = "Btn_Redondo_Vino";
                StringBuilder sb30 = new StringBuilder();
                sb30.append(this.f19898t0);
                sb30.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb30.append("[\"Popupmensaje_btnaceptar\",\"Class\",\"");
                sb30.append(d0.encodeJSON(this.T));
                sb30.append("\"]");
                this.f19898t0 = sb30.toString();
                this.U = "Btn_Redondo_Vino";
                StringBuilder sb31 = new StringBuilder();
                sb31.append(this.f19898t0);
                sb31.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb31.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                sb31.append(d0.encodeJSON(this.U));
                sb31.append("\"]");
                this.f19898t0 = sb31.toString();
                this.V = "Btn_Redondo_Vino";
                StringBuilder sb32 = new StringBuilder();
                sb32.append(this.f19898t0);
                sb32.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb32.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                sb32.append(d0.encodeJSON(this.V));
                sb32.append("\"]");
                this.f19898t0 = sb32.toString();
                this.W = "TableFondoMensajeCityMarket";
                StringBuilder sb33 = new StringBuilder();
                sb33.append(this.f19898t0);
                sb33.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb33.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                sb33.append(d0.encodeJSON(this.W));
                sb33.append("\"]");
                this.f19898t0 = sb33.toString();
                this.X = "Att_R_13_Negro";
                sb2 = new StringBuilder();
                sb2.append(this.f19898t0);
                sb2.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                sb2.append("[\"&Descripcionmensaje\",\"Class\",\"");
                str = this.X;
            } else {
                if (d0.strcmp(this.f19892q0, "F") == 0) {
                    this.Y = "TableFondoVerde";
                    StringBuilder sb34 = new StringBuilder();
                    sb34.append(this.f19898t0);
                    sb34.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb34.append("[\"Header\",\"Class\",\"");
                    sb34.append(d0.encodeJSON(this.Y));
                    sb34.append("\"]");
                    this.f19898t0 = sb34.toString();
                    this.Z = "TableFondoVerdeObscuro";
                    StringBuilder sb35 = new StringBuilder();
                    sb35.append(this.f19898t0);
                    sb35.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb35.append("[\"Header_tbl_sucursal\",\"Class\",\"");
                    sb35.append(d0.encodeJSON(this.Z));
                    sb35.append("\"]");
                    this.f19898t0 = sb35.toString();
                    this.L0 = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.f19900u0 = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.M0 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.f19902v0 = h2.r.d(this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f19867a0 = "TableGloboNaranja";
                    StringBuilder sb36 = new StringBuilder();
                    sb36.append(this.f19898t0);
                    sb36.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb36.append("[\"Header_tableimgglobo\",\"Class\",\"");
                    sb36.append(d0.encodeJSON(this.f19867a0));
                    sb36.append("\"]");
                    this.f19898t0 = sb36.toString();
                    this.f19868b0 = "TableIconoVerde48";
                    StringBuilder sb37 = new StringBuilder();
                    sb37.append(this.f19898t0);
                    sb37.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb37.append("[\"Tableescaneo\",\"Class\",\"");
                    sb37.append(d0.encodeJSON(this.f19868b0));
                    sb37.append("\"]");
                    this.f19898t0 = sb37.toString();
                    this.f19869c0 = "Txt_Logo_Bar_Fresko";
                    StringBuilder sb38 = new StringBuilder();
                    sb38.append(this.f19898t0);
                    sb38.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb38.append("[\"Header_txt_formato\",\"Class\",\"");
                    sb38.append(d0.encodeJSON(this.f19869c0));
                    sb38.append("\"]");
                    this.f19898t0 = sb38.toString();
                    this.N0 = this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g());
                    this.f19904w0 = h2.r.d(this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f19870d0 = "Tbl_FondoColor_Naranja_Radio5";
                    StringBuilder sb39 = new StringBuilder();
                    sb39.append(this.f19898t0);
                    sb39.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb39.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                    sb39.append(d0.encodeJSON(this.f19870d0));
                    sb39.append("\"]");
                    this.f19898t0 = sb39.toString();
                    this.f19871e0 = "TableFondoMensajeFresko";
                    StringBuilder sb40 = new StringBuilder();
                    sb40.append(this.f19898t0);
                    sb40.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb40.append("[\"Popupmensaje_tableimagenfondo\",\"Class\",\"");
                    sb40.append(d0.encodeJSON(this.f19871e0));
                    sb40.append("\"]");
                    this.f19898t0 = sb40.toString();
                    this.f19872f0 = "Btn_Redondo_Naranja";
                    StringBuilder sb41 = new StringBuilder();
                    sb41.append(this.f19898t0);
                    sb41.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb41.append("[\"Popupmensaje_confirmar\",\"Class\",\"");
                    sb41.append(d0.encodeJSON(this.f19872f0));
                    sb41.append("\"]");
                    this.f19898t0 = sb41.toString();
                    this.f19873g0 = "Btn_Redondo_Naranja";
                    StringBuilder sb42 = new StringBuilder();
                    sb42.append(this.f19898t0);
                    sb42.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb42.append("[\"Popupmensaje_cancelar\",\"Class\",\"");
                    sb42.append(d0.encodeJSON(this.f19873g0));
                    sb42.append("\"]");
                    this.f19898t0 = sb42.toString();
                    this.f19874h0 = "Btn_Redondo_Naranja";
                    StringBuilder sb43 = new StringBuilder();
                    sb43.append(this.f19898t0);
                    sb43.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb43.append("[\"Popupmensaje_btnaceptar\",\"Class\",\"");
                    sb43.append(d0.encodeJSON(this.f19874h0));
                    sb43.append("\"]");
                    this.f19898t0 = sb43.toString();
                    this.f19876i0 = "Btn_Redondo_Naranja";
                    StringBuilder sb44 = new StringBuilder();
                    sb44.append(this.f19898t0);
                    sb44.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb44.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                    sb44.append(d0.encodeJSON(this.f19876i0));
                    sb44.append("\"]");
                    this.f19898t0 = sb44.toString();
                    this.f19878j0 = "Btn_Redondo_Naranja";
                    StringBuilder sb45 = new StringBuilder();
                    sb45.append(this.f19898t0);
                    sb45.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb45.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                    sb45.append(d0.encodeJSON(this.f19878j0));
                    sb45.append("\"]");
                    this.f19898t0 = sb45.toString();
                    this.f19880k0 = "TableFondoMensajeFresko";
                    sb2 = new StringBuilder();
                    sb2.append(this.f19898t0);
                    sb2.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb2.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                    str = this.f19880k0;
                }
                if (this.f19884m0) {
                    StringBuilder sb46 = new StringBuilder();
                    sb46.append(this.f19898t0);
                    sb46.append(d0.strcmp(this.f19898t0, "") == 0 ? "" : ", ");
                    sb46.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                    this.f19898t0 = sb46.toString();
                }
                this.U0.c(this.f19891q + "gxvar_Flechaseleccion", this.f19904w0);
                this.U0.c(this.f19891q + "gxvar_Mensajetitulo", this.f19906x0);
                this.U0.c(this.f19891q + "gxvar_Mensajedescripcion", this.f19908y0);
                this.U0.c(this.f19891q + "gxvar_Descripcionmensaje", this.f19910z0);
                this.U0.c(this.f19891q + "gxvar_Menuseccion", this.f19896s0);
                this.U0.c(this.f19891q + "gxvar_Tiempoejecucion", d0.str(this.f19887o, 10, 0));
                this.U0.c(this.f19891q, "true");
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19898t0 = sb2.toString();
            if (this.f19884m0) {
            }
            this.U0.c(this.f19891q + "gxvar_Flechaseleccion", this.f19904w0);
            this.U0.c(this.f19891q + "gxvar_Mensajetitulo", this.f19906x0);
            this.U0.c(this.f19891q + "gxvar_Mensajedescripcion", this.f19908y0);
            this.U0.c(this.f19891q + "gxvar_Descripcionmensaje", this.f19910z0);
            this.U0.c(this.f19891q + "gxvar_Menuseccion", this.f19896s0);
            this.U0.c(this.f19891q + "gxvar_Tiempoejecucion", d0.str(this.f19887o, 10, 0));
            this.U0.c(this.f19891q, "true");
        } else {
            this.f19887o = d0.lval(this.U0.b(this.f19891q + "gxvar_Tiempoejecucion"));
            this.f19896s0 = this.U0.b(this.f19891q + "gxvar_Menuseccion");
            this.f19906x0 = this.U0.b(this.f19891q + "gxvar_Mensajetitulo");
            this.f19908y0 = this.U0.b(this.f19891q + "gxvar_Mensajedescripcion");
            this.f19910z0 = this.U0.b(this.f19891q + "gxvar_Descripcionmensaje");
            this.f19904w0 = this.U0.b(this.f19891q + "gxvar_Flechaseleccion");
            this.N0 = "";
        }
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Sdtsugerenciabusqueda(this.W0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Sdtlistaarticulotimbres(this.V0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Totalarticulos(this.f19881l);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Sucursalnombre(this.A0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Flechaseleccion(this.N0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Flechaseleccion_gxi(this.f19904w0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Importetotal(this.f19889p);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Titulo(this.B0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Campobusqueda(this.C0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Mensajetitulo(this.f19906x0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Mensajedescripcion(this.f19908y0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Descripcionmensaje(this.f19910z0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Monedero(this.D0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Timbresrestantes(this.f19875i);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Timbrescanjeados(this.f19877j);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Articulodescripcion(this.E0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Articulomarca(this.F0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Logo(this.O0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Logo_gxi(this.G0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Msgtexto(this.f19886n0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Iconocierraaviso(this.P0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Iconocierraaviso_gxi(this.H0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Iconocancelacion(this.Q0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Iconocancelacion_gxi(this.I0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Timercarrito(this.f19883m);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Comporigen(this.J0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Comptoken(this.K0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Formatoseleccionado(this.f19892q0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Pedidoid(this.f19885n);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Estatusdesc(this.f19888o0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Menuseccion(this.f19896s0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Pgmname(this.f19882l0);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Tiempoejecucion(this.f19887o);
        this.X0.setgxTv_SdtSD_MisPedidos_DProductos_Plantilla_Level_DetailSdt_Gxdynprop("[ " + this.f19898t0 + " ]");
        this.f19898t0 = "";
        i();
    }
}
