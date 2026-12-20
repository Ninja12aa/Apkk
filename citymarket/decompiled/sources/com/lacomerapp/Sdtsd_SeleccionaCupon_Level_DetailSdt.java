package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsd_SeleccionaCupon_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15682i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15683a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15684b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15685c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15686d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15687e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15688f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15689g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f15690h;

    public Sdtsd_SeleccionaCupon_Level_DetailSdt() {
        this(new u0(Sdtsd_SeleccionaCupon_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15682i.get(str);
    }

    public String getgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Gxprops_sdtcupon() {
        return this.f15686d;
    }

    public h2.p getgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Sdtcupon() {
        if (this.f15690h == null) {
            this.f15690h = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15683a = (byte) 0;
        return this.f15690h;
    }

    public boolean getgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Sdtcupon_IsNull() {
        return this.f15690h == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15686d = "";
        this.f15683a = (byte) 1;
        this.f15687e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15689g = false;
        this.f15687e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15685c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15687e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15684b = (short) 0;
                this.f15688f = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtcupon")) {
                    this.f15686d = jVar.m0();
                    this.f15688f = true;
                    if (t02 > 0) {
                        this.f15684b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtcupon")) {
                    if (this.f15690h == null) {
                        this.f15690h = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15690h.S(jVar, "Sdtcupon");
                    }
                    this.f15688f = true;
                    if (t02 > 0) {
                        this.f15684b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtcupon")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15688f) {
                    this.f15684b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15685c = (short) (this.f15685c + 1);
                if (this.f15684b == 0 || this.f15689g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15687e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15685c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtcupon", d0.trim(this.f15686d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15690h != null) {
            for (int i10 = 0; i10 < this.f15690h.size(); i10++) {
                SdtSDTCupon_Cupon sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) this.f15690h.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTCupon.Cupon", dVar, f10);
                sdtSDTCupon_Cupon.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtcupon", f10);
    }

    public void setgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Gxprops_sdtcupon(String str) {
        this.f15683a = (byte) 0;
        this.f15686d = str;
    }

    public void setgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Sdtcupon(h2.p pVar) {
        this.f15683a = (byte) 0;
        this.f15690h = pVar;
    }

    public void setgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Sdtcupon_SetNull() {
        this.f15690h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sd_SeleccionaCupon_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtcupon", this.f15686d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15690h != null) {
            this.f15690h.e0(kVar, "Sdtcupon", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.t();
    }

    public Sdtsd_SeleccionaCupon_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsd_SeleccionaCupon_Level_DetailSdt");
        this.f15690h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsd_SeleccionaCupon_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "Sdtsd_SeleccionaCupon_Level_DetailSdt");
        this.f15690h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtcupon", this.f15686d, false, false);
        h2.p pVar = this.f15690h;
        if (pVar != null) {
            AddObjectProperty("Sdtcupon", pVar, false, false);
        }
    }
}
