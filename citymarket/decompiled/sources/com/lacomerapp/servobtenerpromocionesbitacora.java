package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class servobtenerpromocionesbitacora extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private b2.h G;
    private b2.h H;
    private b2.d I;
    private SdtSDTService_String J;
    private SdtSDTPeticionBitacora K;
    private h2.p[] L;
    private boolean[] M;
    private b2.b N;
    private h2.p O;
    private SdtSDTService P;
    private SdtSDTService[] Q;

    /* renamed from: i, reason: collision with root package name */
    private long f22514i;

    /* renamed from: j, reason: collision with root package name */
    private long f22515j;

    /* renamed from: k, reason: collision with root package name */
    private long f22516k;

    /* renamed from: l, reason: collision with root package name */
    private long f22517l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f22518m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f22519n;

    /* renamed from: o, reason: collision with root package name */
    private String f22520o;

    /* renamed from: p, reason: collision with root package name */
    private String f22521p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f22522q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f22523r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f22524s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f22525t;

    /* renamed from: u, reason: collision with root package name */
    private boolean[] f22526u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f22527v;

    /* renamed from: w, reason: collision with root package name */
    private String f22528w;

    /* renamed from: x, reason: collision with root package name */
    private String f22529x;

    /* renamed from: y, reason: collision with root package name */
    private String f22530y;

    /* renamed from: z, reason: collision with root package name */
    private String f22531z;

    public servobtenerpromocionesbitacora(int i10) {
        super(i10, new u0(servobtenerpromocionesbitacora.class), "");
    }

    private void k(String str, String str2, long j10, long j11, long j12, long j13, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str3, String str4, String str5, h2.p[] pVarArr, boolean[] zArr) {
        this.f22528w = str;
        this.f22529x = str2;
        this.f22514i = j10;
        this.f22515j = j11;
        this.f22516k = j12;
        this.f22517l = j13;
        this.f22518m = bigDecimal;
        this.f22519n = bigDecimal2;
        this.f22530y = str3;
        this.f22531z = str4;
        this.A = str5;
        this.L = pVarArr;
        this.M = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal bigDecimal = h2.k.f28513a;
        h2.p[] pVarArr = {new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a)};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), d0.lval(hVar.k("succId")), d0.lval(hVar.k("succIdVirtual")), d0.lval(hVar.k("PedidoId")), h2.k.f(hVar.k("CostoEnvio")), h2.k.f(hVar.k("TotalPedido")), hVar.k("PromocionesAplicadasJson"), hVar.k("ListaPromocionesJson"), hVar.k("ListaCodigosJson"), pVarArr, zArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = (SdtsdtPromocionEnvioGratis_Promocion) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPromocionEnvioGratis.Promocion", null, f10);
                sdtsdtPromocionEnvioGratis_Promocion.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtPromocionEnvioGratis", f10);
        hVar.b("ExistenPromociones", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.L[0] = this.O;
        this.M[0] = this.f22523r;
        h();
        g();
    }

    public void j(String str, String str2, long j10, long j11, long j12, long j13, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str3, String str4, String str5, h2.p[] pVarArr, boolean[] zArr) {
        k(str, str2, j10, j11, j12, j13, bigDecimal, bigDecimal2, str3, str4, str5, pVarArr, zArr);
    }

    public void l() {
        this.O = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f22520o = "";
        this.B = "";
        this.N = b2.a.f5233a.k();
        this.C = "";
        this.K = new SdtSDTPeticionBitacora(this.f28598a, this.f28599b);
        this.D = "";
        this.P = new SdtSDTService(this.f28598a, this.f28599b);
        this.Q = new SdtSDTService[1];
        this.E = "";
        this.J = new SdtSDTService_String(this.f28598a, this.f28599b);
        this.F = "";
        this.f22526u = new boolean[1];
        this.f22521p = "";
        this.f22522q = new String[1];
        this.f22520o = "servObtenerPromocionesBitacora";
    }

    protected void m() {
        this.f22526u[0] = this.f22524s;
        this.f22522q[0] = this.B;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22528w, this.f22514i, false, this.f22520o, this.f22526u, this.f22522q);
        boolean z10 = this.f22526u[0];
        this.f22524s = z10;
        this.B = this.f22522q[0];
        if (z10) {
            this.O.H(this.f22530y, null);
            this.N.a("PromocionesAplicadas");
            if (this.O.size() > 0) {
                this.f22523r = true;
            } else {
                this.f22523r = false;
            }
            this.C = "EnvioGratis_BitacoraExtended";
            this.K.setgxTv_SdtSDTPeticionBitacora_Succid(this.f22515j);
            this.K.setgxTv_SdtSDTPeticionBitacora_Succidvirtual(this.f22516k);
            this.K.setgxTv_SdtSDTPeticionBitacora_Idpedido(this.f22517l);
            this.K.getgxTv_SdtSDTPeticionBitacora_Promociones().H(this.f22531z, null);
            this.K.setgxTv_SdtSDTPeticionBitacora_Costoenviohorario(this.f22518m);
            this.K.setgxTv_SdtSDTPeticionBitacora_Totalcarritohorario(this.f22519n);
            this.K.getgxTv_SdtSDTPeticionBitacora_Cupones().H(this.A, null);
            this.D = this.K.toJSonString(false, true);
            b2.h m10 = b2.a.f5233a.m();
            this.G = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.C));
            this.G.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.C)));
            this.Q[0] = this.P;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.G);
            this.H = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.I = dVar;
                if (dVar != null) {
                    if (this.P == null) {
                        this.P = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.P.entitytosdt(this.I);
                }
            }
            this.E = d0.trim(this.P.getgxTv_SdtSDTService_Servicioname());
            this.P.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.POST);
            this.P.setgxTv_SdtSDTService_Serviciourl(this.E);
            this.P.setgxTv_SdtSDTService_Serviciolog(this.f22520o);
            this.J.setgxTv_SdtSDTService_String_Valor(this.D);
            this.P.getgxTv_SdtSDTService_Strings().l(this.J, 0);
            String jSonString = this.P.toJSonString(false, true);
            this.F = jSonString;
            this.f22521p = jSonString;
            this.f22522q[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.F, this.f22522q);
            String str = this.f22522q[0];
            this.f22521p = str;
            this.F = str;
            b2.h m11 = b2.a.f5233a.m();
            this.G = m11;
            String[] strArr = this.f22522q;
            String str2 = this.F;
            strArr[0] = str2;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str2));
            this.f22526u[0] = this.f22525t;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.G);
            this.H = c11;
            if (c11 != null) {
                this.F = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22525t = d0.boolval(this.H.k("2"));
            }
            String str3 = this.F;
            this.f22521p = str3;
            this.f22522q[0] = str3;
            new lpem_001d(this.f28598a, this.f28599b).j(this.F, this.f22522q);
            String str4 = this.f22522q[0];
            this.f22521p = str4;
            this.F = str4;
            this.f22527v = this.P.fromJSonString(str4, null);
            if (this.f22525t) {
                b2.h m12 = b2.a.f5233a.m();
                this.G = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22520o));
                this.G.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error : " + d0.trim(d0.str(this.P.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)) + " | " + this.P.getgxTv_SdtSDTService_Servicioerrdescription()));
                this.H = b2.a.f5233a.c("log_guarda_error", this.G);
            }
        }
        i();
    }

    public servobtenerpromocionesbitacora(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
