package x5;

import kotlin.coroutines.CoroutineContext;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r0 extends r {

    /* renamed from: f, reason: collision with root package name */
    public static final r0 f15497f = new r0();

    private r0() {
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        android.support.v4.media.session.a.a(coroutineContext.m(u0.f15500e));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // x5.r
    public boolean t0(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // x5.r
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
