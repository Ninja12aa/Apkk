package com.genexuscore.genexus.common;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.k;
import h2.s;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtRoute extends c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f8067n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8068a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8069b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8070c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8071d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f8072e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f8073f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8074g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8075h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8076i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8077j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8078k;

    /* renamed from: l, reason: collision with root package name */
    protected s f8079l;

    /* renamed from: m, reason: collision with root package name */
    protected b0 f8080m;

    public SdtRoute() {
        this(new u0(SdtRoute.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8067n.get(str);
    }

    public b0 getgxTv_SdtRoute_Advisorynotices() {
        if (this.f8080m == null) {
            this.f8080m = new b0(String.class, "internal", "");
        }
        this.f8069b = (byte) 0;
        this.f8068a = (byte) 0;
        return this.f8080m;
    }

    public boolean getgxTv_SdtRoute_Advisorynotices_IsNull() {
        return this.f8080m == null;
    }

    public byte getgxTv_SdtRoute_Advisorynotices_N() {
        return this.f8069b;
    }

    public BigDecimal getgxTv_SdtRoute_Distance() {
        return this.f8072e;
    }

    public BigDecimal getgxTv_SdtRoute_Expectedtraveltime() {
        return this.f8073f;
    }

    public s getgxTv_SdtRoute_Geoline() {
        return this.f8079l;
    }

    public String getgxTv_SdtRoute_Name() {
        return this.f8078k;
    }

    public String getgxTv_SdtRoute_Transporttype() {
        return this.f8074g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8078k = "";
        this.f8068a = (byte) 1;
        this.f8069b = (byte) 1;
        BigDecimal bigDecimal = k.f28513a;
        this.f8072e = bigDecimal;
        this.f8073f = bigDecimal;
        this.f8074g = "";
        this.f8079l = new s();
        this.f8075h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8077j = false;
        this.f8075h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8071d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8075h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8070c = (short) 0;
                this.f8076i = false;
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f8078k = jVar.m0();
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "advisoryNotices")) {
                    if (this.f8080m == null) {
                        this.f8080m = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8080m.T(jVar, "advisoryNotices", "advisoryNotice");
                    }
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "advisoryNotices")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "distance")) {
                    this.f8072e = k.f(jVar.m0());
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expectedTravelTime")) {
                    this.f8073f = k.f(jVar.m0());
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transportType")) {
                    this.f8074g = jVar.m0();
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "geoline")) {
                    this.f8079l = new s(jVar.m0());
                    this.f8076i = true;
                    if (t02 > 0) {
                        this.f8070c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8076i) {
                    this.f8070c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8071d = (short) (this.f8071d + 1);
                if (this.f8070c == 0 || this.f8077j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8075h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8071d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRoute_Advisorynotices(b0 b0Var) {
        this.f8069b = (byte) 0;
        this.f8068a = (byte) 0;
        this.f8080m = b0Var;
    }

    public void setgxTv_SdtRoute_Advisorynotices_SetNull() {
        this.f8069b = (byte) 1;
        this.f8080m = null;
    }

    public void setgxTv_SdtRoute_Distance(BigDecimal bigDecimal) {
        this.f8068a = (byte) 0;
        this.f8072e = bigDecimal;
    }

    public void setgxTv_SdtRoute_Expectedtraveltime(BigDecimal bigDecimal) {
        this.f8068a = (byte) 0;
        this.f8073f = bigDecimal;
    }

    public void setgxTv_SdtRoute_Geoline(s sVar) {
        this.f8068a = (byte) 0;
        this.f8079l = sVar;
    }

    public void setgxTv_SdtRoute_Name(String str) {
        this.f8068a = (byte) 0;
        this.f8078k = str;
    }

    public void setgxTv_SdtRoute_Transporttype(String str) {
        this.f8068a = (byte) 0;
        this.f8074g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Route";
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
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f8078k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8080m != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8080m.f0(kVar, "advisoryNotices", str3, "advisoryNotice", str3);
        }
        kVar.s("distance", d0.trim(d0.strNoRound(this.f8072e, 10, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("expectedTravelTime", d0.trim(d0.strNoRound(this.f8073f, 10, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("transportType", this.f8074g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("geoline", this.f8079l.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtRoute(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRoute");
        this.f8080m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRoute(u0 u0Var) {
        super(u0Var, "SdtRoute");
        this.f8080m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f8078k, false, false);
        b0 b0Var = this.f8080m;
        if (b0Var != null) {
            AddObjectProperty("advisoryNotices", b0Var, false, false);
        }
        AddObjectProperty("distance", this.f8072e, false, false);
        AddObjectProperty("expectedTravelTime", this.f8073f, false, false);
        AddObjectProperty("transportType", this.f8074g, false, false);
        AddObjectProperty("geoline", this.f8079l, false, false);
    }
}
