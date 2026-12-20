package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class obtenerformatodesc extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19247i;

    /* renamed from: j, reason: collision with root package name */
    private String f19248j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f19249k;

    public obtenerformatodesc(int i10) {
        super(i10, new u0(obtenerformatodesc.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19247i = str;
        this.f19249k = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("SucursalDescripcion"), strArr);
        hVar.b("SelecFormato", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19249k[0] = this.f19248j;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19248j = "";
    }

    protected void m() {
        if (d0.like(this.f19247i, d0.padr("%Comer%", 100, "%"), PolyshapeWriter.KEY_SEPERATOR)) {
            this.f19248j = "LC";
        }
        if (d0.like(this.f19247i, d0.padr("%Fresko%", 100, "%"), PolyshapeWriter.KEY_SEPERATOR)) {
            this.f19248j = "F";
        }
        if (d0.like(this.f19247i, d0.padr("%City%", 100, "%"), PolyshapeWriter.KEY_SEPERATOR)) {
            this.f19248j = "CM";
        }
        if (d0.like(this.f19247i, d0.padr("%Sumesa%", 100, "%"), PolyshapeWriter.KEY_SEPERATOR)) {
            this.f19248j = "LC";
        }
        i();
    }
}
