package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class z implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f12863a;

    /* renamed from: b, reason: collision with root package name */
    public y f12864b;

    public z(View view, y yVar) {
        this.f12863a = view;
        this.f12864b = yVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        y yVar = this.f12864b;
        if (yVar == null) {
            return;
        }
        yVar.run();
        this.f12864b = null;
        this.f12863a.post(new y(this, 1));
    }
}
