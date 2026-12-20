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
public final class getpendingeventbytimestamp extends y implements g {
    private String[] A;
    private String[] B;
    private Date[] C;
    private p D;
    private SdtGxSynchroEventSDT_GxSynchroEventSDTItem E;

    /* renamed from: i, reason: collision with root package name */
    private short f6327i;

    /* renamed from: j, reason: collision with root package name */
    private short f6328j;

    /* renamed from: k, reason: collision with root package name */
    private short f6329k;

    /* renamed from: l, reason: collision with root package name */
    private short f6330l;

    /* renamed from: m, reason: collision with root package name */
    private String f6331m;

    /* renamed from: n, reason: collision with root package name */
    private Date f6332n;

    /* renamed from: o, reason: collision with root package name */
    private String f6333o;

    /* renamed from: p, reason: collision with root package name */
    private String f6334p;

    /* renamed from: q, reason: collision with root package name */
    private String f6335q;

    /* renamed from: r, reason: collision with root package name */
    private String f6336r;

    /* renamed from: s, reason: collision with root package name */
    private UUID f6337s;

    /* renamed from: t, reason: collision with root package name */
    private p[] f6338t;

    /* renamed from: u, reason: collision with root package name */
    private n f6339u;

    /* renamed from: v, reason: collision with root package name */
    private short[] f6340v;

    /* renamed from: w, reason: collision with root package name */
    private UUID[] f6341w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f6342x;

    /* renamed from: y, reason: collision with root package name */
    private short[] f6343y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f6344z;

    public getpendingeventbytimestamp(int i10) {
        super(i10, new u0(getpendingeventbytimestamp.class), "");
    }

    private void k(short s10, p[] pVarArr) {
        this.f6327i = s10;
        this.f6338t = pVarArr;
        l();
        this.D = this.f6338t[0];
        m();
    }

    private void m() {
        this.f6339u.g(0, new Object[]{new Object[]{new Short(this.f6327i), new Short(this.f6328j)}, new int[]{2, 2}});
        this.f6339u.f(0, new Object[]{new Short(this.f6327i)});
        while (this.f6339u.a(0) != 101) {
            this.f6328j = this.f6340v[0];
            this.f6337s = this.f6341w[0];
            this.f6336r = this.f6342x[0];
            this.f6329k = this.f6343y[0];
            this.f6333o = this.f6344z[0];
            this.f6334p = this.A[0];
            this.f6335q = this.B[0];
            this.f6332n = this.C[0];
            SdtGxSynchroEventSDT_GxSynchroEventSDTItem sdtGxSynchroEventSDT_GxSynchroEventSDTItem = new SdtGxSynchroEventSDT_GxSynchroEventSDTItem(this.f28598a, this.f28599b);
            this.E = sdtGxSynchroEventSDT_GxSynchroEventSDTItem;
            this.D.l(sdtGxSynchroEventSDT_GxSynchroEventSDTItem, 0);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventid(this.f6337s);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventtimestamp(this.f6332n);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventbc(this.f6336r);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventaction(this.f6329k);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventdata(this.f6333o);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventstatus(this.f6328j);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventerrors(this.f6334p);
            this.E.setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventfiles(this.f6335q);
            this.f6339u.e(0);
        }
        this.f6339u.c(0);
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
        this.f6338t[0] = this.D;
        h();
        g();
    }

    public void j(short s10, p[] pVarArr) {
        k(s10, pVarArr);
    }

    public void l() {
        this.D = new p(SdtGxSynchroEventSDT_GxSynchroEventSDTItem.class, "GxSynchroEventSDT.GxSynchroEventSDTItem", "PendingEvents", this.f28598a);
        this.f6331m = "";
        this.f6340v = new short[1];
        this.f6341w = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.f6342x = new String[]{""};
        this.f6343y = new short[1];
        this.f6344z = new String[]{""};
        this.A = new String[]{""};
        this.B = new String[]{""};
        this.C = new Date[]{h2.g.D1()};
        this.f6337s = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f6336r = "";
        this.f6333o = "";
        this.f6334p = "";
        this.f6335q = "";
        this.f6332n = h2.g.V1(h2.g.D1());
        this.E = new SdtGxSynchroEventSDT_GxSynchroEventSDTItem(this.f28598a, this.f28599b);
        this.f6339u = new f(this.f28599b, this.f28598a, new c(), new Object[]{new Object[]{this.f6340v, this.f6341w, this.f6342x, this.f6343y, this.f6344z, this.A, this.B, this.C}});
        this.f6330l = (short) 0;
    }
}
