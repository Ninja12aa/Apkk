package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtListaSeleccion_sdtListaSeleccionItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f16054n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16055a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16056b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16057c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16058d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16059e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16060f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16061g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16062h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16063i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16064j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16065k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16066l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16067m;

    public SdtsdtListaSeleccion_sdtListaSeleccionItem() {
        this(new u0(SdtsdtListaSeleccion_sdtListaSeleccionItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador(dVar.k("Identificador"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion(dVar.k("Descripcion"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1(dVar.k("Auxiliar1"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(dVar.k("Auxiliar2"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar3(dVar.k("Auxiliar3"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar4(dVar.k("Auxiliar4"));
        setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar5(dVar.k("Auxiliar5"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16054n.get(str);
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1() {
        return this.f16063i;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2() {
        return this.f16064j;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar3() {
        return this.f16065k;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar4() {
        return this.f16066l;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar5() {
        return this.f16067m;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion() {
        return this.f16062h;
    }

    public String getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador() {
        return this.f16061g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16061g = "";
        this.f16055a = (byte) 1;
        this.f16062h = "";
        this.f16063i = "";
        this.f16064j = "";
        this.f16065k = "";
        this.f16066l = "";
        this.f16067m = "";
        this.f16058d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16060f = false;
        this.f16058d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16057c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16058d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16056b = (short) 0;
                this.f16059e = false;
                if (d0.strcmp2(jVar.h0(), "Identificador")) {
                    this.f16061g = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f16062h = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxiliar1")) {
                    this.f16063i = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxiliar2")) {
                    this.f16064j = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxiliar3")) {
                    this.f16065k = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxiliar4")) {
                    this.f16066l = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxiliar5")) {
                    this.f16067m = jVar.m0();
                    this.f16059e = true;
                    if (t02 > 0) {
                        this.f16056b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16059e) {
                    this.f16056b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16057c = (short) (this.f16057c + 1);
                if (this.f16056b == 0 || this.f16060f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16058d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16057c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Identificador", d0.trim(this.f16061g));
        dVar.b("Descripcion", d0.trim(this.f16062h));
        dVar.b("Auxiliar1", d0.trim(this.f16063i));
        dVar.b("Auxiliar2", d0.trim(this.f16064j));
        dVar.b("Auxiliar3", d0.trim(this.f16065k));
        dVar.b("Auxiliar4", d0.trim(this.f16066l));
        dVar.b("Auxiliar5", d0.trim(this.f16067m));
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1(String str) {
        this.f16055a = (byte) 0;
        this.f16063i = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(String str) {
        this.f16055a = (byte) 0;
        this.f16064j = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar3(String str) {
        this.f16055a = (byte) 0;
        this.f16065k = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar4(String str) {
        this.f16055a = (byte) 0;
        this.f16066l = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar5(String str) {
        this.f16055a = (byte) 0;
        this.f16067m = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion(String str) {
        this.f16055a = (byte) 0;
        this.f16062h = str;
    }

    public void setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador(String str) {
        this.f16055a = (byte) 0;
        this.f16061g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtListaSeleccion.sdtListaSeleccionItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Identificador", this.f16061g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Descripcion", this.f16062h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Auxiliar1", this.f16063i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Auxiliar2", this.f16064j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Auxiliar3", this.f16065k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Auxiliar4", this.f16066l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Auxiliar5", this.f16067m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtListaSeleccion_sdtListaSeleccionItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtListaSeleccion_sdtListaSeleccionItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtListaSeleccion_sdtListaSeleccionItem(u0 u0Var) {
        super(u0Var, "SdtsdtListaSeleccion_sdtListaSeleccionItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Identificador", this.f16061g, false, false);
        AddObjectProperty("Descripcion", this.f16062h, false, false);
        AddObjectProperty("Auxiliar1", this.f16063i, false, false);
        AddObjectProperty("Auxiliar2", this.f16064j, false, false);
        AddObjectProperty("Auxiliar3", this.f16065k, false, false);
        AddObjectProperty("Auxiliar4", this.f16066l, false, false);
        AddObjectProperty("Auxiliar5", this.f16067m, false, false);
    }
}
