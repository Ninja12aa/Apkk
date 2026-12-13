package v6;

import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1396b f17159b;

    public /* synthetic */ e(C1396b c1396b, int i9) {
        this.f17158a = i9;
        this.f17159b = c1396b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1396b c1396b = this.f17159b;
        switch (this.f17158a) {
            case 0:
                ((g) c1396b.f17142c).f17168t.t();
                break;
            default:
                AbstractC1422b.b("g", 5, "onDisconnect...");
                ((g) c1396b.f17142c).f17168t.t();
                break;
        }
    }
}
