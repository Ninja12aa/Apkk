package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdvalidaarticulos_level_detail extends y implements b2.g {
    private SdtSDValidaArticulos_Level_DetailSdt[] A;
    private b2.b B;
    private h2.p C;
    private h2.p[] D;
    private SdtSDValidaArticulos_Level_DetailSdt E;

    /* renamed from: i, reason: collision with root package name */
    private int f22307i;

    /* renamed from: j, reason: collision with root package name */
    private int f22308j;

    /* renamed from: k, reason: collision with root package name */
    private long f22309k;

    /* renamed from: l, reason: collision with root package name */
    private long f22310l;

    /* renamed from: m, reason: collision with root package name */
    private String f22311m;

    /* renamed from: n, reason: collision with root package name */
    private String f22312n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f22313o;

    /* renamed from: p, reason: collision with root package name */
    private String f22314p;

    /* renamed from: q, reason: collision with root package name */
    private String f22315q;

    /* renamed from: r, reason: collision with root package name */
    private String f22316r;

    /* renamed from: s, reason: collision with root package name */
    private String f22317s;

    /* renamed from: t, reason: collision with root package name */
    private String f22318t;

    /* renamed from: u, reason: collision with root package name */
    private String f22319u;

    /* renamed from: v, reason: collision with root package name */
    private String f22320v;

    /* renamed from: w, reason: collision with root package name */
    private String f22321w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f22322x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f22323y;

    /* renamed from: z, reason: collision with root package name */
    private List f22324z;

    public sdvalidaarticulos_level_detail(int i10) {
        super(i10, new u0(sdvalidaarticulos_level_detail.class), "");
    }

    private void k(String str, String str2, long j10, int i10, long j11, String str3, int i11, SdtSDValidaArticulos_Level_DetailSdt[] sdtSDValidaArticulos_Level_DetailSdtArr) {
        this.f22316r = str;
        this.f22317s = str2;
        this.f22309k = j10;
        this.f22307i = i10;
        this.f22310l = j11;
        this.f22318t = str3;
        this.f22308j = i11;
        this.A = sdtSDValidaArticulos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDValidaArticulos_Level_DetailSdt[] sdtSDValidaArticulos_Level_DetailSdtArr = {new SdtSDValidaArticulos_Level_DetailSdt()};
        j(hVar.k("Origen"), hVar.k("AutBinW"), d0.lval(hVar.k("carritoId")), (int) d0.lval(hVar.k("nuevaSucursalId")), d0.lval(hVar.k("nuevaSucursalIdVirtual")), hVar.k("sucNuevaDes"), (int) d0.lval(hVar.k("gxid")), sdtSDValidaArticulos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDValidaArticulos_Level_Detail", null);
        SdtSDValidaArticulos_Level_DetailSdt sdtSDValidaArticulos_Level_DetailSdt = sdtSDValidaArticulos_Level_DetailSdtArr[0];
        if (sdtSDValidaArticulos_Level_DetailSdt != null) {
            sdtSDValidaArticulos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.E;
        h();
        g();
    }

    public void j(String str, String str2, long j10, int i10, long j11, String str3, int i11, SdtSDValidaArticulos_Level_DetailSdt[] sdtSDValidaArticulos_Level_DetailSdtArr) {
        k(str, str2, j10, i10, j11, str3, i11, sdtSDValidaArticulos_Level_DetailSdtArr);
    }

    public void l() {
        this.E = new SdtSDValidaArticulos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22311m = "";
        this.B = b2.a.f5233a.k();
        this.f22319u = "";
        this.f22312n = "";
        this.C = new h2.p(SdtSDTArtNoDisp_SDTArtNoDispItem.class, "SDTArtNoDispItem", "LaComerApp_PerfHorario", this.f28598a);
        this.D = new h2.p[1];
        this.f22320v = "";
        this.f22313o = new String[1];
        this.f22314p = "";
        this.f22321w = "";
        this.f22315q = "SDValidaArticulos";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f22308j, 8, 0);
        this.f22311m = str;
        if (d0.strcmp(this.B.b(str), "") == 0) {
            String str2 = this.f22319u;
            this.f22312n = str2;
            this.f22313o[0] = str2;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f22313o);
            String str3 = this.f22313o[0];
            this.f22312n = str3;
            this.f22319u = str3;
            b2.h m10 = b2.a.f5233a.m();
            this.f22322x = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22317s));
            this.f22322x.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22319u));
            this.f22322x.b("2", d0.trim(d0.str(this.f22307i, 8, 0)));
            this.f22322x.b("3", d0.trim(d0.str(this.f22310l, 10, 0)));
            this.f22322x.b("4", d0.trim(d0.str(this.f22309k, 14, 0)));
            this.f22322x.b("5", d0.trim(d0.str(1L, 4, 0)));
            this.D[0] = this.C;
            this.f22313o[0] = this.f22320v;
            b2.h c10 = b2.a.f5233a.c("validaartensucursal", this.f22322x);
            this.f22323y = c10;
            if (c10 != null) {
                this.C = new h2.p();
                List<b2.d> list = (List) this.f22323y.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22324z = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTArtNoDisp_SDTArtNoDispItem sdtSDTArtNoDisp_SDTArtNoDispItem = new SdtSDTArtNoDisp_SDTArtNoDispItem();
                        sdtSDTArtNoDisp_SDTArtNoDispItem.entitytosdt(dVar);
                        this.C.add(sdtSDTArtNoDisp_SDTArtNoDispItem);
                    }
                }
                this.f22320v = this.f22323y.k("2");
            }
            if (this.C.size() > 0) {
                this.f22314p = "La sucursal " + this.f22318t + " no tiene los siguientes artículos";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f22321w);
                sb2.append(d0.strcmp(this.f22321w, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtmsg\",\"Caption\",\"");
                sb2.append(d0.encodeJSON(this.f22314p));
                sb2.append("\"]");
                this.f22321w = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f22321w);
                sb3.append(d0.strcmp(this.f22321w, "") == 0 ? "" : ", ");
                sb3.append("[\"Tablebotones\",\"Visible\",\"1\"]");
                this.f22321w = sb3.toString();
            }
            this.B.setObject(this.f22311m + "gxvar_Sdtartnodisp", this.C);
            this.B.c(this.f22311m, "true");
        } else {
            this.C = (h2.p) this.B.getObject(this.f22311m + "gxvar_Sdtartnodisp");
        }
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Sdtartnodisp(this.C);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Origen(this.f22316r);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Pgmname(this.f22315q);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Autbinw(this.f22317s);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalid(this.f22307i);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalidvirtual(this.f22310l);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Carritoid(this.f22309k);
        this.E.setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Gxdynprop("[ " + this.f22321w + " ]");
        this.f22321w = "";
        i();
    }
}
