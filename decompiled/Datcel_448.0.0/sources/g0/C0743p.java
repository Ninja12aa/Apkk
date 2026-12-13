package g0;

import H1.C0048f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o4.AbstractC1032b;

/* renamed from: g0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0743p implements InterfaceC0735h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12072a;

    /* renamed from: b, reason: collision with root package name */
    public final R.d f12073b;

    /* renamed from: c, reason: collision with root package name */
    public final Y7.b f12074c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12075d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f12076e;

    /* renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f12077f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f12078g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractC1032b f12079h;

    public C0743p(Context context, R.d dVar) {
        Y7.b bVar = C0744q.f12080d;
        this.f12075d = new Object();
        B2.x.e(context, "Context cannot be null");
        this.f12072a = context.getApplicationContext();
        this.f12073b = dVar;
        this.f12074c = bVar;
    }

    @Override // g0.InterfaceC0735h
    public final void a(AbstractC1032b abstractC1032b) {
        synchronized (this.f12075d) {
            this.f12079h = abstractC1032b;
        }
        synchronized (this.f12075d) {
            try {
                if (this.f12079h == null) {
                    return;
                }
                if (this.f12077f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0728a("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f12078g = threadPoolExecutor;
                    this.f12077f = threadPoolExecutor;
                }
                this.f12077f.execute(new com.google.android.material.timepicker.e(this, 5));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f12075d) {
            try {
                this.f12079h = null;
                Handler handler = this.f12076e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f12076e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f12078g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f12077f = null;
                this.f12078g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R.i c() {
        try {
            Y7.b bVar = this.f12074c;
            Context context = this.f12072a;
            R.d dVar = this.f12073b;
            bVar.getClass();
            Object[] objArr = {dVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C0048f a2 = R.c.a(context, Collections.unmodifiableList(arrayList));
            int i9 = a2.f2601a;
            if (i9 != 0) {
                throw new RuntimeException(U4.e.g("fetchFonts failed (", i9, ")"));
            }
            R.i[] iVarArr = (R.i[]) a2.f2602b.get(0);
            if (iVarArr == null || iVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return iVarArr[0];
        } catch (PackageManager.NameNotFoundException e9) {
            throw new RuntimeException("provider not found", e9);
        }
    }
}
