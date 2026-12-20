package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class get_tipopromociones extends y implements b2.g {
    private String A;
    private b2.h B;
    private b2.h C;
    private b2.d D;
    private h2.p[] E;
    private h2.p F;
    private SdtSDT_Mone_Response_TipoPromociones G;
    private SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem H;
    private SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem I;
    private SdtSDTService J;
    private SdtSDTService[] K;
    private SdtSDTService_HeaderItem L;
    private SdtsdtStoreLCC M;

    /* renamed from: i, reason: collision with root package name */
    private int f18201i;

    /* renamed from: j, reason: collision with root package name */
    private long f18202j;

    /* renamed from: k, reason: collision with root package name */
    private String f18203k;

    /* renamed from: l, reason: collision with root package name */
    private String f18204l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18205m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18206n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18207o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f18208p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18209q;

    /* renamed from: r, reason: collision with root package name */
    private String f18210r;

    /* renamed from: s, reason: collision with root package name */
    private String f18211s;

    /* renamed from: t, reason: collision with root package name */
    private String f18212t;

    /* renamed from: u, reason: collision with root package name */
    private String f18213u;

    /* renamed from: v, reason: collision with root package name */
    private String f18214v;

    /* renamed from: w, reason: collision with root package name */
    private String f18215w;

    /* renamed from: x, reason: collision with root package name */
    private String f18216x;

    /* renamed from: y, reason: collision with root package name */
    private String f18217y;

    /* renamed from: z, reason: collision with root package name */
    private String f18218z;

    public get_tipopromociones(int i10) {
        super(i10, new u0(get_tipopromociones.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, h2.p[] pVarArr) {
        this.f18212t = str;
        this.f18213u = str2;
        this.f18202j = j10;
        this.f18214v = str3;
        this.f18215w = str4;
        this.E = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.class, "SDT_Mone_TipoPromocionItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteID")), hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem sdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem = (SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Mone_TipoPromocion.SDT_Mone_TipoPromocionItem", null, f10);
                sdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDT_Mone_TipoPromocion", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.F;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, h2.p[] pVarArr) {
        k(str, str2, j10, str3, str4, pVarArr);
    }

    public void l() {
        this.F = new h2.p(SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.class, "SDT_Mone_TipoPromocionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18203k = "";
        this.f18216x = "";
        this.M = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
        this.f18210r = "";
        this.f18211s = "";
        this.J = new SdtSDTService(this.f28598a, this.f28599b);
        this.K = new SdtSDTService[1];
        this.L = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
        this.f18217y = "";
        this.f18218z = "";
        this.f18208p = new boolean[1];
        this.f18204l = "";
        this.f18205m = new String[1];
        this.G = new SdtSDT_Mone_Response_TipoPromociones(this.f28598a, this.f28599b);
        this.H = new SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem(this.f28598a, this.f28599b);
        this.I = new SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem(this.f28598a, this.f28599b);
        this.A = "";
        this.f18203k = "Get_TipoPromociones";
    }

    protected void m() {
        String str;
        this.f18208p[0] = this.f18206n;
        this.f18205m[0] = this.f18216x;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18212t, this.f18202j, true, this.f18203k, this.f18208p, this.f18205m);
        boolean z10 = this.f18208p[0];
        this.f18206n = z10;
        this.f18216x = this.f18205m[0];
        if (z10) {
            SdtsdtStoreLCC sdtsdtStoreLCC = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.M = sdtsdtStoreLCC;
            sdtsdtStoreLCC.setgxTv_SdtsdtStoreLCC_Obj(this.f18203k);
            this.M.setgxTv_SdtsdtStoreLCC_Clienteid(this.f18202j);
            this.M.setgxTv_SdtsdtStoreLCC_Monedero(this.f18214v);
            this.M.setgxTv_SdtsdtStoreLCC_Tipo((short) 2);
            String str2 = this.f18210r;
            this.f18204l = str2;
            this.f18205m[0] = str2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.M.toJSonString(false, true), this.f18205m);
            this.f18210r = this.f18205m[0];
            this.f18204l = this.f18211s;
            b2.h m10 = b2.a.f5233a.m();
            this.B = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18210r));
            this.f18205m[0] = this.f18204l;
            b2.h c10 = b2.a.f5233a.c("pstorecomer", this.B);
            this.C = c10;
            if (c10 != null) {
                this.f18204l = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f18211s = this.f18204l;
            SdtsdtStoreLCC sdtsdtStoreLCC2 = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.M = sdtsdtStoreLCC2;
            sdtsdtStoreLCC2.fromJSonString(new lpem_001d(this.f28598a, this.f28599b).k(this.f18211s), null);
            if (this.M.getgxTv_SdtsdtStoreLCC_Resp() > 0) {
                b2.h m11 = b2.a.f5233a.m();
                this.B = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaMonederoMovilSecure"));
                this.B.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaMonederoMovilSecure")));
                this.K[0] = this.J;
                b2.h c11 = b2.a.f5233a.c("obtieneparametrosservicio", this.B);
                this.C = c11;
                if (c11 != null) {
                    b2.d dVar = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.D = dVar;
                    if (dVar != null) {
                        if (this.J == null) {
                            this.J = new SdtSDTService(this.f28598a, this.f28599b);
                        }
                        this.J.entitytosdt(this.D);
                    }
                }
                SdtSDTService_HeaderItem sdtSDTService_HeaderItem = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
                this.L = sdtSDTService_HeaderItem;
                sdtSDTService_HeaderItem.setgxTv_SdtSDTService_HeaderItem_Key("X-Authorization");
                this.f18204l = "";
                this.f18205m[0] = "";
                new lpem_001d(this.f28598a, this.f28599b).j(this.f18213u, this.f18205m);
                String str3 = this.f18205m[0];
                this.f18204l = str3;
                this.L.setgxTv_SdtSDTService_HeaderItem_Value(str3);
                this.J.getgxTv_SdtSDTService_Headers().l(this.L, 0);
                this.J.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
                this.J.setgxTv_SdtSDTService_Serviciolog(this.f18203k);
                this.J.setgxTv_SdtSDTService_Serviciohabcache(false);
                this.J.setgxTv_SdtSDTService_Serviciourl(this.J.getgxTv_SdtSDTService_Servicioname() + "?tipoConsulta=7&clieTarjeta=" + this.f18214v + "&email=" + this.f18215w);
                String jSonString = this.J.toJSonString(false, true);
                this.f18217y = jSonString;
                this.f18204l = jSonString;
                this.f18205m[0] = jSonString;
                new lpem_001e(this.f28598a, this.f28599b).j(this.f18217y, this.f18205m);
                String str4 = this.f18205m[0];
                this.f18204l = str4;
                this.f18217y = str4;
                b2.h m12 = b2.a.f5233a.m();
                this.B = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18217y));
                this.f18205m[0] = this.f18218z;
                this.f18208p[0] = this.f18207o;
                b2.h c12 = b2.a.f5233a.c("httpclientsecure_execute", this.B);
                this.C = c12;
                if (c12 != null) {
                    this.f18218z = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.f18207o = d0.boolval(this.C.k("2"));
                }
                String str5 = this.f18218z;
                this.f18204l = str5;
                this.f18205m[0] = str5;
                new lpem_001d(this.f28598a, this.f28599b).j(this.f18218z, this.f18205m);
                String str6 = this.f18205m[0];
                this.f18204l = str6;
                this.f18218z = str6;
                this.f18209q = this.J.fromJSonString(str6, null);
                if (this.f18207o) {
                    str = this.J.getgxTv_SdtSDTService_Servicioerrdescription();
                } else {
                    this.G.fromJSonString(this.J.getgxTv_SdtSDTService_Servicioresponse(), null);
                    if (this.G.getgxTv_SdtSDT_Mone_Response_TipoPromociones_Estatus() == 0) {
                        this.f18201i = 1;
                        while (this.f18201i <= this.G.getgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo().size()) {
                            this.H = (SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem) this.G.getgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo().elementAt(this.f18201i - 1);
                            SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem sdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem = new SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem(this.f28598a, this.f28599b);
                            this.I = sdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem;
                            sdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.setgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Id(d0.trim(d0.str(this.H.getgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Tipopromocion(), 10, 5)));
                            this.I.setgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Nombre(d0.trim(this.H.getgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Promocion()));
                            this.F.l(this.I, 0);
                            this.f18201i++;
                        }
                        i();
                    }
                    this.f18207o = true;
                    str = this.G.getgxTv_SdtSDT_Mone_Response_TipoPromociones_Mensaje();
                }
            } else {
                this.f18207o = true;
                str = "Error de validacion";
            }
        } else {
            this.f18207o = true;
            str = "Error de comunicación";
        }
        this.A = str;
        i();
    }

    public get_tipopromociones(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
