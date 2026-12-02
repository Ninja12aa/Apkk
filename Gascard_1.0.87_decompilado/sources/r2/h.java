package r2;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Executor {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ h f12507L = new h(0);

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ h f12508M = new h(1);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12509H;

    public /* synthetic */ h(int i6) {
        this.f12509H = i6;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f12509H) {
            case 0:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
