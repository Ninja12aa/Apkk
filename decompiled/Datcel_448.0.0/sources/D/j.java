package D;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends m {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f1224k = new int[2];

    public static void m(int[] iArr, int i9, int i10, int i11, int i12, float f9, int i13) {
        int i14 = i10 - i9;
        int i15 = i12 - i11;
        if (i13 != -1) {
            if (i13 == 0) {
                iArr[0] = (int) ((i15 * f9) + 0.5f);
                iArr[1] = i15;
                return;
            } else {
                if (i13 != 1) {
                    return;
                }
                iArr[0] = i14;
                iArr[1] = (int) ((i14 * f9) + 0.5f);
                return;
            }
        }
        int i16 = (int) ((i15 * f9) + 0.5f);
        int i17 = (int) ((i14 / f9) + 0.5f);
        if (i16 <= i14) {
            iArr[0] = i16;
            iArr[1] = i15;
        } else if (i17 <= i15) {
            iArr[0] = i14;
            iArr[1] = i17;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0243, code lost:
    
        if (r7 != 1) goto L125;
     */
    @Override // D.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        float f9;
        float f10;
        float f11;
        float f12;
        int i9;
        if (B.j.d(this.f1237j) == 3) {
            C.d dVar2 = this.f1229b;
            l(dVar2.f535x, dVar2.f537z, 0);
            return;
        }
        g gVar = this.f1232e;
        boolean z8 = gVar.f1222j;
        f fVar = this.f1235h;
        f fVar2 = this.f1236i;
        if (!z8 && this.f1231d == 3) {
            C.d dVar3 = this.f1229b;
            int i10 = dVar3.f523j;
            if (i10 == 2) {
                f9 = 0.5f;
                C.d dVar4 = dVar3.f494I;
                if (dVar4 != null) {
                    if (dVar4.f517d.f1232e.f1222j) {
                        gVar.d((int) ((r7.f1219g * dVar3.f526o) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                int i11 = dVar3.f524k;
                if (i11 == 0 || i11 == 3) {
                    l lVar = dVar3.f518e;
                    f fVar3 = lVar.f1235h;
                    f fVar4 = lVar.f1236i;
                    boolean z9 = dVar3.f535x.f482d != null;
                    boolean z10 = dVar3.f536y.f482d != null;
                    boolean z11 = dVar3.f537z.f482d != null;
                    boolean z12 = dVar3.f486A.f482d != null;
                    f9 = 0.5f;
                    int i12 = dVar3.f498M;
                    if (z9 && z10 && z11 && z12) {
                        float f13 = dVar3.f497L;
                        boolean z13 = fVar3.f1222j;
                        int[] iArr = f1224k;
                        if (z13 && fVar4.f1222j) {
                            if (fVar.f1215c && fVar2.f1215c) {
                                m(iArr, ((f) fVar.l.get(0)).f1219g + fVar.f1218f, ((f) fVar2.l.get(0)).f1219g - fVar2.f1218f, fVar3.f1219g + fVar3.f1218f, fVar4.f1219g - fVar4.f1218f, f13, i12);
                                gVar.d(iArr[0]);
                                this.f1229b.f518e.f1232e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z14 = fVar.f1222j;
                        ArrayList arrayList = fVar3.l;
                        if (z14 && fVar2.f1222j) {
                            if (!fVar3.f1215c || !fVar4.f1215c) {
                                return;
                            }
                            m(iArr, fVar.f1219g + fVar.f1218f, fVar2.f1219g - fVar2.f1218f, ((f) arrayList.get(0)).f1219g + fVar3.f1218f, ((f) fVar4.l.get(0)).f1219g - fVar4.f1218f, f13, i12);
                            gVar.d(iArr[0]);
                            this.f1229b.f518e.f1232e.d(iArr[1]);
                        }
                        if (!fVar.f1215c || !fVar2.f1215c || !fVar3.f1215c || !fVar4.f1215c) {
                            return;
                        }
                        m(iArr, ((f) fVar.l.get(0)).f1219g + fVar.f1218f, ((f) fVar2.l.get(0)).f1219g - fVar2.f1218f, ((f) arrayList.get(0)).f1219g + fVar3.f1218f, ((f) fVar4.l.get(0)).f1219g - fVar4.f1218f, f13, i12);
                        gVar.d(iArr[0]);
                        this.f1229b.f518e.f1232e.d(iArr[1]);
                    } else if (z9 && z11) {
                        if (!fVar.f1215c || !fVar2.f1215c) {
                            return;
                        }
                        float f14 = dVar3.f497L;
                        int i13 = ((f) fVar.l.get(0)).f1219g + fVar.f1218f;
                        int i14 = ((f) fVar2.l.get(0)).f1219g - fVar2.f1218f;
                        if (i12 == -1 || i12 == 0) {
                            int g2 = g(i14 - i13, 0);
                            int i15 = (int) ((g2 * f14) + 0.5f);
                            int g9 = g(i15, 1);
                            if (i15 != g9) {
                                g2 = (int) ((g9 / f14) + 0.5f);
                            }
                            gVar.d(g2);
                            this.f1229b.f518e.f1232e.d(g9);
                        } else if (i12 == 1) {
                            int g10 = g(i14 - i13, 0);
                            int i16 = (int) ((g10 / f14) + 0.5f);
                            int g11 = g(i16, 1);
                            if (i16 != g11) {
                                g10 = (int) ((g11 * f14) + 0.5f);
                            }
                            gVar.d(g10);
                            this.f1229b.f518e.f1232e.d(g11);
                        }
                    } else if (z10 && z12) {
                        if (!fVar3.f1215c || !fVar4.f1215c) {
                            return;
                        }
                        float f15 = dVar3.f497L;
                        int i17 = ((f) fVar3.l.get(0)).f1219g + fVar3.f1218f;
                        int i18 = ((f) fVar4.l.get(0)).f1219g - fVar4.f1218f;
                        if (i12 != -1) {
                            if (i12 == 0) {
                                int g12 = g(i18 - i17, 1);
                                int i19 = (int) ((g12 * f15) + 0.5f);
                                int g13 = g(i19, 0);
                                if (i19 != g13) {
                                    g12 = (int) ((g13 / f15) + 0.5f);
                                }
                                gVar.d(g13);
                                this.f1229b.f518e.f1232e.d(g12);
                            }
                        }
                        int g14 = g(i18 - i17, 1);
                        int i20 = (int) ((g14 / f15) + 0.5f);
                        int g15 = g(i20, 0);
                        if (i20 != g15) {
                            g14 = (int) ((g15 * f15) + 0.5f);
                        }
                        gVar.d(g15);
                        this.f1229b.f518e.f1232e.d(g14);
                    }
                } else {
                    int i21 = dVar3.f498M;
                    if (i21 == -1) {
                        f10 = dVar3.f518e.f1232e.f1219g;
                        f11 = dVar3.f497L;
                    } else if (i21 == 0) {
                        f12 = dVar3.f518e.f1232e.f1219g / dVar3.f497L;
                        i9 = (int) (f12 + 0.5f);
                        gVar.d(i9);
                    } else if (i21 != 1) {
                        i9 = 0;
                        gVar.d(i9);
                    } else {
                        f10 = dVar3.f518e.f1232e.f1219g;
                        f11 = dVar3.f497L;
                    }
                    f12 = f10 * f11;
                    i9 = (int) (f12 + 0.5f);
                    gVar.d(i9);
                }
            }
            if (fVar.f1215c || !fVar2.f1215c) {
            }
            if (fVar.f1222j && fVar2.f1222j && gVar.f1222j) {
                return;
            }
            if (!gVar.f1222j && this.f1231d == 3) {
                C.d dVar5 = this.f1229b;
                if (dVar5.f523j == 0 && !dVar5.q()) {
                    f fVar5 = (f) fVar.l.get(0);
                    f fVar6 = (f) fVar2.l.get(0);
                    int i22 = fVar5.f1219g + fVar.f1218f;
                    int i23 = fVar6.f1219g + fVar2.f1218f;
                    fVar.d(i22);
                    fVar2.d(i23);
                    gVar.d(i23 - i22);
                    return;
                }
            }
            if (!gVar.f1222j && this.f1231d == 3 && this.f1228a == 1 && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                int min = Math.min((((f) fVar2.l.get(0)).f1219g + fVar2.f1218f) - (((f) fVar.l.get(0)).f1219g + fVar.f1218f), gVar.m);
                C.d dVar6 = this.f1229b;
                int i24 = dVar6.f525n;
                int max = Math.max(dVar6.m, min);
                if (i24 > 0) {
                    max = Math.min(i24, max);
                }
                gVar.d(max);
            }
            if (gVar.f1222j) {
                f fVar7 = (f) fVar.l.get(0);
                f fVar8 = (f) fVar2.l.get(0);
                int i25 = fVar7.f1219g;
                int i26 = fVar.f1218f + i25;
                int i27 = fVar8.f1219g;
                int i28 = fVar2.f1218f + i27;
                float f16 = this.f1229b.f503S;
                if (fVar7 == fVar8) {
                    f16 = f9;
                } else {
                    i25 = i26;
                    i27 = i28;
                }
                fVar.d((int) ((((i27 - i25) - gVar.f1219g) * f16) + i25 + f9));
                fVar2.d(fVar.f1219g + gVar.f1219g);
                return;
            }
            return;
        }
        f9 = 0.5f;
        if (fVar.f1215c) {
        }
    }

    @Override // D.m
    public final void d() {
        C.d dVar;
        C.d dVar2;
        C.d dVar3;
        C.d dVar4;
        C.d dVar5 = this.f1229b;
        boolean z8 = dVar5.f511a;
        g gVar = this.f1232e;
        if (z8) {
            gVar.d(dVar5.l());
        }
        boolean z9 = gVar.f1222j;
        f fVar = this.f1236i;
        f fVar2 = this.f1235h;
        if (!z9) {
            C.d dVar6 = this.f1229b;
            int i9 = dVar6.f516c0[0];
            this.f1231d = i9;
            if (i9 != 3) {
                if (i9 == 4 && (((dVar4 = dVar6.f494I) != null && dVar4.f516c0[0] == 1) || dVar4.f516c0[0] == 4)) {
                    int l = (dVar4.l() - this.f1229b.f535x.c()) - this.f1229b.f537z.c();
                    j jVar = dVar4.f517d;
                    m.b(fVar2, jVar.f1235h, this.f1229b.f535x.c());
                    m.b(fVar, jVar.f1236i, -this.f1229b.f537z.c());
                    gVar.d(l);
                    return;
                }
                if (i9 == 1) {
                    gVar.d(dVar6.l());
                }
            }
        } else if (this.f1231d == 4 && (((dVar2 = (dVar = this.f1229b).f494I) != null && dVar2.f516c0[0] == 1) || dVar2.f516c0[0] == 4)) {
            m.b(fVar2, dVar2.f517d.f1235h, dVar.f535x.c());
            m.b(fVar, dVar2.f517d.f1236i, -this.f1229b.f537z.c());
            return;
        }
        if (gVar.f1222j) {
            C.d dVar7 = this.f1229b;
            if (dVar7.f511a) {
                C.c[] cVarArr = dVar7.f491F;
                C.c cVar = cVarArr[0];
                C.c cVar2 = cVar.f482d;
                if (cVar2 != null && cVarArr[1].f482d != null) {
                    if (dVar7.q()) {
                        fVar2.f1218f = this.f1229b.f491F[0].c();
                        fVar.f1218f = -this.f1229b.f491F[1].c();
                        return;
                    }
                    f h9 = m.h(this.f1229b.f491F[0]);
                    if (h9 != null) {
                        m.b(fVar2, h9, this.f1229b.f491F[0].c());
                    }
                    f h10 = m.h(this.f1229b.f491F[1]);
                    if (h10 != null) {
                        m.b(fVar, h10, -this.f1229b.f491F[1].c());
                    }
                    fVar2.f1214b = true;
                    fVar.f1214b = true;
                    return;
                }
                if (cVar2 != null) {
                    f h11 = m.h(cVar);
                    if (h11 != null) {
                        m.b(fVar2, h11, this.f1229b.f491F[0].c());
                        m.b(fVar, fVar2, gVar.f1219g);
                        return;
                    }
                    return;
                }
                C.c cVar3 = cVarArr[1];
                if (cVar3.f482d != null) {
                    f h12 = m.h(cVar3);
                    if (h12 != null) {
                        m.b(fVar, h12, -this.f1229b.f491F[1].c());
                        m.b(fVar2, fVar, -gVar.f1219g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof C.i) || dVar7.f494I == null || dVar7.g(7).f482d != null) {
                    return;
                }
                C.d dVar8 = this.f1229b;
                m.b(fVar2, dVar8.f494I.f517d.f1235h, dVar8.m());
                m.b(fVar, fVar2, gVar.f1219g);
                return;
            }
        }
        if (this.f1231d == 3) {
            C.d dVar9 = this.f1229b;
            int i10 = dVar9.f523j;
            if (i10 == 2) {
                C.d dVar10 = dVar9.f494I;
                if (dVar10 != null) {
                    g gVar2 = dVar10.f518e.f1232e;
                    gVar.l.add(gVar2);
                    gVar2.f1223k.add(gVar);
                    gVar.f1214b = true;
                    gVar.f1223k.add(fVar2);
                    gVar.f1223k.add(fVar);
                }
            } else if (i10 == 3) {
                if (dVar9.f524k == 3) {
                    fVar2.f1213a = this;
                    fVar.f1213a = this;
                    l lVar = dVar9.f518e;
                    lVar.f1235h.f1213a = this;
                    lVar.f1236i.f1213a = this;
                    gVar.f1213a = this;
                    if (dVar9.r()) {
                        gVar.l.add(this.f1229b.f518e.f1232e);
                        this.f1229b.f518e.f1232e.f1223k.add(gVar);
                        l lVar2 = this.f1229b.f518e;
                        lVar2.f1232e.f1213a = this;
                        gVar.l.add(lVar2.f1235h);
                        gVar.l.add(this.f1229b.f518e.f1236i);
                        this.f1229b.f518e.f1235h.f1223k.add(gVar);
                        this.f1229b.f518e.f1236i.f1223k.add(gVar);
                    } else if (this.f1229b.q()) {
                        this.f1229b.f518e.f1232e.l.add(gVar);
                        gVar.f1223k.add(this.f1229b.f518e.f1232e);
                    } else {
                        this.f1229b.f518e.f1232e.l.add(gVar);
                    }
                } else {
                    g gVar3 = dVar9.f518e.f1232e;
                    gVar.l.add(gVar3);
                    gVar3.f1223k.add(gVar);
                    this.f1229b.f518e.f1235h.f1223k.add(gVar);
                    this.f1229b.f518e.f1236i.f1223k.add(gVar);
                    gVar.f1214b = true;
                    gVar.f1223k.add(fVar2);
                    gVar.f1223k.add(fVar);
                    fVar2.l.add(gVar);
                    fVar.l.add(gVar);
                }
            }
        }
        C.d dVar11 = this.f1229b;
        C.c[] cVarArr2 = dVar11.f491F;
        C.c cVar4 = cVarArr2[0];
        C.c cVar5 = cVar4.f482d;
        if (cVar5 != null && cVarArr2[1].f482d != null) {
            if (dVar11.q()) {
                fVar2.f1218f = this.f1229b.f491F[0].c();
                fVar.f1218f = -this.f1229b.f491F[1].c();
                return;
            }
            f h13 = m.h(this.f1229b.f491F[0]);
            f h14 = m.h(this.f1229b.f491F[1]);
            h13.b(this);
            h14.b(this);
            this.f1237j = 4;
            return;
        }
        if (cVar5 != null) {
            f h15 = m.h(cVar4);
            if (h15 != null) {
                m.b(fVar2, h15, this.f1229b.f491F[0].c());
                c(fVar, fVar2, 1, gVar);
                return;
            }
            return;
        }
        C.c cVar6 = cVarArr2[1];
        if (cVar6.f482d != null) {
            f h16 = m.h(cVar6);
            if (h16 != null) {
                m.b(fVar, h16, -this.f1229b.f491F[1].c());
                c(fVar2, fVar, -1, gVar);
                return;
            }
            return;
        }
        if ((dVar11 instanceof C.i) || (dVar3 = dVar11.f494I) == null) {
            return;
        }
        m.b(fVar2, dVar3.f517d.f1235h, dVar11.m());
        c(fVar, fVar2, 1, gVar);
    }

    @Override // D.m
    public final void e() {
        f fVar = this.f1235h;
        if (fVar.f1222j) {
            this.f1229b.f499N = fVar.f1219g;
        }
    }

    @Override // D.m
    public final void f() {
        this.f1230c = null;
        this.f1235h.c();
        this.f1236i.c();
        this.f1232e.c();
        this.f1234g = false;
    }

    @Override // D.m
    public final boolean k() {
        return this.f1231d != 3 || this.f1229b.f523j == 0;
    }

    public final void n() {
        this.f1234g = false;
        f fVar = this.f1235h;
        fVar.c();
        fVar.f1222j = false;
        f fVar2 = this.f1236i;
        fVar2.c();
        fVar2.f1222j = false;
        this.f1232e.f1222j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f1229b.f507W;
    }
}
