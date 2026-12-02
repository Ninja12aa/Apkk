package b2;

import android.os.Handler;
import android.os.Looper;
import h2.e;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
