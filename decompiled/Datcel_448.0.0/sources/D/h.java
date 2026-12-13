package D;

/* loaded from: classes.dex */
public final class h extends m {
    @Override // D.d
    public final void a(d dVar) {
        f fVar = this.f1235h;
        if (fVar.f1215c && !fVar.f1222j) {
            fVar.d((int) ((((f) fVar.l.get(0)).f1219g * ((C.h) this.f1229b).d0) + 0.5f));
        }
    }

    @Override // D.m
    public final void d() {
        C.d dVar = this.f1229b;
        C.h hVar = (C.h) dVar;
        int i9 = hVar.f604e0;
        int i10 = hVar.f605f0;
        int i11 = hVar.f607h0;
        f fVar = this.f1235h;
        if (i11 == 1) {
            if (i9 != -1) {
                fVar.l.add(dVar.f494I.f517d.f1235h);
                this.f1229b.f494I.f517d.f1235h.f1223k.add(fVar);
                fVar.f1218f = i9;
            } else if (i10 != -1) {
                fVar.l.add(dVar.f494I.f517d.f1236i);
                this.f1229b.f494I.f517d.f1236i.f1223k.add(fVar);
                fVar.f1218f = -i10;
            } else {
                fVar.f1214b = true;
                fVar.l.add(dVar.f494I.f517d.f1236i);
                this.f1229b.f494I.f517d.f1236i.f1223k.add(fVar);
            }
            m(this.f1229b.f517d.f1235h);
            m(this.f1229b.f517d.f1236i);
            return;
        }
        if (i9 != -1) {
            fVar.l.add(dVar.f494I.f518e.f1235h);
            this.f1229b.f494I.f518e.f1235h.f1223k.add(fVar);
            fVar.f1218f = i9;
        } else if (i10 != -1) {
            fVar.l.add(dVar.f494I.f518e.f1236i);
            this.f1229b.f494I.f518e.f1236i.f1223k.add(fVar);
            fVar.f1218f = -i10;
        } else {
            fVar.f1214b = true;
            fVar.l.add(dVar.f494I.f518e.f1236i);
            this.f1229b.f494I.f518e.f1236i.f1223k.add(fVar);
        }
        m(this.f1229b.f518e.f1235h);
        m(this.f1229b.f518e.f1236i);
    }

    @Override // D.m
    public final void e() {
        C.d dVar = this.f1229b;
        int i9 = ((C.h) dVar).f607h0;
        f fVar = this.f1235h;
        if (i9 == 1) {
            dVar.f499N = fVar.f1219g;
        } else {
            dVar.f500O = fVar.f1219g;
        }
    }

    @Override // D.m
    public final void f() {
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
