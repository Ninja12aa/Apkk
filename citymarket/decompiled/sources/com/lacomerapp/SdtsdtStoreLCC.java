package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtStoreLCC extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected String B;
    protected String C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f16363a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16364b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16365c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16366d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16367e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f16368f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f16369g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f16370h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f16371i;

    /* renamed from: j, reason: collision with root package name */
    protected byte f16372j;

    /* renamed from: k, reason: collision with root package name */
    protected byte f16373k;

    /* renamed from: l, reason: collision with root package name */
    protected byte f16374l;

    /* renamed from: m, reason: collision with root package name */
    protected byte f16375m;

    /* renamed from: n, reason: collision with root package name */
    protected short f16376n;

    /* renamed from: o, reason: collision with root package name */
    protected short f16377o;

    /* renamed from: p, reason: collision with root package name */
    protected short f16378p;

    /* renamed from: q, reason: collision with root package name */
    protected long f16379q;

    /* renamed from: r, reason: collision with root package name */
    protected long f16380r;

    /* renamed from: s, reason: collision with root package name */
    protected long f16381s;

    /* renamed from: t, reason: collision with root package name */
    protected String f16382t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f16383u;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f16384v;

    /* renamed from: w, reason: collision with root package name */
    protected String f16385w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16386x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16387y;

    /* renamed from: z, reason: collision with root package name */
    protected String f16388z;

    public SdtsdtStoreLCC() {
        this(new u0(SdtsdtStoreLCC.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public String getgxTv_SdtsdtStoreLCC_Bonificacion() {
        return this.C;
    }

    public long getgxTv_SdtsdtStoreLCC_Carritoid() {
        return this.f16381s;
    }

    public byte getgxTv_SdtsdtStoreLCC_Carritoid_N() {
        return this.f16373k;
    }

    public long getgxTv_SdtsdtStoreLCC_Clienteid() {
        return this.f16379q;
    }

    public byte getgxTv_SdtsdtStoreLCC_Clienteid_N() {
        return this.f16365c;
    }

    public String getgxTv_SdtsdtStoreLCC_Deviceid() {
        return this.f16385w;
    }

    public byte getgxTv_SdtsdtStoreLCC_Deviceid_N() {
        return this.f16363a;
    }

    public String getgxTv_SdtsdtStoreLCC_Key() {
        return this.f16388z;
    }

    public byte getgxTv_SdtsdtStoreLCC_Key_N() {
        return this.f16369g;
    }

    public String getgxTv_SdtsdtStoreLCC_Monedero() {
        return this.f16387y;
    }

    public byte getgxTv_SdtsdtStoreLCC_Monedero_N() {
        return this.f16368f;
    }

    public String getgxTv_SdtsdtStoreLCC_Obj() {
        return this.A;
    }

    public byte getgxTv_SdtsdtStoreLCC_Obj_N() {
        return this.f16374l;
    }

    public long getgxTv_SdtsdtStoreLCC_Pedidoid() {
        return this.f16380r;
    }

    public byte getgxTv_SdtsdtStoreLCC_Pedidoid_N() {
        return this.f16366d;
    }

    public byte getgxTv_SdtsdtStoreLCC_Resp() {
        return this.f16370h;
    }

    public byte getgxTv_SdtsdtStoreLCC_Resp_N() {
        return this.f16371i;
    }

    public String getgxTv_SdtsdtStoreLCC_Ticket() {
        return this.f16386x;
    }

    public byte getgxTv_SdtsdtStoreLCC_Ticket_N() {
        return this.f16367e;
    }

    public short getgxTv_SdtsdtStoreLCC_Tipo() {
        return this.f16376n;
    }

    public byte getgxTv_SdtsdtStoreLCC_Tipo_N() {
        return this.f16372j;
    }

    public String getgxTv_SdtsdtStoreLCC_Tokenpago() {
        return this.B;
    }

    public byte getgxTv_SdtsdtStoreLCC_Tokenpago_N() {
        return this.f16375m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16384v = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16385w = "";
        this.f16363a = (byte) 1;
        this.f16364b = (byte) 1;
        this.f16365c = (byte) 1;
        this.f16366d = (byte) 1;
        this.f16386x = "";
        this.f16367e = (byte) 1;
        this.f16387y = "";
        this.f16368f = (byte) 1;
        this.f16388z = "";
        this.f16369g = (byte) 1;
        this.f16371i = (byte) 1;
        this.f16372j = (byte) 1;
        this.f16373k = (byte) 1;
        this.A = "";
        this.f16374l = (byte) 1;
        this.B = "";
        this.f16375m = (byte) 1;
        this.C = "";
        this.f16382t = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16384v = false;
        this.f16382t = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16378p = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16382t) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16377o = (short) 0;
                this.f16383u = false;
                if (d0.strcmp2(jVar.h0(), "DeviceId")) {
                    this.f16385w = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f16379q = getnumericvalue(jVar.m0());
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f16380r = getnumericvalue(jVar.m0());
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ticket")) {
                    this.f16386x = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f16387y = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_KEY)) {
                    this.f16388z = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Resp")) {
                    this.f16370h = (byte) getnumericvalue(jVar.m0());
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipo")) {
                    this.f16376n = (short) getnumericvalue(jVar.m0());
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f16381s = getnumericvalue(jVar.m0());
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Obj")) {
                    this.A = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TokenPago")) {
                    this.B = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Bonificacion")) {
                    this.C = jVar.m0();
                    this.f16383u = true;
                    if (t02 > 0) {
                        this.f16377o = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16383u) {
                    this.f16377o = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16378p = (short) (this.f16378p + 1);
                if (this.f16377o == 0 || this.f16384v) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16382t);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16378p * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtStoreLCC_Bonificacion(String str) {
        this.f16364b = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Carritoid(long j10) {
        this.f16373k = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16381s = j10;
    }

    public void setgxTv_SdtsdtStoreLCC_Clienteid(long j10) {
        this.f16365c = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16379q = j10;
    }

    public void setgxTv_SdtsdtStoreLCC_Deviceid(String str) {
        this.f16363a = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16385w = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Key(String str) {
        this.f16369g = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16388z = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Monedero(String str) {
        this.f16368f = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16387y = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Obj(String str) {
        this.f16374l = (byte) 0;
        this.f16364b = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Pedidoid(long j10) {
        this.f16366d = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16380r = j10;
    }

    public void setgxTv_SdtsdtStoreLCC_Resp(byte b10) {
        this.f16371i = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16370h = b10;
    }

    public void setgxTv_SdtsdtStoreLCC_Ticket(String str) {
        this.f16367e = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16386x = str;
    }

    public void setgxTv_SdtsdtStoreLCC_Tipo(short s10) {
        this.f16372j = (byte) 0;
        this.f16364b = (byte) 0;
        this.f16376n = s10;
    }

    public void setgxTv_SdtsdtStoreLCC_Tokenpago(String str) {
        this.f16375m = (byte) 0;
        this.f16364b = (byte) 0;
        this.B = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtStoreLCC";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("DeviceId", this.f16385w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteId", d0.trim(d0.str(this.f16379q, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f16380r, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Ticket", this.f16386x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", this.f16387y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_KEY, this.f16388z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Resp", d0.trim(d0.str(this.f16370h, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Tipo", d0.trim(d0.str(this.f16376n, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f16381s, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Obj", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TokenPago", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Bonificacion", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtStoreLCC(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtStoreLCC");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtStoreLCC(u0 u0Var) {
        super(u0Var, "SdtsdtStoreLCC");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f16363a != 1) {
            AddObjectProperty("DeviceId", this.f16385w, false, false);
        }
        if (this.f16365c != 1) {
            AddObjectProperty("ClienteId", Long.valueOf(this.f16379q), false, false);
        }
        if (this.f16366d != 1) {
            AddObjectProperty("PedidoId", Long.valueOf(this.f16380r), false, false);
        }
        if (this.f16367e != 1) {
            AddObjectProperty("Ticket", this.f16386x, false, false);
        }
        if (this.f16368f != 1) {
            AddObjectProperty("Monedero", this.f16387y, false, false);
        }
        if (this.f16369g != 1) {
            AddObjectProperty(PropertyTypeAPI.PROPERTY_KEY, this.f16388z, false, false);
        }
        if (this.f16371i != 1) {
            AddObjectProperty("Resp", Byte.valueOf(this.f16370h), false, false);
        }
        if (this.f16372j != 1) {
            AddObjectProperty("Tipo", Short.valueOf(this.f16376n), false, false);
        }
        if (this.f16373k != 1) {
            AddObjectProperty("CarritoId", Long.valueOf(this.f16381s), false, false);
        }
        if (this.f16374l != 1) {
            AddObjectProperty("Obj", this.A, false, false);
        }
        if (this.f16375m != 1) {
            AddObjectProperty("TokenPago", this.B, false, false);
        }
        AddObjectProperty("Bonificacion", this.C, false, false);
    }
}
