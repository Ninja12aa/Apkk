package a1;

import android.os.Handler;
import android.os.Looper;
import androidx.work.s;

/* loaded from: classes.dex */
public class a implements s {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f350a = androidx.core.os.h.a(Looper.getMainLooper());

    @Override // androidx.work.s
    public void a(long j10, Runnable runnable) {
        this.f350a.postDelayed(runnable, j10);
    }

    @Override // androidx.work.s
    public void b(Runnable runnable) {
        this.f350a.removeCallbacks(runnable);
    }
}
