package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTAutocompleteDir_SDTAutocompleteItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12334k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12335a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12336b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12337c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12338d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12339e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12340f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12341g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12342h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12343i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12344j;

    public SdtSDTAutocompleteDir_SDTAutocompleteItem() {
        this(new u0(SdtSDTAutocompleteDir_SDTAutocompleteItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12334k.get(str);
    }

    public String getgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Description() {
        return this.f12344j;
    }

    public String getgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Id() {
        return this.f12343i;
    }

    public String getgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Place_id() {
        return this.f12342h;
    }

    public String getgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Reference() {
        return this.f12341g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12341g = "";
        this.f12335a = (byte) 1;
        this.f12342h = "";
        this.f12343i = "";
        this.f12344j = "";
        this.f12338d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12340f = false;
        this.f12338d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12337c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12338d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12336b = (short) 0;
                this.f12339e = false;
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f12341g = jVar.m0();
                    this.f12339e = true;
                    if (t02 > 0) {
                        this.f12336b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "place_id")) {
                    this.f12342h = jVar.m0();
                    this.f12339e = true;
                    if (t02 > 0) {
                        this.f12336b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f12343i = jVar.m0();
                    this.f12339e = true;
                    if (t02 > 0) {
                        this.f12336b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "description")) {
                    this.f12344j = jVar.m0();
                    this.f12339e = true;
                    if (t02 > 0) {
                        this.f12336b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12339e) {
                    this.f12336b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12337c = (short) (this.f12337c + 1);
                if (this.f12336b == 0 || this.f12340f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12338d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12337c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("reference", d0.trim(this.f12341g));
        dVar.b("place_id", d0.trim(this.f12342h));
        dVar.b("id", d0.trim(this.f12343i));
        dVar.b("description", d0.trim(this.f12344j));
    }

    public void setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Description(String str) {
        this.f12335a = (byte) 0;
        this.f12344j = str;
    }

    public void setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Id(String str) {
        this.f12335a = (byte) 0;
        this.f12343i = str;
    }

    public void setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Place_id(String str) {
        this.f12335a = (byte) 0;
        this.f12342h = str;
    }

    public void setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Reference(String str) {
        this.f12335a = (byte) 0;
        this.f12341g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTAutocompleteDir.SDTAutocompleteItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("reference", this.f12341g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("place_id", this.f12342h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f12343i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("description", this.f12344j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTAutocompleteDir_SDTAutocompleteItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTAutocompleteDir_SDTAutocompleteItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTAutocompleteDir_SDTAutocompleteItem(u0 u0Var) {
        super(u0Var, "SdtSDTAutocompleteDir_SDTAutocompleteItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("reference", this.f12341g, false, false);
        AddObjectProperty("place_id", this.f12342h, false, false);
        AddObjectProperty("id", this.f12343i, false, false);
        AddObjectProperty("description", this.f12344j, false, false);
    }
}
