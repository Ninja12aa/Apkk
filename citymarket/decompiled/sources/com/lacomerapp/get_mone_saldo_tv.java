package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class get_mone_saldo_tv extends y implements b2.g {
    private String A;
    private b2.h B;
    private b2.h C;
    private b2.d D;
    private SdtSDT_Mone_Saldo_Header[] E;
    private h2.p[] F;
    private String[] G;
    private boolean[] H;
    private h2.p I;
    private SdtSDT_Mone_Saldo_Header J;
    private SdtSDT_Mone_Saldo_Linea K;
    private SdtSDTService L;
    private SdtSDTService[] M;
    private SdtSDTService_HeaderItem N;
    private SdtSDT_Mone_Response_Saldo O;
    private SdtSDT_Mone_Response_Saldo_listaSaldosItem P;
    private SdtsdtStoreLCC Q;

    /* renamed from: i, reason: collision with root package name */
    private int f18165i;

    /* renamed from: j, reason: collision with root package name */
    private long f18166j;

    /* renamed from: k, reason: collision with root package name */
    private String f18167k;

    /* renamed from: l, reason: collision with root package name */
    private String f18168l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18169m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18170n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18171o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f18172p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18173q;

    /* renamed from: r, reason: collision with root package name */
    private String f18174r;

    /* renamed from: s, reason: collision with root package name */
    private String f18175s;

    /* renamed from: t, reason: collision with root package name */
    private String f18176t;

    /* renamed from: u, reason: collision with root package name */
    private String f18177u;

    /* renamed from: v, reason: collision with root package name */
    private String f18178v;

    /* renamed from: w, reason: collision with root package name */
    private String f18179w;

    /* renamed from: x, reason: collision with root package name */
    private String f18180x;

    /* renamed from: y, reason: collision with root package name */
    private String f18181y;

    /* renamed from: z, reason: collision with root package name */
    private String f18182z;

    public get_mone_saldo_tv(int i10) {
        super(i10, new u0(get_mone_saldo_tv.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, SdtSDT_Mone_Saldo_Header[] sdtSDT_Mone_Saldo_HeaderArr, h2.p[] pVarArr, String[] strArr, boolean[] zArr) {
        this.f18176t = str;
        this.f18177u = str2;
        this.f18166j = j10;
        this.f18178v = str3;
        this.f18179w = str4;
        this.E = sdtSDT_Mone_Saldo_HeaderArr;
        this.F = pVarArr;
        this.G = strArr;
        this.H = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDT_Mone_Saldo_Header[] sdtSDT_Mone_Saldo_HeaderArr = {new SdtSDT_Mone_Saldo_Header()};
        h2.p[] pVarArr = {new h2.p(SdtSDT_Mone_Saldo_Linea.class, "SDT_Mone_Saldo_Linea", "LaComerApp_PerfHorario", this.f28598a)};
        String[] strArr = {""};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteID")), hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), sdtSDT_Mone_Saldo_HeaderArr, pVarArr, strArr, zArr);
        b2.d j10 = b2.a.f5233a.j("", "SDT_Mone_Saldo_Header", null);
        SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header = sdtSDT_Mone_Saldo_HeaderArr[0];
        if (sdtSDT_Mone_Saldo_Header != null) {
            sdtSDT_Mone_Saldo_Header.sdttoentity(j10);
        }
        hVar.b("SDT_Mone_Saldo_Header", j10);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDT_Mone_Saldo_Linea sdtSDT_Mone_Saldo_Linea = (SdtSDT_Mone_Saldo_Linea) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Mone_Saldo_Linea", null, f10);
                sdtSDT_Mone_Saldo_Linea.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Arr_SDT_Mone_Saldo_Linea", f10);
        hVar.b("Mensaje", d0.trim(strArr[0]));
        hVar.b("Error", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.J;
        this.F[0] = this.I;
        this.G[0] = this.f18180x;
        this.H[0] = this.f18170n;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, SdtSDT_Mone_Saldo_Header[] sdtSDT_Mone_Saldo_HeaderArr, h2.p[] pVarArr, String[] strArr, boolean[] zArr) {
        k(str, str2, j10, str3, str4, sdtSDT_Mone_Saldo_HeaderArr, pVarArr, strArr, zArr);
    }

    public void l() {
        this.J = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
        this.I = new h2.p(SdtSDT_Mone_Saldo_Linea.class, "SDT_Mone_Saldo_Linea", "LaComerApp_PerfHorario", this.f28598a);
        this.f18180x = "";
        this.f18167k = "";
        this.f18181y = "";
        this.Q = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
        this.f18174r = "";
        this.f18175s = "";
        this.L = new SdtSDTService(this.f28598a, this.f28599b);
        this.M = new SdtSDTService[1];
        this.N = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
        this.f18182z = "";
        this.A = "";
        this.f18172p = new boolean[1];
        this.f18168l = "";
        this.f18169m = new String[1];
        this.O = new SdtSDT_Mone_Response_Saldo(this.f28598a, this.f28599b);
        this.P = new SdtSDT_Mone_Response_Saldo_listaSaldosItem(this.f28598a, this.f28599b);
        this.K = new SdtSDT_Mone_Saldo_Linea(this.f28598a, this.f28599b);
        this.f18167k = "Get_Mone_Saldo_TV";
    }

    protected void m() {
        String str;
        this.f18172p[0] = this.f18171o;
        this.f18169m[0] = this.f18181y;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18176t, this.f18166j, true, this.f18167k, this.f18172p, this.f18169m);
        boolean z10 = this.f18172p[0];
        this.f18171o = z10;
        this.f18181y = this.f18169m[0];
        if (z10) {
            SdtsdtStoreLCC sdtsdtStoreLCC = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.Q = sdtsdtStoreLCC;
            sdtsdtStoreLCC.setgxTv_SdtsdtStoreLCC_Obj(this.f18167k);
            this.Q.setgxTv_SdtsdtStoreLCC_Clienteid(this.f18166j);
            this.Q.setgxTv_SdtsdtStoreLCC_Monedero(this.f18178v);
            this.Q.setgxTv_SdtsdtStoreLCC_Tipo((short) 2);
            String str2 = this.f18174r;
            this.f18168l = str2;
            this.f18169m[0] = str2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.Q.toJSonString(false, true), this.f18169m);
            this.f18174r = this.f18169m[0];
            this.f18168l = this.f18175s;
            b2.h m10 = b2.a.f5233a.m();
            this.B = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18174r));
            this.f18169m[0] = this.f18168l;
            b2.h c10 = b2.a.f5233a.c("pstorecomer", this.B);
            this.C = c10;
            if (c10 != null) {
                this.f18168l = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f18175s = this.f18168l;
            SdtsdtStoreLCC sdtsdtStoreLCC2 = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.Q = sdtsdtStoreLCC2;
            sdtsdtStoreLCC2.fromJSonString(new lpem_001d(this.f28598a, this.f28599b).k(this.f18175s), null);
            if (this.Q.getgxTv_SdtsdtStoreLCC_Resp() > 0) {
                b2.h m11 = b2.a.f5233a.m();
                this.B = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaMonederoMovilSecure"));
                this.B.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaMonederoMovilSecure")));
                this.M[0] = this.L;
                b2.h c11 = b2.a.f5233a.c("obtieneparametrosservicio", this.B);
                this.C = c11;
                if (c11 != null) {
                    b2.d dVar = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.D = dVar;
                    if (dVar != null) {
                        if (this.L == null) {
                            this.L = new SdtSDTService(this.f28598a, this.f28599b);
                        }
                        this.L.entitytosdt(this.D);
                    }
                }
                SdtSDTService_HeaderItem sdtSDTService_HeaderItem = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
                this.N = sdtSDTService_HeaderItem;
                sdtSDTService_HeaderItem.setgxTv_SdtSDTService_HeaderItem_Key("X-Authorization");
                this.f18168l = "";
                this.f18169m[0] = "";
                new lpem_001d(this.f28598a, this.f28599b).j(this.f18177u, this.f18169m);
                String str3 = this.f18169m[0];
                this.f18168l = str3;
                this.N.setgxTv_SdtSDTService_HeaderItem_Value(str3);
                this.L.getgxTv_SdtSDTService_Headers().l(this.N, 0);
                this.L.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
                this.L.setgxTv_SdtSDTService_Serviciolog(this.f18167k);
                this.L.setgxTv_SdtSDTService_Serviciohabcache(false);
                this.L.setgxTv_SdtSDTService_Serviciourl(this.L.getgxTv_SdtSDTService_Servicioname() + "?tipoConsulta=1&clieTarjeta=" + this.f18178v + "&email=" + this.f18179w);
                String jSonString = this.L.toJSonString(false, true);
                this.f18182z = jSonString;
                this.f18168l = jSonString;
                this.f18169m[0] = jSonString;
                new lpem_001e(this.f28598a, this.f28599b).j(this.f18182z, this.f18169m);
                String str4 = this.f18169m[0];
                this.f18168l = str4;
                this.f18182z = str4;
                b2.h m12 = b2.a.f5233a.m();
                this.B = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18182z));
                this.f18169m[0] = this.A;
                this.f18172p[0] = this.f18170n;
                b2.h c12 = b2.a.f5233a.c("httpclientsecure_execute", this.B);
                this.C = c12;
                if (c12 != null) {
                    this.A = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.f18170n = d0.boolval(this.C.k("2"));
                }
                String str5 = this.A;
                this.f18168l = str5;
                this.f18169m[0] = str5;
                new lpem_001d(this.f28598a, this.f28599b).j(this.A, this.f18169m);
                String str6 = this.f18169m[0];
                this.f18168l = str6;
                this.A = str6;
                this.f18173q = this.L.fromJSonString(str6, null);
                if (this.f18170n) {
                    this.f18180x = this.L.getgxTv_SdtSDTService_Servicioerrdescription();
                } else {
                    this.O.fromJSonString(this.L.getgxTv_SdtSDTService_Servicioresponse(), null);
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Clientenombre(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Nombre());
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Notarjeta(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Clietarjeta());
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Fechaalta(d0.strReplace(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Fecharegistro(), " ", ""));
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Fechaconsulta(d0.strReplace(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Fechatransac(), " ", ""));
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Horaconsulta(d0.strReplace(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Horatransac(), " ", ""));
                    this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Estatus(this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Msgtandem());
                    this.f18165i = 1;
                    while (this.f18165i <= this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos().size()) {
                        this.P = (SdtSDT_Mone_Response_Saldo_listaSaldosItem) this.O.getgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos().elementAt(this.f18165i - 1);
                        SdtSDT_Mone_Saldo_Linea sdtSDT_Mone_Saldo_Linea = new SdtSDT_Mone_Saldo_Linea(this.f28598a, this.f28599b);
                        this.K = sdtSDT_Mone_Saldo_Linea;
                        sdtSDT_Mone_Saldo_Linea.setgxTv_SdtSDT_Mone_Saldo_Linea_Promocion(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Descripcion()));
                        this.K.setgxTv_SdtSDT_Mone_Saldo_Linea_Saldo(this.f28600c.format(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Saldopromo(), "ZZZ9.99"));
                        if (d0.strcmp(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini(), "") != 0 && d0.strcmp(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini(), "-") != 0) {
                            this.K.setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion(d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini()), 1, 6) + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini()), 9, 2) + " a " + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivafin()), 1, 6) + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini()), 9, 2));
                        }
                        if (d0.strcmp(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini(), "") != 0 && d0.strcmp(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini(), "-") != 0) {
                            this.K.setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje(d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini()), 1, 6) + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini()), 9, 2) + " a " + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjefin()), 1, 6) + d0.substring(d0.trim(this.P.getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjefin()), 9, 2));
                        }
                        this.I.l(this.K, 0);
                        this.f18165i++;
                    }
                }
                this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Nota("<P ALIGN=\"justify\">Da clic <b>aquí</b> para consultar tu saldo puntos payback. Al hacer clic en esta liga se abrirá el sitio de internet de PayBack dónde podrás consultar el saldo y estado de cuenta completo de tu monedero PayBack, es importante que para poder ingresar en él, tengas a tu alcance tu número de monedero y NIP, el cuál te debió haber llegoado al momento de tu inscripción, en caso de no contar con tu NIP te puedes comunicar al Centro de Atención Telefónica del programa PayBack al teléfono 018008383570 dónde te podrán asistir al respecto.</P>");
                this.J.setgxTv_SdtSDT_Mone_Saldo_Header_Link("https://www.payback.mx/mi-monedero");
                i();
            }
            this.f18170n = true;
            str = "Error de validacion";
        } else {
            this.f18170n = true;
            str = "Error de comunicación";
        }
        this.f18180x = str;
        i();
    }
}
