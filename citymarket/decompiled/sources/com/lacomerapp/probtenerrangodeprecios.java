package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class probtenerrangodeprecios extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String[] f19674i;

    /* renamed from: j, reason: collision with root package name */
    private String f19675j;

    /* renamed from: k, reason: collision with root package name */
    private SdtSDTRangoDePrecios[] f19676k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDTRangoDePrecios f19677l;

    public probtenerrangodeprecios(int i10) {
        super(i10, new u0(probtenerrangodeprecios.class), "");
    }

    private void k(SdtSDTRangoDePrecios[] sdtSDTRangoDePreciosArr) {
        this.f19676k = sdtSDTRangoDePreciosArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTRangoDePrecios[] sdtSDTRangoDePreciosArr = {new SdtSDTRangoDePrecios()};
        j(sdtSDTRangoDePreciosArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTRangoDePrecios", null);
        SdtSDTRangoDePrecios sdtSDTRangoDePrecios = sdtSDTRangoDePreciosArr[0];
        if (sdtSDTRangoDePrecios != null) {
            sdtSDTRangoDePrecios.sdttoentity(j10);
        }
        hVar.b("SDTRangoDePrecios", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19676k[0] = this.f19677l;
        h();
        g();
    }

    public void j(SdtSDTRangoDePrecios[] sdtSDTRangoDePreciosArr) {
        k(sdtSDTRangoDePreciosArr);
    }

    public void l() {
        this.f19677l = new SdtSDTRangoDePrecios(this.f28598a, this.f28599b);
        this.f19675j = "";
        this.f19674i = new String[1];
    }

    protected void m() {
        this.f19677l = new SdtSDTRangoDePrecios(this.f28598a, this.f28599b);
        this.f19674i[0] = this.f19675j;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("MinValue", this.f19674i);
        String str = this.f19674i[0];
        this.f19675j = str;
        this.f19677l.setgxTv_SdtSDTRangoDePrecios_Minvalue((int) d0.lval(str));
        this.f19674i[0] = this.f19675j;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("MaxValue", this.f19674i);
        String str2 = this.f19674i[0];
        this.f19675j = str2;
        this.f19677l.setgxTv_SdtSDTRangoDePrecios_Maxvalue((int) d0.lval(str2));
        this.f19674i[0] = this.f19675j;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("Step", this.f19674i);
        String str3 = this.f19674i[0];
        this.f19675j = str3;
        this.f19677l.setgxTv_SdtSDTRangoDePrecios_Step((int) d0.lval(str3));
        i();
    }
}
