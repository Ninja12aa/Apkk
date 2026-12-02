package w0;

import B.AbstractC0025m0;
import O2.AbstractC0293n8;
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
import m0.AbstractC1394c;
import u1.RunnableC1772g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements InterfaceC1862h {

    /* renamed from: H, reason: collision with root package name */
    public final Context f13894H;

    /* renamed from: L, reason: collision with root package name */
    public final k0.c f13895L;

    /* renamed from: M, reason: collision with root package name */
    public final n1.h f13896M;

    /* renamed from: Q, reason: collision with root package name */
    public final Object f13897Q = new Object();

    /* renamed from: X, reason: collision with root package name */
    public Handler f13898X;

    /* renamed from: Y, reason: collision with root package name */
    public ThreadPoolExecutor f13899Y;

    /* renamed from: Z, reason: collision with root package name */
    public ThreadPoolExecutor f13900Z;

    /* renamed from: a0, reason: collision with root package name */
    public AbstractC0293n8 f13901a0;

    public n(Context context, k0.c cVar) {
        AbstractC1394c.e("Context cannot be null", context);
        this.f13894H = context.getApplicationContext();
        this.f13895L = cVar;
        this.f13896M = o.f13902d;
    }

    public final void a() {
        synchronized (this.f13897Q) {
            try {
                this.f13901a0 = null;
                Handler handler = this.f13898X;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f13898X = null;
                ThreadPoolExecutor threadPoolExecutor = this.f13900Z;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f13899Y = null;
                this.f13900Z = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // w0.InterfaceC1862h
    public final void b(AbstractC0293n8 abstractC0293n8) {
        synchronized (this.f13897Q) {
            this.f13901a0 = abstractC0293n8;
        }
        synchronized (this.f13897Q) {
            try {
                if (this.f13901a0 == null) {
                    return;
                }
                if (this.f13899Y == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1855a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f13900Z = threadPoolExecutor;
                    this.f13899Y = threadPoolExecutor;
                }
                this.f13899Y.execute(new RunnableC1772g(2, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k0.g c() {
        try {
            n1.h hVar = this.f13896M;
            Context context = this.f13894H;
            k0.c cVar = this.f13895L;
            hVar.getClass();
            Object[] objArr = {cVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            D3.b a6 = k0.b.a(context, Collections.unmodifiableList(arrayList));
            int i6 = a6.f747a;
            if (i6 == 0) {
                k0.g[] gVarArr = (k0.g[]) ((List) a6.f748b).get(0);
                if (gVarArr != null && gVarArr.length != 0) {
                    return gVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException(AbstractC0025m0.k("fetchFonts failed (", i6, ")"));
        } catch (PackageManager.NameNotFoundException e5) {
            throw new RuntimeException("provider not found", e5);
        }
    }
}
