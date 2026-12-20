package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
class z {

    /* renamed from: a, reason: collision with root package name */
    final androidx.collection.g f4444a = new androidx.collection.g();

    /* renamed from: b, reason: collision with root package name */
    final androidx.collection.d f4445b = new androidx.collection.d();

    static class a {

        /* renamed from: d, reason: collision with root package name */
        static androidx.core.util.e f4446d = new androidx.core.util.f(20);

        /* renamed from: a, reason: collision with root package name */
        int f4447a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView.l.c f4448b;

        /* renamed from: c, reason: collision with root package name */
        RecyclerView.l.c f4449c;

        private a() {
        }

        static void a() {
            while (f4446d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f4446d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f4447a = 0;
            aVar.f4448b = null;
            aVar.f4449c = null;
            f4446d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.d0 d0Var);

        void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    z() {
    }

    private RecyclerView.l.c l(RecyclerView.d0 d0Var, int i10) {
        a aVar;
        RecyclerView.l.c cVar;
        int f10 = this.f4444a.f(d0Var);
        if (f10 >= 0 && (aVar = (a) this.f4444a.m(f10)) != null) {
            int i11 = aVar.f4447a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f4447a = i12;
                if (i10 == 4) {
                    cVar = aVar.f4448b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVar.f4449c;
                }
                if ((i12 & 12) == 0) {
                    this.f4444a.k(f10);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = (a) this.f4444a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f4444a.put(d0Var, aVar);
        }
        aVar.f4447a |= 2;
        aVar.f4448b = cVar;
    }

    void b(RecyclerView.d0 d0Var) {
        a aVar = (a) this.f4444a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f4444a.put(d0Var, aVar);
        }
        aVar.f4447a |= 1;
    }

    void c(long j10, RecyclerView.d0 d0Var) {
        this.f4445b.j(j10, d0Var);
    }

    void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = (a) this.f4444a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f4444a.put(d0Var, aVar);
        }
        aVar.f4449c = cVar;
        aVar.f4447a |= 8;
    }

    void e(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = (a) this.f4444a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f4444a.put(d0Var, aVar);
        }
        aVar.f4448b = cVar;
        aVar.f4447a |= 4;
    }

    void f() {
        this.f4444a.clear();
        this.f4445b.b();
    }

    RecyclerView.d0 g(long j10) {
        return (RecyclerView.d0) this.f4445b.f(j10);
    }

    boolean h(RecyclerView.d0 d0Var) {
        a aVar = (a) this.f4444a.get(d0Var);
        return (aVar == null || (aVar.f4447a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.d0 d0Var) {
        a aVar = (a) this.f4444a.get(d0Var);
        return (aVar == null || (aVar.f4447a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.d0 d0Var) {
        p(d0Var);
    }

    RecyclerView.l.c m(RecyclerView.d0 d0Var) {
        return l(d0Var, 8);
    }

    RecyclerView.l.c n(RecyclerView.d0 d0Var) {
        return l(d0Var, 4);
    }

    void o(b bVar) {
        RecyclerView.l.c cVar;
        RecyclerView.l.c cVar2;
        for (int size = this.f4444a.size() - 1; size >= 0; size--) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) this.f4444a.i(size);
            a aVar = (a) this.f4444a.k(size);
            int i10 = aVar.f4447a;
            if ((i10 & 3) != 3) {
                if ((i10 & 1) != 0) {
                    cVar = aVar.f4448b;
                    cVar2 = cVar != null ? aVar.f4449c : null;
                } else {
                    if ((i10 & 14) != 14) {
                        if ((i10 & 12) == 12) {
                            bVar.d(d0Var, aVar.f4448b, aVar.f4449c);
                        } else if ((i10 & 4) != 0) {
                            cVar = aVar.f4448b;
                        } else if ((i10 & 8) == 0) {
                        }
                        a.c(aVar);
                    }
                    bVar.b(d0Var, aVar.f4448b, aVar.f4449c);
                    a.c(aVar);
                }
                bVar.c(d0Var, cVar, cVar2);
                a.c(aVar);
            }
            bVar.a(d0Var);
            a.c(aVar);
        }
    }

    void p(RecyclerView.d0 d0Var) {
        a aVar = (a) this.f4444a.get(d0Var);
        if (aVar == null) {
            return;
        }
        aVar.f4447a &= -2;
    }

    void q(RecyclerView.d0 d0Var) {
        int m10 = this.f4445b.m() - 1;
        while (true) {
            if (m10 < 0) {
                break;
            }
            if (d0Var == this.f4445b.n(m10)) {
                this.f4445b.l(m10);
                break;
            }
            m10--;
        }
        a aVar = (a) this.f4444a.remove(d0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
