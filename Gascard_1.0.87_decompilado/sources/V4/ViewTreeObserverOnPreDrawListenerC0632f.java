package V4;

import android.graphics.Point;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0632f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4709H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4710L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4711M;

    public ViewTreeObserverOnPreDrawListenerC0632f(io.sentry.android.replay.B b6, View view) {
        this.f4710L = b6;
        this.f4711M = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view;
        switch (this.f4709H) {
            case 0:
                C0634h c0634h = (C0634h) this.f4711M;
                if (c0634h.f4719h && c0634h.f4717f != null) {
                    ((u) this.f4710L).getViewTreeObserver().removeOnPreDrawListener(this);
                    c0634h.f4717f = null;
                }
                return c0634h.f4719h;
            default:
                View view2 = (View) this.f4711M;
                io.sentry.android.replay.B b6 = (io.sentry.android.replay.B) this.f4710L;
                Point point = b6.f9488a0;
                WeakReference weakReference = (WeakReference) AbstractC1729h.s(b6.f9487Z);
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                if (!G5.i.a(view2, view)) {
                    O3.u.h(view2, this);
                    return true;
                }
                G5.i.f("<this>", view2);
                if (view2.getWidth() > 0 && view2.getHeight() > 0) {
                    O3.u.h(view2, this);
                    if (view2.getWidth() != point.x || view2.getHeight() != point.y) {
                        point.set(view2.getWidth(), view2.getHeight());
                        b6.f9483M.onWindowSizeChanged(view2.getWidth(), view2.getHeight());
                        return true;
                    }
                    return true;
                }
                return true;
        }
    }

    public ViewTreeObserverOnPreDrawListenerC0632f(C0634h c0634h, u uVar) {
        this.f4711M = c0634h;
        this.f4710L = uVar;
    }
}
