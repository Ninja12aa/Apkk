package X;

import F6.m;
import W.n;
import W.u;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.camera.core.E;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.w0;
import androidx.camera.core.y0;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements u, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f9223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f9224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.c f9225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f9226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f9229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f9230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SurfaceTexture f9231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f9232j;

    public h(F f10, E e10, E e11) {
        this(f10, Collections.emptyMap(), e10, e11);
    }

    public h(F f10, Map<GLUtils.InputFormat, n> map, E e10, E e11) {
        this.f9227e = 0;
        this.f9228f = false;
        this.f9229g = new AtomicBoolean(false);
        this.f9230h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f9224b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f9226d = handler;
        this.f9225c = new androidx.camera.core.impl.utils.executor.c(handler);
        this.f9223a = new c(e10, e11);
        try {
            try {
                p111h0.b.a(new e(this, f10, map)).get();
            } catch (InterruptedException | ExecutionException e12) {
                e = e12;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e13) {
            release();
            throw e13;
        }
    }

    @Override // androidx.camera.core.x0
    public final void a(y0 y0Var) {
        if (this.f9229g.get()) {
            y0Var.b();
        } else {
            e(new A3.d(17, this, y0Var), new C6.h(y0Var, 7));
        }
    }

    @Override // androidx.camera.core.x0
    public final void b(w0 w0Var) throws IOException {
        if (this.f9229g.get()) {
            w0Var.close();
            return;
        }
        A3.c cVar = new A3.c(15, this, w0Var);
        Objects.requireNonNull(w0Var);
        e(cVar, new F.E(w0Var, 7));
    }

    public final void d() throws IOException {
        if (this.f9228f && this.f9227e == 0) {
            LinkedHashMap linkedHashMap = this.f9230h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((w0) it.next()).close();
            }
            linkedHashMap.clear();
            this.f9223a.h();
            this.f9224b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.f9225c.execute(new K3.b(2, this, runnable2, runnable));
        } catch (RejectedExecutionException e10) {
            h0.g("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f9229g.get() || (surfaceTexture2 = this.f9231i) == null || this.f9232j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f9232j.updateTexImage();
        for (Map.Entry entry : this.f9230h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            w0 w0Var = (w0) entry.getKey();
            if (w0Var.getFormat() == 34) {
                try {
                    this.f9223a.m(surfaceTexture.getTimestamp(), surface, w0Var, this.f9231i, this.f9232j);
                } catch (RuntimeException e10) {
                    h0.c("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    @Override // W.u
    public final void release() {
        if (this.f9229g.getAndSet(true)) {
            return;
        }
        e(new m(this, 15), new Cc.d(1));
    }
}
