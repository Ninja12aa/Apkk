package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
