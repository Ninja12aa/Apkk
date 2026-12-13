package U;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f6634a;

    public P(View view) {
        this.f6634a = new WeakReference(view);
    }

    public final void a(float f9) {
        View view = (View) this.f6634a.get();
        if (view != null) {
            view.animate().alpha(f9);
        }
    }

    public final void b() {
        View view = (View) this.f6634a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j9) {
        View view = (View) this.f6634a.get();
        if (view != null) {
            view.animate().setDuration(j9);
        }
    }

    public final void d(Q q4) {
        View view = (View) this.f6634a.get();
        if (view != null) {
            if (q4 != null) {
                view.animate().setListener(new R3.a(q4, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f9) {
        View view = (View) this.f6634a.get();
        if (view != null) {
            view.animate().translationY(f9);
        }
    }
}
