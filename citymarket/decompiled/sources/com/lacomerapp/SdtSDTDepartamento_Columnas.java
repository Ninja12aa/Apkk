package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDepartamento_Columnas extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f12607y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12608a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12609b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12610c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12611d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12612e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12613f;

    /* renamed from: g, reason: collision with root package name */
    protected short f12614g;

    /* renamed from: h, reason: collision with root package name */
    protected long f12615h;

    /* renamed from: i, reason: collision with root package name */
    protected long f12616i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12617j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12618k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12619l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12620m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f12621n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12622o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12623p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12624q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12625r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12626s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12627t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12628u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12629v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12630w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12631x;

    public SdtSDTDepartamento_Columnas() {
        this(new u0(SdtSDTDepartamento_Columnas.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12607y.get(str);
    }

    public long getgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_1() {
        return this.f12615h;
    }

    public long getgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_2() {
        return this.f12616i;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_1() {
        return this.f12624q;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_2() {
        return this.f12628u;
    }

    public short getgxTv_SdtSDTDepartamento_Columnas_Departamentoid_1() {
        return this.f12611d;
    }

    public short getgxTv_SdtSDTDepartamento_Columnas_Departamentoid_2() {
        return this.f12612e;
    }

    @k0
    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1() {
        return this.f12630w;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1_gxi() {
        return this.f12623p;
    }

    @k0
    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2() {
        return this.f12631x;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2_gxi() {
        return this.f12627t;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_1() {
        return this.f12622o;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_2() {
        return this.f12626s;
    }

    public byte getgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_1() {
        return this.f12609b;
    }

    public byte getgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_2() {
        return this.f12610c;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_1() {
        return this.f12625r;
    }

    public String getgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_2() {
        return this.f12629v;
    }

    public boolean getgxTv_SdtSDTDepartamento_Columnas_Isseleccion_1() {
        return this.f12618k;
    }

    public boolean getgxTv_SdtSDTDepartamento_Columnas_Isseleccion_2() {
        return this.f12619l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12621n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12622o = "";
        this.f12608a = (byte) 1;
        this.f12630w = "";
        this.f12623p = "";
        this.f12624q = "";
        this.f12625r = "";
        this.f12626s = "";
        this.f12631x = "";
        this.f12627t = "";
        this.f12628u = "";
        this.f12629v = "";
        this.f12617j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12621n = false;
        this.f12617j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12614g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12617j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12613f = (short) 0;
                this.f12620m = false;
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombre_1")) {
                    this.f12622o = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_1")) {
                    this.f12630w = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_1_GXI")) {
                    this.f12623p = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoId_1")) {
                    this.f12611d = (short) getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoBusqueda_1")) {
                    this.f12624q = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTipo_1")) {
                    this.f12609b = (byte) getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTotalArticulos_1")) {
                    this.f12625r = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DEpartamentoArticulosTotal_1")) {
                    this.f12615h = getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isSeleccion_1")) {
                    this.f12618k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombre_2")) {
                    this.f12626s = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_2")) {
                    this.f12631x = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_2_GXI")) {
                    this.f12627t = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoId_2")) {
                    this.f12612e = (short) getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoBusqueda_2")) {
                    this.f12628u = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTipo_2")) {
                    this.f12610c = (byte) getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTotalArticulos_2")) {
                    this.f12629v = jVar.m0();
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DEpartamentoArticulosTotal_2")) {
                    this.f12616i = getnumericvalue(jVar.m0());
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isSeleccion_2")) {
                    this.f12619l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12620m = true;
                    if (t02 > 0) {
                        this.f12613f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12620m) {
                    this.f12613f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12614g = (short) (this.f12614g + 1);
                if (this.f12613f == 0 || this.f12621n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12617j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12614g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("DepartamentoNombre_1", d0.trim(this.f12622o));
        String str = this.f12630w;
        dVar.b("DepartamentoImagen_1", (str == null || str.length() != 0) ? d0.trim(this.f12630w) : h2.r.b(this.f12623p));
        dVar.b("DepartamentoId_1", d0.trim(d0.str(this.f12611d, 4, 0)));
        dVar.b("DepartamentoBusqueda_1", d0.trim(this.f12624q));
        dVar.b("DepartamentoTipo_1", d0.trim(d0.str(this.f12609b, 2, 0)));
        dVar.b("DepartamentoTotalArticulos_1", d0.trim(this.f12625r));
        dVar.b("DEpartamentoArticulosTotal_1", d0.trim(d0.str(this.f12615h, 10, 0)));
        dVar.b("isSeleccion_1", d0.trim(d0.booltostr(this.f12618k)));
        dVar.b("DepartamentoNombre_2", d0.trim(this.f12626s));
        String str2 = this.f12631x;
        dVar.b("DepartamentoImagen_2", (str2 == null || str2.length() != 0) ? d0.trim(this.f12631x) : h2.r.b(this.f12627t));
        dVar.b("DepartamentoId_2", d0.trim(d0.str(this.f12612e, 4, 0)));
        dVar.b("DepartamentoBusqueda_2", d0.trim(this.f12628u));
        dVar.b("DepartamentoTipo_2", d0.trim(d0.str(this.f12610c, 2, 0)));
        dVar.b("DepartamentoTotalArticulos_2", d0.trim(this.f12629v));
        dVar.b("DEpartamentoArticulosTotal_2", d0.trim(d0.str(this.f12616i, 10, 0)));
        dVar.b("isSeleccion_2", d0.trim(d0.booltostr(this.f12619l)));
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_1(long j10) {
        this.f12608a = (byte) 0;
        this.f12615h = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_2(long j10) {
        this.f12608a = (byte) 0;
        this.f12616i = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_1(String str) {
        this.f12608a = (byte) 0;
        this.f12624q = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_2(String str) {
        this.f12608a = (byte) 0;
        this.f12628u = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoid_1(short s10) {
        this.f12608a = (byte) 0;
        this.f12611d = s10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoid_2(short s10) {
        this.f12608a = (byte) 0;
        this.f12612e = s10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1(String str) {
        this.f12608a = (byte) 0;
        this.f12630w = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1_gxi(String str) {
        this.f12608a = (byte) 0;
        this.f12623p = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2(String str) {
        this.f12608a = (byte) 0;
        this.f12631x = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2_gxi(String str) {
        this.f12608a = (byte) 0;
        this.f12627t = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_1(String str) {
        this.f12608a = (byte) 0;
        this.f12622o = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_2(String str) {
        this.f12608a = (byte) 0;
        this.f12626s = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_1(byte b10) {
        this.f12608a = (byte) 0;
        this.f12609b = b10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_2(byte b10) {
        this.f12608a = (byte) 0;
        this.f12610c = b10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_1(String str) {
        this.f12608a = (byte) 0;
        this.f12625r = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_2(String str) {
        this.f12608a = (byte) 0;
        this.f12629v = str;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Isseleccion_1(boolean z10) {
        this.f12608a = (byte) 0;
        this.f12618k = z10;
    }

    public void setgxTv_SdtSDTDepartamento_Columnas_Isseleccion_2(boolean z10) {
        this.f12608a = (byte) 0;
        this.f12619l = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDepartamento_Columnas";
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
        kVar.s("DepartamentoNombre_1", this.f12622o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_1", this.f12630w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_1_GXI", this.f12623p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoId_1", d0.trim(d0.str(this.f12611d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoBusqueda_1", this.f12624q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTipo_1", d0.trim(d0.str(this.f12609b, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTotalArticulos_1", this.f12625r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DEpartamentoArticulosTotal_1", d0.trim(d0.str(this.f12615h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isSeleccion_1", d0.booltostr(this.f12618k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoNombre_2", this.f12626s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_2", this.f12631x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_2_GXI", this.f12627t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoId_2", d0.trim(d0.str(this.f12612e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoBusqueda_2", this.f12628u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTipo_2", d0.trim(d0.str(this.f12610c, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTotalArticulos_2", this.f12629v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DEpartamentoArticulosTotal_2", d0.trim(d0.str(this.f12616i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isSeleccion_2", d0.booltostr(this.f12619l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDepartamento_Columnas(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDepartamento_Columnas");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDepartamento_Columnas(u0 u0Var) {
        super(u0Var, "SdtSDTDepartamento_Columnas");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DepartamentoNombre_1", this.f12622o, false, false);
        AddObjectProperty("DepartamentoImagen_1", this.f12630w, false, false);
        AddObjectProperty("DepartamentoImagen_1_GXI", this.f12623p, false, false);
        AddObjectProperty("DepartamentoId_1", Short.valueOf(this.f12611d), false, false);
        AddObjectProperty("DepartamentoBusqueda_1", this.f12624q, false, false);
        AddObjectProperty("DepartamentoTipo_1", Byte.valueOf(this.f12609b), false, false);
        AddObjectProperty("DepartamentoTotalArticulos_1", this.f12625r, false, false);
        AddObjectProperty("DEpartamentoArticulosTotal_1", Long.valueOf(this.f12615h), false, false);
        AddObjectProperty("isSeleccion_1", Boolean.valueOf(this.f12618k), false, false);
        AddObjectProperty("DepartamentoNombre_2", this.f12626s, false, false);
        AddObjectProperty("DepartamentoImagen_2", this.f12631x, false, false);
        AddObjectProperty("DepartamentoImagen_2_GXI", this.f12627t, false, false);
        AddObjectProperty("DepartamentoId_2", Short.valueOf(this.f12612e), false, false);
        AddObjectProperty("DepartamentoBusqueda_2", this.f12628u, false, false);
        AddObjectProperty("DepartamentoTipo_2", Byte.valueOf(this.f12610c), false, false);
        AddObjectProperty("DepartamentoTotalArticulos_2", this.f12629v, false, false);
        AddObjectProperty("DEpartamentoArticulosTotal_2", Long.valueOf(this.f12616i), false, false);
        AddObjectProperty("isSeleccion_2", Boolean.valueOf(this.f12619l), false, false);
    }
}
