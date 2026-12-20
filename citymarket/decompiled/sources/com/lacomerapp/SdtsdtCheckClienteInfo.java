package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCheckClienteInfo extends com.genexus.xml.c {

    /* renamed from: z, reason: collision with root package name */
    private static HashMap f15807z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15808a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15809b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15810c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f15811d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15812e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15813f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15814g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f15815h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f15816i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f15817j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f15818k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f15819l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f15820m;

    /* renamed from: n, reason: collision with root package name */
    protected BigDecimal f15821n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15822o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15823p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f15824q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f15825r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15826s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15827t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15828u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15829v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15830w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15831x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15832y;

    public SdtsdtCheckClienteInfo() {
        this(new u0(SdtsdtCheckClienteInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15807z.get(str);
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Cliedir() {
        return this.f15826s;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Cliedirid() {
        return this.f15832y;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Clieid() {
        return this.f15818k;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Clienom() {
        return this.f15827t;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Comentario() {
        return this.f15831x;
    }

    public byte getgxTv_SdtsdtCheckClienteInfo_Consultallamada() {
        return this.f15810c;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Diacarrito() {
        return this.f15830w;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Formpagoid() {
        return this.f15821n;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Horariohora() {
        return this.f15815h;
    }

    public boolean getgxTv_SdtsdtCheckClienteInfo_Isinfo() {
        return this.f15823p;
    }

    public byte getgxTv_SdtsdtCheckClienteInfo_Metodopago() {
        return this.f15809b;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Monederovalida() {
        return this.f15820m;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Notificaseguimiento() {
        return this.f15816i;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Sucdes() {
        return this.f15828u;
    }

    public String getgxTv_SdtsdtCheckClienteInfo_Sucdir() {
        return this.f15829v;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Sucid() {
        return this.f15819l;
    }

    public byte getgxTv_SdtsdtCheckClienteInfo_Sustituirproducto() {
        return this.f15811d;
    }

    public short getgxTv_SdtsdtCheckClienteInfo_Tipoentrega() {
        return this.f15812e;
    }

    public BigDecimal getgxTv_SdtsdtCheckClienteInfo_Tiporecoleccion() {
        return this.f15817j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15825r = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15826s = "";
        this.f15808a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15815h = bigDecimal;
        this.f15816i = bigDecimal;
        this.f15827t = "";
        this.f15828u = "";
        this.f15829v = "";
        this.f15817j = bigDecimal;
        this.f15818k = bigDecimal;
        this.f15819l = bigDecimal;
        this.f15830w = "";
        this.f15820m = bigDecimal;
        this.f15821n = bigDecimal;
        this.f15831x = "";
        this.f15832y = "";
        this.f15822o = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15825r = false;
        this.f15822o = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15814g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15822o) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15813f = (short) 0;
                this.f15824q = false;
                if (d0.strcmp2(jVar.h0(), "clieDir")) {
                    this.f15826s = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horarioHora")) {
                    this.f15815h = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "notificaSeguimiento")) {
                    this.f15816i = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoEntrega")) {
                    this.f15812e = (short) getnumericvalue(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieNom")) {
                    this.f15827t = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucDes")) {
                    this.f15828u = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucDir")) {
                    this.f15829v = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "metodoPago")) {
                    this.f15809b = (byte) getnumericvalue(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoRecoleccion")) {
                    this.f15817j = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f15818k = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucId")) {
                    this.f15819l = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diaCarrito")) {
                    this.f15830w = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "consultaLlamada")) {
                    this.f15810c = (byte) getnumericvalue(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sustituirProducto")) {
                    this.f15811d = (byte) getnumericvalue(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "monederoValida")) {
                    this.f15820m = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "formPagoId")) {
                    this.f15821n = h2.k.f(jVar.m0());
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsInfo")) {
                    this.f15823p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "comentario")) {
                    this.f15831x = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieDirId")) {
                    this.f15832y = jVar.m0();
                    this.f15824q = true;
                    if (t02 > 0) {
                        this.f15813f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15824q) {
                    this.f15813f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15814g = (short) (this.f15814g + 1);
                if (this.f15813f == 0 || this.f15825r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15822o);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15814g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Cliedir(String str) {
        this.f15808a = (byte) 0;
        this.f15826s = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Cliedirid(String str) {
        this.f15808a = (byte) 0;
        this.f15832y = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Clieid(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15818k = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Clienom(String str) {
        this.f15808a = (byte) 0;
        this.f15827t = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Comentario(String str) {
        this.f15808a = (byte) 0;
        this.f15831x = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Consultallamada(byte b10) {
        this.f15808a = (byte) 0;
        this.f15810c = b10;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Diacarrito(String str) {
        this.f15808a = (byte) 0;
        this.f15830w = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Formpagoid(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15821n = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Horariohora(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15815h = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Isinfo(boolean z10) {
        this.f15808a = (byte) 0;
        this.f15823p = z10;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Metodopago(byte b10) {
        this.f15808a = (byte) 0;
        this.f15809b = b10;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Monederovalida(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15820m = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Notificaseguimiento(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15816i = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Sucdes(String str) {
        this.f15808a = (byte) 0;
        this.f15828u = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Sucdir(String str) {
        this.f15808a = (byte) 0;
        this.f15829v = str;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Sucid(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15819l = bigDecimal;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Sustituirproducto(byte b10) {
        this.f15808a = (byte) 0;
        this.f15811d = b10;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Tipoentrega(short s10) {
        this.f15808a = (byte) 0;
        this.f15812e = s10;
    }

    public void setgxTv_SdtsdtCheckClienteInfo_Tiporecoleccion(BigDecimal bigDecimal) {
        this.f15808a = (byte) 0;
        this.f15817j = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCheckClienteInfo";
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
        kVar.s("clieDir", this.f15826s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horarioHora", d0.trim(d0.strNoRound(this.f15815h, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("notificaSeguimiento", d0.trim(d0.strNoRound(this.f15816i, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoEntrega", d0.trim(d0.str(this.f15812e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieNom", this.f15827t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucDes", this.f15828u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucDir", this.f15829v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("metodoPago", d0.trim(d0.str(this.f15809b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoRecoleccion", d0.trim(d0.strNoRound(this.f15817j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f15818k, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucId", d0.trim(d0.strNoRound(this.f15819l, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diaCarrito", this.f15830w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("consultaLlamada", d0.trim(d0.str(this.f15810c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sustituirProducto", d0.trim(d0.str(this.f15811d, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("monederoValida", d0.trim(d0.strNoRound(this.f15820m, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("formPagoId", d0.trim(d0.strNoRound(this.f15821n, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsInfo", d0.booltostr(this.f15823p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("comentario", this.f15831x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieDirId", this.f15832y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCheckClienteInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCheckClienteInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCheckClienteInfo(u0 u0Var) {
        super(u0Var, "SdtsdtCheckClienteInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieDir", this.f15826s, false, false);
        AddObjectProperty("horarioHora", this.f15815h, false, false);
        AddObjectProperty("notificaSeguimiento", this.f15816i, false, false);
        AddObjectProperty("tipoEntrega", Short.valueOf(this.f15812e), false, false);
        AddObjectProperty("clieNom", this.f15827t, false, false);
        AddObjectProperty("sucDes", this.f15828u, false, false);
        AddObjectProperty("sucDir", this.f15829v, false, false);
        AddObjectProperty("metodoPago", Byte.valueOf(this.f15809b), false, false);
        AddObjectProperty("tipoRecoleccion", this.f15817j, false, false);
        AddObjectProperty("clieId", this.f15818k, false, false);
        AddObjectProperty("sucId", this.f15819l, false, false);
        AddObjectProperty("diaCarrito", this.f15830w, false, false);
        AddObjectProperty("consultaLlamada", Byte.valueOf(this.f15810c), false, false);
        AddObjectProperty("sustituirProducto", Byte.valueOf(this.f15811d), false, false);
        AddObjectProperty("monederoValida", this.f15820m, false, false);
        AddObjectProperty("formPagoId", this.f15821n, false, false);
        AddObjectProperty("IsInfo", Boolean.valueOf(this.f15823p), false, false);
        AddObjectProperty("comentario", this.f15831x, false, false);
        AddObjectProperty("clieDirId", this.f15832y, false, false);
    }
}
