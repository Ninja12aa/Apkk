package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtListAccordion_Accordion extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9706k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9707a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9708b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9709c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9710d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9711e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9712f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9713g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9714h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9715i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9716j;

    public SdtListAccordion_Accordion() {
        this(new u0(SdtListAccordion_Accordion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9706k.get(str);
    }

    public String getgxTv_SdtListAccordion_Accordion_Content() {
        return this.f9715i;
    }

    public boolean getgxTv_SdtListAccordion_Accordion_Isactive() {
        return this.f9712f;
    }

    public String getgxTv_SdtListAccordion_Accordion_Title() {
        return this.f9716j;
    }

    public short getgxTv_SdtListAccordion_Accordion_Type() {
        return this.f9708b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9714h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9716j = "";
        this.f9707a = (byte) 1;
        this.f9715i = "";
        this.f9711e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9714h = false;
        this.f9711e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9710d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9711e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9709c = (short) 0;
                this.f9713g = false;
                if (d0.strcmp2(jVar.h0(), "Title")) {
                    this.f9716j = jVar.m0();
                    this.f9713g = true;
                    if (t02 > 0) {
                        this.f9709c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Content")) {
                    this.f9715i = jVar.m0();
                    this.f9713g = true;
                    if (t02 > 0) {
                        this.f9709c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Type")) {
                    this.f9708b = (short) getnumericvalue(jVar.m0());
                    this.f9713g = true;
                    if (t02 > 0) {
                        this.f9709c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isActive")) {
                    this.f9712f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9713g = true;
                    if (t02 > 0) {
                        this.f9709c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9713g) {
                    this.f9709c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9710d = (short) (this.f9710d + 1);
                if (this.f9709c == 0 || this.f9714h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9711e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9710d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtListAccordion_Accordion_Content(String str) {
        this.f9707a = (byte) 0;
        this.f9715i = str;
    }

    public void setgxTv_SdtListAccordion_Accordion_Isactive(boolean z10) {
        this.f9707a = (byte) 0;
        this.f9712f = z10;
    }

    public void setgxTv_SdtListAccordion_Accordion_Title(String str) {
        this.f9707a = (byte) 0;
        this.f9716j = str;
    }

    public void setgxTv_SdtListAccordion_Accordion_Type(short s10) {
        this.f9707a = (byte) 0;
        this.f9708b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ListAccordion.Accordion";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Title", this.f9716j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Content", this.f9715i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Type", d0.trim(d0.str(this.f9708b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isActive", d0.booltostr(this.f9712f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtListAccordion_Accordion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtListAccordion_Accordion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtListAccordion_Accordion(u0 u0Var) {
        super(u0Var, "SdtListAccordion_Accordion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Title", this.f9716j, false, false);
        AddObjectProperty("Content", this.f9715i, false, false);
        AddObjectProperty("Type", Short.valueOf(this.f9708b), false, false);
        AddObjectProperty("isActive", Boolean.valueOf(this.f9712f), false, false);
    }
}
