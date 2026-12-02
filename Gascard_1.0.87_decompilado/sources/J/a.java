package J;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Executor {

    /* renamed from: L, reason: collision with root package name */
    public static volatile a f1505L;

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ a f1506M = new a(1);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1507H;

    public /* synthetic */ a(int i6) {
        this.f1507H = i6;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1507H) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
