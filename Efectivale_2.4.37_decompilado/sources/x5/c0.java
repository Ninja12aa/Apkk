package x5;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c0 extends r {

    /* renamed from: f, reason: collision with root package name */
    private long f15478f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f15479g;

    /* renamed from: h, reason: collision with root package name */
    private kotlinx.coroutines.internal.a f15480h;

    public static /* synthetic */ void A0(c0 c0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 1) != 0) {
                z6 = false;
            }
            c0Var.z0(z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    private final long w0(boolean z6) {
        if (z6) {
            return 4294967296L;
        }
        return 1L;
    }

    public final boolean B0() {
        if (this.f15478f >= w0(true)) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        kotlinx.coroutines.internal.a aVar = this.f15480h;
        if (aVar != null) {
            return aVar.c();
        }
        return true;
    }

    public final boolean D0() {
        z zVar;
        kotlinx.coroutines.internal.a aVar = this.f15480h;
        if (aVar == null || (zVar = (z) aVar.d()) == null) {
            return false;
        }
        zVar.run();
        return true;
    }

    public abstract void shutdown();

    public final void v0(boolean z6) {
        long w02 = this.f15478f - w0(z6);
        this.f15478f = w02;
        if (w02 <= 0 && this.f15479g) {
            shutdown();
        }
    }

    public final void x0(z zVar) {
        kotlinx.coroutines.internal.a aVar = this.f15480h;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a();
            this.f15480h = aVar;
        }
        aVar.a(zVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long y0() {
        kotlinx.coroutines.internal.a aVar = this.f15480h;
        if (aVar == null || aVar.c()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final void z0(boolean z6) {
        this.f15478f += w0(z6);
        if (!z6) {
            this.f15479g = true;
        }
    }
}
