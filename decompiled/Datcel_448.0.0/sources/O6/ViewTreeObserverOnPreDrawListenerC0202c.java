package O6;

import android.view.ViewTreeObserver;

/* renamed from: O6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0202c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f5073a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0203d f5074b;

    public ViewTreeObserverOnPreDrawListenerC0202c(C0203d c0203d, v vVar) {
        this.f5074b = c0203d;
        this.f5073a = vVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C0203d c0203d = this.f5074b;
        if (c0203d.f5082h && c0203d.f5080f != null) {
            this.f5073a.getViewTreeObserver().removeOnPreDrawListener(this);
            c0203d.f5080f = null;
        }
        return c0203d.f5082h;
    }
}
