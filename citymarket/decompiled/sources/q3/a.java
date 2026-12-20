package q3;

import e3.h;
import e3.q;
import e3.t0;
import g3.q;
import java.util.List;
import r3.f;

/* loaded from: classes.dex */
public class a extends q implements c {

    /* renamed from: h, reason: collision with root package name */
    private final t0 f32906h;

    public a(t0 t0Var) {
        super(null);
        this.f32906h = t0Var;
    }

    @Override // e3.q, e3.g0
    public boolean W() {
        return false;
    }

    @Override // q3.c
    public boolean d() {
        return false;
    }

    @Override // q3.c
    public List getItems() {
        return this.f32906h.e();
    }

    @Override // e3.q, e3.g0
    public int getLength() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public String getName() {
        return this.f32906h.getName();
    }

    @Override // e3.q, e3.g0
    public String getType() {
        return "gx_buscomp";
    }

    @Override // q3.c
    public h h(String str) {
        return this.f32906h.a(str);
    }

    @Override // q3.c
    public t0 i() {
        return this.f32906h;
    }

    @Override // e3.q, e3.g0
    public int l() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public Object v0(boolean z10) {
        if (z10) {
            f fVar = new f(i());
            fVar.H(q.a.BC);
            return fVar;
        }
        r3.b f10 = r3.d.f(i());
        f10.initialize();
        return f10;
    }
}
