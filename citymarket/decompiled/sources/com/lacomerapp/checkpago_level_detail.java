package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.common.SdtLog;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes3.dex */
public final class checkpago_level_detail extends y implements b2.g {
    private int A;
    private String A0;
    private String A1;
    private String A2;
    private String A3;
    private String A4;
    private int B;
    private String B0;
    private String B1;
    private String B2;
    private String B3;
    private String B4;
    private int C;
    private String[] C0;
    private String C1;
    private String C2;
    private String C3;
    private String C4;
    private int D;
    private Date D0;
    private String D1;
    private String D2;
    private String D3;
    private String D4;
    private int E;
    private boolean E0;
    private String E1;
    private String E2;
    private String E3;
    private String E4;
    private int F;
    private boolean F0;
    private String F1;
    private String F2;
    private String F3;
    private String F4;
    private int G;
    private boolean G0;
    private String G1;
    private String G2;
    private String G3;
    private String G4;
    private int H;
    private boolean H0;
    private String H1;
    private String H2;
    private String H3;
    private String H4;
    private int I;
    private boolean I0;
    private String I1;
    private String I2;
    private String I3;
    private String I4;
    private long J;
    private boolean J0;
    private String J1;
    private String J2;
    private String J3;
    private String J4;
    private long K;
    private boolean K0;
    private String K1;
    private String K2;
    private String K3;
    private String K4;
    private long L;
    private boolean L0;
    private String L1;
    private String L2;
    private String L3;
    private String L4;
    private long M;
    private boolean M0;
    private String M1;
    private String M2;
    private String M3;
    private String M4;
    private long N;
    private boolean N0;
    private String N1;
    private String N2;
    private String N3;
    private String N4;
    private BigDecimal O;
    private boolean O0;
    private String O1;
    private String O2;
    private String O3;
    private String O4;
    private BigDecimal P;
    private boolean P0;
    private String P1;
    private String P2;
    private String P3;
    private String P4;
    private BigDecimal Q;
    private boolean Q0;
    private String Q1;
    private String Q2;
    private String Q3;
    private String Q4;
    private BigDecimal R;
    private boolean R0;
    private String R1;
    private String R2;
    private String R3;
    private String R4;
    private BigDecimal S;
    private boolean S0;
    private String S1;
    private String S2;
    private String S3;
    private b2.h S4;
    private BigDecimal T;
    private boolean T0;
    private String T1;
    private String T2;
    private String T3;
    private b2.h T4;
    private BigDecimal U;
    private boolean U0;
    private String U1;
    private String U2;
    private String U3;
    private b2.d U4;
    private BigDecimal V;
    private boolean V0;
    private String V1;
    private String V2;
    private String V3;
    private h2.p V4;
    private BigDecimal W;
    private boolean W0;
    private String W1;
    private String W2;
    private String W3;
    private h2.p W4;
    private BigDecimal X;
    private boolean X0;
    private String X1;
    private String X2;
    private String X3;
    private h2.p X4;
    private BigDecimal Y;
    private boolean Y0;
    private String Y1;
    private String Y2;
    private String Y3;
    private SdtCheckPago_Level_DetailSdt[] Y4;
    private BigDecimal Z;
    private boolean Z0;
    private String Z1;
    private String Z2;
    private String Z3;
    private b2.b Z4;

    /* renamed from: a0, reason: collision with root package name */
    private BigDecimal f17608a0;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f17609a1;

    /* renamed from: a2, reason: collision with root package name */
    private String f17610a2;

    /* renamed from: a3, reason: collision with root package name */
    private String f17611a3;

    /* renamed from: a4, reason: collision with root package name */
    private String f17612a4;

    /* renamed from: a5, reason: collision with root package name */
    private b0 f17613a5;

    /* renamed from: b0, reason: collision with root package name */
    private BigDecimal f17614b0;

    /* renamed from: b1, reason: collision with root package name */
    private boolean f17615b1;

    /* renamed from: b2, reason: collision with root package name */
    private String f17616b2;

    /* renamed from: b3, reason: collision with root package name */
    private String f17617b3;

    /* renamed from: b4, reason: collision with root package name */
    private String f17618b4;

    /* renamed from: b5, reason: collision with root package name */
    private b0 f17619b5;

    /* renamed from: c0, reason: collision with root package name */
    private BigDecimal[] f17620c0;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f17621c1;

    /* renamed from: c2, reason: collision with root package name */
    private String f17622c2;

    /* renamed from: c3, reason: collision with root package name */
    private String f17623c3;

    /* renamed from: c4, reason: collision with root package name */
    private String f17624c4;

    /* renamed from: c5, reason: collision with root package name */
    private b0 f17625c5;

    /* renamed from: d0, reason: collision with root package name */
    private String f17626d0;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f17627d1;

    /* renamed from: d2, reason: collision with root package name */
    private String f17628d2;

    /* renamed from: d3, reason: collision with root package name */
    private String f17629d3;

    /* renamed from: d4, reason: collision with root package name */
    private String f17630d4;

    /* renamed from: d5, reason: collision with root package name */
    private b0 f17631d5;

    /* renamed from: e0, reason: collision with root package name */
    private String f17632e0;

    /* renamed from: e1, reason: collision with root package name */
    private boolean f17633e1;

    /* renamed from: e2, reason: collision with root package name */
    private String f17634e2;

    /* renamed from: e3, reason: collision with root package name */
    private String f17635e3;

    /* renamed from: e4, reason: collision with root package name */
    private String f17636e4;

    /* renamed from: e5, reason: collision with root package name */
    private b0 f17637e5;

    /* renamed from: f0, reason: collision with root package name */
    private String f17638f0;

    /* renamed from: f1, reason: collision with root package name */
    private boolean f17639f1;

    /* renamed from: f2, reason: collision with root package name */
    private String f17640f2;

    /* renamed from: f3, reason: collision with root package name */
    private String f17641f3;

    /* renamed from: f4, reason: collision with root package name */
    private String f17642f4;

    /* renamed from: f5, reason: collision with root package name */
    private b0 f17643f5;

    /* renamed from: g0, reason: collision with root package name */
    private String f17644g0;

    /* renamed from: g1, reason: collision with root package name */
    private boolean[] f17645g1;

    /* renamed from: g2, reason: collision with root package name */
    private String f17646g2;

    /* renamed from: g3, reason: collision with root package name */
    private String f17647g3;

    /* renamed from: g4, reason: collision with root package name */
    private String f17648g4;

    /* renamed from: g5, reason: collision with root package name */
    private h2.p f17649g5;

    /* renamed from: h0, reason: collision with root package name */
    private String f17650h0;

    /* renamed from: h1, reason: collision with root package name */
    private String f17651h1;

    /* renamed from: h2, reason: collision with root package name */
    private String f17652h2;

    /* renamed from: h3, reason: collision with root package name */
    private String f17653h3;

    /* renamed from: h4, reason: collision with root package name */
    private String f17654h4;

    /* renamed from: h5, reason: collision with root package name */
    private h2.p f17655h5;

    /* renamed from: i, reason: collision with root package name */
    private byte f17656i;

    /* renamed from: i0, reason: collision with root package name */
    private String f17657i0;

    /* renamed from: i1, reason: collision with root package name */
    private String f17658i1;

    /* renamed from: i2, reason: collision with root package name */
    private String f17659i2;

    /* renamed from: i3, reason: collision with root package name */
    private String f17660i3;

    /* renamed from: i4, reason: collision with root package name */
    private String f17661i4;

    /* renamed from: i5, reason: collision with root package name */
    private h2.p[] f17662i5;

    /* renamed from: j, reason: collision with root package name */
    private short f17663j;

    /* renamed from: j0, reason: collision with root package name */
    private String f17664j0;

    /* renamed from: j1, reason: collision with root package name */
    private String f17665j1;

    /* renamed from: j2, reason: collision with root package name */
    private String f17666j2;

    /* renamed from: j3, reason: collision with root package name */
    private String f17667j3;

    /* renamed from: j4, reason: collision with root package name */
    private String f17668j4;

    /* renamed from: j5, reason: collision with root package name */
    private h2.p f17669j5;

    /* renamed from: k, reason: collision with root package name */
    private short f17670k;

    /* renamed from: k0, reason: collision with root package name */
    private String f17671k0;

    /* renamed from: k1, reason: collision with root package name */
    private String f17672k1;

    /* renamed from: k2, reason: collision with root package name */
    private String f17673k2;

    /* renamed from: k3, reason: collision with root package name */
    private String f17674k3;

    /* renamed from: k4, reason: collision with root package name */
    private String f17675k4;

    /* renamed from: k5, reason: collision with root package name */
    private SdtPagoBanderasOn f17676k5;

    /* renamed from: l, reason: collision with root package name */
    private short f17677l;

    /* renamed from: l0, reason: collision with root package name */
    private String[] f17678l0;

    /* renamed from: l1, reason: collision with root package name */
    private String f17679l1;

    /* renamed from: l2, reason: collision with root package name */
    private String f17680l2;

    /* renamed from: l3, reason: collision with root package name */
    private String f17681l3;

    /* renamed from: l4, reason: collision with root package name */
    private String f17682l4;

    /* renamed from: l5, reason: collision with root package name */
    private SdtPagoBanderasOn f17683l5;

    /* renamed from: m, reason: collision with root package name */
    private short f17684m;

    /* renamed from: m0, reason: collision with root package name */
    private String[] f17685m0;

    /* renamed from: m1, reason: collision with root package name */
    private String f17686m1;

    /* renamed from: m2, reason: collision with root package name */
    private String f17687m2;

    /* renamed from: m3, reason: collision with root package name */
    private String f17688m3;

    /* renamed from: m4, reason: collision with root package name */
    private String f17689m4;

    /* renamed from: m5, reason: collision with root package name */
    private SdtPagoBanderasOn[] f17690m5;

    /* renamed from: n, reason: collision with root package name */
    private short f17691n;

    /* renamed from: n0, reason: collision with root package name */
    private String[] f17692n0;

    /* renamed from: n1, reason: collision with root package name */
    private String f17693n1;

    /* renamed from: n2, reason: collision with root package name */
    private String f17694n2;

    /* renamed from: n3, reason: collision with root package name */
    private String f17695n3;

    /* renamed from: n4, reason: collision with root package name */
    private String f17696n4;

    /* renamed from: n5, reason: collision with root package name */
    private SdtInfoEdicionPedido f17697n5;

    /* renamed from: o, reason: collision with root package name */
    private short f17698o;

    /* renamed from: o0, reason: collision with root package name */
    private String[] f17699o0;

    /* renamed from: o1, reason: collision with root package name */
    private String f17700o1;

    /* renamed from: o2, reason: collision with root package name */
    private String f17701o2;

    /* renamed from: o3, reason: collision with root package name */
    private String f17702o3;

    /* renamed from: o4, reason: collision with root package name */
    private String f17703o4;

    /* renamed from: o5, reason: collision with root package name */
    private SdtsdtWallets_sdtWalletsItem f17704o5;

    /* renamed from: p, reason: collision with root package name */
    private short f17705p;

    /* renamed from: p0, reason: collision with root package name */
    private String[] f17706p0;

    /* renamed from: p1, reason: collision with root package name */
    private String f17707p1;

    /* renamed from: p2, reason: collision with root package name */
    private String f17708p2;

    /* renamed from: p3, reason: collision with root package name */
    private String f17709p3;

    /* renamed from: p4, reason: collision with root package name */
    private String f17710p4;

    /* renamed from: p5, reason: collision with root package name */
    private SdtSDT_Mone_ConsultarDatos f17711p5;

    /* renamed from: q, reason: collision with root package name */
    private short f17712q;

    /* renamed from: q0, reason: collision with root package name */
    private String f17713q0;

    /* renamed from: q1, reason: collision with root package name */
    private String f17714q1;

    /* renamed from: q2, reason: collision with root package name */
    private String f17715q2;

    /* renamed from: q3, reason: collision with root package name */
    private String f17716q3;

    /* renamed from: q4, reason: collision with root package name */
    private String f17717q4;

    /* renamed from: q5, reason: collision with root package name */
    private SdtsdtPromocionCliente f17718q5;

    /* renamed from: r, reason: collision with root package name */
    private short f17719r;

    /* renamed from: r0, reason: collision with root package name */
    private String f17720r0;

    /* renamed from: r1, reason: collision with root package name */
    private String f17721r1;

    /* renamed from: r2, reason: collision with root package name */
    private String f17722r2;

    /* renamed from: r3, reason: collision with root package name */
    private String f17723r3;

    /* renamed from: r4, reason: collision with root package name */
    private String f17724r4;

    /* renamed from: r5, reason: collision with root package name */
    private SdtSDTTarjeta f17725r5;

    /* renamed from: s, reason: collision with root package name */
    private short f17726s;

    /* renamed from: s0, reason: collision with root package name */
    private String f17727s0;

    /* renamed from: s1, reason: collision with root package name */
    private String f17728s1;

    /* renamed from: s2, reason: collision with root package name */
    private String f17729s2;

    /* renamed from: s3, reason: collision with root package name */
    private String f17730s3;

    /* renamed from: s4, reason: collision with root package name */
    private String f17731s4;

    /* renamed from: s5, reason: collision with root package name */
    private SdtSDTTarjetaPrincipal f17732s5;

    /* renamed from: t, reason: collision with root package name */
    private short f17733t;

    /* renamed from: t0, reason: collision with root package name */
    private String f17734t0;

    /* renamed from: t1, reason: collision with root package name */
    private String f17735t1;

    /* renamed from: t2, reason: collision with root package name */
    private String f17736t2;

    /* renamed from: t3, reason: collision with root package name */
    private String f17737t3;

    /* renamed from: t4, reason: collision with root package name */
    private String f17738t4;

    /* renamed from: t5, reason: collision with root package name */
    private SdtCheckPago_Level_DetailSdt f17739t5;

    /* renamed from: u, reason: collision with root package name */
    private short f17740u;

    /* renamed from: u0, reason: collision with root package name */
    private String f17741u0;

    /* renamed from: u1, reason: collision with root package name */
    private String f17742u1;

    /* renamed from: u2, reason: collision with root package name */
    private String f17743u2;

    /* renamed from: u3, reason: collision with root package name */
    private String f17744u3;

    /* renamed from: u4, reason: collision with root package name */
    private String f17745u4;

    /* renamed from: v, reason: collision with root package name */
    private short f17746v;

    /* renamed from: v0, reason: collision with root package name */
    private String f17747v0;

    /* renamed from: v1, reason: collision with root package name */
    private String f17748v1;

    /* renamed from: v2, reason: collision with root package name */
    private String f17749v2;

    /* renamed from: v3, reason: collision with root package name */
    private String f17750v3;

    /* renamed from: v4, reason: collision with root package name */
    private String f17751v4;

    /* renamed from: w, reason: collision with root package name */
    private short f17752w;

    /* renamed from: w0, reason: collision with root package name */
    private String f17753w0;

    /* renamed from: w1, reason: collision with root package name */
    private String f17754w1;

    /* renamed from: w2, reason: collision with root package name */
    private String f17755w2;

    /* renamed from: w3, reason: collision with root package name */
    private String f17756w3;

    /* renamed from: w4, reason: collision with root package name */
    private String f17757w4;

    /* renamed from: x, reason: collision with root package name */
    private short f17758x;

    /* renamed from: x0, reason: collision with root package name */
    private String f17759x0;

    /* renamed from: x1, reason: collision with root package name */
    private String f17760x1;

    /* renamed from: x2, reason: collision with root package name */
    private String f17761x2;

    /* renamed from: x3, reason: collision with root package name */
    private String f17762x3;

    /* renamed from: x4, reason: collision with root package name */
    private String f17763x4;

    /* renamed from: y, reason: collision with root package name */
    private short[] f17764y;

    /* renamed from: y0, reason: collision with root package name */
    private String f17765y0;

    /* renamed from: y1, reason: collision with root package name */
    private String f17766y1;

    /* renamed from: y2, reason: collision with root package name */
    private String f17767y2;

    /* renamed from: y3, reason: collision with root package name */
    private String f17768y3;

    /* renamed from: y4, reason: collision with root package name */
    private String f17769y4;

    /* renamed from: z, reason: collision with root package name */
    private int f17770z;

    /* renamed from: z0, reason: collision with root package name */
    private String[] f17771z0;

    /* renamed from: z1, reason: collision with root package name */
    private String f17772z1;

    /* renamed from: z2, reason: collision with root package name */
    private String f17773z2;

    /* renamed from: z3, reason: collision with root package name */
    private String f17774z3;

    /* renamed from: z4, reason: collision with root package name */
    private String f17775z4;

    public checkpago_level_detail(int i10) {
        super(i10, new u0(checkpago_level_detail.class), "");
    }

    private void r(String str, boolean z10, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str6, String str7, String str8, long j10, String str9, long j11, BigDecimal bigDecimal3, int i10, boolean z11, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, BigDecimal bigDecimal4, String str21, int i11, SdtCheckPago_Level_DetailSdt[] sdtCheckPago_Level_DetailSdtArr) {
        this.f17651h1 = str;
        this.E0 = z10;
        this.f17658i1 = str2;
        this.f17665j1 = str3;
        this.f17672k1 = str4;
        this.f17679l1 = str5;
        this.O = bigDecimal;
        this.P = bigDecimal2;
        this.f17686m1 = str6;
        this.f17693n1 = str7;
        this.f17700o1 = str8;
        this.J = j10;
        this.f17707p1 = str9;
        this.K = j11;
        this.Q = bigDecimal3;
        this.f17770z = i10;
        this.F0 = z11;
        this.f17714q1 = str10;
        this.f17721r1 = str11;
        this.f17728s1 = str12;
        this.f17735t1 = str13;
        this.f17742u1 = str14;
        this.f17748v1 = str15;
        this.f17754w1 = str16;
        this.f17760x1 = str17;
        this.f17766y1 = str18;
        this.f17626d0 = str19;
        this.f17772z1 = str20;
        this.R = bigDecimal4;
        this.A1 = str21;
        this.A = i11;
        this.Y4 = sdtCheckPago_Level_DetailSdtArr;
        s();
        t();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal bigDecimal = h2.k.f28513a;
        SdtCheckPago_Level_DetailSdt[] sdtCheckPago_Level_DetailSdtArr = {new SdtCheckPago_Level_DetailSdt()};
        q(hVar.k("MNAyudaImgUrl"), d0.boolval(hVar.k("MostrarMonedero")), hVar.k("AutBinW"), hVar.k("FormatoSeleccionado"), hVar.k("Ahorro"), hVar.k("Monedero"), h2.k.f(hVar.k("SubTotal")), h2.k.f(hVar.k("TotalPedido")), hVar.k("vartipoEntrega"), hVar.k("MenuSeccionSel"), hVar.k("strClieId"), d0.lval(hVar.k("ClienteId")), hVar.k("ReservaGranel"), d0.lval(hVar.k("CarritoId")), h2.k.f(hVar.k("Total")), (int) d0.lval(hVar.k("SucursalId")), d0.boolval(hVar.k("Temp_ExitoTarjeta")), hVar.k("SecureTknJSON"), hVar.k("UsuariosJSON"), hVar.k("PromoIdJSON"), hVar.k("ServiciosJson"), hVar.k("TokenRestric"), hVar.k("PAGOCOMBI_MSG1"), hVar.k("PAGOCOMBI_MSG2"), hVar.k("PAGOCOMBI_MSG3"), hVar.k("PAGOCOMBI_PAR1"), hVar.k("COMBI_ACTIVO"), hVar.k("COMBI_MONTO"), h2.k.f(hVar.k("CostoEnvio")), hVar.k("PromocionesJson"), (int) d0.lval(hVar.k("gxid")), sdtCheckPago_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "CheckPago_Level_Detail", null);
        SdtCheckPago_Level_DetailSdt sdtCheckPago_Level_DetailSdt = sdtCheckPago_Level_DetailSdtArr[0];
        if (sdtCheckPago_Level_DetailSdt != null) {
            sdtCheckPago_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.R0 = false;
        String str = this.X3;
        this.A4 = str;
        String str2 = this.Q1;
        this.G2 = str2;
        this.B4 = str;
        this.H2 = str2;
        this.C4 = str;
        this.I2 = str2;
        this.D4 = str;
        this.J2 = str2;
        this.E4 = str;
        this.K2 = str2;
        this.F4 = str;
        this.Q2 = str2;
        this.G4 = str;
        this.R2 = str2;
        this.H4 = str;
        this.M2 = str2;
        this.I4 = str;
        this.S2 = str2;
        this.J4 = str;
        this.L2 = str2;
        this.K4 = str;
        this.P2 = str2;
        this.L4 = str;
        this.O2 = str2;
        this.M4 = str;
        this.N2 = str2;
        short s10 = this.f17684m;
        if (s10 == 5) {
            this.A4 = this.Y3;
            this.G2 = this.R1;
            return;
        }
        if (s10 == 6) {
            this.D4 = this.Y3;
            this.J2 = this.R1;
            return;
        }
        if (s10 == 7) {
            this.C4 = this.Y3;
            this.I2 = this.R1;
            return;
        }
        if (s10 == 15) {
            this.B4 = this.Y3;
            this.H2 = this.R1;
            return;
        }
        if (s10 == 8) {
            return;
        }
        if (s10 == 1) {
            this.G4 = this.Y3;
            this.R2 = this.R1;
            return;
        }
        if (s10 == 2) {
            this.I4 = this.Y3;
            this.S2 = this.R1;
            return;
        }
        if (s10 == 3) {
            this.I4 = str;
            this.S2 = str2;
            this.H4 = this.Y3;
            this.M2 = this.R1;
            return;
        }
        if (s10 == 4) {
            return;
        }
        if (s10 == 9) {
            this.J4 = this.Y3;
            this.L2 = this.R1;
            return;
        }
        if (s10 == 10) {
            this.E4 = this.Y3;
            this.K2 = this.R1;
            return;
        }
        if (s10 == 11) {
            this.F4 = this.Y3;
            this.Q2 = this.R1;
            return;
        }
        if (s10 == 12) {
            this.K4 = this.Y3;
            this.P2 = this.R1;
        } else if (s10 == 13) {
            this.L4 = this.Y3;
            this.O2 = this.R1;
        } else if (s10 == 17) {
            this.M4 = this.Y3;
            this.N2 = this.R1;
        }
    }

    public void j() {
        StringBuilder sb2;
        String str;
        this.R0 = false;
        if (this.S0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.V1);
            sb3.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb3.append("[\"Mensajesalerta_tablecontinuar\",\"Visible\",\"False\"]");
            this.V1 = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.V1);
            sb4.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb4.append("[\"Mensajesalerta_tableopcionmultiple\",\"Visible\",\"True\"]");
            this.V1 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.V1);
            sb5.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb5.append("[\"Mensajesalerta_opconfirmar\",\"Visible\",\"True\"]");
            this.V1 = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.V1);
            sb6.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb6.append("[\"Mensajesalerta_opcancelar\",\"Visible\",\"True\"]");
            this.V1 = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.V1);
            sb7.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb7.append("[\"Mensajesalerta_opconfirmar\",\"Caption\",\"");
            sb7.append(d0.encodeJSON(this.E2));
            sb7.append("\"]");
            this.V1 = sb7.toString();
            sb2 = new StringBuilder();
            sb2.append(this.V1);
            sb2.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb2.append("[\"Mensajesalerta_opcancelar\",\"Caption\",\"");
            str = this.B3;
        } else {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.V1);
            sb8.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb8.append("[\"Mensajesalerta_tableopcionmultiple\",\"Visible\",\"False\"]");
            this.V1 = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.V1);
            sb9.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb9.append("[\"Mensajesalerta_tablecontinuar\",\"Visible\",\"True\"]");
            this.V1 = sb9.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.V1);
            sb10.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb10.append("[\"Mensajesalerta_continuar\",\"Visible\",\"True\"]");
            this.V1 = sb10.toString();
            sb2 = new StringBuilder();
            sb2.append(this.V1);
            sb2.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb2.append("[\"Mensajesalerta_continuar\",\"Caption\",\"");
            str = this.E2;
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.V1 = sb2.toString();
        StringBuilder sb11 = new StringBuilder();
        sb11.append(this.V1);
        sb11.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
        sb11.append("[\"Mensajesalerta\",\"Visible\",\"True\"]");
        this.V1 = sb11.toString();
    }

    public void k() {
        this.R0 = false;
        String str = this.f17742u1;
        this.A0 = str;
        this.C0[0] = str;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.C0);
        String str2 = this.C0[0];
        this.A0 = str2;
        this.f17742u1 = str2;
        this.f17662i5[0] = this.f17655h5;
        this.f17645g1[0] = this.f17621c1;
        new servobtenerpromocionesconcodigo(this.f28598a, this.f28599b).j(this.f17658i1, this.f17742u1, this.J, this.A1, this.f17662i5, this.f17645g1);
        this.f17655h5 = this.f17662i5[0];
        this.f17621c1 = this.f17645g1[0];
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.V1);
        sb2.append(d0.strcmp(this.V1, "") != 0 ? ", " : "");
        sb2.append("[\"Tableenviogratisicono\",\"Visible\",\"");
        sb2.append(d0.encodeJSON(d0.booltostr(this.f17621c1)));
        sb2.append("\"]");
        this.V1 = sb2.toString();
    }

    public void l() {
        StringBuilder sb2;
        String str;
        this.R0 = false;
        this.X0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Bonbiootp();
        this.X = this.f17676k5.getgxTv_SdtPagoBanderasOn_Bonpagomin();
        this.f17627d1 = false;
        new SdtClientStorage(this.f28598a, this.f28599b).l("SendBioOTP");
        String str2 = this.f17742u1;
        this.A0 = str2;
        this.C0[0] = str2;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.C0);
        String str3 = this.C0[0];
        this.A0 = str3;
        this.f17742u1 = str3;
        b2.h m10 = b2.a.f5233a.m();
        this.S4 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
        this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
        this.S4.b("2", d0.trim(this.f17700o1));
        this.C0[0] = this.D3;
        b2.h c10 = b2.a.f5233a.c("consultabonicli", this.S4);
        this.T4 = c10;
        if (c10 != null) {
            this.D3 = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        new SdtClientStorage(this.f28598a, this.f28599b).m("BoniId", this.D3);
        this.Y2 = this.D3;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.V1);
        sb3.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
        sb3.append("[\"Txtayudaboni\",\"Caption\",\"");
        sb3.append(d0.encodeJSON("Si quieres cambiar el número de bonificación, podrás realizarlo en la sección de mis datos."));
        sb3.append("\"]");
        this.V1 = sb3.toString();
        if (d0.strcmp("", this.Y2) == 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.V1);
            sb4.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb4.append("[\"Tablepagoboni1\",\"Visible\",\"False\"]");
            this.V1 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.V1);
            sb5.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb5.append("[\"Tablepagoboni2\",\"Visible\",\"False\"]");
            this.V1 = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.V1);
            sb6.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb6.append("[\"Tablepagoboni3\",\"Visible\",\"False\"]");
            this.V1 = sb6.toString();
            sb2 = new StringBuilder();
            sb2.append(this.V1);
            sb2.append(d0.strcmp(this.V1, "") != 0 ? ", " : "");
            str = "[\"Tablepagoboni4\",\"Visible\",\"False\"]";
        } else {
            if (this.N0) {
                String str4 = this.E3;
                this.A0 = str4;
                this.C0[0] = str4;
                new lpem_001e(this.f28598a, this.f28599b).j(this.Y2, this.C0);
                String str5 = this.C0[0];
                this.A0 = str5;
                this.E3 = str5;
                b2.h m11 = b2.a.f5233a.m();
                this.S4 = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
                this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
                this.S4.b("2", d0.trim(d0.str(this.J, 10, 0)));
                this.S4.b("3", d0.trim(this.E3));
                this.f17620c0[0] = this.T;
                this.C0[0] = this.W2;
                this.f17645g1[0] = this.Y0;
                b2.h c11 = b2.a.f5233a.c("prc_consultarsaldobonificacion", this.S4);
                this.T4 = c11;
                if (c11 != null) {
                    this.T = h2.k.f(c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                    this.W2 = this.T4.k("2");
                    this.Y0 = d0.boolval(this.T4.k("3"));
                }
            }
            this.T2 = "XXXXXXXXXXXX" + d0.substring(this.Y2, 13, 4);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.V1);
            sb7.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb7.append("[\"Tablepagoboni1\",\"Visible\",\"True\"]");
            this.V1 = sb7.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.V1);
            sb8.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb8.append("[\"Tablepagoboni2\",\"Visible\",\"True\"]");
            this.V1 = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.V1);
            sb9.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb9.append("[\"Tablepagoboni3\",\"Visible\",\"True\"]");
            this.V1 = sb9.toString();
            sb2 = new StringBuilder();
            sb2.append(this.V1);
            sb2.append(d0.strcmp(this.V1, "") != 0 ? ", " : "");
            str = "[\"Tablepagoboni4\",\"Visible\",\"True\"]";
        }
        sb2.append(str);
        this.V1 = sb2.toString();
    }

    public void m() {
        SdtsdtWallets_sdtWalletsItem sdtsdtWallets_sdtWalletsItem;
        this.R0 = false;
        this.f17633e1 = this.W0;
        b2.h m10 = b2.a.f5233a.m();
        this.S4 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("P_BBVA_C1"));
        this.f17645g1[0] = this.f17633e1;
        b2.h c10 = b2.a.f5233a.c("get_propiedadbool", this.S4);
        this.T4 = c10;
        if (c10 != null) {
            this.f17633e1 = d0.boolval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
        }
        boolean z10 = this.f17633e1;
        this.W0 = z10;
        if (!z10 || this.f17615b1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.V1);
            sb2.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb2.append("[\"Tablepagobbva\",\"Visible\",\"False\"]");
            this.V1 = sb2.toString();
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.V1);
        sb3.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
        sb3.append("[\"Tablepagobbva\",\"Visible\",\"True\"]");
        this.V1 = sb3.toString();
        this.C0[0] = this.V2;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("MSG_INIC_BBVA", this.C0);
        String[] strArr = this.C0;
        this.V2 = strArr[0];
        strArr[0] = this.F3;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("PUNTOSBBVAMONE_TIEMPO", this.C0);
        this.F3 = this.C0[0];
        this.f17691n = (short) d0.lval(r1);
        b2.h m11 = b2.a.f5233a.m();
        this.S4 = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
        this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
        this.S4.b("2", d0.trim(d0.str(this.J, 10, 0)));
        this.S4.b("3", d0.trim(this.f17665j1));
        this.C0[0] = this.X2;
        this.f17764y[0] = this.f17698o;
        this.f17771z0[0] = this.W2;
        this.f17645g1[0] = this.f17639f1;
        b2.h c11 = b2.a.f5233a.c("obtenermonederos", this.S4);
        this.T4 = c11;
        if (c11 != null) {
            this.X2 = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f17698o = (short) d0.lval(this.T4.k("2"));
            this.W2 = this.T4.k("3");
            this.f17639f1 = d0.boolval(this.T4.k("4"));
        }
        if (d0.strcmp("", this.X2) != 0) {
            this.f17649g5.H(this.X2, null);
        }
        if (this.Q0) {
            return;
        }
        if (this.f17649g5.size() > 1) {
            this.H = 1;
            while (this.H <= this.f17649g5.size()) {
                SdtsdtWallets_sdtWalletsItem sdtsdtWallets_sdtWalletsItem2 = (SdtsdtWallets_sdtWalletsItem) this.f17649g5.elementAt(this.H - 1);
                this.f17704o5 = sdtsdtWallets_sdtWalletsItem2;
                if (sdtsdtWallets_sdtWalletsItem2.getgxTv_SdtsdtWallets_sdtWalletsItem_Favorite() == 1) {
                    sdtsdtWallets_sdtWalletsItem = this.f17704o5;
                } else {
                    this.H++;
                }
            }
            return;
        }
        this.I = 1;
        if (1 > this.f17649g5.size()) {
            return;
        }
        sdtsdtWallets_sdtWalletsItem = (SdtsdtWallets_sdtWalletsItem) this.f17649g5.elementAt(this.I - 1);
        this.f17704o5 = sdtsdtWallets_sdtWalletsItem;
        this.f17679l1 = sdtsdtWallets_sdtWalletsItem.getgxTv_SdtsdtWallets_sdtWalletsItem_Number();
        this.Q0 = true;
    }

    public void n() {
        this.R0 = false;
        if (this.E0) {
            String str = this.f17742u1;
            this.A0 = str;
            this.C0[0] = str;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.C0);
            String str2 = this.C0[0];
            this.A0 = str2;
            this.f17742u1 = str2;
            b2.h m10 = b2.a.f5233a.m();
            this.S4 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
            this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
            this.S4.b("2", d0.trim(d0.str(this.K, 14, 0)));
            this.f17620c0[0] = this.R;
            b2.h c10 = b2.a.f5233a.c("prtotalcarrito", this.S4);
            this.T4 = c10;
            if (c10 != null) {
                this.R = h2.k.f(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
            }
            BigDecimal a02 = h2.g.a0(this.f17707p1, ".");
            this.Y = a02;
            this.Z = this.Q.add(a02).add(this.R);
            this.C0[0] = this.F3;
            new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("MonederoNIP_Monto", this.C0);
            this.F3 = this.C0[0];
            this.f17705p = (short) d0.lval(r1);
            this.G3 = "Ingrese número de monedero";
            String str3 = this.H3;
            this.A0 = str3;
            this.C0[0] = str3;
            new lservicio_001cadenacompatible(this.f28598a, this.f28599b).j("MonederoClienteSecure", true, this.C0);
            String[] strArr = this.C0;
            this.H3 = strArr[0];
            String str4 = this.f17742u1;
            this.A0 = str4;
            strArr[0] = str4;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.C0);
            String str5 = this.C0[0];
            this.A0 = str5;
            this.f17742u1 = str5;
            b2.h m11 = b2.a.f5233a.m();
            this.S4 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
            this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
            this.S4.b("2", d0.trim(this.H3));
            this.S4.b("3", d0.trim(d0.str(1L, 4, 0)));
            this.S4.b("4", d0.trim(d0.str(this.J, 10, 0)));
            String[] strArr2 = this.C0;
            String str6 = this.f17679l1;
            strArr2[0] = str6;
            this.S4.b("5", d0.trim(str6));
            this.f17645g1[0] = this.Q0;
            b2.h c11 = b2.a.f5233a.c("servconsultarmonedero", this.S4);
            this.T4 = c11;
            if (c11 != null) {
                this.f17679l1 = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.Q0 = d0.boolval(this.T4.k("2"));
            }
            if (this.Z.doubleValue() >= this.f17705p) {
                this.Z0 = true;
                this.G3 += " y NIP";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.V1);
                sb2.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbmonederosugerencia\",\"Caption\",\"");
                sb2.append(d0.encodeJSON("El NIP de tu monedero naranja corresponde a los 4 dígitos de la fecha de nacimiento proporcinada al registrar tu monedero, p.ej. 3112(ddmm)"));
                sb2.append("\"]");
                this.V1 = sb2.toString();
            } else {
                this.Z0 = false;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.V1);
            sb3.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb3.append("[\"&Fechanacimiento\",\"Visible\",\"");
            sb3.append(d0.encodeJSON(d0.booltostr(this.Z0)));
            sb3.append("\"]");
            this.V1 = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.V1);
            sb4.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb4.append("[\"Tablafechanacimiento\",\"Visible\",\"");
            sb4.append(d0.encodeJSON(d0.booltostr(this.Z0)));
            sb4.append("\"]");
            this.V1 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.V1);
            sb5.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb5.append("[\"Tbtitulomonedero\",\"Caption\",\"");
            sb5.append(d0.encodeJSON(this.G3));
            sb5.append("\"]");
            this.V1 = sb5.toString();
        }
        this.I3 = this.f17679l1;
        if (this.Q0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.V1);
        sb6.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
        sb6.append("[\"Tablaavisomonedero\",\"Visible\",\"True\"]");
        this.V1 = sb6.toString();
        this.B0 = "Tbl_Efectos_MostrarPopUp";
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.V1);
        sb7.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
        sb7.append("[\"Tablaavisomonedero\",\"Class\",\"");
        sb7.append(d0.encodeJSON(this.B0));
        sb7.append("\"]");
        this.V1 = sb7.toString();
    }

    public void o() {
        String strReplace;
        this.R0 = false;
        this.C0[0] = this.F3;
        new lpropiedad_001(this.f28598a, this.f28599b).j("ENABLE_LOGIN_BIO", false, this.C0);
        String str = this.C0[0];
        this.F3 = str;
        if (d0.strcmp(d0.trim(str), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) != 0) {
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_bio");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_bio_token");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_clieId");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_name");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_pass");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_email");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_email_mask");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_succId");
            new SdtClientStorage(this.f28598a, this.f28599b).l("lb_tipoAuth");
            return;
        }
        this.f17656i = (byte) 1;
        this.f17712q = (short) d0.lval(this.F3);
        this.f17719r = (short) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("lb_bio"), "."));
        this.J3 = new SdtClientStorage(this.f28598a, this.f28599b).k("lb_bio_desc");
        this.C0[0] = this.F3;
        new lpropiedad_001(this.f28598a, this.f28599b).j("AUTH_TITLE_BIO", false, this.C0);
        String str2 = this.C0[0];
        this.F3 = str2;
        this.Z2 = d0.strcmp("", str2) == 0 ? "Autorización biométrica" : d0.strReplace(this.F3, "@TipoBio", this.J3);
        this.C0[0] = this.F3;
        new lpropiedad_001(this.f28598a, this.f28599b).j("AUTH_DESC_BIO_2", false, this.C0);
        String str3 = this.C0[0];
        this.F3 = str3;
        if (d0.strcmp("", str3) == 0) {
            strReplace = "Valida tu " + this.J3 + " para confirmar operación.";
        } else {
            strReplace = d0.strReplace(this.F3, "@TipoBio", this.J3);
        }
        this.f17611a3 = strReplace;
    }

    protected void p() {
        this.Y4[0] = this.f17739t5;
        h();
        g();
    }

    public void q(String str, boolean z10, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str6, String str7, String str8, long j10, String str9, long j11, BigDecimal bigDecimal3, int i10, boolean z11, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, BigDecimal bigDecimal4, String str21, int i11, SdtCheckPago_Level_DetailSdt[] sdtCheckPago_Level_DetailSdtArr) {
        r(str, z10, str2, str3, str4, str5, bigDecimal, bigDecimal2, str6, str7, str8, j10, str9, j11, bigDecimal3, i10, z11, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, bigDecimal4, str21, i11, sdtCheckPago_Level_DetailSdtArr);
    }

    public void s() {
        this.f17739t5 = new SdtCheckPago_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17632e0 = "";
        this.Z4 = b2.a.f5233a.k();
        this.K3 = "";
        this.B1 = "";
        this.L3 = "";
        this.C1 = "";
        this.M3 = "";
        this.D1 = "";
        this.E1 = "";
        this.N3 = "";
        this.F1 = "";
        this.O3 = "";
        this.G1 = "";
        this.P3 = "";
        this.H1 = "";
        this.Q3 = "";
        this.I1 = "";
        this.R3 = "";
        this.J1 = "";
        this.S3 = "";
        this.K1 = "";
        this.L1 = "";
        this.T3 = "";
        this.M1 = "";
        this.U3 = "";
        this.N1 = "";
        this.V3 = "";
        this.O1 = "";
        this.W3 = "";
        this.P1 = "";
        this.X3 = "";
        this.Q1 = "";
        this.Y3 = "";
        this.R1 = "";
        this.Z3 = "";
        this.S1 = "";
        this.T1 = "";
        this.U1 = "";
        this.f17638f0 = "";
        this.V1 = "";
        this.f17644g0 = "";
        this.f17612a4 = "";
        this.W1 = "";
        this.f17618b4 = "";
        this.X1 = "";
        this.f17624c4 = "";
        this.Y1 = "";
        this.f17630d4 = "";
        this.Z1 = "";
        this.f17636e4 = "";
        this.f17610a2 = "";
        this.f17642f4 = "";
        this.f17616b2 = "";
        this.f17648g4 = "";
        this.f17622c2 = "";
        this.f17654h4 = "";
        this.f17628d2 = "";
        this.f17661i4 = "";
        this.f17634e2 = "";
        this.f17668j4 = "";
        this.f17640f2 = "";
        this.f17675k4 = "";
        this.f17646g2 = "";
        this.f17682l4 = "";
        this.f17652h2 = "";
        this.f17689m4 = "";
        this.f17659i2 = "";
        this.f17696n4 = "";
        this.f17666j2 = "";
        this.f17703o4 = "";
        this.f17673k2 = "";
        this.f17710p4 = "";
        this.f17680l2 = "";
        this.f17717q4 = "";
        this.f17687m2 = "";
        this.f17724r4 = "";
        this.f17694n2 = "";
        this.f17731s4 = "";
        this.f17701o2 = "";
        this.f17738t4 = "";
        this.f17708p2 = "";
        this.f17745u4 = "";
        this.f17715q2 = "";
        this.f17751v4 = "";
        this.f17722r2 = "";
        this.f17650h0 = "";
        this.f17657i0 = "";
        this.f17664j0 = "";
        this.f17671k0 = "";
        this.f17757w4 = "";
        this.f17729s2 = "";
        this.f17763x4 = "";
        this.f17736t2 = "";
        this.f17769y4 = "";
        this.f17743u2 = "";
        this.f17775z4 = "";
        this.f17749v2 = "";
        this.f17676k5 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
        this.f17683l5 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
        this.f17690m5 = new SdtPagoBanderasOn[1];
        this.f17755w2 = "";
        this.f17761x2 = "";
        this.f17767y2 = "";
        this.f17678l0 = new String[1];
        this.f17773z2 = "";
        this.f17685m0 = new String[1];
        this.A2 = "";
        this.f17692n0 = new String[1];
        this.f17699o0 = new String[1];
        this.B2 = "";
        this.f17706p0 = new String[1];
        this.C2 = "";
        this.D2 = "";
        this.f17725r5 = new SdtSDTTarjeta(this.f28598a, this.f28599b);
        this.f17669j5 = new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.f28598a);
        this.f17732s5 = new SdtSDTTarjetaPrincipal(this.f28598a, this.f28599b);
        this.f17718q5 = new SdtsdtPromocionCliente(this.f28598a, this.f28599b);
        this.E2 = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.S = bigDecimal;
        this.f17713q0 = "";
        this.T = bigDecimal;
        this.f17720r0 = "";
        this.U = bigDecimal;
        this.V = bigDecimal;
        this.W = bigDecimal;
        this.f17727s0 = "";
        this.F2 = "";
        this.f17734t0 = "";
        this.f17741u0 = "";
        this.f17747v0 = "";
        this.f17753w0 = "";
        this.f17759x0 = "";
        this.f17655h5 = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f17649g5 = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.G2 = "";
        this.H2 = "";
        this.I2 = "";
        this.J2 = "";
        this.K2 = "";
        this.L2 = "";
        this.M2 = "";
        this.N2 = "";
        this.O2 = "";
        this.P2 = "";
        this.Q2 = "";
        this.R2 = "";
        this.S2 = "";
        this.T2 = "";
        this.U2 = "";
        this.V2 = "";
        this.W2 = "";
        this.X2 = "";
        this.X = bigDecimal;
        this.Y2 = "";
        this.Y = bigDecimal;
        this.Z = bigDecimal;
        this.Z2 = "";
        this.f17611a3 = "";
        this.A4 = "";
        this.B4 = "";
        this.C4 = "";
        this.D4 = "";
        this.E4 = "";
        this.F4 = "";
        this.G4 = "";
        this.H4 = "";
        this.I4 = "";
        this.J4 = "";
        this.K4 = "";
        this.L4 = "";
        this.M4 = "";
        this.f17617b3 = "";
        this.f17613a5 = new b0(String.class, "internal", "");
        this.X4 = new h2.p(SdtsdtPatrocinadosCodigos_ItemPatrocinado.class, "ItemPatrocinado", "LaComerApp_PerfHorario", this.f28598a);
        this.f17619b5 = new b0(String.class, "internal", "");
        this.V4 = new h2.p(SdtSdtBancosMSI_SdtBancosMSIItem.class, "SdtBancosMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17625c5 = new b0(String.class, "internal", "");
        this.W4 = new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17631d5 = new b0(String.class, "internal", "");
        this.f17637e5 = new b0(String.class, "internal", "");
        this.f17643f5 = new b0(String.class, "internal", "");
        this.f17623c3 = "";
        this.N4 = "";
        this.f17629d3 = "";
        this.f17697n5 = new SdtInfoEdicionPedido(this.f28598a, this.f28599b);
        this.f17635e3 = "";
        this.f17608a0 = bigDecimal;
        this.f17641f3 = "";
        this.f17647g3 = "";
        this.f17653h3 = "";
        this.f17660i3 = "";
        this.f17667j3 = "";
        this.f17674k3 = "";
        this.f17681l3 = "";
        this.f17688m3 = "";
        this.f17695n3 = "";
        this.f17702o3 = "";
        this.f17709p3 = "";
        this.f17716q3 = "";
        this.f17723r3 = "";
        this.O4 = "";
        this.f17730s3 = "";
        this.P4 = "";
        this.f17737t3 = "";
        this.f17614b0 = bigDecimal;
        this.Q4 = "";
        this.f17744u3 = "";
        this.f17750v3 = "";
        this.f17756w3 = "";
        this.D0 = d0.nullDate();
        this.f17711p5 = new SdtSDT_Mone_ConsultarDatos(this.f28598a, this.f28599b);
        this.f17762x3 = "";
        this.R4 = "";
        this.f17768y3 = "";
        this.f17774z3 = "";
        this.A3 = "";
        this.f17765y0 = "";
        this.B3 = "";
        this.C3 = "";
        this.f17662i5 = new h2.p[1];
        this.D3 = "";
        this.E3 = "";
        this.F3 = "";
        this.f17764y = new short[1];
        this.f17771z0 = new String[1];
        this.f17704o5 = new SdtsdtWallets_sdtWalletsItem(this.f28598a, this.f28599b);
        this.f17620c0 = new BigDecimal[1];
        this.G3 = "";
        this.H3 = "";
        this.A0 = "";
        this.f17645g1 = new boolean[1];
        this.I3 = "";
        this.B0 = "";
        this.J3 = "";
        this.C0 = new String[1];
        this.f17765y0 = "CheckPago";
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x1fac, code lost:
    
        if (r16.R0 != false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void t() {
        String str = "gxid_" + d0.str(this.A, 8, 0);
        this.f17632e0 = str;
        if (d0.strcmp(this.Z4.b(str), "") == 0) {
            this.K3 = this.f28599b.j().c("1dab46f8-d82f-4b05-a514-f6590d1c5c62", "", this.f28599b.j().g());
            this.B1 = h2.r.d(this.f28599b.j().c("1dab46f8-d82f-4b05-a514-f6590d1c5c62", "", this.f28599b.j().g()), this.f28599b.j());
            this.L3 = this.f28599b.j().c("60b605a0-0381-4a0b-b13a-92493acc2284", "", this.f28599b.j().g());
            this.C1 = h2.r.d(this.f28599b.j().c("60b605a0-0381-4a0b-b13a-92493acc2284", "", this.f28599b.j().g()), this.f28599b.j());
            this.M3 = this.f28599b.j().c("a0fef98b-c2c0-4b96-a319-7c54472c5e2a", "", this.f28599b.j().g());
            this.D1 = h2.r.d(this.f28599b.j().c("a0fef98b-c2c0-4b96-a319-7c54472c5e2a", "", this.f28599b.j().g()), this.f28599b.j());
            this.E1 = this.f17693n1;
            this.f17663j = (short) d0.lval(this.f17686m1);
            this.N3 = this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g());
            this.F1 = h2.r.d(this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g()), this.f28599b.j());
            this.O3 = this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g());
            this.G1 = h2.r.d(this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g()), this.f28599b.j());
            this.P3 = this.f28599b.j().c(this.f17651h1, "", this.f28599b.j().g());
            this.H1 = h2.r.d(this.f17651h1, this.f28599b.j());
            this.Q3 = this.f28599b.j().c("9fce68cb-7326-4f09-8830-1e8d23e37b20", "", this.f28599b.j().g());
            this.I1 = h2.r.d(this.f28599b.j().c("9fce68cb-7326-4f09-8830-1e8d23e37b20", "", this.f28599b.j().g()), this.f28599b.j());
            if (d0.strcmp(this.f17665j1, "LC") == 0) {
                this.R3 = this.f28599b.j().c("d68eb647-24d3-491d-b3e1-9f53faac1164", "", this.f28599b.j().g());
                this.J1 = h2.r.d(this.f28599b.j().c("d68eb647-24d3-491d-b3e1-9f53faac1164", "", this.f28599b.j().g()), this.f28599b.j());
                this.S3 = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
                this.K1 = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
                this.L1 = "100";
                this.T3 = this.f28599b.j().c("88f7e5c0-af79-4313-87b2-60288d5fab31", "", this.f28599b.j().g());
                this.M1 = h2.r.d(this.f28599b.j().c("88f7e5c0-af79-4313-87b2-60288d5fab31", "", this.f28599b.j().g()), this.f28599b.j());
                this.U3 = this.f28599b.j().c("c02e6840-63f8-4cd0-90b6-34cb08826124", "", this.f28599b.j().g());
                this.N1 = h2.r.d(this.f28599b.j().c("c02e6840-63f8-4cd0-90b6-34cb08826124", "", this.f28599b.j().g()), this.f28599b.j());
                this.V3 = this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g());
                this.O1 = h2.r.d(this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g()), this.f28599b.j());
                this.W3 = this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g());
                this.P1 = h2.r.d(this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g()), this.f28599b.j());
                this.X3 = this.f28599b.j().c("d05ecbf1-7e4b-4875-95d8-7aab0d4add9b", "", this.f28599b.j().g());
                this.Q1 = h2.r.d(this.f28599b.j().c("d05ecbf1-7e4b-4875-95d8-7aab0d4add9b", "", this.f28599b.j().g()), this.f28599b.j());
                this.Y3 = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
                this.R1 = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.T1 = "Tbl_FondoColor_Verde";
                this.U1 = "Tbl_FondoColor_Naranja_RadioInferior10";
                this.f17638f0 = "Btn_Redondo_Naranja";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.V1);
                sb2.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb2.append("[\"Cancelaedicion_btncancelaedicion\",\"Class\",\"");
                sb2.append(d0.encodeJSON(this.f17638f0));
                sb2.append("\"]");
                this.V1 = sb2.toString();
                this.f17644g0 = "Txt_B_14_Naranja";
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.V1);
                sb3.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb3.append("[\"Cancelaedicion_tbtitulo\",\"Class\",\"");
                sb3.append(d0.encodeJSON(this.f17644g0));
                sb3.append("\"]");
                this.V1 = sb3.toString();
                this.f17612a4 = this.f28599b.j().c("2127adb9-f754-4be6-b8ab-4d26a60eaa86", "", this.f28599b.j().g());
                this.W1 = h2.r.d(this.f28599b.j().c("2127adb9-f754-4be6-b8ab-4d26a60eaa86", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17618b4 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.X1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17624c4 = this.f28599b.j().c("c02e6840-63f8-4cd0-90b6-34cb08826124", "", this.f28599b.j().g());
                this.Y1 = h2.r.d(this.f28599b.j().c("c02e6840-63f8-4cd0-90b6-34cb08826124", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17618b4 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.X1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17630d4 = this.f28599b.j().c("463ea58c-cf02-4918-b27d-d180d84ae53d", "", this.f28599b.j().g());
                this.Z1 = h2.r.d(this.f28599b.j().c("463ea58c-cf02-4918-b27d-d180d84ae53d", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17636e4 = this.f28599b.j().c("3f0ecd4f-a4af-4b17-bb9c-867d87c926ae", "", this.f28599b.j().g());
                this.f17610a2 = h2.r.d(this.f28599b.j().c("3f0ecd4f-a4af-4b17-bb9c-867d87c926ae", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17642f4 = this.f28599b.j().c("8d4005e1-b48c-432c-ae26-a1896cca0b48", "", this.f28599b.j().g());
                this.f17616b2 = h2.r.d(this.f28599b.j().c("8d4005e1-b48c-432c-ae26-a1896cca0b48", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17648g4 = this.f28599b.j().c("d9472446-3054-435e-8ba5-5d86f35e73a4", "", this.f28599b.j().g());
                this.f17622c2 = h2.r.d(this.f28599b.j().c("d9472446-3054-435e-8ba5-5d86f35e73a4", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17654h4 = this.f28599b.j().c("0b37b8fb-166c-4f45-a36f-7935055b529a", "", this.f28599b.j().g());
                this.f17628d2 = h2.r.d(this.f28599b.j().c("0b37b8fb-166c-4f45-a36f-7935055b529a", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17661i4 = this.f28599b.j().c("bce43523-33ca-4711-9aad-e9974dabad58", "", this.f28599b.j().g());
                this.f17634e2 = h2.r.d(this.f28599b.j().c("bce43523-33ca-4711-9aad-e9974dabad58", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17668j4 = this.f28599b.j().c("65cb2c69-e9a4-4ceb-bc17-d99a55f00867", "", this.f28599b.j().g());
                this.f17640f2 = h2.r.d(this.f28599b.j().c("65cb2c69-e9a4-4ceb-bc17-d99a55f00867", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17675k4 = this.f28599b.j().c("f7e1834a-a2fb-4a8d-88ee-556a1e5803c7", "", this.f28599b.j().g());
                this.f17646g2 = h2.r.d(this.f28599b.j().c("f7e1834a-a2fb-4a8d-88ee-556a1e5803c7", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17682l4 = this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g());
                this.f17652h2 = h2.r.d(this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17689m4 = this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g());
                this.f17659i2 = h2.r.d(this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17696n4 = this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g());
                this.f17666j2 = h2.r.d(this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17703o4 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f17673k2 = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17710p4 = this.f28599b.j().c("36e8d709-e3c9-4b36-8068-c7658a9c37ee", "", this.f28599b.j().g());
                this.f17680l2 = h2.r.d(this.f28599b.j().c("36e8d709-e3c9-4b36-8068-c7658a9c37ee", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17717q4 = this.f28599b.j().c("b52969c7-4278-4e5b-88e5-0c2ff785d770", "", this.f28599b.j().g());
                this.f17687m2 = h2.r.d(this.f28599b.j().c("b52969c7-4278-4e5b-88e5-0c2ff785d770", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17724r4 = this.f28599b.j().c("6b7708e4-be0d-4737-a596-9251632454a4", "", this.f28599b.j().g());
                this.f17694n2 = h2.r.d(this.f28599b.j().c("6b7708e4-be0d-4737-a596-9251632454a4", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17731s4 = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
                this.f17701o2 = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17738t4 = this.f28599b.j().c("6b7708e4-be0d-4737-a596-9251632454a4", "", this.f28599b.j().g());
                this.f17708p2 = h2.r.d(this.f28599b.j().c("6b7708e4-be0d-4737-a596-9251632454a4", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17745u4 = this.f28599b.j().c("12566c11-2bc1-48c2-b8e9-52dd246d13da", "", this.f28599b.j().g());
                this.f17715q2 = h2.r.d(this.f28599b.j().c("12566c11-2bc1-48c2-b8e9-52dd246d13da", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17751v4 = this.f28599b.j().c("89c94643-8ef9-4e8b-8135-7291df15d2cc", "", this.f28599b.j().g());
                this.f17722r2 = h2.r.d(this.f28599b.j().c("89c94643-8ef9-4e8b-8135-7291df15d2cc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17670k = (short) 1;
            } else if (d0.strcmp(this.f17665j1, "CM") == 0) {
                this.R3 = this.f28599b.j().c("4b98ec2a-a2f4-40dc-9caa-8c613e33276c", "", this.f28599b.j().g());
                this.J1 = h2.r.d(this.f28599b.j().c("4b98ec2a-a2f4-40dc-9caa-8c613e33276c", "", this.f28599b.j().g()), this.f28599b.j());
                this.S3 = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
                this.K1 = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
                this.L1 = "200";
                this.T3 = this.f28599b.j().c("3a8a451e-c412-4f4c-817a-6437af24a185", "", this.f28599b.j().g());
                this.M1 = h2.r.d(this.f28599b.j().c("3a8a451e-c412-4f4c-817a-6437af24a185", "", this.f28599b.j().g()), this.f28599b.j());
                this.U3 = this.f28599b.j().c("71388d5d-b839-4ad1-af36-a1c2d12d4c74", "", this.f28599b.j().g());
                this.N1 = h2.r.d(this.f28599b.j().c("71388d5d-b839-4ad1-af36-a1c2d12d4c74", "", this.f28599b.j().g()), this.f28599b.j());
                this.V3 = this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g());
                this.O1 = h2.r.d(this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g()), this.f28599b.j());
                this.T1 = "Tbl_FondoColor_Vino";
                this.W3 = this.f28599b.j().c("ff60a36f-beaf-49ea-81b1-66e3b0d7664f", "", this.f28599b.j().g());
                this.P1 = h2.r.d(this.f28599b.j().c("ff60a36f-beaf-49ea-81b1-66e3b0d7664f", "", this.f28599b.j().g()), this.f28599b.j());
                this.X3 = this.f28599b.j().c("db2c5caf-2aa0-4fcd-875f-b710612316fb", "", this.f28599b.j().g());
                this.Q1 = h2.r.d(this.f28599b.j().c("db2c5caf-2aa0-4fcd-875f-b710612316fb", "", this.f28599b.j().g()), this.f28599b.j());
                this.Y3 = this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g());
                this.R1 = h2.r.d(this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g()), this.f28599b.j());
                this.U1 = "Tbl_FondoColor_Gris4_RadioInferior10";
                this.f17650h0 = "Btn_Redondo_Vino";
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.V1);
                sb4.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb4.append("[\"Cancelaedicion_btncancelaedicion\",\"Class\",\"");
                sb4.append(d0.encodeJSON(this.f17650h0));
                sb4.append("\"]");
                this.V1 = sb4.toString();
                this.f17657i0 = "Txt_B_14_Vino";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.V1);
                sb5.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb5.append("[\"Cancelaedicion_tbtitulo\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f17657i0));
                sb5.append("\"]");
                this.V1 = sb5.toString();
                this.f17612a4 = this.f28599b.j().c("555d9102-d263-4c9b-bb7d-7a2f687eab2c", "", this.f28599b.j().g());
                this.W1 = h2.r.d(this.f28599b.j().c("555d9102-d263-4c9b-bb7d-7a2f687eab2c", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17624c4 = this.f28599b.j().c("b8e94013-1f31-4ec1-8ad5-8ddc7738d4b4", "", this.f28599b.j().g());
                this.Y1 = h2.r.d(this.f28599b.j().c("b8e94013-1f31-4ec1-8ad5-8ddc7738d4b4", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17618b4 = this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g());
                this.X1 = h2.r.d(this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17630d4 = this.f28599b.j().c("0c54eeda-f390-4584-90f2-7458844b3212", "", this.f28599b.j().g());
                this.Z1 = h2.r.d(this.f28599b.j().c("0c54eeda-f390-4584-90f2-7458844b3212", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17636e4 = this.f28599b.j().c("174f4f34-fa38-4489-a7a4-b203b4568fe6", "", this.f28599b.j().g());
                this.f17610a2 = h2.r.d(this.f28599b.j().c("174f4f34-fa38-4489-a7a4-b203b4568fe6", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17642f4 = this.f28599b.j().c("87821605-6d49-435e-95c0-ba868cb0f281", "", this.f28599b.j().g());
                this.f17616b2 = h2.r.d(this.f28599b.j().c("87821605-6d49-435e-95c0-ba868cb0f281", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17648g4 = this.f28599b.j().c("1d8e535d-7ee0-4515-a2cf-a6f57b35688f", "", this.f28599b.j().g());
                this.f17622c2 = h2.r.d(this.f28599b.j().c("1d8e535d-7ee0-4515-a2cf-a6f57b35688f", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17654h4 = this.f28599b.j().c("c60752a1-dd09-4501-bad7-34430b34c511", "", this.f28599b.j().g());
                this.f17628d2 = h2.r.d(this.f28599b.j().c("c60752a1-dd09-4501-bad7-34430b34c511", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17661i4 = this.f28599b.j().c("521c860f-8341-47b8-b85d-3e63658a9360", "", this.f28599b.j().g());
                this.f17634e2 = h2.r.d(this.f28599b.j().c("521c860f-8341-47b8-b85d-3e63658a9360", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17668j4 = this.f28599b.j().c("69ddba90-bcd8-41e2-b04b-19fc5af436bd", "", this.f28599b.j().g());
                this.f17640f2 = h2.r.d(this.f28599b.j().c("69ddba90-bcd8-41e2-b04b-19fc5af436bd", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17675k4 = this.f28599b.j().c("b938515c-2ce7-4735-9d4c-b371a9da92e2", "", this.f28599b.j().g());
                this.f17646g2 = h2.r.d(this.f28599b.j().c("b938515c-2ce7-4735-9d4c-b371a9da92e2", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17682l4 = this.f28599b.j().c("3680e4b6-e384-42ab-92ac-ab3a129154e8", "", this.f28599b.j().g());
                this.f17652h2 = h2.r.d(this.f28599b.j().c("3680e4b6-e384-42ab-92ac-ab3a129154e8", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17689m4 = this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g());
                this.f17659i2 = h2.r.d(this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17696n4 = this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g());
                this.f17666j2 = h2.r.d(this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17703o4 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f17673k2 = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17710p4 = this.f28599b.j().c("bbbd3e16-f67d-4a8b-be92-4d5d098b8b43", "", this.f28599b.j().g());
                this.f17680l2 = h2.r.d(this.f28599b.j().c("bbbd3e16-f67d-4a8b-be92-4d5d098b8b43", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17717q4 = this.f28599b.j().c("99637c57-dd8c-4e7f-bfd6-81750331913d", "", this.f28599b.j().g());
                this.f17687m2 = h2.r.d(this.f28599b.j().c("99637c57-dd8c-4e7f-bfd6-81750331913d", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17724r4 = this.f28599b.j().c("dcb00d9d-47dc-4ae4-b258-6162974fd7fb", "", this.f28599b.j().g());
                this.f17694n2 = h2.r.d(this.f28599b.j().c("dcb00d9d-47dc-4ae4-b258-6162974fd7fb", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17731s4 = this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g());
                this.f17701o2 = h2.r.d(this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17738t4 = this.f28599b.j().c("dcb00d9d-47dc-4ae4-b258-6162974fd7fb", "", this.f28599b.j().g());
                this.f17708p2 = h2.r.d(this.f28599b.j().c("dcb00d9d-47dc-4ae4-b258-6162974fd7fb", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17745u4 = this.f28599b.j().c("728fc088-32fc-45e3-a94f-8fddd61b4120", "", this.f28599b.j().g());
                this.f17715q2 = h2.r.d(this.f28599b.j().c("728fc088-32fc-45e3-a94f-8fddd61b4120", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17751v4 = this.f28599b.j().c("5be0ca20-cd44-4e9c-94d5-e0bceb70cfc6", "", this.f28599b.j().g());
                this.f17722r2 = h2.r.d(this.f28599b.j().c("5be0ca20-cd44-4e9c-94d5-e0bceb70cfc6", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17670k = (short) 3;
            } else if (d0.strcmp(this.f17665j1, "F") == 0) {
                this.R3 = this.f28599b.j().c("ea9dd8ec-c166-41ba-88c1-a628a4eb460c", "", this.f28599b.j().g());
                this.J1 = h2.r.d(this.f28599b.j().c("ea9dd8ec-c166-41ba-88c1-a628a4eb460c", "", this.f28599b.j().g()), this.f28599b.j());
                this.S3 = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
                this.K1 = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
                this.L1 = "300";
                this.T3 = this.f28599b.j().c("05751b4e-ef86-453b-a519-ac3e179aca3c", "", this.f28599b.j().g());
                this.M1 = h2.r.d(this.f28599b.j().c("05751b4e-ef86-453b-a519-ac3e179aca3c", "", this.f28599b.j().g()), this.f28599b.j());
                this.U3 = this.f28599b.j().c("b336c869-061e-47a7-87cb-73d82d434821", "", this.f28599b.j().g());
                this.N1 = h2.r.d(this.f28599b.j().c("b336c869-061e-47a7-87cb-73d82d434821", "", this.f28599b.j().g()), this.f28599b.j());
                this.V3 = this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g());
                this.O1 = h2.r.d(this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g()), this.f28599b.j());
                this.T1 = "Tbl_FondoColor_Naranja";
                this.W3 = this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g());
                this.P1 = h2.r.d(this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g()), this.f28599b.j());
                this.X3 = this.f28599b.j().c("b4e604bc-ff1c-4a5d-a4cf-a25a434707c8", "", this.f28599b.j().g());
                this.Q1 = h2.r.d(this.f28599b.j().c("b4e604bc-ff1c-4a5d-a4cf-a25a434707c8", "", this.f28599b.j().g()), this.f28599b.j());
                this.Y3 = this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g());
                this.R1 = h2.r.d(this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.U1 = "Tbl_FondoColor_Verde_RadioInferior10";
                this.f17664j0 = "Btn_Redondo_Verde";
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.V1);
                sb6.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb6.append("[\"Cancelaedicion_btncancelaedicion\",\"Class\",\"");
                sb6.append(d0.encodeJSON(this.f17664j0));
                sb6.append("\"]");
                this.V1 = sb6.toString();
                this.f17671k0 = "Txt_B_14_Verde";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.V1);
                sb7.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                sb7.append("[\"Cancelaedicion_tbtitulo\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f17671k0));
                sb7.append("\"]");
                this.V1 = sb7.toString();
                this.f17612a4 = this.f28599b.j().c("dd3b0144-da5f-469f-8cb2-a8df65fd7a9f", "", this.f28599b.j().g());
                this.W1 = h2.r.d(this.f28599b.j().c("dd3b0144-da5f-469f-8cb2-a8df65fd7a9f", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17624c4 = this.f28599b.j().c("b336c869-061e-47a7-87cb-73d82d434821", "", this.f28599b.j().g());
                this.Y1 = h2.r.d(this.f28599b.j().c("b336c869-061e-47a7-87cb-73d82d434821", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17618b4 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.X1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17630d4 = this.f28599b.j().c("6724b9d7-0d23-4fc9-b676-6a4f6671970c", "", this.f28599b.j().g());
                this.Z1 = h2.r.d(this.f28599b.j().c("6724b9d7-0d23-4fc9-b676-6a4f6671970c", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17636e4 = this.f28599b.j().c("7947e01c-9043-4e46-86d6-e7196f8b2c6d", "", this.f28599b.j().g());
                this.f17610a2 = h2.r.d(this.f28599b.j().c("7947e01c-9043-4e46-86d6-e7196f8b2c6d", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17642f4 = this.f28599b.j().c("c318a13f-70df-43b5-ba54-16316e6b4952", "", this.f28599b.j().g());
                this.f17616b2 = h2.r.d(this.f28599b.j().c("c318a13f-70df-43b5-ba54-16316e6b4952", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17648g4 = this.f28599b.j().c("d20bd2ee-20d1-4aaa-b327-8351412f25bd", "", this.f28599b.j().g());
                this.f17622c2 = h2.r.d(this.f28599b.j().c("d20bd2ee-20d1-4aaa-b327-8351412f25bd", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17654h4 = this.f28599b.j().c("ecf0e1fe-a362-49db-9b45-faf86d263137", "", this.f28599b.j().g());
                this.f17628d2 = h2.r.d(this.f28599b.j().c("ecf0e1fe-a362-49db-9b45-faf86d263137", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17661i4 = this.f28599b.j().c("073fc651-0d28-41b0-9f6a-b945387ce1f1", "", this.f28599b.j().g());
                this.f17634e2 = h2.r.d(this.f28599b.j().c("073fc651-0d28-41b0-9f6a-b945387ce1f1", "", this.f28599b.j().g()), this.f28599b.j());
                this.Z3 = this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g());
                this.S1 = h2.r.d(this.f28599b.j().c("390aa078-8ae2-428c-908b-9bdfff8ad8b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17668j4 = this.f28599b.j().c("b077e3ee-3f46-434b-8072-651b52817d0c", "", this.f28599b.j().g());
                this.f17640f2 = h2.r.d(this.f28599b.j().c("b077e3ee-3f46-434b-8072-651b52817d0c", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17675k4 = this.f28599b.j().c("9d9d4c61-3195-4af1-b7fd-4a5d4bd0e099", "", this.f28599b.j().g());
                this.f17646g2 = h2.r.d(this.f28599b.j().c("9d9d4c61-3195-4af1-b7fd-4a5d4bd0e099", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17682l4 = this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g());
                this.f17652h2 = h2.r.d(this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17689m4 = this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g());
                this.f17659i2 = h2.r.d(this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17696n4 = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                this.f17666j2 = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17703o4 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                this.f17673k2 = h2.r.d(this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17710p4 = this.f28599b.j().c("153d6966-06f2-4e41-a7f7-9b5b1f332ac3", "", this.f28599b.j().g());
                this.f17680l2 = h2.r.d(this.f28599b.j().c("153d6966-06f2-4e41-a7f7-9b5b1f332ac3", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17717q4 = this.f28599b.j().c("bd361ae6-b4a4-4923-b855-3781c50725e9", "", this.f28599b.j().g());
                this.f17687m2 = h2.r.d(this.f28599b.j().c("bd361ae6-b4a4-4923-b855-3781c50725e9", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17724r4 = this.f28599b.j().c("4c4969c6-65b3-4ab0-a4f5-aa45c637cc41", "", this.f28599b.j().g());
                this.f17694n2 = h2.r.d(this.f28599b.j().c("4c4969c6-65b3-4ab0-a4f5-aa45c637cc41", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17731s4 = this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g());
                this.f17701o2 = h2.r.d(this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17738t4 = this.f28599b.j().c("4c4969c6-65b3-4ab0-a4f5-aa45c637cc41", "", this.f28599b.j().g());
                this.f17708p2 = h2.r.d(this.f28599b.j().c("4c4969c6-65b3-4ab0-a4f5-aa45c637cc41", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17745u4 = this.f28599b.j().c("15407f23-b331-4451-b93a-45818b6fabcc", "", this.f28599b.j().g());
                this.f17715q2 = h2.r.d(this.f28599b.j().c("15407f23-b331-4451-b93a-45818b6fabcc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17751v4 = this.f28599b.j().c("89c94643-8ef9-4e8b-8135-7291df15d2cc", "", this.f28599b.j().g());
                this.f17722r2 = h2.r.d(this.f28599b.j().c("89c94643-8ef9-4e8b-8135-7291df15d2cc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f17670k = (short) 2;
            }
            this.f17757w4 = this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g());
            this.f17729s2 = h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j());
            this.f17763x4 = this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g());
            this.f17736t2 = h2.r.d(this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g()), this.f28599b.j());
            this.f17769y4 = this.f17731s4;
            this.f17743u2 = this.f17701o2;
            this.f17775z4 = this.f17738t4;
            this.f17749v2 = this.f17708p2;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.V1);
            sb8.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
            sb8.append("[\"Tablacronometro\",\"Class\",\"");
            sb8.append(d0.encodeJSON(this.U1));
            sb8.append("\"]");
            this.V1 = sb8.toString();
            this.f17683l5 = this.f17676k5;
            b2.h m10 = b2.a.f5233a.m();
            this.S4 = m10;
            this.f17690m5[0] = this.f17683l5;
            b2.h c10 = b2.a.f5233a.c("dppagobanderason", m10);
            this.T4 = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.U4 = dVar;
                if (dVar != null) {
                    if (this.f17683l5 == null) {
                        this.f17683l5 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
                    }
                    this.f17683l5.entitytosdt(this.U4);
                }
            }
            SdtPagoBanderasOn sdtPagoBanderasOn = this.f17683l5;
            this.f17676k5 = sdtPagoBanderasOn;
            this.G0 = sdtPagoBanderasOn.getgxTv_SdtPagoBanderasOn_Patchpagofl();
            this.H0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Amexsafekey();
            this.I0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Patchriesgo();
            this.J0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Isorderpypl();
            this.K0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Isorderonline();
            this.L0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Isorderdelivery();
            this.M0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Tiendapagoenlinea();
            this.f17755w2 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Paypal_muestra();
            this.N0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Pago_combinado();
            this.O0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Pago_efectivo();
            this.f17677l = this.f17676k5.getgxTv_SdtPagoBanderasOn_Pago_paypal() ? (byte) 1 : (byte) 0;
            this.P0 = this.f17676k5.getgxTv_SdtPagoBanderasOn_Controladorcierre();
            this.f17761x2 = "Cupón válido para el 20% de descuento en farmacia.";
            b2.h m11 = b2.a.f5233a.m();
            this.S4 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17658i1));
            this.S4.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17742u1));
            this.S4.b("2", d0.trim(this.f17728s1));
            this.S4.b("3", d0.trim(d0.str(this.J, 10, 0)));
            this.S4.b("4", d0.trim(d0.str(this.f17770z, 8, 0)));
            this.S4.b("5", d0.trim(this.f17714q1));
            this.S4.b("6", d0.trim(this.f17721r1));
            this.S4.b("7", d0.trim(this.f17735t1));
            this.S4.b("8", d0.trim(d0.booltostr(this.F0)));
            this.S4.b("9", d0.trim(d0.booltostr(this.E0)));
            this.f17678l0[0] = this.f17767y2;
            this.f17685m0[0] = this.f17773z2;
            this.f17692n0[0] = this.A2;
            this.f17645g1[0] = this.Q0;
            this.f17699o0[0] = this.f17679l1;
            this.f17706p0[0] = this.B2;
            this.f17771z0[0] = this.C2;
            this.C0[0] = this.D2;
            b2.h c11 = b2.a.f5233a.c("controladorpago", this.S4);
            this.T4 = c11;
            if (c11 != null) {
                this.f17767y2 = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f17773z2 = this.T4.k("2");
                this.A2 = this.T4.k("3");
                this.Q0 = d0.boolval(this.T4.k("4"));
                this.f17679l1 = this.T4.k("5");
                this.B2 = this.T4.k("6");
                this.C2 = this.T4.k("7");
                this.D2 = this.T4.k("8");
            }
            this.f17725r5.fromJSonString(this.B2, null);
            this.f17669j5.H(this.C2, null);
            this.f17732s5.fromJSonString(this.D2, null);
            this.f17718q5.fromJSonString(this.f17767y2, null);
            m();
            if (!this.R0) {
                k();
                if (!this.R0) {
                    l();
                    if (!this.R0) {
                        n();
                        if (!this.R0) {
                            if (this.F0) {
                                this.S0 = false;
                                this.E2 = "ACEPTAR";
                                j();
                                if (!this.R0) {
                                    if (d0.strcmp(this.f17626d0, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                                        this.T0 = true;
                                        this.U0 = true;
                                        this.S = d0.truncDecimal(this.P.multiply(h2.g.a0(d0.trim(this.f17766y1), ".")), 2);
                                        this.V0 = false;
                                        StringBuilder sb9 = new StringBuilder();
                                        sb9.append(this.V1);
                                        sb9.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb9.append("[\"&Montobonipagar\",\"Enabled\",\"False\"]");
                                        this.V1 = sb9.toString();
                                        StringBuilder sb10 = new StringBuilder();
                                        sb10.append(this.V1);
                                        sb10.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb10.append("[\"Pagobonicombinado\",\"Caption\",\"");
                                        sb10.append(d0.encodeJSON("MODIFICAR"));
                                        sb10.append("\"]");
                                        this.V1 = sb10.toString();
                                        StringBuilder sb11 = new StringBuilder();
                                        sb11.append(this.V1);
                                        sb11.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb11.append("[\"Tblpagocombinado\",\"Visible\",\"True\"]");
                                        this.V1 = sb11.toString();
                                        StringBuilder sb12 = new StringBuilder();
                                        sb12.append(this.V1);
                                        sb12.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb12.append("[\"Tablepagoboni1\",\"Visible\",\"False\"]");
                                        this.V1 = sb12.toString();
                                        StringBuilder sb13 = new StringBuilder();
                                        sb13.append(this.V1);
                                        sb13.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb13.append("[\"Table192\",\"Visible\",\"");
                                        sb13.append(d0.encodeJSON(d0.str(this.f17677l, 4, 0)));
                                        sb13.append("\"]");
                                        this.V1 = sb13.toString();
                                        StringBuilder sb14 = new StringBuilder();
                                        sb14.append(this.V1);
                                        sb14.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb14.append("[\"Tbpagoefectivo\",\"Visible\",\"");
                                        sb14.append(d0.encodeJSON(d0.booltostr(this.O0)));
                                        sb14.append("\"]");
                                        this.V1 = sb14.toString();
                                        this.f17713q0 = d0.strReplace(this.f17748v1, "@CANTIDAD", "(<font color=\"#FE5000\">$" + d0.trim(d0.str(this.T, 18, 2)) + "</font>)");
                                        StringBuilder sb15 = new StringBuilder();
                                        sb15.append(this.V1);
                                        sb15.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb15.append("[\"Textblock10\",\"Caption\",\"");
                                        sb15.append(d0.encodeJSON(this.f17713q0));
                                        sb15.append("\"]");
                                        this.V1 = sb15.toString();
                                        this.f17720r0 = d0.strReplace(this.f17754w1, "@CANTIDAD", "<font color=\"#000000\"><b>$" + d0.trim(d0.str(this.S, 18, 2)) + "</b></font>");
                                        StringBuilder sb16 = new StringBuilder();
                                        sb16.append(this.V1);
                                        sb16.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb16.append("[\"Textblock58\",\"Caption\",\"");
                                        sb16.append(d0.encodeJSON(this.f17720r0));
                                        sb16.append("\"]");
                                        this.V1 = sb16.toString();
                                        this.U = h2.g.a0(this.f17772z1, ".");
                                        StringBuilder sb17 = new StringBuilder();
                                        sb17.append(this.V1);
                                        sb17.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb17.append("[\"Textblock60\",\"Visible\",\"True\"]");
                                        this.V1 = sb17.toString();
                                        this.V = this.P.subtract(this.U);
                                        this.W = this.P.subtract(this.U);
                                        this.f17727s0 = d0.strReplace(this.f17760x1, "@CANTIDAD", "<font color=\"#FE5000\"><b>$" + d0.trim(d0.str(this.V, 18, 2)) + "</b></font>");
                                        StringBuilder sb18 = new StringBuilder();
                                        sb18.append(this.V1);
                                        sb18.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb18.append("[\"Textblock60\",\"Caption\",\"");
                                        sb18.append(d0.encodeJSON(this.f17727s0));
                                        sb18.append("\"]");
                                        this.V1 = sb18.toString();
                                        this.F2 = this.f28600c.format(this.U, "ZZZZZZZZZZZZZZZ.ZZ");
                                        this.f17734t0 = "$" + d0.trim(d0.str(this.O, 18, 2));
                                        StringBuilder sb19 = new StringBuilder();
                                        sb19.append(this.V1);
                                        sb19.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb19.append("[\"Textblock70\",\"Caption\",\"");
                                        sb19.append(d0.encodeJSON(this.f17734t0));
                                        sb19.append("\"]");
                                        this.V1 = sb19.toString();
                                        this.f17741u0 = d0.trim(this.f17672k1);
                                        StringBuilder sb20 = new StringBuilder();
                                        sb20.append(this.V1);
                                        sb20.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb20.append("[\"Textblock71\",\"Caption\",\"");
                                        sb20.append(d0.encodeJSON(this.f17741u0));
                                        sb20.append("\"]");
                                        this.V1 = sb20.toString();
                                        this.f17747v0 = "$" + d0.trim(this.F2);
                                        StringBuilder sb21 = new StringBuilder();
                                        sb21.append(this.V1);
                                        sb21.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb21.append("[\"Textblock72\",\"Caption\",\"");
                                        sb21.append(d0.encodeJSON(this.f17747v0));
                                        sb21.append("\"]");
                                        this.V1 = sb21.toString();
                                        this.f17753w0 = "$" + d0.trim(d0.str(this.V, 18, 2));
                                        StringBuilder sb22 = new StringBuilder();
                                        sb22.append(this.V1);
                                        sb22.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb22.append("[\"Textblock73\",\"Caption\",\"");
                                        sb22.append(d0.encodeJSON(this.f17753w0));
                                        sb22.append("\"]");
                                        this.V1 = sb22.toString();
                                        this.f17759x0 = "$" + d0.trim(d0.str(this.P, 9, 2));
                                        StringBuilder sb23 = new StringBuilder();
                                        sb23.append(this.V1);
                                        sb23.append(d0.strcmp(this.V1, "") == 0 ? "" : ", ");
                                        sb23.append("[\"Textblock74\",\"Caption\",\"");
                                        sb23.append(d0.encodeJSON(this.f17759x0));
                                        sb23.append("\"]");
                                        this.V1 = sb23.toString();
                                    }
                                    this.f17684m = (short) 4;
                                    i();
                                }
                            }
                            o();
                            if (!this.R0) {
                                this.Z4.setObject(this.f17632e0 + "gxvar_Sdtpromocionenviogratis", this.f17655h5);
                                this.Z4.setObject(this.f17632e0 + "gxvar_Sdttarjetae", this.f17669j5);
                                this.Z4.setObject(this.f17632e0 + "gxvar_Sdtwallets", this.f17649g5);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcarrito", this.B1);
                                this.Z4.c(this.f17632e0 + "gxvar_Imghorario", this.C1);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgpago", this.D1);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_cupones", this.f17646g2);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_aplicado", this.f17652h2);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_quitarcupon", this.f17659i2);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_cuponelegido", this.f17640f2);
                                this.Z4.c(this.f17632e0 + "gxvar_Descripcioncupon", this.f17761x2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image4", this.G2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imagemcarcontra", this.H2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image6", this.I2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image5", this.J2);
                                this.Z4.c(this.f17632e0 + "gxvar_Montobonipagar", d0.str(this.U, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Imgmonedero", this.K2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image7", this.L2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image3", this.M2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcash", this.N2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image8", this.O2);
                                this.Z4.c(this.f17632e0 + "gxvar_Icovaleelectronico", this.P2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imagevisa", this.Q2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imagemaster", this.R2);
                                this.Z4.c(this.f17632e0 + "gxvar_Image2", this.S2);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_ic_tarjeta_sel", this.J1);
                                this.Z4.setObject(this.f17632e0 + "gxvar_Sdttarjetaprincipal", this.f17732s5);
                                this.Z4.c(this.f17632e0 + "gxvar_Img_radio_tarjeta_sel", this.K1);
                                this.Z4.c(this.f17632e0 + "gxvar_Monedero", this.f17679l1);
                                this.Z4.c(this.f17632e0 + "gxvar_Costoenvio", d0.str(this.R, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Imgagregatarjetab", this.N1);
                                this.Z4.c(this.f17632e0 + "gxvar_Auxnumeroboni", this.T2);
                                this.Z4.c(this.f17632e0 + "gxvar_Fechanacimiento", this.U2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcerrar", this.F1);
                                this.Z4.c(this.f17632e0 + "gxvar_Logo", this.S1);
                                this.Z4.c(this.f17632e0 + "gxvar_Icocuponvalido", this.P1);
                                this.Z4.c(this.f17632e0 + "gxvar_Img2cerrar", this.G1);
                                this.Z4.c(this.f17632e0 + "gxvar_Alwayson", this.W1);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcheckvm", this.f17743u2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgvisamaster", this.f17729s2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcheckam", this.f17749v2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgamex", this.f17736t2);
                                this.Z4.c(this.f17632e0 + "gxvar_Monederoayuimage", this.H1);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgcerrarmon", this.I1);
                                this.Z4.c(this.f17632e0 + "gxvar_Icoradioseleccionado", this.R1);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgaddtarjeta", this.Y1);
                                this.Z4.c(this.f17632e0 + "gxvar_Iconono", this.f17616b2);
                                this.Z4.c(this.f17632e0 + "gxvar_Iconosicolor", this.f17610a2);
                                this.Z4.c(this.f17632e0 + "gxvar_Icononocolor", this.f17622c2);
                                this.Z4.c(this.f17632e0 + "gxvar_Iconosi", this.Z1);
                                this.Z4.c(this.f17632e0 + "gxvar_Titulologo", this.X1);
                                this.Z4.c(this.f17632e0 + "gxvar_Iconocierraaviso", this.f17715q2);
                                this.Z4.c(this.f17632e0 + "gxvar_Iconocancelacion", this.f17722r2);
                                this.Z4.c(this.f17632e0 + "gxvar_Menuseccion", this.E1);
                                this.Z4.c(this.f17632e0 + "gxvar_Tipoentrega", d0.str(this.f17663j, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Succfmt", this.L1);
                                this.Z4.c(this.f17632e0 + "gxvar_Icoradiovacio", this.Q1);
                                this.Z4.c(this.f17632e0 + "gxvar_Checkimg", this.f17628d2);
                                this.Z4.c(this.f17632e0 + "gxvar_Uncheckimg", this.f17634e2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgon", this.f17701o2);
                                this.Z4.c(this.f17632e0 + "gxvar_Imgoff", this.f17708p2);
                                this.Z4.c(this.f17632e0 + "gxvar_Idformato", d0.str(this.f17670k, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Patchpagofl", d0.booltostr(this.G0));
                                this.Z4.c(this.f17632e0 + "gxvar_Amexsafekey", d0.booltostr(this.H0));
                                this.Z4.c(this.f17632e0 + "gxvar_Patchriesgo", d0.booltostr(this.I0));
                                this.Z4.c(this.f17632e0 + "gxvar_Isorderpypl", d0.booltostr(this.J0));
                                this.Z4.c(this.f17632e0 + "gxvar_Isorderonline", d0.booltostr(this.K0));
                                this.Z4.c(this.f17632e0 + "gxvar_Isorderdelivery", d0.booltostr(this.L0));
                                this.Z4.c(this.f17632e0 + "gxvar_Pago_combinado", d0.booltostr(this.N0));
                                this.Z4.c(this.f17632e0 + "gxvar_Pago_efectivo", d0.booltostr(this.O0));
                                this.Z4.c(this.f17632e0 + "gxvar_Pago_paypal", d0.str(this.f17677l, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Controladorcierre", d0.booltostr(this.P0));
                                this.Z4.c(this.f17632e0 + "gxvar_Json", this.B2);
                                this.Z4.c(this.f17632e0 + "gxvar_Cpromocionesjson", this.A2);
                                this.Z4.c(this.f17632e0 + "gxvar_Mostrarbotoncancelar", d0.booltostr(this.S0));
                                this.Z4.c(this.f17632e0 + "gxvar_Textobotonconfirmar", this.E2);
                                this.Z4.c(this.f17632e0 + "gxvar_Pagocombinado_activo", d0.booltostr(this.T0));
                                this.Z4.c(this.f17632e0 + "gxvar_Acepto_pago_combinado", d0.booltostr(this.U0));
                                this.Z4.c(this.f17632e0 + "gxvar_Pagominboni", d0.str(this.S, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Continuar", d0.booltostr(this.V0));
                                this.Z4.c(this.f17632e0 + "gxvar_Diferencia", d0.str(this.V, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Funcion", d0.str(this.f17684m, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Bbvaactivar", d0.booltostr(this.W0));
                                this.Z4.c(this.f17632e0 + "gxvar_Msgpuntosbbva", this.V2);
                                this.Z4.c(this.f17632e0 + "gxvar_Tiempoedicion", d0.str(this.f17691n, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Mensaje", this.W2);
                                this.Z4.c(this.f17632e0 + "gxvar_Totalmonederos", d0.str(this.f17698o, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Walletjson", this.X2);
                                this.Z4.c(this.f17632e0 + "gxvar_Tokenrestric", this.f17742u1);
                                this.Z4.c(this.f17632e0 + "gxvar_Bonbiootp", d0.booltostr(this.X0));
                                this.Z4.c(this.f17632e0 + "gxvar_Bonpagomin", d0.str(this.X, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Numeroboni", this.Y2);
                                this.Z4.c(this.f17632e0 + "gxvar_Error", d0.booltostr(this.Y0));
                                this.Z4.c(this.f17632e0 + "gxvar_Saldo", d0.str(this.T, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Reserva", d0.str(this.Y, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Totalimportemonedero", d0.str(this.Z, 18, 2));
                                this.Z4.c(this.f17632e0 + "gxvar_Montominimo", d0.str(this.f17705p, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Fechanacimientovisible", d0.booltostr(this.Z0));
                                this.Z4.c(this.f17632e0 + "gxvar_Policy", d0.str(this.f17656i, 1, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Lb_enable_property", d0.str(this.f17712q, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Lb_bio", d0.str(this.f17719r, 4, 0));
                                this.Z4.c(this.f17632e0 + "gxvar_Authtitle", this.Z2);
                                this.Z4.c(this.f17632e0 + "gxvar_Authdescription", this.f17611a3);
                                this.Z4.c(this.f17632e0, "true");
                            }
                        }
                    }
                }
            }
            this.R0 = true;
            p();
        }
        this.B1 = this.Z4.b(this.f17632e0 + "gxvar_Imgcarrito");
        this.K3 = "";
        this.C1 = this.Z4.b(this.f17632e0 + "gxvar_Imghorario");
        this.L3 = "";
        this.D1 = this.Z4.b(this.f17632e0 + "gxvar_Imgpago");
        this.M3 = "";
        this.E1 = this.Z4.b(this.f17632e0 + "gxvar_Menuseccion");
        b2.b bVar = this.Z4;
        this.f17663j = (short) d0.lval(bVar.b(this.f17632e0 + "gxvar_Tipoentrega"));
        this.F1 = this.Z4.b(this.f17632e0 + "gxvar_Imgcerrar");
        this.N3 = "";
        this.G1 = this.Z4.b(this.f17632e0 + "gxvar_Img2cerrar");
        this.O3 = "";
        this.H1 = this.Z4.b(this.f17632e0 + "gxvar_Monederoayuimage");
        this.P3 = "";
        this.I1 = this.Z4.b(this.f17632e0 + "gxvar_Imgcerrarmon");
        this.Q3 = "";
        this.J1 = this.Z4.b(this.f17632e0 + "gxvar_Img_ic_tarjeta_sel");
        this.R3 = "";
        this.K1 = this.Z4.b(this.f17632e0 + "gxvar_Img_radio_tarjeta_sel");
        this.S3 = "";
        this.L1 = this.Z4.b(this.f17632e0 + "gxvar_Succfmt");
        this.N1 = this.Z4.b(this.f17632e0 + "gxvar_Imgagregatarjetab");
        this.U3 = "";
        this.P1 = this.Z4.b(this.f17632e0 + "gxvar_Icocuponvalido");
        this.W3 = "";
        this.Q1 = this.Z4.b(this.f17632e0 + "gxvar_Icoradiovacio");
        this.X3 = "";
        this.R1 = this.Z4.b(this.f17632e0 + "gxvar_Icoradioseleccionado");
        this.Y3 = "";
        this.S1 = this.Z4.b(this.f17632e0 + "gxvar_Logo");
        this.Z3 = "";
        this.W1 = this.Z4.b(this.f17632e0 + "gxvar_Alwayson");
        this.f17612a4 = "";
        this.X1 = this.Z4.b(this.f17632e0 + "gxvar_Titulologo");
        this.f17618b4 = "";
        this.Y1 = this.Z4.b(this.f17632e0 + "gxvar_Imgaddtarjeta");
        this.f17624c4 = "";
        this.Z1 = this.Z4.b(this.f17632e0 + "gxvar_Iconosi");
        this.f17630d4 = "";
        this.f17610a2 = this.Z4.b(this.f17632e0 + "gxvar_Iconosicolor");
        this.f17636e4 = "";
        this.f17616b2 = this.Z4.b(this.f17632e0 + "gxvar_Iconono");
        this.f17642f4 = "";
        this.f17622c2 = this.Z4.b(this.f17632e0 + "gxvar_Icononocolor");
        this.f17648g4 = "";
        this.f17628d2 = this.Z4.b(this.f17632e0 + "gxvar_Checkimg");
        this.f17654h4 = "";
        this.f17634e2 = this.Z4.b(this.f17632e0 + "gxvar_Uncheckimg");
        this.f17661i4 = "";
        this.f17640f2 = this.Z4.b(this.f17632e0 + "gxvar_Img_cuponelegido");
        this.f17668j4 = "";
        this.f17646g2 = this.Z4.b(this.f17632e0 + "gxvar_Img_cupones");
        this.f17675k4 = "";
        this.f17652h2 = this.Z4.b(this.f17632e0 + "gxvar_Img_aplicado");
        this.f17682l4 = "";
        this.f17659i2 = this.Z4.b(this.f17632e0 + "gxvar_Img_quitarcupon");
        this.f17689m4 = "";
        this.f17701o2 = this.Z4.b(this.f17632e0 + "gxvar_Imgon");
        this.f17731s4 = "";
        this.f17708p2 = this.Z4.b(this.f17632e0 + "gxvar_Imgoff");
        this.f17738t4 = "";
        this.f17715q2 = this.Z4.b(this.f17632e0 + "gxvar_Iconocierraaviso");
        this.f17745u4 = "";
        this.f17722r2 = this.Z4.b(this.f17632e0 + "gxvar_Iconocancelacion");
        this.f17751v4 = "";
        b2.b bVar2 = this.Z4;
        this.f17670k = (short) d0.lval(bVar2.b(this.f17632e0 + "gxvar_Idformato"));
        this.f17729s2 = this.Z4.b(this.f17632e0 + "gxvar_Imgvisamaster");
        this.f17757w4 = "";
        this.f17736t2 = this.Z4.b(this.f17632e0 + "gxvar_Imgamex");
        this.f17763x4 = "";
        this.f17743u2 = this.Z4.b(this.f17632e0 + "gxvar_Imgcheckvm");
        this.f17769y4 = "";
        this.f17749v2 = this.Z4.b(this.f17632e0 + "gxvar_Imgcheckam");
        this.f17775z4 = "";
        this.G0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Patchpagofl"));
        this.H0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Amexsafekey"));
        this.I0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Patchriesgo"));
        this.J0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Isorderpypl"));
        this.K0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Isorderonline"));
        this.L0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Isorderdelivery"));
        this.N0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Pago_combinado"));
        this.O0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Pago_efectivo"));
        b2.b bVar3 = this.Z4;
        this.f17677l = (short) d0.lval(bVar3.b(this.f17632e0 + "gxvar_Pago_paypal"));
        this.P0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Controladorcierre"));
        this.f17761x2 = this.Z4.b(this.f17632e0 + "gxvar_Descripcioncupon");
        this.B2 = this.Z4.b(this.f17632e0 + "gxvar_Json");
        this.f17679l1 = this.Z4.b(this.f17632e0 + "gxvar_Monedero");
        this.A2 = this.Z4.b(this.f17632e0 + "gxvar_Cpromocionesjson");
        this.f17669j5 = (h2.p) this.Z4.getObject(this.f17632e0 + "gxvar_Sdttarjetae");
        this.f17732s5 = (SdtSDTTarjetaPrincipal) this.Z4.getObject(this.f17632e0 + "gxvar_Sdttarjetaprincipal");
        this.S0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Mostrarbotoncancelar"));
        this.E2 = this.Z4.b(this.f17632e0 + "gxvar_Textobotonconfirmar");
        this.T0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Pagocombinado_activo"));
        this.U0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Acepto_pago_combinado"));
        this.S = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Pagominboni"), ".");
        this.V0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Continuar"));
        this.U = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Montobonipagar"), ".");
        this.V = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Diferencia"), ".");
        b2.b bVar4 = this.Z4;
        this.f17684m = (short) d0.lval(bVar4.b(this.f17632e0 + "gxvar_Funcion"));
        this.W0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Bbvaactivar"));
        this.V2 = this.Z4.b(this.f17632e0 + "gxvar_Msgpuntosbbva");
        b2.b bVar5 = this.Z4;
        this.f17691n = (short) d0.lval(bVar5.b(this.f17632e0 + "gxvar_Tiempoedicion"));
        this.W2 = this.Z4.b(this.f17632e0 + "gxvar_Mensaje");
        b2.b bVar6 = this.Z4;
        this.f17698o = (short) d0.lval(bVar6.b(this.f17632e0 + "gxvar_Totalmonederos"));
        this.X2 = this.Z4.b(this.f17632e0 + "gxvar_Walletjson");
        this.f17649g5 = (h2.p) this.Z4.getObject(this.f17632e0 + "gxvar_Sdtwallets");
        this.f17742u1 = this.Z4.b(this.f17632e0 + "gxvar_Tokenrestric");
        this.f17655h5 = (h2.p) this.Z4.getObject(this.f17632e0 + "gxvar_Sdtpromocionenviogratis");
        this.X0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Bonbiootp"));
        this.X = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Bonpagomin"), ".");
        this.Y2 = this.Z4.b(this.f17632e0 + "gxvar_Numeroboni");
        this.Y0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Error"));
        this.T = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Saldo"), ".");
        this.T2 = this.Z4.b(this.f17632e0 + "gxvar_Auxnumeroboni");
        this.R = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Costoenvio"), ".");
        this.Y = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Reserva"), ".");
        this.Z = h2.g.a0(this.Z4.b(this.f17632e0 + "gxvar_Totalimportemonedero"), ".");
        b2.b bVar7 = this.Z4;
        this.f17705p = (short) d0.lval(bVar7.b(this.f17632e0 + "gxvar_Montominimo"));
        this.Z0 = d0.boolval(this.Z4.b(this.f17632e0 + "gxvar_Fechanacimientovisible"));
        this.U2 = this.Z4.b(this.f17632e0 + "gxvar_Fechanacimiento");
        this.G2 = this.Z4.b(this.f17632e0 + "gxvar_Image4");
        this.A4 = "";
        this.H2 = this.Z4.b(this.f17632e0 + "gxvar_Imagemcarcontra");
        this.B4 = "";
        this.I2 = this.Z4.b(this.f17632e0 + "gxvar_Image6");
        this.C4 = "";
        this.J2 = this.Z4.b(this.f17632e0 + "gxvar_Image5");
        this.D4 = "";
        this.K2 = this.Z4.b(this.f17632e0 + "gxvar_Imgmonedero");
        this.E4 = "";
        this.Q2 = this.Z4.b(this.f17632e0 + "gxvar_Imagevisa");
        this.F4 = "";
        this.R2 = this.Z4.b(this.f17632e0 + "gxvar_Imagemaster");
        this.G4 = "";
        this.M2 = this.Z4.b(this.f17632e0 + "gxvar_Image3");
        this.H4 = "";
        this.S2 = this.Z4.b(this.f17632e0 + "gxvar_Image2");
        this.I4 = "";
        this.L2 = this.Z4.b(this.f17632e0 + "gxvar_Image7");
        this.J4 = "";
        this.P2 = this.Z4.b(this.f17632e0 + "gxvar_Icovaleelectronico");
        this.K4 = "";
        this.O2 = this.Z4.b(this.f17632e0 + "gxvar_Image8");
        this.L4 = "";
        this.N2 = this.Z4.b(this.f17632e0 + "gxvar_Imgcash");
        this.M4 = "";
        b2.b bVar8 = this.Z4;
        this.f17656i = (byte) d0.lval(bVar8.b(this.f17632e0 + "gxvar_Policy"));
        b2.b bVar9 = this.Z4;
        this.f17712q = (short) d0.lval(bVar9.b(this.f17632e0 + "gxvar_Lb_enable_property"));
        b2.b bVar10 = this.Z4;
        this.f17719r = (short) d0.lval(bVar10.b(this.f17632e0 + "gxvar_Lb_bio"));
        this.Z2 = this.Z4.b(this.f17632e0 + "gxvar_Authtitle");
        this.f17611a3 = this.Z4.b(this.f17632e0 + "gxvar_Authdescription");
        new SdtLog(this.f28598a, this.f28599b).m("refresh Pago", "BITACORA");
        this.B = 1;
        while (this.B <= this.f17655h5.size()) {
            h2.p pVar = this.f17655h5;
            pVar.D((SdtsdtPromocionEnvioGratis_Promocion) pVar.elementAt(this.B - 1));
            StringBuilder sb24 = new StringBuilder();
            sb24.append(this.f17617b3);
            sb24.append(d0.strcmp(this.f17617b3, "") == 0 ? "" : ", ");
            sb24.append("[\"Tablaenviogridseparador\",\"Class\",\"");
            sb24.append(d0.encodeJSON(this.T1));
            sb24.append("\"]");
            this.f17617b3 = sb24.toString();
            String str2 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str2;
            this.f17613a5.l(str2, 0);
            this.f17617b3 = "";
            this.B++;
        }
        this.C = 1;
        while (this.C <= this.X4.size()) {
            h2.p pVar2 = this.X4;
            pVar2.D((SdtsdtPatrocinadosCodigos_ItemPatrocinado) pVar2.elementAt(this.C - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Pago", "BITACORA");
            String str3 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str3;
            this.f17619b5.l(str3, 0);
            this.f17617b3 = "";
            this.C++;
        }
        this.D = 1;
        while (this.D <= this.V4.size()) {
            h2.p pVar3 = this.V4;
            pVar3.D((SdtSdtBancosMSI_SdtBancosMSIItem) pVar3.elementAt(this.D - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Pago", "BITACORA");
            String str4 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str4;
            this.f17625c5.l(str4, 0);
            this.f17617b3 = "";
            this.D++;
        }
        this.E = 1;
        while (this.E <= this.W4.size()) {
            h2.p pVar4 = this.W4;
            pVar4.D((SdtSdtConsultaMSI_SdtConsultaMSIItem) pVar4.elementAt(this.E - 1));
            this.f17609a1 = ((SdtSdtConsultaMSI_SdtConsultaMSIItem) this.W4.E()).getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes() == ((long) this.f17726s);
            StringBuilder sb25 = new StringBuilder();
            sb25.append(this.f17617b3);
            sb25.append(d0.strcmp(this.f17617b3, "") == 0 ? "" : ", ");
            sb25.append("[\"Table61\",\"Visible\",\"");
            sb25.append(d0.encodeJSON(d0.booltostr(this.f17609a1)));
            sb25.append("\"]");
            this.f17617b3 = sb25.toString();
            String str5 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str5;
            this.f17631d5.l(str5, 0);
            this.f17617b3 = "";
            this.E++;
        }
        this.F = 1;
        while (this.F <= this.f17669j5.size()) {
            h2.p pVar5 = this.f17669j5;
            pVar5.D((SdtSDTTarjetaP) pVar5.elementAt(this.F - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Pago", "BITACORA");
            String str6 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str6;
            this.f17637e5.l(str6, 0);
            this.f17617b3 = "";
            this.F++;
        }
        this.G = 1;
        while (this.G <= this.f17649g5.size()) {
            h2.p pVar6 = this.f17649g5;
            pVar6.D((SdtsdtWallets_sdtWalletsItem) pVar6.elementAt(this.G - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Pago", "BITACORA");
            String str7 = "[" + this.f17617b3 + "]";
            this.f17617b3 = str7;
            this.f17643f5.l(str7, 0);
            this.f17617b3 = "";
            this.G++;
        }
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdtpromocionenviogratis(this.f17613a5.Z(false));
        this.f17613a5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdtpatrocinadoscodigos(this.f17619b5.Z(false));
        this.f17619b5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdtbancos(this.f17625c5.Z(false));
        this.f17625c5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdtconsultamsi(this.f17631d5.Z(false));
        this.f17631d5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdttarjetae(this.f17637e5.Z(false));
        this.f17637e5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxprops_sdtwallets(this.f17643f5.Z(false));
        this.f17643f5.clear();
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdtpromocionenviogratis(this.f17655h5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdtpatrocinadoscodigos(this.X4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdtbancos(this.V4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdtconsultamsi(this.W4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdttarjetae(this.f17669j5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdtwallets(this.f17649g5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sucursalnombre(this.f17623c3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcarrito(this.K3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcarrito_gxi(this.B1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imghorario(this.L3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imghorario_gxi(this.C1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgpago(this.M3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgpago_gxi(this.D1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_cupones(this.f17675k4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_cupones_gxi(this.f17646g2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_aplicado(this.f17682l4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_aplicado_gxi(this.f17652h2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_quitarcupon(this.f17689m4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_quitarcupon_gxi(this.f17659i2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_cuponelegido(this.f17668j4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_cuponelegido_gxi(this.f17640f2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Descripcioncupon(this.f17761x2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagentarjeta(this.N4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagentarjeta_gxi(this.f17629d3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Infoedicionpedido(this.f17697n5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image4(this.A4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image4_gxi(this.G2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagemcarcontra(this.B4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagemcarcontra_gxi(this.H2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image6(this.C4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image6_gxi(this.I2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image5(this.D4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image5_gxi(this.J2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Montobonipagar(this.U);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgmonedero(this.E4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgmonedero_gxi(this.K2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image7(this.J4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image7_gxi(this.L2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image3(this.H4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image3_gxi(this.M2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcash(this.M4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcash_gxi(this.N2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image8(this.L4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image8_gxi(this.O2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icovaleelectronico(this.K4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icovaleelectronico_gxi(this.P2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagevisa(this.F4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagevisa_gxi(this.Q2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagemaster(this.G4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imagemaster_gxi(this.R2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image2(this.I4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Image2_gxi(this.S2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_ic_tarjeta_sel(this.R3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_ic_tarjeta_sel_gxi(this.J1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdttarjetaprincipal(this.f17732s5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_radio_tarjeta_sel(this.S3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_radio_tarjeta_sel_gxi(this.K1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Timbrestexto(this.f17635e3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Monedero(this.f17679l1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Totalarticulos(this.L);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Costoenvio(this.R);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Subtotal(this.O);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Ahorro(this.f17672k1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Timbresabonados(this.f17733t);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pesosabonados(this.f17608a0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Totalpedido(this.P);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Timer(this.M);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgagregatarjetab(this.U3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgagregatarjetab_gxi(this.N1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Cvv(this.f17641f3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Auxnumeroboni(this.T2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Contratarjeta(this.f17647g3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Component(this.f17653h3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Fechanacimiento(this.U2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Descripcionmensaje(this.f17660i3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcerrar(this.N3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcerrar_gxi(this.F1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Mensajetitulo(this.f17667j3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Mensajedescripcion(this.f17674k3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Logo(this.Z3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Logo_gxi(this.S1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Barraticket(this.f17681l3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Timertick(this.f17740u);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Promociondescripcion(this.f17688m3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Codigopatrocinados(this.f17695n3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icocuponvalido(this.W3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icocuponvalido_gxi(this.P1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Codigomensajeinvalido(this.f17702o3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Codigomensajevalido(this.f17709p3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img2cerrar(this.O3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img2cerrar_gxi(this.G1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Monederocodigo(this.f17716q3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Alwayson(this.f17612a4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Alwayson_gxi(this.W1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Dummy(this.f17746v);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Cardmensaje(this.f17723r3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcheckvm(this.f17769y4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcheckvm_gxi(this.f17743u2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgvisamaster(this.f17757w4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgvisamaster_gxi(this.f17729s2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcheckam(this.f17775z4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcheckam_gxi(this.f17749v2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgamex(this.f17763x4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgamex_gxi(this.f17736t2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Monederoayuimage(this.P3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Monederoayuimage_gxi(this.H1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcerrarmon(this.Q3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgcerrarmon_gxi(this.I1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoradioseleccionado(this.Y3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoradioseleccionado_gxi(this.R1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgaddtarjeta(this.f17624c4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgaddtarjeta_gxi(this.Y1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconono(this.f17642f4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconono_gxi(this.f17616b2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconosicolor(this.f17636e4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconosicolor_gxi(this.f17610a2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icopagotodo(this.O4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icopagotodo_gxi(this.f17730s3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icopagootro(this.P4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icopagootro_gxi(this.f17737t3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Otroimporte(this.f17614b0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoimgimporte(this.Q4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoimgimporte_gxi(this.f17744u3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icononocolor(this.f17648g4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icononocolor_gxi(this.f17622c2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconosi(this.f17630d4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconosi_gxi(this.Z1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_P_numero(this.f17750v3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Fechanacimientoaux(this.f17756w3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Date(this.D0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sdt_mone_consultardatos(this.f17711p5);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_P_correo(this.f17762x3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Telefono(this.N);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Titulologo(this.f17618b4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Titulologo_gxi(this.X1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Cronometro(this.f17752w);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconocierraaviso(this.f17745u4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconocierraaviso_gxi(this.f17715q2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconocancelacion(this.f17751v4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Iconocancelacion_gxi(this.f17722r2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_pagocombi(this.R4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Img_pagocombi_gxi(this.f17768y3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Vdummy(this.f17758x);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Origenotp(this.f17774z3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Tokenorigen(this.A3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Sucursalid(this.f17770z);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Autbinw(this.f17658i1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Clienteid(this.J);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Carritoid(this.K);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Strclieid(this.f17700o1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pgmname(this.f17765y0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Tokenrestric(this.f17742u1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Formatoseleccionado(this.f17665j1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Tipoentrega(this.f17663j);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoradiovacio(this.X3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Icoradiovacio_gxi(this.Q1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Funcion(this.f17684m);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Mostrarbotoncancelar(this.S0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Textobotonconfirmar(this.E2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Textobotoncancelar(this.B3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Numeroboni(this.Y2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pago_combinado(this.N0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pedidoeditado(this.f17615b1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Bbvaactivar(this.W0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Acepto_pago_combinado(this.U0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Continuar(this.V0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Saldo(this.T);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pagominboni(this.S);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Bonbiootp(this.X0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Bonpagomin(this.X);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Lb_bio(this.f17719r);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Lb_enable_property(this.f17712q);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Policy(this.f17656i);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Authtitle(this.Z2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Authdescription(this.f17611a3);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pago_paypal(this.f17677l);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pagocombinado_activo(this.T0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Patchpagofl(this.G0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Amexsafekey(this.H0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Reservagranel(this.f17707p1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Patchriesgo(this.I0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Fechanacimientovisible(this.Z0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Totalimportemonedero(this.Z);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Total(this.Q);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Diferencia(this.V);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Reserva(this.Y);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Cpromocionesjson(this.A2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Isorderonline(this.K0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Securetknjson(this.f17714q1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Pago_efectivo(this.O0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Succfmt(this.L1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Error(this.Y0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Mensaje(this.W2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Controladorcierre(this.P0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Isorderpypl(this.J0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Menuseccion(this.E1);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Totalmonederos(this.f17698o);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Checkimg(this.f17654h4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Checkimg_gxi(this.f17628d2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Uncheckimg(this.f17661i4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Uncheckimg_gxi(this.f17634e2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Isorderdelivery(this.L0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Json(this.B2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgon(this.f17731s4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgon_gxi(this.f17701o2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgoff(this.f17738t4);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Imgoff_gxi(this.f17708p2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Msgpuntosbbva(this.V2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Tiempoedicion(this.f17691n);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Walletjson(this.X2);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Montominimo(this.f17705p);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Mostrarmonedero(this.E0);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Idformato(this.f17670k);
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxdynprop("[ " + this.V1 + " ]");
        this.V1 = "";
        this.f17739t5.setgxTv_SdtCheckPago_Level_DetailSdt_Gxdyncall("[ " + this.C3 + " ]");
        this.C3 = "";
        p();
    }
}
