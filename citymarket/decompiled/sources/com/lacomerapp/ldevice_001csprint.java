package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.common.SdtLog;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_001csprint extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18285i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18286j;

    /* renamed from: k, reason: collision with root package name */
    private String f18287k;

    public ldevice_001csprint(int i10) {
        super(i10, new u0(ldevice_001csprint.class), "");
    }

    private void k() {
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j();
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j() {
        k();
    }

    public void l() {
        this.f18287k = "";
        this.f18285i = "";
        this.f18286j = new String[1];
    }

    protected void m() {
        new SdtLog(this.f28598a, this.f28599b).k("###### INICIA " + this.f18287k, "ClientStorageDebug");
        String str = this.f18287k;
        this.f18285i = str;
        this.f18286j[0] = str;
        new storeget(this.f28598a, this.f28599b).j("AppGallery", this.f18286j);
        String str2 = this.f18286j[0];
        this.f18285i = str2;
        this.f18287k = str2;
        new SdtLog(this.f28598a, this.f28599b).k("AppGallery: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("@@NIVEL_CALL");
        new SdtLog(this.f28598a, this.f28599b).k("@@NIVEL_CALL: " + this.f18287k, "ClientStorageDebug");
        String str3 = this.f18287k;
        this.f18285i = str3;
        this.f18286j[0] = str3;
        new storeget(this.f28598a, this.f28599b).j("HM_TAB_APP_VER_NAME", this.f18286j);
        String str4 = this.f18286j[0];
        this.f18285i = str4;
        this.f18287k = str4;
        new SdtLog(this.f28598a, this.f28599b).k("HM_TAB_APP_VER_NAME: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("HM_TAB_FCH");
        new SdtLog(this.f28598a, this.f28599b).k("HM_TAB_FCH: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("RecargaServicios");
        new SdtLog(this.f28598a, this.f28599b).k("RecargaServicios: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("Tutorial");
        new SdtLog(this.f28598a, this.f28599b).k("Tutorial: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("clieId");
        new SdtLog(this.f28598a, this.f28599b).k("clieId: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("succFmt");
        new SdtLog(this.f28598a, this.f28599b).k("succFmt: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("succId");
        new SdtLog(this.f28598a, this.f28599b).k("succId: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("succIdVirtual");
        new SdtLog(this.f28598a, this.f28599b).k("succIdVirtual: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("Formato");
        new SdtLog(this.f28598a, this.f28599b).k("Formato: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("succDes");
        new SdtLog(this.f28598a, this.f28599b).k("succDes: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("HomeSucursal");
        new SdtLog(this.f28598a, this.f28599b).k("HomeSucursal: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("JSON_BACKTCPROPIEDAD");
        new SdtLog(this.f28598a, this.f28599b).k("JSON_BACKTCPROPIEDAD: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("CarritoId");
        new SdtLog(this.f28598a, this.f28599b).k("CarritoId: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("NombreCliente");
        new SdtLog(this.f28598a, this.f28599b).k("NombreCliente: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId");
        new SdtLog(this.f28598a, this.f28599b).k("PedidoId: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("Formato");
        new SdtLog(this.f28598a, this.f28599b).k("Formato: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("DatosInicio");
        new SdtLog(this.f28598a, this.f28599b).k("DatosInicio: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("ServicioRestrictec");
        new SdtLog(this.f28598a, this.f28599b).k("ServicioRestrictec: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("RespuestaActualizarApp");
        new SdtLog(this.f28598a, this.f28599b).k("RespuestaActualizarApp: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("TiendaUrl");
        new SdtLog(this.f28598a, this.f28599b).k("TiendaUrl: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("MenuSeccion");
        new SdtLog(this.f28598a, this.f28599b).k("MenuSeccion: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("HM_COMP_FCH");
        new SdtLog(this.f28598a, this.f28599b).k("HM_COMP_FCH: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("@@USER_TIME_MSG");
        new SdtLog(this.f28598a, this.f28599b).k("@@USER_TIME_MSG: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("SUS_ACTIVO");
        new SdtLog(this.f28598a, this.f28599b).k("SUS_ACTIVO: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("@@ORIGEN_PROMO_CLIENTE");
        new SdtLog(this.f28598a, this.f28599b).k("@@ORIGEN_PROMO_CLIENTE: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("ActivaGeo");
        new SdtLog(this.f28598a, this.f28599b).k("ActivaGeo: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("Monedero");
        new SdtLog(this.f28598a, this.f28599b).k("Monedero: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoEditable");
        new SdtLog(this.f28598a, this.f28599b).k("PedidoEditable:" + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("DUMMY");
        new SdtLog(this.f28598a, this.f28599b).k("DUMMY: " + this.f18287k, "ClientStorageDebug");
        this.f18287k = new SdtClientStorage(this.f28598a, this.f28599b).k("DUMMYSECURE");
        new SdtLog(this.f28598a, this.f28599b).k("DUMMYSECURE: " + this.f18287k, "ClientStorageDebug");
        new SdtLog(this.f28598a, this.f28599b).k("################################# FIN " + this.f18287k, "ClientStorageDebug");
        i();
    }
}
