package U;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: U.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0291p implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f6707a;

    /* renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f6708b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f6709c;

    public ViewTreeObserverOnPreDrawListenerC0291p(View view, Runnable runnable) {
        this.f6707a = view;
        this.f6708b = view.getViewTreeObserver();
        this.f6709c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0291p viewTreeObserverOnPreDrawListenerC0291p = new ViewTreeObserverOnPreDrawListenerC0291p(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0291p);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0291p);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f6708b.isAlive();
        View view = this.f6707a;
        if (isAlive) {
            this.f6708b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f6709c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f6708b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f6708b.isAlive();
        View view2 = this.f6707a;
        if (isAlive) {
            this.f6708b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
