package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: b, reason: collision with root package name */
    private final View f3047b;

    /* renamed from: e, reason: collision with root package name */
    private ViewTreeObserver f3048e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f3049f;

    private n(View view, Runnable runnable) {
        this.f3047b = view;
        this.f3048e = view.getViewTreeObserver();
        this.f3049f = runnable;
    }

    public static n a(View view, Runnable runnable) {
        if (view != null) {
            if (runnable != null) {
                n nVar = new n(view, runnable);
                view.getViewTreeObserver().addOnPreDrawListener(nVar);
                view.addOnAttachStateChangeListener(nVar);
                return nVar;
            }
            throw new NullPointerException("runnable == null");
        }
        throw new NullPointerException("view == null");
    }

    public void b() {
        if (this.f3048e.isAlive()) {
            this.f3048e.removeOnPreDrawListener(this);
        } else {
            this.f3047b.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3047b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f3049f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3048e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
