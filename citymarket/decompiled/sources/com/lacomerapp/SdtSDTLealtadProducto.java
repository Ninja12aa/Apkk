package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLealtadProducto extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f12916p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12917a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12918b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12919c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12920d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12921e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12922f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12923g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12924h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12925i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12926j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12927k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12928l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12929m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12930n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12931o;

    public SdtSDTLealtadProducto() {
        this(new u0(SdtSDTLealtadProducto.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12916p.get(str);
    }

    @k0
    public String getgxTv_SdtSDTLealtadProducto_Imagen() {
        return this.f12930n;
    }

    public String getgxTv_SdtSDTLealtadProducto_Imagen_gxi() {
        return this.f12924h;
    }

    @k0
    public String getgxTv_SdtSDTLealtadProducto_Lealtadimage() {
        return this.f12931o;
    }

    public String getgxTv_SdtSDTLealtadProducto_Lealtadimage_gxi() {
        return this.f12925i;
    }

    public String getgxTv_SdtSDTLealtadProducto_Marca() {
        return this.f12928l;
    }

    public String getgxTv_SdtSDTLealtadProducto_Msglimitelealtad() {
        return this.f12929m;
    }

    public String getgxTv_SdtSDTLealtadProducto_Productodesc() {
        return this.f12927k;
    }

    public short getgxTv_SdtSDTLealtadProducto_Promolealtadacumulada() {
        return this.f12918b;
    }

    public String getgxTv_SdtSDTLealtadProducto_Texto() {
        return this.f12926j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12923g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12930n = "";
        this.f12917a = (byte) 1;
        this.f12924h = "";
        this.f12931o = "";
        this.f12925i = "";
        this.f12926j = "";
        this.f12927k = "";
        this.f12928l = "";
        this.f12929m = "";
        this.f12921e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12923g = false;
        this.f12921e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12920d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12921e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12919c = (short) 0;
                this.f12922f = false;
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f12930n = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f12924h = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoLealtadAcumulada")) {
                    this.f12918b = (short) getnumericvalue(jVar.m0());
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LealtadImage")) {
                    this.f12931o = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LealtadImage_GXI")) {
                    this.f12925i = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "texto")) {
                    this.f12926j = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductoDesc")) {
                    this.f12927k = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Marca")) {
                    this.f12928l = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "msgLimiteLealtad")) {
                    this.f12929m = jVar.m0();
                    this.f12922f = true;
                    if (t02 > 0) {
                        this.f12919c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12922f) {
                    this.f12919c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12920d = (short) (this.f12920d + 1);
                if (this.f12919c == 0 || this.f12923g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12921e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12920d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f12930n;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f12930n) : h2.r.b(this.f12924h));
        dVar.b("promoLealtadAcumulada", d0.trim(d0.str(this.f12918b, 4, 0)));
        String str2 = this.f12931o;
        dVar.b("LealtadImage", (str2 == null || str2.length() != 0) ? d0.trim(this.f12931o) : h2.r.b(this.f12925i));
        dVar.b("texto", d0.trim(this.f12926j));
        dVar.b("ProductoDesc", d0.trim(this.f12927k));
        dVar.b("Marca", d0.trim(this.f12928l));
        dVar.b("msgLimiteLealtad", d0.trim(this.f12929m));
    }

    public void setgxTv_SdtSDTLealtadProducto_Imagen(String str) {
        this.f12917a = (byte) 0;
        this.f12930n = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Imagen_gxi(String str) {
        this.f12917a = (byte) 0;
        this.f12924h = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Lealtadimage(String str) {
        this.f12917a = (byte) 0;
        this.f12931o = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Lealtadimage_gxi(String str) {
        this.f12917a = (byte) 0;
        this.f12925i = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Marca(String str) {
        this.f12917a = (byte) 0;
        this.f12928l = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Msglimitelealtad(String str) {
        this.f12917a = (byte) 0;
        this.f12929m = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Productodesc(String str) {
        this.f12917a = (byte) 0;
        this.f12927k = str;
    }

    public void setgxTv_SdtSDTLealtadProducto_Promolealtadacumulada(short s10) {
        this.f12917a = (byte) 0;
        this.f12918b = s10;
    }

    public void setgxTv_SdtSDTLealtadProducto_Texto(String str) {
        this.f12917a = (byte) 0;
        this.f12926j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLealtadProducto";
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
        kVar.s("Imagen", this.f12930n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f12924h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoLealtadAcumulada", d0.trim(d0.str(this.f12918b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LealtadImage", this.f12931o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LealtadImage_GXI", this.f12925i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("texto", this.f12926j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ProductoDesc", this.f12927k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Marca", this.f12928l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("msgLimiteLealtad", this.f12929m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTLealtadProducto(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLealtadProducto");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTLealtadProducto(u0 u0Var) {
        super(u0Var, "SdtSDTLealtadProducto");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imagen", this.f12930n, false, false);
        AddObjectProperty("Imagen_GXI", this.f12924h, false, false);
        AddObjectProperty("promoLealtadAcumulada", Short.valueOf(this.f12918b), false, false);
        AddObjectProperty("LealtadImage", this.f12931o, false, false);
        AddObjectProperty("LealtadImage_GXI", this.f12925i, false, false);
        AddObjectProperty("texto", this.f12926j, false, false);
        AddObjectProperty("ProductoDesc", this.f12927k, false, false);
        AddObjectProperty("Marca", this.f12928l, false, false);
        AddObjectProperty("msgLimiteLealtad", this.f12929m, false, false);
    }
}
