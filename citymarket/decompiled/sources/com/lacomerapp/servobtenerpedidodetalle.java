package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.math.MathContext;

/* loaded from: classes3.dex */
public final class servobtenerpedidodetalle extends y implements b2.g {
    private boolean A;
    private SdtRespuestaPedidoDetalle A0;
    private boolean B;
    private SdtRespuestaPedidoDetalle_articulosItem B0;
    private boolean C;
    private SdtSDTProducto C0;
    private String D;
    private SdtSDTService D0;
    private String E;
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
    private String f22470a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22471b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22472c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f22473d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f22474e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f22475f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f22476g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f22477h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f22478i;

    /* renamed from: i0, reason: collision with root package name */
    private b2.h f22479i0;

    /* renamed from: j, reason: collision with root package name */
    private short f22480j;

    /* renamed from: j0, reason: collision with root package name */
    private b2.h f22481j0;

    /* renamed from: k, reason: collision with root package name */
    private int f22482k;

    /* renamed from: k0, reason: collision with root package name */
    private SdtPeticionPedidoDetalle f22483k0;

    /* renamed from: l, reason: collision with root package name */
    private int f22484l;

    /* renamed from: l0, reason: collision with root package name */
    private byte[] f22485l0;

    /* renamed from: m, reason: collision with root package name */
    private int f22486m;

    /* renamed from: m0, reason: collision with root package name */
    private String[] f22487m0;

    /* renamed from: n, reason: collision with root package name */
    private long f22488n;

    /* renamed from: n0, reason: collision with root package name */
    private String[] f22489n0;

    /* renamed from: o, reason: collision with root package name */
    private long f22490o;

    /* renamed from: o0, reason: collision with root package name */
    private String[] f22491o0;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f22492p;

    /* renamed from: p0, reason: collision with root package name */
    private short[] f22493p0;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal f22494q;

    /* renamed from: q0, reason: collision with root package name */
    private BigDecimal[] f22495q0;

    /* renamed from: r, reason: collision with root package name */
    private BigDecimal f22496r;

    /* renamed from: r0, reason: collision with root package name */
    private String[] f22497r0;

    /* renamed from: s, reason: collision with root package name */
    private BigDecimal f22498s;

    /* renamed from: s0, reason: collision with root package name */
    private int[] f22499s0;

    /* renamed from: t, reason: collision with root package name */
    private BigDecimal f22500t;

    /* renamed from: t0, reason: collision with root package name */
    private int[] f22501t0;

    /* renamed from: u, reason: collision with root package name */
    private BigDecimal f22502u;

    /* renamed from: u0, reason: collision with root package name */
    private boolean[] f22503u0;

    /* renamed from: v, reason: collision with root package name */
    private BigDecimal f22504v;

    /* renamed from: v0, reason: collision with root package name */
    private h2.p[] f22505v0;

    /* renamed from: w, reason: collision with root package name */
    private String f22506w;

    /* renamed from: w0, reason: collision with root package name */
    private boolean[] f22507w0;

    /* renamed from: x, reason: collision with root package name */
    private String f22508x;

    /* renamed from: x0, reason: collision with root package name */
    private String[] f22509x0;

    /* renamed from: y, reason: collision with root package name */
    private String[] f22510y;

    /* renamed from: y0, reason: collision with root package name */
    private s6.c f22511y0;

    /* renamed from: z, reason: collision with root package name */
    private String f22512z;

    /* renamed from: z0, reason: collision with root package name */
    private h2.p f22513z0;

    public servobtenerpedidodetalle(int i10) {
        super(i10, new u0(servobtenerpedidodetalle.class), "");
    }

    private void k(String str, long j10, long j11, byte[] bArr, String[] strArr, String[] strArr2, String[] strArr3, short[] sArr, BigDecimal[] bigDecimalArr, String[] strArr4, int[] iArr, int[] iArr2, boolean[] zArr, h2.p[] pVarArr, boolean[] zArr2, String[] strArr5) {
        this.D = str;
        this.f22488n = j10;
        this.f22490o = j11;
        this.f22485l0 = bArr;
        this.f22487m0 = strArr;
        this.f22489n0 = strArr2;
        this.f22491o0 = strArr3;
        this.f22493p0 = sArr;
        this.f22495q0 = bigDecimalArr;
        this.f22497r0 = strArr4;
        this.f22499s0 = iArr;
        this.f22501t0 = iArr2;
        this.f22503u0 = zArr;
        this.f22505v0 = pVarArr;
        this.f22507w0 = zArr2;
        this.f22509x0 = strArr5;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        BigDecimal[] bigDecimalArr = {h2.k.f28513a};
        String[] strArr4 = {""};
        boolean[] zArr = {false};
        h2.p[] pVarArr = {new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a)};
        boolean[] zArr2 = {false};
        String[] strArr5 = {""};
        j(hVar.k("Formato"), d0.lval(hVar.k("ClienteId")), d0.lval(hVar.k("PedidoId")), new byte[]{0}, strArr, strArr2, strArr3, new short[]{0}, bigDecimalArr, strArr4, new int[]{0}, new int[]{0}, zArr, pVarArr, zArr2, strArr5);
        hVar.b("PedidoOrigen", d0.trim(d0.str(r6[0], 2, 0)));
        hVar.b("Observaciones", d0.trim(strArr[0]));
        hVar.b("Direccion", d0.trim(strArr2[0]));
        hVar.b("CodigoPostal", d0.trim(strArr3[0]));
        hVar.b("TotalArticulos", d0.trim(d0.str(r2[0], 4, 0)));
        hVar.b("TotalPedido", d0.trim(d0.str(bigDecimalArr[0], 18, 2)));
        hVar.b("Estatus", d0.trim(strArr4[0]));
        hVar.b("SucursalId", d0.trim(d0.str(r24[0], 8, 0)));
        hVar.b("SucursalVirtualId", d0.trim(d0.str(r25[0], 8, 0)));
        hVar.b("EsPedidoVirtual", d0.trim(d0.booltostr(zArr[0])));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", null, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Productos", f10);
        hVar.b("Error", d0.trim(d0.booltostr(zArr2[0])));
        hVar.b("ErrorMensaje", d0.trim(strArr5[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22485l0[0] = this.f22478i;
        this.f22487m0[0] = this.E;
        this.f22489n0[0] = this.F;
        this.f22491o0[0] = this.f22506w;
        this.f22493p0[0] = this.f22480j;
        this.f22495q0[0] = this.f22492p;
        this.f22497r0[0] = this.G;
        this.f22499s0[0] = this.f22482k;
        this.f22501t0[0] = this.f22484l;
        this.f22503u0[0] = this.A;
        this.f22505v0[0] = this.f22513z0;
        this.f22507w0[0] = this.B;
        this.f22509x0[0] = this.H;
        h();
        g();
    }

    public void j(String str, long j10, long j11, byte[] bArr, String[] strArr, String[] strArr2, String[] strArr3, short[] sArr, BigDecimal[] bigDecimalArr, String[] strArr4, int[] iArr, int[] iArr2, boolean[] zArr, h2.p[] pVarArr, boolean[] zArr2, String[] strArr5) {
        k(str, j10, j11, bArr, strArr, strArr2, strArr3, sArr, bigDecimalArr, strArr4, iArr, iArr2, zArr, pVarArr, zArr2, strArr5);
    }

    public void l() {
        this.E = "";
        this.F = "";
        this.f22506w = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f22492p = bigDecimal;
        this.G = "";
        this.f22513z0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.H = "";
        this.I = "";
        this.D0 = new SdtSDTService(this.f28598a, this.f28599b);
        this.J = "";
        this.K = "";
        this.f22470a0 = "";
        this.L = "";
        this.f22471b0 = "";
        this.M = "";
        this.f22472c0 = "";
        this.N = "";
        this.f22473d0 = "";
        this.O = "";
        this.f22474e0 = "";
        this.P = "";
        this.f22475f0 = "";
        this.Q = "";
        this.f22476g0 = "";
        this.R = "";
        this.f22477h0 = "";
        this.S = "";
        this.f22508x = "";
        this.T = "";
        this.f22510y = new String[1];
        this.U = "";
        this.f22483k0 = new SdtPeticionPedidoDetalle(this.f28598a, this.f28599b);
        this.V = "";
        this.f22511y0 = new s6.c();
        this.A0 = new SdtRespuestaPedidoDetalle(this.f28598a, this.f28599b);
        this.B0 = new SdtRespuestaPedidoDetalle_articulosItem(this.f28598a, this.f28599b);
        this.C0 = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.W = "";
        this.X = "";
        this.f22494q = bigDecimal;
        this.f22496r = bigDecimal;
        this.f22498s = bigDecimal;
        this.Y = "";
        this.f22500t = bigDecimal;
        this.f22502u = bigDecimal;
        this.f22504v = bigDecimal;
        this.Z = "";
        this.f22512z = "servObtenerPedidoDetalle";
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0501  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String str;
        SdtSDTProducto sdtSDTProducto;
        String c10;
        SdtSDTProducto sdtSDTProducto2;
        String str2;
        this.f22510y[0] = this.I;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("ImagenArticulo", this.f22510y);
        String str3 = this.f22510y[0];
        this.I = str3;
        this.D0.fromJSonString(str3, null);
        this.J = this.D0.getgxTv_SdtSDTService_Serviciobaseurl();
        this.f22510y[0] = this.K;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("PORC_MUESTRA_OFERTA", this.f22510y);
        this.K = this.f22510y[0];
        this.f22470a0 = this.f28599b.j().c("6eaf388a-d77d-4625-ac70-415d3720f186", "", this.f28599b.j().g());
        this.L = h2.r.d(this.f28599b.j().c("6eaf388a-d77d-4625-ac70-415d3720f186", "", this.f28599b.j().g()), this.f28599b.j());
        if (d0.strcmp(this.D, "LC") == 0) {
            this.f22471b0 = this.f28599b.j().c("fcc19989-a7c7-4f45-ae06-ed9b9df3b878", "", this.f28599b.j().g());
            this.M = h2.r.d(this.f28599b.j().c("fcc19989-a7c7-4f45-ae06-ed9b9df3b878", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22472c0 = this.f28599b.j().c("2fa02153-20ca-43bc-af0f-d9fbbfb2b38f", "", this.f28599b.j().g());
            this.N = h2.r.d(this.f28599b.j().c("2fa02153-20ca-43bc-af0f-d9fbbfb2b38f", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "884971ad-6883-4804-8803-844563f0e0c8";
        } else {
            if (d0.strcmp(this.D, "F") != 0) {
                if (d0.strcmp(this.D, "CM") == 0) {
                    this.f22471b0 = this.f28599b.j().c("17b13031-975e-4fcf-af07-5422a2eb8bdb", "", this.f28599b.j().g());
                    this.M = h2.r.d(this.f28599b.j().c("17b13031-975e-4fcf-af07-5422a2eb8bdb", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22472c0 = this.f28599b.j().c("2cdd9c11-4790-4cc6-9d39-a06f05a4130a", "", this.f28599b.j().g());
                    this.N = h2.r.d(this.f28599b.j().c("2cdd9c11-4790-4cc6-9d39-a06f05a4130a", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22473d0 = this.f28599b.j().c("86f4bcad-d3c4-4366-96c2-28fb2ca94ac0", "", this.f28599b.j().g());
                    this.O = h2.r.d(this.f28599b.j().c("86f4bcad-d3c4-4366-96c2-28fb2ca94ac0", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22474e0 = this.f28599b.j().c("1a8a3cd7-e85e-4123-8678-566486e0ded0", "", this.f28599b.j().g());
                    this.P = h2.r.d(this.f28599b.j().c("1a8a3cd7-e85e-4123-8678-566486e0ded0", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22475f0 = this.f28599b.j().c("b3786d30-b089-44db-9017-cdee9fcd3a98", "", this.f28599b.j().g());
                    this.Q = h2.r.d(this.f28599b.j().c("b3786d30-b089-44db-9017-cdee9fcd3a98", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22476g0 = this.f28599b.j().c("3de13f8f-d526-43ab-9639-23d635fffec9", "", this.f28599b.j().g());
                    this.R = h2.r.d(this.f28599b.j().c("3de13f8f-d526-43ab-9639-23d635fffec9", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22477h0 = this.f28599b.j().c("6fe4741f-b770-4dc0-9e5b-e3868abb660d", "", this.f28599b.j().g());
                    this.S = h2.r.d(this.f28599b.j().c("6fe4741f-b770-4dc0-9e5b-e3868abb660d", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22510y[0] = this.f22508x;
                    new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("MUESTRA_DESCUENTOS_CM", this.f22510y);
                    this.f22508x = this.f22510y[0];
                }
                this.T = "";
                this.f22513z0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
                this.f22510y[0] = this.I;
                new prc_servicioslocal(this.f28598a, this.f28599b).j("EdicionPedido_ConsultaPedido", this.f22510y);
                String str4 = this.f22510y[0];
                this.I = str4;
                this.D0.fromJSonString(str4, null);
                this.U = d0.trim(this.D0.getgxTv_SdtSDTService_Servicioname());
                this.f22483k0.setgxTv_SdtPeticionPedidoDetalle_Pediid(this.f22490o);
                String jSonString = this.f22483k0.toJSonString(false, true);
                this.V = jSonString;
                this.f22511y0.d(jSonString);
                this.f22511y0.q(this.D0.getgxTv_SdtSDTService_Serviciohost());
                this.f22511y0.s(this.D0.getgxTv_SdtSDTService_Servicioport());
                this.f22511y0.p(this.D0.getgxTv_SdtSDTService_Serviciobaseurl());
                this.f22511y0.v(this.D0.getgxTv_SdtSDTService_Serviciosecure());
                this.f22511y0.b("Content-type", "application/json; charset=utf-8");
                this.f22511y0.f(HttpMethods.POST, this.U);
                if (this.f22511y0.h() != 0) {
                    String o10 = this.f22511y0.o();
                    this.V = o10;
                    this.A0.fromJSonString(o10, null);
                    if (this.A0.getgxTv_SdtRespuestaPedidoDetalle_Status() == 0) {
                        this.A = false;
                        this.B = false;
                        this.G = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedistat();
                        String str5 = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedicoment();
                        this.E = str5;
                        String strReplace = d0.strReplace(str5, "- Deseo recibir llamada de confirmación.", "");
                        this.E = strReplace;
                        String strReplace2 = d0.strReplace(strReplace, "- No deseo recibir llamada de confirmación.", "");
                        this.E = strReplace2;
                        String strReplace3 = d0.strReplace(strReplace2, "En caso de que algún producto no esté disponible, mándenme el mejor sustituto respetando precio original.", "");
                        this.E = strReplace3;
                        this.E = d0.strReplace(strReplace3, "En caso de que algún producto no esté disponible, envíenme solamente los productos que si tengan.", "");
                        this.f22482k = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Succid();
                        this.f22484l = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Succidvirtual();
                        if (this.A0.getgxTv_SdtRespuestaPedidoDetalle_Peditipo() == 5) {
                            this.f22478i = (byte) 2;
                        } else {
                            this.f22478i = (byte) 1;
                        }
                        if (this.f22484l > 0) {
                            this.A = true;
                        }
                        String str6 = d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedicalle()) + " " + d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedinumint());
                        this.F = str6;
                        this.F = d0.trim(str6);
                        String str7 = this.F + " " + d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedicolonia()) + " " + d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pediciudad());
                        this.F = str7;
                        this.F = d0.trim(str7);
                        this.F += " " + d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pediedo()) + " " + d0.trim(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedidircp());
                        this.f22506w = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedidircp();
                        this.f22492p = this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedicostotot().add(this.A0.getgxTv_SdtRespuestaPedidoDetalle_Pedicostoenv());
                        this.f22486m = 1;
                        while (this.f22486m <= this.A0.getgxTv_SdtRespuestaPedidoDetalle_Articulos().size()) {
                            this.B0 = (SdtRespuestaPedidoDetalle_articulosItem) this.A0.getgxTv_SdtRespuestaPedidoDetalle_Articulos().elementAt(this.f22486m - 1);
                            this.C = false;
                            this.C0 = new SdtSDTProducto(this.f28598a, this.f28599b);
                            if (d0.strcmp(this.T, d0.trim(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepdes())) != 0) {
                                String trim = d0.trim(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepdes());
                                this.T = trim;
                                this.C0.setgxTv_SdtSDTProducto_Departamentodescripcion(trim);
                            }
                            this.C0.setgxTv_SdtSDTProducto_Artean(d0.trim(d0.str(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artean(), 14, 0)));
                            this.C0.setgxTv_SdtSDTProducto_Productodesc(d0.trim(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdes()));
                            this.C0.setgxTv_SdtSDTProducto_Precio(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprecio());
                            this.C0.setgxTv_SdtSDTProducto_Artequiv(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artequiv());
                            this.C0.setgxTv_SdtSDTProducto_Carritoartobs(d0.trim(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artobs()));
                            this.C0.setgxTv_SdtSDTProducto_Artgranel(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artgranel());
                            this.C0.setgxTv_SdtSDTProducto_Departamentoid((long) h2.k.b(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpasid()));
                            this.C0.setgxTv_SdtSDTProducto_Artimg(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artimg());
                            this.C0.setgxTv_SdtSDTProducto_Articuloscompra(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articuloscompra());
                            this.C0.setgxTv_SdtSDTProducto_Articulospaga(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articulospaga());
                            this.C0.setgxTv_SdtSDTProducto_Conenvioexpres(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artexpress());
                            if (this.C0.getgxTv_SdtSDTProducto_Articuloscompra() != 0 && this.C0.getgxTv_SdtSDTProducto_Articulospaga() != 0) {
                                this.C0.setgxTv_SdtSDTProducto_Articulospromocion(d0.trim(d0.str(this.C0.getgxTv_SdtSDTProducto_Articuloscompra(), 4, 0)) + " x " + d0.trim(d0.str(this.C0.getgxTv_SdtSDTProducto_Articulospaga(), 4, 0)));
                                if (this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promoporcentaje().doubleValue() == 50.0d) {
                                    this.C0.setgxTv_SdtSDTProducto_Articulospromocion(this.C0.getgxTv_SdtSDTProducto_Articulospromocion() + " ½");
                                }
                            }
                            this.C0.setgxTv_SdtSDTProducto_Carritoartunidad((byte) this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Unidadvta());
                            if (this.C0.getgxTv_SdtSDTProducto_Artgranel()) {
                                this.C0.setgxTv_SdtSDTProducto_Carritoartcantidad(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcant());
                                if (this.C0.getgxTv_SdtSDTProducto_Carritoartunidad() != 2 && this.C0.getgxTv_SdtSDTProducto_Carritoartunidad() == 1) {
                                    BigDecimal divide = this.C0.getgxTv_SdtSDTProducto_Carritoartcantidad().divide(this.C0.getgxTv_SdtSDTProducto_Artequiv(), MathContext.DECIMAL128);
                                    this.f22494q = divide;
                                    this.f22494q = d0.roundDecimal(divide, 0);
                                    this.W = this.C0.getgxTv_SdtSDTProducto_Carritoartcantidad().doubleValue() == 1.0d ? "Pieza" : "Piezas";
                                    this.X = d0.trim(d0.str(d0.Int(h2.k.b(this.f22494q)), 10, 0));
                                    this.C0.setgxTv_SdtSDTProducto_Carritoartunidadimg(this.f22471b0);
                                    sdtSDTProducto2 = this.C0;
                                    str2 = this.M;
                                } else {
                                    this.W = "Kg";
                                    this.X = d0.trim(d0.str(this.C0.getgxTv_SdtSDTProducto_Carritoartcantidad(), 13, 3));
                                    this.C0.setgxTv_SdtSDTProducto_Carritoartunidadimg(this.f22472c0);
                                    sdtSDTProducto2 = this.C0;
                                    str2 = this.N;
                                }
                                sdtSDTProducto2.setgxTv_SdtSDTProducto_Carritoartunidadimg_gxi(str2);
                                if (d0.strcmp("", this.C0.getgxTv_SdtSDTProducto_Carritoartobs()) == 0) {
                                    this.C0.setgxTv_SdtSDTProducto_Observaciones(this.f22470a0);
                                    this.C0.setgxTv_SdtSDTProducto_Observaciones_gxi(this.L);
                                    this.C0.setgxTv_SdtSDTProducto_Enableobservaciones(false);
                                } else {
                                    this.C0.setgxTv_SdtSDTProducto_Observaciones(this.f22473d0);
                                    this.C0.setgxTv_SdtSDTProducto_Observaciones_gxi(this.O);
                                    this.C0.setgxTv_SdtSDTProducto_Enableobservaciones(true);
                                }
                            } else {
                                BigDecimal bigDecimal = this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcant();
                                this.f22494q = bigDecimal;
                                this.W = bigDecimal.doubleValue() == 1.0d ? "Pieza" : "Piezas";
                                this.X = d0.trim(d0.str(d0.Int(h2.k.b(this.f22494q)), 10, 0));
                            }
                            this.f22496r = this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprecio();
                            this.C0.setgxTv_SdtSDTProducto_Preciounitariofinaltxt("$ " + d0.trim(d0.str(this.f22496r, 18, 2)));
                            this.C0.setgxTv_SdtSDTProducto_Preciounitariooriginaltxt("");
                            this.C0.setgxTv_SdtSDTProducto_Preciolineatotaltxt("$ " + d0.trim(d0.str(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Arttotal(), 18, 2)));
                            if (h2.k.a(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprven(), this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin()) < 0) {
                                BigDecimal bigDecimal2 = this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin();
                                this.f22498s = bigDecimal2;
                                this.Y = this.f28600c.format(bigDecimal2, "ZZZ,ZZZ,ZZZ,ZZZ,ZZ9.99");
                                this.f22500t = h2.g.a0(this.K, ".");
                                this.f22502u = this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin().divide(h2.k.d(100L), MathContext.DECIMAL128).multiply(this.f22500t);
                                BigDecimal subtract = this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin().subtract(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprven());
                                this.f22504v = subtract;
                                if ((h2.k.a(subtract, this.f22502u) >= 0 && this.f22500t.doubleValue() > 0.0d) || this.f22500t.doubleValue() == 0.0d) {
                                    this.C0.setgxTv_SdtSDTProducto_Preciounitariooriginaltxt("$" + d0.trim(d0.str(this.f22496r, 18, 2)));
                                    this.C0.setgxTv_SdtSDTProducto_Preciounitariofinaltxt("$" + d0.trim(this.Y));
                                    this.C = true;
                                }
                            }
                            if (d0.strcmp(this.D, "LC") == 0) {
                                this.C0.setgxTv_SdtSDTProducto_Unidadmostrar(this.W);
                                this.C0.setgxTv_SdtSDTProducto_Cantidadtxt(this.X);
                            } else if (d0.strcmp(this.D, "F") == 0) {
                                this.C0.setgxTv_SdtSDTProducto_Unidadmostrarverde(this.W);
                                this.C0.setgxTv_SdtSDTProducto_Cantidadtxtverde(this.X);
                            } else if (d0.strcmp(this.D, "CM") == 0) {
                                this.C0.setgxTv_SdtSDTProducto_Unidadmostrarvino(this.W);
                                this.C0.setgxTv_SdtSDTProducto_Cantidadtxtvino(this.X);
                                if (d0.strcmp(this.f22508x, "2") == 0) {
                                    this.C = false;
                                }
                            }
                            this.C0.setgxTv_SdtSDTProducto_Marca(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artmarca());
                            if (this.C0.getgxTv_SdtSDTProducto_Artimg() >= 1) {
                                String str8 = this.J + d0.trim(d0.trim(this.C0.getgxTv_SdtSDTProducto_Artean())) + "_1.jpg";
                                this.Z = str8;
                                this.C0.setgxTv_SdtSDTProducto_Imagen(str8);
                                sdtSDTProducto = this.C0;
                                c10 = this.Z;
                            } else {
                                this.C0.setgxTv_SdtSDTProducto_Imagen(this.f28599b.j().c("8e9de532-20e9-402c-9927-9c75072bc073", "", this.f28599b.j().g()));
                                sdtSDTProducto = this.C0;
                                c10 = this.f28599b.j().c("8e9de532-20e9-402c-9927-9c75072bc073", "", this.f28599b.j().g());
                            }
                            sdtSDTProducto.setgxTv_SdtSDTProducto_Imagen_gxi(h2.r.d(c10, this.f28599b.j()));
                            this.C0.setgxTv_SdtSDTProducto_Promocartulina(d0.trim(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promocartulina()));
                            if (d0.strcmp("", this.C0.getgxTv_SdtSDTProducto_Promocartulina()) != 0) {
                                this.C = true;
                                this.C0.setgxTv_SdtSDTProducto_Existepromocartulina(true);
                                this.C0.setgxTv_SdtSDTProducto_Imagenoferta(this.f22477h0);
                                this.C0.setgxTv_SdtSDTProducto_Imagenoferta_gxi(this.S);
                            } else if (this.C) {
                                this.C0.setgxTv_SdtSDTProducto_Promocartulina(d0.upper(this.C0.getgxTv_SdtSDTProducto_Productodesc()) + " DE " + this.C0.getgxTv_SdtSDTProducto_Preciounitariooriginaltxt() + " A " + this.C0.getgxTv_SdtSDTProducto_Preciounitariofinaltxt());
                                this.C0.setgxTv_SdtSDTProducto_Existepromocartulina(true);
                            }
                            if (this.C) {
                                this.C0.setgxTv_SdtSDTProducto_Oferta(this.f22476g0);
                                this.C0.setgxTv_SdtSDTProducto_Oferta_gxi(this.R);
                            }
                            this.C0.setgxTv_SdtSDTProducto_Pagadocontimbres(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Pagotimbres());
                            if (this.C0.getgxTv_SdtSDTProducto_Pagadocontimbres()) {
                                this.C0.setgxTv_SdtSDTProducto_Oferta(this.f22475f0);
                                this.C0.setgxTv_SdtSDTProducto_Oferta_gxi(this.Q);
                            }
                            this.C0.setgxTv_SdtSDTProducto_Esliquidacion(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Isremate());
                            if (this.C0.getgxTv_SdtSDTProducto_Esliquidacion()) {
                                this.C0.setgxTv_SdtSDTProducto_Oferta(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Urlimgremate());
                                this.C0.setgxTv_SdtSDTProducto_Oferta_gxi(h2.r.d(this.B0.getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Urlimgremate(), this.f28599b.j()));
                            }
                            this.f22513z0.l(this.C0, 0);
                            this.f22486m++;
                        }
                        this.f22480j = (short) this.f22513z0.size();
                    } else {
                        this.B = true;
                        this.H = "No pudimos recuperar la información de tu pedido, favor de intentar más tarde.";
                    }
                } else {
                    this.B = true;
                    this.H = "No pudimos recuperar la información de tu pedido, favor de intentar más tarde.";
                    b2.h m10 = b2.a.f5233a.m();
                    this.f22479i0 = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22512z));
                    this.f22479i0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.trim(d0.str(this.f22511y0.h(), 10, 2)) + " " + this.f22511y0.i()));
                    this.f22481j0 = b2.a.f5233a.c("log_guarda_error", this.f22479i0);
                }
                i();
            }
            this.f22471b0 = this.f28599b.j().c("6f6b224e-ef60-4938-b1f4-9f69410120c6", "", this.f28599b.j().g());
            this.M = h2.r.d(this.f28599b.j().c("6f6b224e-ef60-4938-b1f4-9f69410120c6", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22472c0 = this.f28599b.j().c("019d6cb3-fb43-4dfe-a79c-162e47ae8b15", "", this.f28599b.j().g());
            this.N = h2.r.d(this.f28599b.j().c("019d6cb3-fb43-4dfe-a79c-162e47ae8b15", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "40fe49d3-6737-45d9-9f60-234d856c295e";
        }
        this.f22473d0 = j10.c(str, "", g10);
        this.O = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.f22474e0 = this.f28599b.j().c("a5913132-c8d1-41de-901b-1128de38ce86", "", this.f28599b.j().g());
        this.P = h2.r.d(this.f28599b.j().c("a5913132-c8d1-41de-901b-1128de38ce86", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22475f0 = this.f28599b.j().c("21f5ba11-e17f-44f6-a647-f107a4be99c9", "", this.f28599b.j().g());
        this.Q = h2.r.d(this.f28599b.j().c("21f5ba11-e17f-44f6-a647-f107a4be99c9", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22476g0 = this.f28599b.j().c("5742924c-d213-4106-a82a-f6a379f87d64", "", this.f28599b.j().g());
        this.R = h2.r.d(this.f28599b.j().c("5742924c-d213-4106-a82a-f6a379f87d64", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22477h0 = this.f28599b.j().c("470f5d92-769d-4a07-94ea-e059798bd276", "", this.f28599b.j().g());
        this.S = h2.r.d(this.f28599b.j().c("470f5d92-769d-4a07-94ea-e059798bd276", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22508x = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
        this.T = "";
        this.f22513z0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.f22510y[0] = this.I;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("EdicionPedido_ConsultaPedido", this.f22510y);
        String str42 = this.f22510y[0];
        this.I = str42;
        this.D0.fromJSonString(str42, null);
        this.U = d0.trim(this.D0.getgxTv_SdtSDTService_Servicioname());
        this.f22483k0.setgxTv_SdtPeticionPedidoDetalle_Pediid(this.f22490o);
        String jSonString2 = this.f22483k0.toJSonString(false, true);
        this.V = jSonString2;
        this.f22511y0.d(jSonString2);
        this.f22511y0.q(this.D0.getgxTv_SdtSDTService_Serviciohost());
        this.f22511y0.s(this.D0.getgxTv_SdtSDTService_Servicioport());
        this.f22511y0.p(this.D0.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f22511y0.v(this.D0.getgxTv_SdtSDTService_Serviciosecure());
        this.f22511y0.b("Content-type", "application/json; charset=utf-8");
        this.f22511y0.f(HttpMethods.POST, this.U);
        if (this.f22511y0.h() != 0) {
        }
        i();
    }

    public servobtenerpedidodetalle(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
