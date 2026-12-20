package u;

import java.util.Iterator;
import u.f;

/* loaded from: classes.dex */
class i extends m {
    public i(t.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f34345h.f34313k.add(fVar);
        fVar.f34314l.add(this.f34345h);
    }

    @Override // u.m, u.d
    public void a(d dVar) {
        t.a aVar = (t.a) this.f34339b;
        int H0 = aVar.H0();
        Iterator it = this.f34345h.f34314l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f34309g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (H0 == 0 || H0 == 2) {
            this.f34345h.d(i11 + aVar.I0());
        } else {
            this.f34345h.d(i10 + aVar.I0());
        }
    }

    @Override // u.m
    void d() {
        m mVar;
        t.e eVar = this.f34339b;
        if (eVar instanceof t.a) {
            this.f34345h.f34304b = true;
            t.a aVar = (t.a) eVar;
            int H0 = aVar.H0();
            boolean G0 = aVar.G0();
            int i10 = 0;
            if (H0 == 0) {
                this.f34345h.f34307e = f.a.LEFT;
                while (i10 < aVar.f34204x0) {
                    t.e eVar2 = aVar.f34203w0[i10];
                    if (G0 || eVar2.M() != 8) {
                        f fVar = eVar2.f34149e.f34345h;
                        fVar.f34313k.add(this.f34345h);
                        this.f34345h.f34314l.add(fVar);
                    }
                    i10++;
                }
            } else {
                if (H0 != 1) {
                    if (H0 == 2) {
                        this.f34345h.f34307e = f.a.TOP;
                        while (i10 < aVar.f34204x0) {
                            t.e eVar3 = aVar.f34203w0[i10];
                            if (G0 || eVar3.M() != 8) {
                                f fVar2 = eVar3.f34151f.f34345h;
                                fVar2.f34313k.add(this.f34345h);
                                this.f34345h.f34314l.add(fVar2);
                            }
                            i10++;
                        }
                    } else {
                        if (H0 != 3) {
                            return;
                        }
                        this.f34345h.f34307e = f.a.BOTTOM;
                        while (i10 < aVar.f34204x0) {
                            t.e eVar4 = aVar.f34203w0[i10];
                            if (G0 || eVar4.M() != 8) {
                                f fVar3 = eVar4.f34151f.f34346i;
                                fVar3.f34313k.add(this.f34345h);
                                this.f34345h.f34314l.add(fVar3);
                            }
                            i10++;
                        }
                    }
                    q(this.f34339b.f34151f.f34345h);
                    mVar = this.f34339b.f34151f;
                    q(mVar.f34346i);
                }
                this.f34345h.f34307e = f.a.RIGHT;
                while (i10 < aVar.f34204x0) {
                    t.e eVar5 = aVar.f34203w0[i10];
                    if (G0 || eVar5.M() != 8) {
                        f fVar4 = eVar5.f34149e.f34346i;
                        fVar4.f34313k.add(this.f34345h);
                        this.f34345h.f34314l.add(fVar4);
                    }
                    i10++;
                }
            }
            q(this.f34339b.f34149e.f34345h);
            mVar = this.f34339b.f34149e;
            q(mVar.f34346i);
        }
    }

    @Override // u.m
    public void e() {
        t.e eVar = this.f34339b;
        if (eVar instanceof t.a) {
            int H0 = ((t.a) eVar).H0();
            if (H0 == 0 || H0 == 1) {
                this.f34339b.B0(this.f34345h.f34309g);
            } else {
                this.f34339b.C0(this.f34345h.f34309g);
            }
        }
    }

    @Override // u.m
    void f() {
        this.f34340c = null;
        this.f34345h.c();
    }

    @Override // u.m
    boolean m() {
        return false;
    }
}
