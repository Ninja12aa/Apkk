package ia;

import com.fasterxml.jackson.core.JsonFactory;

/* loaded from: classes3.dex */
public abstract class a extends q1 implements r9.d, h0 {

    /* renamed from: b, reason: collision with root package name */
    private final r9.g f29370b;

    public a(r9.g gVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            b0((k1) gVar.c(k1.U2));
        }
        this.f29370b = gVar.h(this);
    }

    @Override // ia.q1
    protected String C() {
        return l0.a(this) + " was cancelled";
    }

    protected void D0(Object obj) {
        u(obj);
    }

    protected void E0(Throwable th, boolean z10) {
    }

    protected void F0(Object obj) {
    }

    public final void G0(j0 j0Var, Object obj, z9.p pVar) {
        j0Var.b(pVar, obj, this);
    }

    @Override // ia.q1
    public final void a0(Throwable th) {
        g0.a(this.f29370b, th);
    }

    @Override // r9.d
    public final r9.g getContext() {
        return this.f29370b;
    }

    @Override // r9.d
    public final void i(Object obj) {
        Object g02 = g0(b0.d(obj, null, 1, null));
        if (g02 == r1.f29432b) {
            return;
        }
        D0(g02);
    }

    @Override // ia.q1
    public String i0() {
        String b10 = c0.b(this.f29370b);
        if (b10 == null) {
            return super.i0();
        }
        return JsonFactory.DEFAULT_QUOTE_CHAR + b10 + "\":" + super.i0();
    }

    @Override // ia.q1, ia.k1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // ia.h0
    public r9.g l() {
        return this.f29370b;
    }

    @Override // ia.q1
    protected final void n0(Object obj) {
        if (!(obj instanceof x)) {
            F0(obj);
        } else {
            x xVar = (x) obj;
            E0(xVar.f29452a, xVar.a());
        }
    }
}
