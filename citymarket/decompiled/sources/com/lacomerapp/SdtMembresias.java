package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtMembresias extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected b0 A;
    protected h2.p B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f9739a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9740b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9741c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9742d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9743e;

    /* renamed from: f, reason: collision with root package name */
    protected short f9744f;

    /* renamed from: g, reason: collision with root package name */
    protected short f9745g;

    /* renamed from: h, reason: collision with root package name */
    protected short f9746h;

    /* renamed from: i, reason: collision with root package name */
    protected short f9747i;

    /* renamed from: j, reason: collision with root package name */
    protected short f9748j;

    /* renamed from: k, reason: collision with root package name */
    protected short f9749k;

    /* renamed from: l, reason: collision with root package name */
    protected short f9750l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f9751m;

    /* renamed from: n, reason: collision with root package name */
    protected BigDecimal f9752n;

    /* renamed from: o, reason: collision with root package name */
    protected BigDecimal f9753o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9754p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f9755q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f9756r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f9757s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f9758t;

    /* renamed from: u, reason: collision with root package name */
    protected String f9759u;

    /* renamed from: v, reason: collision with root package name */
    protected String f9760v;

    /* renamed from: w, reason: collision with root package name */
    protected String f9761w;

    /* renamed from: x, reason: collision with root package name */
    protected String f9762x;

    /* renamed from: y, reason: collision with root package name */
    protected String f9763y;

    /* renamed from: z, reason: collision with root package name */
    protected String f9764z;

    public SdtMembresias() {
        this(new u0(SdtMembresias.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    public String getgxTv_SdtMembresias_Artdes() {
        return this.f9760v;
    }

    public String getgxTv_SdtMembresias_Artean() {
        return this.f9761w;
    }

    public String getgxTv_SdtMembresias_Articulo() {
        return this.f9763y;
    }

    public BigDecimal getgxTv_SdtMembresias_Artprlin() {
        return this.f9751m;
    }

    public b0 getgxTv_SdtMembresias_Beneficios() {
        if (this.A == null) {
            this.A = new b0(String.class, "internal", "");
        }
        this.f9741c = (byte) 0;
        this.f9739a = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtMembresias_Beneficios_IsNull() {
        return this.A == null;
    }

    public byte getgxTv_SdtMembresias_Beneficios_N() {
        return this.f9741c;
    }

    public short getgxTv_SdtMembresias_Diaspreviosrenovacion() {
        return this.f9745g;
    }

    public boolean getgxTv_SdtMembresias_Encarrito() {
        return this.f9756r;
    }

    public BigDecimal getgxTv_SdtMembresias_Idmembresia() {
        return this.f9752n;
    }

    public short getgxTv_SdtMembresias_Idperiodovigencia() {
        return this.f9747i;
    }

    public short getgxTv_SdtMembresias_Idtiporecurrencia() {
        return this.f9748j;
    }

    public short getgxTv_SdtMembresias_Limitediascancelacion() {
        return this.f9746h;
    }

    public short getgxTv_SdtMembresias_Maxpedidosmes() {
        return this.f9744f;
    }

    public String getgxTv_SdtMembresias_Minmontoacumuladomensual() {
        return this.f9764z;
    }

    public String getgxTv_SdtMembresias_Minmontopedido() {
        return this.f9762x;
    }

    public short getgxTv_SdtMembresias_Minpedidosacumuladosmensual() {
        return this.f9742d;
    }

    public short getgxTv_SdtMembresias_Periodovigenciacantidad() {
        return this.f9743e;
    }

    public h2.p getgxTv_SdtMembresias_Planes() {
        if (this.B == null) {
            this.B = new h2.p(SdtMembresias_planesItem.class, "Membresias.planesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9740b = (byte) 0;
        this.f9739a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtMembresias_Planes_IsNull() {
        return this.B == null;
    }

    public byte getgxTv_SdtMembresias_Planes_N() {
        return this.f9740b;
    }

    public BigDecimal getgxTv_SdtMembresias_Precio() {
        return this.f9753o;
    }

    public boolean getgxTv_SdtMembresias_Requieremonedero() {
        return this.f9755q;
    }

    public String getgxTv_SdtMembresias_Titulo() {
        return this.f9759u;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9758t = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9739a = (byte) 1;
        this.f9759u = "";
        this.f9740b = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f9751m = bigDecimal;
        this.f9760v = "";
        this.f9761w = "";
        this.f9752n = bigDecimal;
        this.f9753o = bigDecimal;
        this.f9762x = "";
        this.f9763y = "";
        this.f9764z = "";
        this.f9741c = (byte) 1;
        this.f9754p = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9758t = false;
        this.f9754p = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9750l = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9754p) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9749k = (short) 0;
                this.f9757s = false;
                if (d0.strcmp2(jVar.h0(), "minPedidosAcumuladosMensual")) {
                    this.f9742d = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "periodoVigenciaCantidad")) {
                    this.f9743e = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requiereMonedero")) {
                    this.f9755q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f9759u = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planes")) {
                    if (this.B == null) {
                        this.B = new h2.p(SdtMembresias_planesItem.class, "Membresias.planesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.B.T(jVar, "planes", "planesItem");
                    }
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "planes")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "maxPedidosMes")) {
                    this.f9744f = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f9751m = h2.k.f(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f9745g = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.f9760v = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f9761w = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idMembresia")) {
                    this.f9752n = h2.k.f(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "precio")) {
                    this.f9753o = h2.k.f(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minMontoPedido")) {
                    this.f9762x = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "limiteDiasCancelacion")) {
                    this.f9746h = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulo")) {
                    this.f9763y = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idPeriodoVigencia")) {
                    this.f9747i = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipoRecurrencia")) {
                    this.f9748j = (short) getnumericvalue(jVar.m0());
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minMontoAcumuladoMensual")) {
                    this.f9764z = jVar.m0();
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.A == null) {
                        this.A = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.A.T(jVar, "beneficios", "Item");
                    }
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "EnCarrito")) {
                    this.f9756r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9757s = true;
                    if (t02 > 0) {
                        this.f9749k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9757s) {
                    this.f9749k = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9750l = (short) (this.f9750l + 1);
                if (this.f9749k == 0 || this.f9758t) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9754p);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9750l * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMembresias_Artdes(String str) {
        this.f9739a = (byte) 0;
        this.f9760v = str;
    }

    public void setgxTv_SdtMembresias_Artean(String str) {
        this.f9739a = (byte) 0;
        this.f9761w = str;
    }

    public void setgxTv_SdtMembresias_Articulo(String str) {
        this.f9739a = (byte) 0;
        this.f9763y = str;
    }

    public void setgxTv_SdtMembresias_Artprlin(BigDecimal bigDecimal) {
        this.f9739a = (byte) 0;
        this.f9751m = bigDecimal;
    }

    public void setgxTv_SdtMembresias_Beneficios(b0 b0Var) {
        this.f9741c = (byte) 0;
        this.f9739a = (byte) 0;
        this.A = b0Var;
    }

    public void setgxTv_SdtMembresias_Beneficios_SetNull() {
        this.f9741c = (byte) 1;
        this.A = null;
    }

    public void setgxTv_SdtMembresias_Diaspreviosrenovacion(short s10) {
        this.f9739a = (byte) 0;
        this.f9745g = s10;
    }

    public void setgxTv_SdtMembresias_Encarrito(boolean z10) {
        this.f9739a = (byte) 0;
        this.f9756r = z10;
    }

    public void setgxTv_SdtMembresias_Idmembresia(BigDecimal bigDecimal) {
        this.f9739a = (byte) 0;
        this.f9752n = bigDecimal;
    }

    public void setgxTv_SdtMembresias_Idperiodovigencia(short s10) {
        this.f9739a = (byte) 0;
        this.f9747i = s10;
    }

    public void setgxTv_SdtMembresias_Idtiporecurrencia(short s10) {
        this.f9739a = (byte) 0;
        this.f9748j = s10;
    }

    public void setgxTv_SdtMembresias_Limitediascancelacion(short s10) {
        this.f9739a = (byte) 0;
        this.f9746h = s10;
    }

    public void setgxTv_SdtMembresias_Maxpedidosmes(short s10) {
        this.f9739a = (byte) 0;
        this.f9744f = s10;
    }

    public void setgxTv_SdtMembresias_Minmontoacumuladomensual(String str) {
        this.f9739a = (byte) 0;
        this.f9764z = str;
    }

    public void setgxTv_SdtMembresias_Minmontopedido(String str) {
        this.f9739a = (byte) 0;
        this.f9762x = str;
    }

    public void setgxTv_SdtMembresias_Minpedidosacumuladosmensual(short s10) {
        this.f9739a = (byte) 0;
        this.f9742d = s10;
    }

    public void setgxTv_SdtMembresias_Periodovigenciacantidad(short s10) {
        this.f9739a = (byte) 0;
        this.f9743e = s10;
    }

    public void setgxTv_SdtMembresias_Planes(h2.p pVar) {
        this.f9740b = (byte) 0;
        this.f9739a = (byte) 0;
        this.B = pVar;
    }

    public void setgxTv_SdtMembresias_Planes_SetNull() {
        this.f9740b = (byte) 1;
        this.B = null;
    }

    public void setgxTv_SdtMembresias_Precio(BigDecimal bigDecimal) {
        this.f9739a = (byte) 0;
        this.f9753o = bigDecimal;
    }

    public void setgxTv_SdtMembresias_Requieremonedero(boolean z10) {
        this.f9739a = (byte) 0;
        this.f9755q = z10;
    }

    public void setgxTv_SdtMembresias_Titulo(String str) {
        this.f9739a = (byte) 0;
        this.f9759u = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Membresias";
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
        kVar.s("minPedidosAcumuladosMensual", d0.trim(d0.str(this.f9742d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("periodoVigenciaCantidad", d0.trim(d0.str(this.f9743e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("requiereMonedero", d0.booltostr(this.f9755q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f9759u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.B != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.B.f0(kVar, "planes", str3, "planesItem", str3);
        }
        kVar.s("maxPedidosMes", d0.trim(d0.str(this.f9744f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", d0.trim(d0.strNoRound(this.f9751m, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f9745g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.f9760v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f9761w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idMembresia", d0.trim(d0.strNoRound(this.f9752n, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("precio", d0.trim(d0.strNoRound(this.f9753o, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minMontoPedido", this.f9762x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("limiteDiasCancelacion", d0.trim(d0.str(this.f9746h, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("articulo", this.f9763y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idPeriodoVigencia", d0.trim(d0.str(this.f9747i, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipoRecurrencia", d0.trim(d0.str(this.f9748j, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minMontoAcumuladoMensual", this.f9764z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.A != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.A.f0(kVar, "beneficios", str4, "Item", str4);
        }
        kVar.s("EnCarrito", d0.booltostr(this.f9756r));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtMembresias(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMembresias");
        this.A = null;
        this.B = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMembresias(u0 u0Var) {
        super(u0Var, "SdtMembresias");
        this.A = null;
        this.B = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("minPedidosAcumuladosMensual", Short.valueOf(this.f9742d), false, false);
        AddObjectProperty("periodoVigenciaCantidad", Short.valueOf(this.f9743e), false, false);
        AddObjectProperty("requiereMonedero", Boolean.valueOf(this.f9755q), false, false);
        AddObjectProperty("titulo", this.f9759u, false, false);
        h2.p pVar = this.B;
        if (pVar != null) {
            AddObjectProperty("planes", pVar, false, false);
        }
        AddObjectProperty("maxPedidosMes", Short.valueOf(this.f9744f), false, false);
        AddObjectProperty("artPrlin", this.f9751m, false, false);
        AddObjectProperty("diasPreviosRenovacion", Short.valueOf(this.f9745g), false, false);
        AddObjectProperty("artDes", this.f9760v, false, false);
        AddObjectProperty("artEan", this.f9761w, false, false);
        AddObjectProperty("idMembresia", this.f9752n, false, false);
        AddObjectProperty("precio", this.f9753o, false, false);
        AddObjectProperty("minMontoPedido", this.f9762x, false, false);
        AddObjectProperty("limiteDiasCancelacion", Short.valueOf(this.f9746h), false, false);
        AddObjectProperty("articulo", this.f9763y, false, false);
        AddObjectProperty("idPeriodoVigencia", Short.valueOf(this.f9747i), false, false);
        AddObjectProperty("idTipoRecurrencia", Short.valueOf(this.f9748j), false, false);
        AddObjectProperty("minMontoAcumuladoMensual", this.f9764z, false, false);
        b0 b0Var = this.A;
        if (b0Var != null) {
            AddObjectProperty("beneficios", b0Var, false, false);
        }
        AddObjectProperty("EnCarrito", Boolean.valueOf(this.f9756r), false, false);
    }
}
