package n0;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1462i implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: H, reason: collision with root package name */
    public final View f12084H;

    /* renamed from: L, reason: collision with root package name */
    public ViewTreeObserver f12085L;

    /* renamed from: M, reason: collision with root package name */
    public final Runnable f12086M;

    public ViewTreeObserverOnPreDrawListenerC1462i(View view, Runnable runnable) {
        this.f12084H = view;
        this.f12085L = view.getViewTreeObserver();
        this.f12086M = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            ViewTreeObserverOnPreDrawListenerC1462i viewTreeObserverOnPreDrawListenerC1462i = new ViewTreeObserverOnPreDrawListenerC1462i(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1462i);
            view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1462i);
            return;
        }
        throw new NullPointerException("view == null");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f12085L.isAlive();
        View view = this.f12084H;
        if (isAlive) {
            this.f12085L.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f12086M.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f12085L = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f12085L.isAlive();
        View view2 = this.f12084H;
        if (isAlive) {
            this.f12085L.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
