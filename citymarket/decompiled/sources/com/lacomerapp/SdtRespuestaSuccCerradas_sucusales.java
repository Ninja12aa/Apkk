package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaSuccCerradas_sucusales extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f10678o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10679a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10680b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10681c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10682d;

    /* renamed from: e, reason: collision with root package name */
    protected long f10683e;

    /* renamed from: f, reason: collision with root package name */
    protected long f10684f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10685g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10686h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10687i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10688j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10689k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10690l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10691m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f10692n;

    public SdtRespuestaSuccCerradas_sucusales() {
        this(new u0(SdtRespuestaSuccCerradas_sucusales.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10678o.get(str);
    }

    public long getgxTv_SdtRespuestaSuccCerradas_sucusales_Idsucc() {
        return this.f10683e;
    }

    public long getgxTv_SdtRespuestaSuccCerradas_sucusales_Idsuccvirtual() {
        return this.f10684f;
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_Mensaje() {
        return this.f10690l;
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_Mensajeresaltado() {
        return this.f10689k;
    }

    public h2.p getgxTv_SdtRespuestaSuccCerradas_sucusales_Succalternasvo() {
        if (this.f10692n == null) {
            this.f10692n = new h2.p(SdtRespuestaSuccCerradas_sucusales_succAlternasVO.class, "RespuestaSuccCerradas.sucusales.succAlternasVO", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10680b = (byte) 0;
        this.f10679a = (byte) 0;
        return this.f10692n;
    }

    public boolean getgxTv_SdtRespuestaSuccCerradas_sucusales_Succalternasvo_IsNull() {
        return this.f10692n == null;
    }

    public byte getgxTv_SdtRespuestaSuccCerradas_sucusales_Succalternasvo_N() {
        return this.f10680b;
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_Succdesc() {
        return this.f10688j;
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_Succfmt() {
        return this.f10691m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10687i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10688j = "";
        this.f10679a = (byte) 1;
        this.f10689k = "";
        this.f10690l = "";
        this.f10680b = (byte) 1;
        this.f10691m = "";
        this.f10685g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10687i = false;
        this.f10685g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10682d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10685g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10681c = (short) 0;
                this.f10686h = false;
                if (d0.strcmp2(jVar.h0(), "succDesc")) {
                    this.f10688j = jVar.m0();
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSucc")) {
                    this.f10683e = getnumericvalue(jVar.m0());
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuccVirtual")) {
                    this.f10684f = getnumericvalue(jVar.m0());
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajeResaltado")) {
                    this.f10689k = jVar.m0();
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f10690l = jVar.m0();
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succAlternasVO")) {
                    if (this.f10692n == null) {
                        this.f10692n = new h2.p(SdtRespuestaSuccCerradas_sucusales_succAlternasVO.class, "RespuestaSuccCerradas.sucusales.succAlternasVO", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10692n.T(jVar, "succAlternasVO", "succAlternasVO");
                    }
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "succAlternasVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "succFmt")) {
                    this.f10691m = jVar.m0();
                    this.f10686h = true;
                    if (t02 > 0) {
                        this.f10681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10686h) {
                    this.f10681c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10682d = (short) (this.f10682d + 1);
                if (this.f10681c == 0 || this.f10687i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10685g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10682d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("succDesc", d0.trim(this.f10688j));
        dVar.b("idSucc", d0.trim(d0.str(this.f10683e, 10, 0)));
        dVar.b("idSuccVirtual", d0.trim(d0.str(this.f10684f, 10, 0)));
        dVar.b("mensajeResaltado", d0.trim(this.f10689k));
        dVar.b("mensaje", d0.trim(this.f10690l));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10692n != null) {
            for (int i10 = 0; i10 < this.f10692n.size(); i10++) {
                SdtRespuestaSuccCerradas_sucusales_succAlternasVO sdtRespuestaSuccCerradas_sucusales_succAlternasVO = (SdtRespuestaSuccCerradas_sucusales_succAlternasVO) this.f10692n.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "RespuestaSuccCerradas.sucusales.succAlternasVO", dVar, f10);
                sdtRespuestaSuccCerradas_sucusales_succAlternasVO.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("succAlternasVO", f10);
        dVar.b("succFmt", d0.trim(this.f10691m));
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Idsucc(long j10) {
        this.f10679a = (byte) 0;
        this.f10683e = j10;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Idsuccvirtual(long j10) {
        this.f10679a = (byte) 0;
        this.f10684f = j10;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Mensaje(String str) {
        this.f10679a = (byte) 0;
        this.f10690l = str;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Mensajeresaltado(String str) {
        this.f10679a = (byte) 0;
        this.f10689k = str;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Succalternasvo(h2.p pVar) {
        this.f10680b = (byte) 0;
        this.f10679a = (byte) 0;
        this.f10692n = pVar;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Succalternasvo_SetNull() {
        this.f10680b = (byte) 1;
        this.f10692n = null;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Succdesc(String str) {
        this.f10679a = (byte) 0;
        this.f10688j = str;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_Succfmt(String str) {
        this.f10679a = (byte) 0;
        this.f10691m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaSuccCerradas.sucusales";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("succDesc", this.f10688j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSucc", d0.trim(d0.str(this.f10683e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuccVirtual", d0.trim(d0.str(this.f10684f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajeResaltado", this.f10689k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f10690l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10692n != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10692n.f0(kVar, "succAlternasVO", str3, "succAlternasVO", str3);
        }
        kVar.s("succFmt", this.f10691m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaSuccCerradas_sucusales(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaSuccCerradas_sucusales");
        this.f10692n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaSuccCerradas_sucusales(u0 u0Var) {
        super(u0Var, "SdtRespuestaSuccCerradas_sucusales");
        this.f10692n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("succDesc", this.f10688j, false, false);
        AddObjectProperty("idSucc", Long.valueOf(this.f10683e), false, false);
        AddObjectProperty("idSuccVirtual", Long.valueOf(this.f10684f), false, false);
        AddObjectProperty("mensajeResaltado", this.f10689k, false, false);
        AddObjectProperty("mensaje", this.f10690l, false, false);
        h2.p pVar = this.f10692n;
        if (pVar != null) {
            AddObjectProperty("succAlternasVO", pVar, false, false);
        }
        AddObjectProperty("succFmt", this.f10691m, false, false);
    }
}
