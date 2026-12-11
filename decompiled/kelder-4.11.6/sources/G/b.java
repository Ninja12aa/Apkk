package G;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b implements Executor {

    /* renamed from: T, reason: collision with root package name */
    public static volatile b f1664T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ b f1665U = new b(1);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1666S;

    public /* synthetic */ b(int i5) {
        this.f1666S = i5;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1666S) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
