package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1591b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11107S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f11108T;

    public /* synthetic */ RunnableC1591b(ActionBarOverlayLayout actionBarOverlayLayout, int i5) {
        this.f11107S = i5;
        this.f11108T = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11107S) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f11108T;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f5396o0 = actionBarOverlayLayout.f5380U.animate().translationY(0.0f).setListener(actionBarOverlayLayout.p0);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f11108T;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f5396o0 = actionBarOverlayLayout2.f5380U.animate().translationY(-actionBarOverlayLayout2.f5380U.getHeight()).setListener(actionBarOverlayLayout2.p0);
                break;
        }
    }
}
