package k0;

import android.os.Handler;
import android.os.Looper;
import androidx.work.RunnableScheduler;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements RunnableScheduler {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f13117a = androidx.core.os.f.a(Looper.getMainLooper());

    @Override // androidx.work.RunnableScheduler
    public void a(long j6, Runnable runnable) {
        this.f13117a.postDelayed(runnable, j6);
    }

    @Override // androidx.work.RunnableScheduler
    public void b(Runnable runnable) {
        this.f13117a.removeCallbacks(runnable);
    }
}
