package Q7;

/* loaded from: classes.dex */
public abstract class X extends A {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f5544f = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f5545c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5546d;

    /* renamed from: e, reason: collision with root package name */
    public y7.e f5547e;

    public final void e(boolean z8) {
        long j9 = this.f5545c - (z8 ? 4294967296L : 1L);
        this.f5545c = j9;
        if (j9 <= 0 && this.f5546d) {
            shutdown();
        }
    }

    public abstract Thread f();

    public final void g(boolean z8) {
        this.f5545c = (z8 ? 4294967296L : 1L) + this.f5545c;
        if (z8) {
            return;
        }
        this.f5546d = true;
    }

    public abstract long h();

    public final boolean i() {
        y7.e eVar = this.f5547e;
        if (eVar == null) {
            return false;
        }
        L l = (L) (eVar.isEmpty() ? null : eVar.removeFirst());
        if (l == null) {
            return false;
        }
        l.run();
        return true;
    }

    public void j(long j9, U u6) {
        F.f5521w.n(j9, u6);
    }

    public abstract void shutdown();
}
