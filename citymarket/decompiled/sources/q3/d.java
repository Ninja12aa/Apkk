package q3;

import e3.h;
import e3.j0;
import e3.q;
import e3.s0;
import e3.t0;
import java.util.List;
import r3.f;

/* loaded from: classes.dex */
public class d extends q implements c {

    /* renamed from: h, reason: collision with root package name */
    private final s0 f32909h;

    /* renamed from: i, reason: collision with root package name */
    private final j0 f32910i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f32911j;

    public d(s0 s0Var) {
        this(s0Var, s0Var.i().f27214c, false);
    }

    @Override // e3.q, e3.g0
    public boolean W() {
        return false;
    }

    @Override // q3.c
    public boolean d() {
        return this.f32911j;
    }

    @Override // q3.c
    public List getItems() {
        return this.f32910i.l1();
    }

    @Override // e3.q, e3.g0
    public int getLength() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public String getName() {
        return this.f32909h.getName() + "." + this.f32910i.m1();
    }

    @Override // e3.q, e3.g0
    public String getType() {
        return "gx_sdt";
    }

    @Override // q3.c
    public h h(String str) {
        return this.f32910i.k1(str);
    }

    @Override // q3.c
    public t0 i() {
        return this.f32909h.i();
    }

    @Override // e3.q, e3.g0
    public int l() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public Object v0(boolean z10) {
        if (z10) {
            return new f();
        }
        r3.b g10 = r3.d.g(i(), this.f32910i);
        g10.initialize();
        return g10;
    }

    public d(s0 s0Var, j0 j0Var, boolean z10) {
        super(null);
        this.f32909h = s0Var;
        this.f32910i = j0Var;
        this.f32911j = z10;
    }
}
