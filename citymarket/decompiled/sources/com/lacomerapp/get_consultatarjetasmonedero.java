package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class get_consultatarjetasmonedero extends y implements b2.g {
    private b2.d A;
    private h2.p[] B;
    private h2.p C;
    private SdtSDT_Mone_Cuenta D;
    private SdtSDTService E;
    private SdtSDTService[] F;
    private SdtSDT_Mone_Response_ConsultaTarjeta G;
    private SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem H;

    /* renamed from: i, reason: collision with root package name */
    private byte f18129i;

    /* renamed from: j, reason: collision with root package name */
    private int f18130j;

    /* renamed from: k, reason: collision with root package name */
    private long f18131k;

    /* renamed from: l, reason: collision with root package name */
    private String f18132l;

    /* renamed from: m, reason: collision with root package name */
    private String f18133m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18134n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18135o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18136p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18137q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18138r;

    /* renamed from: s, reason: collision with root package name */
    private String f18139s;

    /* renamed from: t, reason: collision with root package name */
    private String f18140t;

    /* renamed from: u, reason: collision with root package name */
    private String f18141u;

    /* renamed from: v, reason: collision with root package name */
    private String f18142v;

    /* renamed from: w, reason: collision with root package name */
    private String f18143w;

    /* renamed from: x, reason: collision with root package name */
    private String f18144x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f18145y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f18146z;

    public get_consultatarjetasmonedero(int i10) {
        super(i10, new u0(get_consultatarjetasmonedero.class), "");
    }

    private void k(String str, String str2, long j10, byte b10, h2.p[] pVarArr) {
        this.f18139s = str;
        this.f18140t = str2;
        this.f18131k = j10;
        this.f18129i = b10;
        this.B = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDT_Mone_Cuenta.class, "SDT_Mone_Cuenta", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteID")), (byte) d0.lval(hVar.k("tipoTarjeta")), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDT_Mone_Cuenta sdtSDT_Mone_Cuenta = (SdtSDT_Mone_Cuenta) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Mone_Cuenta", null, f10);
                sdtSDT_Mone_Cuenta.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Arr_SDT_Mone_Cuenta", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.B[0] = this.C;
        h();
        g();
    }

    public void j(String str, String str2, long j10, byte b10, h2.p[] pVarArr) {
        k(str, str2, j10, b10, pVarArr);
    }

    public void l() {
        this.C = new h2.p(SdtSDT_Mone_Cuenta.class, "SDT_Mone_Cuenta", "LaComerApp_PerfHorario", this.f28598a);
        this.f18132l = "";
        this.f18141u = "";
        this.E = new SdtSDTService(this.f28598a, this.f28599b);
        this.F = new SdtSDTService[1];
        this.f18142v = "";
        this.f18143w = "";
        this.f18137q = new boolean[1];
        this.f18133m = "";
        this.f18134n = new String[1];
        this.G = new SdtSDT_Mone_Response_ConsultaTarjeta(this.f28598a, this.f28599b);
        this.H = new SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem(this.f28598a, this.f28599b);
        this.D = new SdtSDT_Mone_Cuenta(this.f28598a, this.f28599b);
        this.f18144x = "";
        this.f18132l = "Get_ConsultaTarjetasMonedero";
    }

    protected void m() {
        String str;
        this.f18137q[0] = this.f18135o;
        this.f18134n[0] = this.f18141u;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18139s, this.f18131k, true, this.f18132l, this.f18137q, this.f18134n);
        boolean z10 = this.f18137q[0];
        this.f18135o = z10;
        this.f18141u = this.f18134n[0];
        if (z10) {
            b2.h m10 = b2.a.f5233a.m();
            this.f18145y = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaTarjetasMonederoSecure"));
            this.f18145y.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaTarjetasMonederoSecure")));
            this.F[0] = this.E;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f18145y);
            this.f18146z = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.A = dVar;
                if (dVar != null) {
                    if (this.E == null) {
                        this.E = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.E.entitytosdt(this.A);
                }
            }
            this.E.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
            this.E.setgxTv_SdtSDTService_Serviciolog(this.f18132l);
            this.E.setgxTv_SdtSDTService_Serviciourl(this.E.getgxTv_SdtSDTService_Servicioname() + "?clieId=" + d0.trim(d0.str(this.f18131k, 10, 0)) + "&tipoTarjeta=" + d0.trim(d0.str(this.f18129i, 2, 0)));
            String jSonString = this.E.toJSonString(false, true);
            this.f18142v = jSonString;
            this.f18133m = jSonString;
            this.f18134n[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f18142v, this.f18134n);
            String str2 = this.f18134n[0];
            this.f18133m = str2;
            this.f18142v = str2;
            b2.h m11 = b2.a.f5233a.m();
            this.f18145y = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18142v));
            this.f18134n[0] = this.f18143w;
            this.f18137q[0] = this.f18136p;
            b2.h c11 = b2.a.f5233a.c("httpclientsecure_execute", this.f18145y);
            this.f18146z = c11;
            if (c11 != null) {
                this.f18143w = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f18136p = d0.boolval(this.f18146z.k("2"));
            }
            String str3 = this.f18143w;
            this.f18133m = str3;
            this.f18134n[0] = str3;
            new lpem_001d(this.f28598a, this.f28599b).j(this.f18143w, this.f18134n);
            String str4 = this.f18134n[0];
            this.f18133m = str4;
            this.f18143w = str4;
            this.f18138r = this.E.fromJSonString(str4, null);
            if (this.f18136p) {
                str = this.E.getgxTv_SdtSDTService_Servicioerrdescription();
            } else {
                this.G.fromJSonString(this.E.getgxTv_SdtSDTService_Servicioresponse(), null);
                if (this.G.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Status().doubleValue() == 0.0d) {
                    this.f18130j = 1;
                    while (this.f18130j <= this.G.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo().size()) {
                        this.H = (SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem) this.G.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo().elementAt(this.f18130j - 1);
                        SdtSDT_Mone_Cuenta sdtSDT_Mone_Cuenta = new SdtSDT_Mone_Cuenta(this.f28598a, this.f28599b);
                        this.D = sdtSDT_Mone_Cuenta;
                        sdtSDT_Mone_Cuenta.setgxTv_SdtSDT_Mone_Cuenta_Cuentamonedero(this.H.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Clietarjeta());
                        this.D.setgxTv_SdtSDT_Mone_Cuenta_Cuentaemail(this.H.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Email());
                        this.C.l(this.D, 0);
                        this.f18130j++;
                    }
                    i();
                }
                this.f18136p = true;
                str = this.G.getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Mensaje();
            }
        } else {
            this.f18136p = true;
            str = "Error de comunicación";
        }
        this.f18144x = str;
        i();
    }
}
