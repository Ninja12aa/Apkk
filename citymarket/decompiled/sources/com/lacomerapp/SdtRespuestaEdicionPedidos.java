package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaEdicionPedidos extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10559i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10560a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10561b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10562c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10563d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10564e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10565f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10566g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f10567h;

    public SdtRespuestaEdicionPedidos() {
        this(new u0(SdtRespuestaEdicionPedidos.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10559i.get(str);
    }

    public h2.p getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos() {
        if (this.f10567h == null) {
            this.f10567h = new h2.p(SdtRespuestaEdicionPedidos_pedidosCandidatosItem.class, "RespuestaEdicionPedidos.pedidosCandidatosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10560a = (byte) 0;
        this.f10561b = (byte) 0;
        return this.f10567h;
    }

    public boolean getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos_IsNull() {
        return this.f10567h == null;
    }

    public byte getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos_N() {
        return this.f10560a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10560a = (byte) 1;
        this.f10561b = (byte) 1;
        this.f10564e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10566g = false;
        this.f10564e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10563d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10564e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10562c = (short) 0;
                this.f10565f = false;
                if (d0.strcmp2(jVar.h0(), "pedidosCandidatos")) {
                    if (this.f10567h == null) {
                        this.f10567h = new h2.p(SdtRespuestaEdicionPedidos_pedidosCandidatosItem.class, "RespuestaEdicionPedidos.pedidosCandidatosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10567h.T(jVar, "pedidosCandidatos", "pedidosCandidatosItem");
                    }
                    this.f10565f = true;
                    if (t02 > 0) {
                        this.f10562c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "pedidosCandidatos")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f10565f) {
                    this.f10562c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10563d = (short) (this.f10563d + 1);
                if (this.f10562c == 0 || this.f10566g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10564e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10563d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos(h2.p pVar) {
        this.f10560a = (byte) 0;
        this.f10561b = (byte) 0;
        this.f10567h = pVar;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos_SetNull() {
        this.f10560a = (byte) 1;
        this.f10567h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaEdicionPedidos";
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
        if (this.f10567h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10567h.f0(kVar, "pedidosCandidatos", str3, "pedidosCandidatosItem", str3);
        }
        kVar.t();
    }

    public SdtRespuestaEdicionPedidos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaEdicionPedidos");
        this.f10567h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaEdicionPedidos(u0 u0Var) {
        super(u0Var, "SdtRespuestaEdicionPedidos");
        this.f10567h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10567h;
        if (pVar != null) {
            AddObjectProperty("pedidosCandidatos", pVar, false, false);
        }
    }
}
