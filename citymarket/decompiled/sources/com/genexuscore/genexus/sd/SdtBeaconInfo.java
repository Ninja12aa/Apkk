package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SdtBeaconInfo extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8146j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8147a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8148b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8149c;

    /* renamed from: d, reason: collision with root package name */
    protected int f8150d;

    /* renamed from: e, reason: collision with root package name */
    protected int f8151e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8152f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8153g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8154h;

    /* renamed from: i, reason: collision with root package name */
    protected UUID f8155i;

    public SdtBeaconInfo() {
        this(new u0(SdtBeaconInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8146j.get(str);
    }

    public int getgxTv_SdtBeaconInfo_Groupid() {
        return this.f8150d;
    }

    public int getgxTv_SdtBeaconInfo_Id() {
        return this.f8151e;
    }

    public UUID getgxTv_SdtBeaconInfo_Uuid() {
        return this.f8155i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8154h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8155i = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f8147a = (byte) 1;
        this.f8152f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8154h = false;
        this.f8152f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8149c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8152f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8148b = (short) 0;
                this.f8153g = false;
                if (d0.strcmp2(jVar.h0(), "UUID")) {
                    this.f8155i = d0.strToGuid(jVar.m0());
                    this.f8153g = true;
                    if (t02 > 0) {
                        this.f8148b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "GroupId")) {
                    this.f8150d = (int) getnumericvalue(jVar.m0());
                    this.f8153g = true;
                    if (t02 > 0) {
                        this.f8148b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f8151e = (int) getnumericvalue(jVar.m0());
                    this.f8153g = true;
                    if (t02 > 0) {
                        this.f8148b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8153g) {
                    this.f8148b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8149c = (short) (this.f8149c + 1);
                if (this.f8148b == 0 || this.f8154h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8152f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8149c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtBeaconInfo_Groupid(int i10) {
        this.f8147a = (byte) 0;
        this.f8150d = i10;
    }

    public void setgxTv_SdtBeaconInfo_Id(int i10) {
        this.f8147a = (byte) 0;
        this.f8151e = i10;
    }

    public void setgxTv_SdtBeaconInfo_Uuid(UUID uuid) {
        this.f8147a = (byte) 0;
        this.f8155i = uuid;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtBeaconInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtBeaconInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "BeaconInfo";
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
        kVar.s("UUID", this.f8155i.toString());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("GroupId", d0.trim(d0.str(this.f8150d, 5, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Id", d0.trim(d0.str(this.f8151e, 5, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtBeaconInfo(u0 u0Var) {
        super(u0Var, "SdtBeaconInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("UUID", this.f8155i, false, false);
        AddObjectProperty("GroupId", Integer.valueOf(this.f8150d), false, false);
        AddObjectProperty("Id", Integer.valueOf(this.f8151e), false, false);
    }
}
