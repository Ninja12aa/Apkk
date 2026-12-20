package com.lacomerapp;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails_result extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f8881x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8882a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8883b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8884c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8885d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8886e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8887f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f8888g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8889h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8890i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8891j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8892k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8893l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8894m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8895n;

    /* renamed from: o, reason: collision with root package name */
    protected String f8896o;

    /* renamed from: p, reason: collision with root package name */
    protected String f8897p;

    /* renamed from: q, reason: collision with root package name */
    protected String f8898q;

    /* renamed from: r, reason: collision with root package name */
    protected String f8899r;

    /* renamed from: s, reason: collision with root package name */
    protected String f8900s;

    /* renamed from: t, reason: collision with root package name */
    protected String f8901t;

    /* renamed from: u, reason: collision with root package name */
    protected b0 f8902u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f8903v;

    /* renamed from: w, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result_geometry f8904w;

    public SdtAPIPlaceDetails_result() {
        this(new u0(SdtAPIPlaceDetails_result.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8881x.get(str);
    }

    public h2.p getgxTv_SdtAPIPlaceDetails_result_Address_components() {
        if (this.f8903v == null) {
            this.f8903v = new h2.p(SdtAPIPlaceDetails_result_address_componentsItem.class, "APIPlaceDetails.result.address_componentsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8882a = (byte) 0;
        this.f8883b = (byte) 0;
        return this.f8903v;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_Address_components_IsNull() {
        return this.f8903v == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_Address_components_N() {
        return this.f8882a;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Adr_address() {
        return this.f8892k;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Formatted_address() {
        return this.f8893l;
    }

    public SdtAPIPlaceDetails_result_geometry getgxTv_SdtAPIPlaceDetails_result_Geometry() {
        if (this.f8904w == null) {
            this.f8904w = new SdtAPIPlaceDetails_result_geometry(this.remoteHandle, this.context);
        }
        this.f8884c = (byte) 0;
        this.f8883b = (byte) 0;
        return this.f8904w;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_Geometry_IsNull() {
        return this.f8904w == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_Geometry_N() {
        return this.f8884c;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Icon() {
        return this.f8894m;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Id() {
        return this.f8895n;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Name() {
        return this.f8896o;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Place_id() {
        return this.f8897p;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Reference() {
        return this.f8898q;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Scope() {
        return this.f8899r;
    }

    public b0 getgxTv_SdtAPIPlaceDetails_result_Types() {
        if (this.f8902u == null) {
            this.f8902u = new b0(String.class, "internal", "");
        }
        this.f8885d = (byte) 0;
        this.f8883b = (byte) 0;
        return this.f8902u;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_Types_IsNull() {
        return this.f8902u == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_Types_N() {
        return this.f8885d;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Url() {
        return this.f8900s;
    }

    public BigDecimal getgxTv_SdtAPIPlaceDetails_result_Utc_offset() {
        return this.f8888g;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_Vicinity() {
        return this.f8901t;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8882a = (byte) 1;
        this.f8883b = (byte) 1;
        this.f8892k = "";
        this.f8893l = "";
        this.f8884c = (byte) 1;
        this.f8894m = "";
        this.f8895n = "";
        this.f8896o = "";
        this.f8897p = "";
        this.f8898q = "";
        this.f8899r = "";
        this.f8885d = (byte) 1;
        this.f8900s = "";
        this.f8888g = h2.k.f28513a;
        this.f8901t = "";
        this.f8889h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8891j = false;
        this.f8889h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8887f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8889h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8886e = (short) 0;
                this.f8890i = false;
                if (d0.strcmp2(jVar.h0(), "address_components")) {
                    if (this.f8903v == null) {
                        this.f8903v = new h2.p(SdtAPIPlaceDetails_result_address_componentsItem.class, "APIPlaceDetails.result.address_componentsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8903v.T(jVar, "address_components", "address_componentsItem");
                    }
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "address_components")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "adr_address")) {
                    this.f8892k = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "formatted_address")) {
                    this.f8893l = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "geometry")) {
                    if (this.f8904w == null) {
                        this.f8904w = new SdtAPIPlaceDetails_result_geometry(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8904w.readxml(jVar, "geometry");
                    this.f8890i = true;
                    if (readxml > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "icon")) {
                    this.f8894m = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f8895n = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f8896o = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "place_id")) {
                    this.f8897p = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f8898q = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "scope")) {
                    this.f8899r = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "types")) {
                    if (this.f8902u == null) {
                        this.f8902u = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8902u.T(jVar, "types", "Item");
                    }
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "types")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), ImagesContract.URL)) {
                    this.f8900s = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "utc_offset")) {
                    this.f8888g = h2.k.f(jVar.m0());
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vicinity")) {
                    this.f8901t = jVar.m0();
                    this.f8890i = true;
                    if (t02 > 0) {
                        this.f8886e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8890i) {
                    this.f8886e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8887f = (short) (this.f8887f + 1);
                if (this.f8886e == 0 || this.f8891j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8889h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8887f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Address_components(h2.p pVar) {
        this.f8882a = (byte) 0;
        this.f8883b = (byte) 0;
        this.f8903v = pVar;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Address_components_SetNull() {
        this.f8882a = (byte) 1;
        this.f8903v = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Adr_address(String str) {
        this.f8883b = (byte) 0;
        this.f8892k = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Formatted_address(String str) {
        this.f8883b = (byte) 0;
        this.f8893l = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Geometry(SdtAPIPlaceDetails_result_geometry sdtAPIPlaceDetails_result_geometry) {
        this.f8884c = (byte) 0;
        this.f8883b = (byte) 0;
        this.f8904w = sdtAPIPlaceDetails_result_geometry;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Geometry_SetNull() {
        this.f8884c = (byte) 1;
        this.f8904w = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Icon(String str) {
        this.f8883b = (byte) 0;
        this.f8894m = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Id(String str) {
        this.f8883b = (byte) 0;
        this.f8895n = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Name(String str) {
        this.f8883b = (byte) 0;
        this.f8896o = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Place_id(String str) {
        this.f8883b = (byte) 0;
        this.f8897p = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Reference(String str) {
        this.f8883b = (byte) 0;
        this.f8898q = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Scope(String str) {
        this.f8883b = (byte) 0;
        this.f8899r = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Types(b0 b0Var) {
        this.f8885d = (byte) 0;
        this.f8883b = (byte) 0;
        this.f8902u = b0Var;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Types_SetNull() {
        this.f8885d = (byte) 1;
        this.f8902u = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Url(String str) {
        this.f8883b = (byte) 0;
        this.f8900s = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Utc_offset(BigDecimal bigDecimal) {
        this.f8883b = (byte) 0;
        this.f8888g = bigDecimal;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_Vicinity(String str) {
        this.f8883b = (byte) 0;
        this.f8901t = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIPlaceDetails_result(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails_result");
        this.f8902u = null;
        this.f8903v = null;
        this.f8904w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails.result";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f8903v != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8903v.f0(kVar, "address_components", str3, "address_componentsItem", str3);
        }
        kVar.s("adr_address", this.f8892k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("formatted_address", this.f8893l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8904w != null) {
            this.f8904w.writexml(kVar, "geometry", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("icon", this.f8894m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f8895n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f8896o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("place_id", this.f8897p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", this.f8898q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("scope", this.f8899r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8902u != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8902u.f0(kVar, "types", str4, "Item", str4);
        }
        kVar.s(ImagesContract.URL, this.f8900s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("utc_offset", d0.trim(d0.strNoRound(this.f8888g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vicinity", this.f8901t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails_result(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails_result");
        this.f8902u = null;
        this.f8903v = null;
        this.f8904w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f8903v;
        if (pVar != null) {
            AddObjectProperty("address_components", pVar, false, false);
        }
        AddObjectProperty("adr_address", this.f8892k, false, false);
        AddObjectProperty("formatted_address", this.f8893l, false, false);
        SdtAPIPlaceDetails_result_geometry sdtAPIPlaceDetails_result_geometry = this.f8904w;
        if (sdtAPIPlaceDetails_result_geometry != null) {
            AddObjectProperty("geometry", sdtAPIPlaceDetails_result_geometry, false, false);
        }
        AddObjectProperty("icon", this.f8894m, false, false);
        AddObjectProperty("id", this.f8895n, false, false);
        AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f8896o, false, false);
        AddObjectProperty("place_id", this.f8897p, false, false);
        AddObjectProperty("reference", this.f8898q, false, false);
        AddObjectProperty("scope", this.f8899r, false, false);
        b0 b0Var = this.f8902u;
        if (b0Var != null) {
            AddObjectProperty("types", b0Var, false, false);
        }
        AddObjectProperty(ImagesContract.URL, this.f8900s, false, false);
        AddObjectProperty("utc_offset", this.f8888g, false, false);
        AddObjectProperty("vicinity", this.f8901t, false, false);
    }
}
