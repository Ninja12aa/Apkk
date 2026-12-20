package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPatrocinadosCodigos_ItemPatrocinado extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f16131q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16132a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16133b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16134c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16135d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16136e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16137f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16138g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16139h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16140i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16141j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16142k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16143l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16144m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16145n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16146o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16147p;

    public SdtsdtPatrocinadosCodigos_ItemPatrocinado() {
        this(new u0(SdtsdtPatrocinadosCodigos_ItemPatrocinado.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono(dVar.k("Icono"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulo(dVar.k("Titulo"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulonaranja(dVar.k("TituloNaranja"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Tituloverde(dVar.k("TituloVerde"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulovino(dVar.k("TituloVino"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo(dVar.k("Codigo"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Texto(dVar.k("Texto"));
        setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar(dVar.k("IconoEliminar"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16131q.get(str);
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo() {
        return this.f16143l;
    }

    @k0
    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono() {
        return this.f16146o;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono_gxi() {
        return this.f16138g;
    }

    @k0
    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar() {
        return this.f16147p;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar_gxi() {
        return this.f16145n;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Texto() {
        return this.f16144m;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulo() {
        return this.f16139h;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulonaranja() {
        return this.f16140i;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Tituloverde() {
        return this.f16141j;
    }

    public String getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulovino() {
        return this.f16142k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16146o = "";
        this.f16132a = (byte) 1;
        this.f16138g = "";
        this.f16139h = "";
        this.f16140i = "";
        this.f16141j = "";
        this.f16142k = "";
        this.f16143l = "";
        this.f16144m = "";
        this.f16147p = "";
        this.f16145n = "";
        this.f16135d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16137f = false;
        this.f16135d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16134c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16135d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16133b = (short) 0;
                this.f16136e = false;
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f16146o = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono_GXI")) {
                    this.f16138g = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f16139h = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TituloNaranja")) {
                    this.f16140i = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TituloVerde")) {
                    this.f16141j = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TituloVino")) {
                    this.f16142k = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Codigo")) {
                    this.f16143l = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.f16144m = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEliminar")) {
                    this.f16147p = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEliminar_GXI")) {
                    this.f16145n = jVar.m0();
                    this.f16136e = true;
                    if (t02 > 0) {
                        this.f16133b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16136e) {
                    this.f16133b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16134c = (short) (this.f16134c + 1);
                if (this.f16133b == 0 || this.f16137f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16135d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16134c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f16146o;
        dVar.b("Icono", (str == null || str.length() != 0) ? d0.trim(this.f16146o) : h2.r.b(this.f16138g));
        dVar.b("Titulo", d0.trim(this.f16139h));
        dVar.b("TituloNaranja", d0.trim(this.f16140i));
        dVar.b("TituloVerde", d0.trim(this.f16141j));
        dVar.b("TituloVino", d0.trim(this.f16142k));
        dVar.b("Codigo", d0.trim(this.f16143l));
        dVar.b("Texto", d0.trim(this.f16144m));
        String str2 = this.f16147p;
        dVar.b("IconoEliminar", (str2 == null || str2.length() != 0) ? d0.trim(this.f16147p) : h2.r.b(this.f16145n));
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo(String str) {
        this.f16132a = (byte) 0;
        this.f16143l = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono(String str) {
        this.f16132a = (byte) 0;
        this.f16146o = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono_gxi(String str) {
        this.f16132a = (byte) 0;
        this.f16138g = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar(String str) {
        this.f16132a = (byte) 0;
        this.f16147p = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar_gxi(String str) {
        this.f16132a = (byte) 0;
        this.f16145n = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Texto(String str) {
        this.f16132a = (byte) 0;
        this.f16144m = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulo(String str) {
        this.f16132a = (byte) 0;
        this.f16139h = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulonaranja(String str) {
        this.f16132a = (byte) 0;
        this.f16140i = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Tituloverde(String str) {
        this.f16132a = (byte) 0;
        this.f16141j = str;
    }

    public void setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulovino(String str) {
        this.f16132a = (byte) 0;
        this.f16142k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPatrocinadosCodigos.ItemPatrocinado";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Icono", this.f16146o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Icono_GXI", this.f16138g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Titulo", this.f16139h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TituloNaranja", this.f16140i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TituloVerde", this.f16141j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TituloVino", this.f16142k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Codigo", this.f16143l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Texto", this.f16144m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEliminar", this.f16147p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEliminar_GXI", this.f16145n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPatrocinadosCodigos_ItemPatrocinado(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPatrocinadosCodigos_ItemPatrocinado");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPatrocinadosCodigos_ItemPatrocinado(u0 u0Var) {
        super(u0Var, "SdtsdtPatrocinadosCodigos_ItemPatrocinado");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Icono", this.f16146o, false, false);
        AddObjectProperty("Icono_GXI", this.f16138g, false, false);
        AddObjectProperty("Titulo", this.f16139h, false, false);
        AddObjectProperty("TituloNaranja", this.f16140i, false, false);
        AddObjectProperty("TituloVerde", this.f16141j, false, false);
        AddObjectProperty("TituloVino", this.f16142k, false, false);
        AddObjectProperty("Codigo", this.f16143l, false, false);
        AddObjectProperty("Texto", this.f16144m, false, false);
        AddObjectProperty("IconoEliminar", this.f16147p, false, false);
        AddObjectProperty("IconoEliminar_GXI", this.f16145n, false, false);
    }
}
