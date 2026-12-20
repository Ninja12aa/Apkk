package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionPedidoDetalle extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f10006h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10007a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10008b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10009c;

    /* renamed from: d, reason: collision with root package name */
    protected long f10010d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10011e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10012f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10013g;

    public SdtPeticionPedidoDetalle() {
        this(new u0(SdtPeticionPedidoDetalle.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10006h.get(str);
    }

    public long getgxTv_SdtPeticionPedidoDetalle_Pediid() {
        return this.f10010d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10013g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10007a = (byte) 1;
        this.f10011e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10013g = false;
        this.f10011e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10009c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10011e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10008b = (short) 0;
                this.f10012f = false;
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f10010d = getnumericvalue(jVar.m0());
                    this.f10012f = true;
                    if (t02 > 0) {
                        this.f10008b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10012f) {
                    this.f10008b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10009c = (short) (this.f10009c + 1);
                if (this.f10008b == 0 || this.f10013g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10011e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10009c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionPedidoDetalle_Pediid(long j10) {
        this.f10007a = (byte) 0;
        this.f10010d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionPedidoDetalle";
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
        kVar.s("pediId", d0.trim(d0.str(this.f10010d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionPedidoDetalle(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionPedidoDetalle");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPeticionPedidoDetalle(u0 u0Var) {
        super(u0Var, "SdtPeticionPedidoDetalle");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediId", Long.valueOf(this.f10010d), false, false);
    }
}
