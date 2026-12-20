package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prconsultamsibancos extends y implements b2.g {
    private s6.c A;
    private h2.p[] B;
    private h2.p[] C;
    private h2.p D;
    private h2.p E;
    private h2.p F;
    private SdtSDTConsultaMSIBancos G;
    private SdtSDTConsultaMSIBancos_listaBancosVOItem H;
    private SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem I;
    private SdtSdtBancosMSI_SdtBancosMSIItem J;
    private SdtSdtConsultaMSI_SdtConsultaMSIItem K;
    private SdtSDTService L;

    /* renamed from: i, reason: collision with root package name */
    private short f19617i;

    /* renamed from: j, reason: collision with root package name */
    private int f19618j;

    /* renamed from: k, reason: collision with root package name */
    private int f19619k;

    /* renamed from: l, reason: collision with root package name */
    private long f19620l;

    /* renamed from: m, reason: collision with root package name */
    private String f19621m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19622n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19623o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f19624p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19625q;

    /* renamed from: r, reason: collision with root package name */
    private String f19626r;

    /* renamed from: s, reason: collision with root package name */
    private String f19627s;

    /* renamed from: t, reason: collision with root package name */
    private String f19628t;

    /* renamed from: u, reason: collision with root package name */
    private String f19629u;

    /* renamed from: v, reason: collision with root package name */
    private String f19630v;

    /* renamed from: w, reason: collision with root package name */
    private String f19631w;

    /* renamed from: x, reason: collision with root package name */
    private String f19632x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f19633y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f19634z;

    public prconsultamsibancos(int i10) {
        super(i10, new u0(prconsultamsibancos.class), "");
    }

    private void m(String str, String str2, short s10, String str3, long j10, h2.p[] pVarArr, h2.p[] pVarArr2) {
        this.f19626r = str;
        this.f19627s = str2;
        this.f19617i = s10;
        this.f19628t = str3;
        this.f19620l = j10;
        this.B = pVarArr;
        this.C = pVarArr2;
        n();
        o();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSdtBancosMSI_SdtBancosMSIItem.class, "SdtBancosMSIItem", "LaComerApp_PerfHorario", this.f28598a)};
        h2.p[] pVarArr2 = {new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a)};
        l(hVar.k("AutBinW"), hVar.k("TokenRestric"), (short) d0.lval(hVar.k("canalId")), hVar.k("Formato"), d0.lval(hVar.k("IdBanco")), pVarArr, pVarArr2);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSdtBancosMSI_SdtBancosMSIItem sdtSdtBancosMSI_SdtBancosMSIItem = (SdtSdtBancosMSI_SdtBancosMSIItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtBancosMSI.SdtBancosMSIItem", null, f10);
                sdtSdtBancosMSI_SdtBancosMSIItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SdtBancos", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (pVarArr2[0] != null) {
            for (int i11 = 0; i11 < pVarArr2[0].size(); i11++) {
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem = (SdtSdtConsultaMSI_SdtConsultaMSIItem) pVarArr2[0].elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SdtConsultaMSI.SdtConsultaMSIItem", null, f11);
                sdtSdtConsultaMSI_SdtConsultaMSIItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        hVar.b("SDTConsultaMSI", f11);
        return true;
    }

    protected void h() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i() {
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem;
        p0 j10;
        String g10;
        String str;
        SdtSdtBancosMSI_SdtBancosMSIItem sdtSdtBancosMSI_SdtBancosMSIItem;
        p0 j11;
        String g11;
        String str2;
        SdtSdtBancosMSI_SdtBancosMSIItem sdtSdtBancosMSI_SdtBancosMSIItem2;
        p0 j12;
        String g12;
        String str3;
        this.f19625q = false;
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem2 = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
        this.K = sdtSdtConsultaMSI_SdtConsultaMSIItem2;
        sdtSdtConsultaMSI_SdtConsultaMSIItem2.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes("Pago en una sola exhibición ");
        this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid(0L);
        this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes(0L);
        this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid("");
        if (d0.strcmp(this.f19628t, "LC") == 0) {
            sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "47747cca-6a75-47f5-8a1e-c7aab767fd4c";
        } else {
            if (d0.strcmp(this.f19628t, "F") != 0) {
                if (d0.strcmp(this.f19628t, "CM") == 0) {
                    sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "ca74f947-93fe-43d8-b33d-7550c05a9838";
                }
                this.F.l(this.K, 0);
                this.f19618j = 1;
                while (this.f19618j <= this.G.getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo().size()) {
                    this.H = (SdtSDTConsultaMSIBancos_listaBancosVOItem) this.G.getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo().elementAt(this.f19618j - 1);
                    SdtSdtBancosMSI_SdtBancosMSIItem sdtSdtBancosMSI_SdtBancosMSIItem3 = new SdtSdtBancosMSI_SdtBancosMSIItem(this.f28598a, this.f28599b);
                    this.J = sdtSdtBancosMSI_SdtBancosMSIItem3;
                    sdtSdtBancosMSI_SdtBancosMSIItem3.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Id((int) this.H.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Idbanco());
                    this.J.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Nombre(this.H.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Nombre());
                    if (d0.strcmp(this.f19628t, "LC") == 0) {
                        sdtSdtBancosMSI_SdtBancosMSIItem = this.J;
                        j11 = this.f28599b.j();
                        g11 = this.f28599b.j().g();
                        str2 = "a55de8bb-4b2f-4369-963a-1ff4deefe645";
                    } else if (d0.strcmp(this.f19628t, "F") == 0) {
                        sdtSdtBancosMSI_SdtBancosMSIItem = this.J;
                        j11 = this.f28599b.j();
                        g11 = this.f28599b.j().g();
                        str2 = "da604210-5a39-4d67-940c-e5408df7d89d";
                    } else {
                        if (d0.strcmp(this.f19628t, "CM") == 0) {
                            sdtSdtBancosMSI_SdtBancosMSIItem = this.J;
                            j11 = this.f28599b.j();
                            g11 = this.f28599b.j().g();
                            str2 = "6ee09dcf-6aa9-4e7f-9dd8-7daa48f56fc2";
                        }
                        if (this.H.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Idbanco() != this.f19620l) {
                            this.D = this.H.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo();
                            j();
                            if (this.f19625q) {
                                return;
                            }
                            if (d0.strcmp(this.f19628t, "LC") == 0) {
                                sdtSdtBancosMSI_SdtBancosMSIItem2 = this.J;
                                j12 = this.f28599b.j();
                                g12 = this.f28599b.j().g();
                                str3 = "832f27d9-187e-42f5-b42c-3541977b1431";
                            } else if (d0.strcmp(this.f19628t, "F") == 0) {
                                sdtSdtBancosMSI_SdtBancosMSIItem2 = this.J;
                                j12 = this.f28599b.j();
                                g12 = this.f28599b.j().g();
                                str3 = "c33d2963-6507-42b4-8677-8c13469cce18";
                            } else if (d0.strcmp(this.f19628t, "CM") == 0) {
                                sdtSdtBancosMSI_SdtBancosMSIItem2 = this.J;
                                j12 = this.f28599b.j();
                                g12 = this.f28599b.j().g();
                                str3 = "367ee8d5-e41d-4f47-bbcf-9eec08f44923";
                            }
                            sdtSdtBancosMSI_SdtBancosMSIItem2.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage(j12.c(str3, "", g12));
                            this.J.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage_gxi(h2.r.d(this.f28599b.j().c(str3, "", this.f28599b.j().g()), this.f28599b.j()));
                        }
                        this.E.l(this.J, 0);
                        this.f19618j++;
                    }
                    sdtSdtBancosMSI_SdtBancosMSIItem.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage(j11.c(str2, "", g11));
                    this.J.setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage_gxi(h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j()));
                    if (this.H.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Idbanco() != this.f19620l) {
                    }
                    this.E.l(this.J, 0);
                    this.f19618j++;
                }
                b2.h m10 = b2.a.f5233a.m();
                this.f19633y = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19621m));
                this.f19633y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.E.Z(false)));
                this.f19634z = b2.a.f5233a.c("log_guarda_error", this.f19633y);
            }
            sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "d4bb9cac-c947-46aa-be5d-c0e242bb9557";
        }
        sdtSdtConsultaMSI_SdtConsultaMSIItem.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(j10.c(str, "", g10));
        this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j()));
        this.F.l(this.K, 0);
        this.f19618j = 1;
        while (this.f19618j <= this.G.getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo().size()) {
        }
        b2.h m102 = b2.a.f5233a.m();
        this.f19633y = m102;
        m102.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19621m));
        this.f19633y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.E.Z(false)));
        this.f19634z = b2.a.f5233a.c("log_guarda_error", this.f19633y);
    }

    public void j() {
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem;
        p0 j10;
        String g10;
        String str;
        this.f19625q = false;
        this.f19619k = 1;
        while (this.f19619k <= this.D.size()) {
            this.I = (SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem) this.D.elementAt(this.f19619k - 1);
            SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem2 = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
            this.K = sdtSdtConsultaMSI_SdtConsultaMSIItem2;
            sdtSdtConsultaMSI_SdtConsultaMSIItem2.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes(this.I.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Plandes());
            this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid((long) h2.k.b(this.I.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planid()));
            this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes((long) h2.k.b(this.I.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmes()));
            this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid(this.I.getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmsiid());
            this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Idbanco(this.f19620l);
            if (d0.strcmp(this.f19628t, "LC") == 0) {
                sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "47747cca-6a75-47f5-8a1e-c7aab767fd4c";
            } else if (d0.strcmp(this.f19628t, "F") == 0) {
                sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "d4bb9cac-c947-46aa-be5d-c0e242bb9557";
            } else if (d0.strcmp(this.f19628t, "CM") == 0) {
                sdtSdtConsultaMSI_SdtConsultaMSIItem = this.K;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "ca74f947-93fe-43d8-b33d-7550c05a9838";
            } else {
                this.F.l(this.K, 0);
                this.f19619k++;
            }
            sdtSdtConsultaMSI_SdtConsultaMSIItem.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(j10.c(str, "", g10));
            this.K.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j()));
            this.F.l(this.K, 0);
            this.f19619k++;
        }
        this.F.U("planMes");
        b2.h m10 = b2.a.f5233a.m();
        this.f19633y = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19621m));
        this.f19633y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.F.Z(false)));
        this.f19634z = b2.a.f5233a.c("log_guarda_error", this.f19633y);
    }

    protected void k() {
        this.B[0] = this.E;
        this.C[0] = this.F;
        h();
        g();
    }

    public void l(String str, String str2, short s10, String str3, long j10, h2.p[] pVarArr, h2.p[] pVarArr2) {
        m(str, str2, s10, str3, j10, pVarArr, pVarArr2);
    }

    public void n() {
        this.E = new h2.p(SdtSdtBancosMSI_SdtBancosMSIItem.class, "SdtBancosMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.F = new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19621m = "";
        this.f19624p = new boolean[1];
        this.f19629u = "";
        this.f19630v = "";
        this.f19622n = new String[1];
        this.L = new SdtSDTService(this.f28598a, this.f28599b);
        this.A = new s6.c();
        this.f19631w = "";
        this.G = new SdtSDTConsultaMSIBancos(this.f28598a, this.f28599b);
        this.f19632x = "";
        this.K = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
        this.H = new SdtSDTConsultaMSIBancos_listaBancosVOItem(this.f28598a, this.f28599b);
        this.J = new SdtSdtBancosMSI_SdtBancosMSIItem(this.f28598a, this.f28599b);
        this.D = new h2.p(SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem.class, "SDTConsultaMSIBancos.listaBancosVOItem.listaPlanesVOItem", "LaComerApp_PerfHorario", this.f28598a);
        this.I = new SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem(this.f28598a, this.f28599b);
        this.f19621m = "prConsultaMSIBancos";
    }

    protected void o() {
        b2.c cVar;
        String str;
        this.f19624p[0] = this.f19623o;
        this.f19622n[0] = this.f19629u;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19626r, 0L, false, this.f19621m, this.f19624p, this.f19622n);
        boolean z10 = this.f19624p[0];
        this.f19623o = z10;
        String[] strArr = this.f19622n;
        this.f19629u = strArr[0];
        if (z10) {
            strArr[0] = this.f19630v;
            new prc_servicioslocal(this.f28598a, this.f28599b).j("ConsultaMesesSinInteresesBancos", this.f19622n);
            String str2 = this.f19622n[0];
            this.f19630v = str2;
            this.L.fromJSonString(str2, null);
            this.A.q(this.L.getgxTv_SdtSDTService_Serviciohost());
            this.A.s(this.L.getgxTv_SdtSDTService_Servicioport());
            this.A.v(this.L.getgxTv_SdtSDTService_Serviciosecure());
            this.A.p(this.L.getgxTv_SdtSDTService_Serviciobaseurl());
            String str3 = d0.trim(this.L.getgxTv_SdtSDTService_Servicioname()) + "?canalId=" + d0.trim(d0.str(this.f19617i, 4, 0));
            this.f19631w = str3;
            this.A.f(HttpMethods.GET, str3);
            if (this.A.h() == 0) {
                this.G.fromJSonString(this.A.o(), null);
                this.f19632x = "";
                i();
                if (this.f19625q) {
                    this.f19625q = true;
                    k();
                    return;
                }
                b2.h m10 = b2.a.f5233a.m();
                this.f19633y = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19621m));
                this.f19633y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Parametros: " + this.f19631w + " - " + this.A.o()));
                cVar = b2.a.f5233a;
                str = "log_guarda";
            } else {
                this.f19632x = "Ocurrio un error, intente nuevamente por favor";
                b2.h m11 = b2.a.f5233a.m();
                this.f19633y = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19621m));
                this.f19633y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Parametros: " + this.f19631w + " - " + this.A.o() + " - " + this.A.i()));
                cVar = b2.a.f5233a;
                str = "log_guarda_error";
            }
            this.f19634z = cVar.c(str, this.f19633y);
        } else {
            this.f19632x = "Error de comunicación";
        }
        k();
    }
}
