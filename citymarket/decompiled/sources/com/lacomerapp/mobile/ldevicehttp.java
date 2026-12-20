package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexuscore.genexus.common.SdtRuntime;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.SdtsdtHeader_sdtHeaderItem;
import com.lacomerapp.SdtsdtTokenDevice;
import com.lacomerapp.cloudflarerayid;
import com.lacomerapp.ldevice_ipv3;
import com.lacomerapp.tokendevicefromstring;
import h2.d0;
import h2.p;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class ldevicehttp extends y implements g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private short[] H;
    private String[] I;
    private int[] J;
    private String[] K;
    private String[] L;
    private String[] M;
    private String[] N;
    private s6.c O;
    private p P;
    private SdtsdtTokenDevice Q;
    private SdtsdtTokenDevice R;
    private SdtsdtTokenDevice[] S;

    /* renamed from: i, reason: collision with root package name */
    private byte f19140i;

    /* renamed from: j, reason: collision with root package name */
    private short f19141j;

    /* renamed from: k, reason: collision with root package name */
    private short f19142k;

    /* renamed from: l, reason: collision with root package name */
    private short f19143l;

    /* renamed from: m, reason: collision with root package name */
    private int f19144m;

    /* renamed from: n, reason: collision with root package name */
    private int f19145n;

    /* renamed from: o, reason: collision with root package name */
    private String f19146o;

    /* renamed from: p, reason: collision with root package name */
    private String f19147p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f19148q;

    /* renamed from: r, reason: collision with root package name */
    private String f19149r;

    /* renamed from: s, reason: collision with root package name */
    private String f19150s;

    /* renamed from: t, reason: collision with root package name */
    private String f19151t;

    /* renamed from: u, reason: collision with root package name */
    private String f19152u;

    /* renamed from: v, reason: collision with root package name */
    private String f19153v;

    /* renamed from: w, reason: collision with root package name */
    private String f19154w;

    /* renamed from: x, reason: collision with root package name */
    private String f19155x;

    /* renamed from: y, reason: collision with root package name */
    private String f19156y;

    /* renamed from: z, reason: collision with root package name */
    private String f19157z;

    public ldevicehttp(int i10) {
        super(i10, new u0(ldevicehttp.class), "");
    }

    private void k(String str, String str2, String str3, String str4, int i10, byte b10, String str5, short s10, String str6, String str7, p pVar, short[] sArr, String[] strArr, int[] iArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        this.f19152u = str;
        this.f19153v = str2;
        this.f19154w = str3;
        this.f19155x = str4;
        this.f19144m = i10;
        this.f19140i = b10;
        this.f19156y = str5;
        this.f19141j = s10;
        this.f19149r = str6;
        this.f19157z = str7;
        this.P = pVar;
        this.H = sArr;
        this.I = strArr;
        this.J = iArr;
        this.K = strArr2;
        this.L = strArr3;
        this.M = strArr4;
        this.N = strArr5;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        p pVar = new p(SdtsdtHeader_sdtHeaderItem.class, "sdtHeaderItem", "LaComerApp_PerfHorario", this.f28598a);
        short[] sArr = {0};
        String[] strArr = {""};
        int[] iArr = {0};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        String[] strArr4 = {""};
        String[] strArr5 = {""};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("pPgmname");
        String k12 = hVar.k("ServicioMetodo");
        String k13 = hVar.k("ServicioHost");
        int lval = (int) d0.lval(hVar.k("ServicioPort"));
        byte lval2 = (byte) d0.lval(hVar.k("ServicioSecure"));
        String k14 = hVar.k("ServicioBaseURL");
        short lval3 = (short) d0.lval(hVar.k("ServicioTimeOut"));
        String k15 = hVar.k("ServicioData");
        String k16 = hVar.k("ServicioUrl");
        List<d> list = (List) hVar.a("sdtHeader");
        if (list != null) {
            for (d dVar : list) {
                SdtsdtHeader_sdtHeaderItem sdtsdtHeader_sdtHeaderItem = new SdtsdtHeader_sdtHeaderItem();
                sdtsdtHeader_sdtHeaderItem.entitytosdt(dVar);
                pVar.add(sdtsdtHeader_sdtHeaderItem);
            }
        }
        j(k10, k11, k12, k13, lval, lval2, k14, lval3, k15, k16, pVar, sArr, strArr, iArr, strArr2, strArr3, strArr4, strArr5);
        hVar.b("ErrId", d0.trim(d0.str(sArr[0], 4, 0)));
        hVar.b("ErrDesc", d0.trim(strArr[0]));
        hVar.b("StatusCode", d0.trim(d0.str(iArr[0], 5, 0)));
        hVar.b("ReasonLine", d0.trim(strArr2[0]));
        hVar.b("Data", d0.trim(strArr3[0]));
        hVar.b("Ray_Id", d0.trim(strArr4[0]));
        hVar.b("Trace", d0.trim(strArr5[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.H[0] = this.f19142k;
        this.I[0] = this.A;
        this.J[0] = this.f19145n;
        this.K[0] = this.B;
        this.L[0] = this.f19150s;
        this.M[0] = this.C;
        this.N[0] = this.f19151t;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, int i10, byte b10, String str5, short s10, String str6, String str7, p pVar, short[] sArr, String[] strArr, int[] iArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        k(str, str2, str3, str4, i10, b10, str5, s10, str6, str7, pVar, sArr, strArr, iArr, strArr2, strArr3, strArr4, strArr5);
    }

    public void l() {
        this.A = "";
        this.B = "";
        this.f19150s = "";
        this.C = "";
        this.f19151t = "";
        this.D = "";
        this.f19146o = "";
        this.O = new s6.c();
        this.E = "";
        this.F = "";
        this.Q = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.R = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.S = new SdtsdtTokenDevice[1];
        this.G = "";
        this.f19147p = "";
        this.f19148q = new String[1];
        this.f19146o = "Mobile.lDeviceHTTP";
    }

    protected void m() {
        String strReplace;
        String strReplace2;
        String strReplace3;
        this.f19142k = (short) 9999;
        this.D = d0.strcmp("", this.f19153v) == 0 ? this.f19146o : this.f19153v;
        this.f19143l = (short) 1;
        while (this.f19143l <= this.P.size()) {
            this.O.b(((SdtsdtHeader_sdtHeaderItem) this.P.elementAt(this.f19143l - 1)).getgxTv_SdtsdtHeader_sdtHeaderItem_Key(), ((SdtsdtHeader_sdtHeaderItem) this.P.elementAt(this.f19143l - 1)).getgxTv_SdtsdtHeader_sdtHeaderItem_Value());
            this.f19143l = (short) (this.f19143l + 1);
        }
        if (d0.strcmp("", this.f19149r) != 0) {
            this.O.d(this.f19149r);
        }
        this.O.s(this.f19144m);
        this.O.q(this.f19155x);
        this.O.p(this.f19156y);
        this.O.v(this.f19140i);
        this.O.w(this.f19141j);
        String upper = d0.strcmp("", this.f19154w) == 0 ? HttpMethods.GET : d0.upper(this.f19154w);
        this.E = upper;
        this.O.f(upper, this.f19157z);
        this.A = this.O.i();
        this.f19142k = this.O.h();
        this.B = this.O.m();
        this.f19145n = this.O.n();
        this.f19150s = this.O.o();
        this.f19151t = "***********************************************************" + d0.chr(13) + "[[METODO]] [[URL]]" + d0.chr(13) + "[[STATUSCODE]][[ERRDESC]][[AUTBINW]][[CURL]][[DATA]]";
        this.F = "";
        SdtsdtTokenDevice sdtsdtTokenDevice = this.Q;
        this.R = sdtsdtTokenDevice;
        this.S[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f19152u, this.S);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.S[0];
        this.R = sdtsdtTokenDevice2;
        this.Q = sdtsdtTokenDevice2;
        this.G = this.Q.toJSonString(false, true) + d0.chr(13);
        String strReplace4 = d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(this.f19151t, "[[METODO]]", this.E), "[[URL]]", d0.trim(this.f19157z)), "[[DATA]]", "Response: " + d0.trim(this.f19150s)), "[[AUTBINW]]", "AutbinW: " + d0.trim(this.G));
        this.f19151t = strReplace4;
        if (this.f19142k > 0) {
            String str = "Error: " + d0.trim(d0.str(this.f19142k, 4, 0)) + " " + d0.trim(this.A) + " - " + d0.trim(this.B) + d0.chr(13);
            this.G = str;
            strReplace = d0.strReplace(this.f19151t, "[[ERRDESC]]", d0.trim(str));
        } else {
            strReplace = d0.strReplace(strReplace4, "[[ERRDESC]]", "");
        }
        this.f19151t = strReplace;
        if (d0.strcmp("", this.F) == 0) {
            strReplace2 = d0.strReplace(this.f19151t, "[[CURL]]", "");
        } else {
            String str2 = this.F + d0.chr(13);
            this.G = str2;
            strReplace2 = d0.strReplace(this.f19151t, "[[CURL]]", d0.trim(str2));
        }
        this.f19151t = strReplace2;
        if (this.f19145n >= 500 && new SdtRuntime(this.f28598a, this.f28599b).getgxTv_SdtRuntime_Environment() == 2) {
            String str3 = this.C;
            this.f19147p = str3;
            this.f19148q[0] = str3;
            new cloudflarerayid(this.f28598a, this.f28599b).j(this.f19150s, this.f19148q);
            String str4 = this.f19148q[0];
            this.f19147p = str4;
            this.C = str4;
            new ldevice_ipv3(this.f28598a, this.f28599b).k(this.f19152u, (short) this.f19145n, this.B, this.C);
        }
        if (this.f19145n == 200 && (d0.strcmp(this.B, "OK") == 0 || d0.strcmp("", this.B) == 0)) {
            strReplace3 = d0.strReplace(this.f19151t, "[[STATUSCODE]]", "");
        } else {
            this.G = "Status code: " + d0.trim(d0.str(this.f19145n, 5, 0)) + d0.trim(this.B);
            if (d0.strcmp("", this.C) != 0) {
                this.G += " - Ray " + this.C;
            }
            String str5 = this.G + d0.chr(13);
            this.G = str5;
            strReplace3 = d0.strReplace(this.f19151t, "[[STATUSCODE]]", str5);
        }
        this.f19151t = strReplace3;
        i();
    }

    public ldevicehttp(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
