package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class pedidosdejson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f19368i;

    /* renamed from: j, reason: collision with root package name */
    private String f19369j;

    /* renamed from: k, reason: collision with root package name */
    private String f19370k;

    /* renamed from: l, reason: collision with root package name */
    private String f19371l;

    /* renamed from: m, reason: collision with root package name */
    private String f19372m;

    /* renamed from: n, reason: collision with root package name */
    private String f19373n;

    /* renamed from: o, reason: collision with root package name */
    private String f19374o;

    /* renamed from: p, reason: collision with root package name */
    private String f19375p;

    /* renamed from: q, reason: collision with root package name */
    private String f19376q;

    /* renamed from: r, reason: collision with root package name */
    private String f19377r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p[] f19378s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f19379t;

    /* renamed from: u, reason: collision with root package name */
    private SdtRespuestaEdicionPedidos f19380u;

    /* renamed from: v, reason: collision with root package name */
    private SdtRespuestaEdicionPedidos_pedidosCandidatosItem f19381v;

    /* renamed from: w, reason: collision with root package name */
    private SdtsdtListaPedidos_Item f19382w;

    public pedidosdejson(int i10) {
        super(i10, new u0(pedidosdejson.class), "");
    }

    private void k(String str, String str2, h2.p[] pVarArr) {
        this.f19369j = str;
        this.f19370k = str2;
        this.f19378s = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("Formato"), hVar.k("Json"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtListaPedidos_Item sdtsdtListaPedidos_Item = (SdtsdtListaPedidos_Item) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtListaPedidos.Item", null, f10);
                sdtsdtListaPedidos_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtListaPedidos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19378s[0] = this.f19379t;
        h();
        g();
    }

    public void j(String str, String str2, h2.p[] pVarArr) {
        k(str, str2, pVarArr);
    }

    public void l() {
        this.f19379t = new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f19375p = "";
        this.f19371l = "";
        this.f19376q = "";
        this.f19372m = "";
        this.f19377r = "";
        this.f19373n = "";
        this.f19380u = new SdtRespuestaEdicionPedidos(this.f28598a, this.f28599b);
        this.f19381v = new SdtRespuestaEdicionPedidos_pedidosCandidatosItem(this.f28598a, this.f28599b);
        this.f19382w = new SdtsdtListaPedidos_Item(this.f28598a, this.f28599b);
        this.f19374o = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String str;
        if (d0.strcmp(this.f19369j, "LC") == 0) {
            this.f19375p = this.f28599b.j().c("759d7dc6-6991-4b81-ab50-001ebf77487a", "", this.f28599b.j().g());
            this.f19371l = h2.r.d(this.f28599b.j().c("759d7dc6-6991-4b81-ab50-001ebf77487a", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "aba2f565-fcc8-4762-8470-4e2c523a48a3";
        } else {
            if (d0.strcmp(this.f19369j, "F") != 0) {
                if (d0.strcmp(this.f19369j, "CM") == 0) {
                    this.f19375p = this.f28599b.j().c("4e9bf07d-0b9b-47db-8166-4ad7a599e808", "", this.f28599b.j().g());
                    this.f19371l = h2.r.d(this.f28599b.j().c("4e9bf07d-0b9b-47db-8166-4ad7a599e808", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "26d73be4-babb-46ae-9616-b07880072827";
                }
                this.f19377r = this.f28599b.j().c("bb31df64-cc42-4599-a5e5-79a287b79843", "", this.f28599b.j().g());
                this.f19373n = h2.r.d(this.f28599b.j().c("bb31df64-cc42-4599-a5e5-79a287b79843", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19380u.fromJSonString(this.f19370k, null);
                this.f19368i = 1;
                while (this.f19368i <= this.f19380u.getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos().size()) {
                    this.f19381v = (SdtRespuestaEdicionPedidos_pedidosCandidatosItem) this.f19380u.getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos().elementAt(this.f19368i - 1);
                    SdtsdtListaPedidos_Item sdtsdtListaPedidos_Item = new SdtsdtListaPedidos_Item(this.f28598a, this.f28599b);
                    this.f19382w = sdtsdtListaPedidos_Item;
                    sdtsdtListaPedidos_Item.setgxTv_SdtsdtListaPedidos_Item_Pedidoid(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pediid());
                    this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Diaentrega(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Namedia());
                    this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Horaentrega(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrentrega());
                    this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Tipoentrega(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Tipoentrega());
                    this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Sucursalid((int) this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succid());
                    this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Sucursaldescripcion(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succdesc());
                    if (d0.strcmp(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus(), "FINC") == 0 || d0.strcmp(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus(), "RECT") == 0 || d0.strcmp(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus(), "ASIG") == 0 || d0.strcmp(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus(), "IARM") == 0) {
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Imgboton(this.f19375p);
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Imgboton_gxi(this.f19371l);
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusimg(this.f19376q);
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusimg_gxi(this.f19372m);
                        if (this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Enedicion()) {
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Editable(false);
                            this.f19374o = "Pedido en edición";
                        } else {
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Editable(true);
                            this.f19374o = "";
                        }
                        if (d0.strcmp(this.f19369j, "LC") == 0) {
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusverde(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat());
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajeverde(this.f19374o);
                        } else if (d0.strcmp(this.f19369j, "F") == 0) {
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusnaranja(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat());
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajenaranja(this.f19374o);
                        } else if (d0.strcmp(this.f19369j, "CM") == 0) {
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusvino(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat());
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajevino(this.f19374o);
                        }
                    } else {
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusgris(this.f19381v.getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat());
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusimg(this.f19377r);
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Estatusimg_gxi(this.f19373n);
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Editable(false);
                        this.f19374o = "El pedido no puede ser editado porque ya fue cobrado";
                        if (d0.strcmp(this.f19369j, "LC") != 0) {
                            if (d0.strcmp(this.f19369j, "F") != 0) {
                                if (d0.strcmp(this.f19369j, "CM") != 0) {
                                }
                                this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajevino(this.f19374o);
                            }
                            this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajenaranja(this.f19374o);
                        }
                        this.f19382w.setgxTv_SdtsdtListaPedidos_Item_Mensajeverde(this.f19374o);
                    }
                    this.f19379t.l(this.f19382w, 0);
                    this.f19368i++;
                }
                i();
            }
            this.f19375p = this.f28599b.j().c("d50e66ca-b260-4594-9c78-40424dbebbfd", "", this.f28599b.j().g());
            this.f19371l = h2.r.d(this.f28599b.j().c("d50e66ca-b260-4594-9c78-40424dbebbfd", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "a155c831-e3de-4754-82f8-ba1b13352032";
        }
        this.f19376q = j10.c(str, "", g10);
        this.f19372m = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.f19377r = this.f28599b.j().c("bb31df64-cc42-4599-a5e5-79a287b79843", "", this.f28599b.j().g());
        this.f19373n = h2.r.d(this.f28599b.j().c("bb31df64-cc42-4599-a5e5-79a287b79843", "", this.f28599b.j().g()), this.f28599b.j());
        this.f19380u.fromJSonString(this.f19370k, null);
        this.f19368i = 1;
        while (this.f19368i <= this.f19380u.getgxTv_SdtRespuestaEdicionPedidos_Pedidoscandidatos().size()) {
        }
        i();
    }
}
