package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import m.ViewOnTouchListenerC1562a;

/* loaded from: classes.dex */
public final class T implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11085S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ViewOnTouchListenerC1562a f11086T;

    public /* synthetic */ T(ViewOnTouchListenerC1562a viewOnTouchListenerC1562a, int i5) {
        this.f11085S = i5;
        this.f11086T = viewOnTouchListenerC1562a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11085S) {
            case 0:
                ViewParent parent = this.f11086T.f10740V.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ViewOnTouchListenerC1562a viewOnTouchListenerC1562a = this.f11086T;
                viewOnTouchListenerC1562a.a();
                View view = viewOnTouchListenerC1562a.f10740V;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC1562a.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    viewOnTouchListenerC1562a.f10743Y = true;
                    break;
                }
                break;
        }
    }
}
