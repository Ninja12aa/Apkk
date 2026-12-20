package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public final class sd_mispedidos_listado_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String[] I;
    private Date J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean[] P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f19911a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f19912b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f19913c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f19914d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f19915e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f19916f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f19917g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f19918h0;

    /* renamed from: i, reason: collision with root package name */
    private short[] f19919i;

    /* renamed from: i0, reason: collision with root package name */
    private String f19920i0;

    /* renamed from: j, reason: collision with root package name */
    private int f19921j;

    /* renamed from: j0, reason: collision with root package name */
    private String f19922j0;

    /* renamed from: k, reason: collision with root package name */
    private int f19923k;

    /* renamed from: k0, reason: collision with root package name */
    private String f19924k0;

    /* renamed from: l, reason: collision with root package name */
    private int f19925l;

    /* renamed from: l0, reason: collision with root package name */
    private String f19926l0;

    /* renamed from: m, reason: collision with root package name */
    private int f19927m;

    /* renamed from: m0, reason: collision with root package name */
    private String f19928m0;

    /* renamed from: n, reason: collision with root package name */
    private int f19929n;

    /* renamed from: n0, reason: collision with root package name */
    private String f19930n0;

    /* renamed from: o, reason: collision with root package name */
    private long f19931o;

    /* renamed from: o0, reason: collision with root package name */
    private String f19932o0;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f19933p;

    /* renamed from: p0, reason: collision with root package name */
    private b2.h f19934p0;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal[] f19935q;

    /* renamed from: q0, reason: collision with root package name */
    private b2.h f19936q0;

    /* renamed from: r, reason: collision with root package name */
    private String f19937r;

    /* renamed from: r0, reason: collision with root package name */
    private List f19938r0;

    /* renamed from: s, reason: collision with root package name */
    private String f19939s;

    /* renamed from: s0, reason: collision with root package name */
    private SdtSD_MisPedidos_Listado_Level_DetailSdt[] f19940s0;

    /* renamed from: t, reason: collision with root package name */
    private String f19941t;

    /* renamed from: t0, reason: collision with root package name */
    private b2.b f19942t0;

    /* renamed from: u, reason: collision with root package name */
    private String f19943u;

    /* renamed from: u0, reason: collision with root package name */
    private b0 f19944u0;

    /* renamed from: v, reason: collision with root package name */
    private String f19945v;

    /* renamed from: v0, reason: collision with root package name */
    private h2.p f19946v0;

    /* renamed from: w, reason: collision with root package name */
    private String f19947w;

    /* renamed from: w0, reason: collision with root package name */
    private h2.p[] f19948w0;

    /* renamed from: x, reason: collision with root package name */
    private String f19949x;

    /* renamed from: x0, reason: collision with root package name */
    private h2.p f19950x0;

    /* renamed from: y, reason: collision with root package name */
    private String f19951y;

    /* renamed from: y0, reason: collision with root package name */
    private SdtSD_MisPedidos_Listado_Level_DetailSdt f19952y0;

    /* renamed from: z, reason: collision with root package name */
    private String f19953z;

    public sd_mispedidos_listado_level_detail(int i10) {
        super(i10, new u0(sd_mispedidos_listado_level_detail.class), "");
    }

    private void l(String str, long j10, int i10, String str2, String str3, String str4, String str5, String str6, boolean z10, int i11, SdtSD_MisPedidos_Listado_Level_DetailSdt[] sdtSD_MisPedidos_Listado_Level_DetailSdtArr) {
        this.Q = str;
        this.f19931o = j10;
        this.f19921j = i10;
        this.R = str2;
        this.f19928m0 = str3;
        this.f19930n0 = str4;
        this.S = str5;
        this.T = str6;
        this.K = z10;
        this.f19923k = i11;
        this.f19940s0 = sdtSD_MisPedidos_Listado_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_MisPedidos_Listado_Level_DetailSdt[] sdtSD_MisPedidos_Listado_Level_DetailSdtArr = {new SdtSD_MisPedidos_Listado_Level_DetailSdt()};
        k(hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), (int) d0.lval(hVar.k("SucursalId")), hVar.k("FormatoSeleccionado"), hVar.k("IcoUp"), hVar.k("IcoDown"), hVar.k("CandidatosToken"), hVar.k("ServicioCandidatosJson"), d0.boolval(hVar.k("EdicionPedido")), (int) d0.lval(hVar.k("gxid")), sdtSD_MisPedidos_Listado_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_MisPedidos_Listado_Level_Detail", null);
        SdtSD_MisPedidos_Listado_Level_DetailSdt sdtSD_MisPedidos_Listado_Level_DetailSdt = sdtSD_MisPedidos_Listado_Level_DetailSdtArr[0];
        if (sdtSD_MisPedidos_Listado_Level_DetailSdt != null) {
            sdtSD_MisPedidos_Listado_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.L = false;
        b2.h m10 = b2.a.f5233a.m();
        this.f19934p0 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.T));
        this.f19934p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f19931o, 10, 0)));
        this.f19934p0.b("2", d0.trim(d0.str(this.f19921j, 8, 0)));
        this.f19934p0.b("3", d0.trim(this.S));
        this.P[0] = this.N;
        this.I[0] = this.f19924k0;
        b2.h c10 = b2.a.f5233a.c("servobtenerpedidoscandidatos", this.f19934p0);
        this.f19936q0 = c10;
        if (c10 != null) {
            this.N = d0.boolval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
            this.f19924k0 = this.f19936q0.k("2");
        }
        String str = this.V;
        this.H = str;
        this.I[0] = str;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.I);
        String str2 = this.I[0];
        this.H = str2;
        this.V = str2;
        b2.h m11 = b2.a.f5233a.m();
        this.f19934p0 = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.Q));
        this.f19934p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.V));
        this.f19934p0.b("2", d0.trim(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
        this.f19934p0.b("3", d0.trim(this.R));
        this.f19934p0.b("4", d0.trim(d0.str(this.f19931o, 10, 0)));
        this.f19934p0.b("5", d0.trim(d0.str(this.f19921j, 8, 0)));
        this.f19934p0.b("6", d0.trim(d0.str(0L, 10, 0)));
        this.f19948w0[0] = this.f19946v0;
        this.f19934p0.b("8", d0.trim(d0.booltostr(this.N)));
        this.f19934p0.b("9", d0.trim(this.f19924k0));
        this.P[0] = this.O;
        this.I[0] = this.f19926l0;
        b2.h c11 = b2.a.f5233a.c("get_servicio_adminpedidosant", this.f19934p0);
        this.f19936q0 = c11;
        if (c11 != null) {
            this.f19946v0 = new h2.p();
            List<b2.d> list = (List) this.f19936q0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f19938r0 = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDT_MisPedidos sdtSDT_MisPedidos = new SdtSDT_MisPedidos();
                    sdtSDT_MisPedidos.entitytosdt(dVar);
                    this.f19946v0.add(sdtSDT_MisPedidos);
                }
            }
            this.O = d0.boolval(this.f19936q0.k("2"));
            this.f19926l0 = this.f19936q0.k("3");
        }
    }

    protected void j() {
        this.f19940s0[0] = this.f19952y0;
        h();
        g();
    }

    public void k(String str, long j10, int i10, String str2, String str3, String str4, String str5, String str6, boolean z10, int i11, SdtSD_MisPedidos_Listado_Level_DetailSdt[] sdtSD_MisPedidos_Listado_Level_DetailSdtArr) {
        l(str, j10, i10, str2, str3, str4, str5, str6, z10, i11, sdtSD_MisPedidos_Listado_Level_DetailSdtArr);
    }

    public void m() {
        this.f19952y0 = new SdtSD_MisPedidos_Listado_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19937r = "";
        this.f19942t0 = b2.a.f5233a.k();
        this.U = "";
        this.f19946v0 = new h2.p(SdtSDT_MisPedidos.class, "SDT_MisPedidos", "LaComerApp_PerfHorario", this.f28598a);
        this.f19933p = h2.k.f28513a;
        this.V = "";
        this.f19919i = new short[1];
        this.f19935q = new BigDecimal[1];
        this.J = d0.nullDate();
        this.W = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f19939s = "";
        this.f19911a0 = "";
        this.f19941t = "";
        this.f19943u = "";
        this.f19945v = "";
        this.f19912b0 = "";
        this.f19947w = "";
        this.f19949x = "";
        this.f19951y = "";
        this.f19953z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.f19913c0 = "";
        this.f19914d0 = "";
        this.f19944u0 = new b0(String.class, "internal", "");
        this.f19950x0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f19915e0 = "";
        this.f19932o0 = "";
        this.f19916f0 = "";
        this.f19917g0 = "";
        this.f19918h0 = "";
        this.f19920i0 = "";
        this.F = "";
        this.f19922j0 = "";
        this.f19924k0 = "";
        this.H = "";
        this.f19948w0 = new h2.p[1];
        this.P = new boolean[1];
        this.f19926l0 = "";
        this.I = new String[1];
        this.G = "SD_MisPedidos_Listado";
        this.F = d0.time();
        this.G = "SD_MisPedidos_Listado";
        this.F = d0.time();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x07d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        StringBuilder sb4;
        String str3;
        StringBuilder sb5;
        String str4;
        String str5 = "gxid_" + d0.str(this.f19923k, 8, 0);
        this.f19937r = str5;
        if (d0.strcmp(this.f19942t0.b(str5), "") == 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.U);
            sb6.append(d0.strcmp(this.U, "") == 0 ? "" : ", ");
            sb6.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.U = sb6.toString();
            i();
            if (this.L) {
                this.L = true;
                j();
            }
            this.f19942t0.setObject(this.f19937r + "gxvar_Arr_sdt_mispedidos", this.f19946v0);
            this.f19942t0.c(this.f19937r + "gxvar_Totalarticulos", d0.str(this.f19925l, 8, 0));
            this.f19942t0.c(this.f19937r + "gxvar_Importetotal", d0.str(this.f19933p, 12, 2));
            this.f19942t0.c(this.f19937r + "gxvar_Tokenrestric", this.V);
            this.f19942t0.c(this.f19937r, "true");
        } else {
            this.f19933p = h2.g.a0(this.f19942t0.b(this.f19937r + "gxvar_Importetotal"), ".");
            this.f19925l = (int) d0.lval(this.f19942t0.b(this.f19937r + "gxvar_Totalarticulos"));
            this.V = this.f19942t0.b(this.f19937r + "gxvar_Tokenrestric");
            this.f19946v0 = (h2.p) this.f19942t0.getObject(this.f19937r + "gxvar_Arr_sdt_mispedidos");
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.U);
        sb7.append(d0.strcmp(this.U, "") == 0 ? "" : ", ");
        sb7.append("[\"Header_tableimgglobo\",\"Visible\",\"False\"]");
        this.U = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.U);
        sb8.append(d0.strcmp(this.U, "") == 0 ? "" : ", ");
        sb8.append("[\"Header_tablaimporte\",\"Visible\",\"False\"]");
        this.U = sb8.toString();
        this.f19919i[0] = (short) this.f19925l;
        this.f19935q[0] = this.f19933p;
        this.P[0] = this.M;
        new actualizacarritototal(this.f28598a, this.f28599b).j(this.Q, false, this.f19919i, this.f19935q, this.P);
        this.f19925l = this.f19919i[0];
        BigDecimal bigDecimal = this.f19935q[0];
        this.f19933p = bigDecimal;
        this.M = this.P[0];
        if (bigDecimal.doubleValue() > 0.0d) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.U);
            sb9.append(d0.strcmp(this.U, "") == 0 ? "" : ", ");
            sb9.append("[\"Header_tableimgglobo\",\"Visible\",\"");
            sb9.append(d0.encodeJSON(d0.booltostr(this.M)));
            sb9.append("\"]");
            this.U = sb9.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.U);
            sb10.append(d0.strcmp(this.U, "") == 0 ? "" : ", ");
            sb10.append("[\"Header_tablaimporte\",\"Visible\",\"True\"]");
            this.U = sb10.toString();
        }
        this.f19927m = 1;
        while (this.f19927m <= this.f19946v0.size()) {
            h2.p pVar = this.f19946v0;
            pVar.D((SdtSDT_MisPedidos) pVar.elementAt(this.f19927m - 1));
            Date ctod = this.f28600c.ctod(((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Fecha(), 3);
            this.J = ctod;
            this.W = this.f28600c.cdow(ctod, "spa");
            this.X = d0.trim(d0.str(d0.day(this.J), 10, 0));
            this.Y = d0.trim(this.f28600c.cmonth(this.J, "spa"));
            ((SdtSDT_MisPedidos) this.f19946v0.E()).setgxTv_SdtSDT_MisPedidos_Imgup(this.f19928m0);
            ((SdtSDT_MisPedidos) this.f19946v0.E()).setgxTv_SdtSDT_MisPedidos_Imgup_gxi(this.Z);
            if (d0.strcmp(this.R, "LC") == 0) {
                this.f19939s = "TableFondoCalendarioLC";
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.f19911a0);
                sb11.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb11.append("[\"Table12\",\"Class\",\"");
                sb11.append(d0.encodeJSON(this.f19939s));
                sb11.append("\"]");
                this.f19911a0 = sb11.toString();
                this.f19941t = "Table_MenuSF_Opc";
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.f19911a0);
                sb12.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb12.append("[\"Table_verpedido\",\"Class\",\"");
                sb12.append(d0.encodeJSON(this.f19941t));
                sb12.append("\"]");
                this.f19911a0 = sb12.toString();
                this.f19943u = "Table_MenuSF_Opc";
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.f19911a0);
                sb13.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb13.append("[\"Table_editpedido\",\"Class\",\"");
                sb13.append(d0.encodeJSON(this.f19943u));
                sb13.append("\"]");
                this.f19911a0 = sb13.toString();
                this.f19945v = "Table_MenuSF_Opc";
                sb2 = new StringBuilder();
                sb2.append(this.f19911a0);
                sb2.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb2.append("[\"Table_ayuda\",\"Class\",\"");
                str = this.f19945v;
            } else if (d0.strcmp(this.R, "CM") == 0) {
                this.f19947w = "TableFondoCalendarioCM";
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.f19911a0);
                sb14.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb14.append("[\"Table12\",\"Class\",\"");
                sb14.append(d0.encodeJSON(this.f19947w));
                sb14.append("\"]");
                this.f19911a0 = sb14.toString();
                this.f19949x = "Table_MenuSF_OpcC";
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.f19911a0);
                sb15.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb15.append("[\"Table_verpedido\",\"Class\",\"");
                sb15.append(d0.encodeJSON(this.f19949x));
                sb15.append("\"]");
                this.f19911a0 = sb15.toString();
                this.f19951y = "Table_MenuSF_OpcC";
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.f19911a0);
                sb16.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb16.append("[\"Table_editpedido\",\"Class\",\"");
                sb16.append(d0.encodeJSON(this.f19951y));
                sb16.append("\"]");
                this.f19911a0 = sb16.toString();
                this.f19953z = "Table_MenuSF_OpcC";
                sb2 = new StringBuilder();
                sb2.append(this.f19911a0);
                sb2.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb2.append("[\"Table_ayuda\",\"Class\",\"");
                str = this.f19953z;
            } else if (d0.strcmp(this.R, "F") == 0) {
                this.A = "TableFondoCalendarioF";
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.f19911a0);
                sb17.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb17.append("[\"Table12\",\"Class\",\"");
                sb17.append(d0.encodeJSON(this.A));
                sb17.append("\"]");
                this.f19911a0 = sb17.toString();
                this.B = "Table_MenuSF_Opc";
                StringBuilder sb18 = new StringBuilder();
                sb18.append(this.f19911a0);
                sb18.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb18.append("[\"Table_verpedido\",\"Class\",\"");
                sb18.append(d0.encodeJSON(this.B));
                sb18.append("\"]");
                this.f19911a0 = sb18.toString();
                this.C = "Table_MenuSF_Opc";
                StringBuilder sb19 = new StringBuilder();
                sb19.append(this.f19911a0);
                sb19.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb19.append("[\"Table_editpedido\",\"Class\",\"");
                sb19.append(d0.encodeJSON(this.C));
                sb19.append("\"]");
                this.f19911a0 = sb19.toString();
                this.D = "Table_MenuSF_Opc";
                sb2 = new StringBuilder();
                sb2.append(this.f19911a0);
                sb2.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb2.append("[\"Table_ayuda\",\"Class\",\"");
                str = this.D;
            } else {
                this.E = "TableFondoNaranjaObscuro";
                StringBuilder sb20 = new StringBuilder();
                sb20.append(this.f19911a0);
                sb20.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb20.append("[\"Header_tbl_sucursal\",\"Class\",\"");
                sb20.append(d0.encodeJSON(this.E));
                sb20.append("\"]");
                this.f19911a0 = sb20.toString();
                this.f19913c0 = ((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Estatustituloclass();
                StringBuilder sb21 = new StringBuilder();
                sb21.append(this.f19911a0);
                sb21.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
                sb21.append("[\"Ctlestatusdesc\",\"Class\",\"");
                sb21.append(d0.encodeJSON(this.f19913c0));
                sb21.append("\"]");
                this.f19911a0 = sb21.toString();
                this.f19914d0 = ((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Pedidoidclass();
                StringBuilder sb22 = new StringBuilder();
                sb22.append(this.f19911a0);
                sb22.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
                sb22.append("[\"Ctlpedidoid\",\"Class\",\"");
                sb22.append(d0.encodeJSON(this.f19914d0));
                sb22.append("\"]");
                this.f19911a0 = sb22.toString();
                if (((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Cancelable() != 1 || d0.strcmp(d0.upper(((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Estatusdesc()), "CANCELADO") == 0) {
                    StringBuilder sb23 = new StringBuilder();
                    sb23.append(this.f19911a0);
                    sb23.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
                    sb23.append("[\"Table6\",\"Visible\",\"True\"]");
                    this.f19911a0 = sb23.toString();
                    StringBuilder sb24 = new StringBuilder();
                    sb24.append(this.f19911a0);
                    sb24.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
                    sb24.append("[\"Table12\",\"Visible\",\"False\"]");
                    this.f19911a0 = sb24.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.f19911a0);
                    sb3.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
                    str2 = "[\"Table3\",\"Visible\",\"False\"]";
                } else {
                    if (d0.strcmp(d0.upper(((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Estatusdesc()), "ENTREGADO") == 0) {
                        StringBuilder sb25 = new StringBuilder();
                        sb25.append(this.f19911a0);
                        sb25.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        sb25.append("[\"Table12\",\"Visible\",\"True\"]");
                        this.f19911a0 = sb25.toString();
                        StringBuilder sb26 = new StringBuilder();
                        sb26.append(this.f19911a0);
                        sb26.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        sb26.append("[\"Table3\",\"Visible\",\"True\"]");
                        this.f19911a0 = sb26.toString();
                        sb3 = new StringBuilder();
                        sb3.append(this.f19911a0);
                        sb3.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        str2 = "[\"Table6\",\"Visible\",\"False\"]";
                    }
                    if (((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Opcionsf()) {
                        sb4 = new StringBuilder();
                        sb4.append(this.f19911a0);
                        sb4.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        str3 = "[\"Table_ayuda\",\"Visible\",\"True\"]";
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append(this.f19911a0);
                        sb4.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        str3 = "[\"Table_ayuda\",\"Visible\",\"False\"]";
                    }
                    sb4.append(str3);
                    this.f19911a0 = sb4.toString();
                    if (this.K || !((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Editable()) {
                        sb5 = new StringBuilder();
                        sb5.append(this.f19911a0);
                        sb5.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        str4 = "[\"Table_editpedido\",\"Visible\",\"False\"]";
                    } else {
                        sb5 = new StringBuilder();
                        sb5.append(this.f19911a0);
                        sb5.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                        str4 = "[\"Table_editpedido\",\"Visible\",\"True\"]";
                    }
                    sb5.append(str4);
                    this.f19911a0 = sb5.toString();
                    StringBuilder sb27 = new StringBuilder();
                    sb27.append(this.f19911a0);
                    sb27.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                    sb27.append("[\"&Dialetra\",\"Gxvalue\",\"");
                    sb27.append(d0.encodeJSON(this.W));
                    sb27.append("\"]");
                    this.f19911a0 = sb27.toString();
                    StringBuilder sb28 = new StringBuilder();
                    sb28.append(this.f19911a0);
                    sb28.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                    sb28.append("[\"&Dia\",\"Gxvalue\",\"");
                    sb28.append(d0.encodeJSON(this.X));
                    sb28.append("\"]");
                    this.f19911a0 = sb28.toString();
                    StringBuilder sb29 = new StringBuilder();
                    sb29.append(this.f19911a0);
                    sb29.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                    sb29.append("[\"&Mes\",\"Gxvalue\",\"");
                    sb29.append(d0.encodeJSON(this.Y));
                    sb29.append("\"]");
                    this.f19911a0 = sb29.toString();
                    String str6 = "[" + this.f19911a0 + "]";
                    this.f19911a0 = str6;
                    this.f19944u0.l(str6, 0);
                    this.f19911a0 = "";
                    this.f19927m++;
                }
                sb3.append(str2);
                this.f19911a0 = sb3.toString();
                if (((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Opcionsf()) {
                }
                sb4.append(str3);
                this.f19911a0 = sb4.toString();
                if (this.K) {
                }
                sb5 = new StringBuilder();
                sb5.append(this.f19911a0);
                sb5.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                str4 = "[\"Table_editpedido\",\"Visible\",\"False\"]";
                sb5.append(str4);
                this.f19911a0 = sb5.toString();
                StringBuilder sb272 = new StringBuilder();
                sb272.append(this.f19911a0);
                sb272.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb272.append("[\"&Dialetra\",\"Gxvalue\",\"");
                sb272.append(d0.encodeJSON(this.W));
                sb272.append("\"]");
                this.f19911a0 = sb272.toString();
                StringBuilder sb282 = new StringBuilder();
                sb282.append(this.f19911a0);
                sb282.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb282.append("[\"&Dia\",\"Gxvalue\",\"");
                sb282.append(d0.encodeJSON(this.X));
                sb282.append("\"]");
                this.f19911a0 = sb282.toString();
                StringBuilder sb292 = new StringBuilder();
                sb292.append(this.f19911a0);
                sb292.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
                sb292.append("[\"&Mes\",\"Gxvalue\",\"");
                sb292.append(d0.encodeJSON(this.Y));
                sb292.append("\"]");
                this.f19911a0 = sb292.toString();
                String str62 = "[" + this.f19911a0 + "]";
                this.f19911a0 = str62;
                this.f19944u0.l(str62, 0);
                this.f19911a0 = "";
                this.f19927m++;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19911a0 = sb2.toString();
            ((SdtSDT_MisPedidos) this.f19946v0.E()).setgxTv_SdtSDT_MisPedidos_Imgcolappse(this.f19930n0);
            ((SdtSDT_MisPedidos) this.f19946v0.E()).setgxTv_SdtSDT_MisPedidos_Imgcolappse_gxi(this.f19912b0);
            this.f19913c0 = ((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Estatustituloclass();
            StringBuilder sb212 = new StringBuilder();
            sb212.append(this.f19911a0);
            sb212.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
            sb212.append("[\"Ctlestatusdesc\",\"Class\",\"");
            sb212.append(d0.encodeJSON(this.f19913c0));
            sb212.append("\"]");
            this.f19911a0 = sb212.toString();
            this.f19914d0 = ((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Pedidoidclass();
            StringBuilder sb222 = new StringBuilder();
            sb222.append(this.f19911a0);
            sb222.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
            sb222.append("[\"Ctlpedidoid\",\"Class\",\"");
            sb222.append(d0.encodeJSON(this.f19914d0));
            sb222.append("\"]");
            this.f19911a0 = sb222.toString();
            if (((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Cancelable() != 1) {
            }
            StringBuilder sb232 = new StringBuilder();
            sb232.append(this.f19911a0);
            sb232.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
            sb232.append("[\"Table6\",\"Visible\",\"True\"]");
            this.f19911a0 = sb232.toString();
            StringBuilder sb242 = new StringBuilder();
            sb242.append(this.f19911a0);
            sb242.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
            sb242.append("[\"Table12\",\"Visible\",\"False\"]");
            this.f19911a0 = sb242.toString();
            sb3 = new StringBuilder();
            sb3.append(this.f19911a0);
            sb3.append(d0.strcmp(this.f19911a0, "") != 0 ? "" : ", ");
            str2 = "[\"Table3\",\"Visible\",\"False\"]";
            sb3.append(str2);
            this.f19911a0 = sb3.toString();
            if (((SdtSDT_MisPedidos) this.f19946v0.E()).getgxTv_SdtSDT_MisPedidos_Opcionsf()) {
            }
            sb4.append(str3);
            this.f19911a0 = sb4.toString();
            if (this.K) {
            }
            sb5 = new StringBuilder();
            sb5.append(this.f19911a0);
            sb5.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
            str4 = "[\"Table_editpedido\",\"Visible\",\"False\"]";
            sb5.append(str4);
            this.f19911a0 = sb5.toString();
            StringBuilder sb2722 = new StringBuilder();
            sb2722.append(this.f19911a0);
            sb2722.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
            sb2722.append("[\"&Dialetra\",\"Gxvalue\",\"");
            sb2722.append(d0.encodeJSON(this.W));
            sb2722.append("\"]");
            this.f19911a0 = sb2722.toString();
            StringBuilder sb2822 = new StringBuilder();
            sb2822.append(this.f19911a0);
            sb2822.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
            sb2822.append("[\"&Dia\",\"Gxvalue\",\"");
            sb2822.append(d0.encodeJSON(this.X));
            sb2822.append("\"]");
            this.f19911a0 = sb2822.toString();
            StringBuilder sb2922 = new StringBuilder();
            sb2922.append(this.f19911a0);
            sb2922.append(d0.strcmp(this.f19911a0, "") == 0 ? "" : ", ");
            sb2922.append("[\"&Mes\",\"Gxvalue\",\"");
            sb2922.append(d0.encodeJSON(this.Y));
            sb2922.append("\"]");
            this.f19911a0 = sb2922.toString();
            String str622 = "[" + this.f19911a0 + "]";
            this.f19911a0 = str622;
            this.f19944u0.l(str622, 0);
            this.f19911a0 = "";
            this.f19927m++;
        }
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxprops_arr_sdt_mispedidos(this.f19944u0.Z(false));
        this.f19944u0.clear();
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Arr_sdt_mispedidos(this.f19946v0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sdtsugerenciabusqueda(this.f19950x0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Totalarticulos(this.f19925l);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalnombre(this.f19915e0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion(this.f19932o0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion_gxi(this.f19916f0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Importetotal(this.f19933p);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Titulo(this.f19917g0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Campobusqueda(this.f19918h0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Timercarrito(this.f19929n);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Menuseccion(this.f19920i0);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Formatoseleccionado(this.R);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Time(this.F);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Clienteid(this.f19931o);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Pgmname(this.G);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Autbinw(this.Q);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Tokenrestric(this.V);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Serviciocandidatosjson(this.T);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalid(this.f19921j);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Candidatostoken(this.S);
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdynprop("[ " + this.U + " ]");
        this.U = "";
        this.f19952y0.setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdyncall("[ " + this.f19922j0 + " ]");
        this.f19922j0 = "";
        this.f19942t0.c(this.f19937r + "gxvar_Importetotal", d0.str(this.f19933p, 12, 2));
        this.f19942t0.c(this.f19937r + "gxvar_Totalarticulos", d0.str(this.f19925l, 8, 0));
        j();
    }
}
