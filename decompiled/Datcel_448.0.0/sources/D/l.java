package D;

/* loaded from: classes.dex */
public final class l extends m {

    /* renamed from: k, reason: collision with root package name */
    public f f1227k;
    public a l;

    @Override // D.d
    public final void a(d dVar) {
        float f9;
        float f10;
        float f11;
        int i9;
        if (B.j.d(this.f1237j) == 3) {
            C.d dVar2 = this.f1229b;
            l(dVar2.f536y, dVar2.f486A, 1);
            return;
        }
        g gVar = this.f1232e;
        if (gVar.f1215c && !gVar.f1222j && this.f1231d == 3) {
            C.d dVar3 = this.f1229b;
            int i10 = dVar3.f524k;
            if (i10 == 2) {
                C.d dVar4 = dVar3.f494I;
                if (dVar4 != null) {
                    if (dVar4.f518e.f1232e.f1222j) {
                        gVar.d((int) ((r5.f1219g * dVar3.f529r) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                g gVar2 = dVar3.f517d.f1232e;
                if (gVar2.f1222j) {
                    int i11 = dVar3.f498M;
                    if (i11 == -1) {
                        f9 = gVar2.f1219g;
                        f10 = dVar3.f497L;
                    } else if (i11 == 0) {
                        f11 = gVar2.f1219g * dVar3.f497L;
                        i9 = (int) (f11 + 0.5f);
                        gVar.d(i9);
                    } else if (i11 != 1) {
                        i9 = 0;
                        gVar.d(i9);
                    } else {
                        f9 = gVar2.f1219g;
                        f10 = dVar3.f497L;
                    }
                    f11 = f9 / f10;
                    i9 = (int) (f11 + 0.5f);
                    gVar.d(i9);
                }
            }
        }
        f fVar = this.f1235h;
        if (fVar.f1215c) {
            f fVar2 = this.f1236i;
            if (fVar2.f1215c) {
                if (fVar.f1222j && fVar2.f1222j && gVar.f1222j) {
                    return;
                }
                if (!gVar.f1222j && this.f1231d == 3) {
                    C.d dVar5 = this.f1229b;
                    if (dVar5.f523j == 0 && !dVar5.r()) {
                        f fVar3 = (f) fVar.l.get(0);
                        f fVar4 = (f) fVar2.l.get(0);
                        int i12 = fVar3.f1219g + fVar.f1218f;
                        int i13 = fVar4.f1219g + fVar2.f1218f;
                        fVar.d(i12);
                        fVar2.d(i13);
                        gVar.d(i13 - i12);
                        return;
                    }
                }
                if (!gVar.f1222j && this.f1231d == 3 && this.f1228a == 1 && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                    f fVar5 = (f) fVar.l.get(0);
                    int i14 = (((f) fVar2.l.get(0)).f1219g + fVar2.f1218f) - (fVar5.f1219g + fVar.f1218f);
                    int i15 = gVar.m;
                    if (i14 < i15) {
                        gVar.d(i14);
                    } else {
                        gVar.d(i15);
                    }
                }
                if (gVar.f1222j && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                    f fVar6 = (f) fVar.l.get(0);
                    f fVar7 = (f) fVar2.l.get(0);
                    int i16 = fVar6.f1219g;
                    int i17 = fVar.f1218f + i16;
                    int i18 = fVar7.f1219g;
                    int i19 = fVar2.f1218f + i18;
                    float f12 = this.f1229b.f504T;
                    if (fVar6 == fVar7) {
                        f12 = 0.5f;
                    } else {
                        i16 = i17;
                        i18 = i19;
                    }
                    fVar.d((int) ((((i18 - i16) - gVar.f1219g) * f12) + i16 + 0.5f));
                    fVar2.d(fVar.f1219g + gVar.f1219g);
                }
            }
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
            gVar.d(dVar5.i());
        }
        boolean z9 = gVar.f1222j;
        f fVar = this.f1236i;
        f fVar2 = this.f1235h;
        if (!z9) {
            C.d dVar6 = this.f1229b;
            this.f1231d = dVar6.f516c0[1];
            if (dVar6.f534w) {
                this.l = new a(this);
            }
            int i9 = this.f1231d;
            if (i9 != 3) {
                if (i9 == 4 && (dVar4 = this.f1229b.f494I) != null && dVar4.f516c0[1] == 1) {
                    int i10 = (dVar4.i() - this.f1229b.f536y.c()) - this.f1229b.f486A.c();
                    l lVar = dVar4.f518e;
                    m.b(fVar2, lVar.f1235h, this.f1229b.f536y.c());
                    m.b(fVar, lVar.f1236i, -this.f1229b.f486A.c());
                    gVar.d(i10);
                    return;
                }
                if (i9 == 1) {
                    gVar.d(this.f1229b.i());
                }
            }
        } else if (this.f1231d == 4 && (dVar2 = (dVar = this.f1229b).f494I) != null && dVar2.f516c0[1] == 1) {
            l lVar2 = dVar2.f518e;
            m.b(fVar2, lVar2.f1235h, dVar.f536y.c());
            m.b(fVar, lVar2.f1236i, -this.f1229b.f486A.c());
            return;
        }
        boolean z10 = gVar.f1222j;
        f fVar3 = this.f1227k;
        if (z10) {
            C.d dVar7 = this.f1229b;
            if (dVar7.f511a) {
                C.c[] cVarArr = dVar7.f491F;
                C.c cVar = cVarArr[2];
                C.c cVar2 = cVar.f482d;
                if (cVar2 != null && cVarArr[3].f482d != null) {
                    if (dVar7.r()) {
                        fVar2.f1218f = this.f1229b.f491F[2].c();
                        fVar.f1218f = -this.f1229b.f491F[3].c();
                    } else {
                        f h9 = m.h(this.f1229b.f491F[2]);
                        if (h9 != null) {
                            m.b(fVar2, h9, this.f1229b.f491F[2].c());
                        }
                        f h10 = m.h(this.f1229b.f491F[3]);
                        if (h10 != null) {
                            m.b(fVar, h10, -this.f1229b.f491F[3].c());
                        }
                        fVar2.f1214b = true;
                        fVar.f1214b = true;
                    }
                    C.d dVar8 = this.f1229b;
                    if (dVar8.f534w) {
                        m.b(fVar3, fVar2, dVar8.P);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    f h11 = m.h(cVar);
                    if (h11 != null) {
                        m.b(fVar2, h11, this.f1229b.f491F[2].c());
                        m.b(fVar, fVar2, gVar.f1219g);
                        C.d dVar9 = this.f1229b;
                        if (dVar9.f534w) {
                            m.b(fVar3, fVar2, dVar9.P);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C.c cVar3 = cVarArr[3];
                if (cVar3.f482d != null) {
                    f h12 = m.h(cVar3);
                    if (h12 != null) {
                        m.b(fVar, h12, -this.f1229b.f491F[3].c());
                        m.b(fVar2, fVar, -gVar.f1219g);
                    }
                    C.d dVar10 = this.f1229b;
                    if (dVar10.f534w) {
                        m.b(fVar3, fVar2, dVar10.P);
                        return;
                    }
                    return;
                }
                C.c cVar4 = cVarArr[4];
                if (cVar4.f482d != null) {
                    f h13 = m.h(cVar4);
                    if (h13 != null) {
                        m.b(fVar3, h13, 0);
                        m.b(fVar2, fVar3, -this.f1229b.P);
                        m.b(fVar, fVar2, gVar.f1219g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof C.i) || dVar7.f494I == null || dVar7.g(7).f482d != null) {
                    return;
                }
                C.d dVar11 = this.f1229b;
                m.b(fVar2, dVar11.f494I.f518e.f1235h, dVar11.n());
                m.b(fVar, fVar2, gVar.f1219g);
                C.d dVar12 = this.f1229b;
                if (dVar12.f534w) {
                    m.b(fVar3, fVar2, dVar12.P);
                    return;
                }
                return;
            }
        }
        if (z10 || this.f1231d != 3) {
            gVar.b(this);
        } else {
            C.d dVar13 = this.f1229b;
            int i11 = dVar13.f524k;
            if (i11 == 2) {
                C.d dVar14 = dVar13.f494I;
                if (dVar14 != null) {
                    g gVar2 = dVar14.f518e.f1232e;
                    gVar.l.add(gVar2);
                    gVar2.f1223k.add(gVar);
                    gVar.f1214b = true;
                    gVar.f1223k.add(fVar2);
                    gVar.f1223k.add(fVar);
                }
            } else if (i11 == 3 && !dVar13.r()) {
                C.d dVar15 = this.f1229b;
                if (dVar15.f523j != 3) {
                    g gVar3 = dVar15.f517d.f1232e;
                    gVar.l.add(gVar3);
                    gVar3.f1223k.add(gVar);
                    gVar.f1214b = true;
                    gVar.f1223k.add(fVar2);
                    gVar.f1223k.add(fVar);
                }
            }
        }
        C.d dVar16 = this.f1229b;
        C.c[] cVarArr2 = dVar16.f491F;
        C.c cVar5 = cVarArr2[2];
        C.c cVar6 = cVar5.f482d;
        if (cVar6 != null && cVarArr2[3].f482d != null) {
            if (dVar16.r()) {
                fVar2.f1218f = this.f1229b.f491F[2].c();
                fVar.f1218f = -this.f1229b.f491F[3].c();
            } else {
                f h14 = m.h(this.f1229b.f491F[2]);
                f h15 = m.h(this.f1229b.f491F[3]);
                h14.b(this);
                h15.b(this);
                this.f1237j = 4;
            }
            if (this.f1229b.f534w) {
                c(fVar3, fVar2, 1, this.l);
            }
        } else if (cVar6 != null) {
            f h16 = m.h(cVar5);
            if (h16 != null) {
                m.b(fVar2, h16, this.f1229b.f491F[2].c());
                c(fVar, fVar2, 1, gVar);
                if (this.f1229b.f534w) {
                    c(fVar3, fVar2, 1, this.l);
                }
                if (this.f1231d == 3) {
                    C.d dVar17 = this.f1229b;
                    if (dVar17.f497L > 0.0f) {
                        j jVar = dVar17.f517d;
                        if (jVar.f1231d == 3) {
                            jVar.f1232e.f1223k.add(gVar);
                            gVar.l.add(this.f1229b.f517d.f1232e);
                            gVar.f1213a = this;
                        }
                    }
                }
            }
        } else {
            C.c cVar7 = cVarArr2[3];
            if (cVar7.f482d != null) {
                f h17 = m.h(cVar7);
                if (h17 != null) {
                    m.b(fVar, h17, -this.f1229b.f491F[3].c());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f1229b.f534w) {
                        c(fVar3, fVar2, 1, this.l);
                    }
                }
            } else {
                C.c cVar8 = cVarArr2[4];
                if (cVar8.f482d != null) {
                    f h18 = m.h(cVar8);
                    if (h18 != null) {
                        m.b(fVar3, h18, 0);
                        c(fVar2, fVar3, -1, this.l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(dVar16 instanceof C.i) && (dVar3 = dVar16.f494I) != null) {
                    m.b(fVar2, dVar3.f518e.f1235h, dVar16.n());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f1229b.f534w) {
                        c(fVar3, fVar2, 1, this.l);
                    }
                    if (this.f1231d == 3) {
                        C.d dVar18 = this.f1229b;
                        if (dVar18.f497L > 0.0f) {
                            j jVar2 = dVar18.f517d;
                            if (jVar2.f1231d == 3) {
                                jVar2.f1232e.f1223k.add(gVar);
                                gVar.l.add(this.f1229b.f517d.f1232e);
                                gVar.f1213a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.l.size() == 0) {
            gVar.f1215c = true;
        }
    }

    @Override // D.m
    public final void e() {
        f fVar = this.f1235h;
        if (fVar.f1222j) {
            this.f1229b.f500O = fVar.f1219g;
        }
    }

    @Override // D.m
    public final void f() {
        this.f1230c = null;
        this.f1235h.c();
        this.f1236i.c();
        this.f1227k.c();
        this.f1232e.c();
        this.f1234g = false;
    }

    @Override // D.m
    public final boolean k() {
        return this.f1231d != 3 || this.f1229b.f524k == 0;
    }

    public final void m() {
        this.f1234g = false;
        f fVar = this.f1235h;
        fVar.c();
        fVar.f1222j = false;
        f fVar2 = this.f1236i;
        fVar2.c();
        fVar2.f1222j = false;
        f fVar3 = this.f1227k;
        fVar3.c();
        fVar3.f1222j = false;
        this.f1232e.f1222j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f1229b.f507W;
    }
}
