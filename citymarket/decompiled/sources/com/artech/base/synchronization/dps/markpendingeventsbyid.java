package com.artech.base.synchronization.dps;

import b2.g;
import b2.h;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.UUID;
import m6.f;
import m6.n;

/* loaded from: classes.dex */
public final class markpendingeventsbyid extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private short f6345i;

    /* renamed from: j, reason: collision with root package name */
    private short f6346j;

    /* renamed from: k, reason: collision with root package name */
    private UUID f6347k;

    /* renamed from: l, reason: collision with root package name */
    private UUID[] f6348l;

    /* renamed from: m, reason: collision with root package name */
    private short[] f6349m;

    /* renamed from: n, reason: collision with root package name */
    private n f6350n;

    public markpendingeventsbyid(int i10) {
        super(i10, new u0(markpendingeventsbyid.class), "");
    }

    private void k(UUID[] uuidArr, short[] sArr) {
        this.f6347k = uuidArr[0];
        this.f6348l = uuidArr;
        this.f6345i = sArr[0];
        this.f6349m = sArr;
        l();
        m();
    }

    private void m() {
        this.f6350n.f(0, new Object[]{new Short(this.f6345i), this.f6347k});
        i();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        UUID[] uuidArr = {UUID.fromString("00000000-0000-0000-0000-000000000000")};
        short[] sArr = {0};
        try {
            uuidArr[0] = h2.g.r2(hVar.k("PendingEventId"));
            sArr[0] = (short) h2.g.K2(hVar.k("PendingEventStatus"), ".");
            j(uuidArr, sArr);
            hVar.b("PendingEventId", h2.g.E2(uuidArr[0].toString()));
            hVar.b("PendingEventStatus", h2.g.E2(d0.str(sArr[0], 4, 0)));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f6348l[0] = this.f6347k;
        this.f6349m[0] = this.f6345i;
        h();
        g();
    }

    public void j(UUID[] uuidArr, short[] sArr) {
        k(uuidArr, sArr);
    }

    public void l() {
        this.f6350n = new f(this.f28599b, this.f28598a, new d(), new Object[]{new Object[0]});
        this.f6346j = (short) 0;
    }
}
