package com.artech.base.synchronization.dps;

import b2.g;
import b2.h;
import h2.u0;
import h2.y;
import java.util.UUID;
import m6.f;
import m6.n;

/* loaded from: classes.dex */
public final class deletependingeventsbyid extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private short f6305i;

    /* renamed from: j, reason: collision with root package name */
    private UUID f6306j;

    /* renamed from: k, reason: collision with root package name */
    private UUID[] f6307k;

    /* renamed from: l, reason: collision with root package name */
    private n f6308l;

    public deletependingeventsbyid(int i10) {
        super(i10, new u0(deletependingeventsbyid.class), "");
    }

    private void k(UUID[] uuidArr) {
        this.f6306j = uuidArr[0];
        this.f6307k = uuidArr;
        l();
        m();
    }

    private void m() {
        this.f6308l.f(0, new Object[]{this.f6306j});
        i();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        UUID[] uuidArr = {UUID.fromString("00000000-0000-0000-0000-000000000000")};
        try {
            uuidArr[0] = h2.g.r2(hVar.k("PendingEventId"));
            j(uuidArr);
            hVar.b("PendingEventId", h2.g.E2(uuidArr[0].toString()));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f6307k[0] = this.f6306j;
        h();
        g();
    }

    public void j(UUID[] uuidArr) {
        k(uuidArr);
    }

    public void l() {
        this.f6308l = new f(this.f28599b, this.f28598a, new a(), new Object[]{new Object[0]});
        this.f6305i = (short) 0;
    }
}
