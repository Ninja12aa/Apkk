package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class pobtienemonederoslista extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19401i;

    /* renamed from: j, reason: collision with root package name */
    private h2.p[] f19402j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f19403k;

    public pobtienemonederoslista(int i10) {
        super(i10, new u0(pobtienemonederoslista.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19401i = str;
        this.f19402j = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("WalletJSON"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtWallets_sdtWalletsItem sdtsdtWallets_sdtWalletsItem = (SdtsdtWallets_sdtWalletsItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtWallets.sdtWalletsItem", null, f10);
                sdtsdtWallets_sdtWalletsItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtWallets", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19402j[0] = this.f19403k;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19403k = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        if (d0.strcmp("", this.f19401i) != 0) {
            this.f19403k.H(this.f19401i, null);
        }
        i();
    }

    public pobtienemonederoslista(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
