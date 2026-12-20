package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f10820p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10821a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10822b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10823c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10824d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10825e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10826f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10827g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10828h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10829i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10830j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10831k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10832l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10833m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10834n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10835o;

    public SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt() {
        this(new u0(SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10820p.get(str);
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Campobusqueda() {
        return this.f10832l;
    }

    @k0
    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato() {
        return this.f10835o;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato_gxi() {
        return this.f10830j;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formatoseleccionado() {
        return this.f10833m;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Gxdynprop() {
        return this.f10826f;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Menuseccion() {
        return this.f10834n;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pagina() {
        return this.f10831k;
    }

    public String getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pgmname() {
        return this.f10825e;
    }

    public int getgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Totalarticulos() {
        return this.f10824d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10829i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10835o = "";
        this.f10821a = (byte) 1;
        this.f10830j = "";
        this.f10831k = "";
        this.f10832l = "";
        this.f10833m = "";
        this.f10834n = "";
        this.f10825e = "";
        this.f10826f = "";
        this.f10827g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10829i = false;
        this.f10827g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10823c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10827g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10822b = (short) 0;
                this.f10828h = false;
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f10835o = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato_GXI")) {
                    this.f10830j = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10824d = (int) getnumericvalue(jVar.m0());
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f10831k = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10832l = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10833m = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f10834n = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10825e = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10826f = jVar.m0();
                    this.f10828h = true;
                    if (t02 > 0) {
                        this.f10822b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10828h) {
                    this.f10822b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10823c = (short) (this.f10823c + 1);
                if (this.f10822b == 0 || this.f10829i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10827g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10823c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f10835o;
        dVar.b("Formato", (str == null || str.length() != 0) ? d0.trim(this.f10835o) : h2.r.b(this.f10830j));
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10824d, 8, 0)));
        dVar.b("Pagina", d0.trim(this.f10831k));
        dVar.b("Campobusqueda", d0.trim(this.f10832l));
        dVar.b("Formatoseleccionado", d0.trim(this.f10833m));
        dVar.b("Menuseccion", d0.trim(this.f10834n));
        dVar.b("Pgmname", d0.trim(this.f10825e));
        dVar.b("Gxdynprop", d0.trim(this.f10826f));
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Campobusqueda(String str) {
        this.f10821a = (byte) 0;
        this.f10832l = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato(String str) {
        this.f10821a = (byte) 0;
        this.f10835o = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato_gxi(String str) {
        this.f10821a = (byte) 0;
        this.f10830j = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10821a = (byte) 0;
        this.f10833m = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Gxdynprop(String str) {
        this.f10821a = (byte) 0;
        this.f10826f = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Menuseccion(String str) {
        this.f10821a = (byte) 0;
        this.f10834n = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pagina(String str) {
        this.f10821a = (byte) 0;
        this.f10831k = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pgmname(String str) {
        this.f10821a = (byte) 0;
        this.f10825e = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10821a = (byte) 0;
        this.f10824d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAnadirTarjetaPagoDetalle_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Formato", this.f10835o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato_GXI", this.f10830j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10824d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pagina", this.f10831k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10832l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10833m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f10834n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10825e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10826f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Formato", this.f10835o, false, false);
        AddObjectProperty("Formato_GXI", this.f10830j, false, false);
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10824d), false, false);
        AddObjectProperty("Pagina", this.f10831k, false, false);
        AddObjectProperty("Campobusqueda", this.f10832l, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10833m, false, false);
        AddObjectProperty("Menuseccion", this.f10834n, false, false);
        AddObjectProperty("Pgmname", this.f10825e, false, false);
        AddObjectProperty("Gxdynprop", this.f10826f, false, false);
    }
}
