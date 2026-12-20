package d5;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import i2.t;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f26182a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f26183b;

    /* renamed from: c, reason: collision with root package name */
    private PointF f26184c;

    /* renamed from: d, reason: collision with root package name */
    private final b f26185d;

    /* renamed from: e, reason: collision with root package name */
    private final c f26186e;

    private final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View g10 = k.this.g();
            if (g10 == null) {
                return;
            }
            if (k.this.f26184c != null) {
                g10.drawableHotspotChanged(k.this.f26184c.x, k.this.f26184c.y);
            }
            k.this.f26183b = false;
            k.this.f26184c = null;
            g10.setPressed(true);
        }
    }

    private final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View g10 = k.this.g();
            if (g10 == null) {
                return;
            }
            g10.setPressed(false);
        }
    }

    private k(View view) {
        this.f26182a = new WeakReference(view);
        this.f26185d = new b();
        this.f26186e = new c();
    }

    private void e() {
        View g10 = g();
        if (g10 == null) {
            return;
        }
        this.f26183b = false;
        g10.removeCallbacks(this.f26185d);
    }

    public static k f(View view) {
        int i10 = t.f29117r0;
        k kVar = (k) view.getTag(i10);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(view);
        view.setTag(i10, kVar2);
        return kVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View g() {
        return (View) this.f26182a.get();
    }

    public void h(MotionEvent motionEvent) {
        View g10 = g();
        if (g10 == null) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            this.f26183b = true;
            this.f26184c = new PointF(motionEvent.getX(), motionEvent.getY());
            g10.postDelayed(this.f26185d, ViewConfiguration.getTapTimeout());
        } else {
            if (motionEvent.getAction() != 1) {
                if (motionEvent.getAction() == 3) {
                    e();
                    g10.setPressed(false);
                    return;
                }
                return;
            }
            if (this.f26183b) {
                g10.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
                g10.setPressed(true);
                g10.postDelayed(this.f26186e, ViewConfiguration.getPressedStateDuration());
            } else if (!g10.post(this.f26186e)) {
                this.f26186e.run();
            }
            e();
        }
    }
}
