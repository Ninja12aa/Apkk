package b2;

import android.os.Handler;
import android.os.Looper;
import h2.e;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements Executor {

    /* renamed from: b, reason: collision with root package name */
    private final Handler f5378b;

    public a(Looper looper) {
        this.f5378b = new e(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f5378b.post(runnable);
    }
}
