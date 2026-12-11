package H0;

import X2.E;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import t0.AbstractC1739b;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class q implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1799a;

    /* renamed from: b, reason: collision with root package name */
    public final t0.c f1800b;

    /* renamed from: c, reason: collision with root package name */
    public final K3.b f1801c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1802d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f1803e;

    /* renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f1804f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1805g;

    /* renamed from: h, reason: collision with root package name */
    public E f1806h;

    public q(Context context, t0.c cVar) {
        K3.b bVar = r.f1807d;
        this.f1802d = new Object();
        v0.e.f(context, "Context cannot be null");
        this.f1799a = context.getApplicationContext();
        this.f1800b = cVar;
        this.f1801c = bVar;
    }

    @Override // H0.h
    public final void a(E e6) {
        synchronized (this.f1802d) {
            this.f1806h = e6;
        }
        synchronized (this.f1802d) {
            try {
                if (this.f1806h == null) {
                    return;
                }
                if (this.f1804f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1805g = threadPoolExecutor;
                    this.f1804f = threadPoolExecutor;
                }
                this.f1804f.execute(new A.b(8, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f1802d) {
            try {
                this.f1806h = null;
                Handler handler = this.f1803e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1803e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1805g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1804f = null;
                this.f1805g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final t0.g c() {
        try {
            K3.b bVar = this.f1801c;
            Context context = this.f1799a;
            t0.c cVar = this.f1800b;
            bVar.getClass();
            Object[] objArr = {cVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            c4.a a3 = AbstractC1739b.a(context, Collections.unmodifiableList(arrayList));
            int i5 = a3.f6550T;
            if (i5 != 0) {
                throw new RuntimeException(AbstractC1781v.c(i5, "fetchFonts failed (", ")"));
            }
            t0.g[] gVarArr = (t0.g[]) ((List) a3.f6551U).get(0);
            if (gVarArr == null || gVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return gVarArr[0];
        } catch (PackageManager.NameNotFoundException e6) {
            throw new RuntimeException("provider not found", e6);
        }
    }
}
