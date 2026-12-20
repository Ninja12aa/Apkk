package com.genexuscore.genexus.common;

import com.genexus.SdtMessages_Message;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtDirections extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f7942k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f7943a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f7944b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f7945c;

    /* renamed from: d, reason: collision with root package name */
    protected short f7946d;

    /* renamed from: e, reason: collision with root package name */
    protected short f7947e;

    /* renamed from: f, reason: collision with root package name */
    protected String f7948f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f7949g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f7950h;

    /* renamed from: i, reason: collision with root package name */
    protected p f7951i;

    /* renamed from: j, reason: collision with root package name */
    protected p f7952j;

    public SdtDirections() {
        this(new u0(SdtDirections.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7942k.get(str);
    }

    public p getgxTv_SdtDirections_Messages() {
        if (this.f7952j == null) {
            this.f7952j = new p(SdtMessages_Message.class, "Message", "GeneXus", this.remoteHandle);
        }
        this.f7945c = (byte) 0;
        this.f7944b = (byte) 0;
        return this.f7952j;
    }

    public boolean getgxTv_SdtDirections_Messages_IsNull() {
        return this.f7952j == null;
    }

    public byte getgxTv_SdtDirections_Messages_N() {
        return this.f7945c;
    }

    public p getgxTv_SdtDirections_Routes() {
        if (this.f7951i == null) {
            this.f7951i = new p(SdtRoute.class, "Route", "GeneXus", this.remoteHandle);
        }
        this.f7943a = (byte) 0;
        this.f7944b = (byte) 0;
        return this.f7951i;
    }

    public boolean getgxTv_SdtDirections_Routes_IsNull() {
        return this.f7951i == null;
    }

    public byte getgxTv_SdtDirections_Routes_N() {
        return this.f7943a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7943a = (byte) 1;
        this.f7944b = (byte) 1;
        this.f7945c = (byte) 1;
        this.f7948f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f7950h = false;
        this.f7948f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7947e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7948f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7946d = (short) 0;
                this.f7949g = false;
                if (d0.strcmp2(jVar.h0(), "Routes")) {
                    if (this.f7951i == null) {
                        this.f7951i = new p(SdtRoute.class, "Route", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f7951i.T(jVar, "Routes", "Route");
                    }
                    this.f7949g = true;
                    if (t02 > 0) {
                        this.f7946d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Routes")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Messages")) {
                    if (this.f7952j == null) {
                        this.f7952j = new p(SdtMessages_Message.class, "Message", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f7952j.S(jVar, "Messages");
                    }
                    this.f7949g = true;
                    if (t02 > 0) {
                        this.f7946d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Messages")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f7949g) {
                    this.f7946d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7947e = (short) (this.f7947e + 1);
                if (this.f7946d == 0 || this.f7950h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7948f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7947e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtDirections_Messages(p pVar) {
        this.f7945c = (byte) 0;
        this.f7944b = (byte) 0;
        this.f7952j = pVar;
    }

    public void setgxTv_SdtDirections_Messages_SetNull() {
        this.f7945c = (byte) 1;
        this.f7952j = null;
    }

    public void setgxTv_SdtDirections_Routes(p pVar) {
        this.f7943a = (byte) 0;
        this.f7944b = (byte) 0;
        this.f7951i = pVar;
    }

    public void setgxTv_SdtDirections_Routes_SetNull() {
        this.f7943a = (byte) 1;
        this.f7951i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Directions";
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
        if (this.f7951i != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f7951i.f0(kVar, "Routes", str3, "Route", str3);
        }
        if (this.f7952j != null) {
            this.f7952j.e0(kVar, "Messages", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus", z10);
        }
        kVar.t();
    }

    public SdtDirections(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtDirections");
        this.f7951i = null;
        this.f7952j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtDirections(u0 u0Var) {
        super(u0Var, "SdtDirections");
        this.f7951i = null;
        this.f7952j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f7951i;
        if (pVar != null) {
            AddObjectProperty("Routes", pVar, false, false);
        }
        p pVar2 = this.f7952j;
        if (pVar2 != null) {
            AddObjectProperty("Messages", pVar2, false, false);
        }
    }
}
