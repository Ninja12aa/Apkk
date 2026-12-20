package com.genexuscore.genexus.server;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtNotificationInfo extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8593j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8594a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8595b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8596c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8597d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8598e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8599f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8600g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8601h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8602i;

    public SdtNotificationInfo() {
        this(new u0(SdtNotificationInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8593j.get(str);
    }

    public String getgxTv_SdtNotificationInfo_Id() {
        return this.f8597d;
    }

    public String getgxTv_SdtNotificationInfo_Message() {
        return this.f8602i;
    }

    public String getgxTv_SdtNotificationInfo_Object() {
        return this.f8598e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8597d = "";
        this.f8594a = (byte) 1;
        this.f8598e = "";
        this.f8602i = "";
        this.f8599f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8601h = false;
        this.f8599f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8596c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8599f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8595b = (short) 0;
                this.f8600g = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f8597d = jVar.m0();
                    this.f8600g = true;
                    if (t02 > 0) {
                        this.f8595b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Object")) {
                    this.f8598e = jVar.m0();
                    this.f8600g = true;
                    if (t02 > 0) {
                        this.f8595b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Message")) {
                    this.f8602i = jVar.m0();
                    this.f8600g = true;
                    if (t02 > 0) {
                        this.f8595b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8600g) {
                    this.f8595b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8596c = (short) (this.f8596c + 1);
                if (this.f8595b == 0 || this.f8601h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8599f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8596c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtNotificationInfo_Id(String str) {
        this.f8594a = (byte) 0;
        this.f8597d = str;
    }

    public void setgxTv_SdtNotificationInfo_Message(String str) {
        this.f8594a = (byte) 0;
        this.f8602i = str;
    }

    public void setgxTv_SdtNotificationInfo_Object(String str) {
        this.f8594a = (byte) 0;
        this.f8598e = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "NotificationInfo";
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
        kVar.s("Id", this.f8597d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Object", this.f8598e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Message", this.f8602i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtNotificationInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtNotificationInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtNotificationInfo(u0 u0Var) {
        super(u0Var, "SdtNotificationInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f8597d, false, false);
        AddObjectProperty("Object", this.f8598e, false, false);
        AddObjectProperty("Message", this.f8602i, false, false);
    }
}
