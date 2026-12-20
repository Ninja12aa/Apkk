package com.lacomerapp;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class pconsultasucursalesdos extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19314i;

    /* renamed from: j, reason: collision with root package name */
    private short f19315j;

    /* renamed from: k, reason: collision with root package name */
    private int f19316k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f19317l;

    /* renamed from: m, reason: collision with root package name */
    private String f19318m;

    /* renamed from: n, reason: collision with root package name */
    private String f19319n;

    /* renamed from: o, reason: collision with root package name */
    private String f19320o;

    /* renamed from: p, reason: collision with root package name */
    private String f19321p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p[] f19322q;

    /* renamed from: r, reason: collision with root package name */
    private s6.c f19323r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p f19324s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f19325t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDTServSucGeo_SDTServSucGeoItem f19326u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTSucursalGeo_SDTSucursalGeoItem f19327v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTService f19328w;

    public pconsultasucursalesdos(int i10) {
        super(i10, new u0(pconsultasucursalesdos.class), "");
    }

    private void k(h2.p[] pVarArr) {
        this.f19322q = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = (SdtSDTSucursalGeo_SDTSucursalGeoItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSucursalGeo.SDTSucursalGeoItem", null, f10);
                sdtSDTSucursalGeo_SDTSucursalGeoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTSucursalGeo", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19322q[0] = this.f19325t;
        h();
        g();
    }

    public void j(h2.p[] pVarArr) {
        k(pVarArr);
    }

    public void l() {
        this.f19325t = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19318m = "";
        this.f19323r = new s6.c();
        this.f19319n = "";
        this.f19317l = new String[1];
        this.f19328w = new SdtSDTService(this.f28598a, this.f28599b);
        this.f19324s = new h2.p(SdtSDTServSucGeo_SDTServSucGeoItem.class, "SDTServSucGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19326u = new SdtSDTServSucGeo_SDTServSucGeoItem(this.f28598a, this.f28599b);
        this.f19327v = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
        this.f19320o = "";
        this.f19321p = "";
    }

    protected void m() {
        this.f19318m = "ConsultaSucursalGeolocalizacionDos";
        this.f19323r.b(HttpHeaders.ACCEPT, "application/json;charset=UTF-8");
        this.f19323r.b(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8");
        this.f19317l[0] = this.f19319n;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("ConsultaSucursalGeolocalizacionDos", this.f19317l);
        String str = this.f19317l[0];
        this.f19319n = str;
        this.f19328w.fromJSonString(str, null);
        this.f19323r.q(this.f19328w.getgxTv_SdtSDTService_Serviciohost());
        this.f19323r.s(this.f19328w.getgxTv_SdtSDTService_Servicioport());
        this.f19323r.p(this.f19328w.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f19323r.v(this.f19328w.getgxTv_SdtSDTService_Serviciosecure());
        this.f19323r.f(HttpMethods.GET, this.f19318m);
        if (this.f19323r.h() == 0) {
            this.f19324s.H(this.f19323r.o(), null);
            this.f19316k = 1;
            while (this.f19316k <= this.f19324s.size()) {
                SdtSDTServSucGeo_SDTServSucGeoItem sdtSDTServSucGeo_SDTServSucGeoItem = (SdtSDTServSucGeo_SDTServSucGeoItem) this.f19324s.elementAt(this.f19316k - 1);
                this.f19326u = sdtSDTServSucGeo_SDTServSucGeoItem;
                if (sdtSDTServSucGeo_SDTServSucGeoItem.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Serviciolacomer() == 1) {
                    SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
                    this.f19327v = sdtSDTSucursalGeo_SDTSucursalGeoItem;
                    sdtSDTSucursalGeo_SDTSucursalGeoItem.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succid());
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succidvirtual());
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Direccion(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Direccion());
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Horario(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Horario());
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Telefono(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Telefono());
                    String str2 = this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Sucursal();
                    this.f19320o = str2;
                    this.f19314i = (short) d0.len(d0.trim(str2));
                    short strSearch = (short) (d0.strSearch(this.f19320o, ")", 1) + 1);
                    this.f19315j = strSearch;
                    String substring = d0.substring(this.f19320o, strSearch, this.f19314i);
                    this.f19320o = substring;
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal(d0.ltrim(substring));
                    this.f19327v.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Geolocation(d0.str(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Latitud(), 10, 6) + "," + d0.str(this.f19326u.getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Longitud(), 10, 6));
                    this.f19325t.l(this.f19327v, 0);
                }
                this.f19316k++;
            }
            this.f19319n = this.f19326u.toJSonString(false, true);
        } else {
            this.f19321p = "Ocurrio un error, intente nuevamente por favor";
        }
        i();
    }

    public pconsultasucursalesdos(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
