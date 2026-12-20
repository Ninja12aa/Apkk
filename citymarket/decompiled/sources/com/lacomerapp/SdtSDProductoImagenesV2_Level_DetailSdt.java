package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDProductoImagenesV2_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f11951h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11952a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11953b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11954c;

    /* renamed from: d, reason: collision with root package name */
    protected String f11955d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f11956e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f11957f;

    /* renamed from: g, reason: collision with root package name */
    protected h2.p f11958g;

    public SdtSDProductoImagenesV2_Level_DetailSdt() {
        this(new u0(SdtSDProductoImagenesV2_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11951h.get(str);
    }

    public h2.p getgxTv_SdtSDProductoImagenesV2_Level_DetailSdt_Arr_sdt_producto_imagen() {
        if (this.f11958g == null) {
            this.f11958g = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11952a = (byte) 0;
        return this.f11958g;
    }

    public boolean getgxTv_SdtSDProductoImagenesV2_Level_DetailSdt_Arr_sdt_producto_imagen_IsNull() {
        return this.f11958g == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11952a = (byte) 1;
        this.f11955d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11957f = false;
        this.f11955d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11954c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11955d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11953b = (short) 0;
                this.f11956e = false;
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                    if (this.f11958g == null) {
                        this.f11958g = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11958g.S(jVar, "Arr_sdt_producto_imagen");
                    }
                    this.f11956e = true;
                    if (t02 > 0) {
                        this.f11953b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f11956e) {
                    this.f11953b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11954c = (short) (this.f11954c + 1);
                if (this.f11953b == 0 || this.f11957f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11955d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11954c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11958g != null) {
            for (int i10 = 0; i10 < this.f11958g.size(); i10++) {
                SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = (SdtSDT_Producto_Imagen) this.f11958g.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Producto_Imagen", dVar, f10);
                sdtSDT_Producto_Imagen.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_producto_imagen", f10);
    }

    public void setgxTv_SdtSDProductoImagenesV2_Level_DetailSdt_Arr_sdt_producto_imagen(h2.p pVar) {
        this.f11952a = (byte) 0;
        this.f11958g = pVar;
    }

    public void setgxTv_SdtSDProductoImagenesV2_Level_DetailSdt_Arr_sdt_producto_imagen_SetNull() {
        this.f11958g = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDProductoImagenesV2_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11958g != null) {
            this.f11958g.e0(kVar, "Arr_sdt_producto_imagen", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.t();
    }

    public SdtSDProductoImagenesV2_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDProductoImagenesV2_Level_DetailSdt");
        this.f11958g = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDProductoImagenesV2_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDProductoImagenesV2_Level_DetailSdt");
        this.f11958g = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11958g;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_producto_imagen", pVar, false, false);
        }
    }
}
