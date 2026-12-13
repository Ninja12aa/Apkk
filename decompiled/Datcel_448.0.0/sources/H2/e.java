package H2;

import A6.m;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f2832d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f2833a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2834b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f2835c = new AtomicBoolean(false);

    public e(Activity activity) {
        this.f2833a = new WeakReference(activity);
    }

    public final void a() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            m mVar = new m(this, 9);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                mVar.run();
            } else {
                this.f2834b.post(mVar);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
