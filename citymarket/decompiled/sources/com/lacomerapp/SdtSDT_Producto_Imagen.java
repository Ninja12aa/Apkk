package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Producto_Imagen extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f14474m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14475a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14476b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14477c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14478d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14479e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14480f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14481g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14482h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14483i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14484j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14485k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14486l;

    public SdtSDT_Producto_Imagen() {
        this(new u0(SdtSDT_Producto_Imagen.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_Producto_Imagen_Artean(dVar.k("artean"));
        setgxTv_SdtSDT_Producto_Imagen_Id((short) d0.lval(dVar.k("ID")));
        setgxTv_SdtSDT_Producto_Imagen_Imagen(dVar.k("Imagen"));
        setgxTv_SdtSDT_Producto_Imagen_Oferta(dVar.k("Oferta"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14474m.get(str);
    }

    public String getgxTv_SdtSDT_Producto_Imagen_Artean() {
        return this.f14482h;
    }

    public short getgxTv_SdtSDT_Producto_Imagen_Id() {
        return this.f14476b;
    }

    @k0
    public String getgxTv_SdtSDT_Producto_Imagen_Imagen() {
        return this.f14485k;
    }

    public String getgxTv_SdtSDT_Producto_Imagen_Imagen_gxi() {
        return this.f14483i;
    }

    @k0
    public String getgxTv_SdtSDT_Producto_Imagen_Oferta() {
        return this.f14486l;
    }

    public String getgxTv_SdtSDT_Producto_Imagen_Oferta_gxi() {
        return this.f14484j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14481g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14482h = "";
        this.f14475a = (byte) 1;
        this.f14485k = "";
        this.f14483i = "";
        this.f14486l = "";
        this.f14484j = "";
        this.f14479e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14481g = false;
        this.f14479e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14478d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14479e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14477c = (short) 0;
                this.f14480f = false;
                if (d0.strcmp2(jVar.h0(), "artean")) {
                    this.f14482h = jVar.m0();
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ID")) {
                    this.f14476b = (short) getnumericvalue(jVar.m0());
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f14485k = jVar.m0();
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f14483i = jVar.m0();
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Oferta")) {
                    this.f14486l = jVar.m0();
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Oferta_GXI")) {
                    this.f14484j = jVar.m0();
                    this.f14480f = true;
                    if (t02 > 0) {
                        this.f14477c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14480f) {
                    this.f14477c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14478d = (short) (this.f14478d + 1);
                if (this.f14477c == 0 || this.f14481g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14479e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14478d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("artean", d0.trim(this.f14482h));
        dVar.b("ID", d0.trim(d0.str(this.f14476b, 4, 0)));
        String str = this.f14485k;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f14485k) : h2.r.b(this.f14483i));
        String str2 = this.f14486l;
        dVar.b("Oferta", (str2 == null || str2.length() != 0) ? d0.trim(this.f14486l) : h2.r.b(this.f14484j));
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Artean(String str) {
        this.f14475a = (byte) 0;
        this.f14482h = str;
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Id(short s10) {
        this.f14475a = (byte) 0;
        this.f14476b = s10;
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Imagen(String str) {
        this.f14475a = (byte) 0;
        this.f14485k = str;
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Imagen_gxi(String str) {
        this.f14475a = (byte) 0;
        this.f14483i = str;
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Oferta(String str) {
        this.f14475a = (byte) 0;
        this.f14486l = str;
    }

    public void setgxTv_SdtSDT_Producto_Imagen_Oferta_gxi(String str) {
        this.f14475a = (byte) 0;
        this.f14484j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Producto_Imagen";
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
        kVar.s("artean", this.f14482h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ID", d0.trim(d0.str(this.f14476b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f14485k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f14483i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Oferta", this.f14486l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Oferta_GXI", this.f14484j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Producto_Imagen(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Producto_Imagen");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Producto_Imagen(u0 u0Var) {
        super(u0Var, "SdtSDT_Producto_Imagen");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artean", this.f14482h, false, false);
        AddObjectProperty("ID", Short.valueOf(this.f14476b), false, false);
        AddObjectProperty("Imagen", this.f14485k, false, false);
        AddObjectProperty("Imagen_GXI", this.f14483i, false, false);
        AddObjectProperty("Oferta", this.f14486l, false, false);
        AddObjectProperty("Oferta_GXI", this.f14484j, false, false);
    }
}
