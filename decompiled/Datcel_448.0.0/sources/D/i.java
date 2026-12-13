package D;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class i extends m {
    @Override // D.d
    public final void a(d dVar) {
        C.a aVar = (C.a) this.f1229b;
        int i9 = aVar.f461f0;
        f fVar = this.f1235h;
        Iterator it = fVar.l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f1219g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (i9 == 0 || i9 == 2) {
            fVar.d(i11 + aVar.f463h0);
        } else {
            fVar.d(i10 + aVar.f463h0);
        }
    }

    @Override // D.m
    public final void d() {
        C.d dVar = this.f1229b;
        if (dVar instanceof C.a) {
            f fVar = this.f1235h;
            fVar.f1214b = true;
            C.a aVar = (C.a) dVar;
            int i9 = aVar.f461f0;
            boolean z8 = aVar.f462g0;
            int i10 = 0;
            if (i9 == 0) {
                fVar.f1217e = 4;
                while (i10 < aVar.f608e0) {
                    C.d dVar2 = aVar.d0[i10];
                    if (z8 || dVar2.f506V != 8) {
                        f fVar2 = dVar2.f517d.f1235h;
                        fVar2.f1223k.add(fVar);
                        fVar.l.add(fVar2);
                    }
                    i10++;
                }
                m(this.f1229b.f517d.f1235h);
                m(this.f1229b.f517d.f1236i);
                return;
            }
            if (i9 == 1) {
                fVar.f1217e = 5;
                while (i10 < aVar.f608e0) {
                    C.d dVar3 = aVar.d0[i10];
                    if (z8 || dVar3.f506V != 8) {
                        f fVar3 = dVar3.f517d.f1236i;
                        fVar3.f1223k.add(fVar);
                        fVar.l.add(fVar3);
                    }
                    i10++;
                }
                m(this.f1229b.f517d.f1235h);
                m(this.f1229b.f517d.f1236i);
                return;
            }
            if (i9 == 2) {
                fVar.f1217e = 6;
                while (i10 < aVar.f608e0) {
                    C.d dVar4 = aVar.d0[i10];
                    if (z8 || dVar4.f506V != 8) {
                        f fVar4 = dVar4.f518e.f1235h;
                        fVar4.f1223k.add(fVar);
                        fVar.l.add(fVar4);
                    }
                    i10++;
                }
                m(this.f1229b.f518e.f1235h);
                m(this.f1229b.f518e.f1236i);
                return;
            }
            if (i9 != 3) {
                return;
            }
            fVar.f1217e = 7;
            while (i10 < aVar.f608e0) {
                C.d dVar5 = aVar.d0[i10];
                if (z8 || dVar5.f506V != 8) {
                    f fVar5 = dVar5.f518e.f1236i;
                    fVar5.f1223k.add(fVar);
                    fVar.l.add(fVar5);
                }
                i10++;
            }
            m(this.f1229b.f518e.f1235h);
            m(this.f1229b.f518e.f1236i);
        }
    }

    @Override // D.m
    public final void e() {
        C.d dVar = this.f1229b;
        if (dVar instanceof C.a) {
            int i9 = ((C.a) dVar).f461f0;
            f fVar = this.f1235h;
            if (i9 == 0 || i9 == 1) {
                dVar.f499N = fVar.f1219g;
            } else {
                dVar.f500O = fVar.f1219g;
            }
        }
    }

    @Override // D.m
    public final void f() {
        this.f1230c = null;
        this.f1235h.c();
    }

    @Override // D.m
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f1235h;
        fVar2.f1223k.add(fVar);
        fVar.l.add(fVar2);
    }
}
