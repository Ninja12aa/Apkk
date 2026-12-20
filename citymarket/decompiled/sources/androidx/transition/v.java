package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
class v implements w {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f4790a;

    v(ViewGroup viewGroup) {
        this.f4790a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.a0
    public void add(Drawable drawable) {
        this.f4790a.add(drawable);
    }

    @Override // androidx.transition.a0
    public void remove(Drawable drawable) {
        this.f4790a.remove(drawable);
    }

    @Override // androidx.transition.w
    public void add(View view) {
        this.f4790a.add(view);
    }

    @Override // androidx.transition.w
    public void remove(View view) {
        this.f4790a.remove(view);
    }
}
