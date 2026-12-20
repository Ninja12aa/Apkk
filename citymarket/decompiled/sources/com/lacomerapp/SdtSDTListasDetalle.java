package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTListasDetalle extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f13028n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13029a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13030b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13031c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13032d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13033e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13034f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13035g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13036h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13037i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13038j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13039k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13040l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13041m;

    public SdtSDTListasDetalle() {
        this(new u0(SdtSDTListasDetalle.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13028n.get(str);
    }

    public String getgxTv_SdtSDTListasDetalle_Artean() {
        return this.f13040l;
    }

    public BigDecimal getgxTv_SdtSDTListasDetalle_Cantidad() {
        return this.f13035g;
    }

    public BigDecimal getgxTv_SdtSDTListasDetalle_Cantidadpiezas() {
        return this.f13036h;
    }

    public String getgxTv_SdtSDTListasDetalle_Observaciones() {
        return this.f13041m;
    }

    public long getgxTv_SdtSDTListasDetalle_Succid() {
        return this.f13033e;
    }

    public long getgxTv_SdtSDTListasDetalle_Succidvirtual() {
        return this.f13034f;
    }

    public short getgxTv_SdtSDTListasDetalle_Unidad() {
        return this.f13030b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13039k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13040l = "";
        this.f13029a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13035g = bigDecimal;
        this.f13041m = "";
        this.f13036h = bigDecimal;
        this.f13037i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13039k = false;
        this.f13037i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13032d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13037i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13031c = (short) 0;
                this.f13038j = false;
                if (d0.strcmp2(jVar.h0(), "artean")) {
                    this.f13040l = jVar.m0();
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succid")) {
                    this.f13033e = getnumericvalue(jVar.m0());
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succidVirtual")) {
                    this.f13034f = getnumericvalue(jVar.m0());
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f13035g = h2.k.f(jVar.m0());
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "unidad")) {
                    this.f13030b = (short) getnumericvalue(jVar.m0());
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "observaciones")) {
                    this.f13041m = jVar.m0();
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidadPiezas")) {
                    this.f13036h = h2.k.f(jVar.m0());
                    this.f13038j = true;
                    if (t02 > 0) {
                        this.f13031c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13038j) {
                    this.f13031c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13032d = (short) (this.f13032d + 1);
                if (this.f13031c == 0 || this.f13039k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13037i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13032d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTListasDetalle_Artean(String str) {
        this.f13029a = (byte) 0;
        this.f13040l = str;
    }

    public void setgxTv_SdtSDTListasDetalle_Cantidad(BigDecimal bigDecimal) {
        this.f13029a = (byte) 0;
        this.f13035g = bigDecimal;
    }

    public void setgxTv_SdtSDTListasDetalle_Cantidadpiezas(BigDecimal bigDecimal) {
        this.f13029a = (byte) 0;
        this.f13036h = bigDecimal;
    }

    public void setgxTv_SdtSDTListasDetalle_Observaciones(String str) {
        this.f13029a = (byte) 0;
        this.f13041m = str;
    }

    public void setgxTv_SdtSDTListasDetalle_Succid(long j10) {
        this.f13029a = (byte) 0;
        this.f13033e = j10;
    }

    public void setgxTv_SdtSDTListasDetalle_Succidvirtual(long j10) {
        this.f13029a = (byte) 0;
        this.f13034f = j10;
    }

    public void setgxTv_SdtSDTListasDetalle_Unidad(short s10) {
        this.f13029a = (byte) 0;
        this.f13030b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTListasDetalle";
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
        kVar.s("artean", this.f13040l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succid", d0.trim(d0.str(this.f13033e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succidVirtual", d0.trim(d0.str(this.f13034f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.strNoRound(this.f13035g, 13, 3)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("unidad", d0.trim(d0.str(this.f13030b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("observaciones", this.f13041m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidadPiezas", d0.trim(d0.strNoRound(this.f13036h, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTListasDetalle(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTListasDetalle");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTListasDetalle(u0 u0Var) {
        super(u0Var, "SdtSDTListasDetalle");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artean", this.f13040l, false, false);
        AddObjectProperty("succid", Long.valueOf(this.f13033e), false, false);
        AddObjectProperty("succidVirtual", Long.valueOf(this.f13034f), false, false);
        AddObjectProperty("cantidad", this.f13035g, false, false);
        AddObjectProperty("unidad", Short.valueOf(this.f13030b), false, false);
        AddObjectProperty("observaciones", this.f13041m, false, false);
        AddObjectProperty("cantidadPiezas", this.f13036h, false, false);
    }
}
