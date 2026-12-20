package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.json.Json;
import com.google.common.net.HttpHeaders;
import com.google.maps.android.BuildConfig;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class probtienemunicipio extends y implements b2.g {
    private SdtSDTService[] A;

    /* renamed from: i, reason: collision with root package name */
    private int f19678i;

    /* renamed from: j, reason: collision with root package name */
    private String f19679j;

    /* renamed from: k, reason: collision with root package name */
    private String f19680k;

    /* renamed from: l, reason: collision with root package name */
    private String f19681l;

    /* renamed from: m, reason: collision with root package name */
    private String f19682m;

    /* renamed from: n, reason: collision with root package name */
    private String f19683n;

    /* renamed from: o, reason: collision with root package name */
    private String f19684o;

    /* renamed from: p, reason: collision with root package name */
    private String f19685p;

    /* renamed from: q, reason: collision with root package name */
    private b2.h f19686q;

    /* renamed from: r, reason: collision with root package name */
    private b2.h f19687r;

    /* renamed from: s, reason: collision with root package name */
    private b2.d f19688s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19689t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f19690u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f19691v;

    /* renamed from: w, reason: collision with root package name */
    private s6.c f19692w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDTConsultaCP f19693x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDTConsultaCP_listaColoniaVOItem f19694y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDTService f19695z;

    public probtienemunicipio(int i10) {
        super(i10, new u0(probtienemunicipio.class), "");
    }

    private void k(String str, String[] strArr, String[] strArr2, String[] strArr3) {
        this.f19680k = str;
        this.f19689t = strArr;
        this.f19690u = strArr2;
        this.f19691v = strArr3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        j(hVar.k("CodigoPostal"), strArr, strArr2, strArr3);
        hVar.b("Municipio", d0.trim(strArr[0]));
        hVar.b("Estado", d0.trim(strArr2[0]));
        hVar.b("Colonia", d0.trim(strArr3[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19689t[0] = this.f19681l;
        this.f19690u[0] = this.f19682m;
        this.f19691v[0] = this.f19683n;
        h();
        g();
    }

    public void j(String str, String[] strArr, String[] strArr2, String[] strArr3) {
        k(str, strArr, strArr2, strArr3);
    }

    public void l() {
        this.f19681l = "";
        this.f19682m = "";
        this.f19683n = "";
        this.f19684o = "";
        this.f19679j = "";
        this.f19692w = new s6.c();
        this.f19695z = new SdtSDTService(this.f28598a, this.f28599b);
        this.A = new SdtSDTService[1];
        this.f19693x = new SdtSDTConsultaCP(this.f28598a, this.f28599b);
        this.f19685p = "";
        this.f19694y = new SdtSDTConsultaCP_listaColoniaVOItem(this.f28598a, this.f28599b);
        this.f19679j = "PrObtieneMunicipio";
    }

    protected void m() {
        this.f19684o = "ConsultaCodigoPostal?codigoPostal=" + d0.trim(this.f19680k);
        b2.h m10 = b2.a.f5233a.m();
        this.f19686q = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19679j));
        this.f19686q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19684o));
        this.f19687r = b2.a.f5233a.c("log_guarda", this.f19686q);
        this.f19692w.b(HttpHeaders.ACCEPT, "application/json;charset=UTF-8");
        this.f19692w.b(HttpHeaders.CONTENT_TYPE, Json.MEDIA_TYPE);
        b2.h m11 = b2.a.f5233a.m();
        this.f19686q = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaCodigoPostal"));
        this.f19686q.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaCodigoPostal")));
        this.A[0] = this.f19695z;
        b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f19686q);
        this.f19687r = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f19688s = dVar;
            if (dVar != null) {
                if (this.f19695z == null) {
                    this.f19695z = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f19695z.entitytosdt(this.f19688s);
            }
        }
        this.f19692w.q(this.f19695z.getgxTv_SdtSDTService_Serviciohost());
        this.f19692w.s(this.f19695z.getgxTv_SdtSDTService_Servicioport());
        this.f19692w.p(this.f19695z.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f19681l = "";
        this.f19682m = "";
        this.f19692w.f(HttpMethods.GET, this.f19684o);
        if (this.f19692w.h() == 0) {
            this.f19693x.fromJSonString(this.f19692w.o(), null);
            this.f19685p = this.f19693x.getgxTv_SdtSDTConsultaCP_Mensaje();
            this.f19681l = this.f19693x.getgxTv_SdtSDTConsultaCP_Municipio();
            this.f19682m = this.f19693x.getgxTv_SdtSDTConsultaCP_Estado();
            this.f19683n = "";
            this.f19678i = 1;
            if (1 <= this.f19693x.getgxTv_SdtSDTConsultaCP_Listacoloniavo().size()) {
                SdtSDTConsultaCP_listaColoniaVOItem sdtSDTConsultaCP_listaColoniaVOItem = (SdtSDTConsultaCP_listaColoniaVOItem) this.f19693x.getgxTv_SdtSDTConsultaCP_Listacoloniavo().elementAt(this.f19678i - 1);
                this.f19694y = sdtSDTConsultaCP_listaColoniaVOItem;
                this.f19683n = sdtSDTConsultaCP_listaColoniaVOItem.getgxTv_SdtSDTConsultaCP_listaColoniaVOItem_Descripcion();
            }
            if (d0.strcmp(this.f19681l, BuildConfig.TRAVIS) == 0) {
                this.f19681l = "";
            }
            if (d0.strcmp(this.f19682m, BuildConfig.TRAVIS) == 0) {
                this.f19682m = "";
            }
        } else {
            this.f19685p = "Ocurrio un error, intente nuevamente por favor";
        }
        b2.h m12 = b2.a.f5233a.m();
        this.f19686q = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19679j));
        this.f19686q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19685p));
        this.f19687r = b2.a.f5233a.c("log_guarda", this.f19686q);
        i();
    }

    public probtienemunicipio(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
