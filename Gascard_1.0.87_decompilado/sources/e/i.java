package e;

import B0.H;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.G;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: H, reason: collision with root package name */
    public final long f7200H = SystemClock.uptimeMillis() + ModuleDescriptor.MODULE_VERSION;

    /* renamed from: L, reason: collision with root package name */
    public Runnable f7201L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f7202M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ H f7203Q;

    public i(H h6) {
        this.f7203Q = h6;
    }

    public final void a(View view) {
        if (!this.f7202M) {
            this.f7202M = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        G5.i.f("runnable", runnable);
        this.f7201L = runnable;
        View decorView = this.f7203Q.getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        if (this.f7202M) {
            if (G5.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
                return;
            } else {
                decorView.postInvalidate();
                return;
            }
        }
        decorView.postOnAnimation(new G(2, this));
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f7201L;
        if (runnable != null) {
            runnable.run();
            this.f7201L = null;
            n nVar = (n) this.f7203Q.f7220Z.getValue();
            synchronized (nVar.f7234b) {
                z3 = nVar.f7235c;
            }
            if (z3) {
                this.f7202M = false;
                this.f7203Q.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        if (SystemClock.uptimeMillis() > this.f7200H) {
            this.f7202M = false;
            this.f7203Q.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7203Q.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
