package x1;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import y1.C1921c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* renamed from: H, reason: collision with root package name */
    public final C1921c f14031H;

    /* renamed from: L, reason: collision with root package name */
    public final WeakReference f14032L;

    /* renamed from: M, reason: collision with root package name */
    public final WeakReference f14033M;

    /* renamed from: Q, reason: collision with root package name */
    public final View.OnTouchListener f14034Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f14035X = true;

    public h(C1921c c1921c, View view, View view2) {
        this.f14031H = c1921c;
        this.f14032L = new WeakReference(view2);
        this.f14033M = new WeakReference(view);
        this.f14034Q = y1.h.f(view2);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        G5.i.f("view", view);
        G5.i.f("motionEvent", motionEvent);
        View view2 = (View) this.f14033M.get();
        View view3 = (View) this.f14032L.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            c.c(this.f14031H, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.f14034Q;
        if (onTouchListener != null && onTouchListener.onTouch(view, motionEvent)) {
            return true;
        }
        return false;
    }
}
