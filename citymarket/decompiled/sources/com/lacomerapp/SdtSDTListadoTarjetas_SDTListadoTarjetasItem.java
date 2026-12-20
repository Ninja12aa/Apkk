package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTListadoTarjetas_SDTListadoTarjetasItem extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f13009s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13010a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13011b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13012c;

    /* renamed from: d, reason: collision with root package name */
    protected int f13013d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13014e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13015f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13016g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13017h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13018i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13019j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13020k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13021l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13022m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13023n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13024o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13025p;

    /* renamed from: q, reason: collision with root package name */
    protected String f13026q;

    /* renamed from: r, reason: collision with root package name */
    protected String f13027r;

    public SdtSDTListadoTarjetas_SDTListadoTarjetasItem() {
        this(new u0(SdtSDTListadoTarjetas_SDTListadoTarjetasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13009s.get(str);
    }

    public boolean getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Agregado() {
        return this.f13017h;
    }

    @k0
    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check() {
        return this.f13027r;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check_gxi() {
        return this.f13025p;
    }

    public BigDecimal getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Clieid() {
        return this.f13015f;
    }

    public BigDecimal getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Idtipo() {
        return this.f13014e;
    }

    @k0
    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo() {
        return this.f13026q;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo_gxi() {
        return this.f13024o;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Notarjeta() {
        return this.f13023n;
    }

    public int getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tarjetaid() {
        return this.f13013d;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo() {
        return this.f13021l;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Titular() {
        return this.f13022m;
    }

    public String getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tokenid() {
        return this.f13020k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13019j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13010a = (byte) 1;
        this.f13020k = "";
        this.f13021l = "";
        this.f13022m = "";
        this.f13023n = "";
        this.f13026q = "";
        this.f13024o = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13014e = bigDecimal;
        this.f13015f = bigDecimal;
        this.f13027r = "";
        this.f13025p = "";
        this.f13016g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13019j = false;
        this.f13016g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13012c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13016g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13011b = (short) 0;
                this.f13018i = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f13013d = (int) getnumericvalue(jVar.m0());
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tokenId")) {
                    this.f13020k = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f13021l = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f13022m = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f13023n = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo")) {
                    this.f13026q = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo_GXI")) {
                    this.f13024o = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f13014e = h2.k.f(jVar.m0());
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f13015f = h2.k.f(jVar.m0());
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check")) {
                    this.f13027r = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check_GXI")) {
                    this.f13025p = jVar.m0();
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Agregado")) {
                    this.f13017h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13018i = true;
                    if (t02 > 0) {
                        this.f13011b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13018i) {
                    this.f13011b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13012c = (short) (this.f13012c + 1);
                if (this.f13011b == 0 || this.f13019j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13016g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13012c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tarjetaId", d0.trim(d0.str(this.f13013d, 8, 0)));
        dVar.b("tokenId", d0.trim(this.f13020k));
        dVar.b("tipo", d0.trim(this.f13021l));
        dVar.b("titular", d0.trim(this.f13022m));
        dVar.b("noTarjeta", d0.trim(this.f13023n));
        String str = this.f13026q;
        dVar.b("logo", (str == null || str.length() != 0) ? d0.trim(this.f13026q) : h2.r.b(this.f13024o));
        dVar.b("idTipo", d0.trim(d0.str(this.f13014e, 10, 5)));
        dVar.b("clieId", d0.trim(d0.str(this.f13015f, 10, 5)));
        String str2 = this.f13027r;
        dVar.b("Check", (str2 == null || str2.length() != 0) ? d0.trim(this.f13027r) : h2.r.b(this.f13025p));
        dVar.b("Agregado", d0.trim(d0.booltostr(this.f13017h)));
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Agregado(boolean z10) {
        this.f13010a = (byte) 0;
        this.f13017h = z10;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check(String str) {
        this.f13010a = (byte) 0;
        this.f13027r = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check_gxi(String str) {
        this.f13010a = (byte) 0;
        this.f13025p = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Clieid(BigDecimal bigDecimal) {
        this.f13010a = (byte) 0;
        this.f13015f = bigDecimal;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Idtipo(BigDecimal bigDecimal) {
        this.f13010a = (byte) 0;
        this.f13014e = bigDecimal;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo(String str) {
        this.f13010a = (byte) 0;
        this.f13026q = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo_gxi(String str) {
        this.f13010a = (byte) 0;
        this.f13024o = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Notarjeta(String str) {
        this.f13010a = (byte) 0;
        this.f13023n = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tarjetaid(int i10) {
        this.f13010a = (byte) 0;
        this.f13013d = i10;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo(String str) {
        this.f13010a = (byte) 0;
        this.f13021l = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Titular(String str) {
        this.f13010a = (byte) 0;
        this.f13022m = str;
    }

    public void setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tokenid(String str) {
        this.f13010a = (byte) 0;
        this.f13020k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTListadoTarjetas.SDTListadoTarjetasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tarjetaId", d0.trim(d0.str(this.f13013d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tokenId", this.f13020k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f13021l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f13022m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f13023n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo", this.f13026q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo_GXI", this.f13024o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.strNoRound(this.f13014e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f13015f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check", this.f13027r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check_GXI", this.f13025p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Agregado", d0.booltostr(this.f13017h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTListadoTarjetas_SDTListadoTarjetasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTListadoTarjetas_SDTListadoTarjetasItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTListadoTarjetas_SDTListadoTarjetasItem(u0 u0Var) {
        super(u0Var, "SdtSDTListadoTarjetas_SDTListadoTarjetasItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f13013d), false, false);
        AddObjectProperty("tokenId", this.f13020k, false, false);
        AddObjectProperty("tipo", this.f13021l, false, false);
        AddObjectProperty("titular", this.f13022m, false, false);
        AddObjectProperty("noTarjeta", this.f13023n, false, false);
        AddObjectProperty("logo", this.f13026q, false, false);
        AddObjectProperty("logo_GXI", this.f13024o, false, false);
        AddObjectProperty("idTipo", this.f13014e, false, false);
        AddObjectProperty("clieId", this.f13015f, false, false);
        AddObjectProperty("Check", this.f13027r, false, false);
        AddObjectProperty("Check_GXI", this.f13025p, false, false);
        AddObjectProperty("Agregado", Boolean.valueOf(this.f13017h), false, false);
    }
}
