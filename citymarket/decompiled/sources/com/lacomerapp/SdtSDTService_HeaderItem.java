package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTService_HeaderItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13967k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13968a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13969b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13970c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13971d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13972e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13973f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13974g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13975h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13976i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13977j;

    public SdtSDTService_HeaderItem() {
        this(new u0(SdtSDTService_HeaderItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTService_HeaderItem_Key(dVar.k(PropertyTypeAPI.PROPERTY_KEY));
        setgxTv_SdtSDTService_HeaderItem_Value(dVar.k(PropertyTypeAPI.PROPERTY_VALUE));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13967k.get(str);
    }

    public String getgxTv_SdtSDTService_HeaderItem_Key() {
        return this.f13976i;
    }

    public byte getgxTv_SdtSDTService_HeaderItem_Key_N() {
        return this.f13968a;
    }

    public String getgxTv_SdtSDTService_HeaderItem_Value() {
        return this.f13977j;
    }

    public byte getgxTv_SdtSDTService_HeaderItem_Value_N() {
        return this.f13970c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13976i = "";
        this.f13968a = (byte) 1;
        this.f13969b = (byte) 1;
        this.f13977j = "";
        this.f13970c = (byte) 1;
        this.f13973f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13975h = false;
        this.f13973f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13972e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13973f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13971d = (short) 0;
                this.f13974g = false;
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_KEY)) {
                    this.f13976i = jVar.m0();
                    this.f13974g = true;
                    if (t02 > 0) {
                        this.f13971d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_VALUE)) {
                    this.f13977j = jVar.m0();
                    this.f13974g = true;
                    if (t02 > 0) {
                        this.f13971d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13974g) {
                    this.f13971d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13972e = (short) (this.f13972e + 1);
                if (this.f13971d == 0 || this.f13975h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13973f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13972e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b(PropertyTypeAPI.PROPERTY_KEY, d0.trim(this.f13976i));
        dVar.b(PropertyTypeAPI.PROPERTY_VALUE, d0.trim(this.f13977j));
    }

    public void setgxTv_SdtSDTService_HeaderItem_Key(String str) {
        this.f13968a = (byte) 0;
        this.f13969b = (byte) 0;
        this.f13976i = str;
    }

    public void setgxTv_SdtSDTService_HeaderItem_Value(String str) {
        this.f13970c = (byte) 0;
        this.f13969b = (byte) 0;
        this.f13977j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTService.HeaderItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(PropertyTypeAPI.PROPERTY_KEY, this.f13976i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_VALUE, this.f13977j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTService_HeaderItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTService_HeaderItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTService_HeaderItem(u0 u0Var) {
        super(u0Var, "SdtSDTService_HeaderItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f13968a != 1) {
            AddObjectProperty(PropertyTypeAPI.PROPERTY_KEY, this.f13976i, false, false);
        }
        if (this.f13970c != 1) {
            AddObjectProperty(PropertyTypeAPI.PROPERTY_VALUE, this.f13977j, false, false);
        }
    }
}
