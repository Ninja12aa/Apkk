package L1;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4284a;

    private final void a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4284a) {
            case 0:
                runnable.run();
                break;
        }
    }
}
