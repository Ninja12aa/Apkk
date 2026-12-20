package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class lsdforma_cambiatarjetaseleccionada extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18737i;

    /* renamed from: j, reason: collision with root package name */
    private String f18738j;

    /* renamed from: k, reason: collision with root package name */
    private String f18739k;

    /* renamed from: l, reason: collision with root package name */
    private String f18740l;

    /* renamed from: m, reason: collision with root package name */
    private String f18741m;

    /* renamed from: n, reason: collision with root package name */
    private String f18742n;

    /* renamed from: o, reason: collision with root package name */
    private String f18743o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p[] f18744p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f18745q;

    public lsdforma_cambiatarjetaseleccionada(int i10) {
        super(i10, new u0(lsdforma_cambiatarjetaseleccionada.class), "");
    }

    private void k(String str, String str2, h2.p[] pVarArr) {
        this.f18738j = str;
        this.f18739k = str2;
        this.f18745q = pVarArr[0];
        this.f18744p = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("Formato");
        String k11 = hVar.k("TokenId");
        List<b2.d> list = (List) hVar.a("SDTTarjetaP");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTTarjetaP sdtSDTTarjetaP = new SdtSDTTarjetaP();
                sdtSDTTarjetaP.entitytosdt(dVar);
                pVarArr[0].add(sdtSDTTarjetaP);
            }
        }
        j(k10, k11, pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTTarjetaP sdtSDTTarjetaP2 = (SdtSDTTarjetaP) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTTarjetaP", null, f10);
                sdtSDTTarjetaP2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTTarjetaP", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18744p[0] = this.f18745q;
        h();
        g();
    }

    public void j(String str, String str2, h2.p[] pVarArr) {
        k(str, str2, pVarArr);
    }

    public void l() {
        this.f18742n = "";
        this.f18740l = "";
        this.f18743o = "";
        this.f18741m = "";
    }

    protected void m() {
        p0 j10;
        String g10;
        String str;
        SdtSDTTarjetaP sdtSDTTarjetaP;
        String str2;
        if (d0.strcmp(this.f18738j, "CM") == 0) {
            this.f18742n = this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g());
            this.f18740l = h2.r.d(this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "dcb00d9d-47dc-4ae4-b258-6162974fd7fb";
        } else if (d0.strcmp(this.f18738j, "F") == 0) {
            this.f18742n = this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g());
            this.f18740l = h2.r.d(this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "4c4969c6-65b3-4ab0-a4f5-aa45c637cc41";
        } else {
            this.f18742n = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
            this.f18740l = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "6b7708e4-be0d-4737-a596-9251632454a4";
        }
        this.f18743o = j10.c(str, "", g10);
        this.f18741m = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.f18737i = (short) 1;
        while (this.f18737i <= this.f18745q.size()) {
            if (d0.strcmp(((SdtSDTTarjetaP) this.f18745q.elementAt(this.f18737i - 1)).getgxTv_SdtSDTTarjetaP_Tokenid(), this.f18739k) == 0) {
                ((SdtSDTTarjetaP) this.f18745q.elementAt(this.f18737i - 1)).setgxTv_SdtSDTTarjetaP_Check(this.f18742n);
                sdtSDTTarjetaP = (SdtSDTTarjetaP) this.f18745q.elementAt(this.f18737i - 1);
                str2 = this.f18740l;
            } else {
                ((SdtSDTTarjetaP) this.f18745q.elementAt(this.f18737i - 1)).setgxTv_SdtSDTTarjetaP_Check(this.f18743o);
                sdtSDTTarjetaP = (SdtSDTTarjetaP) this.f18745q.elementAt(this.f18737i - 1);
                str2 = this.f18741m;
            }
            sdtSDTTarjetaP.setgxTv_SdtSDTTarjetaP_Check_gxi(str2);
            this.f18737i = (short) (this.f18737i + 1);
        }
        i();
    }
}
