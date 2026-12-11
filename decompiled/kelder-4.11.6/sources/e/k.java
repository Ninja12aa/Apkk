package e;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.M;

/* loaded from: classes.dex */
public final class k implements j, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final long f8478S = SystemClock.uptimeMillis() + 10000;

    /* renamed from: T, reason: collision with root package name */
    public Runnable f8479T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f8480U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ M f8481V;

    public k(M m6) {
        this.f8481V = m6;
    }

    public final void a(View view) {
        if (this.f8480U) {
            return;
        }
        this.f8480U = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.l.f(runnable, "runnable");
        this.f8479T = runnable;
        View decorView = this.f8481V.getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        if (!this.f8480U) {
            decorView.postOnAnimation(new com.facebook.appevents.b(5, this));
        } else if (kotlin.jvm.internal.l.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f8479T;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f8478S) {
                this.f8480U = false;
                this.f8481V.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f8479T = null;
        p fullyDrawnReporter = this.f8481V.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.f8490b) {
            z2 = fullyDrawnReporter.f8491c;
        }
        if (z2) {
            this.f8480U = false;
            this.f8481V.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8481V.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
