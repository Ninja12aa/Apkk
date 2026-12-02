package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F implements ViewTreeObserver.OnDrawListener {

    /* renamed from: H, reason: collision with root package name */
    public final View f7891H;

    /* renamed from: L, reason: collision with root package name */
    public E f7892L;

    public F(View view, E e5) {
        this.f7891H = view;
        this.f7892L = e5;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        E e5 = this.f7892L;
        if (e5 == null) {
            return;
        }
        e5.run();
        this.f7892L = null;
        this.f7891H.post(new E(1, this));
    }
}
