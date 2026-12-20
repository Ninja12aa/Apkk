package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdplanesmsi_level_detail extends y implements b2.g {
    private SdtsdPlanesMSI_Level_DetailSdt A;

    /* renamed from: i, reason: collision with root package name */
    private int f21296i;

    /* renamed from: j, reason: collision with root package name */
    private long f21297j;

    /* renamed from: k, reason: collision with root package name */
    private long f21298k;

    /* renamed from: l, reason: collision with root package name */
    private String f21299l;

    /* renamed from: m, reason: collision with root package name */
    private String f21300m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f21301n;

    /* renamed from: o, reason: collision with root package name */
    private String f21302o;

    /* renamed from: p, reason: collision with root package name */
    private String f21303p;

    /* renamed from: q, reason: collision with root package name */
    private String f21304q;

    /* renamed from: r, reason: collision with root package name */
    private String f21305r;

    /* renamed from: s, reason: collision with root package name */
    private b2.h f21306s;

    /* renamed from: t, reason: collision with root package name */
    private b2.h f21307t;

    /* renamed from: u, reason: collision with root package name */
    private List f21308u;

    /* renamed from: v, reason: collision with root package name */
    private SdtsdPlanesMSI_Level_DetailSdt[] f21309v;

    /* renamed from: w, reason: collision with root package name */
    private b2.b f21310w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f21311x;

    /* renamed from: y, reason: collision with root package name */
    private h2.p f21312y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p[] f21313z;

    public sdplanesmsi_level_detail(int i10) {
        super(i10, new u0(sdplanesmsi_level_detail.class), "");
    }

    private void k(long j10, long j11, String str, String str2, int i10, SdtsdPlanesMSI_Level_DetailSdt[] sdtsdPlanesMSI_Level_DetailSdtArr) {
        this.f21297j = j10;
        this.f21298k = j11;
        this.f21302o = str;
        this.f21303p = str2;
        this.f21296i = i10;
        this.f21309v = sdtsdPlanesMSI_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdPlanesMSI_Level_DetailSdt[] sdtsdPlanesMSI_Level_DetailSdtArr = {new SdtsdPlanesMSI_Level_DetailSdt()};
        j(d0.lval(hVar.k("SuccId")), d0.lval(hVar.k("CarritoArtEan")), hVar.k("PlanesMSIJson"), hVar.k("AutBinW"), (int) d0.lval(hVar.k("gxid")), sdtsdPlanesMSI_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sdPlanesMSI_Level_Detail", null);
        SdtsdPlanesMSI_Level_DetailSdt sdtsdPlanesMSI_Level_DetailSdt = sdtsdPlanesMSI_Level_DetailSdtArr[0];
        if (sdtsdPlanesMSI_Level_DetailSdt != null) {
            sdtsdPlanesMSI_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21309v[0] = this.A;
        h();
        g();
    }

    public void j(long j10, long j11, String str, String str2, int i10, SdtsdPlanesMSI_Level_DetailSdt[] sdtsdPlanesMSI_Level_DetailSdtArr) {
        k(j10, j11, str, str2, i10, sdtsdPlanesMSI_Level_DetailSdtArr);
    }

    public void l() {
        this.A = new SdtsdPlanesMSI_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21299l = "";
        this.f21310w = b2.a.f5233a.k();
        this.f21304q = "";
        this.f21300m = "";
        this.f21301n = new String[1];
        this.f21311x = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21312y = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21313z = new h2.p[1];
        this.f21305r = "";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21296i, 8, 0);
        this.f21299l = str;
        if (d0.strcmp(this.f21310w.b(str), "") == 0) {
            String str2 = this.f21304q;
            this.f21300m = str2;
            this.f21301n[0] = str2;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f21301n);
            String str3 = this.f21301n[0];
            this.f21300m = str3;
            this.f21304q = str3;
            this.f21312y = this.f21311x;
            b2.h m10 = b2.a.f5233a.m();
            this.f21306s = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21303p));
            this.f21306s.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21304q));
            this.f21306s.b("2", d0.trim(d0.str(this.f21297j, 10, 0)));
            this.f21306s.b("3", d0.trim(d0.str(this.f21298k, 14, 0)));
            this.f21306s.b("4", d0.trim(this.f21302o));
            this.f21313z[0] = this.f21312y;
            b2.h c10 = b2.a.f5233a.c("serviceplanesmsi", this.f21306s);
            this.f21307t = c10;
            if (c10 != null) {
                this.f21312y = new h2.p();
                List<b2.d> list = (List) this.f21307t.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f21308u = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtsdtPlanesMSI_sdtPlanesMSIItem sdtsdtPlanesMSI_sdtPlanesMSIItem = new SdtsdtPlanesMSI_sdtPlanesMSIItem();
                        sdtsdtPlanesMSI_sdtPlanesMSIItem.entitytosdt(dVar);
                        this.f21312y.add(sdtsdtPlanesMSI_sdtPlanesMSIItem);
                    }
                }
            }
            this.f21311x = this.f21312y;
            new SdtClientStorage(this.f28598a, this.f28599b).m("@@ARTICULO_PLAN_MSI", this.f21311x.Z(false));
            this.f21310w.c(this.f21299l, "true");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f21305r);
        sb2.append(d0.strcmp(this.f21305r, "") == 0 ? "" : ", ");
        sb2.append("[\"Compplanesmsi\",\"Object\",\"sd:compplanesmsi\"]");
        this.f21305r = sb2.toString();
        this.A.setgxTv_SdtsdPlanesMSI_Level_DetailSdt_Autbinw(this.f21303p);
        this.A.setgxTv_SdtsdPlanesMSI_Level_DetailSdt_Gxdynprop("[ " + this.f21305r + " ]");
        this.f21305r = "";
        i();
    }
}
