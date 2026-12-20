package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_003csclean extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18335i;

    public ldevice_003csclean(int i10) {
        super(i10, new u0(ldevice_003csclean.class), "");
    }

    private void k(short s10) {
        this.f18335i = s10;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j((short) d0.lval(hVar.k("i")));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(short s10) {
        k(s10);
    }

    public void l() {
    }

    protected void m() {
        SdtClientStorage sdtClientStorage;
        if (this.f18335i == 1) {
            new SdtClientStorage(this.f28598a, this.f28599b).m("PedidoEditable", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("PedidoEditable");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_Tiempo", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("EdicionPedido_Tiempo");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_HoraInicio", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("EdicionPedido_HoraInicio");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_NumeroEdicion", "");
            sdtClientStorage = new SdtClientStorage(this.f28598a, this.f28599b);
        } else {
            new SdtClientStorage(this.f28598a, this.f28599b).m("PedidoEditable", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("PedidoEditable");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_Tiempo", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("EdicionPedido_Tiempo");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_HoraInicio", "");
            new SdtClientStorage(this.f28598a, this.f28599b).l("EdicionPedido_HoraInicio");
            new SdtClientStorage(this.f28598a, this.f28599b).m("EdicionPedido_NumeroEdicion", "");
            sdtClientStorage = new SdtClientStorage(this.f28598a, this.f28599b);
        }
        sdtClientStorage.l("EdicionPedido_NumeroEdicion");
        i();
    }
}
