package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.maps.android.BuildConfig;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sddetarticulo_v2_level_detail extends y implements b2.g {
    private long A;
    private String A0;
    private h2.p A1;
    private long B;
    private String B0;
    private SdtSDDetArticulo_V2_Level_DetailSdt[] B1;
    private long C;
    private String C0;
    private b2.b C1;
    private BigDecimal D;
    private String D0;
    private b0 D1;
    private BigDecimal E;
    private String E0;
    private b0 E1;
    private BigDecimal F;
    private String F0;
    private b0 F1;
    private String G;
    private String G0;
    private h2.p G1;
    private String H;
    private String H0;
    private h2.p[] H1;
    private String I;
    private String I0;
    private h2.p I1;
    private String J;
    private String J0;
    private h2.p J1;
    private String K;
    private String K0;
    private h2.p K1;
    private String L;
    private String L0;
    private h2.p L1;
    private String M;
    private String M0;
    private Sdtsdt_CtrlArticulo M1;
    private String N;
    private String N0;
    private Sdtsdt_CtrlArticulo N1;
    private String O;
    private String O0;
    private Sdtsdt_CtrlArticulo[] O1;
    private String P;
    private String P0;
    private SdtSDTProducto P1;
    private String Q;
    private String Q0;
    private SdtSDTProducto Q1;
    private String[] R;
    private String R0;
    private SdtSDTProducto R1;
    private String S;
    private String S0;
    private SdtSDTProducto[] S1;
    private String T;
    private String T0;
    private SdtSDDetArticulo_V2_Level_DetailSdt T1;
    private String U;
    private String U0;
    private boolean V;
    private String V0;
    private boolean W;
    private String W0;
    private boolean X;
    private String X0;
    private boolean Y;
    private String Y0;
    private boolean Z;
    private String Z0;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f20967a0;

    /* renamed from: a1, reason: collision with root package name */
    private String f20968a1;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f20969b0;

    /* renamed from: b1, reason: collision with root package name */
    private String f20970b1;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f20971c0;

    /* renamed from: c1, reason: collision with root package name */
    private String f20972c1;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f20973d0;

    /* renamed from: d1, reason: collision with root package name */
    private String f20974d1;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f20975e0;

    /* renamed from: e1, reason: collision with root package name */
    private String f20976e1;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f20977f0;

    /* renamed from: f1, reason: collision with root package name */
    private String f20978f1;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f20979g0;

    /* renamed from: g1, reason: collision with root package name */
    private String f20980g1;

    /* renamed from: h0, reason: collision with root package name */
    private boolean f20981h0;

    /* renamed from: h1, reason: collision with root package name */
    private String f20982h1;

    /* renamed from: i, reason: collision with root package name */
    private byte f20983i;

    /* renamed from: i0, reason: collision with root package name */
    private boolean f20984i0;

    /* renamed from: i1, reason: collision with root package name */
    private String f20985i1;

    /* renamed from: j, reason: collision with root package name */
    private short f20986j;

    /* renamed from: j0, reason: collision with root package name */
    private boolean f20987j0;

    /* renamed from: j1, reason: collision with root package name */
    private String f20988j1;

    /* renamed from: k, reason: collision with root package name */
    private short f20989k;

    /* renamed from: k0, reason: collision with root package name */
    private boolean f20990k0;

    /* renamed from: k1, reason: collision with root package name */
    private String f20991k1;

    /* renamed from: l, reason: collision with root package name */
    private short f20992l;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f20993l0;

    /* renamed from: l1, reason: collision with root package name */
    private String f20994l1;

    /* renamed from: m, reason: collision with root package name */
    private short f20995m;

    /* renamed from: m0, reason: collision with root package name */
    private boolean f20996m0;

    /* renamed from: m1, reason: collision with root package name */
    private String f20997m1;

    /* renamed from: n, reason: collision with root package name */
    private short f20998n;

    /* renamed from: n0, reason: collision with root package name */
    private boolean f20999n0;

    /* renamed from: n1, reason: collision with root package name */
    private String f21000n1;

    /* renamed from: o, reason: collision with root package name */
    private short f21001o;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f21002o0;

    /* renamed from: o1, reason: collision with root package name */
    private String f21003o1;

    /* renamed from: p, reason: collision with root package name */
    private short f21004p;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f21005p0;

    /* renamed from: p1, reason: collision with root package name */
    private String f21006p1;

    /* renamed from: q, reason: collision with root package name */
    private int f21007q;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f21008q0;

    /* renamed from: q1, reason: collision with root package name */
    private String f21009q1;

    /* renamed from: r, reason: collision with root package name */
    private int f21010r;

    /* renamed from: r0, reason: collision with root package name */
    private boolean f21011r0;

    /* renamed from: r1, reason: collision with root package name */
    private String f21012r1;

    /* renamed from: s, reason: collision with root package name */
    private int f21013s;

    /* renamed from: s0, reason: collision with root package name */
    private boolean f21014s0;

    /* renamed from: s1, reason: collision with root package name */
    private String f21015s1;

    /* renamed from: t, reason: collision with root package name */
    private int f21016t;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f21017t0;

    /* renamed from: t1, reason: collision with root package name */
    private String f21018t1;

    /* renamed from: u, reason: collision with root package name */
    private int f21019u;

    /* renamed from: u0, reason: collision with root package name */
    private boolean f21020u0;

    /* renamed from: u1, reason: collision with root package name */
    private String f21021u1;

    /* renamed from: v, reason: collision with root package name */
    private int f21022v;

    /* renamed from: v0, reason: collision with root package name */
    private boolean f21023v0;

    /* renamed from: v1, reason: collision with root package name */
    private b2.h f21024v1;

    /* renamed from: w, reason: collision with root package name */
    private int f21025w;

    /* renamed from: w0, reason: collision with root package name */
    private boolean f21026w0;

    /* renamed from: w1, reason: collision with root package name */
    private b2.h f21027w1;

    /* renamed from: x, reason: collision with root package name */
    private int f21028x;

    /* renamed from: x0, reason: collision with root package name */
    private boolean f21029x0;

    /* renamed from: x1, reason: collision with root package name */
    private b2.d f21030x1;

    /* renamed from: y, reason: collision with root package name */
    private long f21031y;

    /* renamed from: y0, reason: collision with root package name */
    private boolean f21032y0;

    /* renamed from: y1, reason: collision with root package name */
    private b2.d f21033y1;

    /* renamed from: z, reason: collision with root package name */
    private long f21034z;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f21035z0;

    /* renamed from: z1, reason: collision with root package name */
    private List f21036z1;

    public sddetarticulo_v2_level_detail(int i10) {
        super(i10, new u0(sddetarticulo_v2_level_detail.class), "");
    }

    private void m(String str, String str2, short s10, String str3, String str4, boolean z10, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str5, String str6, String str7, String str8, byte b10, long j10, int i10, BigDecimal bigDecimal3, long j11, String str9, String str10, String str11, boolean z11, String str12, long j12, boolean z12, boolean z13, int i11, SdtSDDetArticulo_V2_Level_DetailSdt[] sdtSDDetArticulo_V2_Level_DetailSdtArr) {
        this.G = str;
        this.B0 = str2;
        this.f20986j = s10;
        this.C0 = str3;
        this.D0 = str4;
        this.V = z10;
        this.D = bigDecimal;
        this.E = bigDecimal2;
        this.E0 = str5;
        this.F0 = str6;
        this.G0 = str7;
        this.H0 = str8;
        this.f20983i = b10;
        this.f21031y = j10;
        this.f21007q = i10;
        this.F = bigDecimal3;
        this.f21034z = j11;
        this.I0 = str9;
        this.J0 = str10;
        this.A0 = str11;
        this.W = z11;
        this.K0 = str12;
        this.A = j12;
        this.X = z12;
        this.Y = z13;
        this.f21010r = i11;
        this.B1 = sdtSDDetArticulo_V2_Level_DetailSdtArr;
        n();
        o();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal bigDecimal = h2.k.f28513a;
        SdtSDDetArticulo_V2_Level_DetailSdt[] sdtSDDetArticulo_V2_Level_DetailSdtArr = {new SdtSDDetArticulo_V2_Level_DetailSdt()};
        l(hVar.k("Origen"), hVar.k("CampoBusqueda"), (short) d0.lval(hVar.k("PaginaBusqueda")), hVar.k("PalabraBuscar"), hVar.k("OrdenEnviar"), d0.boolval(hVar.k("RangoPrecio")), h2.k.f(hVar.k("Min")), h2.k.f(hVar.k("Max")), hVar.k("DepartamentoId"), hVar.k("DepartamentoNombre"), hVar.k("AutBinW"), hVar.k("TokenRestric"), (byte) d0.lval(hVar.k("SmartDeviceType")), d0.lval(hVar.k("CarritoId")), (int) d0.lval(hVar.k("SuccId")), h2.k.f(hVar.k("ImporteTotal")), d0.lval(hVar.k("ClienteId")), hVar.k("FormatoSeleccionado"), hVar.k("MenuSeccion"), hVar.k("ProductosVC"), d0.boolval(hVar.k("IsConsultaPVC")), hVar.k("cArticuloEan"), d0.lval(hVar.k("cDepartamentoId")), d0.boolval(hVar.k("isPrimerCaso")), d0.boolval(hVar.k("isCargaDif")), (int) d0.lval(hVar.k("gxid")), sdtSDDetArticulo_V2_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDDetArticulo_V2_Level_Detail", null);
        SdtSDDetArticulo_V2_Level_DetailSdt sdtSDDetArticulo_V2_Level_DetailSdt = sdtSDDetArticulo_V2_Level_DetailSdtArr[0];
        if (sdtSDDetArticulo_V2_Level_DetailSdt != null) {
            sdtSDDetArticulo_V2_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        boolean z10 = false;
        this.f20981h0 = false;
        this.G1.clear();
        this.P1 = this.R1;
        String str2 = this.H0;
        this.Q = str2;
        this.R[0] = str2;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.R);
        String str3 = this.R[0];
        this.Q = str3;
        this.H0 = str3;
        b2.h m10 = b2.a.f5233a.m();
        this.f21024v1 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.G0));
        this.f21024v1.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.H0));
        this.f21024v1.b("2", d0.trim(this.A0));
        this.f21024v1.b("3", d0.trim(d0.str(this.f21031y, 14, 0)));
        this.f21024v1.b("4", d0.trim(this.I0));
        this.f21024v1.b("5", d0.trim(d0.str(this.f21007q, 8, 0)));
        this.f21024v1.b("6", d0.trim(d0.str(this.f21034z, 10, 0)));
        this.S1[0] = this.P1;
        this.H1[0] = this.G1;
        b2.h c10 = b2.a.f5233a.c("get_articulo_detallev2", this.f21024v1);
        this.f21027w1 = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f21033y1 = dVar;
            if (dVar != null) {
                if (this.P1 == null) {
                    this.P1 = new SdtSDTProducto(this.f28598a, this.f28599b);
                }
                this.P1.entitytosdt(this.f21033y1);
            }
            this.G1 = new h2.p();
            List<b2.d> list = (List) this.f21027w1.a("2");
            this.f21036z1 = list;
            if (list != null) {
                for (b2.d dVar2 : list) {
                    SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = new SdtSDT_Producto_Imagen();
                    sdtSDT_Producto_Imagen.entitytosdt(dVar2);
                    this.G1.add(sdtSDT_Producto_Imagen);
                }
            }
        }
        if (this.f20973d0) {
            this.f20979g0 = this.P1.getgxTv_SdtSDTProducto_Isartresurtidoautomatico();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.N0);
            sb3.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb3.append("[\"Tbartnodisponible\",\"Visible\",\"");
            sb3.append(d0.encodeJSON(d0.booltostr(this.f20979g0)));
            sb3.append("\"]");
            this.N0 = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.N0);
            sb4.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb4.append("[\"Ctlmsgarticuloresurtido\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f20991k1));
            sb4.append("\"]");
            this.N0 = sb4.toString();
        }
        this.S = d0.str(this.P1.getgxTv_SdtSDTProducto_Mesmaxmsi(), 4, 0) + " Msi";
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.N0);
        sb5.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb5.append("[\"Lblmesmaxtxt\",\"Caption\",\"");
        sb5.append(d0.encodeJSON(this.S));
        sb5.append("\"]");
        this.N0 = sb5.toString();
        this.f20996m0 = this.f20969b0 && this.P1.getgxTv_SdtSDTProducto_Ismsi();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.N0);
        sb6.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb6.append("[\"Ctlimgmsi\",\"Visible\",\"");
        sb6.append(d0.encodeJSON(d0.booltostr(this.f20996m0)));
        sb6.append("\"]");
        this.N0 = sb6.toString();
        this.f20999n0 = this.f20971c0 && this.P1.getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.N0);
        sb7.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb7.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
        sb7.append(d0.encodeJSON(d0.booltostr(this.f20999n0)));
        sb7.append("\"]");
        this.N0 = sb7.toString();
        if (this.f20969b0 && this.P1.getgxTv_SdtSDTProducto_Ismsi()) {
            z10 = true;
        }
        this.f21002o0 = z10;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.N0);
        sb8.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb8.append("[\"Tablemesmaxmsi\",\"Visible\",\"");
        sb8.append(d0.encodeJSON(d0.booltostr(this.f21002o0)));
        sb8.append("\"]");
        this.N0 = sb8.toString();
        if (d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Atributovalor()) == 0 || d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Atributovalor(), BuildConfig.TRAVIS) == 0 || d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Atributovalor(), "[]") == 0) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.N0);
            sb9.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb9.append("[\"Tblattvalor\",\"Visible\",\"False\"]");
            this.N0 = sb9.toString();
            sb2 = new StringBuilder();
            sb2.append(this.N0);
            sb2.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            str = "[\"Auxattvalor\",\"Visible\",\"False\"]";
        } else {
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.N0);
            sb10.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb10.append("[\"Tblattvalor\",\"Visible\",\"True\"]");
            this.N0 = sb10.toString();
            sb2 = new StringBuilder();
            sb2.append(this.N0);
            sb2.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            str = "[\"Auxattvalor\",\"Visible\",\"True\"]";
        }
        sb2.append(str);
        this.N0 = sb2.toString();
        if (d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Fichatecnica()) == 0 || d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Fichatecnica(), BuildConfig.TRAVIS) == 0 || d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Fichatecnica(), "[]") == 0) {
            StringBuilder sb11 = new StringBuilder();
            sb11.append(this.N0);
            sb11.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb11.append("[\"Textmasinfo\",\"Visible\",\"False\"]");
            this.N0 = sb11.toString();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(this.N0);
            sb12.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb12.append("[\"Tabletitmasinfo\",\"Visible\",\"False\"]");
            this.N0 = sb12.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x050c, code lost:
    
        if (h2.d0.strcmp(r13.N0, "") == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x050e, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0510, code lost:
    
        r6 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0544, code lost:
    
        if (h2.d0.strcmp(r13.N0, "") == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0476, code lost:
    
        if (h2.d0.strcmp(r13.N0, "") == 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0478, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x047a, code lost:
    
        r3 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04e1, code lost:
    
        if (h2.d0.strcmp(r13.N0, "") == 0) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        StringBuilder sb4;
        String str3;
        this.f20981h0 = false;
        this.f21005p0 = d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Preciounitariooriginaltxt()) != 0;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.N0);
        sb5.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb5.append("[\"Tbl_precio_condescuento\",\"Visible\",\"");
        sb5.append(d0.encodeJSON(d0.booltostr(this.f21005p0)));
        sb5.append("\"]");
        this.N0 = sb5.toString();
        this.f21008q0 = d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Preciounitariooriginaltxt()) == 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.N0);
        sb6.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb6.append("[\"Tbl_precio_sindescuento\",\"Visible\",\"");
        sb6.append(d0.encodeJSON(d0.booltostr(this.f21008q0)));
        sb6.append("\"]");
        this.N0 = sb6.toString();
        this.f21011r0 = d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Oferta()) != 0 || (this.P1.getgxTv_SdtSDTProducto_Artgranel() && this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() > 0.0d) || ((this.P1.getgxTv_SdtSDTProducto_Enableobservaciones() && this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() > 0.0d) || this.f21034z > 0);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.N0);
        sb7.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb7.append("[\"Tbl_botones\",\"Visible\",\"");
        sb7.append(d0.encodeJSON(d0.booltostr(this.f21011r0)));
        sb7.append("\"]");
        this.N0 = sb7.toString();
        this.f21014s0 = d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Oferta()) != 0;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.N0);
        sb8.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb8.append("[\"Ctloferta\",\"Visible\",\"");
        sb8.append(d0.encodeJSON(d0.booltostr(this.f21014s0)));
        sb8.append("\"]");
        this.N0 = sb8.toString();
        this.f21017t0 = (d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Promocartulina()) == 0 && d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Promociontimbres()) == 0) ? false : true;
        StringBuilder sb9 = new StringBuilder();
        sb9.append(this.N0);
        sb9.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb9.append("[\"Tablepromo\",\"Visible\",\"");
        sb9.append(d0.encodeJSON(d0.booltostr(this.f21017t0)));
        sb9.append("\"]");
        this.N0 = sb9.toString();
        this.f21020u0 = d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Preciounitariooriginaltxt()) != 0;
        StringBuilder sb10 = new StringBuilder();
        sb10.append(this.N0);
        sb10.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb10.append("[\"Ctlpreciounitariooriginaltxt\",\"Visible\",\"");
        sb10.append(d0.encodeJSON(d0.booltostr(this.f21020u0)));
        sb10.append("\"]");
        this.N0 = sb10.toString();
        this.f21023v0 = 0 != this.f21034z;
        StringBuilder sb11 = new StringBuilder();
        sb11.append(this.N0);
        sb11.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb11.append("[\"Tableagregarlista\",\"Visible\",\"");
        sb11.append(d0.encodeJSON(d0.booltostr(this.f21023v0)));
        sb11.append("\"]");
        this.N0 = sb11.toString();
        StringBuilder sb12 = new StringBuilder();
        sb12.append(this.N0);
        sb12.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb12.append("[\"Tblsugeridos\",\"Visible\",\"True\"]");
        this.N0 = sb12.toString();
        this.f21026w0 = this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() == 0.0d && !this.f20979g0;
        StringBuilder sb13 = new StringBuilder();
        sb13.append(this.N0);
        sb13.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb13.append("[\"Tableagregarboton\",\"Visible\",\"");
        sb13.append(d0.encodeJSON(d0.booltostr(this.f21026w0)));
        sb13.append("\"]");
        this.N0 = sb13.toString();
        this.f21029x0 = (this.P1.getgxTv_SdtSDTProducto_Artgranel() || this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() <= 0.0d || this.f20979g0) ? false : true;
        StringBuilder sb14 = new StringBuilder();
        sb14.append(this.N0);
        sb14.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb14.append("[\"Tablecantidadmenosmas\",\"Visible\",\"");
        sb14.append(d0.encodeJSON(d0.booltostr(this.f21029x0)));
        sb14.append("\"]");
        this.N0 = sb14.toString();
        this.f21032y0 = this.P1.getgxTv_SdtSDTProducto_Artgranel() && this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() > 0.0d && !this.f20979g0;
        StringBuilder sb15 = new StringBuilder();
        sb15.append(this.N0);
        sb15.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb15.append("[\"Tablecantidadmenosmasunidad\",\"Visible\",\"");
        sb15.append(d0.encodeJSON(d0.booltostr(this.f21032y0)));
        sb15.append("\"]");
        this.N0 = sb15.toString();
        this.f21035z0 = this.P1.getgxTv_SdtSDTProducto_Artgranel() && this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() > 0.0d;
        StringBuilder sb16 = new StringBuilder();
        sb16.append(this.N0);
        sb16.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb16.append("[\"Tbl_contenedor_switch\",\"Visible\",\"");
        sb16.append(d0.encodeJSON(d0.booltostr(this.f21035z0)));
        sb16.append("\"]");
        this.N0 = sb16.toString();
        StringBuilder sb17 = new StringBuilder();
        sb17.append(this.N0);
        sb17.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
        sb17.append("[\"Ctlpromociontimbres\",\"Class\",\"");
        sb17.append(d0.encodeJSON(this.f20985i1));
        sb17.append("\"]");
        this.N0 = sb17.toString();
        if (this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() == 0.0d) {
            if (this.P1.getgxTv_SdtSDTProducto_Artgranel()) {
                this.P1.setgxTv_SdtSDTProducto_Carritoartunidad((byte) 2);
            } else {
                this.P1.setgxTv_SdtSDTProducto_Carritoartunidad((byte) 0);
            }
        } else if (this.P1.getgxTv_SdtSDTProducto_Carritoartunidad() == 2) {
            StringBuilder sb18 = new StringBuilder();
            sb18.append(this.N0);
            sb18.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb18.append("[\"Tableswitchkg\",\"Visible\",\"True\"]");
            this.N0 = sb18.toString();
            StringBuilder sb19 = new StringBuilder();
            sb19.append(this.N0);
            sb19.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
            sb19.append("[\"Tableswitchpzas\",\"Visible\",\"False\"]");
            this.N0 = sb19.toString();
            SdtSDTProducto sdtSDTProducto = this.P1;
            sdtSDTProducto.setgxTv_SdtSDTProducto_Carritoartcantidad(sdtSDTProducto.getgxTv_SdtSDTProducto_Cantidad());
        } else {
            if (this.P1.getgxTv_SdtSDTProducto_Carritoartunidad() == 0) {
                SdtSDTProducto sdtSDTProducto2 = this.P1;
                sdtSDTProducto2.setgxTv_SdtSDTProducto_Carritoartcantidad(sdtSDTProducto2.getgxTv_SdtSDTProducto_Cantidad());
                StringBuilder sb20 = new StringBuilder();
                sb20.append(this.N0);
                sb20.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                sb20.append("[\"Tableswitchkg\",\"Visible\",\"False\"]");
                this.N0 = sb20.toString();
                sb2 = new StringBuilder();
                sb2.append(this.N0);
            } else if (this.P1.getgxTv_SdtSDTProducto_Carritoartunidad() == 1) {
                SdtSDTProducto sdtSDTProducto3 = this.P1;
                sdtSDTProducto3.setgxTv_SdtSDTProducto_Cantidad(d0.roundDecimal(sdtSDTProducto3.getgxTv_SdtSDTProducto_Cantidad(), 0));
                SdtSDTProducto sdtSDTProducto4 = this.P1;
                sdtSDTProducto4.setgxTv_SdtSDTProducto_Carritoartcantidad(sdtSDTProducto4.getgxTv_SdtSDTProducto_Cantidad().multiply(this.P1.getgxTv_SdtSDTProducto_Artequiv()));
                StringBuilder sb21 = new StringBuilder();
                sb21.append(this.N0);
                sb21.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                sb21.append("[\"Tableswitchkg\",\"Visible\",\"False\"]");
                this.N0 = sb21.toString();
                sb2 = new StringBuilder();
                sb2.append(this.N0);
            }
            sb2.append(str);
            sb2.append("[\"Tableswitchpzas\",\"Visible\",\"True\"]");
            this.N0 = sb2.toString();
        }
        String str4 = "[\"Tableobsgral\",\"Visible\",\"True\"]";
        if (this.P1.getgxTv_SdtSDTProducto_Artgranel() && this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() > 0.0d) {
            sb3 = new StringBuilder();
            sb3.append(this.N0);
        } else {
            if (!this.P1.getgxTv_SdtSDTProducto_Enableobservaciones() || this.P1.getgxTv_SdtSDTProducto_Cantidad().doubleValue() <= 0.0d) {
                sb3 = new StringBuilder();
                sb3.append(this.N0);
                sb3.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                str4 = "[\"Tableobsgral\",\"Visible\",\"False\"]";
                sb3.append(str4);
                this.N0 = sb3.toString();
                if (!this.P1.getgxTv_SdtSDTProducto_Artgranel() || this.P1.getgxTv_SdtSDTProducto_Enableobservaciones()) {
                    if (d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Carritoartobs(), "") == 0) {
                        this.T = "TableObservaciones_On_" + d0.trim(this.I0);
                        sb4 = new StringBuilder();
                        sb4.append(this.N0);
                        sb4.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                        sb4.append("[\"Tableobsgral\",\"Class\",\"");
                        str3 = this.T;
                    } else {
                        this.U = "TableObservaciones_Off";
                        sb4 = new StringBuilder();
                        sb4.append(this.N0);
                        sb4.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                        sb4.append("[\"Tableobsgral\",\"Class\",\"");
                        str3 = this.U;
                    }
                    sb4.append(d0.encodeJSON(str3));
                    sb4.append("\"]");
                    this.N0 = sb4.toString();
                }
                if (this.P1.getgxTv_SdtSDTProducto_Artgranelkg()) {
                    return;
                }
                StringBuilder sb22 = new StringBuilder();
                sb22.append(this.N0);
                sb22.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                sb22.append("[\"Tbl_contenedor_switch\",\"Visible\",\"False\"]");
                this.N0 = sb22.toString();
                StringBuilder sb23 = new StringBuilder();
                sb23.append(this.N0);
                sb23.append(d0.strcmp(this.N0, "") == 0 ? "" : ", ");
                sb23.append("[\"Tableswitchkg\",\"Visible\",\"False\"]");
                this.N0 = sb23.toString();
                StringBuilder sb24 = new StringBuilder();
                sb24.append(this.N0);
                sb24.append(d0.strcmp(this.N0, "") != 0 ? ", " : "");
                sb24.append("[\"Tableswitchpzas\",\"Visible\",\"False\"]");
                this.N0 = sb24.toString();
                return;
            }
            sb3 = new StringBuilder();
            sb3.append(this.N0);
        }
        sb3.append(str2);
        sb3.append(str4);
        this.N0 = sb3.toString();
        if (!this.P1.getgxTv_SdtSDTProducto_Artgranel()) {
        }
        if (d0.strcmp(this.P1.getgxTv_SdtSDTProducto_Carritoartobs(), "") == 0) {
        }
        sb4.append(d0.encodeJSON(str3));
        sb4.append("\"]");
        this.N0 = sb4.toString();
        if (this.P1.getgxTv_SdtSDTProducto_Artgranelkg()) {
        }
    }

    protected void k() {
        this.B1[0] = this.T1;
        h();
        g();
    }

    public void l(String str, String str2, short s10, String str3, String str4, boolean z10, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str5, String str6, String str7, String str8, byte b10, long j10, int i10, BigDecimal bigDecimal3, long j11, String str9, String str10, String str11, boolean z11, String str12, long j12, boolean z12, boolean z13, int i11, SdtSDDetArticulo_V2_Level_DetailSdt[] sdtSDDetArticulo_V2_Level_DetailSdtArr) {
        m(str, str2, s10, str3, str4, z10, bigDecimal, bigDecimal2, str5, str6, str7, str8, b10, j10, i10, bigDecimal3, j11, str9, str10, str11, z11, str12, j12, z12, z13, i11, sdtSDDetArticulo_V2_Level_DetailSdtArr);
    }

    public void n() {
        this.T1 = new SdtSDDetArticulo_V2_Level_DetailSdt(this.f28598a, this.f28599b);
        this.H = "";
        this.C1 = b2.a.f5233a.k();
        this.K1 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.f28598a);
        this.M1 = new Sdtsdt_CtrlArticulo(this.f28598a, this.f28599b);
        this.N1 = new Sdtsdt_CtrlArticulo(this.f28598a, this.f28599b);
        this.L0 = "";
        this.O1 = new Sdtsdt_CtrlArticulo[1];
        this.M0 = "";
        this.N0 = "";
        this.G1 = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.f28598a);
        this.P1 = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.I1 = new h2.p(SdtSDTAtributoValor_SDTAtributoValorItem.class, "SDTAtributoValorItem", "LaComerApp_PerfHorario", this.f28598a);
        this.O0 = "";
        this.f20994l1 = "";
        this.f20997m1 = "";
        this.P0 = "";
        this.f21000n1 = "";
        this.Q0 = "";
        this.f21003o1 = "";
        this.R0 = "";
        this.Q1 = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.I = "";
        this.S0 = "";
        this.D1 = new b0(String.class, "internal", "");
        this.J = "";
        this.K = "";
        this.L = "";
        this.E1 = new b0(String.class, "internal", "");
        this.A1 = new h2.p(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class, "SDTFichaTecnicaItem", "LaComerApp_PerfHorario", this.f28598a);
        this.M = "";
        this.N = "";
        this.O = "";
        this.F1 = new b0(String.class, "internal", "");
        this.L1 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.J1 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.T0 = "";
        this.U0 = "";
        this.V0 = "";
        this.W0 = "";
        this.X0 = "";
        this.Y0 = "";
        this.f21006p1 = "";
        this.Z0 = "";
        this.f21009q1 = "";
        this.f20968a1 = "";
        this.f21012r1 = "";
        this.f20970b1 = "";
        this.f21015s1 = "";
        this.f20972c1 = "";
        this.f20974d1 = "";
        this.f20976e1 = "";
        this.f20978f1 = "";
        this.f21018t1 = "";
        this.f20980g1 = "";
        this.f21021u1 = "";
        this.f20982h1 = "";
        this.f20985i1 = "";
        this.P = "";
        this.f20988j1 = "";
        this.R1 = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.Q = "";
        this.R = new String[1];
        this.S1 = new SdtSDTProducto[1];
        this.H1 = new h2.p[1];
        this.f20991k1 = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.P = d0.time();
        this.I = "SDDetArticulo_V2";
        this.P = d0.time();
        this.I = "SDDetArticulo_V2";
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0e77, code lost:
    
        if (h2.d0.strcmp(r19.S0, "") == 0) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0e79, code lost:
    
        r14 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0e7b, code lost:
    
        r14 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0e97, code lost:
    
        if (h2.d0.strcmp(r19.S0, "") == 0) goto L214;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0c43  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void o() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        StringBuilder sb2;
        String str6;
        StringBuilder sb3;
        String str7;
        String str8;
        StringBuilder sb4;
        StringBuilder sb5;
        String str9;
        StringBuilder sb6;
        String str10;
        String str11 = "gxid_" + d0.str(this.f21010r, 8, 0);
        this.H = str11;
        if (d0.strcmp(this.C1.b(str11), "") == 0) {
            this.K1.clear();
            this.N1 = this.M1;
            b2.h m10 = b2.a.f5233a.m();
            this.f21024v1 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.G0));
            this.f21024v1.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.H0));
            this.f21024v1.b("2", d0.trim(this.I0));
            str = "gxvar_Artresurtidoautomatico";
            str3 = ", ";
            this.f21024v1.b("3", d0.trim(d0.str(this.f21031y, 14, 0)));
            this.f21024v1.b("4", d0.trim(d0.booltostr(this.W)));
            this.f21024v1.b("5", d0.trim(this.A0));
            this.f21024v1.b("6", d0.trim(d0.str(this.f21007q, 10, 0)));
            this.f21024v1.b("7", d0.trim(d0.str(this.f21034z, 10, 0)));
            this.f21024v1.b("8", d0.trim(this.K0));
            this.f21024v1.b("9", d0.trim(d0.str(this.A, 10, 0)));
            this.f21024v1.b("10", d0.trim(this.L0));
            this.O1[0] = this.N1;
            b2.h c10 = b2.a.f5233a.c("servicectrldetalleart", this.f21024v1);
            this.f21027w1 = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f21030x1 = dVar;
                if (dVar != null) {
                    if (this.N1 == null) {
                        this.N1 = new Sdtsdt_CtrlArticulo(this.f28598a, this.f28599b);
                    }
                    this.N1.entitytosdt(this.f21030x1);
                }
            }
            Sdtsdt_CtrlArticulo sdtsdt_CtrlArticulo = this.N1;
            this.M1 = sdtsdt_CtrlArticulo;
            this.B = sdtsdt_CtrlArticulo.getgxTv_Sdtsdt_CtrlArticulo_Pedidoid();
            this.Z = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Envioexpress();
            this.f20967a0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Carritovacio();
            this.f20989k = (short) this.M1.getgxTv_Sdtsdt_CtrlArticulo_Contadorexpress();
            this.f20969b0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Ismsi();
            this.f20971c0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Isvtacontrolada();
            this.f20973d0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Isartresurtido();
            this.f20992l = (short) this.M1.getgxTv_Sdtsdt_CtrlArticulo_Listaid();
            this.M0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Texto();
            this.f20995m = (short) this.M1.getgxTv_Sdtsdt_CtrlArticulo_Actuallistaid();
            this.f20998n = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Icono();
            this.A0 = this.W ? this.M1.getgxTv_Sdtsdt_CtrlArticulo_Productos() : this.A0;
            if (this.F.doubleValue() == 0.0d) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.N0);
                sb7.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb7.append("[\"Header_tablaimporte\",\"Visible\",\"False\"]");
                this.N0 = sb7.toString();
                sb4 = new StringBuilder();
                sb4.append(this.N0);
                sb4.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb4.append("[\"Header_tableimgglobo\",\"Visible\",\"False\"]");
            } else {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.N0);
                sb8.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb8.append("[\"Header_tablaimporte\",\"Visible\",\"True\"]");
                this.N0 = sb8.toString();
                this.f20975e0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Istotalart();
                sb4 = new StringBuilder();
                sb4.append(this.N0);
                sb4.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb4.append("[\"Header_tableimgglobo\",\"Visible\",\"");
                sb4.append(d0.encodeJSON(d0.booltostr(this.f20975e0)));
                sb4.append("\"]");
            }
            this.N0 = sb4.toString();
            if (this.M1.getgxTv_Sdtsdt_CtrlArticulo_Isfichatecnica()) {
                sb5 = new StringBuilder();
                sb5.append(this.N0);
                sb5.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                str9 = "[\"Tbcontgridficha\",\"Visible\",\"1\"]";
            } else {
                sb5 = new StringBuilder();
                sb5.append(this.N0);
                sb5.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                str9 = "[\"Tbcontgridficha\",\"Visible\",\"0\"]";
            }
            sb5.append(str9);
            this.N0 = sb5.toString();
            if (this.M1.getgxTv_Sdtsdt_CtrlArticulo_Isinfonutri()) {
                sb6 = new StringBuilder();
                sb6.append(this.N0);
                sb6.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                str10 = "[\"Component_accordeon\",\"Visible\",\"1\"]";
            } else {
                sb6 = new StringBuilder();
                sb6.append(this.N0);
                sb6.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                str10 = "[\"Component_accordeon\",\"Visible\",\"0\"]";
            }
            sb6.append(str10);
            this.N0 = sb6.toString();
            this.C = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Tiemposaldo();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.N0);
            sb9.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
            sb9.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.N0 = sb9.toString();
            if (this.f20977f0) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.N0);
                sb10.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb10.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                this.N0 = sb10.toString();
            }
            this.C1.setObject(this.H + "gxvar_Arr_sdt_producto_imagen", this.G1);
            this.C1.setObject(this.H + "gxvar_Sdtproducto", this.P1);
            this.C1.setObject(this.H + "gxvar_Sdtatributovalor", this.I1);
            this.C1.setObject(this.H + "gxvar_Sdtlistas", this.K1);
            this.C1.c(this.H + "gxvar_Flechaseleccion", this.O0);
            this.C1.setObject(this.H + "gxvar_Sdt_ctrlarticulo", this.M1);
            str2 = "\"]";
            this.C1.c(this.H + "gxvar_Pedidoid", d0.str(this.B, 10, 0));
            this.C1.c(this.H + "gxvar_Envioexpres", d0.booltostr(this.Z));
            this.C1.c(this.H + "gxvar_Escarritovacio", d0.booltostr(this.f20967a0));
            this.C1.c(this.H + "gxvar_Contadoexpress", d0.str(this.f20989k, 4, 0));
            this.C1.c(this.H + "gxvar_Ismsi", d0.booltostr(this.f20969b0));
            this.C1.c(this.H + "gxvar_Isvtacontrolada", d0.booltostr(this.f20971c0));
            this.C1.c(this.H + "gxvar_Isartresurtido", d0.booltostr(this.f20973d0));
            this.C1.c(this.H + "gxvar_Listaid", d0.str(this.f20992l, 4, 0));
            this.C1.c(this.H + "gxvar_Texto", this.M0);
            this.C1.c(this.H + "gxvar_Icono", d0.str(this.f20998n, 4, 0));
            this.C1.c(this.H + "gxvar_Productosvc", this.A0);
            this.C1.c(this.H + "gxvar_Tiempoejecucion", d0.str(this.C, 10, 0));
            this.C1.c(this.H + "gxvar_Isprimercaso", d0.booltostr(this.X));
            this.C1.c(this.H + str, d0.booltostr(this.f20979g0));
            this.C1.c(this.H, "true");
        } else {
            str = "gxvar_Artresurtidoautomatico";
            str2 = "\"]";
            str3 = ", ";
            this.M1 = (Sdtsdt_CtrlArticulo) this.C1.getObject(this.H + "gxvar_Sdt_ctrlarticulo");
            this.X = d0.boolval(this.C1.b(this.H + "gxvar_Isprimercaso"));
            this.A0 = this.C1.b(this.H + "gxvar_Productosvc");
            this.P1 = (SdtSDTProducto) this.C1.getObject(this.H + "gxvar_Sdtproducto");
            this.f20973d0 = d0.boolval(this.C1.b(this.H + "gxvar_Isartresurtido"));
            this.f20969b0 = d0.boolval(this.C1.b(this.H + "gxvar_Ismsi"));
            this.f20971c0 = d0.boolval(this.C1.b(this.H + "gxvar_Isvtacontrolada"));
            this.f20979g0 = d0.boolval(this.C1.b(this.H + str));
            this.O0 = this.C1.b(this.H + "gxvar_Flechaseleccion");
            this.f20994l1 = "";
            this.K1 = (h2.p) this.C1.getObject(this.H + "gxvar_Sdtlistas");
            this.I1 = (h2.p) this.C1.getObject(this.H + "gxvar_Sdtatributovalor");
            this.G1 = (h2.p) this.C1.getObject(this.H + "gxvar_Arr_sdt_producto_imagen");
            this.B = d0.lval(this.C1.b(this.H + "gxvar_Pedidoid"));
            this.Z = d0.boolval(this.C1.b(this.H + "gxvar_Envioexpres"));
            this.f20967a0 = d0.boolval(this.C1.b(this.H + "gxvar_Escarritovacio"));
            b2.b bVar = this.C1;
            this.f20989k = (short) d0.lval(bVar.b(this.H + "gxvar_Contadoexpress"));
            b2.b bVar2 = this.C1;
            this.f20992l = (short) d0.lval(bVar2.b(this.H + "gxvar_Listaid"));
            this.M0 = this.C1.b(this.H + "gxvar_Texto");
            b2.b bVar3 = this.C1;
            this.f20998n = (short) d0.lval(bVar3.b(this.H + "gxvar_Icono"));
            this.C = d0.lval(this.C1.b(this.H + "gxvar_Tiempoejecucion"));
        }
        this.f20997m1 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgformato();
        this.P0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgformato_gxi();
        this.f21000n1 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imggloblo();
        this.Q0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imggloblo_gxi();
        this.f20994l1 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion();
        this.O0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion_gxi();
        this.f21003o1 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgoferta();
        this.R0 = this.M1.getgxTv_Sdtsdt_CtrlArticulo_Imgoferta_gxi();
        boolean z10 = true;
        if (!this.X) {
            i();
            if (!this.f20981h0) {
                this.X = true;
                this.Q1.fromJSonString(this.A0, null);
                this.K1.H(this.M1.getgxTv_Sdtsdt_CtrlArticulo_Listajson(), null);
                b2.h m11 = b2.a.f5233a.m();
                this.f21024v1 = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.I));
                this.f21024v1.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.M1.getgxTv_Sdtsdt_CtrlArticulo_Listajson()));
                this.f21027w1 = b2.a.f5233a.c("log_guarda_error", this.f21024v1);
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.N0);
                sb11.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb11.append("[\"Component1\",\"Object\",\"sd:sddashboardfooter?");
                sb11.append(d0.URLEncode(d0.rtrim(this.J0)));
                sb11.append(",");
                sb11.append(d0.URLEncode(d0.rtrim(this.I0)));
                str5 = str2;
                sb11.append(str5);
                this.N0 = sb11.toString();
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.N0);
                sb12.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb12.append("[\"Component2\",\"Object\",\"sd:sdagregarnota\"]");
                this.N0 = sb12.toString();
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.N0);
                sb13.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb13.append("[\"Componentteclado\",\"Object\",\"sd:sdteclado\"]");
                this.N0 = sb13.toString();
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.N0);
                sb14.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb14.append("[\"Componentmensajeicono\",\"Object\",\"sd:sdmensajeicono\"]");
                this.N0 = sb14.toString();
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.N0);
                sb15.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb15.append("[\"Cargacomponente\",\"Object\",\"sd:compcargaart?");
                str4 = "gxvar_Arr_sdt_producto_imagen";
                sb15.append(d0.URLEncode(d0.ltrim(d0.str(this.P1.getgxTv_SdtSDTProducto_Departamentoid(), 10, 0))));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.rtrim(this.P1.getgxTv_SdtSDTProducto_Artean())));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.rtrim(this.I0)));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.ltrim(d0.str(this.f21007q, 8, 0))));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.rtrim(d0.str(this.f21034z, 10, 0))));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.rtrim(this.L0)));
                sb15.append(",");
                sb15.append(d0.URLEncode(d0.ltrim(d0.str(this.M1.getgxTv_Sdtsdt_CtrlArticulo_Pedidoid(), 10, 0))));
                sb15.append(str5);
                this.N0 = sb15.toString();
                if (this.f20983i == 1) {
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(this.N0);
                    sb16.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                    sb16.append("[\"Component3\",\"Object\",\"sd:sdproductoimagenes\"]");
                    this.N0 = sb16.toString();
                    StringBuilder sb17 = new StringBuilder();
                    sb17.append(this.N0);
                    sb17.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                    sb17.append("[\"Component_accordeon\",\"Object\",\"sd:sdinfoaccordeon?");
                    sb17.append(d0.URLEncode(d0.rtrim("")));
                    sb17.append(",");
                    sb17.append(d0.URLEncode(d0.ltrim(d0.str(this.P1.getgxTv_SdtSDTProducto_Departamentoid(), 10, 0))));
                    sb17.append(str5);
                    this.N0 = sb17.toString();
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append(this.N0);
                    sb18.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                    sb18.append("[\"Cmpntsugeridos\",\"Object\",\"sd:compsugeridosart?");
                    sb18.append(d0.URLEncode(d0.booltostr(true)));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.ltrim(d0.str(this.P1.getgxTv_SdtSDTProducto_Departamentoid(), 10, 0))));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.rtrim(this.P1.getgxTv_SdtSDTProducto_Artean())));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.rtrim(this.I0)));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.ltrim(d0.str(this.f21007q, 8, 0))));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.rtrim(d0.str(this.f21034z, 10, 0))));
                    sb18.append(",");
                    sb18.append(d0.URLEncode(d0.rtrim(this.L0)));
                    sb18.append(str5);
                    this.N0 = sb18.toString();
                }
            }
            this.f20981h0 = z10;
            k();
        }
        str4 = "gxvar_Arr_sdt_producto_imagen";
        str5 = str2;
        if (this.Y) {
            this.I1.H(this.P1.getgxTv_SdtSDTProducto_Atributovalor(), null);
            if (this.f20983i != 1) {
                StringBuilder sb19 = new StringBuilder();
                sb19.append(this.N0);
                sb19.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
                sb19.append("[\"Component3\",\"Object\",\"sd:sdproductoimagenes?");
                z10 = true;
                sb19.append(d0.URLEncode(d0.booltostr(true)));
                sb19.append(str5);
                this.N0 = sb19.toString();
                j();
                if (!this.f20981h0) {
                    this.f21013s = z10 ? 1 : 0;
                    while (this.f21013s <= this.G1.size()) {
                        h2.p pVar = this.G1;
                        pVar.D((SdtSDT_Producto_Imagen) pVar.elementAt(this.f21013s - 1));
                        this.f20984i0 = this.f20969b0 && this.P1.getgxTv_SdtSDTProducto_Ismsi();
                        StringBuilder sb20 = new StringBuilder();
                        sb20.append(this.S0);
                        sb20.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                        sb20.append("[\"Ctlimgmsi\",\"Visible\",\"");
                        sb20.append(d0.encodeJSON(d0.booltostr(this.f20984i0)));
                        sb20.append(str5);
                        this.S0 = sb20.toString();
                        this.f20987j0 = this.f20971c0 && this.P1.getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
                        StringBuilder sb21 = new StringBuilder();
                        sb21.append(this.S0);
                        sb21.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                        sb21.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
                        sb21.append(d0.encodeJSON(d0.booltostr(this.f20987j0)));
                        sb21.append(str5);
                        this.S0 = sb21.toString();
                        this.f20990k0 = (d0.strcmp("", this.P1.getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0 || this.P1.getgxTv_SdtSDTProducto_Ismedicamentocontrolado()) ? false : true;
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(this.S0);
                        sb22.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                        sb22.append("[\"Ctlenvioexpres\",\"Visible\",\"");
                        sb22.append(d0.encodeJSON(d0.booltostr(this.f20990k0)));
                        sb22.append(str5);
                        this.S0 = sb22.toString();
                        String str12 = "[" + this.S0 + "]";
                        this.S0 = str12;
                        this.D1.l(str12, 0);
                        this.S0 = "";
                        this.f21013s++;
                    }
                    this.f21016t = 1;
                    while (this.f21016t <= this.K1.size()) {
                        h2.p pVar2 = this.K1;
                        pVar2.D((SdtSDTLista) pVar2.elementAt(this.f21016t - 1));
                        this.f20993l0 = this.f20971c0 && this.P1.getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
                        StringBuilder sb23 = new StringBuilder();
                        sb23.append(this.S0);
                        sb23.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                        sb23.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
                        sb23.append(d0.encodeJSON(d0.booltostr(this.f20993l0)));
                        sb23.append(str5);
                        this.S0 = sb23.toString();
                        if (((SdtSDTLista) this.K1.E()).getgxTv_SdtSDTLista_Icono() != 0) {
                            if (d0.strcmp(this.I0, "LC") == 0) {
                                this.J = "TableIconoNaranja";
                                sb3 = new StringBuilder();
                                sb3.append(this.S0);
                                sb3.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                                str8 = this.J;
                            } else if (d0.strcmp(this.I0, "F") == 0) {
                                this.K = "TableIconoVerde";
                                sb3 = new StringBuilder();
                                sb3.append(this.S0);
                                sb3.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                                str8 = this.K;
                            } else if (d0.strcmp(this.I0, "CM") == 0) {
                                this.L = "TableIconoVino";
                                sb3 = new StringBuilder();
                                sb3.append(this.S0);
                                sb3.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                                str8 = this.L;
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append(this.S0);
                            }
                            sb3.append(d0.encodeJSON(str8));
                            sb3.append(str5);
                            this.S0 = sb3.toString();
                            String str13 = "[" + this.S0 + "]";
                            this.S0 = str13;
                            this.E1.l(str13, 0);
                            this.S0 = "";
                            this.f21016t++;
                        } else {
                            sb3 = new StringBuilder();
                            sb3.append(this.S0);
                        }
                        sb3.append(str7);
                        sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                        str8 = "table";
                        sb3.append(d0.encodeJSON(str8));
                        sb3.append(str5);
                        this.S0 = sb3.toString();
                        String str132 = "[" + this.S0 + "]";
                        this.S0 = str132;
                        this.E1.l(str132, 0);
                        this.S0 = "";
                        this.f21016t++;
                    }
                    this.f21019u = 1;
                    while (this.f21019u <= this.A1.size()) {
                        h2.p pVar3 = this.A1;
                        pVar3.D((SdtSDTFichaTecnica_SDTFichaTecnicaItem) pVar3.elementAt(this.f21019u - 1));
                        if (d0.strcmp(this.I0, "LC") == 0) {
                            this.M = "AttNaranjaD1";
                            sb2 = new StringBuilder();
                            sb2.append(this.S0);
                            sb2.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                            sb2.append("[\"Ctltitulo\",\"Class\",\"");
                            str6 = this.M;
                        } else if (d0.strcmp(this.I0, "F") == 0) {
                            this.N = "AttVerde1";
                            sb2 = new StringBuilder();
                            sb2.append(this.S0);
                            sb2.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                            sb2.append("[\"Ctltitulo\",\"Class\",\"");
                            str6 = this.N;
                        } else if (d0.strcmp(this.I0, "CM") == 0) {
                            this.O = "AttVino1";
                            sb2 = new StringBuilder();
                            sb2.append(this.S0);
                            sb2.append(d0.strcmp(this.S0, "") == 0 ? "" : str3);
                            sb2.append("[\"Ctltitulo\",\"Class\",\"");
                            str6 = this.O;
                        } else {
                            String str14 = "[" + this.S0 + "]";
                            this.S0 = str14;
                            this.F1.l(str14, 0);
                            this.S0 = "";
                            this.f21019u++;
                        }
                        sb2.append(d0.encodeJSON(str6));
                        sb2.append(str5);
                        this.S0 = sb2.toString();
                        String str142 = "[" + this.S0 + "]";
                        this.S0 = str142;
                        this.F1.l(str142, 0);
                        this.S0 = "";
                        this.f21019u++;
                    }
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_arr_sdt_producto_imagen(this.D1.Z(false));
                    this.D1.clear();
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtlistas(this.E1.Z(false));
                    this.E1.clear();
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtfichatecnica(this.F1.Z(false));
                    this.F1.clear();
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Arr_sdt_producto_imagen(this.G1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtproducto(this.P1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtatributovalor(this.I1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtsugerenciabusqueda(this.L1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistas(this.K1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtfichatecnica(this.A1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistaarticulotimbres(this.J1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Totalarticulos(this.f21022v);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sucursalnombre(this.T0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion(this.f20994l1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion_gxi(this.O0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Importetotal(this.F);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Titulo(this.U0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdt_ctrlarticulo(this.M1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Campobusqueda(this.B0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Descripcionmensaje(this.V0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajetitulo(this.W0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajedescripcion(this.X0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Nombrelista(this.Y0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1(this.f21006p1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1_gxi(this.Z0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2(this.f21009q1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2_gxi(this.f20968a1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3(this.f21012r1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3_gxi(this.f20970b1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4(this.f21015s1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4_gxi(this.f20972c1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timer(this.f21025w);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Monedero(this.f20974d1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbresrestantes(this.f21001o);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbrescanjeados(this.f21004p);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulodescripcion(this.f20976e1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulomarca(this.f20978f1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timercarrito(this.f21028x);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso(this.f21018t1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso_gxi(this.f20980g1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion(this.f21021u1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion_gxi(this.f20982h1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Menuseccion(this.J0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Origen(this.G);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Paginabusqueda(this.f20986j);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Palabrabuscar(this.C0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ordenenviar(this.D0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Rangoprecio(this.V);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Min(this.D);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Max(this.E);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentoid(this.E0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentonombre(this.F0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clienteid(this.f21034z);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pgmname(this.I);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Formatoseleccionado(this.I0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Autbinw(this.G0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Succid(this.f21007q);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Smartdevicetype(this.f20983i);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pedidoid(this.B);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carritoid(this.f21031y);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Escarritovacio(this.f20967a0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulostimbresjson(this.L0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Tiempoejecucion(this.C);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Artresurtidoautomatico(this.f20979g0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clasepromociontimbres(this.f20985i1);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Listaid(this.f20992l);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Texto(this.M0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Icono(this.f20998n);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Time(this.P);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Envioexpres(this.Z);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Contadoexpress(this.f20989k);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ismsi(this.f20969b0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carticuloean(this.K0);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Cdepartamentoid(this.A);
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdynprop("[ " + this.N0 + " ]");
                    this.N0 = "";
                    this.T1.setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdyncall("[ " + this.f20988j1 + " ]");
                    this.f20988j1 = "";
                    this.C1.c(this.H + "gxvar_Isprimercaso", d0.booltostr(this.X));
                    this.C1.setObject(this.H + "gxvar_Sdtproducto", this.P1);
                    this.C1.c(this.H + str, d0.booltostr(this.f20979g0));
                    this.C1.c(this.H + "gxvar_Flechaseleccion", this.O0);
                    this.C1.setObject(this.H + "gxvar_Sdtlistas", this.K1);
                    this.C1.setObject(this.H + "gxvar_Sdtatributovalor", this.I1);
                    this.C1.setObject(this.H + str4, this.G1);
                    k();
                }
                this.f20981h0 = z10;
                k();
            }
            StringBuilder sb24 = new StringBuilder();
            sb24.append(this.N0);
            sb24.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
            sb24.append("[\"Component_accordeon\",\"Object\",\"sd:sdinfoaccordeon?");
            sb24.append(d0.URLEncode(d0.rtrim(this.P1.getgxTv_SdtSDTProducto_Artean())));
            sb24.append(",");
            sb24.append(d0.URLEncode(d0.ltrim(d0.str(this.P1.getgxTv_SdtSDTProducto_Departamentoid(), 10, 0))));
            sb24.append(str5);
            this.N0 = sb24.toString();
            StringBuilder sb25 = new StringBuilder();
            sb25.append(this.N0);
            sb25.append(d0.strcmp(this.N0, "") == 0 ? "" : str3);
            sb25.append("[\"Cmpntsugeridos\",\"Object\",\"sd:compsugeridosart?");
            sb25.append(d0.URLEncode(d0.booltostr(false)));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.ltrim(d0.str(this.P1.getgxTv_SdtSDTProducto_Departamentoid(), 10, 0))));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.rtrim(this.P1.getgxTv_SdtSDTProducto_Artean())));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.rtrim(this.I0)));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.ltrim(d0.str(this.f21007q, 8, 0))));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.rtrim(d0.str(this.f21034z, 10, 0))));
            sb25.append(",");
            sb25.append(d0.URLEncode(d0.rtrim(this.L0)));
            sb25.append(str5);
            this.N0 = sb25.toString();
        }
        z10 = true;
        j();
        if (!this.f20981h0) {
        }
        this.f20981h0 = z10;
        k();
    }
}
