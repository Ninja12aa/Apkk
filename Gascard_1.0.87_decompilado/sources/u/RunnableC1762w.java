package u;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1762w implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13404H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ e3.m f13405L;

    public /* synthetic */ RunnableC1762w(e3.m mVar, int i6) {
        this.f13404H = i6;
        this.f13405L = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13404H) {
            case 0:
                e3.m mVar = this.f13405L;
                if (((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).f13093X != EnumC1763x.OPENING) {
                    ((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).u("Camera skip reopen at state: " + ((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).f13093X, null);
                    return;
                }
                ((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).u("Camera onError timeout, reopen it.", null);
                ((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).E(EnumC1763x.REOPENING);
                ((C1737A) ((io.sentry.util.q) mVar.f7336L).f10418M).f13097b0.b();
                return;
            default:
                e3.m mVar2 = this.f13405L;
                if (!((AtomicBoolean) mVar2.f7338Q).getAndSet(true)) {
                    ((C1737A) ((io.sentry.util.q) mVar2.f7336L).f10418M).f13091M.execute(new RunnableC1762w(mVar2, 0));
                    return;
                }
                return;
        }
    }
}
