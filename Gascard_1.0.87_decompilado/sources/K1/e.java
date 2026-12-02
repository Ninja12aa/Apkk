package K1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: Q, reason: collision with root package name */
    public static final HashMap f1642Q = new HashMap();

    /* renamed from: H, reason: collision with root package name */
    public final WeakReference f1643H;

    /* renamed from: L, reason: collision with root package name */
    public final Handler f1644L = new Handler(Looper.getMainLooper());

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f1645M = new AtomicBoolean(false);

    public e(Activity activity) {
        this.f1643H = new WeakReference(activity);
    }

    public final void a() {
        if (R1.a.b(this)) {
            return;
        }
        try {
            A.d dVar = new A.d(12, this);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                dVar.run();
            } else {
                this.f1644L.post(dVar);
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (R1.a.b(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
