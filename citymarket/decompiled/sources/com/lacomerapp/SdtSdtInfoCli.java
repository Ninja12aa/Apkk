package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtInfoCli extends com.genexus.xml.c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f15157t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15158a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15159b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15160c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15161d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15162e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15163f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15164g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15165h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15166i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15167j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15168k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15169l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15170m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15171n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15172o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15173p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15174q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15175r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15176s;

    public SdtSdtInfoCli() {
        this(new u0(SdtSdtInfoCli.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15157t.get(str);
    }

    public String getgxTv_SdtSdtInfoCli_Apmaterno() {
        return this.f15170m;
    }

    public String getgxTv_SdtSdtInfoCli_Appaterno() {
        return this.f15169l;
    }

    public long getgxTv_SdtSdtInfoCli_Celular() {
        return this.f15162e;
    }

    public BigDecimal getgxTv_SdtSdtInfoCli_Clieid() {
        return this.f15163f;
    }

    public String getgxTv_SdtSdtInfoCli_Email() {
        return this.f15167j;
    }

    public String getgxTv_SdtSdtInfoCli_Inapam() {
        return this.f15174q;
    }

    public String getgxTv_SdtSdtInfoCli_Ladatel() {
        return this.f15172o;
    }

    public String getgxTv_SdtSdtInfoCli_Nleal() {
        return this.f15176s;
    }

    public String getgxTv_SdtSdtInfoCli_Nombre() {
        return this.f15168k;
    }

    public long getgxTv_SdtSdtInfoCli_Sexo() {
        return this.f15161d;
    }

    public String getgxTv_SdtSdtInfoCli_Telcas() {
        return this.f15173p;
    }

    public String getgxTv_SdtSdtInfoCli_Telext() {
        return this.f15171n;
    }

    public String getgxTv_SdtSdtInfoCli_Telofic() {
        return this.f15175r;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15166i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15163f = h2.k.f28513a;
        this.f15158a = (byte) 1;
        this.f15167j = "";
        this.f15168k = "";
        this.f15169l = "";
        this.f15170m = "";
        this.f15171n = "";
        this.f15172o = "";
        this.f15173p = "";
        this.f15174q = "";
        this.f15175r = "";
        this.f15176s = "";
        this.f15164g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15166i = false;
        this.f15164g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15160c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15164g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15159b = (short) 0;
                this.f15165h = false;
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f15163f = h2.k.f(jVar.m0());
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EMail")) {
                    this.f15167j = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f15168k = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apPaterno")) {
                    this.f15169l = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apMaterno")) {
                    this.f15170m = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f15161d = getnumericvalue(jVar.m0());
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telExt")) {
                    this.f15171n = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ladaTel")) {
                    this.f15172o = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telCas")) {
                    this.f15173p = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "celular")) {
                    this.f15162e = getnumericvalue(jVar.m0());
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "inapam")) {
                    this.f15174q = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telOfic")) {
                    this.f15175r = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NLeal")) {
                    this.f15176s = jVar.m0();
                    this.f15165h = true;
                    if (t02 > 0) {
                        this.f15159b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15165h) {
                    this.f15159b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15160c = (short) (this.f15160c + 1);
                if (this.f15159b == 0 || this.f15166i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15164g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15160c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSdtInfoCli_Apmaterno(String str) {
        this.f15158a = (byte) 0;
        this.f15170m = str;
    }

    public void setgxTv_SdtSdtInfoCli_Appaterno(String str) {
        this.f15158a = (byte) 0;
        this.f15169l = str;
    }

    public void setgxTv_SdtSdtInfoCli_Celular(long j10) {
        this.f15158a = (byte) 0;
        this.f15162e = j10;
    }

    public void setgxTv_SdtSdtInfoCli_Clieid(BigDecimal bigDecimal) {
        this.f15158a = (byte) 0;
        this.f15163f = bigDecimal;
    }

    public void setgxTv_SdtSdtInfoCli_Email(String str) {
        this.f15158a = (byte) 0;
        this.f15167j = str;
    }

    public void setgxTv_SdtSdtInfoCli_Inapam(String str) {
        this.f15158a = (byte) 0;
        this.f15174q = str;
    }

    public void setgxTv_SdtSdtInfoCli_Ladatel(String str) {
        this.f15158a = (byte) 0;
        this.f15172o = str;
    }

    public void setgxTv_SdtSdtInfoCli_Nleal(String str) {
        this.f15158a = (byte) 0;
        this.f15176s = str;
    }

    public void setgxTv_SdtSdtInfoCli_Nombre(String str) {
        this.f15158a = (byte) 0;
        this.f15168k = str;
    }

    public void setgxTv_SdtSdtInfoCli_Sexo(long j10) {
        this.f15158a = (byte) 0;
        this.f15161d = j10;
    }

    public void setgxTv_SdtSdtInfoCli_Telcas(String str) {
        this.f15158a = (byte) 0;
        this.f15173p = str;
    }

    public void setgxTv_SdtSdtInfoCli_Telext(String str) {
        this.f15158a = (byte) 0;
        this.f15171n = str;
    }

    public void setgxTv_SdtSdtInfoCli_Telofic(String str) {
        this.f15158a = (byte) 0;
        this.f15175r = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtInfoCli";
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
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f15163f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EMail", this.f15167j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f15168k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apPaterno", this.f15169l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apMaterno", this.f15170m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", d0.trim(d0.str(this.f15161d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telExt", this.f15171n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ladaTel", this.f15172o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telCas", this.f15173p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("celular", d0.trim(d0.str(this.f15162e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("inapam", this.f15174q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telOfic", this.f15175r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NLeal", this.f15176s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtInfoCli(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtInfoCli");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtInfoCli(u0 u0Var) {
        super(u0Var, "SdtSdtInfoCli");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieId", this.f15163f, false, false);
        AddObjectProperty("EMail", this.f15167j, false, false);
        AddObjectProperty("nombre", this.f15168k, false, false);
        AddObjectProperty("apPaterno", this.f15169l, false, false);
        AddObjectProperty("apMaterno", this.f15170m, false, false);
        AddObjectProperty("sexo", Long.valueOf(this.f15161d), false, false);
        AddObjectProperty("telExt", this.f15171n, false, false);
        AddObjectProperty("ladaTel", this.f15172o, false, false);
        AddObjectProperty("telCas", this.f15173p, false, false);
        AddObjectProperty("celular", Long.valueOf(this.f15162e), false, false);
        AddObjectProperty("inapam", this.f15174q, false, false);
        AddObjectProperty("telOfic", this.f15175r, false, false);
        AddObjectProperty("NLeal", this.f15176s, false, false);
    }
}
