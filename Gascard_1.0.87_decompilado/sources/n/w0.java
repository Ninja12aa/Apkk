package n;

import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import io.sentry.C1174q;
import java.io.IOException;
import java.lang.reflect.Field;
import q0.C1556a;
import t2.InterfaceC1708d;
import u2.BinderC1794D;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12025H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f12026L;

    public /* synthetic */ w0(int i6, Object obj) {
        this.f12025H = i6;
        this.f12026L = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1427j c1427j;
        int i6 = this.f12025H;
        Object obj = this.f12026L;
        switch (i6) {
            case 0:
                ActionMenuView actionMenuView = ((Toolbar) obj).f5706H;
                if (actionMenuView != null && (c1427j = actionMenuView.f5633o0) != null) {
                    c1427j.i();
                    return;
                }
                return;
            case 1:
                q0.d dVar = (q0.d) obj;
                Q q6 = dVar.f12388M;
                C1556a c1556a = dVar.f12386H;
                if (dVar.h0) {
                    if (dVar.f12398f0) {
                        dVar.f12398f0 = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c1556a.f12380e = currentAnimationTimeMillis;
                        c1556a.f12382g = -1L;
                        c1556a.f12381f = currentAnimationTimeMillis;
                        c1556a.f12383h = 0.5f;
                    }
                    if ((c1556a.f12382g > 0 && AnimationUtils.currentAnimationTimeMillis() > c1556a.f12382g + c1556a.f12384i) || !dVar.e()) {
                        dVar.h0 = false;
                        return;
                    }
                    if (dVar.f12399g0) {
                        dVar.f12399g0 = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        q6.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (c1556a.f12381f != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a6 = c1556a.a(currentAnimationTimeMillis2);
                        long j = currentAnimationTimeMillis2 - c1556a.f12381f;
                        c1556a.f12381f = currentAnimationTimeMillis2;
                        dVar.f12401j0.scrollListBy((int) (((float) j) * ((a6 * 4.0f) + ((-4.0f) * a6 * a6)) * c1556a.f12379d));
                        Field field = n0.z.f12105a;
                        q6.postOnAnimation(this);
                        return;
                    }
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                return;
            case 2:
                if (((b3.j) obj).c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 3:
                ((u2.t) obj).g();
                return;
            case 4:
                InterfaceC1708d interfaceC1708d = ((u2.t) ((C1174q) obj).f10241H).f13556f;
                interfaceC1708d.e(interfaceC1708d.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            default:
                ((BinderC1794D) obj).f13492l.b(new s2.b(4, null, null));
                return;
        }
    }
}
