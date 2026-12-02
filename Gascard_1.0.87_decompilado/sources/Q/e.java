package Q;

import A.h;
import B.C0;
import B.D;
import B.E;
import B.H0;
import B.RunnableC0004c;
import B0.RunnableC0042e;
import E1.x;
import O2.AbstractC0161a6;
import P.m;
import R.i;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final c f3842a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f3843b;

    /* renamed from: c, reason: collision with root package name */
    public final J.c f3844c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f3845d;

    /* renamed from: e, reason: collision with root package name */
    public int f3846e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3847f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f3848g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f3849h;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f3850i;
    public SurfaceTexture j;

    public e(E e5, D d6, D d7) {
        Map map = Collections.EMPTY_MAP;
        this.f3846e = 0;
        this.f3847f = false;
        this.f3848g = new AtomicBoolean(false);
        this.f3849h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f3843b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f3845d = handler;
        this.f3844c = new J.c(handler);
        this.f3842a = new c(d6, d7);
        try {
            try {
                AbstractC0161a6.a(new h(this, e5)).get();
            } catch (InterruptedException | ExecutionException e6) {
                e = e6;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
        } catch (RuntimeException e7) {
            d();
            throw e7;
        }
    }

    public final void a() {
        if (this.f3847f && this.f3846e == 0) {
            LinkedHashMap linkedHashMap = this.f3849h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((m) it.next()).close();
            }
            linkedHashMap.clear();
            c cVar = this.f3842a;
            if (cVar.f3339a.getAndSet(false)) {
                i.c(cVar.f3341c);
                cVar.h();
            }
            cVar.f3835n = -1;
            cVar.f3836o = -1;
            this.f3843b.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.f3844c.execute(new RunnableC0042e(this, runnable2, runnable, 11));
        } catch (RejectedExecutionException e5) {
            x.n("DualSurfaceProcessor", "Unable to executor runnable", e5);
            runnable2.run();
        }
    }

    public final void c(H0 h0) {
        if (this.f3848g.get()) {
            h0.b();
        } else {
            b(new RunnableC0004c(this, 21, h0), new C0(h0, 1));
        }
    }

    public final void d() {
        if (this.f3848g.getAndSet(true)) {
            return;
        }
        b(new A.d(23, this), new E1.c(13));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (!this.f3848g.get() && (surfaceTexture2 = this.f3850i) != null && this.j != null) {
            surfaceTexture2.updateTexImage();
            this.j.updateTexImage();
            for (Map.Entry entry : this.f3849h.entrySet()) {
                Surface surface = (Surface) entry.getValue();
                m mVar = (m) entry.getKey();
                if (mVar.f3385M == 34) {
                    try {
                        this.f3842a.l(surfaceTexture.getTimestamp(), surface, mVar, this.f3850i, this.j);
                    } catch (RuntimeException e5) {
                        x.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e5);
                    }
                }
            }
        }
    }
}
