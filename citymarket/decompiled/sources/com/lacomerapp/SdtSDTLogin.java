package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLogin extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f13042s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13043a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13044b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13045c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13046d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13047e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13048f;

    /* renamed from: g, reason: collision with root package name */
    protected long f13049g;

    /* renamed from: h, reason: collision with root package name */
    protected long f13050h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f13051i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f13052j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13053k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f13054l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f13055m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13056n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13057o;

    /* renamed from: p, reason: collision with root package name */
    protected h2.p f13058p;

    /* renamed from: q, reason: collision with root package name */
    protected h2.p f13059q;

    /* renamed from: r, reason: collision with root package name */
    protected SdtSDTLogin_infoClienteVO f13060r;

    public SdtSDTLogin() {
        this(new u0(SdtSDTLogin.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13042s.get(str);
    }

    public long getgxTv_SdtSDTLogin_Duraciontoken() {
        return this.f13049g;
    }

    public BigDecimal getgxTv_SdtSDTLogin_Estatus() {
        return this.f13051i;
    }

    public SdtSDTLogin_infoClienteVO getgxTv_SdtSDTLogin_Infoclientevo() {
        if (this.f13060r == null) {
            this.f13060r = new SdtSDTLogin_infoClienteVO(this.remoteHandle, this.context);
        }
        this.f13043a = (byte) 0;
        this.f13044b = (byte) 0;
        return this.f13060r;
    }

    public boolean getgxTv_SdtSDTLogin_Infoclientevo_IsNull() {
        return this.f13060r == null;
    }

    public byte getgxTv_SdtSDTLogin_Infoclientevo_N() {
        return this.f13043a;
    }

    public h2.p getgxTv_SdtSDTLogin_Listainfodireccionvo() {
        if (this.f13058p == null) {
            this.f13058p = new h2.p(SdtSDTLogin_listaInfoDireccionVOItem.class, "SDTLogin.listaInfoDireccionVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13045c = (byte) 0;
        this.f13044b = (byte) 0;
        return this.f13058p;
    }

    public boolean getgxTv_SdtSDTLogin_Listainfodireccionvo_IsNull() {
        return this.f13058p == null;
    }

    public byte getgxTv_SdtSDTLogin_Listainfodireccionvo_N() {
        return this.f13045c;
    }

    public h2.p getgxTv_SdtSDTLogin_Listainfosucursalvo() {
        if (this.f13059q == null) {
            this.f13059q = new h2.p(SdtSDTLogin_listaInfoSucursalVOItem.class, "SDTLogin.listaInfoSucursalVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13046d = (byte) 0;
        this.f13044b = (byte) 0;
        return this.f13059q;
    }

    public boolean getgxTv_SdtSDTLogin_Listainfosucursalvo_IsNull() {
        return this.f13059q == null;
    }

    public byte getgxTv_SdtSDTLogin_Listainfosucursalvo_N() {
        return this.f13046d;
    }

    public String getgxTv_SdtSDTLogin_Mensaje() {
        return this.f13056n;
    }

    public BigDecimal getgxTv_SdtSDTLogin_Stsconfirma() {
        return this.f13052j;
    }

    public String getgxTv_SdtSDTLogin_Stsmsgconfirma() {
        return this.f13057o;
    }

    public long getgxTv_SdtSDTLogin_Validatokenlogin() {
        return this.f13050h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13055m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13043a = (byte) 1;
        this.f13044b = (byte) 1;
        this.f13045c = (byte) 1;
        this.f13056n = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13051i = bigDecimal;
        this.f13052j = bigDecimal;
        this.f13057o = "";
        this.f13046d = (byte) 1;
        this.f13053k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13055m = false;
        this.f13053k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13048f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13053k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13047e = (short) 0;
                this.f13054l = false;
                if (d0.strcmp2(jVar.h0(), "infoClienteVO")) {
                    if (this.f13060r == null) {
                        this.f13060r = new SdtSDTLogin_infoClienteVO(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13060r.readxml(jVar, "infoClienteVO");
                    this.f13054l = true;
                    if (readxml > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listaInfoDireccionVO")) {
                    if (this.f13058p == null) {
                        this.f13058p = new h2.p(SdtSDTLogin_listaInfoDireccionVOItem.class, "SDTLogin.listaInfoDireccionVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13058p.T(jVar, "listaInfoDireccionVO", "listaInfoDireccionVOItem");
                    }
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaInfoDireccionVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13056n = jVar.m0();
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f13051i = h2.k.f(jVar.m0());
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "stsConfirma")) {
                    this.f13052j = h2.k.f(jVar.m0());
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "stsMsgConfirma")) {
                    this.f13057o = jVar.m0();
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "duracionToken")) {
                    this.f13049g = getnumericvalue(jVar.m0());
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "validaTokenLogin")) {
                    this.f13050h = getnumericvalue(jVar.m0());
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listaInfoSucursalVO")) {
                    if (this.f13059q == null) {
                        this.f13059q = new h2.p(SdtSDTLogin_listaInfoSucursalVOItem.class, "SDTLogin.listaInfoSucursalVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13059q.T(jVar, "listaInfoSucursalVO", "listaInfoSucursalVOItem");
                    }
                    this.f13054l = true;
                    if (t02 > 0) {
                        this.f13047e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaInfoSucursalVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13054l) {
                    this.f13047e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13048f = (short) (this.f13048f + 1);
                if (this.f13047e == 0 || this.f13055m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13053k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13048f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTLogin_Duraciontoken(long j10) {
        this.f13044b = (byte) 0;
        this.f13049g = j10;
    }

    public void setgxTv_SdtSDTLogin_Estatus(BigDecimal bigDecimal) {
        this.f13044b = (byte) 0;
        this.f13051i = bigDecimal;
    }

    public void setgxTv_SdtSDTLogin_Infoclientevo(SdtSDTLogin_infoClienteVO sdtSDTLogin_infoClienteVO) {
        this.f13043a = (byte) 0;
        this.f13044b = (byte) 0;
        this.f13060r = sdtSDTLogin_infoClienteVO;
    }

    public void setgxTv_SdtSDTLogin_Infoclientevo_SetNull() {
        this.f13043a = (byte) 1;
        this.f13060r = null;
    }

    public void setgxTv_SdtSDTLogin_Listainfodireccionvo(h2.p pVar) {
        this.f13045c = (byte) 0;
        this.f13044b = (byte) 0;
        this.f13058p = pVar;
    }

    public void setgxTv_SdtSDTLogin_Listainfodireccionvo_SetNull() {
        this.f13045c = (byte) 1;
        this.f13058p = null;
    }

    public void setgxTv_SdtSDTLogin_Listainfosucursalvo(h2.p pVar) {
        this.f13046d = (byte) 0;
        this.f13044b = (byte) 0;
        this.f13059q = pVar;
    }

    public void setgxTv_SdtSDTLogin_Listainfosucursalvo_SetNull() {
        this.f13046d = (byte) 1;
        this.f13059q = null;
    }

    public void setgxTv_SdtSDTLogin_Mensaje(String str) {
        this.f13044b = (byte) 0;
        this.f13056n = str;
    }

    public void setgxTv_SdtSDTLogin_Stsconfirma(BigDecimal bigDecimal) {
        this.f13044b = (byte) 0;
        this.f13052j = bigDecimal;
    }

    public void setgxTv_SdtSDTLogin_Stsmsgconfirma(String str) {
        this.f13044b = (byte) 0;
        this.f13057o = str;
    }

    public void setgxTv_SdtSDTLogin_Validatokenlogin(long j10) {
        this.f13044b = (byte) 0;
        this.f13050h = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLogin";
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
        if (this.f13060r != null) {
            this.f13060r.writexml(kVar, "infoClienteVO", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13058p != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13058p.f0(kVar, "listaInfoDireccionVO", str3, "listaInfoDireccionVOItem", str3);
        }
        kVar.s("mensaje", this.f13056n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.strNoRound(this.f13051i, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("stsConfirma", d0.trim(d0.strNoRound(this.f13052j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("stsMsgConfirma", this.f13057o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("duracionToken", d0.trim(d0.str(this.f13049g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("validaTokenLogin", d0.trim(d0.str(this.f13050h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13059q != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13059q.f0(kVar, "listaInfoSucursalVO", str4, "listaInfoSucursalVOItem", str4);
        }
        kVar.t();
    }

    public SdtSDTLogin(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLogin");
        this.f13058p = null;
        this.f13059q = null;
        this.f13060r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTLogin(u0 u0Var) {
        super(u0Var, "SdtSDTLogin");
        this.f13058p = null;
        this.f13059q = null;
        this.f13060r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtSDTLogin_infoClienteVO sdtSDTLogin_infoClienteVO = this.f13060r;
        if (sdtSDTLogin_infoClienteVO != null) {
            AddObjectProperty("infoClienteVO", sdtSDTLogin_infoClienteVO, false, false);
        }
        h2.p pVar = this.f13058p;
        if (pVar != null) {
            AddObjectProperty("listaInfoDireccionVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f13056n, false, false);
        AddObjectProperty("estatus", this.f13051i, false, false);
        AddObjectProperty("stsConfirma", this.f13052j, false, false);
        AddObjectProperty("stsMsgConfirma", this.f13057o, false, false);
        AddObjectProperty("duracionToken", Long.valueOf(this.f13049g), false, false);
        AddObjectProperty("validaTokenLogin", Long.valueOf(this.f13050h), false, false);
        h2.p pVar2 = this.f13059q;
        if (pVar2 != null) {
            AddObjectProperty("listaInfoSucursalVO", pVar2, false, false);
        }
    }
}
