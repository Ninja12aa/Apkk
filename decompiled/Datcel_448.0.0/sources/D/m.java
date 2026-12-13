package D;

/* loaded from: classes.dex */
public abstract class m implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f1228a;

    /* renamed from: b, reason: collision with root package name */
    public C.d f1229b;

    /* renamed from: c, reason: collision with root package name */
    public k f1230c;

    /* renamed from: d, reason: collision with root package name */
    public int f1231d;

    /* renamed from: e, reason: collision with root package name */
    public final g f1232e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f1233f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1234g = false;

    /* renamed from: h, reason: collision with root package name */
    public final f f1235h = new f(this);

    /* renamed from: i, reason: collision with root package name */
    public final f f1236i = new f(this);

    /* renamed from: j, reason: collision with root package name */
    public int f1237j = 1;

    public m(C.d dVar) {
        this.f1229b = dVar;
    }

    public static void b(f fVar, f fVar2, int i9) {
        fVar.l.add(fVar2);
        fVar.f1218f = i9;
        fVar2.f1223k.add(fVar);
    }

    public static f h(C.c cVar) {
        C.c cVar2 = cVar.f482d;
        if (cVar2 == null) {
            return null;
        }
        int d4 = B.j.d(cVar2.f481c);
        C.d dVar = cVar2.f480b;
        if (d4 == 1) {
            return dVar.f517d.f1235h;
        }
        if (d4 == 2) {
            return dVar.f518e.f1235h;
        }
        if (d4 == 3) {
            return dVar.f517d.f1236i;
        }
        if (d4 == 4) {
            return dVar.f518e.f1236i;
        }
        if (d4 != 5) {
            return null;
        }
        return dVar.f518e.f1227k;
    }

    public static f i(C.c cVar, int i9) {
        C.c cVar2 = cVar.f482d;
        if (cVar2 == null) {
            return null;
        }
        C.d dVar = cVar2.f480b;
        m mVar = i9 == 0 ? dVar.f517d : dVar.f518e;
        int d4 = B.j.d(cVar2.f481c);
        if (d4 == 1 || d4 == 2) {
            return mVar.f1235h;
        }
        if (d4 == 3 || d4 == 4) {
            return mVar.f1236i;
        }
        return null;
    }

    public final void c(f fVar, f fVar2, int i9, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f1232e);
        fVar.f1220h = i9;
        fVar.f1221i = gVar;
        fVar2.f1223k.add(fVar);
        gVar.f1223k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i9, int i10) {
        if (i10 == 0) {
            C.d dVar = this.f1229b;
            int i11 = dVar.f525n;
            int max = Math.max(dVar.m, i9);
            if (i11 > 0) {
                max = Math.min(i11, i9);
            }
            if (max != i9) {
                return max;
            }
        } else {
            C.d dVar2 = this.f1229b;
            int i12 = dVar2.f528q;
            int max2 = Math.max(dVar2.f527p, i9);
            if (i12 > 0) {
                max2 = Math.min(i12, i9);
            }
            if (max2 != i9) {
                return max2;
            }
        }
        return i9;
    }

    public long j() {
        if (this.f1232e.f1222j) {
            return r0.f1219g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(C.c cVar, C.c cVar2, int i9) {
        f h9 = h(cVar);
        f h10 = h(cVar2);
        if (h9.f1222j && h10.f1222j) {
            int c3 = cVar.c() + h9.f1219g;
            int c9 = h10.f1219g - cVar2.c();
            int i10 = c9 - c3;
            g gVar = this.f1232e;
            if (!gVar.f1222j && this.f1231d == 3) {
                int i11 = this.f1228a;
                if (i11 == 0) {
                    gVar.d(g(i10, i9));
                } else if (i11 == 1) {
                    gVar.d(Math.min(g(gVar.m, i9), i10));
                } else if (i11 == 2) {
                    C.d dVar = this.f1229b;
                    C.d dVar2 = dVar.f494I;
                    if (dVar2 != null) {
                        if ((i9 == 0 ? dVar2.f517d : dVar2.f518e).f1232e.f1222j) {
                            gVar.d(g((int) ((r6.f1219g * (i9 == 0 ? dVar.f526o : dVar.f529r)) + 0.5f), i9));
                        }
                    }
                } else if (i11 == 3) {
                    C.d dVar3 = this.f1229b;
                    m mVar = dVar3.f517d;
                    int i12 = mVar.f1231d;
                    m mVar2 = dVar3.f518e;
                    if (i12 != 3 || mVar.f1228a != 3 || mVar2.f1231d != 3 || mVar2.f1228a != 3) {
                        if (i9 == 0) {
                            mVar = mVar2;
                        }
                        if (mVar.f1232e.f1222j) {
                            float f9 = dVar3.f497L;
                            gVar.d(i9 == 1 ? (int) ((r6.f1219g / f9) + 0.5f) : (int) ((f9 * r6.f1219g) + 0.5f));
                        }
                    }
                }
            }
            if (gVar.f1222j) {
                int i13 = gVar.f1219g;
                f fVar = this.f1236i;
                f fVar2 = this.f1235h;
                if (i13 == i10) {
                    fVar2.d(c3);
                    fVar.d(c9);
                    return;
                }
                C.d dVar4 = this.f1229b;
                float f10 = i9 == 0 ? dVar4.f503S : dVar4.f504T;
                if (h9 == h10) {
                    c3 = h9.f1219g;
                    c9 = h10.f1219g;
                    f10 = 0.5f;
                }
                fVar2.d((int) ((((c9 - c3) - i13) * f10) + c3 + 0.5f));
                fVar.d(fVar2.f1219g + gVar.f1219g);
            }
        }
    }
}
