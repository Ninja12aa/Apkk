package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdcuerpopromo_level_detail extends y implements b2.g {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private b2.h Q;
    private b2.h R;
    private List S;
    private List T;
    private b2.b U;
    private SdtSDCuerpoPromo_Level_DetailSdt[] V;
    private b2.b W;
    private b0 X;
    private b0 Y;
    private h2.p Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p[] f20789a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p f20790b0;

    /* renamed from: c0, reason: collision with root package name */
    private h2.p[] f20791c0;

    /* renamed from: d0, reason: collision with root package name */
    private SdtSDCuerpoPromo_Level_DetailSdt f20792d0;

    /* renamed from: i, reason: collision with root package name */
    private short f20793i;

    /* renamed from: j, reason: collision with root package name */
    private short f20794j;

    /* renamed from: k, reason: collision with root package name */
    private short f20795k;

    /* renamed from: l, reason: collision with root package name */
    private short f20796l;

    /* renamed from: m, reason: collision with root package name */
    private short f20797m;

    /* renamed from: n, reason: collision with root package name */
    private short f20798n;

    /* renamed from: o, reason: collision with root package name */
    private int f20799o;

    /* renamed from: p, reason: collision with root package name */
    private int f20800p;

    /* renamed from: q, reason: collision with root package name */
    private long f20801q;

    /* renamed from: r, reason: collision with root package name */
    private long f20802r;

    /* renamed from: s, reason: collision with root package name */
    private long f20803s;

    /* renamed from: t, reason: collision with root package name */
    private long f20804t;

    /* renamed from: u, reason: collision with root package name */
    private String f20805u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f20806v;

    /* renamed from: w, reason: collision with root package name */
    private String f20807w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f20808x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f20809y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f20810z;

    public sdcuerpopromo_level_detail(int i10) {
        super(i10, new u0(sdcuerpopromo_level_detail.class), "");
    }

    private void k(String str, long j10, String str2, String str3, String str4, String str5, short s10, short s11, int i10, SdtSDCuerpoPromo_Level_DetailSdt[] sdtSDCuerpoPromo_Level_DetailSdtArr) {
        this.F = str;
        this.f20801q = j10;
        this.G = str2;
        this.H = str3;
        this.I = str4;
        this.J = str5;
        this.f20793i = s10;
        this.f20794j = s11;
        this.f20799o = i10;
        this.V = sdtSDCuerpoPromo_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDCuerpoPromo_Level_DetailSdt[] sdtSDCuerpoPromo_Level_DetailSdtArr = {new SdtSDCuerpoPromo_Level_DetailSdt()};
        j(hVar.k("FormatoSeleccionado"), d0.lval(hVar.k("PasilloSeleccionadoId")), hVar.k("MenuSeccion"), hVar.k("StringSuccId"), hVar.k("StringCarritoId"), hVar.k("StringClieId"), (short) d0.lval(hVar.k("CurrentPage_GridPaginado")), (short) d0.lval(hVar.k("PaginaBusqueda")), (int) d0.lval(hVar.k("gxid")), sdtSDCuerpoPromo_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDCuerpoPromo_Level_Detail", null);
        SdtSDCuerpoPromo_Level_DetailSdt sdtSDCuerpoPromo_Level_DetailSdt = sdtSDCuerpoPromo_Level_DetailSdtArr[0];
        if (sdtSDCuerpoPromo_Level_DetailSdt != null) {
            sdtSDCuerpoPromo_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.V[0] = this.f20792d0;
        h();
        g();
    }

    public void j(String str, long j10, String str2, String str3, String str4, String str5, short s10, short s11, int i10, SdtSDCuerpoPromo_Level_DetailSdt[] sdtSDCuerpoPromo_Level_DetailSdtArr) {
        k(str, j10, str2, str3, str4, str5, s10, s11, i10, sdtSDCuerpoPromo_Level_DetailSdtArr);
    }

    public void l() {
        this.f20792d0 = new SdtSDCuerpoPromo_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20805u = "";
        this.W = b2.a.f5233a.k();
        this.f20790b0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.f20791c0 = new h2.p[1];
        this.Z = new h2.p(SdtSDTPaginaVar.class, "SDTPaginaVar", "LaComerApp_PerfHorario", this.f28598a);
        this.f20789a0 = new h2.p[1];
        this.K = "";
        this.f20806v = new String[1];
        this.X = new b0(String.class, "internal", "");
        this.L = "";
        this.M = "";
        this.U = b2.a.f5233a.k();
        this.N = "";
        this.Y = new b0(String.class, "internal", "");
        this.O = "";
        this.P = "";
        this.f20807w = "";
        this.f20807w = d0.time();
        this.f20807w = d0.time();
    }

    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        String str3 = "gxid_" + d0.str(this.f20799o, 8, 0);
        this.f20805u = str3;
        if (d0.strcmp(this.W.b(str3), "") == 0) {
            this.f20802r = d0.lval(this.H);
            this.f20803s = d0.lval(this.I);
            this.f20804t = d0.lval(this.J);
            b2.h m10 = b2.a.f5233a.m();
            this.Q = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str((int) this.f20802r, 8, 0)));
            this.Q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f20801q, 10, 0)));
            this.Q.b("2", d0.trim(d0.str(this.f20803s, 14, 0)));
            this.Q.b("3", d0.trim(this.F));
            this.f20791c0[0] = this.f20790b0;
            this.f20789a0[0] = this.Z;
            this.Q.b("6", d0.trim(d0.str(this.f20794j, 5, 0)));
            this.f20806v[0] = this.K;
            b2.h c10 = b2.a.f5233a.c("prconsultapromoxpag", this.Q);
            this.R = c10;
            if (c10 != null) {
                this.f20790b0 = new h2.p();
                List<b2.d> list = (List) this.R.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.S = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                        sdtSDTProducto.entitytosdt(dVar);
                        this.f20790b0.add(sdtSDTProducto);
                    }
                }
                this.Z = new h2.p();
                List<b2.d> list2 = (List) this.R.a("2");
                this.T = list2;
                if (list2 != null) {
                    for (b2.d dVar2 : list2) {
                        SdtSDTPaginaVar sdtSDTPaginaVar = new SdtSDTPaginaVar();
                        sdtSDTPaginaVar.entitytosdt(dVar2);
                        this.Z.add(sdtSDTPaginaVar);
                    }
                }
                this.K = this.R.k("3");
            }
            this.X = new b0(String.class, "internal", "");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.L);
            sb3.append(d0.strcmp(this.L, "") == 0 ? "" : ", ");
            sb3.append("[\"Animationlottie\",\"pause\",");
            sb3.append(this.X.Z(false));
            sb3.append("]");
            this.L = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.L);
            sb4.append(d0.strcmp(this.L, "") == 0 ? "" : ", ");
            sb4.append("[\"Tablelottie\",\"Visible\",\"False\"]");
            this.L = sb4.toString();
            this.f20795k = (short) 1;
            if (this.f20793i != 0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.L);
                sb5.append(d0.strcmp(this.L, "") == 0 ? "" : ", ");
                sb5.append("[\"Gridpaginado\",\"Currentpage\",\"");
                sb5.append(d0.encodeJSON(d0.str(this.f20793i, 4, 0)));
                str = "\"]";
                sb5.append(str);
                this.L = sb5.toString();
            } else {
                str = "\"]";
            }
            this.f20808x = this.Z.size() > 5;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.L);
            sb6.append(d0.strcmp(this.L, "") == 0 ? "" : ", ");
            sb6.append("[\"Img_maspaginas\",\"Visible\",\"");
            sb6.append(d0.encodeJSON(d0.booltostr(this.f20808x)));
            sb6.append(str);
            this.L = sb6.toString();
            this.f20809y = this.Z.size() > 5;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.L);
            sb7.append(d0.strcmp(this.L, "") == 0 ? "" : ", ");
            sb7.append("[\"Txt_maspaginas\",\"Visible\",\"");
            sb7.append(d0.encodeJSON(d0.booltostr(this.f20809y)));
            sb7.append(str);
            this.L = sb7.toString();
            this.W.setObject(this.f20805u + "gxvar_Sdtpaginas", this.Z);
            this.W.setObject(this.f20805u + "gxvar_Sdtproductos", this.f20790b0);
            this.W.c(this.f20805u + "gxvar_Carritoid", d0.str(this.f20803s, 14, 0));
            this.W.c(this.f20805u + "gxvar_Msgv", this.K);
            this.W.c(this.f20805u, "true");
        } else {
            str = "\"]";
            this.f20790b0 = (h2.p) this.W.getObject(this.f20805u + "gxvar_Sdtproductos");
            this.f20803s = d0.lval(this.W.b(this.f20805u + "gxvar_Carritoid"));
            this.K = this.W.b(this.f20805u + "gxvar_Msgv");
            this.Z = (h2.p) this.W.getObject(this.f20805u + "gxvar_Sdtpaginas");
        }
        String b10 = this.U.b("tmp_Json");
        this.M = b10;
        if (d0.strcmp("", b10) != 0) {
            this.f20790b0.H(this.M, null);
            this.M = "";
            this.U.a("tmp_Json");
        }
        int i10 = 1;
        while (true) {
            this.f20800p = i10;
            if (this.f20800p > this.f20790b0.size()) {
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxprops_sdtproductos(this.Y.Z(false));
                this.Y.clear();
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtpaginas(this.Z);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtproductos(this.f20790b0);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Tiempo(this.f20796l);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Ver(this.O);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timer(this.f20797m);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoartobs(this.P);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timeragregado(this.f20798n);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Time(this.f20807w);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Formatoseleccionado(this.F);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoid(this.f20803s);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Msgv(this.K);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Paginabusqueda(this.f20794j);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Pasilloseleccionadoid(this.f20801q);
                this.f20792d0.setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxdynprop("[ " + this.L + " ]");
                this.L = "";
                this.W.setObject(this.f20805u + "gxvar_Sdtproductos", this.f20790b0);
                i();
                return;
            }
            h2.p pVar = this.f20790b0;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f20800p - 1));
            this.f20810z = d0.strcmp("", ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Oferta()) != 0;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.N);
            sb8.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb8.append("[\"Ctloferta\",\"Visible\",\"");
            sb8.append(d0.encodeJSON(d0.booltostr(this.f20810z)));
            sb8.append(str);
            this.N = sb8.toString();
            this.A = ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Artgranel() && d0.strcmp("", ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Cantidadtxt()) != 0;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.N);
            sb9.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb9.append("[\"Tableobsgral\",\"Visible\",\"");
            sb9.append(d0.encodeJSON(d0.booltostr(this.A)));
            sb9.append(str);
            this.N = sb9.toString();
            this.B = ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.N);
            sb10.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb10.append("[\"Ctlagregadoimage\",\"Visible\",\"");
            sb10.append(d0.encodeJSON(d0.booltostr(this.B)));
            sb10.append(str);
            this.N = sb10.toString();
            this.C = !((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(this.N);
            sb11.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb11.append("[\"Ctlcarritoagregar\",\"Visible\",\"");
            sb11.append(d0.encodeJSON(d0.booltostr(this.C)));
            sb11.append(str);
            this.N = sb11.toString();
            this.D = ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(this.N);
            sb12.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb12.append("[\"Tableacciones\",\"Visible\",\"");
            sb12.append(d0.encodeJSON(d0.booltostr(this.D)));
            sb12.append(str);
            this.N = sb12.toString();
            this.E = ((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Existepromocartulina();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(this.N);
            sb13.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
            sb13.append("[\"Tablepromo\",\"Visible\",\"");
            sb13.append(d0.encodeJSON(d0.booltostr(this.E)));
            sb13.append(str);
            this.N = sb13.toString();
            if (((SdtSDTProducto) this.f20790b0.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.N);
                sb14.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                sb14.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"False\"]");
                this.N = sb14.toString();
                sb2 = new StringBuilder();
                sb2.append(this.N);
                sb2.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                str2 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"False\"]";
            } else {
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.N);
                sb15.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                sb15.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"True\"]");
                this.N = sb15.toString();
                sb2 = new StringBuilder();
                sb2.append(this.N);
                sb2.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                str2 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"True\"]";
            }
            sb2.append(str2);
            this.N = sb2.toString();
            String str4 = "[" + this.N + "]";
            this.N = str4;
            this.Y.l(str4, 0);
            this.N = "";
            i10 = this.f20800p + 1;
        }
    }
}
