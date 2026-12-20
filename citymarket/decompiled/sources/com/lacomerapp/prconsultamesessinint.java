package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prconsultamesessinint extends y implements b2.g {
    private h2.p A;
    private SdtSDTService B;
    private SdtSdtMSI C;
    private SdtSdtMSI_listaMesesVOItem D;
    private SdtSdtConsultaMSI_SdtConsultaMSIItem E;

    /* renamed from: i, reason: collision with root package name */
    private short f19599i;

    /* renamed from: j, reason: collision with root package name */
    private int f19600j;

    /* renamed from: k, reason: collision with root package name */
    private String f19601k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f19602l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f19603m;

    /* renamed from: n, reason: collision with root package name */
    private boolean[] f19604n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19605o;

    /* renamed from: p, reason: collision with root package name */
    private String f19606p;

    /* renamed from: q, reason: collision with root package name */
    private String f19607q;

    /* renamed from: r, reason: collision with root package name */
    private String f19608r;

    /* renamed from: s, reason: collision with root package name */
    private String f19609s;

    /* renamed from: t, reason: collision with root package name */
    private String f19610t;

    /* renamed from: u, reason: collision with root package name */
    private String f19611u;

    /* renamed from: v, reason: collision with root package name */
    private String f19612v;

    /* renamed from: w, reason: collision with root package name */
    private b2.h f19613w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f19614x;

    /* renamed from: y, reason: collision with root package name */
    private s6.c f19615y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p[] f19616z;

    public prconsultamesessinint(int i10) {
        super(i10, new u0(prconsultamesessinint.class), "");
    }

    private void l(String str, String str2, short s10, String str3, h2.p[] pVarArr) {
        this.f19606p = str;
        this.f19607q = str2;
        this.f19599i = s10;
        this.f19608r = str3;
        this.f19616z = pVarArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a)};
        k(hVar.k("AutBinW"), hVar.k("TokenRestric"), (short) d0.lval(hVar.k("canalId")), hVar.k("Formato"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem = (SdtSdtConsultaMSI_SdtConsultaMSIItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtConsultaMSI.SdtConsultaMSIItem", null, f10);
                sdtSdtConsultaMSI_SdtConsultaMSIItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTConsultaMSI", f10);
        return true;
    }

    protected void h() {
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i() {
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem;
        String c10;
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem2;
        String c11;
        this.f19605o = false;
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem3 = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
        this.E = sdtSdtConsultaMSI_SdtConsultaMSIItem3;
        sdtSdtConsultaMSI_SdtConsultaMSIItem3.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes("Pago en una sola exhibición ");
        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid(0L);
        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes(0L);
        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid("");
        if (d0.strcmp(this.f19608r, "LC") == 0) {
            this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("47747cca-6a75-47f5-8a1e-c7aab767fd4c", "", this.f28599b.j().g()));
            sdtSdtConsultaMSI_SdtConsultaMSIItem = this.E;
            c10 = this.f28599b.j().c("47747cca-6a75-47f5-8a1e-c7aab767fd4c", "", this.f28599b.j().g());
        } else {
            if (d0.strcmp(this.f19608r, "F") != 0) {
                if (d0.strcmp(this.f19608r, "CM") == 0) {
                    this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("ca74f947-93fe-43d8-b33d-7550c05a9838", "", this.f28599b.j().g()));
                    sdtSdtConsultaMSI_SdtConsultaMSIItem = this.E;
                    c10 = this.f28599b.j().c("ca74f947-93fe-43d8-b33d-7550c05a9838", "", this.f28599b.j().g());
                }
                this.A.l(this.E, 0);
                this.f19600j = 1;
                while (this.f19600j <= this.C.getgxTv_SdtSdtMSI_Listamesesvo().size()) {
                    this.D = (SdtSdtMSI_listaMesesVOItem) this.C.getgxTv_SdtSdtMSI_Listamesesvo().elementAt(this.f19600j - 1);
                    SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem4 = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
                    this.E = sdtSdtConsultaMSI_SdtConsultaMSIItem4;
                    sdtSdtConsultaMSI_SdtConsultaMSIItem4.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes(this.D.getgxTv_SdtSdtMSI_listaMesesVOItem_Plandes());
                    this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid(this.D.getgxTv_SdtSdtMSI_listaMesesVOItem_Planid());
                    this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes(this.D.getgxTv_SdtSdtMSI_listaMesesVOItem_Planmes());
                    this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid(this.D.getgxTv_SdtSdtMSI_listaMesesVOItem_Planmsiid());
                    if (d0.strcmp(this.f19608r, "LC") == 0) {
                        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("47747cca-6a75-47f5-8a1e-c7aab767fd4c", "", this.f28599b.j().g()));
                        sdtSdtConsultaMSI_SdtConsultaMSIItem2 = this.E;
                        c11 = this.f28599b.j().c("47747cca-6a75-47f5-8a1e-c7aab767fd4c", "", this.f28599b.j().g());
                    } else if (d0.strcmp(this.f19608r, "F") == 0) {
                        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("d4bb9cac-c947-46aa-be5d-c0e242bb9557", "", this.f28599b.j().g()));
                        sdtSdtConsultaMSI_SdtConsultaMSIItem2 = this.E;
                        c11 = this.f28599b.j().c("d4bb9cac-c947-46aa-be5d-c0e242bb9557", "", this.f28599b.j().g());
                    } else if (d0.strcmp(this.f19608r, "CM") == 0) {
                        this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("ca74f947-93fe-43d8-b33d-7550c05a9838", "", this.f28599b.j().g()));
                        sdtSdtConsultaMSI_SdtConsultaMSIItem2 = this.E;
                        c11 = this.f28599b.j().c("ca74f947-93fe-43d8-b33d-7550c05a9838", "", this.f28599b.j().g());
                    } else {
                        this.A.l(this.E, 0);
                        this.A.U("planMes");
                        this.f19600j++;
                    }
                    sdtSdtConsultaMSI_SdtConsultaMSIItem2.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(h2.r.d(c11, this.f28599b.j()));
                    this.A.l(this.E, 0);
                    this.A.U("planMes");
                    this.f19600j++;
                }
            }
            this.E.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(this.f28599b.j().c("d4bb9cac-c947-46aa-be5d-c0e242bb9557", "", this.f28599b.j().g()));
            sdtSdtConsultaMSI_SdtConsultaMSIItem = this.E;
            c10 = this.f28599b.j().c("d4bb9cac-c947-46aa-be5d-c0e242bb9557", "", this.f28599b.j().g());
        }
        sdtSdtConsultaMSI_SdtConsultaMSIItem.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(h2.r.d(c10, this.f28599b.j()));
        this.A.l(this.E, 0);
        this.f19600j = 1;
        while (this.f19600j <= this.C.getgxTv_SdtSdtMSI_Listamesesvo().size()) {
        }
    }

    protected void j() {
        this.f19616z[0] = this.A;
        h();
        g();
    }

    public void k(String str, String str2, short s10, String str3, h2.p[] pVarArr) {
        l(str, str2, s10, str3, pVarArr);
    }

    public void m() {
        this.A = new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19601k = "";
        this.f19604n = new boolean[1];
        this.f19609s = "";
        this.f19610t = "";
        this.f19602l = new String[1];
        this.B = new SdtSDTService(this.f28598a, this.f28599b);
        this.f19615y = new s6.c();
        this.f19611u = "";
        this.C = new SdtSdtMSI(this.f28598a, this.f28599b);
        this.f19612v = "";
        this.E = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
        this.D = new SdtSdtMSI_listaMesesVOItem(this.f28598a, this.f28599b);
        this.f19601k = "prConsultaMesesSinInt";
    }

    protected void n() {
        b2.c cVar;
        String str;
        this.f19604n[0] = this.f19603m;
        this.f19602l[0] = this.f19609s;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19606p, 0L, false, this.f19601k, this.f19604n, this.f19602l);
        boolean z10 = this.f19604n[0];
        this.f19603m = z10;
        String[] strArr = this.f19602l;
        this.f19609s = strArr[0];
        if (z10) {
            strArr[0] = this.f19610t;
            new prc_servicioslocal(this.f28598a, this.f28599b).j("ConsultaMesesSinIntereses", this.f19602l);
            String str2 = this.f19602l[0];
            this.f19610t = str2;
            this.B.fromJSonString(str2, null);
            this.f19615y.q(this.B.getgxTv_SdtSDTService_Serviciohost());
            this.f19615y.s(this.B.getgxTv_SdtSDTService_Servicioport());
            this.f19615y.v(this.B.getgxTv_SdtSDTService_Serviciosecure());
            this.f19615y.p(this.B.getgxTv_SdtSDTService_Serviciobaseurl());
            String str3 = d0.trim(this.B.getgxTv_SdtSDTService_Servicioname()) + "?canalId=" + d0.trim(d0.str(this.f19599i, 4, 0));
            this.f19611u = str3;
            this.f19615y.f(HttpMethods.GET, str3);
            if (this.f19615y.h() == 0) {
                this.C.fromJSonString(this.f19615y.o(), null);
                this.f19612v = "";
                i();
                if (this.f19605o) {
                    this.f19605o = true;
                    j();
                    return;
                }
                b2.h m10 = b2.a.f5233a.m();
                this.f19613w = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19601k));
                this.f19613w.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Parametros: " + this.f19611u + " - " + this.f19615y.o()));
                cVar = b2.a.f5233a;
                str = "log_guarda";
            } else {
                this.f19612v = "Ocurrio un error, intente nuevamente por favor";
                b2.h m11 = b2.a.f5233a.m();
                this.f19613w = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19601k));
                this.f19613w.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Parametros: " + this.f19611u + " - " + this.f19615y.o() + " - " + this.f19615y.i()));
                cVar = b2.a.f5233a;
                str = "log_guarda_error";
            }
            this.f19614x = cVar.c(str, this.f19613w);
        } else {
            this.f19612v = "Error de comunicación";
        }
        j();
    }
}
