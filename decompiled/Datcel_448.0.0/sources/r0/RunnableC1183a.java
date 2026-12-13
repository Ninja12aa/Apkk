package r0;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.storage.v;
import java.util.concurrent.atomic.AtomicBoolean;
import s3.d;

/* renamed from: r0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1183a implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static Handler f15656f;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f15661e;

    /* renamed from: b, reason: collision with root package name */
    public volatile int f15658b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f15659c = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f15660d = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    public final C1184b f15657a = new C1184b(this, new v(this, 2));

    public RunnableC1183a(d dVar) {
        this.f15661e = dVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (RunnableC1183a.class) {
            try {
                if (f15656f == null) {
                    f15656f = new Handler(Looper.getMainLooper());
                }
                handler = f15656f;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new RunnableC1185c(this, obj, 0));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15661e.b();
    }
}
