package F0;

import K.h;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import q2.C1560d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: Y, reason: collision with root package name */
    public static Handler f933Y;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C1560d f938X;

    /* renamed from: L, reason: collision with root package name */
    public volatile e f935L = e.PENDING;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f936M = new AtomicBoolean();

    /* renamed from: Q, reason: collision with root package name */
    public final AtomicBoolean f937Q = new AtomicBoolean();

    /* renamed from: H, reason: collision with root package name */
    public final c f934H = new c(this, new b(0, this));

    public a(C1560d c1560d) {
        this.f938X = c1560d;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (a.class) {
            try {
                if (f933Y == null) {
                    f933Y = new Handler(Looper.getMainLooper());
                }
                handler = f933Y;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new h(this, obj, 1, false));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f938X.b();
    }
}
