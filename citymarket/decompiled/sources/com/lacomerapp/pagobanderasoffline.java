package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class pagobanderasoffline extends y implements b2.g {
    private boolean[] A;
    private String[] B;
    private m6.n C;
    private String[] D;
    private String[] E;

    /* renamed from: i, reason: collision with root package name */
    private boolean f19296i;

    /* renamed from: j, reason: collision with root package name */
    private String f19297j;

    /* renamed from: k, reason: collision with root package name */
    private String f19298k;

    /* renamed from: l, reason: collision with root package name */
    private String f19299l;

    /* renamed from: m, reason: collision with root package name */
    private String f19300m;

    /* renamed from: n, reason: collision with root package name */
    private String f19301n;

    /* renamed from: o, reason: collision with root package name */
    private String f19302o;

    /* renamed from: p, reason: collision with root package name */
    private String f19303p;

    /* renamed from: q, reason: collision with root package name */
    private String f19304q;

    /* renamed from: r, reason: collision with root package name */
    private String f19305r;

    /* renamed from: s, reason: collision with root package name */
    private String f19306s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19307t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f19308u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f19309v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f19310w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f19311x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f19312y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f19313z;

    public pagobanderasoffline(int i10) {
        super(i10, new u0(pagobanderasoffline.class), "");
    }

    private void k(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7, boolean[] zArr, String[] strArr8) {
        this.f19307t = strArr;
        this.f19308u = strArr2;
        this.f19309v = strArr3;
        this.f19310w = strArr4;
        this.f19311x = strArr5;
        this.f19312y = strArr6;
        this.f19313z = strArr7;
        this.A = zArr;
        this.B = strArr8;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        String[] strArr4 = {""};
        String[] strArr5 = {""};
        String[] strArr6 = {""};
        String[] strArr7 = {""};
        boolean[] zArr = {false};
        String[] strArr8 = {""};
        j(strArr, strArr2, strArr3, strArr4, strArr5, strArr6, strArr7, zArr, strArr8);
        hVar.b("AgregarTarjetaTexto", d0.trim(strArr[0]));
        hVar.b("EliminaCuponMensaje", d0.trim(strArr2[0]));
        hVar.b("ACT_MSG_ELIMCUPON_SALIR", d0.trim(strArr3[0]));
        hVar.b("AltaBBVAMensaje", d0.trim(strArr4[0]));
        hVar.b("PagoBBVAMensaje", d0.trim(strArr5[0]));
        hVar.b("MNAyudaImgUrl", d0.trim(strArr6[0]));
        hVar.b("PrefijoMN", d0.trim(strArr7[0]));
        hVar.b("MostrarMonedero", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("MSG_CAMBIA_FORMAPAG_CUPON", d0.trim(strArr8[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19307t[0] = this.f19297j;
        this.f19308u[0] = this.f19298k;
        this.f19309v[0] = this.f19299l;
        this.f19310w[0] = this.f19300m;
        this.f19311x[0] = this.f19301n;
        this.f19312y[0] = this.f19302o;
        this.f19313z[0] = this.f19303p;
        this.A[0] = this.f19296i;
        this.B[0] = this.f19304q;
        h();
        g();
    }

    public void j(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7, boolean[] zArr, String[] strArr8) {
        k(strArr, strArr2, strArr3, strArr4, strArr5, strArr6, strArr7, zArr, strArr8);
    }

    public void l() {
        this.f19297j = "";
        this.f19298k = "";
        this.f19299l = "";
        this.f19300m = "";
        this.f19301n = "";
        this.f19302o = "";
        this.f19303p = "";
        this.f19304q = "";
        this.D = new String[]{""};
        this.E = new String[]{""};
        this.f19305r = "";
        this.f19306s = "";
        this.C = new m6.f(this.f28599b, this.f28598a, new k(), new Object[]{new Object[]{this.D, this.E}});
    }

    protected void m() {
        this.C.b(0);
        while (this.C.a(0) != 101) {
            String str = this.D[0];
            this.f19305r = str;
            this.f19306s = this.E[0];
            if (d0.strcmp(str, "FP_MSG_AGREGARTARJETA") == 0) {
                this.f19297j = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "MSG_SALIRFP_ELIMINA_CUPON") == 0) {
                this.f19298k = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "ACT_MSG_ELIMCUPON_SALIR") == 0) {
                this.f19299l = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "MSG_ALTA_BBVA") == 0) {
                this.f19300m = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "MSG_PAGAR_BBVA") == 0) {
                this.f19301n = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "IMG_AYUDA_MONE") == 0) {
                this.f19302o = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "PREFIJO_MONEDERO") == 0) {
                this.f19303p = d0.trim(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "OPCION_MONEDERO_NARANJA") == 0) {
                this.f19296i = d0.boolval(this.f19306s);
            } else if (d0.strcmp(this.f19305r, "MSG_CAMBIA_FORMAPAG_CUPON") == 0) {
                this.f19304q = d0.trim(this.f19306s);
            }
            this.C.e(0);
        }
        this.C.c(0);
        i();
    }
}
