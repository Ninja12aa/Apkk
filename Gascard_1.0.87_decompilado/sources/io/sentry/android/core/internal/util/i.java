package io.sentry.android.core.internal.util;

import B0.d0;
import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import io.sentry.android.core.Q;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener {

    /* renamed from: H, reason: collision with root package name */
    public final Handler f9276H = new Handler(Looper.getMainLooper());

    /* renamed from: L, reason: collision with root package name */
    public final AtomicReference f9277L;

    /* renamed from: M, reason: collision with root package name */
    public final Runnable f9278M;

    public i(View view, Runnable runnable) {
        this.f9277L = new AtomicReference(view);
        this.f9278M = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, Runnable runnable, Q q6) {
        Window.Callback callback;
        Window window = activity.getWindow();
        if (window != null) {
            View peekDecorView = window.peekDecorView();
            if (peekDecorView != null) {
                b(peekDecorView, runnable, q6);
                return;
            }
            Window.Callback callback2 = window.getCallback();
            if (callback2 != null) {
                callback = callback2;
            } else {
                callback = new Object();
            }
            window.setCallback(new io.sentry.android.core.performance.h(callback, new E1.i(window, callback2, runnable, q6)));
        }
    }

    public static void b(View view, Runnable runnable, Q q6) {
        i iVar = new i(view, runnable);
        q6.getClass();
        if (Build.VERSION.SDK_INT < 26 && (!view.getViewTreeObserver().isAlive() || !view.isAttachedToWindow())) {
            view.addOnAttachStateChangeListener(new d0(1, iVar));
        } else {
            view.getViewTreeObserver().addOnDrawListener(iVar);
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        View view = (View) this.f9277L.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new h(this, view));
        this.f9276H.postAtFrontOfQueue(this.f9278M);
    }
}
