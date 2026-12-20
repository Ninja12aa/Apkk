package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPeticionBitacora extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f13171p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13172a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13173b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13174c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13175d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13176e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13177f;

    /* renamed from: g, reason: collision with root package name */
    protected long f13178g;

    /* renamed from: h, reason: collision with root package name */
    protected long f13179h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f13180i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f13181j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13182k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f13183l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f13184m;

    /* renamed from: n, reason: collision with root package name */
    protected b0 f13185n;

    /* renamed from: o, reason: collision with root package name */
    protected b0 f13186o;

    public SdtSDTPeticionBitacora() {
        this(new u0(SdtSDTPeticionBitacora.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13171p.get(str);
    }

    public BigDecimal getgxTv_SdtSDTPeticionBitacora_Costoenviohorario() {
        return this.f13180i;
    }

    public b0 getgxTv_SdtSDTPeticionBitacora_Cupones() {
        if (this.f13186o == null) {
            this.f13186o = new b0(String.class, "internal", "");
        }
        this.f13174c = (byte) 0;
        this.f13172a = (byte) 0;
        return this.f13186o;
    }

    public boolean getgxTv_SdtSDTPeticionBitacora_Cupones_IsNull() {
        return this.f13186o == null;
    }

    public byte getgxTv_SdtSDTPeticionBitacora_Cupones_N() {
        return this.f13174c;
    }

    public long getgxTv_SdtSDTPeticionBitacora_Idpedido() {
        return this.f13177f;
    }

    public b0 getgxTv_SdtSDTPeticionBitacora_Promociones() {
        if (this.f13185n == null) {
            this.f13185n = new b0(Short.class, "internal", "");
        }
        this.f13173b = (byte) 0;
        this.f13172a = (byte) 0;
        return this.f13185n;
    }

    public boolean getgxTv_SdtSDTPeticionBitacora_Promociones_IsNull() {
        return this.f13185n == null;
    }

    public byte getgxTv_SdtSDTPeticionBitacora_Promociones_N() {
        return this.f13173b;
    }

    public long getgxTv_SdtSDTPeticionBitacora_Succid() {
        return this.f13178g;
    }

    public long getgxTv_SdtSDTPeticionBitacora_Succidvirtual() {
        return this.f13179h;
    }

    public BigDecimal getgxTv_SdtSDTPeticionBitacora_Totalcarritohorario() {
        return this.f13181j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13184m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13172a = (byte) 1;
        this.f13173b = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13180i = bigDecimal;
        this.f13181j = bigDecimal;
        this.f13174c = (byte) 1;
        this.f13182k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13184m = false;
        this.f13182k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13176e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13182k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13175d = (short) 0;
                this.f13183l = false;
                if (d0.strcmp2(jVar.h0(), "idPedido")) {
                    this.f13177f = getnumericvalue(jVar.m0());
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13178g = getnumericvalue(jVar.m0());
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f13179h = getnumericvalue(jVar.m0());
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promociones")) {
                    if (this.f13185n == null) {
                        this.f13185n = new b0(Short.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13185n.T(jVar, "promociones", "Item");
                    }
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "promociones")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "costoEnvioHorario")) {
                    this.f13180i = h2.k.f(jVar.m0());
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalCarritoHorario")) {
                    this.f13181j = h2.k.f(jVar.m0());
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cupones")) {
                    if (this.f13186o == null) {
                        this.f13186o = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13186o.T(jVar, "cupones", "Item");
                    }
                    this.f13183l = true;
                    if (t02 > 0) {
                        this.f13175d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "cupones")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13183l) {
                    this.f13175d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13176e = (short) (this.f13176e + 1);
                if (this.f13175d == 0 || this.f13184m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13182k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13176e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Costoenviohorario(BigDecimal bigDecimal) {
        this.f13172a = (byte) 0;
        this.f13180i = bigDecimal;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Cupones(b0 b0Var) {
        this.f13174c = (byte) 0;
        this.f13172a = (byte) 0;
        this.f13186o = b0Var;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Cupones_SetNull() {
        this.f13174c = (byte) 1;
        this.f13186o = null;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Idpedido(long j10) {
        this.f13172a = (byte) 0;
        this.f13177f = j10;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Promociones(b0 b0Var) {
        this.f13173b = (byte) 0;
        this.f13172a = (byte) 0;
        this.f13185n = b0Var;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Promociones_SetNull() {
        this.f13173b = (byte) 1;
        this.f13185n = null;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Succid(long j10) {
        this.f13172a = (byte) 0;
        this.f13178g = j10;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Succidvirtual(long j10) {
        this.f13172a = (byte) 0;
        this.f13179h = j10;
    }

    public void setgxTv_SdtSDTPeticionBitacora_Totalcarritohorario(BigDecimal bigDecimal) {
        this.f13172a = (byte) 0;
        this.f13181j = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPeticionBitacora";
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
        kVar.s("idPedido", d0.trim(d0.str(this.f13177f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f13178g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f13179h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13185n != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13185n.f0(kVar, "promociones", str3, "Item", str3);
        }
        kVar.s("costoEnvioHorario", d0.trim(d0.strNoRound(this.f13180i, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalCarritoHorario", d0.trim(d0.strNoRound(this.f13181j, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13186o != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13186o.f0(kVar, "cupones", str4, "Item", str4);
        }
        kVar.t();
    }

    public SdtSDTPeticionBitacora(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPeticionBitacora");
        this.f13185n = null;
        this.f13186o = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPeticionBitacora(u0 u0Var) {
        super(u0Var, "SdtSDTPeticionBitacora");
        this.f13185n = null;
        this.f13186o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idPedido", Long.valueOf(this.f13177f), false, false);
        AddObjectProperty("succId", Long.valueOf(this.f13178g), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f13179h), false, false);
        b0 b0Var = this.f13185n;
        if (b0Var != null) {
            AddObjectProperty("promociones", b0Var, false, false);
        }
        AddObjectProperty("costoEnvioHorario", this.f13180i, false, false);
        AddObjectProperty("totalCarritoHorario", this.f13181j, false, false);
        b0 b0Var2 = this.f13186o;
        if (b0Var2 != null) {
            AddObjectProperty("cupones", b0Var2, false, false);
        }
    }
}
