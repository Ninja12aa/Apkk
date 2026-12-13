package C;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f552a;

    /* renamed from: d, reason: collision with root package name */
    public c f555d;

    /* renamed from: e, reason: collision with root package name */
    public c f556e;

    /* renamed from: f, reason: collision with root package name */
    public c f557f;

    /* renamed from: g, reason: collision with root package name */
    public c f558g;

    /* renamed from: h, reason: collision with root package name */
    public int f559h;

    /* renamed from: i, reason: collision with root package name */
    public int f560i;

    /* renamed from: j, reason: collision with root package name */
    public int f561j;

    /* renamed from: k, reason: collision with root package name */
    public int f562k;

    /* renamed from: q, reason: collision with root package name */
    public int f566q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f567r;

    /* renamed from: b, reason: collision with root package name */
    public d f553b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f554c = 0;
    public int l = 0;
    public int m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f563n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f564o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f565p = 0;

    public f(g gVar, int i9, c cVar, c cVar2, c cVar3, c cVar4, int i10) {
        this.f567r = gVar;
        this.f559h = 0;
        this.f560i = 0;
        this.f561j = 0;
        this.f562k = 0;
        this.f566q = 0;
        this.f552a = i9;
        this.f555d = cVar;
        this.f556e = cVar2;
        this.f557f = cVar3;
        this.f558g = cVar4;
        this.f559h = gVar.f587j0;
        this.f560i = gVar.f583f0;
        this.f561j = gVar.f588k0;
        this.f562k = gVar.f584g0;
        this.f566q = i10;
    }

    public final void a(d dVar) {
        int i9 = this.f552a;
        g gVar = this.f567r;
        if (i9 == 0) {
            int D8 = gVar.D(dVar, this.f566q);
            if (dVar.f516c0[0] == 3) {
                this.f565p++;
                D8 = 0;
            }
            this.l = D8 + (dVar.f506V != 8 ? gVar.f570C0 : 0) + this.l;
            int C8 = gVar.C(dVar, this.f566q);
            if (this.f553b == null || this.f554c < C8) {
                this.f553b = dVar;
                this.f554c = C8;
                this.m = C8;
            }
        } else {
            int D9 = gVar.D(dVar, this.f566q);
            int C9 = gVar.C(dVar, this.f566q);
            if (dVar.f516c0[1] == 3) {
                this.f565p++;
                C9 = 0;
            }
            this.m = C9 + (dVar.f506V != 8 ? gVar.f571D0 : 0) + this.m;
            if (this.f553b == null || this.f554c < D9) {
                this.f553b = dVar;
                this.f554c = D9;
                this.l = D9;
            }
        }
        this.f564o++;
    }

    public final void b(int i9, boolean z8, boolean z9) {
        g gVar;
        int i10;
        int i11;
        d dVar;
        char c3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = this.f564o;
        int i18 = 0;
        while (true) {
            gVar = this.f567r;
            if (i18 >= i17 || (i16 = this.f563n + i18) >= gVar.f582O0) {
                break;
            }
            d dVar2 = gVar.f581N0[i16];
            if (dVar2 != null) {
                dVar2.t();
            }
            i18++;
        }
        if (i17 == 0 || this.f553b == null) {
            return;
        }
        boolean z10 = z9 && i9 == 0;
        int i19 = -1;
        int i20 = -1;
        for (int i21 = 0; i21 < i17; i21++) {
            int i22 = this.f563n + (z8 ? (i17 - 1) - i21 : i21);
            if (i22 >= gVar.f582O0) {
                break;
            }
            if (gVar.f581N0[i22].f506V == 0) {
                if (i19 == -1) {
                    i19 = i21;
                }
                i20 = i21;
            }
        }
        if (this.f552a != 0) {
            d dVar3 = this.f553b;
            dVar3.f508X = gVar.f594q0;
            int i23 = this.f559h;
            if (i9 > 0) {
                i23 += gVar.f570C0;
            }
            c cVar = dVar3.f535x;
            c cVar2 = dVar3.f537z;
            if (z8) {
                cVar2.a(this.f557f, i23);
                if (z9) {
                    cVar.a(this.f555d, this.f561j);
                }
                if (i9 > 0) {
                    this.f557f.f480b.f535x.a(cVar2, 0);
                }
            } else {
                cVar.a(this.f555d, i23);
                if (z9) {
                    cVar2.a(this.f557f, this.f561j);
                }
                if (i9 > 0) {
                    this.f555d.f480b.f537z.a(cVar, 0);
                }
            }
            int i24 = 0;
            d dVar4 = null;
            while (i24 < i17) {
                int i25 = this.f563n + i24;
                if (i25 >= gVar.f582O0) {
                    return;
                }
                d dVar5 = gVar.f581N0[i25];
                if (i24 == 0) {
                    dVar5.e(dVar5.f536y, this.f556e, this.f560i);
                    int i26 = gVar.f595r0;
                    float f9 = gVar.f601x0;
                    if (this.f563n == 0) {
                        i11 = gVar.f597t0;
                        i10 = -1;
                        if (i11 != -1) {
                            f9 = gVar.f603z0;
                            i26 = i11;
                            dVar5.f509Y = i26;
                            dVar5.f504T = f9;
                        }
                    } else {
                        i10 = -1;
                    }
                    if (z9 && (i11 = gVar.f599v0) != i10) {
                        f9 = gVar.f569B0;
                        i26 = i11;
                    }
                    dVar5.f509Y = i26;
                    dVar5.f504T = f9;
                }
                if (i24 == i17 - 1) {
                    dVar5.e(dVar5.f486A, this.f558g, this.f562k);
                }
                if (dVar4 != null) {
                    c cVar3 = dVar5.f536y;
                    int i27 = gVar.f571D0;
                    c cVar4 = dVar4.f486A;
                    cVar3.a(cVar4, i27);
                    c cVar5 = dVar5.f536y;
                    if (i24 == i19) {
                        int i28 = this.f560i;
                        if (cVar5.f()) {
                            cVar5.f484f = i28;
                        }
                    }
                    cVar4.a(cVar5, 0);
                    if (i24 == i20 + 1) {
                        int i29 = this.f562k;
                        if (cVar4.f()) {
                            cVar4.f484f = i29;
                        }
                    }
                }
                if (dVar5 != dVar3) {
                    if (z8) {
                        int i30 = gVar.f572E0;
                        if (i30 == 0) {
                            dVar5.f537z.a(cVar2, 0);
                        } else if (i30 == 1) {
                            dVar5.f535x.a(cVar, 0);
                        } else if (i30 == 2) {
                            dVar5.f535x.a(cVar, 0);
                            dVar5.f537z.a(cVar2, 0);
                        }
                    } else {
                        int i31 = gVar.f572E0;
                        if (i31 == 0) {
                            dVar5.f535x.a(cVar, 0);
                        } else if (i31 == 1) {
                            dVar5.f537z.a(cVar2, 0);
                        } else if (i31 == 2) {
                            if (z10) {
                                dVar5.f535x.a(this.f555d, this.f559h);
                                dVar5.f537z.a(this.f557f, this.f561j);
                            } else {
                                dVar5.f535x.a(cVar, 0);
                                dVar5.f537z.a(cVar2, 0);
                            }
                        }
                        i24++;
                        dVar4 = dVar5;
                    }
                }
                i24++;
                dVar4 = dVar5;
            }
            return;
        }
        d dVar6 = this.f553b;
        dVar6.f509Y = gVar.f595r0;
        int i32 = this.f560i;
        if (i9 > 0) {
            i32 += gVar.f571D0;
        }
        c cVar6 = this.f556e;
        c cVar7 = dVar6.f536y;
        cVar7.a(cVar6, i32);
        c cVar8 = dVar6.f486A;
        if (z9) {
            cVar8.a(this.f558g, this.f562k);
        }
        if (i9 > 0) {
            this.f556e.f480b.f486A.a(cVar7, 0);
        }
        if (gVar.f573F0 == 3 && !dVar6.f534w) {
            for (int i33 = 0; i33 < i17; i33++) {
                int i34 = this.f563n + (z8 ? (i17 - 1) - i33 : i33);
                if (i34 >= gVar.f582O0) {
                    break;
                }
                dVar = gVar.f581N0[i34];
                if (dVar.f534w) {
                    break;
                }
            }
        }
        dVar = dVar6;
        int i35 = 0;
        d dVar7 = null;
        while (i35 < i17) {
            int i36 = z8 ? (i17 - 1) - i35 : i35;
            int i37 = this.f563n + i36;
            if (i37 >= gVar.f582O0) {
                return;
            }
            d dVar8 = gVar.f581N0[i37];
            if (i35 == 0) {
                dVar8.e(dVar8.f535x, this.f555d, this.f559h);
            }
            if (i36 == 0) {
                int i38 = gVar.f594q0;
                float f10 = gVar.f600w0;
                if (this.f563n == 0) {
                    i15 = gVar.f596s0;
                    i12 = i38;
                    i13 = -1;
                    if (i15 != -1) {
                        f10 = gVar.f602y0;
                        i14 = i15;
                        dVar8.f508X = i14;
                        dVar8.f503S = f10;
                    }
                } else {
                    i12 = i38;
                    i13 = -1;
                }
                if (!z9 || (i15 = gVar.f598u0) == i13) {
                    i14 = i12;
                    dVar8.f508X = i14;
                    dVar8.f503S = f10;
                } else {
                    f10 = gVar.f568A0;
                    i14 = i15;
                    dVar8.f508X = i14;
                    dVar8.f503S = f10;
                }
            }
            if (i35 == i17 - 1) {
                dVar8.e(dVar8.f537z, this.f557f, this.f561j);
            }
            if (dVar7 != null) {
                c cVar9 = dVar8.f535x;
                int i39 = gVar.f570C0;
                c cVar10 = dVar7.f537z;
                cVar9.a(cVar10, i39);
                c cVar11 = dVar8.f535x;
                if (i35 == i19) {
                    int i40 = this.f559h;
                    if (cVar11.f()) {
                        cVar11.f484f = i40;
                    }
                }
                cVar10.a(cVar11, 0);
                if (i35 == i20 + 1) {
                    int i41 = this.f561j;
                    if (cVar10.f()) {
                        cVar10.f484f = i41;
                    }
                }
            }
            if (dVar8 != dVar6) {
                int i42 = gVar.f573F0;
                c3 = 3;
                if (i42 == 3 && dVar.f534w && dVar8 != dVar && dVar8.f534w) {
                    dVar8.f487B.a(dVar.f487B, 0);
                } else if (i42 == 0) {
                    dVar8.f536y.a(cVar7, 0);
                } else if (i42 == 1) {
                    dVar8.f486A.a(cVar8, 0);
                } else if (z10) {
                    dVar8.f536y.a(this.f556e, this.f560i);
                    dVar8.f486A.a(this.f558g, this.f562k);
                } else {
                    dVar8.f536y.a(cVar7, 0);
                    dVar8.f486A.a(cVar8, 0);
                }
            } else {
                c3 = 3;
            }
            i35++;
            dVar7 = dVar8;
        }
    }

    public final int c() {
        return this.f552a == 1 ? this.m - this.f567r.f571D0 : this.m;
    }

    public final int d() {
        return this.f552a == 0 ? this.l - this.f567r.f570C0 : this.l;
    }

    public final void e(int i9) {
        g gVar;
        int i10;
        int i11 = this.f565p;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f564o;
        int i13 = i9 / i11;
        int i14 = 0;
        while (true) {
            gVar = this.f567r;
            if (i14 >= i12 || (i10 = this.f563n + i14) >= gVar.f582O0) {
                break;
            }
            d dVar = gVar.f581N0[i10];
            if (this.f552a == 0) {
                if (dVar != null) {
                    int[] iArr = dVar.f516c0;
                    if (iArr[0] == 3 && dVar.f523j == 0) {
                        gVar.E(1, i13, iArr[1], dVar.i(), dVar);
                    }
                }
            } else if (dVar != null) {
                int[] iArr2 = dVar.f516c0;
                if (iArr2[1] == 3 && dVar.f524k == 0) {
                    int i15 = iArr2[0];
                    int i16 = i13;
                    gVar.E(i15, dVar.l(), 1, i16, dVar);
                    i13 = i16;
                }
            }
            i14++;
        }
        this.l = 0;
        this.m = 0;
        this.f553b = null;
        this.f554c = 0;
        int i17 = this.f564o;
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = this.f563n + i18;
            if (i19 >= gVar.f582O0) {
                return;
            }
            d dVar2 = gVar.f581N0[i19];
            if (this.f552a == 0) {
                int l = dVar2.l();
                int i20 = gVar.f570C0;
                if (dVar2.f506V == 8) {
                    i20 = 0;
                }
                this.l = l + i20 + this.l;
                int C8 = gVar.C(dVar2, this.f566q);
                if (this.f553b == null || this.f554c < C8) {
                    this.f553b = dVar2;
                    this.f554c = C8;
                    this.m = C8;
                }
            } else {
                int D8 = gVar.D(dVar2, this.f566q);
                int C9 = gVar.C(dVar2, this.f566q);
                int i21 = gVar.f571D0;
                if (dVar2.f506V == 8) {
                    i21 = 0;
                }
                this.m = C9 + i21 + this.m;
                if (this.f553b == null || this.f554c < D8) {
                    this.f553b = dVar2;
                    this.f554c = D8;
                    this.l = D8;
                }
            }
        }
    }

    public final void f(int i9, c cVar, c cVar2, c cVar3, c cVar4, int i10, int i11, int i12, int i13, int i14) {
        this.f552a = i9;
        this.f555d = cVar;
        this.f556e = cVar2;
        this.f557f = cVar3;
        this.f558g = cVar4;
        this.f559h = i10;
        this.f560i = i11;
        this.f561j = i12;
        this.f562k = i13;
        this.f566q = i14;
    }
}
