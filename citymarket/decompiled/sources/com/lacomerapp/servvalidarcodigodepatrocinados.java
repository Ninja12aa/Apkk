package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class servvalidarcodigodepatrocinados extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private b2.h E;
    private b2.h F;
    private b2.d G;
    private boolean[] H;
    private String[] I;
    private h2.p J;
    private SdtSDTService K;
    private SdtSDTService[] L;
    private SdtSDTRespuestaValidaCodigoError M;
    private SdtSDTRespuestaValidaCodigo N;
    private SdtsdtPatrocinadosCodigos_ItemPatrocinado O;

    /* renamed from: i, reason: collision with root package name */
    private short f22561i;

    /* renamed from: j, reason: collision with root package name */
    private int f22562j;

    /* renamed from: k, reason: collision with root package name */
    private long f22563k;

    /* renamed from: l, reason: collision with root package name */
    private String f22564l;

    /* renamed from: m, reason: collision with root package name */
    private String f22565m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f22566n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22567o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22568p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22569q;

    /* renamed from: r, reason: collision with root package name */
    private boolean[] f22570r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f22571s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f22572t;

    /* renamed from: u, reason: collision with root package name */
    private String f22573u;

    /* renamed from: v, reason: collision with root package name */
    private String f22574v;

    /* renamed from: w, reason: collision with root package name */
    private String f22575w;

    /* renamed from: x, reason: collision with root package name */
    private String f22576x;

    /* renamed from: y, reason: collision with root package name */
    private String f22577y;

    /* renamed from: z, reason: collision with root package name */
    private String f22578z;

    public servvalidarcodigodepatrocinados(int i10) {
        super(i10, new u0(servvalidarcodigodepatrocinados.class), "");
    }

    private void k(String str, String str2, long j10, String str3, short s10, h2.p pVar, boolean[] zArr, String[] strArr) {
        this.f22573u = str;
        this.f22574v = str2;
        this.f22563k = j10;
        this.f22575w = str3;
        this.f22561i = s10;
        this.J = pVar;
        this.H = zArr;
        this.I = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtsdtPatrocinadosCodigos_ItemPatrocinado.class, "ItemPatrocinado", "LaComerApp_PerfHorario", this.f28598a);
        boolean[] zArr = {false};
        String[] strArr = {""};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteId"));
        String k12 = hVar.k("Codigo");
        short lval2 = (short) d0.lval(hVar.k("PromocionId"));
        List<b2.d> list = (List) hVar.a("SDTPatrocinadosCodigos");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado = new SdtsdtPatrocinadosCodigos_ItemPatrocinado();
                sdtsdtPatrocinadosCodigos_ItemPatrocinado.entitytosdt(dVar);
                pVar.add(sdtsdtPatrocinadosCodigos_ItemPatrocinado);
            }
        }
        j(k10, k11, lval, k12, lval2, pVar, zArr, strArr);
        hVar.b("ProcesoExitoso", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("ValidacionMensaje", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.H[0] = this.f22567o;
        this.I[0] = this.f22576x;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, short s10, h2.p pVar, boolean[] zArr, String[] strArr) {
        k(str, str2, j10, str3, s10, pVar, zArr, strArr);
    }

    public void l() {
        this.f22576x = "";
        this.f22564l = "";
        this.f22577y = "";
        this.f22578z = "";
        this.K = new SdtSDTService(this.f28598a, this.f28599b);
        this.L = new SdtSDTService[1];
        this.A = "";
        this.B = "";
        this.f22570r = new boolean[1];
        this.f22565m = "";
        this.f22566n = new String[1];
        this.C = "";
        this.M = new SdtSDTRespuestaValidaCodigoError(this.f28598a, this.f28599b);
        this.D = "";
        this.N = new SdtSDTRespuestaValidaCodigo(this.f28598a, this.f28599b);
        this.O = new SdtsdtPatrocinadosCodigos_ItemPatrocinado(this.f28598a, this.f28599b);
        this.f22564l = "servValidarCodigoDePatrocinados";
    }

    protected void m() {
        String str;
        this.f22570r[0] = this.f22568p;
        this.f22566n[0] = this.f22577y;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22573u, this.f22563k, true, this.f22564l, this.f22570r, this.f22566n);
        boolean z10 = this.f22570r[0];
        this.f22568p = z10;
        this.f22577y = this.f22566n[0];
        if (z10) {
            this.f22578z = "EnvioGratis_ValidaCupon";
            b2.h m10 = b2.a.f5233a.m();
            this.E = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22578z));
            this.E.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.f22578z)));
            this.L[0] = this.K;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.E);
            this.F = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.G = dVar;
                if (dVar != null) {
                    if (this.K == null) {
                        this.K = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.K.entitytosdt(this.G);
                }
            }
            this.A = d0.trim(this.K.getgxTv_SdtSDTService_Servicioname()) + "?cte=" + d0.trim(this.f28600c.format(h2.k.d(this.f22563k), "ZZZZZZZZZ9")) + "&cpn=" + d0.trim(this.f22575w) + "&pdc=" + d0.trim(d0.str(this.f22561i, 4, 0));
            this.K.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
            this.K.setgxTv_SdtSDTService_Serviciourl(this.A);
            this.K.setgxTv_SdtSDTService_Serviciolog(this.f22564l);
            String jSonString = this.K.toJSonString(false, true);
            this.B = jSonString;
            this.f22565m = jSonString;
            this.f22566n[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.B, this.f22566n);
            String str2 = this.f22566n[0];
            this.f22565m = str2;
            this.B = str2;
            b2.h m11 = b2.a.f5233a.m();
            this.E = m11;
            String[] strArr = this.f22566n;
            String str3 = this.B;
            strArr[0] = str3;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str3));
            this.f22570r[0] = this.f22569q;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.E);
            this.F = c11;
            if (c11 != null) {
                this.B = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22569q = d0.boolval(this.F.k("2"));
            }
            String str4 = this.B;
            this.f22565m = str4;
            this.f22566n[0] = str4;
            new lpem_001d(this.f28598a, this.f28599b).j(this.B, this.f22566n);
            String str5 = this.f22566n[0];
            this.f22565m = str5;
            this.B = str5;
            this.f22571s = this.K.fromJSonString(str5, null);
            if (this.f22569q) {
                this.f22567o = false;
                this.f22576x = "CÓDIGO INVÁLIDO";
                b2.h m12 = b2.a.f5233a.m();
                this.E = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22564l));
                this.E.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error : " + d0.trim(d0.str(this.K.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)) + " " + d0.trim(this.K.getgxTv_SdtSDTService_Servicioerrdescription())));
                this.F = b2.a.f5233a.c("log_guarda_error", this.E);
            } else {
                String str6 = this.K.getgxTv_SdtSDTService_Servicioresponse();
                this.C = str6;
                this.M.fromJSonString(str6, null);
                String jSonString2 = this.M.toJSonString(false, true);
                this.D = jSonString2;
                if (d0.strcmp("", jSonString2) == 0 || !this.M.getgxTv_SdtSDTRespuestaValidaCodigoError_Error()) {
                    this.N.fromJSonString(this.C, null);
                    boolean z11 = this.N.getgxTv_SdtSDTRespuestaValidaCodigo_Valid();
                    this.f22567o = z11;
                    this.f22572t = false;
                    if (z11) {
                        this.f22562j = 1;
                        while (true) {
                            if (this.f22562j > this.J.size()) {
                                break;
                            }
                            SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado = (SdtsdtPatrocinadosCodigos_ItemPatrocinado) this.J.elementAt(this.f22562j - 1);
                            this.O = sdtsdtPatrocinadosCodigos_ItemPatrocinado;
                            if (d0.strcmp(sdtsdtPatrocinadosCodigos_ItemPatrocinado.getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo(), this.f22575w) == 0) {
                                this.f22572t = true;
                                break;
                            }
                            this.f22562j++;
                        }
                        if (this.f22572t) {
                            this.f22567o = false;
                            str = "EL CÓDIGO YA FUE AGREGADO";
                        } else {
                            str = "CÓDIGO VÁLIDO";
                        }
                    } else {
                        this.f22576x = "CÓDIGO INVÁLIDO";
                    }
                } else {
                    this.f22567o = false;
                    str = d0.upper(this.M.getgxTv_SdtSDTRespuestaValidaCodigoError_Message());
                }
            }
            i();
        }
        this.f22567o = false;
        str = "Error de comunicación";
        this.f22576x = str;
        i();
    }
}
