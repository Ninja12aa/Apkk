package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_MisPedidos extends com.genexus.xml.c {
    private static HashMap N = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14228a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14229b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14230c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14231d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14232e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14233f;

    /* renamed from: g, reason: collision with root package name */
    protected long f14234g;

    /* renamed from: h, reason: collision with root package name */
    protected long f14235h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f14236i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f14237j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14238k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14239l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f14240m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f14241n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f14242o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f14243p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14244q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14245r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14246s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14247t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14248u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14249v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14250w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14251x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14252y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14253z;

    public SdtSDT_MisPedidos() {
        this(new u0(SdtSDT_MisPedidos.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_MisPedidos_Indicadorimg(dVar.k("IndicadorImg"));
        setgxTv_SdtSDT_MisPedidos_Estatusimg(dVar.k("EstatusImg"));
        setgxTv_SdtSDT_MisPedidos_Estatusdesc(dVar.k("EstatusDesc"));
        setgxTv_SdtSDT_MisPedidos_Estatustituloclass(dVar.k("EstatusTituloClass"));
        setgxTv_SdtSDT_MisPedidos_Pedidoid(d0.lval(dVar.k("PedidoID")));
        setgxTv_SdtSDT_MisPedidos_Pedidoidclass(dVar.k("PedidoIDClass"));
        setgxTv_SdtSDT_MisPedidos_Sucursaldesc(dVar.k("SucursalDesc"));
        setgxTv_SdtSDT_MisPedidos_Tipoentrega(dVar.k("TipoEntrega"));
        setgxTv_SdtSDT_MisPedidos_Fecha(dVar.k("Fecha"));
        setgxTv_SdtSDT_MisPedidos_Accionimg(dVar.k("AccionImg"));
        setgxTv_SdtSDT_MisPedidos_Accionrastimg(dVar.k("AccionRastImg"));
        setgxTv_SdtSDT_MisPedidos_Acciondesc(dVar.k("AccionDesc"));
        setgxTv_SdtSDT_MisPedidos_Accionrastdesc(dVar.k("AccionRastDesc"));
        setgxTv_SdtSDT_MisPedidos_Express(dVar.k("Express"));
        setgxTv_SdtSDT_MisPedidos_Importe(h2.k.f(dVar.k("Importe")));
        setgxTv_SdtSDT_MisPedidos_Totalarticulos(h2.k.f(dVar.k("totalArticulos")));
        setgxTv_SdtSDT_MisPedidos_Idtipoentrega(d0.lval(dVar.k("idTipoEntrega")));
        setgxTv_SdtSDT_MisPedidos_Cancelable((byte) d0.lval(dVar.k("cancelable")));
        setgxTv_SdtSDT_MisPedidos_Imgcolappse(dVar.k("ImgColappse"));
        setgxTv_SdtSDT_MisPedidos_Imgup(dVar.k("ImgUp"));
        setgxTv_SdtSDT_MisPedidos_Clietipdir(d0.lval(dVar.k("clieTipDir")));
        setgxTv_SdtSDT_MisPedidos_Hrentrega(dVar.k("hrEntrega"));
        setgxTv_SdtSDT_MisPedidos_Namedia(dVar.k("nameDia"));
        setgxTv_SdtSDT_MisPedidos_Succid(d0.lval(dVar.k("succId")));
        setgxTv_SdtSDT_MisPedidos_Editable(d0.boolval(dVar.k("Editable")));
        setgxTv_SdtSDT_MisPedidos_Opcionsf(d0.boolval(dVar.k("OpcionSF")));
        setgxTv_SdtSDT_MisPedidos_Enedicion(d0.boolval(dVar.k("EnEdicion")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) N.get(str);
    }

    public String getgxTv_SdtSDT_MisPedidos_Acciondesc() {
        return this.A;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Accionimg() {
        return this.J;
    }

    public String getgxTv_SdtSDT_MisPedidos_Accionimg_gxi() {
        return this.f14252y;
    }

    public String getgxTv_SdtSDT_MisPedidos_Accionrastdesc() {
        return this.B;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Accionrastimg() {
        return this.K;
    }

    public String getgxTv_SdtSDT_MisPedidos_Accionrastimg_gxi() {
        return this.f14253z;
    }

    public byte getgxTv_SdtSDT_MisPedidos_Cancelable() {
        return this.f14229b;
    }

    public long getgxTv_SdtSDT_MisPedidos_Clietipdir() {
        return this.f14234g;
    }

    public boolean getgxTv_SdtSDT_MisPedidos_Editable() {
        return this.f14239l;
    }

    public boolean getgxTv_SdtSDT_MisPedidos_Enedicion() {
        return this.f14241n;
    }

    public String getgxTv_SdtSDT_MisPedidos_Estatusdesc() {
        return this.f14246s;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Estatusimg() {
        return this.I;
    }

    public String getgxTv_SdtSDT_MisPedidos_Estatusimg_gxi() {
        return this.f14245r;
    }

    public String getgxTv_SdtSDT_MisPedidos_Estatustituloclass() {
        return this.f14247t;
    }

    public String getgxTv_SdtSDT_MisPedidos_Express() {
        return this.C;
    }

    public String getgxTv_SdtSDT_MisPedidos_Fecha() {
        return this.f14251x;
    }

    public String getgxTv_SdtSDT_MisPedidos_Hrentrega() {
        return this.F;
    }

    public long getgxTv_SdtSDT_MisPedidos_Idtipoentrega() {
        return this.f14233f;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Imgcolappse() {
        return this.L;
    }

    public String getgxTv_SdtSDT_MisPedidos_Imgcolappse_gxi() {
        return this.D;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Imgup() {
        return this.M;
    }

    public String getgxTv_SdtSDT_MisPedidos_Imgup_gxi() {
        return this.E;
    }

    public BigDecimal getgxTv_SdtSDT_MisPedidos_Importe() {
        return this.f14236i;
    }

    @k0
    public String getgxTv_SdtSDT_MisPedidos_Indicadorimg() {
        return this.H;
    }

    public String getgxTv_SdtSDT_MisPedidos_Indicadorimg_gxi() {
        return this.f14244q;
    }

    public String getgxTv_SdtSDT_MisPedidos_Namedia() {
        return this.G;
    }

    public boolean getgxTv_SdtSDT_MisPedidos_Opcionsf() {
        return this.f14240m;
    }

    public long getgxTv_SdtSDT_MisPedidos_Pedidoid() {
        return this.f14232e;
    }

    public String getgxTv_SdtSDT_MisPedidos_Pedidoidclass() {
        return this.f14248u;
    }

    public long getgxTv_SdtSDT_MisPedidos_Succid() {
        return this.f14235h;
    }

    public String getgxTv_SdtSDT_MisPedidos_Sucursaldesc() {
        return this.f14249v;
    }

    public String getgxTv_SdtSDT_MisPedidos_Tipoentrega() {
        return this.f14250w;
    }

    public BigDecimal getgxTv_SdtSDT_MisPedidos_Totalarticulos() {
        return this.f14237j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14243p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.H = "";
        this.f14228a = (byte) 1;
        this.f14244q = "";
        this.I = "";
        this.f14245r = "";
        this.f14246s = "";
        this.f14247t = "";
        this.f14248u = "";
        this.f14249v = "";
        this.f14250w = "";
        this.f14251x = "";
        this.J = "";
        this.f14252y = "";
        this.K = "";
        this.f14253z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14236i = bigDecimal;
        this.f14237j = bigDecimal;
        this.L = "";
        this.D = "";
        this.M = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.f14238k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14243p = false;
        this.f14238k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14231d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14238k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14230c = (short) 0;
                this.f14242o = false;
                if (d0.strcmp2(jVar.h0(), "IndicadorImg")) {
                    this.H = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IndicadorImg_GXI")) {
                    this.f14244q = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusImg")) {
                    this.I = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusImg_GXI")) {
                    this.f14245r = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusDesc")) {
                    this.f14246s = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusTituloClass")) {
                    this.f14247t = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoID")) {
                    this.f14232e = getnumericvalue(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoIDClass")) {
                    this.f14248u = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalDesc")) {
                    this.f14249v = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoEntrega")) {
                    this.f14250w = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Fecha")) {
                    this.f14251x = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionImg")) {
                    this.J = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionImg_GXI")) {
                    this.f14252y = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionRastImg")) {
                    this.K = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionRastImg_GXI")) {
                    this.f14253z = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionDesc")) {
                    this.A = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AccionRastDesc")) {
                    this.B = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Express")) {
                    this.C = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importe")) {
                    this.f14236i = h2.k.f(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalArticulos")) {
                    this.f14237j = h2.k.f(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipoEntrega")) {
                    this.f14233f = getnumericvalue(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cancelable")) {
                    this.f14229b = (byte) getnumericvalue(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgColappse")) {
                    this.L = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgColappse_GXI")) {
                    this.D = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgUp")) {
                    this.M = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgUp_GXI")) {
                    this.E = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieTipDir")) {
                    this.f14234g = getnumericvalue(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hrEntrega")) {
                    this.F = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nameDia")) {
                    this.G = jVar.m0();
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14235h = getnumericvalue(jVar.m0());
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Editable")) {
                    this.f14239l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionSF")) {
                    this.f14240m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnEdicion")) {
                    this.f14241n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14242o = true;
                    if (t02 > 0) {
                        this.f14230c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14242o) {
                    this.f14230c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14231d = (short) (this.f14231d + 1);
                if (this.f14230c == 0 || this.f14243p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14238k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14231d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.H;
        dVar.b("IndicadorImg", (str == null || str.length() != 0) ? d0.trim(this.H) : h2.r.b(this.f14244q));
        String str2 = this.I;
        dVar.b("EstatusImg", (str2 == null || str2.length() != 0) ? d0.trim(this.I) : h2.r.b(this.f14245r));
        dVar.b("EstatusDesc", d0.trim(this.f14246s));
        dVar.b("EstatusTituloClass", d0.trim(this.f14247t));
        dVar.b("PedidoID", d0.trim(d0.str(this.f14232e, 10, 0)));
        dVar.b("PedidoIDClass", d0.trim(this.f14248u));
        dVar.b("SucursalDesc", d0.trim(this.f14249v));
        dVar.b("TipoEntrega", d0.trim(this.f14250w));
        dVar.b("Fecha", d0.trim(this.f14251x));
        String str3 = this.J;
        dVar.b("AccionImg", (str3 == null || str3.length() != 0) ? d0.trim(this.J) : h2.r.b(this.f14252y));
        String str4 = this.K;
        dVar.b("AccionRastImg", (str4 == null || str4.length() != 0) ? d0.trim(this.K) : h2.r.b(this.f14253z));
        dVar.b("AccionDesc", d0.trim(this.A));
        dVar.b("AccionRastDesc", d0.trim(this.B));
        dVar.b("Express", d0.trim(this.C));
        dVar.b("Importe", d0.trim(d0.str(this.f14236i, 10, 5)));
        dVar.b("totalArticulos", d0.trim(d0.str(this.f14237j, 10, 5)));
        dVar.b("idTipoEntrega", d0.trim(d0.str(this.f14233f, 10, 0)));
        dVar.b("cancelable", d0.trim(d0.str(this.f14229b, 1, 0)));
        String str5 = this.L;
        dVar.b("ImgColappse", (str5 == null || str5.length() != 0) ? d0.trim(this.L) : h2.r.b(this.D));
        String str6 = this.M;
        dVar.b("ImgUp", (str6 == null || str6.length() != 0) ? d0.trim(this.M) : h2.r.b(this.E));
        dVar.b("clieTipDir", d0.trim(d0.str(this.f14234g, 10, 0)));
        dVar.b("hrEntrega", d0.trim(this.F));
        dVar.b("nameDia", d0.trim(this.G));
        dVar.b("succId", d0.trim(d0.str(this.f14235h, 10, 0)));
        dVar.b("Editable", d0.trim(d0.booltostr(this.f14239l)));
        dVar.b("OpcionSF", d0.trim(d0.booltostr(this.f14240m)));
        dVar.b("EnEdicion", d0.trim(d0.booltostr(this.f14241n)));
    }

    public void setgxTv_SdtSDT_MisPedidos_Acciondesc(String str) {
        this.f14228a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Accionimg(String str) {
        this.f14228a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Accionimg_gxi(String str) {
        this.f14228a = (byte) 0;
        this.f14252y = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Accionrastdesc(String str) {
        this.f14228a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Accionrastimg(String str) {
        this.f14228a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Accionrastimg_gxi(String str) {
        this.f14228a = (byte) 0;
        this.f14253z = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Cancelable(byte b10) {
        this.f14228a = (byte) 0;
        this.f14229b = b10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Clietipdir(long j10) {
        this.f14228a = (byte) 0;
        this.f14234g = j10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Editable(boolean z10) {
        this.f14228a = (byte) 0;
        this.f14239l = z10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Enedicion(boolean z10) {
        this.f14228a = (byte) 0;
        this.f14241n = z10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Estatusdesc(String str) {
        this.f14228a = (byte) 0;
        this.f14246s = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Estatusimg(String str) {
        this.f14228a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Estatusimg_gxi(String str) {
        this.f14228a = (byte) 0;
        this.f14245r = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Estatustituloclass(String str) {
        this.f14228a = (byte) 0;
        this.f14247t = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Express(String str) {
        this.f14228a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Fecha(String str) {
        this.f14228a = (byte) 0;
        this.f14251x = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Hrentrega(String str) {
        this.f14228a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Idtipoentrega(long j10) {
        this.f14228a = (byte) 0;
        this.f14233f = j10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Imgcolappse(String str) {
        this.f14228a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Imgcolappse_gxi(String str) {
        this.f14228a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Imgup(String str) {
        this.f14228a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Imgup_gxi(String str) {
        this.f14228a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Importe(BigDecimal bigDecimal) {
        this.f14228a = (byte) 0;
        this.f14236i = bigDecimal;
    }

    public void setgxTv_SdtSDT_MisPedidos_Indicadorimg(String str) {
        this.f14228a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Indicadorimg_gxi(String str) {
        this.f14228a = (byte) 0;
        this.f14244q = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Namedia(String str) {
        this.f14228a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Opcionsf(boolean z10) {
        this.f14228a = (byte) 0;
        this.f14240m = z10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Pedidoid(long j10) {
        this.f14228a = (byte) 0;
        this.f14232e = j10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Pedidoidclass(String str) {
        this.f14228a = (byte) 0;
        this.f14248u = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Succid(long j10) {
        this.f14228a = (byte) 0;
        this.f14235h = j10;
    }

    public void setgxTv_SdtSDT_MisPedidos_Sucursaldesc(String str) {
        this.f14228a = (byte) 0;
        this.f14249v = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Tipoentrega(String str) {
        this.f14228a = (byte) 0;
        this.f14250w = str;
    }

    public void setgxTv_SdtSDT_MisPedidos_Totalarticulos(BigDecimal bigDecimal) {
        this.f14228a = (byte) 0;
        this.f14237j = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_MisPedidos";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("IndicadorImg", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IndicadorImg_GXI", this.f14244q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusImg", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusImg_GXI", this.f14245r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusDesc", this.f14246s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusTituloClass", this.f14247t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoID", d0.trim(d0.str(this.f14232e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoIDClass", this.f14248u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalDesc", this.f14249v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoEntrega", this.f14250w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Fecha", this.f14251x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionImg", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionImg_GXI", this.f14252y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionRastImg", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionRastImg_GXI", this.f14253z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionDesc", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AccionRastDesc", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Express", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Importe", d0.trim(d0.strNoRound(this.f14236i, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalArticulos", d0.trim(d0.strNoRound(this.f14237j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipoEntrega", d0.trim(d0.str(this.f14233f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cancelable", d0.trim(d0.str(this.f14229b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgColappse", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgColappse_GXI", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgUp", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgUp_GXI", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieTipDir", d0.trim(d0.str(this.f14234g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hrEntrega", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nameDia", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f14235h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Editable", d0.booltostr(this.f14239l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionSF", d0.booltostr(this.f14240m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnEdicion", d0.booltostr(this.f14241n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_MisPedidos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_MisPedidos");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_MisPedidos(u0 u0Var) {
        super(u0Var, "SdtSDT_MisPedidos");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("IndicadorImg", this.H, false, false);
        AddObjectProperty("IndicadorImg_GXI", this.f14244q, false, false);
        AddObjectProperty("EstatusImg", this.I, false, false);
        AddObjectProperty("EstatusImg_GXI", this.f14245r, false, false);
        AddObjectProperty("EstatusDesc", this.f14246s, false, false);
        AddObjectProperty("EstatusTituloClass", this.f14247t, false, false);
        AddObjectProperty("PedidoID", Long.valueOf(this.f14232e), false, false);
        AddObjectProperty("PedidoIDClass", this.f14248u, false, false);
        AddObjectProperty("SucursalDesc", this.f14249v, false, false);
        AddObjectProperty("TipoEntrega", this.f14250w, false, false);
        AddObjectProperty("Fecha", this.f14251x, false, false);
        AddObjectProperty("AccionImg", this.J, false, false);
        AddObjectProperty("AccionImg_GXI", this.f14252y, false, false);
        AddObjectProperty("AccionRastImg", this.K, false, false);
        AddObjectProperty("AccionRastImg_GXI", this.f14253z, false, false);
        AddObjectProperty("AccionDesc", this.A, false, false);
        AddObjectProperty("AccionRastDesc", this.B, false, false);
        AddObjectProperty("Express", this.C, false, false);
        AddObjectProperty("Importe", this.f14236i, false, false);
        AddObjectProperty("totalArticulos", this.f14237j, false, false);
        AddObjectProperty("idTipoEntrega", Long.valueOf(this.f14233f), false, false);
        AddObjectProperty("cancelable", Byte.valueOf(this.f14229b), false, false);
        AddObjectProperty("ImgColappse", this.L, false, false);
        AddObjectProperty("ImgColappse_GXI", this.D, false, false);
        AddObjectProperty("ImgUp", this.M, false, false);
        AddObjectProperty("ImgUp_GXI", this.E, false, false);
        AddObjectProperty("clieTipDir", Long.valueOf(this.f14234g), false, false);
        AddObjectProperty("hrEntrega", this.F, false, false);
        AddObjectProperty("nameDia", this.G, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f14235h), false, false);
        AddObjectProperty("Editable", Boolean.valueOf(this.f14239l), false, false);
        AddObjectProperty("OpcionSF", Boolean.valueOf(this.f14240m), false, false);
        AddObjectProperty("EnEdicion", Boolean.valueOf(this.f14241n), false, false);
    }
}
