package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import m.ViewOnTouchListenerC1391a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11883H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ ViewOnTouchListenerC1391a f11884L;

    public /* synthetic */ T(ViewOnTouchListenerC1391a viewOnTouchListenerC1391a, int i6) {
        this.f11883H = i6;
        this.f11884L = viewOnTouchListenerC1391a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11883H) {
            case 0:
                ViewParent parent = this.f11884L.f11580Q.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ViewOnTouchListenerC1391a viewOnTouchListenerC1391a = this.f11884L;
                viewOnTouchListenerC1391a.a();
                View view = viewOnTouchListenerC1391a.f11580Q;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC1391a.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    viewOnTouchListenerC1391a.f11583Z = true;
                    return;
                }
                return;
        }
    }
}
