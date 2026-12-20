package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtSDTListaAccord_SDTListaAccordItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12953m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12954a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12955b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12956c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12957d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12958e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12959f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12960g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12961h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12962i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12963j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12964k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f12965l;

    public SdtSDTListaAccord_SDTListaAccordItem() {
        this(new u0(SdtSDTListaAccord_SDTListaAccordItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Key((short) d0.lval(dVar.k(PropertyTypeAPI.PROPERTY_KEY)));
        setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo((short) d0.lval(dVar.k("tipo")));
        setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion(dVar.k("descripcion"));
        List<b2.d> list = (List) dVar.a("listAtributos");
        if (list != null) {
            this.f12965l = getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos();
            for (b2.d dVar2 : list) {
                SdtSDTAtributo_SDTAtributoItem sdtSDTAtributo_SDTAtributoItem = new SdtSDTAtributo_SDTAtributoItem();
                sdtSDTAtributo_SDTAtributoItem.entitytosdt(dVar2);
                this.f12965l.add(sdtSDTAtributo_SDTAtributoItem);
            }
        }
        setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable(d0.boolval(dVar.k("collapsable")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12953m.get(str);
    }

    public boolean getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable() {
        return this.f12961h;
    }

    public String getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion() {
        return this.f12964k;
    }

    public short getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Key() {
        return this.f12956c;
    }

    public h2.p getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos() {
        if (this.f12965l == null) {
            this.f12965l = new h2.p(SdtSDTAtributo_SDTAtributoItem.class, "SDTAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12955b = (byte) 0;
        this.f12954a = (byte) 0;
        return this.f12965l;
    }

    public boolean getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos_IsNull() {
        return this.f12965l == null;
    }

    public byte getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos_N() {
        return this.f12955b;
    }

    public short getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo() {
        return this.f12957d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12963j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12954a = (byte) 1;
        this.f12964k = "";
        this.f12955b = (byte) 1;
        this.f12960g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12963j = false;
        this.f12960g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12959f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12960g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12958e = (short) 0;
                this.f12962i = false;
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_KEY)) {
                    this.f12956c = (short) getnumericvalue(jVar.m0());
                    this.f12962i = true;
                    if (t02 > 0) {
                        this.f12958e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f12957d = (short) getnumericvalue(jVar.m0());
                    this.f12962i = true;
                    if (t02 > 0) {
                        this.f12958e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12964k = jVar.m0();
                    this.f12962i = true;
                    if (t02 > 0) {
                        this.f12958e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listAtributos")) {
                    if (this.f12965l == null) {
                        this.f12965l = new h2.p(SdtSDTAtributo_SDTAtributoItem.class, "SDTAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12965l.S(jVar, "listAtributos");
                    }
                    this.f12962i = true;
                    if (t02 > 0) {
                        this.f12958e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listAtributos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "collapsable")) {
                    this.f12961h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12962i = true;
                    if (t02 > 0) {
                        this.f12958e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12962i) {
                    this.f12958e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12959f = (short) (this.f12959f + 1);
                if (this.f12958e == 0 || this.f12963j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12960g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12959f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b(PropertyTypeAPI.PROPERTY_KEY, d0.trim(d0.str(this.f12956c, 4, 0)));
        dVar.b("tipo", d0.trim(d0.str(this.f12957d, 4, 0)));
        dVar.b("descripcion", d0.trim(this.f12964k));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f12965l != null) {
            for (int i10 = 0; i10 < this.f12965l.size(); i10++) {
                SdtSDTAtributo_SDTAtributoItem sdtSDTAtributo_SDTAtributoItem = (SdtSDTAtributo_SDTAtributoItem) this.f12965l.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTAtributo.SDTAtributoItem", dVar, f10);
                sdtSDTAtributo_SDTAtributoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("listAtributos", f10);
        dVar.b("collapsable", d0.trim(d0.booltostr(this.f12961h)));
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable(boolean z10) {
        this.f12954a = (byte) 0;
        this.f12961h = z10;
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion(String str) {
        this.f12954a = (byte) 0;
        this.f12964k = str;
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Key(short s10) {
        this.f12954a = (byte) 0;
        this.f12956c = s10;
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos(h2.p pVar) {
        this.f12955b = (byte) 0;
        this.f12954a = (byte) 0;
        this.f12965l = pVar;
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos_SetNull() {
        this.f12955b = (byte) 1;
        this.f12965l = null;
    }

    public void setgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(short s10) {
        this.f12954a = (byte) 0;
        this.f12957d = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTListaAccord.SDTListaAccordItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(PropertyTypeAPI.PROPERTY_KEY, d0.trim(d0.str(this.f12956c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", d0.trim(d0.str(this.f12957d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12964k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12965l != null) {
            this.f12965l.e0(kVar, "listAtributos", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.s("collapsable", d0.booltostr(this.f12961h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTListaAccord_SDTListaAccordItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTListaAccord_SDTListaAccordItem");
        this.f12965l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTListaAccord_SDTListaAccordItem(u0 u0Var) {
        super(u0Var, "SdtSDTListaAccord_SDTListaAccordItem");
        this.f12965l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(PropertyTypeAPI.PROPERTY_KEY, Short.valueOf(this.f12956c), false, false);
        AddObjectProperty("tipo", Short.valueOf(this.f12957d), false, false);
        AddObjectProperty("descripcion", this.f12964k, false, false);
        h2.p pVar = this.f12965l;
        if (pVar != null) {
            AddObjectProperty("listAtributos", pVar, false, false);
        }
        AddObjectProperty("collapsable", Boolean.valueOf(this.f12961h), false, false);
    }
}
