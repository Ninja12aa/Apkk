package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class prgenerarcontrasenaaleatoria extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19668i;

    /* renamed from: j, reason: collision with root package name */
    private BigDecimal f19669j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f19670k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f19671l;

    /* renamed from: m, reason: collision with root package name */
    private String f19672m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19673n;

    public prgenerarcontrasenaaleatoria(int i10) {
        super(i10, new u0(prgenerarcontrasenaaleatoria.class), "");
    }

    private void k(String[] strArr) {
        this.f19673n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("Contrasena", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19673n[0] = this.f19672m;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f19672m = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f19669j = bigDecimal;
        this.f19670k = bigDecimal;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0003 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        this.f19668i = (short) 1;
        while (this.f19668i <= 8) {
            BigDecimal c10 = h2.k.c(d0.random());
            this.f19669j = c10;
            BigDecimal a02 = h2.g.a0(d0.substring(d0.str(c10, 4, 2), 3, 2), ".");
            this.f19669j = a02;
            this.f19671l = false;
            if (a02.doubleValue() == 0.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "a";
            } else if (this.f19669j.doubleValue() == 1.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "b";
            } else if (this.f19669j.doubleValue() == 2.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "c";
            } else if (this.f19669j.doubleValue() == 3.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "d";
            } else if (this.f19669j.doubleValue() == 4.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "e";
            } else if (this.f19669j.doubleValue() == 5.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "f";
            } else if (this.f19669j.doubleValue() == 6.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "g";
            } else if (this.f19669j.doubleValue() == 7.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "h";
            } else if (this.f19669j.doubleValue() == 8.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "i";
            } else if (this.f19669j.doubleValue() == 9.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "j";
            } else if (this.f19669j.doubleValue() == 10.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "k";
            } else if (this.f19669j.doubleValue() == 11.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "l";
            } else if (this.f19669j.doubleValue() == 12.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "m";
            } else if (this.f19669j.doubleValue() == 13.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "n";
            } else if (this.f19669j.doubleValue() == 14.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "o";
            } else if (this.f19669j.doubleValue() == 15.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "p";
            } else if (this.f19669j.doubleValue() == 16.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "q";
            } else if (this.f19669j.doubleValue() == 17.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "r";
            } else if (this.f19669j.doubleValue() == 18.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "s";
            } else if (this.f19669j.doubleValue() == 19.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "t";
            } else if (this.f19669j.doubleValue() == 20.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "u";
            } else if (this.f19669j.doubleValue() == 21.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "v";
            } else if (this.f19669j.doubleValue() == 22.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "w";
            } else if (this.f19669j.doubleValue() == 23.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "x";
            } else if (this.f19669j.doubleValue() == 24.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "y";
            } else if (this.f19669j.doubleValue() == 25.0d) {
                sb2 = new StringBuilder();
                sb2.append(this.f19672m);
                str = "z";
            } else {
                this.f19671l = true;
                if (this.f19671l) {
                    this.f19668i = (short) (this.f19668i + 1);
                }
            }
            sb2.append(str);
            this.f19672m = sb2.toString();
            if (this.f19671l) {
            }
        }
        this.f19670k = h2.k.c(d0.random());
        this.f19672m += d0.trim(d0.substring(d0.str(this.f19670k, 8, 6), 3, 8));
        i();
    }
}
