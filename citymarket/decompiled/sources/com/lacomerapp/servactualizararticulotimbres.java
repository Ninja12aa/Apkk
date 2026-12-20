package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class servactualizararticulotimbres extends y implements b2.g {
    private SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem A;
    private SdtSDTService B;
    private SdtSDTRespuestaAdminTimbres C;

    /* renamed from: i, reason: collision with root package name */
    private int f22325i;

    /* renamed from: j, reason: collision with root package name */
    private long f22326j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f22327k;

    /* renamed from: l, reason: collision with root package name */
    private String f22328l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22329m;

    /* renamed from: n, reason: collision with root package name */
    private String f22330n;

    /* renamed from: o, reason: collision with root package name */
    private String f22331o;

    /* renamed from: p, reason: collision with root package name */
    private String f22332p;

    /* renamed from: q, reason: collision with root package name */
    private String f22333q;

    /* renamed from: r, reason: collision with root package name */
    private String f22334r;

    /* renamed from: s, reason: collision with root package name */
    private b2.h f22335s;

    /* renamed from: t, reason: collision with root package name */
    private b2.h f22336t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDTPeticionListaArticulosTimbres f22337u;

    /* renamed from: v, reason: collision with root package name */
    private boolean[] f22338v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f22339w;

    /* renamed from: x, reason: collision with root package name */
    private s6.c f22340x;

    /* renamed from: y, reason: collision with root package name */
    private h2.p f22341y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDTListaArticuloTimbres_Item f22342z;

    public servactualizararticulotimbres(int i10) {
        super(i10, new u0(servactualizararticulotimbres.class), "");
    }

    private void k(long j10, String str, h2.p pVar, boolean[] zArr, String[] strArr) {
        this.f22326j = j10;
        this.f22330n = str;
        this.f22341y = pVar;
        this.f22338v = zArr;
        this.f22339w = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        boolean[] zArr = {false};
        String[] strArr = {""};
        long lval = d0.lval(hVar.k("PedidoId"));
        String k10 = hVar.k("CodigoBarras");
        List<b2.d> list = (List) hVar.a("SDTListaArticuloTimbres");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = new SdtSDTListaArticuloTimbres_Item();
                sdtSDTListaArticuloTimbres_Item.entitytosdt(dVar);
                pVar.add(sdtSDTListaArticuloTimbres_Item);
            }
        }
        j(lval, k10, pVar, zArr, strArr);
        hVar.b("ProcesoExitoso", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("Mensaje", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22338v[0] = this.f22329m;
        this.f22339w[0] = this.f22331o;
        h();
        g();
    }

    public void j(long j10, String str, h2.p pVar, boolean[] zArr, String[] strArr) {
        k(j10, str, pVar, zArr, strArr);
    }

    public void l() {
        this.f22331o = "";
        this.f22337u = new SdtSDTPeticionListaArticulosTimbres(this.f28598a, this.f28599b);
        this.f22342z = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
        this.A = new SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
        this.f22332p = "";
        this.f22333q = "";
        this.f22327k = new String[1];
        this.B = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22334r = "";
        this.f22340x = new s6.c();
        this.C = new SdtSDTRespuestaAdminTimbres(this.f28598a, this.f28599b);
        this.f22328l = "servActualizarArticuloTimbres";
    }

    protected void m() {
        this.f22337u.setgxTv_SdtSDTPeticionListaArticulosTimbres_Pediid(this.f22326j);
        this.f22337u.setgxTv_SdtSDTPeticionListaArticulosTimbres_Tipoaccion((short) 2);
        this.f22325i = 1;
        while (this.f22325i <= this.f22341y.size()) {
            this.f22342z = (SdtSDTListaArticuloTimbres_Item) this.f22341y.elementAt(this.f22325i - 1);
            SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem = new SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
            this.A = sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem;
            sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Idtimart(this.f22342z.getgxTv_SdtSDTListaArticuloTimbres_Item_Id());
            this.A.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Artean(this.f22330n);
            this.A.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Canttimbres(this.f22342z.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres());
            this.A.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Cantarticulo((short) 1);
            this.f22337u.getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre().l(this.A, 0);
            this.f22325i++;
        }
        this.f22332p = this.f22337u.toJSonString(false, true);
        this.f22327k[0] = this.f22333q;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("Timbres_AdminArticulos", this.f22327k);
        String str = this.f22327k[0];
        this.f22333q = str;
        this.B.fromJSonString(str, null);
        this.f22334r = d0.trim(this.B.getgxTv_SdtSDTService_Servicioname());
        this.f22340x.b("Content-type", "application/json; charset=utf-8");
        this.f22340x.q(this.B.getgxTv_SdtSDTService_Serviciohost());
        this.f22340x.s(this.B.getgxTv_SdtSDTService_Servicioport());
        this.f22340x.v(this.B.getgxTv_SdtSDTService_Serviciosecure());
        this.f22340x.p(this.B.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f22340x.d(this.f22332p);
        this.f22340x.f(HttpMethods.POST, this.f22334r);
        if (this.f22340x.h() == 0) {
            this.C.fromJSonString(this.f22340x.o(), null);
            if (this.C.getgxTv_SdtSDTRespuestaAdminTimbres_Estatus() == 0) {
                this.f22329m = true;
            } else {
                this.f22329m = false;
                this.f22331o = this.C.getgxTv_SdtSDTRespuestaAdminTimbres_Mensaje();
            }
        } else {
            this.f22329m = false;
            b2.h m10 = b2.a.f5233a.m();
            this.f22335s = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22328l));
            this.f22335s.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error : " + d0.trim(d0.str(this.f22340x.h(), 10, 2)) + " " + d0.trim(this.f22340x.i())));
            this.f22336t = b2.a.f5233a.c("log_guarda_error", this.f22335s);
        }
        i();
    }
}
