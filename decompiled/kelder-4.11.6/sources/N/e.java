package N;

import B.E;
import B.E0;
import B.RunnableC0008c;
import B.l0;
import B.y0;
import D.RunnableC0092l0;
import H1.RunnableC0146c;
import M.o;
import O.i;
import X2.K3;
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

/* loaded from: classes.dex */
public final class e implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: S, reason: collision with root package name */
    public final c f2492S;

    /* renamed from: T, reason: collision with root package name */
    public final HandlerThread f2493T;

    /* renamed from: U, reason: collision with root package name */
    public final G.e f2494U;

    /* renamed from: V, reason: collision with root package name */
    public final Handler f2495V;

    /* renamed from: W, reason: collision with root package name */
    public int f2496W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f2497X;

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicBoolean f2498Y;

    /* renamed from: Z, reason: collision with root package name */
    public final LinkedHashMap f2499Z;

    /* renamed from: a0, reason: collision with root package name */
    public SurfaceTexture f2500a0;

    /* renamed from: b0, reason: collision with root package name */
    public SurfaceTexture f2501b0;

    public e(E e6, l0 l0Var, l0 l0Var2) {
        Map map = Collections.EMPTY_MAP;
        this.f2496W = 0;
        this.f2497X = false;
        this.f2498Y = new AtomicBoolean(false);
        this.f2499Z = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f2493T = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2495V = handler;
        this.f2494U = new G.e(handler);
        this.f2492S = new c(l0Var, l0Var2);
        try {
            try {
                K3.a(new A.f(this, e6)).get();
            } catch (InterruptedException | ExecutionException e7) {
                e = e7;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e8) {
            d();
            throw e8;
        }
    }

    public final void a() {
        if (this.f2497X && this.f2496W == 0) {
            LinkedHashMap linkedHashMap = this.f2499Z;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((o) it.next()).close();
            }
            linkedHashMap.clear();
            c cVar = this.f2492S;
            if (((AtomicBoolean) cVar.f2403d).getAndSet(false)) {
                i.c((Thread) cVar.f2405f);
                cVar.i();
            }
            cVar.f2485o = -1;
            cVar.f2486p = -1;
            this.f2493T.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.f2494U.execute(new RunnableC0092l0(this, runnable2, runnable, 6));
        } catch (RejectedExecutionException e6) {
            B5.a.i("DualSurfaceProcessor", "Unable to executor runnable", e6);
            runnable2.run();
        }
    }

    public final void c(E0 e02) {
        if (this.f2498Y.get()) {
            e02.d();
        } else {
            b(new RunnableC0008c(24, this, e02), new y0(e02, 1));
        }
    }

    public final void d() {
        if (this.f2498Y.getAndSet(true)) {
            return;
        }
        b(new A.b(16, this), new RunnableC0146c(25));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f2498Y.get() || (surfaceTexture2 = this.f2500a0) == null || this.f2501b0 == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f2501b0.updateTexImage();
        for (Map.Entry entry : this.f2499Z.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            o oVar = (o) entry.getKey();
            if (oVar.f2445U == 34) {
                try {
                    this.f2492S.n(surfaceTexture.getTimestamp(), surface, oVar, this.f2500a0, this.f2501b0);
                } catch (RuntimeException e6) {
                    B5.a.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e6);
                }
            }
        }
    }
}
