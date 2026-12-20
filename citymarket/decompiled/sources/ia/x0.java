package ia;

/* loaded from: classes3.dex */
public abstract class x0 extends d0 {

    /* renamed from: c, reason: collision with root package name */
    private long f29453c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29454d;

    /* renamed from: e, reason: collision with root package name */
    private kotlinx.coroutines.internal.a f29455e;

    private final long C(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void b0(x0 x0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        x0Var.a0(z10);
    }

    public static /* synthetic */ void w(x0 x0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        x0Var.v(z10);
    }

    public final void J(r0 r0Var) {
        kotlinx.coroutines.internal.a aVar = this.f29455e;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a();
            this.f29455e = aVar;
        }
        aVar.a(r0Var);
    }

    protected long Y() {
        kotlinx.coroutines.internal.a aVar = this.f29455e;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public final void a0(boolean z10) {
        this.f29453c += C(z10);
        if (z10) {
            return;
        }
        this.f29454d = true;
    }

    public final boolean d0() {
        return this.f29453c >= C(true);
    }

    public final boolean l0() {
        kotlinx.coroutines.internal.a aVar = this.f29455e;
        if (aVar != null) {
            return aVar.c();
        }
        return true;
    }

    public abstract long r0();

    public abstract void shutdown();

    public final boolean u0() {
        r0 r0Var;
        kotlinx.coroutines.internal.a aVar = this.f29455e;
        if (aVar == null || (r0Var = (r0) aVar.d()) == null) {
            return false;
        }
        r0Var.run();
        return true;
    }

    public final void v(boolean z10) {
        long C = this.f29453c - C(z10);
        this.f29453c = C;
        if (C <= 0 && this.f29454d) {
            shutdown();
        }
    }

    public boolean v0() {
        return false;
    }
}
