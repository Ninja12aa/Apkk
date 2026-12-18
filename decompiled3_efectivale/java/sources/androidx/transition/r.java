package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class r implements ViewGroupOverlayImpl {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f4656a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(ViewGroup viewGroup) {
        this.f4656a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void a(Drawable drawable) {
        this.f4656a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void b(Drawable drawable) {
        this.f4656a.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public void c(View view) {
        this.f4656a.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public void d(View view) {
        this.f4656a.remove(view);
    }
}
