package q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: q.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1140u0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC1142v0 f15380b;

    public /* synthetic */ RunnableC1140u0(AbstractViewOnTouchListenerC1142v0 abstractViewOnTouchListenerC1142v0, int i9) {
        this.f15379a = i9;
        this.f15380b = abstractViewOnTouchListenerC1142v0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15379a) {
            case 0:
                ViewParent parent = this.f15380b.f15390d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC1142v0 abstractViewOnTouchListenerC1142v0 = this.f15380b;
                abstractViewOnTouchListenerC1142v0.a();
                View view = abstractViewOnTouchListenerC1142v0.f15390d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC1142v0.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC1142v0.f15393t = true;
                    break;
                }
                break;
        }
    }
}
