package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes.dex */
class z implements a0 {

    /* renamed from: a, reason: collision with root package name */
    private final ViewOverlay f4792a;

    z(View view) {
        this.f4792a = view.getOverlay();
    }

    @Override // androidx.transition.a0
    public void add(Drawable drawable) {
        this.f4792a.add(drawable);
    }

    @Override // androidx.transition.a0
    public void remove(Drawable drawable) {
        this.f4792a.remove(drawable);
    }
}
