package u;

/* loaded from: classes.dex */
class h extends m {
    public h(t.e eVar) {
        super(eVar);
        eVar.f34149e.f();
        eVar.f34151f.f();
        this.f34343f = ((t.g) eVar).G0();
    }

    private void q(f fVar) {
        this.f34345h.f34313k.add(fVar);
        fVar.f34314l.add(this.f34345h);
    }

    @Override // u.m, u.d
    public void a(d dVar) {
        f fVar = this.f34345h;
        if (fVar.f34305c && !fVar.f34312j) {
            this.f34345h.d((int) ((((f) fVar.f34314l.get(0)).f34309g * ((t.g) this.f34339b).J0()) + 0.5f));
        }
    }

    @Override // u.m
    void d() {
        f fVar;
        m mVar;
        f fVar2;
        t.g gVar = (t.g) this.f34339b;
        int H0 = gVar.H0();
        int I0 = gVar.I0();
        gVar.J0();
        if (gVar.G0() == 1) {
            f fVar3 = this.f34345h;
            if (H0 != -1) {
                fVar3.f34314l.add(this.f34339b.N.f34149e.f34345h);
                this.f34339b.N.f34149e.f34345h.f34313k.add(this.f34345h);
                fVar2 = this.f34345h;
            } else if (I0 != -1) {
                fVar3.f34314l.add(this.f34339b.N.f34149e.f34346i);
                this.f34339b.N.f34149e.f34346i.f34313k.add(this.f34345h);
                fVar2 = this.f34345h;
                H0 = -I0;
            } else {
                fVar3.f34304b = true;
                fVar3.f34314l.add(this.f34339b.N.f34149e.f34346i);
                this.f34339b.N.f34149e.f34346i.f34313k.add(this.f34345h);
                q(this.f34339b.f34149e.f34345h);
                mVar = this.f34339b.f34149e;
            }
            fVar2.f34308f = H0;
            q(this.f34339b.f34149e.f34345h);
            mVar = this.f34339b.f34149e;
        } else {
            f fVar4 = this.f34345h;
            if (H0 != -1) {
                fVar4.f34314l.add(this.f34339b.N.f34151f.f34345h);
                this.f34339b.N.f34151f.f34345h.f34313k.add(this.f34345h);
                fVar = this.f34345h;
            } else if (I0 != -1) {
                fVar4.f34314l.add(this.f34339b.N.f34151f.f34346i);
                this.f34339b.N.f34151f.f34346i.f34313k.add(this.f34345h);
                fVar = this.f34345h;
                H0 = -I0;
            } else {
                fVar4.f34304b = true;
                fVar4.f34314l.add(this.f34339b.N.f34151f.f34346i);
                this.f34339b.N.f34151f.f34346i.f34313k.add(this.f34345h);
                q(this.f34339b.f34151f.f34345h);
                mVar = this.f34339b.f34151f;
            }
            fVar.f34308f = H0;
            q(this.f34339b.f34151f.f34345h);
            mVar = this.f34339b.f34151f;
        }
        q(mVar.f34346i);
    }

    @Override // u.m
    public void e() {
        if (((t.g) this.f34339b).G0() == 1) {
            this.f34339b.B0(this.f34345h.f34309g);
        } else {
            this.f34339b.C0(this.f34345h.f34309g);
        }
    }

    @Override // u.m
    void f() {
        this.f34345h.c();
    }

    @Override // u.m
    boolean m() {
        return false;
    }
}
