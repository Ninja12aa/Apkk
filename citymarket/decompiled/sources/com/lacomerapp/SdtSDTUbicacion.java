package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTUbicacion extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f14187w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14188a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14189b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14190c;

    /* renamed from: d, reason: collision with root package name */
    protected long f14191d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14192e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14193f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14194g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14195h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14196i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14197j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14198k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14199l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14200m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14201n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14202o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14203p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14204q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14205r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14206s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14207t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14208u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14209v;

    public SdtSDTUbicacion() {
        this(new u0(SdtSDTUbicacion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14187w.get(str);
    }

    public String getgxTv_SdtSDTUbicacion_Calle() {
        return this.f14202o;
    }

    public String getgxTv_SdtSDTUbicacion_Colonia() {
        return this.f14203p;
    }

    public String getgxTv_SdtSDTUbicacion_Cp() {
        return this.f14204q;
    }

    public long getgxTv_SdtSDTUbicacion_Dircid() {
        return this.f14191d;
    }

    public String getgxTv_SdtSDTUbicacion_Dircomp() {
        return this.f14207t;
    }

    public String getgxTv_SdtSDTUbicacion_Estado() {
        return this.f14205r;
    }

    public String getgxTv_SdtSDTUbicacion_Geolocation() {
        return this.f14194g;
    }

    public String getgxTv_SdtSDTUbicacion_Latitud() {
        return this.f14199l;
    }

    public String getgxTv_SdtSDTUbicacion_Longitud() {
        return this.f14200m;
    }

    public String getgxTv_SdtSDTUbicacion_Municipio() {
        return this.f14206s;
    }

    public String getgxTv_SdtSDTUbicacion_Nombredir() {
        return this.f14198k;
    }

    public String getgxTv_SdtSDTUbicacion_Numext() {
        return this.f14209v;
    }

    public String getgxTv_SdtSDTUbicacion_Numint() {
        return this.f14208u;
    }

    public String getgxTv_SdtSDTUbicacion_Succdes() {
        return this.f14201n;
    }

    public long getgxTv_SdtSDTUbicacion_Succid() {
        return this.f14192e;
    }

    public long getgxTv_SdtSDTUbicacion_Zonaid() {
        return this.f14193f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14197j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14188a = (byte) 1;
        this.f14198k = "";
        this.f14199l = "";
        this.f14200m = "";
        this.f14201n = "";
        this.f14202o = "";
        this.f14203p = "";
        this.f14204q = "";
        this.f14205r = "";
        this.f14206s = "";
        this.f14207t = "";
        this.f14194g = "";
        this.f14208u = "";
        this.f14209v = "";
        this.f14195h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14197j = false;
        this.f14195h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14190c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14195h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14189b = (short) 0;
                this.f14196i = false;
                if (d0.strcmp2(jVar.h0(), "dircId")) {
                    this.f14191d = getnumericvalue(jVar.m0());
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombreDir")) {
                    this.f14198k = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Latitud")) {
                    this.f14199l = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Longitud")) {
                    this.f14200m = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14192e = getnumericvalue(jVar.m0());
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f14201n = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Calle")) {
                    this.f14202o = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Colonia")) {
                    this.f14203p = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CP")) {
                    this.f14204q = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Estado")) {
                    this.f14205r = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Municipio")) {
                    this.f14206s = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaId")) {
                    this.f14193f = getnumericvalue(jVar.m0());
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DirComp")) {
                    this.f14207t = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Geolocation")) {
                    this.f14194g = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NumInt")) {
                    this.f14208u = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NumExt")) {
                    this.f14209v = jVar.m0();
                    this.f14196i = true;
                    if (t02 > 0) {
                        this.f14189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14196i) {
                    this.f14189b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14190c = (short) (this.f14190c + 1);
                if (this.f14189b == 0 || this.f14197j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14195h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14190c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("dircId", d0.trim(d0.str(this.f14191d, 10, 0)));
        dVar.b("nombreDir", d0.trim(this.f14198k));
        dVar.b("Latitud", d0.trim(this.f14199l));
        dVar.b("Longitud", d0.trim(this.f14200m));
        dVar.b("succId", d0.trim(d0.str(this.f14192e, 10, 0)));
        dVar.b("succDes", d0.trim(this.f14201n));
        dVar.b("Calle", d0.trim(this.f14202o));
        dVar.b("Colonia", d0.trim(this.f14203p));
        dVar.b("CP", d0.trim(this.f14204q));
        dVar.b("Estado", d0.trim(this.f14205r));
        dVar.b("Municipio", d0.trim(this.f14206s));
        dVar.b("zonaId", d0.trim(d0.str(this.f14193f, 10, 0)));
        dVar.b("DirComp", d0.trim(this.f14207t));
        dVar.b("Geolocation", d0.trim(this.f14194g));
        dVar.b("NumInt", d0.trim(this.f14208u));
        dVar.b("NumExt", d0.trim(this.f14209v));
    }

    public void setgxTv_SdtSDTUbicacion_Calle(String str) {
        this.f14188a = (byte) 0;
        this.f14202o = str;
    }

    public void setgxTv_SdtSDTUbicacion_Colonia(String str) {
        this.f14188a = (byte) 0;
        this.f14203p = str;
    }

    public void setgxTv_SdtSDTUbicacion_Cp(String str) {
        this.f14188a = (byte) 0;
        this.f14204q = str;
    }

    public void setgxTv_SdtSDTUbicacion_Dircid(long j10) {
        this.f14188a = (byte) 0;
        this.f14191d = j10;
    }

    public void setgxTv_SdtSDTUbicacion_Dircomp(String str) {
        this.f14188a = (byte) 0;
        this.f14207t = str;
    }

    public void setgxTv_SdtSDTUbicacion_Estado(String str) {
        this.f14188a = (byte) 0;
        this.f14205r = str;
    }

    public void setgxTv_SdtSDTUbicacion_Geolocation(String str) {
        this.f14188a = (byte) 0;
        this.f14194g = str;
    }

    public void setgxTv_SdtSDTUbicacion_Latitud(String str) {
        this.f14188a = (byte) 0;
        this.f14199l = str;
    }

    public void setgxTv_SdtSDTUbicacion_Longitud(String str) {
        this.f14188a = (byte) 0;
        this.f14200m = str;
    }

    public void setgxTv_SdtSDTUbicacion_Municipio(String str) {
        this.f14188a = (byte) 0;
        this.f14206s = str;
    }

    public void setgxTv_SdtSDTUbicacion_Nombredir(String str) {
        this.f14188a = (byte) 0;
        this.f14198k = str;
    }

    public void setgxTv_SdtSDTUbicacion_Numext(String str) {
        this.f14188a = (byte) 0;
        this.f14209v = str;
    }

    public void setgxTv_SdtSDTUbicacion_Numint(String str) {
        this.f14188a = (byte) 0;
        this.f14208u = str;
    }

    public void setgxTv_SdtSDTUbicacion_Succdes(String str) {
        this.f14188a = (byte) 0;
        this.f14201n = str;
    }

    public void setgxTv_SdtSDTUbicacion_Succid(long j10) {
        this.f14188a = (byte) 0;
        this.f14192e = j10;
    }

    public void setgxTv_SdtSDTUbicacion_Zonaid(long j10) {
        this.f14188a = (byte) 0;
        this.f14193f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTUbicacion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTUbicacion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTUbicacion";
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
        kVar.s("dircId", d0.trim(d0.str(this.f14191d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombreDir", this.f14198k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Latitud", this.f14199l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Longitud", this.f14200m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f14192e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", this.f14201n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Calle", this.f14202o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Colonia", this.f14203p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CP", this.f14204q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Estado", this.f14205r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Municipio", this.f14206s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaId", d0.trim(d0.str(this.f14193f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DirComp", this.f14207t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Geolocation", this.f14194g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NumInt", this.f14208u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NumExt", this.f14209v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTUbicacion(u0 u0Var) {
        super(u0Var, "SdtSDTUbicacion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("dircId", Long.valueOf(this.f14191d), false, false);
        AddObjectProperty("nombreDir", this.f14198k, false, false);
        AddObjectProperty("Latitud", this.f14199l, false, false);
        AddObjectProperty("Longitud", this.f14200m, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f14192e), false, false);
        AddObjectProperty("succDes", this.f14201n, false, false);
        AddObjectProperty("Calle", this.f14202o, false, false);
        AddObjectProperty("Colonia", this.f14203p, false, false);
        AddObjectProperty("CP", this.f14204q, false, false);
        AddObjectProperty("Estado", this.f14205r, false, false);
        AddObjectProperty("Municipio", this.f14206s, false, false);
        AddObjectProperty("zonaId", Long.valueOf(this.f14193f), false, false);
        AddObjectProperty("DirComp", this.f14207t, false, false);
        AddObjectProperty("Geolocation", this.f14194g, false, false);
        AddObjectProperty("NumInt", this.f14208u, false, false);
        AddObjectProperty("NumExt", this.f14209v, false, false);
    }
}
