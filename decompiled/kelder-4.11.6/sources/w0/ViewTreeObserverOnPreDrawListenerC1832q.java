package w0;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: w0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1832q implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: S, reason: collision with root package name */
    public final View f12363S;

    /* renamed from: T, reason: collision with root package name */
    public ViewTreeObserver f12364T;

    /* renamed from: U, reason: collision with root package name */
    public final Runnable f12365U;

    public ViewTreeObserverOnPreDrawListenerC1832q(View view, Runnable runnable) {
        this.f12363S = view;
        this.f12364T = view.getViewTreeObserver();
        this.f12365U = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC1832q viewTreeObserverOnPreDrawListenerC1832q = new ViewTreeObserverOnPreDrawListenerC1832q(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1832q);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1832q);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f12364T.isAlive();
        View view = this.f12363S;
        if (isAlive) {
            this.f12364T.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f12365U.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f12364T = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f12364T.isAlive();
        View view2 = this.f12363S;
        if (isAlive) {
            this.f12364T.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
