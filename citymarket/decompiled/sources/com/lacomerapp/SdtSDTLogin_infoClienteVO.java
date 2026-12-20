package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLogin_infoClienteVO extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f13061m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13062a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13063b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13064c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13065d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13066e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13067f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13068g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13069h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13070i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13071j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13072k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13073l;

    public SdtSDTLogin_infoClienteVO() {
        this(new u0(SdtSDTLogin_infoClienteVO.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13061m.get(str);
    }

    public long getgxTv_SdtSDTLogin_infoClienteVO_Clieid() {
        return this.f13067f;
    }

    public String getgxTv_SdtSDTLogin_infoClienteVO_Clienom() {
        return this.f13073l;
    }

    public String getgxTv_SdtSDTLogin_infoClienteVO_Fecha() {
        return this.f13071j;
    }

    public String getgxTv_SdtSDTLogin_infoClienteVO_Succdes() {
        return this.f13072k;
    }

    public long getgxTv_SdtSDTLogin_infoClienteVO_Succid() {
        return this.f13065d;
    }

    public long getgxTv_SdtSDTLogin_infoClienteVO_Succidvirtual() {
        return this.f13066e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13070i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13071j = "";
        this.f13062a = (byte) 1;
        this.f13072k = "";
        this.f13073l = "";
        this.f13068g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13070i = false;
        this.f13068g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13064c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13068g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13063b = (short) 0;
                this.f13069h = false;
                if (d0.strcmp2(jVar.h0(), "fecha")) {
                    this.f13071j = jVar.m0();
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f13072k = jVar.m0();
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13065d = getnumericvalue(jVar.m0());
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f13066e = getnumericvalue(jVar.m0());
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieNom")) {
                    this.f13073l = jVar.m0();
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f13067f = getnumericvalue(jVar.m0());
                    this.f13069h = true;
                    if (t02 > 0) {
                        this.f13063b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13069h) {
                    this.f13063b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13064c = (short) (this.f13064c + 1);
                if (this.f13063b == 0 || this.f13070i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13068g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13064c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Clieid(long j10) {
        this.f13062a = (byte) 0;
        this.f13067f = j10;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Clienom(String str) {
        this.f13062a = (byte) 0;
        this.f13073l = str;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Fecha(String str) {
        this.f13062a = (byte) 0;
        this.f13071j = str;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Succdes(String str) {
        this.f13062a = (byte) 0;
        this.f13072k = str;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Succid(long j10) {
        this.f13062a = (byte) 0;
        this.f13065d = j10;
    }

    public void setgxTv_SdtSDTLogin_infoClienteVO_Succidvirtual(long j10) {
        this.f13062a = (byte) 0;
        this.f13066e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTLogin_infoClienteVO(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLogin_infoClienteVO");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLogin.infoClienteVO";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("fecha", this.f13071j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", this.f13072k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f13065d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f13066e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieNom", this.f13073l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f13067f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTLogin_infoClienteVO(u0 u0Var) {
        super(u0Var, "SdtSDTLogin_infoClienteVO");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("fecha", this.f13071j, false, false);
        AddObjectProperty("succDes", this.f13072k, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f13065d), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f13066e), false, false);
        AddObjectProperty("clieNom", this.f13073l, false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f13067f), false, false);
    }
}
