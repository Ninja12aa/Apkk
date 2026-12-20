package E0;

import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f1492a;

    public V(View view) {
        this.f1492a = new WeakReference<>(view);
    }

    @NonNull
    public final void a(float f10) {
        View view = this.f1492a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = this.f1492a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    @NonNull
    public final void c(long j10) {
        View view = this.f1492a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    @NonNull
    public final void d(W w10) {
        View view = this.f1492a.get();
        if (view != null) {
            if (w10 != null) {
                view.animate().setListener(new U(this, w10, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    @NonNull
    public final void e(float f10) {
        View view = this.f1492a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
