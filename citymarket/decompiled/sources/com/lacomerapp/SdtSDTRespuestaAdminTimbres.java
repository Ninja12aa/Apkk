package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaAdminTimbres extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13718l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13719a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13720b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13721c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13722d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13723e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13724f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13725g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13726h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13727i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13728j;

    /* renamed from: k, reason: collision with root package name */
    protected h2.p f13729k;

    public SdtSDTRespuestaAdminTimbres() {
        this(new u0(SdtSDTRespuestaAdminTimbres.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13718l.get(str);
    }

    public h2.p getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre() {
        if (this.f13729k == null) {
            this.f13729k = new h2.p(SdtSDTRespuestaAdminTimbres_articuloTimbreItem.class, "SDTRespuestaAdminTimbres.articuloTimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13720b = (byte) 0;
        this.f13719a = (byte) 0;
        return this.f13729k;
    }

    public boolean getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre_IsNull() {
        return this.f13729k == null;
    }

    public byte getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre_N() {
        return this.f13720b;
    }

    public short getgxTv_SdtSDTRespuestaAdminTimbres_Canttimbres() {
        return this.f13722d;
    }

    public short getgxTv_SdtSDTRespuestaAdminTimbres_Estatus() {
        return this.f13721c;
    }

    public String getgxTv_SdtSDTRespuestaAdminTimbres_Mensaje() {
        return this.f13728j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13727i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13719a = (byte) 1;
        this.f13728j = "";
        this.f13720b = (byte) 1;
        this.f13725g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13727i = false;
        this.f13725g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13724f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13725g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13723e = (short) 0;
                this.f13726h = false;
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f13721c = (short) getnumericvalue(jVar.m0());
                    this.f13726h = true;
                    if (t02 > 0) {
                        this.f13723e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13728j = jVar.m0();
                    this.f13726h = true;
                    if (t02 > 0) {
                        this.f13723e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantTimbres")) {
                    this.f13722d = (short) getnumericvalue(jVar.m0());
                    this.f13726h = true;
                    if (t02 > 0) {
                        this.f13723e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articuloTimbre")) {
                    if (this.f13729k == null) {
                        this.f13729k = new h2.p(SdtSDTRespuestaAdminTimbres_articuloTimbreItem.class, "SDTRespuestaAdminTimbres.articuloTimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13729k.T(jVar, "articuloTimbre", "articuloTimbreItem");
                    }
                    this.f13726h = true;
                    if (t02 > 0) {
                        this.f13723e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articuloTimbre")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13726h) {
                    this.f13723e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13724f = (short) (this.f13724f + 1);
                if (this.f13723e == 0 || this.f13727i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13725g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13724f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre(h2.p pVar) {
        this.f13720b = (byte) 0;
        this.f13719a = (byte) 0;
        this.f13729k = pVar;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre_SetNull() {
        this.f13720b = (byte) 1;
        this.f13729k = null;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_Canttimbres(short s10) {
        this.f13719a = (byte) 0;
        this.f13722d = s10;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_Estatus(short s10) {
        this.f13719a = (byte) 0;
        this.f13721c = s10;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_Mensaje(String str) {
        this.f13719a = (byte) 0;
        this.f13728j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaAdminTimbres";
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
        kVar.s("estatus", d0.trim(d0.str(this.f13721c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f13728j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantTimbres", d0.trim(d0.str(this.f13722d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13729k != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13729k.f0(kVar, "articuloTimbre", str3, "articuloTimbreItem", str3);
        }
        kVar.t();
    }

    public SdtSDTRespuestaAdminTimbres(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaAdminTimbres");
        this.f13729k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaAdminTimbres(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaAdminTimbres");
        this.f13729k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("estatus", Short.valueOf(this.f13721c), false, false);
        AddObjectProperty("mensaje", this.f13728j, false, false);
        AddObjectProperty("cantTimbres", Short.valueOf(this.f13722d), false, false);
        h2.p pVar = this.f13729k;
        if (pVar != null) {
            AddObjectProperty("articuloTimbre", pVar, false, false);
        }
    }
}
