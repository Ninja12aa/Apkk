package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class actfiltrosatributos extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f17048i;

    /* renamed from: j, reason: collision with root package name */
    private short f17049j;

    /* renamed from: k, reason: collision with root package name */
    private short f17050k;

    /* renamed from: l, reason: collision with root package name */
    private int f17051l;

    /* renamed from: m, reason: collision with root package name */
    private int f17052m;

    /* renamed from: n, reason: collision with root package name */
    private long f17053n;

    /* renamed from: o, reason: collision with root package name */
    private long f17054o;

    /* renamed from: p, reason: collision with root package name */
    private String f17055p;

    /* renamed from: q, reason: collision with root package name */
    private b2.h f17056q;

    /* renamed from: r, reason: collision with root package name */
    private b2.h f17057r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p[] f17058s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f17059t;

    /* renamed from: u, reason: collision with root package name */
    private b2.b f17060u;

    /* renamed from: v, reason: collision with root package name */
    private h2.p f17061v;

    /* renamed from: w, reason: collision with root package name */
    private h2.p f17062w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSdtFiltroAtributo_SdtFiltroAtributoItem f17063x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDTFiltroValor_SDTFiltroValorItem f17064y;

    public actfiltrosatributos(int i10) {
        super(i10, new u0(actfiltrosatributos.class), "");
    }

    private void k(h2.p[] pVarArr, short s10, String[] strArr) {
        this.f17061v = pVarArr[0];
        this.f17058s = pVarArr;
        this.f17048i = s10;
        this.f17059t = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSdtFiltroAtributo_SdtFiltroAtributoItem.class, "SdtFiltroAtributoItem", "LaComerApp_PerfHorario", this.f28598a)};
        String[] strArr = {""};
        List<b2.d> list = (List) hVar.a("SDTFiltroAtributo");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSdtFiltroAtributo_SdtFiltroAtributoItem sdtSdtFiltroAtributo_SdtFiltroAtributoItem = new SdtSdtFiltroAtributo_SdtFiltroAtributoItem();
                sdtSdtFiltroAtributo_SdtFiltroAtributoItem.entitytosdt(dVar);
                pVarArr[0].add(sdtSdtFiltroAtributo_SdtFiltroAtributoItem);
            }
        }
        j(pVarArr, (short) d0.lval(hVar.k("opt")), strArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSdtFiltroAtributo_SdtFiltroAtributoItem sdtSdtFiltroAtributo_SdtFiltroAtributoItem2 = (SdtSdtFiltroAtributo_SdtFiltroAtributoItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtFiltroAtributo.SdtFiltroAtributoItem", null, f10);
                sdtSdtFiltroAtributo_SdtFiltroAtributoItem2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTFiltroAtributo", f10);
        hVar.b("cadenaFiltro", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17058s[0] = this.f17061v;
        this.f17059t[0] = this.f17055p;
        h();
        g();
    }

    public void j(h2.p[] pVarArr, short s10, String[] strArr) {
        k(pVarArr, s10, strArr);
    }

    public void l() {
        this.f17055p = "";
        this.f17063x = new SdtSdtFiltroAtributo_SdtFiltroAtributoItem(this.f28598a, this.f28599b);
        this.f17062w = new h2.p(SdtSDTFiltroValor_SDTFiltroValorItem.class, "SDTFiltroValorItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17064y = new SdtSDTFiltroValor_SDTFiltroValorItem(this.f28598a, this.f28599b);
        this.f17060u = b2.a.f5233a.k();
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        short s10 = this.f17048i;
        if (s10 == 1) {
            b2.h m10 = b2.a.f5233a.m();
            this.f17056q = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("SDTFiltroAtributoEnv"));
            this.f17056q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17061v.Z(false)));
            this.f17057r = b2.a.f5233a.c("log_guarda", this.f17056q);
            this.f17049j = (short) 0;
            this.f17050k = (short) 0;
            this.f17051l = 1;
            while (this.f17051l <= this.f17061v.size()) {
                SdtSdtFiltroAtributo_SdtFiltroAtributoItem sdtSdtFiltroAtributo_SdtFiltroAtributoItem = (SdtSdtFiltroAtributo_SdtFiltroAtributoItem) this.f17061v.elementAt(this.f17051l - 1);
                this.f17063x = sdtSdtFiltroAtributo_SdtFiltroAtributoItem;
                this.f17062w = sdtSdtFiltroAtributo_SdtFiltroAtributoItem.getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor();
                this.f17052m = 1;
                while (this.f17052m <= this.f17062w.size()) {
                    SdtSDTFiltroValor_SDTFiltroValorItem sdtSDTFiltroValor_SDTFiltroValorItem = (SdtSDTFiltroValor_SDTFiltroValorItem) this.f17062w.elementAt(this.f17052m - 1);
                    this.f17064y = sdtSDTFiltroValor_SDTFiltroValorItem;
                    if (sdtSDTFiltroValor_SDTFiltroValorItem.getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorseleccion()) {
                        if (this.f17049j == 0) {
                            sb2 = new StringBuilder();
                            str = d0.trim(this.f17055p);
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append(d0.trim(this.f17055p));
                            str = "|";
                        }
                        sb2.append(str);
                        sb2.append(d0.trim(this.f17064y.getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Atid()));
                        sb2.append(":");
                        sb2.append(d0.trim(this.f17064y.getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorid()));
                        this.f17055p = sb2.toString();
                        this.f17049j = (short) (this.f17049j + 1);
                    }
                    this.f17052m++;
                }
                this.f17051l++;
            }
            b2.h m11 = b2.a.f5233a.m();
            this.f17056q = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("SDTFiltroAtributoEnv"));
            this.f17056q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17055p));
            this.f17057r = b2.a.f5233a.c("log_guarda", this.f17056q);
            this.f17060u.c("FiltroAtributos", this.f17055p);
        } else if (s10 == 9) {
            this.f17060u.a("FiltroAtributos");
        } else if (s10 == 2) {
            this.f17053n = 1L;
            while (this.f17053n <= this.f17061v.size()) {
                this.f17054o = 1L;
                while (this.f17054o <= ((SdtSdtFiltroAtributo_SdtFiltroAtributoItem) this.f17061v.elementAt(((int) this.f17053n) - 1)).getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor().size()) {
                    ((SdtSDTFiltroValor_SDTFiltroValorItem) ((SdtSdtFiltroAtributo_SdtFiltroAtributoItem) this.f17061v.elementAt(((int) this.f17053n) - 1)).getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor().elementAt(((int) this.f17054o) - 1)).setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorseleccion(false);
                    this.f17054o++;
                }
                this.f17053n++;
            }
            this.f17060u.a("FiltroAtributos");
            this.f17055p = "";
        } else if (s10 == 3) {
            this.f17061v.H(this.f17060u.b("SDTFiltroAtributo"), null);
        }
        i();
    }
}
