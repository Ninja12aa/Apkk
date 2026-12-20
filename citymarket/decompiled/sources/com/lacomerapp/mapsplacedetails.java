package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class mapsplacedetails extends y implements b2.g {
    private SdtSDTService[] A;
    private SdtAPIPlaceDetails B;
    private SdtAPIPlaceDetails_result_address_componentsItem C;
    private SdtSDTUbicacion D;

    /* renamed from: i, reason: collision with root package name */
    private int f18837i;

    /* renamed from: j, reason: collision with root package name */
    private String f18838j;

    /* renamed from: k, reason: collision with root package name */
    private String f18839k;

    /* renamed from: l, reason: collision with root package name */
    private String f18840l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18841m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18842n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f18843o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18844p;

    /* renamed from: q, reason: collision with root package name */
    private String f18845q;

    /* renamed from: r, reason: collision with root package name */
    private String f18846r;

    /* renamed from: s, reason: collision with root package name */
    private String f18847s;

    /* renamed from: t, reason: collision with root package name */
    private String f18848t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f18849u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f18850v;

    /* renamed from: w, reason: collision with root package name */
    private b2.d f18851w;

    /* renamed from: x, reason: collision with root package name */
    private s6.c f18852x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDTUbicacion[] f18853y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDTService f18854z;

    public mapsplacedetails(int i10) {
        super(i10, new u0(mapsplacedetails.class), "");
    }

    private void l(String str, SdtSDTUbicacion[] sdtSDTUbicacionArr) {
        this.f18838j = str;
        this.f18853y = sdtSDTUbicacionArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTUbicacion[] sdtSDTUbicacionArr = {new SdtSDTUbicacion()};
        k(hVar.k("SearchedText"), sdtSDTUbicacionArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTUbicacion", null);
        SdtSDTUbicacion sdtSDTUbicacion = sdtSDTUbicacionArr[0];
        if (sdtSDTUbicacion != null) {
            sdtSDTUbicacion.sdttoentity(j10);
        }
        hVar.b("SDTUbicacion", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f18844p = false;
        this.D.setgxTv_SdtSDTUbicacion_Latitud(d0.str(this.B.getgxTv_SdtAPIPlaceDetails_Result().getgxTv_SdtAPIPlaceDetails_result_Geometry().getgxTv_SdtAPIPlaceDetails_result_geometry_Location().getgxTv_SdtAPIPlaceDetails_result_geometry_location_Lat(), 10, 5));
        this.D.setgxTv_SdtSDTUbicacion_Longitud(d0.str(this.B.getgxTv_SdtAPIPlaceDetails_Result().getgxTv_SdtAPIPlaceDetails_result_Geometry().getgxTv_SdtAPIPlaceDetails_result_geometry_Location().getgxTv_SdtAPIPlaceDetails_result_geometry_location_Lng(), 10, 5));
        this.D.setgxTv_SdtSDTUbicacion_Geolocation(this.D.getgxTv_SdtSDTUbicacion_Latitud() + "," + this.D.getgxTv_SdtSDTUbicacion_Longitud());
        this.f18837i = 1;
        while (this.f18837i <= this.B.getgxTv_SdtAPIPlaceDetails_Result().getgxTv_SdtAPIPlaceDetails_result_Address_components().size()) {
            SdtAPIPlaceDetails_result_address_componentsItem sdtAPIPlaceDetails_result_address_componentsItem = (SdtAPIPlaceDetails_result_address_componentsItem) this.B.getgxTv_SdtAPIPlaceDetails_Result().getgxTv_SdtAPIPlaceDetails_result_Address_components().elementAt(this.f18837i - 1);
            this.C = sdtAPIPlaceDetails_result_address_componentsItem;
            String Z = sdtAPIPlaceDetails_result_address_componentsItem.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types().Z(false);
            this.f18846r = Z;
            if (d0.contains(Z, "route")) {
                this.D.setgxTv_SdtSDTUbicacion_Calle(this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name());
            } else if (d0.contains(this.f18846r, "sublocality_level_1")) {
                this.D.setgxTv_SdtSDTUbicacion_Colonia(this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name());
            } else if (d0.contains(this.f18846r, "administrative_area_level_1")) {
                this.f18847s = this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name();
            } else if (d0.contains(this.f18846r, "postal_code")) {
                this.D.setgxTv_SdtSDTUbicacion_Cp(this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name());
            } else if (d0.contains(this.f18846r, "street_number")) {
                this.D.setgxTv_SdtSDTUbicacion_Numext(this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name());
            } else if (d0.contains(this.f18846r, "administrative_area_level_3")) {
                this.f18848t = this.C.getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name();
            }
            this.f18837i++;
        }
        if (d0.strcmp(this.D.getgxTv_SdtSDTUbicacion_Cp(), "") != 0) {
            this.f18841m[0] = this.D.getgxTv_SdtSDTUbicacion_Municipio();
            this.f18842n[0] = this.D.getgxTv_SdtSDTUbicacion_Estado();
            this.f18843o[0] = this.D.getgxTv_SdtSDTUbicacion_Colonia();
            new probtienemunicipio(this.f28598a, this.f28599b).j(this.D.getgxTv_SdtSDTUbicacion_Cp(), this.f18841m, this.f18842n, this.f18843o);
            this.D.setgxTv_SdtSDTUbicacion_Municipio(this.f18841m[0]);
            this.D.setgxTv_SdtSDTUbicacion_Estado(this.f18842n[0]);
            this.D.setgxTv_SdtSDTUbicacion_Colonia(this.f18843o[0]);
        }
        if (d0.strcmp(d0.trim(this.D.getgxTv_SdtSDTUbicacion_Municipio()), "") == 0 && d0.strcmp(d0.trim(this.D.getgxTv_SdtSDTUbicacion_Estado()), "") == 0) {
            this.D.setgxTv_SdtSDTUbicacion_Municipio(this.f18848t);
            this.D.setgxTv_SdtSDTUbicacion_Estado(this.f18847s);
        }
    }

    protected void j() {
        this.f18853y[0] = this.D;
        h();
        g();
    }

    public void k(String str, SdtSDTUbicacion[] sdtSDTUbicacionArr) {
        l(str, sdtSDTUbicacionArr);
    }

    public void m() {
        this.D = new SdtSDTUbicacion(this.f28598a, this.f28599b);
        this.f18854z = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18845q = "";
        this.f18839k = "";
        this.A = new SdtSDTService[1];
        this.f18852x = new s6.c();
        this.B = new SdtAPIPlaceDetails(this.f28598a, this.f28599b);
        this.f18840l = "";
        this.C = new SdtAPIPlaceDetails_result_address_componentsItem(this.f28598a, this.f28599b);
        this.f18846r = "";
        this.f18847s = "";
        this.f18848t = "";
        this.f18841m = new String[1];
        this.f18842n = new String[1];
        this.f18843o = new String[1];
        this.f18839k = "MapsPlaceDetails";
    }

    protected void n() {
        b2.h m10 = b2.a.f5233a.m();
        this.f18849u = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("API place"));
        this.f18849u.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("API place")));
        this.A[0] = this.f18854z;
        b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f18849u);
        this.f18850v = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f18851w = dVar;
            if (dVar != null) {
                if (this.f18854z == null) {
                    this.f18854z = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f18854z.entitytosdt(this.f18851w);
            }
        }
        this.f18845q = "json?placeid=" + d0.trim(this.f18838j) + "&language=es&key=" + d0.trim(this.f18854z.getgxTv_SdtSDTService_Serviciobaseurl()) + "&fields=geometry,address_components";
        b2.h m11 = b2.a.f5233a.m();
        this.f18849u = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18839k));
        this.f18849u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(" cambio fields=address_component &URLparm : " + this.f18845q));
        this.f18850v = b2.a.f5233a.c("log_guarda", this.f18849u);
        b2.h m12 = b2.a.f5233a.m();
        this.f18849u = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MapsPlaceDetails"));
        this.f18849u.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("MapsPlaceDetails")));
        this.A[0] = this.f18854z;
        b2.h c11 = b2.a.f5233a.c("obtieneparametrosservicio", this.f18849u);
        this.f18850v = c11;
        if (c11 != null) {
            b2.d dVar2 = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f18851w = dVar2;
            if (dVar2 != null) {
                if (this.f18854z == null) {
                    this.f18854z = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f18854z.entitytosdt(this.f18851w);
            }
        }
        this.f18852x.q(this.f18854z.getgxTv_SdtSDTService_Serviciohost());
        this.f18852x.s(this.f18854z.getgxTv_SdtSDTService_Servicioport());
        this.f18852x.p(this.f18854z.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f18852x.v(this.f18854z.getgxTv_SdtSDTService_Serviciosecure());
        this.f18852x.b(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=ISO-8859-1");
        this.f18852x.f(HttpMethods.GET, this.f18845q);
        if (this.f18852x.h() == 0) {
            this.B.fromJSonString(this.f18852x.o(), null);
            i();
            if (this.f18844p) {
                this.f18844p = true;
                j();
                return;
            }
        } else {
            this.f18840l = "Ocurrio un error, intente nuevamente por favor";
        }
        b2.h m13 = b2.a.f5233a.m();
        this.f18849u = m13;
        m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18839k));
        this.f18849u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(" registros SDT: " + this.f18852x.o()));
        this.f18850v = b2.a.f5233a.c("log_guarda", this.f18849u);
        j();
    }
}
