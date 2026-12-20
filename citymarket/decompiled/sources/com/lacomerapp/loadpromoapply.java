package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class loadpromoapply extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18639i;

    /* renamed from: j, reason: collision with root package name */
    private String f18640j;

    /* renamed from: k, reason: collision with root package name */
    private String f18641k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p[] f18642l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f18643m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p f18644n;

    public loadpromoapply(int i10) {
        super(i10, new u0(loadpromoapply.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f18640j = str;
        this.f18642l = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("Etiqueta"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = (SdtsdtPromocionEnvioGratis_Promocion) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPromocionEnvioGratis.Promocion", null, f10);
                sdtsdtPromocionEnvioGratis_Promocion.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("PromocionEnvioGratis", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18642l[0] = this.f18644n;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f18644n = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f18641k = "";
        this.f18643m = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
    }

    protected void m() {
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k(this.f18640j);
        this.f18641k = k10;
        if (d0.strcmp("", k10) == 0 || d0.strcmp(this.f18641k, "{}") == 0) {
            this.f18644n = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        } else {
            this.f18639i = this.f18644n.H(this.f18641k, this.f18643m);
        }
        i();
    }
}
