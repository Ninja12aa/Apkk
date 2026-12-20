package com.genexus;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.a1;
import h2.g;
import h2.u0;
import java.util.HashMap;
import l6.v;

/* loaded from: classes.dex */
public final class SdtMessages_Message extends c {

    /* renamed from: g, reason: collision with root package name */
    private static HashMap f6367g = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f6368a;

    /* renamed from: b, reason: collision with root package name */
    protected short f6369b;

    /* renamed from: c, reason: collision with root package name */
    protected short f6370c;

    /* renamed from: d, reason: collision with root package name */
    protected String f6371d;

    /* renamed from: e, reason: collision with root package name */
    protected String f6372e;

    /* renamed from: f, reason: collision with root package name */
    protected String f6373f;

    public SdtMessages_Message() {
        this(v.f30554b.h(SdtMessages_Message.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f6367g.get(str);
    }

    public String getgxTv_SdtMessages_Message_Description() {
        return this.f6373f;
    }

    public String getgxTv_SdtMessages_Message_Id() {
        return this.f6372e;
    }

    public byte getgxTv_SdtMessages_Message_Type() {
        return this.f6368a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f6372e = "";
        this.f6373f = "";
        this.f6371d = "";
    }

    public void k(Object obj) {
        v.f30568p.a(this, obj);
    }

    public void l(a1 a1Var) {
        setgxTv_SdtMessages_Message_Id(a1Var.b());
        setgxTv_SdtMessages_Message_Type(a1Var.c());
        setgxTv_SdtMessages_Message_Description(a1Var.a());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f6371d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f6370c = (short) 0;
        while (true) {
            if ((g.t2(jVar.i0(), this.f6371d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f6369b = (short) 0;
                if (g.u2(jVar.h0(), "Id")) {
                    this.f6372e = jVar.m0();
                    if (t02 > 0) {
                        this.f6369b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "Type")) {
                    this.f6368a = (byte) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6369b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "Description")) {
                    this.f6373f = jVar.m0();
                    if (t02 > 0) {
                        this.f6369b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                this.f6370c = (short) (this.f6370c + 1);
                if (this.f6369b == 0) {
                    this.context.v(this.context.s() + "Error reading " + this.f6371d + g.v1());
                    this.context.v(this.context.s() + "Message: " + jVar.v0());
                    t02 = (short) (this.f6370c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMessages_Message_Description(String str) {
        this.f6373f = str;
    }

    public void setgxTv_SdtMessages_Message_Id(String str) {
        this.f6372e = str;
    }

    public void setgxTv_SdtMessages_Message_Type(byte b10) {
        this.f6368a = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (g.t2("", str) == 0) {
            str = "Message";
        }
        kVar.y(str);
        if (g.t2(g.e1(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = g.W1(str2, g.f1(str2) - 10);
        }
        kVar.s("Id", g.d2(this.f6372e));
        if (g.t2(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Type", g.E2(g.k2(this.f6368a, 2, 0)));
        if (g.t2(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", g.d2(this.f6373f));
        if (g.t2(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtMessages_Message(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMessages_Message");
    }

    public void tojson(boolean z10) {
        AddObjectProperty("Id", (Object) this.f6372e, false);
        AddObjectProperty("Type", this.f6368a, false);
        AddObjectProperty("Description", (Object) this.f6373f, false);
    }

    public SdtMessages_Message(u0 u0Var) {
        super(u0Var, "SdtMessages_Message");
    }

    public SdtMessages_Message(a1 a1Var) {
        this();
        l(a1Var);
    }
}
