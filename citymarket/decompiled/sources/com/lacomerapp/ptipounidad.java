package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ptipounidad extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19810i;

    /* renamed from: j, reason: collision with root package name */
    private String f19811j;

    /* renamed from: k, reason: collision with root package name */
    private String f19812k;

    /* renamed from: l, reason: collision with root package name */
    private String f19813l;

    /* renamed from: m, reason: collision with root package name */
    private String f19814m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19815n;

    /* renamed from: o, reason: collision with root package name */
    private byte[] f19816o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f19817p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f19818q;

    public ptipounidad(int i10) {
        super(i10, new u0(ptipounidad.class), "");
    }

    private void k(String[] strArr, byte[] bArr, String[] strArr2, String[] strArr3) {
        this.f19812k = strArr[0];
        this.f19815n = strArr;
        this.f19810i = bArr[0];
        this.f19816o = bArr;
        this.f19811j = strArr2[0];
        this.f19817p = strArr2;
        this.f19814m = strArr3[0];
        this.f19818q = strArr3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        byte[] bArr = {0};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        strArr[0] = hVar.k("formato");
        bArr[0] = (byte) d0.lval(hVar.k("CarritoArtUnidad"));
        strArr2[0] = hVar.k("Horientacion");
        strArr3[0] = hVar.k("UnidadImage");
        j(strArr, bArr, strArr2, strArr3);
        hVar.b("formato", d0.trim(strArr[0]));
        hVar.b("CarritoArtUnidad", d0.trim(d0.str(bArr[0], 1, 0)));
        hVar.b("Horientacion", d0.trim(strArr2[0]));
        hVar.b("UnidadImage", d0.trim(strArr3[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19815n[0] = this.f19812k;
        this.f19816o[0] = this.f19810i;
        this.f19817p[0] = this.f19811j;
        this.f19818q[0] = this.f19814m;
        h();
        g();
    }

    public void j(String[] strArr, byte[] bArr, String[] strArr2, String[] strArr3) {
        k(strArr, bArr, strArr2, strArr3);
    }

    public void l() {
        this.f19813l = "";
    }

    protected void m() {
        String str;
        p0 j10;
        String g10;
        String c10;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        if (d0.strcmp(this.f19812k, "LC") == 0 && (((b15 = this.f19810i) == 0 || b15 == 1) && d0.strcmp(this.f19811j, "H") == 0)) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "fcc19989-a7c7-4f45-ae06-ed9b9df3b878";
        } else if (d0.strcmp(this.f19812k, "F") == 0 && (((b14 = this.f19810i) == 0 || b14 == 1) && d0.strcmp(this.f19811j, "H") == 0)) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "6f6b224e-ef60-4938-b1f4-9f69410120c6";
        } else if (d0.strcmp(this.f19812k, "CM") == 0 && (((b13 = this.f19810i) == 0 || b13 == 1) && d0.strcmp(this.f19811j, "H") == 0)) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "17b13031-975e-4fcf-af07-5422a2eb8bdb";
        } else if (d0.strcmp(this.f19812k, "LC") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "H") == 0) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "2fa02153-20ca-43bc-af0f-d9fbbfb2b38f";
        } else if (d0.strcmp(this.f19812k, "F") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "H") == 0) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "019d6cb3-fb43-4dfe-a79c-162e47ae8b15";
        } else if (d0.strcmp(this.f19812k, "CM") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "H") == 0) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "2cdd9c11-4790-4cc6-9d39-a06f05a4130a";
        } else {
            str = "176e7c35-4a91-440c-9e50-22ab33d9e49e";
            if ((d0.strcmp(this.f19812k, "LC") == 0 && (((b12 = this.f19810i) == 0 || b12 == 1) && d0.strcmp(this.f19811j, "V") == 0)) || (d0.strcmp(this.f19812k, "F") == 0 && (((b11 = this.f19810i) == 0 || b11 == 1) && d0.strcmp(this.f19811j, "V") == 0))) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
            } else {
                if (d0.strcmp(this.f19812k, "CM") != 0 || (((b10 = this.f19810i) != 0 && b10 != 1) || d0.strcmp(this.f19811j, "V") != 0)) {
                    if ((d0.strcmp(this.f19812k, "LC") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "V") == 0) || (d0.strcmp(this.f19812k, "F") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "V") == 0)) {
                        this.f19814m = this.f28599b.j().c("6e724473-27e7-4c26-85b6-45608e6eaf77", "", this.f28599b.j().g());
                        c10 = this.f28599b.j().c("6e724473-27e7-4c26-85b6-45608e6eaf77", "", this.f28599b.j().g());
                        this.f19813l = h2.r.d(c10, this.f28599b.j());
                        i();
                    }
                    if (d0.strcmp(this.f19812k, "CM") == 0 && this.f19810i == 2 && d0.strcmp(this.f19811j, "V") == 0) {
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str = "a0a8e547-8d3d-453d-b487-89c9d39f5ab9";
                    }
                    i();
                }
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "be695150-ff6d-4280-adff-d77af133199d";
            }
        }
        this.f19814m = j10.c(str, "", g10);
        c10 = this.f28599b.j().c(str, "", this.f28599b.j().g());
        this.f19813l = h2.r.d(c10, this.f28599b.j());
        i();
    }
}
