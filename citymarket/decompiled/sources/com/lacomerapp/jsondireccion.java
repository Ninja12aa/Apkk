package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class jsondireccion extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private long f18258i;

    /* renamed from: j, reason: collision with root package name */
    private long f18259j;

    /* renamed from: k, reason: collision with root package name */
    private String f18260k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDTDirecciones_SDTDireccionesItem[] f18261l;

    /* renamed from: m, reason: collision with root package name */
    private long[] f18262m;

    /* renamed from: n, reason: collision with root package name */
    private long[] f18263n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTDirecciones_SDTDireccionesItem f18264o;

    public jsondireccion(int i10) {
        super(i10, new u0(jsondireccion.class), "");
    }

    private void k(String str, SdtSDTDirecciones_SDTDireccionesItem[] sdtSDTDirecciones_SDTDireccionesItemArr, long[] jArr, long[] jArr2) {
        this.f18260k = str;
        this.f18261l = sdtSDTDirecciones_SDTDireccionesItemArr;
        this.f18262m = jArr;
        this.f18263n = jArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTDirecciones_SDTDireccionesItem[] sdtSDTDirecciones_SDTDireccionesItemArr = {new SdtSDTDirecciones_SDTDireccionesItem()};
        long[] jArr = {0};
        long[] jArr2 = {0};
        j(hVar.k("DireccionVC"), sdtSDTDirecciones_SDTDireccionesItemArr, jArr, jArr2);
        b2.d j10 = b2.a.f5233a.j("", "SDTDirecciones.SDTDireccionesItem", null);
        SdtSDTDirecciones_SDTDireccionesItem sdtSDTDirecciones_SDTDireccionesItem = sdtSDTDirecciones_SDTDireccionesItemArr[0];
        if (sdtSDTDirecciones_SDTDireccionesItem != null) {
            sdtSDTDirecciones_SDTDireccionesItem.sdttoentity(j10);
        }
        hVar.b("itemSDTDirecciones", j10);
        hVar.b("clieTipDir", d0.trim(d0.str(jArr[0], 12, 0)));
        hVar.b("dircId", d0.trim(d0.str(jArr2[0], 12, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18261l[0] = this.f18264o;
        this.f18262m[0] = this.f18258i;
        this.f18263n[0] = this.f18259j;
        h();
        g();
    }

    public void j(String str, SdtSDTDirecciones_SDTDireccionesItem[] sdtSDTDirecciones_SDTDireccionesItemArr, long[] jArr, long[] jArr2) {
        k(str, sdtSDTDirecciones_SDTDireccionesItemArr, jArr, jArr2);
    }

    public void l() {
        this.f18264o = new SdtSDTDirecciones_SDTDireccionesItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18264o.fromJSonString(this.f18260k, null);
        this.f18258i = this.f18264o.getgxTv_SdtSDTDirecciones_SDTDireccionesItem_Clietipdir();
        this.f18259j = this.f18264o.getgxTv_SdtSDTDirecciones_SDTDireccionesItem_Dircid();
        i();
    }

    public jsondireccion(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
