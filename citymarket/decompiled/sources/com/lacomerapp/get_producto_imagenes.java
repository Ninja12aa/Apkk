package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class get_producto_imagenes extends y implements b2.g {
    private b2.d A;
    private b2.b B;
    private h2.p[] C;
    private h2.p D;
    private SdtSDT_Producto_Imagen E;
    private SdtConsultaImagenArticulo F;
    private SdtConsultaImagenArticulo_articuloImagenVOItem G;
    private SdtSDTProducto H;
    private SdtSDTService I;
    private SdtSDTService[] J;

    /* renamed from: i, reason: collision with root package name */
    private int f18183i;

    /* renamed from: j, reason: collision with root package name */
    private String f18184j;

    /* renamed from: k, reason: collision with root package name */
    private String f18185k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f18186l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f18187m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18188n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f18189o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18190p;

    /* renamed from: q, reason: collision with root package name */
    private String f18191q;

    /* renamed from: r, reason: collision with root package name */
    private String f18192r;

    /* renamed from: s, reason: collision with root package name */
    private String f18193s;

    /* renamed from: t, reason: collision with root package name */
    private String f18194t;

    /* renamed from: u, reason: collision with root package name */
    private String f18195u;

    /* renamed from: v, reason: collision with root package name */
    private String f18196v;

    /* renamed from: w, reason: collision with root package name */
    private String f18197w;

    /* renamed from: x, reason: collision with root package name */
    private String f18198x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f18199y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f18200z;

    public get_producto_imagenes(int i10) {
        super(i10, new u0(get_producto_imagenes.class), "");
    }

    private void k(String str, String str2, String str3, SdtSDTProducto sdtSDTProducto, h2.p[] pVarArr) {
        this.f18191q = str;
        this.f18192r = str2;
        this.f18193s = str3;
        this.H = sdtSDTProducto;
        this.C = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
        h2.p[] pVarArr = {new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        String k12 = hVar.k("FormatoSeleccionado");
        b2.d dVar = (b2.d) hVar.a("SDTProducto");
        if (dVar != null) {
            sdtSDTProducto.entitytosdt(dVar);
        }
        j(k10, k11, k12, sdtSDTProducto, pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = (SdtSDT_Producto_Imagen) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Producto_Imagen", null, f10);
                sdtSDT_Producto_Imagen.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Arr_SDT_Producto_Imagen", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.C[0] = this.D;
        h();
        g();
    }

    public void j(String str, String str2, String str3, SdtSDTProducto sdtSDTProducto, h2.p[] pVarArr) {
        k(str, str2, str3, sdtSDTProducto, pVarArr);
    }

    public void l() {
        this.D = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.f28598a);
        this.f18184j = "";
        this.f18194t = "";
        this.I = new SdtSDTService(this.f28598a, this.f28599b);
        this.J = new SdtSDTService[1];
        this.f18195u = "";
        this.f18196v = "";
        this.f18189o = new boolean[1];
        this.f18185k = "";
        this.f18186l = new String[1];
        this.F = new SdtConsultaImagenArticulo(this.f28598a, this.f28599b);
        this.G = new SdtConsultaImagenArticulo_articuloImagenVOItem(this.f28598a, this.f28599b);
        this.E = new SdtSDT_Producto_Imagen(this.f28598a, this.f28599b);
        this.f18197w = "";
        this.B = b2.a.f5233a.k();
        this.f18198x = "";
        this.f18184j = "Get_Producto_Imagenes";
    }

    protected void m() {
        this.f18189o[0] = this.f18187m;
        this.f18186l[0] = this.f18194t;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18191q, 0L, false, this.f18184j, this.f18189o, this.f18186l);
        boolean z10 = this.f18189o[0];
        this.f18187m = z10;
        this.f18194t = this.f18186l[0];
        if (z10) {
            this.D.clear();
            b2.h m10 = b2.a.f5233a.m();
            this.f18199y = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaImagenArticulo"));
            this.f18199y.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaImagenArticulo")));
            this.J[0] = this.I;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f18199y);
            this.f18200z = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.A = dVar;
                if (dVar != null) {
                    if (this.I == null) {
                        this.I = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.I.entitytosdt(this.A);
                }
            }
            this.f18195u = "";
            this.f18195u += this.I.getgxTv_SdtSDTService_Servicioname();
            this.f18195u += "?artEan=" + d0.trim(this.H.getgxTv_SdtSDTProducto_Artean());
            this.I.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
            this.I.setgxTv_SdtSDTService_Serviciourl(this.f18195u);
            this.I.setgxTv_SdtSDTService_Serviciolog(this.f18184j);
            String jSonString = this.I.toJSonString(false, true);
            this.f18196v = jSonString;
            this.f18185k = jSonString;
            this.f18186l[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f18196v, this.f18186l);
            String str = this.f18186l[0];
            this.f18185k = str;
            this.f18196v = str;
            b2.h m11 = b2.a.f5233a.m();
            this.f18199y = m11;
            String[] strArr = this.f18186l;
            String str2 = this.f18196v;
            strArr[0] = str2;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str2));
            this.f18189o[0] = this.f18188n;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.f18199y);
            this.f18200z = c11;
            if (c11 != null) {
                this.f18196v = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f18188n = d0.boolval(this.f18200z.k("2"));
            }
            String str3 = this.f18196v;
            this.f18185k = str3;
            this.f18186l[0] = str3;
            new lpem_001d(this.f28598a, this.f28599b).j(this.f18196v, this.f18186l);
            String str4 = this.f18186l[0];
            this.f18185k = str4;
            this.f18196v = str4;
            this.f18190p = this.I.fromJSonString(str4, null);
            if (!this.f18188n) {
                this.F.fromJSonString(this.I.getgxTv_SdtSDTService_Servicioresponse(), null);
                if (d0.strcmp(this.F.getgxTv_SdtConsultaImagenArticulo_Mensaje(), "OK") == 0) {
                    this.f18183i = 1;
                    while (this.f18183i <= this.F.getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo().size()) {
                        this.G = (SdtConsultaImagenArticulo_articuloImagenVOItem) this.F.getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo().elementAt(this.f18183i - 1);
                        SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = new SdtSDT_Producto_Imagen(this.f28598a, this.f28599b);
                        this.E = sdtSDT_Producto_Imagen;
                        sdtSDT_Producto_Imagen.setgxTv_SdtSDT_Producto_Imagen_Id(this.G.getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Perfil());
                        this.E.setgxTv_SdtSDT_Producto_Imagen_Artean(this.G.getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Artean());
                        String str5 = this.G.getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Url();
                        this.f18197w = str5;
                        this.E.setgxTv_SdtSDT_Producto_Imagen_Imagen(str5);
                        this.E.setgxTv_SdtSDT_Producto_Imagen_Imagen_gxi(h2.r.d(this.f18197w, this.f28599b.j()));
                        if (d0.strcmp("", this.H.getgxTv_SdtSDTProducto_Oferta()) != 0) {
                            this.E.setgxTv_SdtSDT_Producto_Imagen_Oferta(this.H.getgxTv_SdtSDTProducto_Oferta());
                            this.E.setgxTv_SdtSDT_Producto_Imagen_Oferta_gxi(this.H.getgxTv_SdtSDTProducto_Oferta_gxi());
                        }
                        this.D.l(this.E, 0);
                        this.f18183i++;
                    }
                } else {
                    SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen2 = new SdtSDT_Producto_Imagen(this.f28598a, this.f28599b);
                    this.E = sdtSDT_Producto_Imagen2;
                    sdtSDT_Producto_Imagen2.setgxTv_SdtSDT_Producto_Imagen_Id((short) 1);
                    this.E.setgxTv_SdtSDT_Producto_Imagen_Artean(this.H.getgxTv_SdtSDTProducto_Artean());
                    this.E.setgxTv_SdtSDT_Producto_Imagen_Imagen(this.H.getgxTv_SdtSDTProducto_Imagen());
                    this.E.setgxTv_SdtSDT_Producto_Imagen_Imagen_gxi(this.H.getgxTv_SdtSDTProducto_Imagen_gxi());
                    if (d0.strcmp("", this.H.getgxTv_SdtSDTProducto_Oferta()) != 0) {
                        this.E.setgxTv_SdtSDT_Producto_Imagen_Oferta(this.H.getgxTv_SdtSDTProducto_Oferta());
                        this.E.setgxTv_SdtSDT_Producto_Imagen_Oferta_gxi(this.H.getgxTv_SdtSDTProducto_Oferta_gxi());
                    }
                    this.D.l(this.E, 0);
                }
                this.F.getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo().clear();
            }
            if (d0.strcmp(this.B.b("debug"), "S") == 0) {
                this.f18198x = "&Arr_SDT_Producto_Imagen " + this.D.Z(false);
                b2.h m12 = b2.a.f5233a.m();
                this.f18199y = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18184j));
                this.f18199y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18198x));
                this.f18200z = b2.a.f5233a.c("log_guarda", this.f18199y);
            }
        }
        i();
    }

    public get_producto_imagenes(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
