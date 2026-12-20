package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class autocompletadireccion extends y implements b2.g {
    private SdtSDTAutocompleteDir_SDTAutocompleteItem A;

    /* renamed from: i, reason: collision with root package name */
    private int f17191i;

    /* renamed from: j, reason: collision with root package name */
    private String f17192j;

    /* renamed from: k, reason: collision with root package name */
    private String f17193k;

    /* renamed from: l, reason: collision with root package name */
    private String f17194l;

    /* renamed from: m, reason: collision with root package name */
    private String f17195m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17196n;

    /* renamed from: o, reason: collision with root package name */
    private String f17197o;

    /* renamed from: p, reason: collision with root package name */
    private String f17198p;

    /* renamed from: q, reason: collision with root package name */
    private b2.h f17199q;

    /* renamed from: r, reason: collision with root package name */
    private b2.h f17200r;

    /* renamed from: s, reason: collision with root package name */
    private b2.d f17201s;

    /* renamed from: t, reason: collision with root package name */
    private s6.c f17202t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p[] f17203u;

    /* renamed from: v, reason: collision with root package name */
    private h2.p f17204v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTService f17205w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDTService[] f17206x;

    /* renamed from: y, reason: collision with root package name */
    private SdtAPIAutocomplete f17207y;

    /* renamed from: z, reason: collision with root package name */
    private SdtAPIAutocomplete_predictionsItem f17208z;

    public autocompletadireccion(int i10) {
        super(i10, new u0(autocompletadireccion.class), "");
    }

    private void l(String str, h2.p[] pVarArr, String str2) {
        this.f17192j = str;
        this.f17203u = pVarArr;
        this.f17197o = str2;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTAutocompleteDir_SDTAutocompleteItem.class, "SDTAutocompleteItem", "LaComerApp_PerfHorario", this.f28598a)};
        k(hVar.k("SearchedText"), pVarArr, hVar.k("origen"));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTAutocompleteDir_SDTAutocompleteItem sdtSDTAutocompleteDir_SDTAutocompleteItem = (SdtSDTAutocompleteDir_SDTAutocompleteItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTAutocompleteDir.SDTAutocompleteItem", null, f10);
                sdtSDTAutocompleteDir_SDTAutocompleteItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtAutocompleteDir", f10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f17196n = false;
        this.f17191i = 1;
        while (this.f17191i <= this.f17207y.getgxTv_SdtAPIAutocomplete_Predictions().size()) {
            this.f17208z = (SdtAPIAutocomplete_predictionsItem) this.f17207y.getgxTv_SdtAPIAutocomplete_Predictions().elementAt(this.f17191i - 1);
            SdtSDTAutocompleteDir_SDTAutocompleteItem sdtSDTAutocompleteDir_SDTAutocompleteItem = new SdtSDTAutocompleteDir_SDTAutocompleteItem(this.f28598a, this.f28599b);
            this.A = sdtSDTAutocompleteDir_SDTAutocompleteItem;
            sdtSDTAutocompleteDir_SDTAutocompleteItem.setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Description(this.f17208z.getgxTv_SdtAPIAutocomplete_predictionsItem_Description());
            this.A.setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Id(this.f17208z.getgxTv_SdtAPIAutocomplete_predictionsItem_Id());
            this.A.setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Place_id(this.f17208z.getgxTv_SdtAPIAutocomplete_predictionsItem_Place_id());
            this.A.setgxTv_SdtSDTAutocompleteDir_SDTAutocompleteItem_Reference(this.f17208z.getgxTv_SdtAPIAutocomplete_predictionsItem_Reference());
            this.f17204v.l(this.A, 0);
            this.f17191i++;
        }
    }

    protected void j() {
        this.f17203u[0] = this.f17204v;
        h();
        g();
    }

    public void k(String str, h2.p[] pVarArr, String str2) {
        l(str, pVarArr, str2);
    }

    public void m() {
        this.f17204v = new h2.p(SdtSDTAutocompleteDir_SDTAutocompleteItem.class, "SDTAutocompleteItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17205w = new SdtSDTService(this.f28598a, this.f28599b);
        this.f17193k = "";
        this.f17198p = "";
        this.f17194l = "";
        this.f17206x = new SdtSDTService[1];
        this.f17202t = new s6.c();
        this.f17207y = new SdtAPIAutocomplete(this.f28598a, this.f28599b);
        this.f17195m = "";
        this.f17208z = new SdtAPIAutocomplete_predictionsItem(this.f28598a, this.f28599b);
        this.A = new SdtSDTAutocompleteDir_SDTAutocompleteItem(this.f28598a, this.f28599b);
        this.f17194l = "AutocompletaDireccion";
    }

    protected void n() {
        b2.h m10 = b2.a.f5233a.m();
        this.f17199q = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("API place"));
        this.f17199q.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("API place")));
        this.f17206x[0] = this.f17205w;
        b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f17199q);
        this.f17200r = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f17201s = dVar;
            if (dVar != null) {
                if (this.f17205w == null) {
                    this.f17205w = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f17205w.entitytosdt(this.f17201s);
            }
        }
        this.f17193k = d0.removeDiacritics(this.f17192j);
        this.f17198p = "json?input=" + d0.trim(this.f17193k) + "&types=address&components=country:mx&language=es&key=" + d0.trim(this.f17205w.getgxTv_SdtSDTService_Serviciobaseurl()) + "&fields=geometry,address_components";
        b2.h m11 = b2.a.f5233a.m();
        this.f17199q = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17194l));
        this.f17199q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17197o + ": &URLparm: " + this.f17198p));
        this.f17200r = b2.a.f5233a.c("log_guarda", this.f17199q);
        b2.h m12 = b2.a.f5233a.m();
        this.f17199q = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MapsPlaceAutocomplete"));
        this.f17199q.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("MapsPlaceAutocomplete")));
        this.f17206x[0] = this.f17205w;
        b2.h c11 = b2.a.f5233a.c("obtieneparametrosservicio", this.f17199q);
        this.f17200r = c11;
        if (c11 != null) {
            b2.d dVar2 = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f17201s = dVar2;
            if (dVar2 != null) {
                if (this.f17205w == null) {
                    this.f17205w = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f17205w.entitytosdt(this.f17201s);
            }
        }
        this.f17202t.q(this.f17205w.getgxTv_SdtSDTService_Serviciohost());
        this.f17202t.s(this.f17205w.getgxTv_SdtSDTService_Servicioport());
        this.f17202t.p(this.f17205w.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f17202t.v(this.f17205w.getgxTv_SdtSDTService_Serviciosecure());
        this.f17202t.f(HttpMethods.GET, this.f17198p);
        if (this.f17202t.h() == 0) {
            this.f17207y.fromJSonString(this.f17202t.o(), null);
            i();
            if (this.f17196n) {
                this.f17196n = true;
                j();
                return;
            }
        } else {
            this.f17195m = "Ocurrio un error, intente nuevamente por favor";
        }
        b2.h m13 = b2.a.f5233a.m();
        this.f17199q = m13;
        m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17194l));
        this.f17199q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(" " + this.f17195m));
        this.f17200r = b2.a.f5233a.c("log_guarda", this.f17199q);
        j();
    }
}
