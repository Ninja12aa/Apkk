package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestCanjeBBVA extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f13513p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13514a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13515b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13516c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13517d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13518e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13519f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13520g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13521h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13522i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13523j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13524k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13525l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13526m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13527n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13528o;

    public SdtSDTRequestCanjeBBVA() {
        this(new u0(SdtSDTRequestCanjeBBVA.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13513p.get(str);
    }

    public long getgxTv_SdtSDTRequestCanjeBBVA_Cliente() {
        return this.f13519f;
    }

    public String getgxTv_SdtSDTRequestCanjeBBVA_Devicesessionid() {
        return this.f13525l;
    }

    public String getgxTv_SdtSDTRequestCanjeBBVA_Monedero() {
        return this.f13527n;
    }

    public BigDecimal getgxTv_SdtSDTRequestCanjeBBVA_Montocanje() {
        return this.f13520g;
    }

    public BigDecimal getgxTv_SdtSDTRequestCanjeBBVA_Montopromocion() {
        return this.f13521h;
    }

    public String getgxTv_SdtSDTRequestCanjeBBVA_Nombre() {
        return this.f13528o;
    }

    public long getgxTv_SdtSDTRequestCanjeBBVA_Promocion() {
        return this.f13517d;
    }

    public long getgxTv_SdtSDTRequestCanjeBBVA_Sucursal() {
        return this.f13518e;
    }

    public String getgxTv_SdtSDTRequestCanjeBBVA_Tokenid() {
        return this.f13526m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13524k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13520g = bigDecimal;
        this.f13514a = (byte) 1;
        this.f13525l = "";
        this.f13526m = "";
        this.f13527n = "";
        this.f13528o = "";
        this.f13521h = bigDecimal;
        this.f13522i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13524k = false;
        this.f13522i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13516c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13522i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13515b = (short) 0;
                this.f13523j = false;
                if (d0.strcmp2(jVar.h0(), "montoCanje")) {
                    this.f13520g = h2.k.f(jVar.m0());
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "deviceSessionId")) {
                    this.f13525l = jVar.m0();
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tokenId")) {
                    this.f13526m = jVar.m0();
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promocion")) {
                    this.f13517d = getnumericvalue(jVar.m0());
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "monedero")) {
                    this.f13527n = jVar.m0();
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f13528o = jVar.m0();
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoPromocion")) {
                    this.f13521h = h2.k.f(jVar.m0());
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f13518e = getnumericvalue(jVar.m0());
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cliente")) {
                    this.f13519f = getnumericvalue(jVar.m0());
                    this.f13523j = true;
                    if (t02 > 0) {
                        this.f13515b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13523j) {
                    this.f13515b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13516c = (short) (this.f13516c + 1);
                if (this.f13515b == 0 || this.f13524k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13522i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13516c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Cliente(long j10) {
        this.f13514a = (byte) 0;
        this.f13519f = j10;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Devicesessionid(String str) {
        this.f13514a = (byte) 0;
        this.f13525l = str;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Monedero(String str) {
        this.f13514a = (byte) 0;
        this.f13527n = str;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Montocanje(BigDecimal bigDecimal) {
        this.f13514a = (byte) 0;
        this.f13520g = bigDecimal;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Montopromocion(BigDecimal bigDecimal) {
        this.f13514a = (byte) 0;
        this.f13521h = bigDecimal;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Nombre(String str) {
        this.f13514a = (byte) 0;
        this.f13528o = str;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Promocion(long j10) {
        this.f13514a = (byte) 0;
        this.f13517d = j10;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Sucursal(long j10) {
        this.f13514a = (byte) 0;
        this.f13518e = j10;
    }

    public void setgxTv_SdtSDTRequestCanjeBBVA_Tokenid(String str) {
        this.f13514a = (byte) 0;
        this.f13526m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestCanjeBBVA";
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
        kVar.s("montoCanje", d0.trim(d0.strNoRound(this.f13520g, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("deviceSessionId", this.f13525l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tokenId", this.f13526m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promocion", d0.trim(d0.str(this.f13517d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("monedero", this.f13527n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f13528o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoPromocion", d0.trim(d0.strNoRound(this.f13521h, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", d0.trim(d0.str(this.f13518e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cliente", d0.trim(d0.str(this.f13519f, 12, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestCanjeBBVA(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestCanjeBBVA");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestCanjeBBVA(u0 u0Var) {
        super(u0Var, "SdtSDTRequestCanjeBBVA");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("montoCanje", this.f13520g, false, false);
        AddObjectProperty("deviceSessionId", this.f13525l, false, false);
        AddObjectProperty("tokenId", this.f13526m, false, false);
        AddObjectProperty("promocion", Long.valueOf(this.f13517d), false, false);
        AddObjectProperty("monedero", this.f13527n, false, false);
        AddObjectProperty("nombre", this.f13528o, false, false);
        AddObjectProperty("montoPromocion", this.f13521h, false, false);
        AddObjectProperty("sucursal", Long.valueOf(this.f13518e), false, false);
        AddObjectProperty("cliente", Long.valueOf(this.f13519f), false, false);
    }
}
