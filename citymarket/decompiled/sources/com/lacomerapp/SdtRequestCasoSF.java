package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestCasoSF extends com.genexus.xml.c {

    /* renamed from: z, reason: collision with root package name */
    private static HashMap f10073z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10074a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10075b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10076c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10077d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10078e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10079f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10080g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10081h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10082i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10083j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10084k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10085l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10086m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10087n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10088o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10089p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10090q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10091r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10092s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10093t;

    /* renamed from: u, reason: collision with root package name */
    protected String f10094u;

    /* renamed from: v, reason: collision with root package name */
    protected String f10095v;

    /* renamed from: w, reason: collision with root package name */
    protected String f10096w;

    /* renamed from: x, reason: collision with root package name */
    protected String f10097x;

    /* renamed from: y, reason: collision with root package name */
    protected h2.p f10098y;

    public SdtRequestCasoSF() {
        this(new u0(SdtRequestCasoSF.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10073z.get(str);
    }

    public h2.p getgxTv_SdtRequestCasoSF_Articulos() {
        if (this.f10098y == null) {
            this.f10098y = new h2.p(SdtRequestCasoSF_articulosItem.class, "RequestCasoSF.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10074a = (byte) 0;
        return this.f10098y;
    }

    public boolean getgxTv_SdtRequestCasoSF_Articulos_IsNull() {
        return this.f10098y == null;
    }

    public String getgxTv_SdtRequestCasoSF_Clienteid() {
        return this.f10082i;
    }

    public String getgxTv_SdtRequestCasoSF_Comentariocliente() {
        return this.f10087n;
    }

    public String getgxTv_SdtRequestCasoSF_Descripcioncaso() {
        return this.f10086m;
    }

    public String getgxTv_SdtRequestCasoSF_Estatuscaso() {
        return this.f10085l;
    }

    public String getgxTv_SdtRequestCasoSF_Estrellas() {
        return this.f10093t;
    }

    public String getgxTv_SdtRequestCasoSF_Etapacaso() {
        return this.f10083j;
    }

    public String getgxTv_SdtRequestCasoSF_Fechaaperturacaso() {
        return this.f10095v;
    }

    public String getgxTv_SdtRequestCasoSF_Fechacierrecaso() {
        return this.f10096w;
    }

    public String getgxTv_SdtRequestCasoSF_Foliopedido() {
        return this.f10081h;
    }

    public String getgxTv_SdtRequestCasoSF_Horacambioetapa() {
        return this.f10084k;
    }

    public String getgxTv_SdtRequestCasoSF_Motivocaso() {
        return this.f10088o;
    }

    public String getgxTv_SdtRequestCasoSF_Origecaso() {
        return this.f10094u;
    }

    public boolean getgxTv_SdtRequestCasoSF_Regalo() {
        return this.f10078e;
    }

    public String getgxTv_SdtRequestCasoSF_Tiendasucursal() {
        return this.f10097x;
    }

    public String getgxTv_SdtRequestCasoSF_Tipificacion_1() {
        return this.f10089p;
    }

    public String getgxTv_SdtRequestCasoSF_Tipificacion_2() {
        return this.f10090q;
    }

    public String getgxTv_SdtRequestCasoSF_Tipificacion_3() {
        return this.f10091r;
    }

    public String getgxTv_SdtRequestCasoSF_Tipificacion_4() {
        return this.f10092s;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10081h = "";
        this.f10074a = (byte) 1;
        this.f10082i = "";
        this.f10083j = "";
        this.f10084k = "";
        this.f10085l = "";
        this.f10086m = "";
        this.f10087n = "";
        this.f10088o = "";
        this.f10089p = "";
        this.f10090q = "";
        this.f10091r = "";
        this.f10092s = "";
        this.f10093t = "";
        this.f10094u = "";
        this.f10095v = "";
        this.f10096w = "";
        this.f10097x = "";
        this.f10077d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10080g = false;
        this.f10077d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10076c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10077d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10075b = (short) 0;
                this.f10079f = false;
                if (d0.strcmp2(jVar.h0(), "folioPedido")) {
                    this.f10081h = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clienteId")) {
                    this.f10082i = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "etapaCaso")) {
                    this.f10083j = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horaCambioEtapa")) {
                    this.f10084k = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusCaso")) {
                    this.f10085l = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcionCaso")) {
                    this.f10086m = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "comentarioCliente")) {
                    this.f10087n = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "motivoCaso")) {
                    this.f10088o = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "regalo")) {
                    this.f10078e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_1")) {
                    this.f10089p = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_2")) {
                    this.f10090q = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_3")) {
                    this.f10091r = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_4")) {
                    this.f10092s = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estrellas")) {
                    this.f10093t = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "origeCaso")) {
                    this.f10094u = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaAperturaCaso")) {
                    this.f10095v = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaCierreCaso")) {
                    this.f10096w = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tiendaSucursal")) {
                    this.f10097x = jVar.m0();
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulos")) {
                    if (this.f10098y == null) {
                        this.f10098y = new h2.p(SdtRequestCasoSF_articulosItem.class, "RequestCasoSF.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10098y.T(jVar, "articulos", "articulosItem");
                    }
                    this.f10079f = true;
                    if (t02 > 0) {
                        this.f10075b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f10079f) {
                    this.f10075b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10076c = (short) (this.f10076c + 1);
                if (this.f10075b == 0 || this.f10080g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10077d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10076c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("folioPedido", d0.trim(this.f10081h));
        dVar.b("clienteId", d0.trim(this.f10082i));
        dVar.b("etapaCaso", d0.trim(this.f10083j));
        dVar.b("horaCambioEtapa", d0.trim(this.f10084k));
        dVar.b("estatusCaso", d0.trim(this.f10085l));
        dVar.b("descripcionCaso", d0.trim(this.f10086m));
        dVar.b("comentarioCliente", d0.trim(this.f10087n));
        dVar.b("motivoCaso", d0.trim(this.f10088o));
        dVar.b("regalo", d0.trim(d0.booltostr(this.f10078e)));
        dVar.b("tipificacion_1", d0.trim(this.f10089p));
        dVar.b("tipificacion_2", d0.trim(this.f10090q));
        dVar.b("tipificacion_3", d0.trim(this.f10091r));
        dVar.b("tipificacion_4", d0.trim(this.f10092s));
        dVar.b("estrellas", d0.trim(this.f10093t));
        dVar.b("origeCaso", d0.trim(this.f10094u));
        dVar.b("fechaAperturaCaso", d0.trim(this.f10095v));
        dVar.b("fechaCierreCaso", d0.trim(this.f10096w));
        dVar.b("tiendaSucursal", d0.trim(this.f10097x));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10098y != null) {
            for (int i10 = 0; i10 < this.f10098y.size(); i10++) {
                SdtRequestCasoSF_articulosItem sdtRequestCasoSF_articulosItem = (SdtRequestCasoSF_articulosItem) this.f10098y.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "RequestCasoSF.articulosItem", dVar, f10);
                sdtRequestCasoSF_articulosItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("articulos", f10);
    }

    public void setgxTv_SdtRequestCasoSF_Articulos(h2.p pVar) {
        this.f10074a = (byte) 0;
        this.f10098y = pVar;
    }

    public void setgxTv_SdtRequestCasoSF_Articulos_SetNull() {
        this.f10098y = null;
    }

    public void setgxTv_SdtRequestCasoSF_Clienteid(String str) {
        this.f10074a = (byte) 0;
        this.f10082i = str;
    }

    public void setgxTv_SdtRequestCasoSF_Comentariocliente(String str) {
        this.f10074a = (byte) 0;
        this.f10087n = str;
    }

    public void setgxTv_SdtRequestCasoSF_Descripcioncaso(String str) {
        this.f10074a = (byte) 0;
        this.f10086m = str;
    }

    public void setgxTv_SdtRequestCasoSF_Estatuscaso(String str) {
        this.f10074a = (byte) 0;
        this.f10085l = str;
    }

    public void setgxTv_SdtRequestCasoSF_Estrellas(String str) {
        this.f10074a = (byte) 0;
        this.f10093t = str;
    }

    public void setgxTv_SdtRequestCasoSF_Etapacaso(String str) {
        this.f10074a = (byte) 0;
        this.f10083j = str;
    }

    public void setgxTv_SdtRequestCasoSF_Fechaaperturacaso(String str) {
        this.f10074a = (byte) 0;
        this.f10095v = str;
    }

    public void setgxTv_SdtRequestCasoSF_Fechacierrecaso(String str) {
        this.f10074a = (byte) 0;
        this.f10096w = str;
    }

    public void setgxTv_SdtRequestCasoSF_Foliopedido(String str) {
        this.f10074a = (byte) 0;
        this.f10081h = str;
    }

    public void setgxTv_SdtRequestCasoSF_Horacambioetapa(String str) {
        this.f10074a = (byte) 0;
        this.f10084k = str;
    }

    public void setgxTv_SdtRequestCasoSF_Motivocaso(String str) {
        this.f10074a = (byte) 0;
        this.f10088o = str;
    }

    public void setgxTv_SdtRequestCasoSF_Origecaso(String str) {
        this.f10074a = (byte) 0;
        this.f10094u = str;
    }

    public void setgxTv_SdtRequestCasoSF_Regalo(boolean z10) {
        this.f10074a = (byte) 0;
        this.f10078e = z10;
    }

    public void setgxTv_SdtRequestCasoSF_Tiendasucursal(String str) {
        this.f10074a = (byte) 0;
        this.f10097x = str;
    }

    public void setgxTv_SdtRequestCasoSF_Tipificacion_1(String str) {
        this.f10074a = (byte) 0;
        this.f10089p = str;
    }

    public void setgxTv_SdtRequestCasoSF_Tipificacion_2(String str) {
        this.f10074a = (byte) 0;
        this.f10090q = str;
    }

    public void setgxTv_SdtRequestCasoSF_Tipificacion_3(String str) {
        this.f10074a = (byte) 0;
        this.f10091r = str;
    }

    public void setgxTv_SdtRequestCasoSF_Tipificacion_4(String str) {
        this.f10074a = (byte) 0;
        this.f10092s = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtRequestCasoSF(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestCasoSF");
        this.f10098y = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestCasoSF";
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
        kVar.s("folioPedido", this.f10081h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clienteId", this.f10082i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("etapaCaso", this.f10083j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horaCambioEtapa", this.f10084k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusCaso", this.f10085l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcionCaso", this.f10086m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("comentarioCliente", this.f10087n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("motivoCaso", this.f10088o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("regalo", d0.booltostr(this.f10078e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_1", this.f10089p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_2", this.f10090q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_3", this.f10091r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_4", this.f10092s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estrellas", this.f10093t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("origeCaso", this.f10094u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaAperturaCaso", this.f10095v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaCierreCaso", this.f10096w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tiendaSucursal", this.f10097x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10098y != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10098y.f0(kVar, "articulos", str3, "articulosItem", str3);
        }
        kVar.t();
    }

    public SdtRequestCasoSF(u0 u0Var) {
        super(u0Var, "SdtRequestCasoSF");
        this.f10098y = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("folioPedido", this.f10081h, false, false);
        AddObjectProperty("clienteId", this.f10082i, false, false);
        AddObjectProperty("etapaCaso", this.f10083j, false, false);
        AddObjectProperty("horaCambioEtapa", this.f10084k, false, false);
        AddObjectProperty("estatusCaso", this.f10085l, false, false);
        AddObjectProperty("descripcionCaso", this.f10086m, false, false);
        AddObjectProperty("comentarioCliente", this.f10087n, false, false);
        AddObjectProperty("motivoCaso", this.f10088o, false, false);
        AddObjectProperty("regalo", Boolean.valueOf(this.f10078e), false, false);
        AddObjectProperty("tipificacion_1", this.f10089p, false, false);
        AddObjectProperty("tipificacion_2", this.f10090q, false, false);
        AddObjectProperty("tipificacion_3", this.f10091r, false, false);
        AddObjectProperty("tipificacion_4", this.f10092s, false, false);
        AddObjectProperty("estrellas", this.f10093t, false, false);
        AddObjectProperty("origeCaso", this.f10094u, false, false);
        AddObjectProperty("fechaAperturaCaso", this.f10095v, false, false);
        AddObjectProperty("fechaCierreCaso", this.f10096w, false, false);
        AddObjectProperty("tiendaSucursal", this.f10097x, false, false);
        if (this.f10098y == null) {
            this.f10098y = new h2.p(SdtRequestCasoSF_articulosItem.class, "RequestCasoSF.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        h2.p pVar = this.f10098y;
        if (pVar != null) {
            AddObjectProperty("articulos", pVar, false, false);
        }
    }
}
