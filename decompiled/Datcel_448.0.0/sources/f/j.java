package f;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import l0.AbstractActivityC0918A;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes.dex */
public final class j implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: a, reason: collision with root package name */
    public final long f11855a = SystemClock.uptimeMillis() + PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;

    /* renamed from: b, reason: collision with root package name */
    public Runnable f11856b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11857c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11858d;

    public j(AbstractActivityC0918A abstractActivityC0918A) {
        this.f11858d = abstractActivityC0918A;
    }

    public final void a(View view) {
        if (this.f11857c) {
            return;
        }
        this.f11857c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.k.f(runnable, "runnable");
        this.f11856b = runnable;
        View decorView = this.f11858d.getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        if (!this.f11857c) {
            decorView.postOnAnimation(new com.google.android.material.timepicker.e(this, 3));
        } else if (kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z8;
        Runnable runnable = this.f11856b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f11855a) {
                this.f11857c = false;
                this.f11858d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f11856b = null;
        n nVar = (n) this.f11858d.f11877t.getValue();
        synchronized (nVar.f11888b) {
            z8 = nVar.f11889c;
        }
        if (z8) {
            this.f11857c = false;
            this.f11858d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11858d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
