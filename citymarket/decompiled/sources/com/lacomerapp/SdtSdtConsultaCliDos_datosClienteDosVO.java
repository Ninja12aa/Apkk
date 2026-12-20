package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaCliDos_datosClienteDosVO extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f15080x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15081a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15082b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15083c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15084d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15085e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15086f;

    /* renamed from: g, reason: collision with root package name */
    protected long f15087g;

    /* renamed from: h, reason: collision with root package name */
    protected long f15088h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15089i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15090j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15091k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15092l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15093m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15094n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15095o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15096p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15097q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15098r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15099s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15100t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15101u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15102v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15103w;

    public SdtSdtConsultaCliDos_datosClienteDosVO() {
        this(new u0(SdtSdtConsultaCliDos_datosClienteDosVO.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telext(dVar.k("telExt"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email(dVar.k("EMail"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Appaterno(dVar.k("apPaterno"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Sexo(d0.lval(dVar.k("sexo")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Apmaterno(dVar.k("apMaterno"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Password(dVar.k("password"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Ladatel(dVar.k("ladaTel"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telcas(dVar.k("telCas"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo(d0.lval(dVar.k("infoPromo")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nombre(dVar.k("nombre"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nleal(dVar.k("NLeal"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infoart(d0.lval(dVar.k("infoArt")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Clieid(d0.lval(dVar.k("clieId")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Celular(d0.lval(dVar.k("celular")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telofic(dVar.k("telOfic"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Inapam(dVar.k("inapam"));
        setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Numerobonificacion(dVar.k("numeroBonificacion"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15080x.get(str);
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Apmaterno() {
        return this.f15095o;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Appaterno() {
        return this.f15094n;
    }

    public long getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Celular() {
        return this.f15088h;
    }

    public long getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Clieid() {
        return this.f15087g;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email() {
        return this.f15093m;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Inapam() {
        return this.f15102v;
    }

    public long getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infoart() {
        return this.f15086f;
    }

    public long getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo() {
        return this.f15085e;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Ladatel() {
        return this.f15097q;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nleal() {
        return this.f15100t;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nombre() {
        return this.f15099s;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Numerobonificacion() {
        return this.f15103w;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Password() {
        return this.f15096p;
    }

    public long getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Sexo() {
        return this.f15084d;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telcas() {
        return this.f15098r;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telext() {
        return this.f15092l;
    }

    public String getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telofic() {
        return this.f15101u;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15091k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15092l = "";
        this.f15081a = (byte) 1;
        this.f15093m = "";
        this.f15094n = "";
        this.f15095o = "";
        this.f15096p = "";
        this.f15097q = "";
        this.f15098r = "";
        this.f15099s = "";
        this.f15100t = "";
        this.f15101u = "";
        this.f15102v = "";
        this.f15103w = "";
        this.f15089i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15091k = false;
        this.f15089i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15083c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15089i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15082b = (short) 0;
                this.f15090j = false;
                if (d0.strcmp2(jVar.h0(), "telExt")) {
                    this.f15092l = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EMail")) {
                    this.f15093m = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apPaterno")) {
                    this.f15094n = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f15084d = getnumericvalue(jVar.m0());
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apMaterno")) {
                    this.f15095o = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "password")) {
                    this.f15096p = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ladaTel")) {
                    this.f15097q = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telCas")) {
                    this.f15098r = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "infoPromo")) {
                    this.f15085e = getnumericvalue(jVar.m0());
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f15099s = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NLeal")) {
                    this.f15100t = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "infoArt")) {
                    this.f15086f = getnumericvalue(jVar.m0());
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f15087g = getnumericvalue(jVar.m0());
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "celular")) {
                    this.f15088h = getnumericvalue(jVar.m0());
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telOfic")) {
                    this.f15101u = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "inapam")) {
                    this.f15102v = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numeroBonificacion")) {
                    this.f15103w = jVar.m0();
                    this.f15090j = true;
                    if (t02 > 0) {
                        this.f15082b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15090j) {
                    this.f15082b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15083c = (short) (this.f15083c + 1);
                if (this.f15082b == 0 || this.f15091k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15089i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15083c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("telExt", d0.trim(this.f15092l));
        dVar.b("EMail", d0.trim(this.f15093m));
        dVar.b("apPaterno", d0.trim(this.f15094n));
        dVar.b("sexo", d0.trim(d0.str(this.f15084d, 10, 0)));
        dVar.b("apMaterno", d0.trim(this.f15095o));
        dVar.b("password", d0.trim(this.f15096p));
        dVar.b("ladaTel", d0.trim(this.f15097q));
        dVar.b("telCas", d0.trim(this.f15098r));
        dVar.b("infoPromo", d0.trim(d0.str(this.f15085e, 10, 0)));
        dVar.b("nombre", d0.trim(this.f15099s));
        dVar.b("NLeal", d0.trim(this.f15100t));
        dVar.b("infoArt", d0.trim(d0.str(this.f15086f, 10, 0)));
        dVar.b("clieId", d0.trim(d0.str(this.f15087g, 10, 0)));
        dVar.b("celular", d0.trim(d0.str(this.f15088h, 10, 0)));
        dVar.b("telOfic", d0.trim(this.f15101u));
        dVar.b("inapam", d0.trim(this.f15102v));
        dVar.b("numeroBonificacion", d0.trim(this.f15103w));
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Apmaterno(String str) {
        this.f15081a = (byte) 0;
        this.f15095o = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Appaterno(String str) {
        this.f15081a = (byte) 0;
        this.f15094n = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Celular(long j10) {
        this.f15081a = (byte) 0;
        this.f15088h = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Clieid(long j10) {
        this.f15081a = (byte) 0;
        this.f15087g = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email(String str) {
        this.f15081a = (byte) 0;
        this.f15093m = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Inapam(String str) {
        this.f15081a = (byte) 0;
        this.f15102v = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infoart(long j10) {
        this.f15081a = (byte) 0;
        this.f15086f = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo(long j10) {
        this.f15081a = (byte) 0;
        this.f15085e = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Ladatel(String str) {
        this.f15081a = (byte) 0;
        this.f15097q = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nleal(String str) {
        this.f15081a = (byte) 0;
        this.f15100t = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nombre(String str) {
        this.f15081a = (byte) 0;
        this.f15099s = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Numerobonificacion(String str) {
        this.f15081a = (byte) 0;
        this.f15103w = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Password(String str) {
        this.f15081a = (byte) 0;
        this.f15096p = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Sexo(long j10) {
        this.f15081a = (byte) 0;
        this.f15084d = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telcas(String str) {
        this.f15081a = (byte) 0;
        this.f15098r = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telext(String str) {
        this.f15081a = (byte) 0;
        this.f15092l = str;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telofic(String str) {
        this.f15081a = (byte) 0;
        this.f15101u = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSdtConsultaCliDos_datosClienteDosVO(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaCliDos_datosClienteDosVO");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaCliDos.datosClienteDosVO";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("telExt", this.f15092l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EMail", this.f15093m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apPaterno", this.f15094n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", d0.trim(d0.str(this.f15084d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apMaterno", this.f15095o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("password", this.f15096p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ladaTel", this.f15097q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telCas", this.f15098r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("infoPromo", d0.trim(d0.str(this.f15085e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f15099s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NLeal", this.f15100t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("infoArt", d0.trim(d0.str(this.f15086f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f15087g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("celular", d0.trim(d0.str(this.f15088h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telOfic", this.f15101u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("inapam", this.f15102v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numeroBonificacion", this.f15103w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtConsultaCliDos_datosClienteDosVO(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaCliDos_datosClienteDosVO");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("telExt", this.f15092l, false, false);
        AddObjectProperty("EMail", this.f15093m, false, false);
        AddObjectProperty("apPaterno", this.f15094n, false, false);
        AddObjectProperty("sexo", Long.valueOf(this.f15084d), false, false);
        AddObjectProperty("apMaterno", this.f15095o, false, false);
        AddObjectProperty("password", this.f15096p, false, false);
        AddObjectProperty("ladaTel", this.f15097q, false, false);
        AddObjectProperty("telCas", this.f15098r, false, false);
        AddObjectProperty("infoPromo", Long.valueOf(this.f15085e), false, false);
        AddObjectProperty("nombre", this.f15099s, false, false);
        AddObjectProperty("NLeal", this.f15100t, false, false);
        AddObjectProperty("infoArt", Long.valueOf(this.f15086f), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f15087g), false, false);
        AddObjectProperty("celular", Long.valueOf(this.f15088h), false, false);
        AddObjectProperty("telOfic", this.f15101u, false, false);
        AddObjectProperty("inapam", this.f15102v, false, false);
        AddObjectProperty("numeroBonificacion", this.f15103w, false, false);
    }
}
