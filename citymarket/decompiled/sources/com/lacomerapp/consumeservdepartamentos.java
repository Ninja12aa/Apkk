package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class consumeservdepartamentos extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String[] f17892i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17893j;

    /* renamed from: k, reason: collision with root package name */
    private boolean[] f17894k;

    /* renamed from: l, reason: collision with root package name */
    private String f17895l;

    /* renamed from: m, reason: collision with root package name */
    private String f17896m;

    /* renamed from: n, reason: collision with root package name */
    private String f17897n;

    /* renamed from: o, reason: collision with root package name */
    private b2.h f17898o;

    /* renamed from: p, reason: collision with root package name */
    private b2.h f17899p;

    /* renamed from: q, reason: collision with root package name */
    private List f17900q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p[] f17901r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p f17902s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f17903t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p[] f17904u;

    /* renamed from: v, reason: collision with root package name */
    private SdtsdtTokenDevice f17905v;

    /* renamed from: w, reason: collision with root package name */
    private SdtsdtTokenDevice f17906w;

    /* renamed from: x, reason: collision with root package name */
    private SdtsdtTokenDevice[] f17907x;

    public consumeservdepartamentos(int i10) {
        super(i10, new u0(consumeservdepartamentos.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17896m = str;
        this.f17901r = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("AutBinw"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTDepartamentoOff_SDTDepartamentoOffItem sdtSDTDepartamentoOff_SDTDepartamentoOffItem = (SdtSDTDepartamentoOff_SDTDepartamentoOffItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDepartamentoOff.SDTDepartamentoOffItem", null, f10);
                sdtSDTDepartamentoOff_SDTDepartamentoOffItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTDepartamentoOff", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17901r[0] = this.f17902s;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f17902s = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17905v = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f17906w = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f17907x = new SdtsdtTokenDevice[1];
        this.f17897n = "";
        this.f17895l = "";
        this.f17903t = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17904u = new h2.p[1];
        this.f17894k = new boolean[1];
        this.f17892i = new String[1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0137, code lost:
    
        if (r0 != false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        SdtsdtTokenDevice sdtsdtTokenDevice = this.f17905v;
        this.f17906w = sdtsdtTokenDevice;
        this.f17907x[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f17896m, this.f17907x);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f17907x[0];
        this.f17906w = sdtsdtTokenDevice2;
        this.f17905v = sdtsdtTokenDevice2;
        this.f17897n = "DEPARTAMENTO_LIST";
        this.f17894k[0] = this.f17893j;
        this.f17892i[0] = this.f17895l;
        new ldevicestoreget(this.f28598a, this.f28599b).j(this.f17896m, this.f17905v.getgxTv_SdtsdtTokenDevice_Sucursalid(), this.f17897n, this.f17894k, this.f17892i);
        boolean z10 = this.f17894k[0];
        this.f17893j = z10;
        String str = this.f17892i[0];
        this.f17895l = str;
        if (!z10) {
            this.f17903t = this.f17902s;
            b2.h m10 = b2.a.f5233a.m();
            this.f17898o = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str((short) this.f17905v.getgxTv_SdtsdtTokenDevice_Sucursalid(), 4, 0)));
            this.f17898o.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17905v.getgxTv_SdtsdtTokenDevice_Formatoid()));
            this.f17904u[0] = this.f17903t;
            b2.h c10 = b2.a.f5233a.c("prdepartamentos", this.f17898o);
            this.f17899p = c10;
            if (c10 != null) {
                this.f17903t = new h2.p();
                List<b2.d> list = (List) this.f17899p.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f17900q = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTDepartamentoOff_SDTDepartamentoOffItem sdtSDTDepartamentoOff_SDTDepartamentoOffItem = new SdtSDTDepartamentoOff_SDTDepartamentoOffItem();
                        sdtSDTDepartamentoOff_SDTDepartamentoOffItem.entitytosdt(dVar);
                        this.f17903t.add(sdtSDTDepartamentoOff_SDTDepartamentoOffItem);
                    }
                }
            }
            h2.p pVar = this.f17903t;
            this.f17902s = pVar;
            if (pVar.size() > 0) {
                new ldevicestoreset(this.f28598a, this.f28599b).j(this.f17896m, this.f17905v.getgxTv_SdtsdtTokenDevice_Sucursalid(), this.f17897n, this.f17902s.Z(false), (short) 720);
            } else {
                this.f17894k[0] = this.f17893j;
                this.f17892i[0] = this.f17895l;
                new ldevicestoregetforce(this.f28598a, this.f28599b).j(this.f17896m, this.f17905v.getgxTv_SdtsdtTokenDevice_Sucursalid(), this.f17897n, this.f17894k, this.f17892i);
                boolean z11 = this.f17894k[0];
                this.f17893j = z11;
                str = this.f17892i[0];
                this.f17895l = str;
            }
            i();
        }
        this.f17902s.H(str, null);
        i();
    }

    public consumeservdepartamentos(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
