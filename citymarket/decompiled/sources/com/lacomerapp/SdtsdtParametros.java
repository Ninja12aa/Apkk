package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtParametros extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f16114q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16115a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16116b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16117c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16118d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16119e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16120f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16121g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16122h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16123i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16124j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16125k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16126l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16127m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16128n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16129o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16130p;

    public SdtsdtParametros() {
        this(new u0(SdtsdtParametros.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16114q.get(str);
    }

    public String getgxTv_SdtsdtParametros_Campobusqueda() {
        return this.f16126l;
    }

    public String getgxTv_SdtsdtParametros_Departamentoid() {
        return this.f16129o;
    }

    public String getgxTv_SdtsdtParametros_Departamentonombre() {
        return this.f16130p;
    }

    public BigDecimal getgxTv_SdtsdtParametros_Maximo() {
        return this.f16120f;
    }

    public BigDecimal getgxTv_SdtsdtParametros_Minimo() {
        return this.f16119e;
    }

    public String getgxTv_SdtsdtParametros_Ordenenviar() {
        return this.f16128n;
    }

    public short getgxTv_SdtsdtParametros_Paginabusqueda() {
        return this.f16116b;
    }

    public String getgxTv_SdtsdtParametros_Palabra() {
        return this.f16127m;
    }

    public String getgxTv_SdtsdtParametros_Pantallaorigen() {
        return this.f16125k;
    }

    public boolean getgxTv_SdtsdtParametros_Rangoprecio() {
        return this.f16122h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16124j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16125k = "";
        this.f16115a = (byte) 1;
        this.f16126l = "";
        this.f16127m = "";
        this.f16128n = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16119e = bigDecimal;
        this.f16120f = bigDecimal;
        this.f16129o = "";
        this.f16130p = "";
        this.f16121g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16124j = false;
        this.f16121g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16118d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16121g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16117c = (short) 0;
                this.f16123i = false;
                if (d0.strcmp2(jVar.h0(), "PantallaOrigen")) {
                    this.f16125k = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CampoBusqueda")) {
                    this.f16126l = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PaginaBusqueda")) {
                    this.f16116b = (short) getnumericvalue(jVar.m0());
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Palabra")) {
                    this.f16127m = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OrdenEnviar")) {
                    this.f16128n = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RangoPrecio")) {
                    this.f16122h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Minimo")) {
                    this.f16119e = h2.k.f(jVar.m0());
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Maximo")) {
                    this.f16120f = h2.k.f(jVar.m0());
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoId")) {
                    this.f16129o = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombre")) {
                    this.f16130p = jVar.m0();
                    this.f16123i = true;
                    if (t02 > 0) {
                        this.f16117c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16123i) {
                    this.f16117c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16118d = (short) (this.f16118d + 1);
                if (this.f16117c == 0 || this.f16124j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16121g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16118d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtParametros_Campobusqueda(String str) {
        this.f16115a = (byte) 0;
        this.f16126l = str;
    }

    public void setgxTv_SdtsdtParametros_Departamentoid(String str) {
        this.f16115a = (byte) 0;
        this.f16129o = str;
    }

    public void setgxTv_SdtsdtParametros_Departamentonombre(String str) {
        this.f16115a = (byte) 0;
        this.f16130p = str;
    }

    public void setgxTv_SdtsdtParametros_Maximo(BigDecimal bigDecimal) {
        this.f16115a = (byte) 0;
        this.f16120f = bigDecimal;
    }

    public void setgxTv_SdtsdtParametros_Minimo(BigDecimal bigDecimal) {
        this.f16115a = (byte) 0;
        this.f16119e = bigDecimal;
    }

    public void setgxTv_SdtsdtParametros_Ordenenviar(String str) {
        this.f16115a = (byte) 0;
        this.f16128n = str;
    }

    public void setgxTv_SdtsdtParametros_Paginabusqueda(short s10) {
        this.f16115a = (byte) 0;
        this.f16116b = s10;
    }

    public void setgxTv_SdtsdtParametros_Palabra(String str) {
        this.f16115a = (byte) 0;
        this.f16127m = str;
    }

    public void setgxTv_SdtsdtParametros_Pantallaorigen(String str) {
        this.f16115a = (byte) 0;
        this.f16125k = str;
    }

    public void setgxTv_SdtsdtParametros_Rangoprecio(boolean z10) {
        this.f16115a = (byte) 0;
        this.f16122h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtParametros";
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
        kVar.s("PantallaOrigen", this.f16125k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CampoBusqueda", this.f16126l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PaginaBusqueda", d0.trim(d0.str(this.f16116b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Palabra", this.f16127m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OrdenEnviar", this.f16128n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RangoPrecio", d0.booltostr(this.f16122h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Minimo", d0.trim(d0.strNoRound(this.f16119e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Maximo", d0.trim(d0.strNoRound(this.f16120f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoId", this.f16129o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoNombre", this.f16130p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtParametros(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtParametros");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtParametros(u0 u0Var) {
        super(u0Var, "SdtsdtParametros");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PantallaOrigen", this.f16125k, false, false);
        AddObjectProperty("CampoBusqueda", this.f16126l, false, false);
        AddObjectProperty("PaginaBusqueda", Short.valueOf(this.f16116b), false, false);
        AddObjectProperty("Palabra", this.f16127m, false, false);
        AddObjectProperty("OrdenEnviar", this.f16128n, false, false);
        AddObjectProperty("RangoPrecio", Boolean.valueOf(this.f16122h), false, false);
        AddObjectProperty("Minimo", d0.ltrim(d0.strNoRound(this.f16119e, 18, 2)), false, false);
        AddObjectProperty("Maximo", d0.ltrim(d0.strNoRound(this.f16120f, 18, 2)), false, false);
        AddObjectProperty("DepartamentoId", this.f16129o, false, false);
        AddObjectProperty("DepartamentoNombre", this.f16130p, false, false);
    }
}
