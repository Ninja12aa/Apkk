package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_contieneVinos extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13396i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13397a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13398b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13399c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13400d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13401e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13402f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13403g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13404h;

    public SdtSDTPromociones_contieneVinos() {
        this(new u0(SdtSDTPromociones_contieneVinos.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13396i.get(str);
    }

    public byte getgxTv_SdtSDTPromociones_contieneVinos_Contienevinos() {
        return this.f13397a;
    }

    public String getgxTv_SdtSDTPromociones_contieneVinos_Mensaje() {
        return this.f13404h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13403g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13398b = (byte) 1;
        this.f13404h = "";
        this.f13401e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13403g = false;
        this.f13401e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13400d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13401e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13399c = (short) 0;
                this.f13402f = false;
                if (d0.strcmp2(jVar.h0(), "contieneVinos")) {
                    this.f13397a = (byte) getnumericvalue(jVar.m0());
                    this.f13402f = true;
                    if (t02 > 0) {
                        this.f13399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13404h = jVar.m0();
                    this.f13402f = true;
                    if (t02 > 0) {
                        this.f13399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13402f) {
                    this.f13399c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13400d = (short) (this.f13400d + 1);
                if (this.f13399c == 0 || this.f13403g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13401e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13400d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_contieneVinos_Contienevinos(byte b10) {
        this.f13398b = (byte) 0;
        this.f13397a = b10;
    }

    public void setgxTv_SdtSDTPromociones_contieneVinos_Mensaje(String str) {
        this.f13398b = (byte) 0;
        this.f13404h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTPromociones_contieneVinos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_contieneVinos");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.contieneVinos";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("contieneVinos", d0.trim(d0.str(this.f13397a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f13404h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_contieneVinos(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_contieneVinos");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("contieneVinos", Byte.valueOf(this.f13397a), false, false);
        AddObjectProperty("mensaje", this.f13404h, false, false);
    }
}
