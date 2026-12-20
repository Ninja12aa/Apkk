package com.lacomerapp;

import com.genexuscore.genexus.common.SdtLog;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicetime_001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18511i;

    /* renamed from: j, reason: collision with root package name */
    private short f18512j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f18513k;

    /* renamed from: l, reason: collision with root package name */
    private long f18514l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18515m;

    /* renamed from: n, reason: collision with root package name */
    private Date f18516n;

    /* renamed from: o, reason: collision with root package name */
    private Date f18517o;

    /* renamed from: p, reason: collision with root package name */
    private String f18518p;

    /* renamed from: q, reason: collision with root package name */
    private String f18519q;

    /* renamed from: r, reason: collision with root package name */
    private Date[] f18520r;

    public ldevicetime_001(int i10) {
        super(i10, new u0(ldevicetime_001.class), "");
    }

    private void k(String str, Date date, Date[] dateArr) {
        this.f18518p = str;
        this.f18515m = date;
        this.f18520r = dateArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        d0.nullDate();
        Date[] dateArr = {d0.nullDate()};
        j(hVar.k("Text"), d0.charToTimeREST(hVar.k("Nows")), dateArr);
        hVar.b("aNows", d0.timeMsToCharREST(dateArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18520r[0] = this.f18516n;
        h();
        g();
    }

    public void j(String str, Date date, Date[] dateArr) {
        k(str, date, dateArr);
    }

    public void l() {
        this.f18516n = d0.resetTime(d0.nullDate());
        this.f18513k = new short[1];
        this.f18517o = d0.resetTime(d0.nullDate());
        this.f18519q = "";
    }

    protected void m() {
        short s10 = this.f18511i;
        this.f18512j = s10;
        this.f18513k[0] = s10;
        new lentorno_001(this.f28598a, this.f28599b).j(this.f18513k);
        short s11 = this.f18513k[0];
        this.f18512j = s11;
        this.f18511i = s11;
        if (s11 == 1) {
            this.f18516n = d0.nowms();
            this.f18517o = d0.dateCompare(d0.nullDate(), this.f18515m) ? this.f18516n : this.f18515m;
            while (this.f18517o.before(this.f18516n)) {
                this.f18517o = d0.dtaddms(this.f18517o, h2.k.b(h2.k.f("0.001").multiply(h2.k.d(1L))));
                this.f18514l++;
            }
            this.f18519q = "[ " + d0.trim(this.f28600c.ttoc(this.f18516n, 10, 12, 0, 3, o2.f23978c, ":", " ")) + " :: " + this.f28600c.ttoc(this.f18517o, 10, 12, 0, 3, o2.f23978c, ":", " ") + " :: " + d0.trim(d0.str(this.f18514l, 15, 0)) + " ms ] " + this.f18518p;
            new SdtLog(this.f28598a, this.f28599b).k(this.f18519q, "TIME_EXECUTE");
            this.f18516n = d0.nowms();
        }
        i();
    }
}
