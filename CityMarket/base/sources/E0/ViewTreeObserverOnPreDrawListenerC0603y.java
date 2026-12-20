package E0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: E0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneShotPreDrawListener.java */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0603y implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f1614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f1615c;

    private ViewTreeObserverOnPreDrawListenerC0603y(View view, Runnable runnable) {
        this.f1613a = view;
        this.f1614b = view.getViewTreeObserver();
        this.f1615c = runnable;
    }

    @NonNull
    public static void a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0603y viewTreeObserverOnPreDrawListenerC0603y = new ViewTreeObserverOnPreDrawListenerC0603y(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0603y);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0603y);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.f1614b.isAlive()) {
            this.f1614b.removeOnPreDrawListener(this);
        } else {
            this.f1613a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f1613a.removeOnAttachStateChangeListener(this);
        this.f1615c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        this.f1614b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NonNull View view) {
        if (this.f1614b.isAlive()) {
            this.f1614b.removeOnPreDrawListener(this);
        } else {
            this.f1613a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f1613a.removeOnAttachStateChangeListener(this);
    }
}
