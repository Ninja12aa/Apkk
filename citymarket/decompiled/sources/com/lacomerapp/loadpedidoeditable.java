package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class loadpedidoeditable extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18634i;

    /* renamed from: j, reason: collision with root package name */
    private String f18635j;

    /* renamed from: k, reason: collision with root package name */
    private SdtInfoEdicionPedido[] f18636k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f18637l;

    /* renamed from: m, reason: collision with root package name */
    private SdtInfoEdicionPedido f18638m;

    public loadpedidoeditable(int i10) {
        super(i10, new u0(loadpedidoeditable.class), "");
    }

    private void k(SdtInfoEdicionPedido[] sdtInfoEdicionPedidoArr) {
        this.f18636k = sdtInfoEdicionPedidoArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtInfoEdicionPedido[] sdtInfoEdicionPedidoArr = {new SdtInfoEdicionPedido()};
        j(sdtInfoEdicionPedidoArr);
        b2.d j10 = b2.a.f5233a.j("", "InfoEdicionPedido", null);
        SdtInfoEdicionPedido sdtInfoEdicionPedido = sdtInfoEdicionPedidoArr[0];
        if (sdtInfoEdicionPedido != null) {
            sdtInfoEdicionPedido.sdttoentity(j10);
        }
        hVar.b("InfoEdicionPedido", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18636k[0] = this.f18638m;
        h();
        g();
    }

    public void j(SdtInfoEdicionPedido[] sdtInfoEdicionPedidoArr) {
        k(sdtInfoEdicionPedidoArr);
    }

    public void l() {
        this.f18638m = new SdtInfoEdicionPedido(this.f28598a, this.f28599b);
        this.f18635j = "";
        this.f18637l = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
    }

    protected void m() {
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoEditable");
        this.f18635j = k10;
        if (d0.strcmp("", k10) == 0 || d0.strcmp(this.f18635j, "{}") == 0) {
            this.f18638m = new SdtInfoEdicionPedido(this.f28598a, this.f28599b);
        } else {
            this.f18634i = this.f18638m.fromJSonString(this.f18635j, this.f18637l);
        }
        i();
    }
}
