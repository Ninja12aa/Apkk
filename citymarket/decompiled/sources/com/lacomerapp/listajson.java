package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class listajson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18614i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18615j;

    /* renamed from: k, reason: collision with root package name */
    private SdtSDTLista f18616k;

    public listajson(int i10) {
        super(i10, new u0(listajson.class), "");
    }

    private void k(SdtSDTLista sdtSDTLista, String[] strArr) {
        this.f18616k = sdtSDTLista;
        this.f18615j = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTLista sdtSDTLista = new SdtSDTLista();
        String[] strArr = {""};
        b2.d dVar = (b2.d) hVar.a("SDTLista");
        if (dVar != null) {
            sdtSDTLista.entitytosdt(dVar);
        }
        j(sdtSDTLista, strArr);
        hVar.b("ListaVC", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18615j[0] = this.f18614i;
        h();
        g();
    }

    public void j(SdtSDTLista sdtSDTLista, String[] strArr) {
        k(sdtSDTLista, strArr);
    }

    public void l() {
        this.f18614i = "";
    }

    protected void m() {
        this.f18614i = this.f18616k.toJSonString(false, true);
        i();
    }
}
