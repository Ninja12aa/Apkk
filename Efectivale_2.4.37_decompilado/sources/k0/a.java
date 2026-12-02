package k0;

import android.os.Handler;
import android.os.Looper;
import androidx.work.RunnableScheduler;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements RunnableScheduler {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f13120a = androidx.core.os.f.a(Looper.getMainLooper());

    @Override // androidx.work.RunnableScheduler
    public void a(long j6, Runnable runnable) {
        this.f13120a.postDelayed(runnable, j6);
    }

    @Override // androidx.work.RunnableScheduler
    public void b(Runnable runnable) {
        this.f13120a.removeCallbacks(runnable);
    }
}
