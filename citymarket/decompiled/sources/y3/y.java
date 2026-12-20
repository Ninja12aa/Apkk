package y3;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class y implements u3.f {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36407a;

    /* renamed from: b, reason: collision with root package name */
    private final Thread f36408b = Looper.getMainLooper().getThread();

    /* renamed from: c, reason: collision with root package name */
    private final Handler f36409c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private final x3.y f36410d = new x3.y(Build.VERSION.RELEASE);

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f36411a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ x3.s f36412b;

        a(b bVar, x3.s sVar) {
            this.f36411a = bVar;
            this.f36412b = sVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f36411a.f36414a = this.f36412b.run();
            synchronized (this) {
                notify();
            }
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        Object f36414a;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public y(Context context) {
        this.f36407a = context;
    }

    @Override // u3.f
    public int a() {
        return this.f36407a.getResources().getConfiguration().screenHeightDp;
    }

    @Override // u3.f
    public int b() {
        return 1;
    }

    @Override // u3.f
    public void c(Runnable runnable, long j10) {
        Handler handler = this.f36409c;
        if (handler != null) {
            handler.postDelayed(runnable, j10);
        }
    }

    @Override // u3.f
    public Object d(x3.s sVar) {
        if (l()) {
            return sVar.run();
        }
        b bVar = new b(null);
        a aVar = new a(bVar, sVar);
        synchronized (aVar) {
            this.f36409c.post(aVar);
            try {
                aVar.wait();
            } catch (InterruptedException e10) {
                u3.g0.f34465j.w(e10);
                return null;
            }
        }
        return bVar.f36414a;
    }

    @Override // u3.f
    public f3.h e() {
        int i10 = this.f36407a.getResources().getConfiguration().orientation;
        return i10 != 1 ? i10 != 2 ? f3.h.UNDEFINED : f3.h.LANDSCAPE : f3.h.PORTRAIT;
    }

    @Override // u3.f
    public int f(int i10) {
        float f10 = this.f36407a.getResources().getDisplayMetrics().density;
        return (int) (i10 < 0 ? (i10 * f10) - 0.5f : (i10 * f10) + 0.5f);
    }

    @Override // u3.f
    public void g(Runnable runnable) {
        d(x3.t.a(runnable));
    }

    @Override // u3.f
    public x3.y getOSVersion() {
        return this.f36410d;
    }

    @Override // u3.f
    public int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    @Override // u3.f
    public void h(Runnable runnable) {
        if (l()) {
            runnable.run();
            return;
        }
        Handler handler = this.f36409c;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // u3.f
    public int i() {
        return this.f36407a.getResources().getConfiguration().screenWidthDp;
    }

    @Override // u3.f
    public int j() {
        return this.f36407a.getResources().getConfiguration().smallestScreenWidthDp;
    }

    @Override // u3.f
    public int k(int i10) {
        float f10 = this.f36407a.getResources().getDisplayMetrics().density;
        return (int) (i10 < 0 ? (i10 / f10) - 0.5f : (i10 / f10) + 0.5f);
    }

    @Override // u3.f
    public boolean l() {
        return this.f36408b == null || Thread.currentThread() == this.f36408b;
    }

    @Override // u3.f
    public void m(Runnable runnable) {
        Handler handler = this.f36409c;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
