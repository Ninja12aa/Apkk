package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_Saldo extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f14368u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14369a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14370b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14371c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14372d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14373e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14374f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14375g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14376h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14377i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14378j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14379k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14380l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14381m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14382n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14383o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14384p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14385q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14386r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14387s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f14388t;

    public SdtSDT_Mone_Response_Saldo() {
        this(new u0(SdtSDT_Mone_Response_Saldo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14368u.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Clietarjeta() {
        return this.f14383o;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Clvemsgparticulartandem() {
        return this.f14378j;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_Consectransac() {
        return this.f14373e;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Estatustransac() {
        return this.f14384p;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Fechahoratransac() {
        return this.f14377i;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Fecharegistro() {
        return this.f14381m;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Fechatransac() {
        return this.f14379k;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Folio() {
        return this.f14385q;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Horatransac() {
        return this.f14387s;
    }

    public h2.p getgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos() {
        if (this.f14388t == null) {
            this.f14388t = new h2.p(SdtSDT_Mone_Response_Saldo_listaSaldosItem.class, "SDT_Mone_Response_Saldo.listaSaldosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14370b = (byte) 0;
        this.f14369a = (byte) 0;
        return this.f14388t;
    }

    public boolean getgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos_IsNull() {
        return this.f14388t == null;
    }

    public byte getgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos_N() {
        return this.f14370b;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Msgtandem() {
        return this.f14380l;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Noautorizacion() {
        return this.f14386r;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_Nombre() {
        return this.f14382n;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14377i = "";
        this.f14369a = (byte) 1;
        this.f14378j = "";
        this.f14379k = "";
        this.f14380l = "";
        this.f14381m = "";
        this.f14382n = "";
        this.f14383o = "";
        this.f14384p = "";
        this.f14385q = "";
        this.f14373e = h2.k.f28513a;
        this.f14386r = "";
        this.f14387s = "";
        this.f14370b = (byte) 1;
        this.f14374f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14376h = false;
        this.f14374f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14372d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14374f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14371c = (short) 0;
                this.f14375g = false;
                if (d0.strcmp2(jVar.h0(), "fechaHoraTransac")) {
                    this.f14377i = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clveMsgParticularTandem")) {
                    this.f14378j = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaTransac")) {
                    this.f14379k = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "msgTandem")) {
                    this.f14380l = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaRegistro")) {
                    this.f14381m = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f14382n = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieTarjeta")) {
                    this.f14383o = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusTransac")) {
                    this.f14384p = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "folio")) {
                    this.f14385q = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "consecTransac")) {
                    this.f14373e = h2.k.f(jVar.m0());
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noAutorizacion")) {
                    this.f14386r = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horaTransac")) {
                    this.f14387s = jVar.m0();
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listaSaldos")) {
                    if (this.f14388t == null) {
                        this.f14388t = new h2.p(SdtSDT_Mone_Response_Saldo_listaSaldosItem.class, "SDT_Mone_Response_Saldo.listaSaldosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f14388t.T(jVar, "listaSaldos", "listaSaldosItem");
                    }
                    this.f14375g = true;
                    if (t02 > 0) {
                        this.f14371c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaSaldos")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f14375g) {
                    this.f14371c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14372d = (short) (this.f14372d + 1);
                if (this.f14371c == 0 || this.f14376h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14374f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14372d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Clietarjeta(String str) {
        this.f14369a = (byte) 0;
        this.f14383o = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Clvemsgparticulartandem(String str) {
        this.f14369a = (byte) 0;
        this.f14378j = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Consectransac(BigDecimal bigDecimal) {
        this.f14369a = (byte) 0;
        this.f14373e = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Estatustransac(String str) {
        this.f14369a = (byte) 0;
        this.f14384p = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Fechahoratransac(String str) {
        this.f14369a = (byte) 0;
        this.f14377i = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Fecharegistro(String str) {
        this.f14369a = (byte) 0;
        this.f14381m = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Fechatransac(String str) {
        this.f14369a = (byte) 0;
        this.f14379k = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Folio(String str) {
        this.f14369a = (byte) 0;
        this.f14385q = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Horatransac(String str) {
        this.f14369a = (byte) 0;
        this.f14387s = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos(h2.p pVar) {
        this.f14370b = (byte) 0;
        this.f14369a = (byte) 0;
        this.f14388t = pVar;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Listasaldos_SetNull() {
        this.f14370b = (byte) 1;
        this.f14388t = null;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Msgtandem(String str) {
        this.f14369a = (byte) 0;
        this.f14380l = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Noautorizacion(String str) {
        this.f14369a = (byte) 0;
        this.f14386r = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_Nombre(String str) {
        this.f14369a = (byte) 0;
        this.f14382n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_Saldo";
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
        kVar.s("fechaHoraTransac", this.f14377i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clveMsgParticularTandem", this.f14378j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaTransac", this.f14379k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("msgTandem", this.f14380l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaRegistro", this.f14381m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f14382n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieTarjeta", this.f14383o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusTransac", this.f14384p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("folio", this.f14385q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("consecTransac", d0.trim(d0.strNoRound(this.f14373e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noAutorizacion", this.f14386r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horaTransac", this.f14387s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f14388t != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f14388t.f0(kVar, "listaSaldos", str3, "listaSaldosItem", str3);
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_Saldo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_Saldo");
        this.f14388t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_Saldo(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_Saldo");
        this.f14388t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("fechaHoraTransac", this.f14377i, false, false);
        AddObjectProperty("clveMsgParticularTandem", this.f14378j, false, false);
        AddObjectProperty("fechaTransac", this.f14379k, false, false);
        AddObjectProperty("msgTandem", this.f14380l, false, false);
        AddObjectProperty("fechaRegistro", this.f14381m, false, false);
        AddObjectProperty("nombre", this.f14382n, false, false);
        AddObjectProperty("clieTarjeta", this.f14383o, false, false);
        AddObjectProperty("estatusTransac", this.f14384p, false, false);
        AddObjectProperty("folio", this.f14385q, false, false);
        AddObjectProperty("consecTransac", this.f14373e, false, false);
        AddObjectProperty("noAutorizacion", this.f14386r, false, false);
        AddObjectProperty("horaTransac", this.f14387s, false, false);
        h2.p pVar = this.f14388t;
        if (pVar != null) {
            AddObjectProperty("listaSaldos", pVar, false, false);
        }
    }
}
