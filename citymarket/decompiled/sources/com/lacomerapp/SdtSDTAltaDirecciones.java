package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTAltaDirecciones extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f12219y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12220a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12221b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12222c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12223d;

    /* renamed from: e, reason: collision with root package name */
    protected int f12224e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12225f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12226g;

    /* renamed from: h, reason: collision with root package name */
    protected long f12227h;

    /* renamed from: i, reason: collision with root package name */
    protected long f12228i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12229j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12230k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12231l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12232m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12233n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12234o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12235p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12236q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12237r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12238s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12239t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12240u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12241v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12242w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12243x;

    public SdtSDTAltaDirecciones() {
        this(new u0(SdtSDTAltaDirecciones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12219y.get(str);
    }

    public String getgxTv_SdtSDTAltaDirecciones_Calle() {
        return this.f12232m;
    }

    public long getgxTv_SdtSDTAltaDirecciones_Clieid() {
        return this.f12225f;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Codpos() {
        return this.f12243x;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Colonia() {
        return this.f12235p;
    }

    public long getgxTv_SdtSDTAltaDirecciones_Dirid() {
        return this.f12227h;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Imagen() {
        return this.f12240u;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Intrucciones() {
        return this.f12241v;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Latitud() {
        return this.f12236q;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Longitud() {
        return this.f12237r;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Nombredireccion() {
        return this.f12238s;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Numext() {
        return this.f12233n;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Numint() {
        return this.f12234o;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Principal() {
        return this.f12242w;
    }

    public String getgxTv_SdtSDTAltaDirecciones_Recibe() {
        return this.f12239t;
    }

    public int getgxTv_SdtSDTAltaDirecciones_Succid() {
        return this.f12224e;
    }

    public long getgxTv_SdtSDTAltaDirecciones_Succidvirtual() {
        return this.f12226g;
    }

    public long getgxTv_SdtSDTAltaDirecciones_Tipdir() {
        return this.f12228i;
    }

    public short getgxTv_SdtSDTAltaDirecciones_Tipoaccion() {
        return this.f12221b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12231l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12220a = (byte) 1;
        this.f12232m = "";
        this.f12233n = "";
        this.f12234o = "";
        this.f12235p = "";
        this.f12236q = "";
        this.f12237r = "";
        this.f12238s = "";
        this.f12239t = "";
        this.f12240u = "";
        this.f12241v = "";
        this.f12242w = "";
        this.f12243x = "";
        this.f12229j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12231l = false;
        this.f12229j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12223d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12229j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12222c = (short) 0;
                this.f12230k = false;
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f12225f = getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoAccion")) {
                    this.f12221b = (short) getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "calle")) {
                    this.f12232m = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numExt")) {
                    this.f12233n = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numInt")) {
                    this.f12234o = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "colonia")) {
                    this.f12235p = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "latitud")) {
                    this.f12236q = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "longitud")) {
                    this.f12237r = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombreDireccion")) {
                    this.f12238s = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "recibe")) {
                    this.f12239t = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imagen")) {
                    this.f12240u = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "intrucciones")) {
                    this.f12241v = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "principal")) {
                    this.f12242w = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codPos")) {
                    this.f12243x = jVar.m0();
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f12224e = (int) getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f12226g = getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dirId")) {
                    this.f12227h = getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipDir")) {
                    this.f12228i = getnumericvalue(jVar.m0());
                    this.f12230k = true;
                    if (t02 > 0) {
                        this.f12222c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12230k) {
                    this.f12222c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12223d = (short) (this.f12223d + 1);
                if (this.f12222c == 0 || this.f12231l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12229j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12223d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Calle(String str) {
        this.f12220a = (byte) 0;
        this.f12232m = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Clieid(long j10) {
        this.f12220a = (byte) 0;
        this.f12225f = j10;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Codpos(String str) {
        this.f12220a = (byte) 0;
        this.f12243x = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Colonia(String str) {
        this.f12220a = (byte) 0;
        this.f12235p = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Dirid(long j10) {
        this.f12220a = (byte) 0;
        this.f12227h = j10;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Imagen(String str) {
        this.f12220a = (byte) 0;
        this.f12240u = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Intrucciones(String str) {
        this.f12220a = (byte) 0;
        this.f12241v = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Latitud(String str) {
        this.f12220a = (byte) 0;
        this.f12236q = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Longitud(String str) {
        this.f12220a = (byte) 0;
        this.f12237r = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Nombredireccion(String str) {
        this.f12220a = (byte) 0;
        this.f12238s = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Numext(String str) {
        this.f12220a = (byte) 0;
        this.f12233n = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Numint(String str) {
        this.f12220a = (byte) 0;
        this.f12234o = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Principal(String str) {
        this.f12220a = (byte) 0;
        this.f12242w = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Recibe(String str) {
        this.f12220a = (byte) 0;
        this.f12239t = str;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Succid(int i10) {
        this.f12220a = (byte) 0;
        this.f12224e = i10;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Succidvirtual(long j10) {
        this.f12220a = (byte) 0;
        this.f12226g = j10;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Tipdir(long j10) {
        this.f12220a = (byte) 0;
        this.f12228i = j10;
    }

    public void setgxTv_SdtSDTAltaDirecciones_Tipoaccion(short s10) {
        this.f12220a = (byte) 0;
        this.f12221b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTAltaDirecciones";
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
        kVar.s("clieId", d0.trim(d0.str(this.f12225f, 12, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoAccion", d0.trim(d0.str(this.f12221b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("calle", this.f12232m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numExt", this.f12233n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numInt", this.f12234o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("colonia", this.f12235p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("latitud", this.f12236q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("longitud", this.f12237r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombreDireccion", this.f12238s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("recibe", this.f12239t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imagen", this.f12240u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("intrucciones", this.f12241v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("principal", this.f12242w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codPos", this.f12243x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f12224e, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f12226g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dirId", d0.trim(d0.str(this.f12227h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipDir", d0.trim(d0.str(this.f12228i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTAltaDirecciones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTAltaDirecciones");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTAltaDirecciones(u0 u0Var) {
        super(u0Var, "SdtSDTAltaDirecciones");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieId", Long.valueOf(this.f12225f), false, false);
        AddObjectProperty("tipoAccion", Short.valueOf(this.f12221b), false, false);
        AddObjectProperty("calle", this.f12232m, false, false);
        AddObjectProperty("numExt", this.f12233n, false, false);
        AddObjectProperty("numInt", this.f12234o, false, false);
        AddObjectProperty("colonia", this.f12235p, false, false);
        AddObjectProperty("latitud", this.f12236q, false, false);
        AddObjectProperty("longitud", this.f12237r, false, false);
        AddObjectProperty("nombreDireccion", this.f12238s, false, false);
        AddObjectProperty("recibe", this.f12239t, false, false);
        AddObjectProperty("imagen", this.f12240u, false, false);
        AddObjectProperty("intrucciones", this.f12241v, false, false);
        AddObjectProperty("principal", this.f12242w, false, false);
        AddObjectProperty("codPos", this.f12243x, false, false);
        AddObjectProperty("succId", Integer.valueOf(this.f12224e), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f12226g), false, false);
        AddObjectProperty("dirId", Long.valueOf(this.f12227h), false, false);
        AddObjectProperty("tipDir", Long.valueOf(this.f12228i), false, false);
    }
}
