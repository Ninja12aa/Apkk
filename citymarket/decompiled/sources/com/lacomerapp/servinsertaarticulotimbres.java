package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class servinsertaarticulotimbres extends y implements b2.g {
    private SdtSDTListaArticuloTimbres_Item A;
    private SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem B;
    private SdtSDTRespuestaAdminTimbres C;
    private SdtSDTService D;

    /* renamed from: i, reason: collision with root package name */
    private short f22431i;

    /* renamed from: j, reason: collision with root package name */
    private short f22432j;

    /* renamed from: k, reason: collision with root package name */
    private int f22433k;

    /* renamed from: l, reason: collision with root package name */
    private long f22434l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f22435m;

    /* renamed from: n, reason: collision with root package name */
    private String f22436n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22437o;

    /* renamed from: p, reason: collision with root package name */
    private String f22438p;

    /* renamed from: q, reason: collision with root package name */
    private String f22439q;

    /* renamed from: r, reason: collision with root package name */
    private String f22440r;

    /* renamed from: s, reason: collision with root package name */
    private String f22441s;

    /* renamed from: t, reason: collision with root package name */
    private String f22442t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f22443u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f22444v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTPeticionListaArticulosTimbres f22445w;

    /* renamed from: x, reason: collision with root package name */
    private boolean[] f22446x;

    /* renamed from: y, reason: collision with root package name */
    private s6.c f22447y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p f22448z;

    public servinsertaarticulotimbres(int i10) {
        super(i10, new u0(servinsertaarticulotimbres.class), "");
    }

    private void k(String str, long j10, String str2, short s10, short s11, h2.p pVar, boolean[] zArr) {
        this.f22438p = str;
        this.f22434l = j10;
        this.f22439q = str2;
        this.f22431i = s10;
        this.f22432j = s11;
        this.f22448z = pVar;
        this.f22446x = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        boolean[] zArr = {false};
        String k10 = hVar.k("Tipo");
        long lval = d0.lval(hVar.k("PedidoId"));
        String k11 = hVar.k("CodigoBarras");
        short lval2 = (short) d0.lval(hVar.k("Cantidad"));
        short lval3 = (short) d0.lval(hVar.k("TimbresSeleccionados"));
        List<b2.d> list = (List) hVar.a("SDTListaArticuloTimbres");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = new SdtSDTListaArticuloTimbres_Item();
                sdtSDTListaArticuloTimbres_Item.entitytosdt(dVar);
                pVar.add(sdtSDTListaArticuloTimbres_Item);
            }
        }
        j(k10, lval, k11, lval2, lval3, pVar, zArr);
        hVar.b("ProcesoExitoso", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22446x[0] = this.f22437o;
        h();
        g();
    }

    public void j(String str, long j10, String str2, short s10, short s11, h2.p pVar, boolean[] zArr) {
        k(str, j10, str2, s10, s11, pVar, zArr);
    }

    public void l() {
        this.f22445w = new SdtSDTPeticionListaArticulosTimbres(this.f28598a, this.f28599b);
        this.A = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
        this.B = new SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
        this.f22440r = "";
        this.f22441s = "";
        this.f22435m = new String[1];
        this.D = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22442t = "";
        this.f22447y = new s6.c();
        this.C = new SdtSDTRespuestaAdminTimbres(this.f28598a, this.f28599b);
        this.f22436n = "servInsertaArticuloTimbres";
    }

    protected void m() {
        this.f22445w.setgxTv_SdtSDTPeticionListaArticulosTimbres_Pediid(this.f22434l);
        this.f22445w.setgxTv_SdtSDTPeticionListaArticulosTimbres_Tipoaccion((short) 1);
        if (d0.strcmp(this.f22438p, "Lista") == 0) {
            this.f22433k = 1;
            while (this.f22433k <= this.f22448z.size()) {
                this.A = (SdtSDTListaArticuloTimbres_Item) this.f22448z.elementAt(this.f22433k - 1);
                SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem = new SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
                this.B = sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem;
                sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Idtimart(this.A.getgxTv_SdtSDTListaArticuloTimbres_Item_Id());
                this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Artean(this.f22439q);
                this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Canttimbres(this.A.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres());
                this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Cantarticulo((short) 1);
                this.f22445w.getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre().l(this.B, 0);
                this.f22433k++;
            }
        } else {
            SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem2 = new SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
            this.B = sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem2;
            sdtSDTPeticionListaArticulosTimbres_articuloTimbreItem2.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Idtimart(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Artean(this.f22439q);
            this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Canttimbres(this.f22432j);
            this.B.setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Cantarticulo(this.f22431i);
            this.f22445w.getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre().l(this.B, 0);
        }
        this.f22440r = this.f22445w.toJSonString(false, true);
        this.f22435m[0] = this.f22441s;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("Timbres_AdminArticulos", this.f22435m);
        String str = this.f22435m[0];
        this.f22441s = str;
        this.D.fromJSonString(str, null);
        this.f22442t = d0.trim(this.D.getgxTv_SdtSDTService_Servicioname());
        this.f22447y.b("Content-type", "application/json; charset=utf-8");
        this.f22447y.q(this.D.getgxTv_SdtSDTService_Serviciohost());
        this.f22447y.s(this.D.getgxTv_SdtSDTService_Servicioport());
        this.f22447y.v(this.D.getgxTv_SdtSDTService_Serviciosecure());
        this.f22447y.p(this.D.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f22447y.d(this.f22440r);
        this.f22447y.f(HttpMethods.POST, this.f22442t);
        if (this.f22447y.h() == 0) {
            this.C.fromJSonString(this.f22447y.o(), null);
            if (this.C.getgxTv_SdtSDTRespuestaAdminTimbres_Estatus() == 0) {
                this.f22437o = true;
            } else {
                this.f22437o = false;
            }
        } else {
            this.f22437o = false;
            b2.h m10 = b2.a.f5233a.m();
            this.f22443u = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22436n));
            this.f22443u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error : " + d0.trim(d0.str(this.f22447y.h(), 10, 2)) + " " + d0.trim(this.f22447y.i())));
            this.f22444v = b2.a.f5233a.c("log_guarda_error", this.f22443u);
        }
        i();
    }
}
