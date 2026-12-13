package q;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: q.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1104c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f15259b;

    public /* synthetic */ RunnableC1104c(ActionBarOverlayLayout actionBarOverlayLayout, int i9) {
        this.f15258a = i9;
        this.f15259b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15258a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f15259b;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f8622J = actionBarOverlayLayout.f8631d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f8623K);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f15259b;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f8622J = actionBarOverlayLayout2.f8631d.animate().translationY(-actionBarOverlayLayout2.f8631d.getHeight()).setListener(actionBarOverlayLayout2.f8623K);
                break;
        }
    }
}
