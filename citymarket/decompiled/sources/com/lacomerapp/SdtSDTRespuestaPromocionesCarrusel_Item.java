package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaPromocionesCarrusel_Item extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected String B;
    protected h2.p C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f13742a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13743b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13744c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13745d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13746e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13747f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13748g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13749h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f13750i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f13751j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13752k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13753l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13754m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f13755n;

    /* renamed from: o, reason: collision with root package name */
    protected Date f13756o;

    /* renamed from: p, reason: collision with root package name */
    protected Date f13757p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f13758q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f13759r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f13760s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f13761t;

    /* renamed from: u, reason: collision with root package name */
    protected String f13762u;

    /* renamed from: v, reason: collision with root package name */
    protected String f13763v;

    /* renamed from: w, reason: collision with root package name */
    protected String f13764w;

    /* renamed from: x, reason: collision with root package name */
    protected String f13765x;

    /* renamed from: y, reason: collision with root package name */
    protected String f13766y;

    /* renamed from: z, reason: collision with root package name */
    protected String f13767z;

    public SdtSDTRespuestaPromocionesCarrusel_Item() {
        this(new u0(SdtSDTRespuestaPromocionesCarrusel_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public boolean getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Acumulable() {
        return this.f13758q;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Descripcion() {
        return this.f13762u;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Horafin() {
        return this.f13749h;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Horaini() {
        return this.f13748g;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Id() {
        return this.f13751j;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Posicion() {
        return this.f13750i;
    }

    public h2.p getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Reglas() {
        if (this.C == null) {
            this.C = new h2.p(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem.class, "SDTRespuestaPromocionesCarrusel.Item.reglasItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13743b = (byte) 0;
        this.f13742a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Reglas_IsNull() {
        return this.C == null;
    }

    public byte getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Reglas_N() {
        return this.f13743b;
    }

    public boolean getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Tieneproductos() {
        return this.f13759r;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Titulo() {
        return this.f13764w;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Titulomensajecupon() {
        return this.A;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgapplication() {
        return this.f13766y;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgdesktop() {
        return this.f13763v;
    }

    @k0
    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgmovil() {
        return this.B;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgmovil_gxi() {
        return this.f13765x;
    }

    public String getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgpopup() {
        return this.f13767z;
    }

    public Date getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Vigenciafin() {
        return this.f13755n;
    }

    public Date getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Vigenciaini() {
        return this.f13756o;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13762u = "";
        this.f13742a = (byte) 1;
        this.f13743b = (byte) 1;
        this.f13763v = "";
        this.f13764w = "";
        this.B = "";
        this.f13765x = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13748g = bigDecimal;
        this.f13766y = "";
        this.f13767z = "";
        this.f13749h = bigDecimal;
        this.f13750i = bigDecimal;
        this.A = "";
        this.f13755n = d0.resetTime(d0.nullDate());
        this.f13744c = (byte) 1;
        this.f13751j = bigDecimal;
        this.f13756o = d0.resetTime(d0.nullDate());
        this.f13745d = (byte) 1;
        this.f13752k = "";
        this.f13753l = "";
        this.f13754m = "";
        this.f13757p = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        String str2;
        String str3;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f13761t = false;
        this.f13752k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13747f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13752k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13746e = r22;
                this.f13760s = r22;
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f13762u = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reglas")) {
                    if (this.C == null) {
                        this.C = new h2.p(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem.class, "SDTRespuestaPromocionesCarrusel.Item.reglasItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.C.T(jVar, "reglas", "reglasItem");
                    }
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "reglas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "urlImgDesktop")) {
                    this.f13763v = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumulable")) {
                    this.f13758q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f13764w = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlImgMovil")) {
                    this.B = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlImgMovil_GXI")) {
                    this.f13765x = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horaIni")) {
                    this.f13748g = h2.k.f(jVar.m0());
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlImgApplication")) {
                    this.f13766y = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlImgPopUp")) {
                    this.f13767z = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horaFin")) {
                    this.f13749h = h2.k.f(jVar.m0());
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "posicion")) {
                    this.f13750i = h2.k.f(jVar.m0());
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tituloMensajeCupon")) {
                    this.A = jVar.m0();
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaFin")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        str3 = "";
                        this.f13755n = d0.resetTime(d0.nullDate());
                        this.f13744c = (byte) 1;
                    } else {
                        this.f13744c = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        str3 = "";
                        this.f13755n = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13760s = true;
                    if (s10 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                    str3 = "";
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f13751j = h2.k.f(jVar.m0());
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaIni")) {
                    if (d0.strcmp(jVar.m0(), str3) == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f13756o = d0.resetTime(d0.nullDate());
                        this.f13745d = (byte) 1;
                    } else {
                        z10 = false;
                        this.f13745d = (byte) 0;
                        this.f13756o = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (d0.strcmp2(jVar.h0(), "tieneProductos")) {
                    this.f13759r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13760s = true;
                    if (t02 > 0) {
                        this.f13746e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13760s) {
                    this.f13746e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13747f = (short) (this.f13747f + 1);
                if (this.f13746e == 0 || this.f13761t) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13752k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13747f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Acumulable(boolean z10) {
        this.f13742a = (byte) 0;
        this.f13758q = z10;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Descripcion(String str) {
        this.f13742a = (byte) 0;
        this.f13762u = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Horafin(BigDecimal bigDecimal) {
        this.f13742a = (byte) 0;
        this.f13749h = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Horaini(BigDecimal bigDecimal) {
        this.f13742a = (byte) 0;
        this.f13748g = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Id(BigDecimal bigDecimal) {
        this.f13742a = (byte) 0;
        this.f13751j = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Posicion(BigDecimal bigDecimal) {
        this.f13742a = (byte) 0;
        this.f13750i = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Reglas(h2.p pVar) {
        this.f13743b = (byte) 0;
        this.f13742a = (byte) 0;
        this.C = pVar;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Reglas_SetNull() {
        this.f13743b = (byte) 1;
        this.C = null;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Tieneproductos(boolean z10) {
        this.f13742a = (byte) 0;
        this.f13759r = z10;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Titulo(String str) {
        this.f13742a = (byte) 0;
        this.f13764w = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Titulomensajecupon(String str) {
        this.f13742a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgapplication(String str) {
        this.f13742a = (byte) 0;
        this.f13766y = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgdesktop(String str) {
        this.f13742a = (byte) 0;
        this.f13763v = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgmovil(String str) {
        this.f13742a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgmovil_gxi(String str) {
        this.f13742a = (byte) 0;
        this.f13765x = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Urlimgpopup(String str) {
        this.f13742a = (byte) 0;
        this.f13767z = str;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Vigenciafin(Date date) {
        this.f13744c = (byte) 0;
        this.f13742a = (byte) 0;
        this.f13755n = date;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_Vigenciaini(Date date) {
        this.f13745d = (byte) 0;
        this.f13742a = (byte) 0;
        this.f13756o = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4;
        String str5;
        String str6 = str2;
        String str7 = str;
        if (d0.strcmp("", str7) == 0) {
            str7 = "SDTRespuestaPromocionesCarrusel.Item";
        }
        kVar.y(str7);
        if (d0.strcmp(d0.left(str6, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str6);
        } else {
            str6 = d0.right(str6, d0.len(str2) - 10);
        }
        String str8 = str6;
        kVar.s("descripcion", this.f13762u);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.C != null) {
            String str9 = d0.strcmp(str8, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.C.f0(kVar, "reglas", str9, "reglasItem", str9);
        }
        kVar.s("urlImgDesktop", this.f13763v);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("acumulable", d0.booltostr(this.f13758q));
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f13764w);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlImgMovil", this.B);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlImgMovil_GXI", this.f13765x);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horaIni", d0.trim(d0.strNoRound(this.f13748g, 10, 5)));
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlImgApplication", this.f13766y);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlImgPopUp", this.f13767z);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horaFin", d0.trim(d0.strNoRound(this.f13749h, 10, 5)));
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("posicion", d0.trim(d0.strNoRound(this.f13750i, 10, 5)));
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tituloMensajeCupon", this.A);
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13755n) && this.f13744c == 1) {
            kVar.s("vigenciaFin", "");
            if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            str3 = "T";
        } else {
            this.f13753l = "";
            str3 = "T";
            this.f13754m = d0.trim(d0.str(d0.year(this.f13755n), 10, 0));
            this.f13753l += d0.substring("0000", 1, 4 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += "-";
            this.f13754m = d0.trim(d0.str(d0.month(this.f13755n), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += "-";
            this.f13754m = d0.trim(d0.str(d0.day(this.f13755n), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += str3;
            this.f13754m = d0.trim(d0.str(d0.hour(this.f13755n), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += ":";
            this.f13754m = d0.trim(d0.str(d0.minute(this.f13755n), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += ":";
            this.f13754m = d0.trim(d0.str(d0.second(this.f13755n), 10, 0));
            String str10 = this.f13753l + d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l = str10;
            kVar.s("vigenciaFin", str10);
            if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("id", d0.trim(d0.strNoRound(this.f13751j, 10, 5)));
        if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13756o) && this.f13745d == 1) {
            kVar.s("vigenciaIni", "");
            if (d0.strcmp(str8, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            str5 = "xmlns";
            str4 = str8;
        } else {
            this.f13753l = "";
            str4 = str8;
            this.f13754m = d0.trim(d0.str(d0.year(this.f13756o), 10, 0));
            this.f13753l += d0.substring("0000", 1, 4 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += "-";
            this.f13754m = d0.trim(d0.str(d0.month(this.f13756o), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += "-";
            this.f13754m = d0.trim(d0.str(d0.day(this.f13756o), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += str3;
            this.f13754m = d0.trim(d0.str(d0.hour(this.f13756o), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += ":";
            this.f13754m = d0.trim(d0.str(d0.minute(this.f13756o), 10, 0));
            this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l += ":";
            this.f13754m = d0.trim(d0.str(d0.second(this.f13756o), 10, 0));
            String str11 = this.f13753l + d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
            this.f13753l = str11;
            kVar.s("vigenciaIni", str11);
            if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
                str5 = "xmlns";
                kVar.p(str5, "LaComerApp_PerfHorario");
            } else {
                str5 = "xmlns";
            }
        }
        kVar.s("tieneProductos", d0.booltostr(this.f13759r));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p(str5, "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item");
        this.C = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item");
        this.C = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("descripcion", this.f13762u, false, false);
        Object obj = this.C;
        if (obj != null) {
            AddObjectProperty("reglas", obj, false, false);
        }
        AddObjectProperty("urlImgDesktop", this.f13763v, false, false);
        AddObjectProperty("acumulable", Boolean.valueOf(this.f13758q), false, false);
        AddObjectProperty("titulo", this.f13764w, false, false);
        AddObjectProperty("urlImgMovil", this.B, false, false);
        AddObjectProperty("urlImgMovil_GXI", this.f13765x, false, false);
        AddObjectProperty("horaIni", this.f13748g, false, false);
        AddObjectProperty("urlImgApplication", this.f13766y, false, false);
        AddObjectProperty("urlImgPopUp", this.f13767z, false, false);
        AddObjectProperty("horaFin", this.f13749h, false, false);
        AddObjectProperty("posicion", this.f13750i, false, false);
        AddObjectProperty("tituloMensajeCupon", this.A, false, false);
        this.f13757p = this.f13755n;
        this.f13753l = "";
        this.f13754m = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f13753l += d0.substring("0000", 1, 4 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "-";
        this.f13754m = d0.trim(d0.str(d0.month(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "-";
        this.f13754m = d0.trim(d0.str(d0.day(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "T";
        this.f13754m = d0.trim(d0.str(d0.hour(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += ":";
        this.f13754m = d0.trim(d0.str(d0.minute(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += ":";
        this.f13754m = d0.trim(d0.str(d0.second(this.f13757p), 10, 0));
        String str = this.f13753l + d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l = str;
        AddObjectProperty("vigenciaFin", str, false, false);
        AddObjectProperty("id", this.f13751j, false, false);
        this.f13757p = this.f13756o;
        this.f13753l = "";
        this.f13754m = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f13753l += d0.substring("0000", 1, 4 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "-";
        this.f13754m = d0.trim(d0.str(d0.month(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "-";
        this.f13754m = d0.trim(d0.str(d0.day(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += "T";
        this.f13754m = d0.trim(d0.str(d0.hour(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += ":";
        this.f13754m = d0.trim(d0.str(d0.minute(this.f13757p), 10, 0));
        this.f13753l += d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l += ":";
        this.f13754m = d0.trim(d0.str(d0.second(this.f13757p), 10, 0));
        String str2 = this.f13753l + d0.substring("00", 1, 2 - d0.len(this.f13754m)) + this.f13754m;
        this.f13753l = str2;
        AddObjectProperty("vigenciaIni", str2, false, false);
        AddObjectProperty("tieneProductos", Boolean.valueOf(this.f13759r), false, false);
    }
}
