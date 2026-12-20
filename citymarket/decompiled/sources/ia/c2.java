package ia;

/* loaded from: classes3.dex */
public final class c2 extends d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final c2 f29381c = new c2();

    private c2() {
    }

    @Override // ia.d0
    public void g(r9.g gVar, Runnable runnable) {
        android.support.v4.media.session.b.a(gVar.c(f2.f29393b));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // ia.d0
    public boolean i(r9.g gVar) {
        return false;
    }

    @Override // ia.d0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
