package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prconfiguramensajealerta extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19594i;

    /* renamed from: j, reason: collision with root package name */
    private byte f19595j;

    /* renamed from: k, reason: collision with root package name */
    private byte f19596k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDTAlertaMensaje[] f19597l;

    /* renamed from: m, reason: collision with root package name */
    private SdtSDTAlertaMensaje f19598m;

    public prconfiguramensajealerta(int i10) {
        super(i10, new u0(prconfiguramensajealerta.class), "");
    }

    private void k(byte b10, byte b11, byte b12, SdtSDTAlertaMensaje[] sdtSDTAlertaMensajeArr) {
        this.f19594i = b10;
        this.f19595j = b11;
        this.f19596k = b12;
        this.f19597l = sdtSDTAlertaMensajeArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTAlertaMensaje[] sdtSDTAlertaMensajeArr = {new SdtSDTAlertaMensaje()};
        j((byte) d0.lval(hVar.k("MensajeTipo")), (byte) d0.lval(hVar.k("ConfirmarTipo")), (byte) d0.lval(hVar.k("MultipleTipo")), sdtSDTAlertaMensajeArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTAlertaMensaje", null);
        SdtSDTAlertaMensaje sdtSDTAlertaMensaje = sdtSDTAlertaMensajeArr[0];
        if (sdtSDTAlertaMensaje != null) {
            sdtSDTAlertaMensaje.sdttoentity(j10);
        }
        hVar.b("SDTAlertaMensaje", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19597l[0] = this.f19598m;
        h();
        g();
    }

    public void j(byte b10, byte b11, byte b12, SdtSDTAlertaMensaje[] sdtSDTAlertaMensajeArr) {
        k(b10, b11, b12, sdtSDTAlertaMensajeArr);
    }

    public void l() {
        this.f19598m = new SdtSDTAlertaMensaje(this.f28598a, this.f28599b);
    }

    protected void m() {
        SdtSDTAlertaMensaje sdtSDTAlertaMensaje = new SdtSDTAlertaMensaje(this.f28598a, this.f28599b);
        this.f19598m = sdtSDTAlertaMensaje;
        sdtSDTAlertaMensaje.setgxTv_SdtSDTAlertaMensaje_Mensajetipo(this.f19594i);
        this.f19598m.setgxTv_SdtSDTAlertaMensaje_Confirmartipo(this.f19595j);
        this.f19598m.setgxTv_SdtSDTAlertaMensaje_Multipletipo(this.f19596k);
        i();
    }
}
