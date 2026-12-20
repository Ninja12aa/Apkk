package com.genexuscore.genexus.common;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.genexuscore.genexus.common.notifications.SdtConfigurationProperty;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.p;
import h2.s;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtDirectionsRequestParameters extends c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f7953t;

    /* renamed from: a, reason: collision with root package name */
    protected byte f7954a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f7955b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f7956c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f7957d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f7958e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f7959f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f7960g;

    /* renamed from: h, reason: collision with root package name */
    protected short f7961h;

    /* renamed from: i, reason: collision with root package name */
    protected short f7962i;

    /* renamed from: j, reason: collision with root package name */
    protected String f7963j;

    /* renamed from: k, reason: collision with root package name */
    protected String f7964k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f7965l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f7966m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f7967n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f7968o;

    /* renamed from: p, reason: collision with root package name */
    protected s f7969p;

    /* renamed from: q, reason: collision with root package name */
    protected s f7970q;

    /* renamed from: r, reason: collision with root package name */
    protected b0 f7971r;

    /* renamed from: s, reason: collision with root package name */
    protected p f7972s;

    static {
        HashMap hashMap = new HashMap();
        f7953t = hashMap;
        hashMap.put("sourceLocation", "Sourcelocation");
        f7953t.put("destinationLocation", "Destinationlocation");
        f7953t.put("transportType", "Transporttype");
        f7953t.put("requestAlternateRoutes", "Requestalternateroutes");
    }

    public SdtDirectionsRequestParameters() {
        this(new u0(SdtDirectionsRequestParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7953t.get(str);
    }

    public p getgxTv_SdtDirectionsRequestParameters_Additionalparameters() {
        if (this.f7972s == null) {
            this.f7972s = new p(SdtConfigurationProperty.class, "ConfigurationProperty", "GeneXus", this.remoteHandle);
        }
        this.f7960g = (byte) 0;
        this.f7955b = (byte) 0;
        return this.f7972s;
    }

    public boolean getgxTv_SdtDirectionsRequestParameters_Additionalparameters_IsNull() {
        return this.f7972s == null;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Additionalparameters_N() {
        return this.f7960g;
    }

    public s getgxTv_SdtDirectionsRequestParameters_Destinationlocation() {
        return this.f7970q;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Destinationlocation_N() {
        return this.f7956c;
    }

    public boolean getgxTv_SdtDirectionsRequestParameters_Optimizewaypoints() {
        return this.f7965l;
    }

    public boolean getgxTv_SdtDirectionsRequestParameters_Requestalternateroutes() {
        return this.f7966m;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Requestalternateroutes_N() {
        return this.f7959f;
    }

    public s getgxTv_SdtDirectionsRequestParameters_Sourcelocation() {
        return this.f7969p;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Sourcelocation_N() {
        return this.f7954a;
    }

    public String getgxTv_SdtDirectionsRequestParameters_Transporttype() {
        return this.f7963j;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Transporttype_N() {
        return this.f7958e;
    }

    public b0 getgxTv_SdtDirectionsRequestParameters_Waypoints() {
        if (this.f7971r == null) {
            this.f7971r = new b0(s.class, "internal", "");
        }
        this.f7957d = (byte) 0;
        this.f7955b = (byte) 0;
        return this.f7971r;
    }

    public boolean getgxTv_SdtDirectionsRequestParameters_Waypoints_IsNull() {
        return this.f7971r == null;
    }

    public byte getgxTv_SdtDirectionsRequestParameters_Waypoints_N() {
        return this.f7957d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7969p = new s();
        this.f7954a = (byte) 1;
        this.f7955b = (byte) 1;
        this.f7970q = new s();
        this.f7956c = (byte) 1;
        this.f7957d = (byte) 1;
        this.f7963j = "";
        this.f7958e = (byte) 1;
        this.f7959f = (byte) 1;
        this.f7960g = (byte) 1;
        this.f7964k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f7968o = false;
        this.f7964k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7962i = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7964k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7961h = (short) 0;
                this.f7967n = false;
                if (d0.strcmp2(jVar.h0(), "sourceLocation")) {
                    this.f7969p = new s(jVar.m0());
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "destinationLocation")) {
                    this.f7970q = new s(jVar.m0());
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "waypoints")) {
                    if (this.f7971r == null) {
                        this.f7971r = new b0(s.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f7971r.T(jVar, "waypoints", "waypoint");
                    }
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "waypoints")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "optimizeWaypoints")) {
                    this.f7965l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transportType")) {
                    this.f7963j = jVar.m0();
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requestAlternateRoutes")) {
                    this.f7966m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "additionalParameters")) {
                    if (this.f7972s == null) {
                        this.f7972s = new p(SdtConfigurationProperty.class, "ConfigurationProperty", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f7972s.T(jVar, "additionalParameters", "parameter");
                    }
                    this.f7967n = true;
                    if (t02 > 0) {
                        this.f7961h = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "additionalParameters")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f7967n) {
                    this.f7961h = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7962i = (short) (this.f7962i + 1);
                if (this.f7961h == 0 || this.f7968o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7964k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7962i * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Additionalparameters(p pVar) {
        this.f7960g = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7972s = pVar;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Additionalparameters_SetNull() {
        this.f7960g = (byte) 1;
        this.f7972s = null;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Destinationlocation(s sVar) {
        this.f7956c = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7970q = sVar;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Optimizewaypoints(boolean z10) {
        this.f7955b = (byte) 0;
        this.f7965l = z10;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Requestalternateroutes(boolean z10) {
        this.f7959f = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7966m = z10;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Sourcelocation(s sVar) {
        this.f7954a = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7969p = sVar;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Transporttype(String str) {
        this.f7958e = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7963j = str;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Waypoints(b0 b0Var) {
        this.f7957d = (byte) 0;
        this.f7955b = (byte) 0;
        this.f7971r = b0Var;
    }

    public void setgxTv_SdtDirectionsRequestParameters_Waypoints_SetNull() {
        this.f7957d = (byte) 1;
        this.f7971r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "DirectionsRequestParameters";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("sourceLocation", this.f7969p.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("destinationLocation", this.f7970q.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f7971r != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f7971r.f0(kVar, "waypoints", str3, "waypoint", str3);
        }
        kVar.s("optimizeWaypoints", d0.booltostr(this.f7965l));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("transportType", this.f7963j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("requestAlternateRoutes", d0.booltostr(this.f7966m));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f7972s != null) {
            String str4 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f7972s.f0(kVar, "additionalParameters", str4, "parameter", str4);
        }
        kVar.t();
    }

    public SdtDirectionsRequestParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtDirectionsRequestParameters");
        this.f7971r = null;
        this.f7972s = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtDirectionsRequestParameters(u0 u0Var) {
        super(u0Var, "SdtDirectionsRequestParameters");
        this.f7971r = null;
        this.f7972s = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f7954a != 1) {
            AddObjectProperty("sourceLocation", this.f7969p, false, false);
        }
        if (this.f7956c != 1) {
            AddObjectProperty("destinationLocation", this.f7970q, false, false);
        }
        b0 b0Var = this.f7971r;
        if (b0Var != null) {
            AddObjectProperty("waypoints", b0Var, false, false);
        }
        AddObjectProperty("optimizeWaypoints", Boolean.valueOf(this.f7965l), false, false);
        if (this.f7958e != 1) {
            AddObjectProperty("transportType", this.f7963j, false, false);
        }
        if (this.f7959f != 1) {
            AddObjectProperty("requestAlternateRoutes", Boolean.valueOf(this.f7966m), false, false);
        }
        p pVar = this.f7972s;
        if (pVar != null) {
            AddObjectProperty("additionalParameters", pVar, false, false);
        }
    }
}
