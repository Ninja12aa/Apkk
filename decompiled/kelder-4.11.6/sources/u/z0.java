package u;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final /* synthetic */ class z0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12195S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ n2.g f12196T;

    public /* synthetic */ z0(n2.g gVar, int i5) {
        this.f12195S = i5;
        this.f12196T = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12195S) {
            case 0:
                n2.g this$0 = this.f12196T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                int decrementAndGet = ((AtomicInteger) this$0.f11325U).decrementAndGet();
                if (decrementAndGet >= 0) {
                    B5.a.b("VideoUsageControl", "decrementUsage: mVideoUsage = " + decrementAndGet);
                    break;
                } else {
                    B5.a.h("VideoUsageControl", "decrementUsage: mVideoUsage = " + decrementAndGet + ", which is less than 0!");
                    break;
                }
            default:
                n2.g this$02 = this.f12196T;
                kotlin.jvm.internal.l.f(this$02, "this$0");
                B5.a.b("VideoUsageControl", "incrementUsage: mVideoUsage = " + ((AtomicInteger) this$02.f11325U).incrementAndGet());
                break;
        }
    }
}
