package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1413c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11906H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f11907L;

    public /* synthetic */ RunnableC1413c(ActionBarOverlayLayout actionBarOverlayLayout, int i6) {
        this.f11906H = i6;
        this.f11907L = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11906H) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f11907L;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f5625p0 = actionBarOverlayLayout.f5609M.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f5626q0);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f11907L;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f5625p0 = actionBarOverlayLayout2.f5609M.animate().translationY(-actionBarOverlayLayout2.f5609M.getHeight()).setListener(actionBarOverlayLayout2.f5626q0);
                return;
        }
    }
}
