package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class t implements ViewOverlayImpl {

    /* renamed from: a, reason: collision with root package name */
    private final ViewOverlay f4658a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(View view) {
        this.f4658a = view.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void a(Drawable drawable) {
        this.f4658a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void b(Drawable drawable) {
        this.f4658a.remove(drawable);
    }
}
