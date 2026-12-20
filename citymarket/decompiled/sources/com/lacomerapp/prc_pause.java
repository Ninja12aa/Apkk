package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_pause extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19485i;

    /* renamed from: j, reason: collision with root package name */
    private short f19486j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f19487k;

    public prc_pause(int i10) {
        super(i10, new u0(prc_pause.class), "");
    }

    private void k(short[] sArr) {
        this.f19487k = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(new short[]{0});
        hVar.b("AuxSegundo", d0.trim(d0.str(r1[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19487k[0] = this.f19485i;
        h();
        g();
    }

    public void j(short[] sArr) {
        k(sArr);
    }

    public void l() {
    }

    protected void m() {
        short sleep = d0.sleep(3L);
        this.f19486j = sleep;
        this.f19485i = sleep;
        i();
    }
}
