package com.artech.base.synchronization.dps;

import b2.g;
import b2.h;
import h2.p;
import h2.u0;
import h2.y;
import java.util.Date;
import java.util.LinkedList;
import java.util.UUID;
import m6.f;
import m6.n;

/* loaded from: classes.dex */
public final class getpendingeventandcheckpointsbytimestamp extends y implements g {
    private String[] A;
    private String[] B;
    private Date[] C;
    private p D;
    private SdtGxSynchroEventSDT_GxSynchroEventSDTItem E;

    /* renamed from: i, reason: collision with root package name */
    private short f6309i;

    /* renamed from: j, reason: collision with root package name */
    private short f6310j;

    /* renamed from: k, reason: collision with root package name */
    private short f6311k;

    /* renamed from: l, reason: collision with root package name */
    private short f6312l;

    /* renamed from: m, reason: collision with root package name */
    private String f6313m;

    /* renamed from: n, reason: collision with root package name */
    private Date f6314n;

    /* renamed from: o, reason: collision with root package name */
    private String f6315o;

    /* renamed from: p, reason: collision with root package name */
    private String f6316p;

    /* renamed from: q, reason: collision with root package name */
    private String f6317q;

    /* renamed from: r, reason: collision with root package name */
    private String f6318r;

    /* renamed from: s, reason: collision with root package name */
    private UUID f6319s;

    /* renamed from: t, reason: collision with root package name */
    private p[] f6320t;

    /* renamed from: u, reason: collision with root package name */
    private n f6321u;

    /* renamed from: v, reason: collision with root package name */
    private short[] f6322v;

    /* renamed from: w, reason: collision with root package name */
    private UUID[] f6323w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f6324x;

    /* renamed from: y, reason: collision with root package name */
    private short[] f6325y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f6326z;

    public getpendingeventandcheckpointsbytimestamp(int i10) {
        super(i10, new u0(getpendingeventandcheckpointsbytimestamp.class), "");
    }

    private void k(short s10, p[] pVarArr) {
        this.f6309i = s10;
        this.f6320t = pVarArr;
        l();
        this.D = this.f6320t[0];
        m();
    }

    private void m() {
        this.f6321u.g(0, new Object[]{new Object[]{new Short(this.f6309i), new Short(this.f6310j)}, new int[]{2, 2}});
        this.f6321u.f(0, new Object[]{new Short(this.f6309i)});
        while (this.f6321u.a(0) != 101) {
            this.f6310j = this.f6322v[0];
            this.f6319s = this.f6323w[0];
            this.f6318r = this.f6324x[0];
            this.f6311k = this.f6325y[0];
            this.f6315o = this.f6326z[0];
            this.f6316p = this.A[0];
            this.f6317q = this.B[0];
            this.f6314n = this.C[0];
            SdtGxSynchroEventSDT_GxSynchroEventSDTItem sdtGxSynchroEventSDT_GxSynchroEventSDTItem = new SdtGxSynchroEventSDT_GxSynchroEventSDTItem(this.f28598a, this.f28599b);
            this.E = sdtGxSynchroEventSDT_GxSynchroEventSDTItem;
            this.D.l(sdtGxSynchroEventSDT_GxSynchroEventSDTItem, 0);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventid(this.f6319s);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventtimestamp(this.f6314n);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventbc(this.f6318r);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventaction(this.f6311k);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventdata(this.f6315o);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventstatus(this.f6310j);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventerrors(this.f6316p);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventfiles(this.f6317q);
            this.f6321u.e(0);
        }
        this.f6321u.c(0);
        i();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        p[] pVarArr = {new p()};
        try {
            j((short) h2.g.K2(hVar.k("PendingEventStatus"), "."), pVarArr);
            LinkedList linkedList = new LinkedList();
            if (pVarArr[0] != null) {
                for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                    SdtGxSynchroEventSDT_GxSynchroEventSDTItem sdtGxSynchroEventSDT_GxSynchroEventSDTItem = (SdtGxSynchroEventSDT_GxSynchroEventSDTItem) pVarArr[0].elementAt(i10);
                    b2.d j10 = b2.a.f5233a.j("genexus.sd.synchronization", "SynchronizationEventList.SynchronizationEventListItem", null);
                    sdtGxSynchroEventSDT_GxSynchroEventSDTItem.sdttoentity(j10);
                    linkedList.add(j10);
                }
            }
            hVar.b("ReturnValue", linkedList);
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f6320t[0] = this.D;
        h();
        g();
    }

    public void j(short s10, p[] pVarArr) {
        k(s10, pVarArr);
    }

    public void l() {
        this.D = new p(SdtGxSynchroEventSDT_GxSynchroEventSDTItem.class, "GxSynchroEventSDT.GxSynchroEventSDTItem", "PendingEvents", this.f28598a);
        this.f6313m = "";
        this.f6322v = new short[1];
        this.f6323w = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.f6324x = new String[]{""};
        this.f6325y = new short[1];
        this.f6326z = new String[]{""};
        this.A = new String[]{""};
        this.B = new String[]{""};
        this.C = new Date[]{h2.g.D1()};
        this.f6319s = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f6318r = "";
        this.f6315o = "";
        this.f6316p = "";
        this.f6317q = "";
        this.f6314n = h2.g.V1(h2.g.D1());
        this.E = new SdtGxSynchroEventSDT_GxSynchroEventSDTItem(this.f28598a, this.f28599b);
        this.f6321u = new f(this.f28599b, this.f28598a, new b(), new Object[]{new Object[]{this.f6322v, this.f6323w, this.f6324x, this.f6325y, this.f6326z, this.A, this.B, this.C}});
        this.f6312l = (short) 0;
    }
}
