package W;

import F.E;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.F;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.h0;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.w0;
import androidx.camera.core.y0;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;

/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements u, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f8639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f8640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.c f8641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f8642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f8644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f8645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f8646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8649k;

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static abstract class a {
        public abstract h0.b.a<Void> a();

        public abstract int b();

        public abstract int c();
    }

    public h(F f10) {
        this(f10, Collections.emptyMap());
    }

    public h(F f10, Map<GLUtils.InputFormat, n> map) {
        this.f8643e = new AtomicBoolean(false);
        this.f8644f = new float[16];
        this.f8645g = new float[16];
        this.f8646h = new LinkedHashMap();
        this.f8647i = 0;
        this.f8648j = false;
        this.f8649k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f8640b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f8642d = handler;
        this.f8641c = new androidx.camera.core.impl.utils.executor.c(handler);
        this.f8639a = new l();
        try {
            try {
                p111h0.b.a(new d(0, this, f10, map)).get();
            } catch (InterruptedException | ExecutionException e10) {
                e = e10;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e11) {
            release();
            throw e11;
        }
    }

    @Override // androidx.camera.core.x0
    public final void a(y0 y0Var) {
        if (this.f8643e.get()) {
            y0Var.b();
        } else {
            e(new A3.c(13, this, y0Var), new C6.h(y0Var, 7));
        }
    }

    @Override // androidx.camera.core.x0
    public final void b(w0 w0Var) throws IOException {
        if (this.f8643e.get()) {
            w0Var.close();
            return;
        }
        A3.d dVar = new A3.d(15, this, w0Var);
        Objects.requireNonNull(w0Var);
        e(dVar, new E(w0Var, 7));
    }

    @Override // W.u
    public final ListenableFuture<Void> c(final int i10, final int i11) {
        return R.g.d(p111h0.b.a(new h0.b.c() { // from class: W.e
            @Override // h0.b.c
            public final Object f(h0.b.a aVar) {
                h hVar = this.f8630a;
                hVar.getClass();
                hVar.e(new A3.f(12, hVar, new a(i10, i11, aVar)), new F6.m(aVar, 11));
                return "DefaultSurfaceProcessor#snapshot";
            }
        }));
    }

    public final void d() {
        if (this.f8648j && this.f8647i == 0) {
            LinkedHashMap linkedHashMap = this.f8646h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((w0) it.next()).close();
            }
            Iterator it2 = this.f8649k.iterator();
            while (it2.hasNext()) {
                ((a) it2.next()).a().c(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            this.f8639a.h();
            this.f8640b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.f8641c.execute(new K3.b(1, this, runnable2, runnable));
        } catch (RejectedExecutionException e10) {
            h0.g("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    public final void f(Exception exc) {
        ArrayList arrayList = this.f8649k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a().c(exc);
        }
        arrayList.clear();
    }

    public final Bitmap g(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        Q.o.a(i10, fArr2);
        Q.o.b(fArr2);
        Size sizeH = Q.r.h(size, i10);
        l lVar = this.f8639a;
        lVar.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeH.getHeight() * sizeH.getWidth() * 4);
        D0.f.a("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeH.getHeight() * sizeH.getWidth()) * 4);
        D0.f.a("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = GLUtils.f13916a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        GLUtils.b("glGenTextures");
        int i11 = iArr2[0];
        GLES20.glActiveTexture(33985);
        GLUtils.b("glActiveTexture");
        GLES20.glBindTexture(3553, i11);
        GLUtils.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeH.getWidth(), sizeH.getHeight(), 0, 6407, 5121, null);
        GLUtils.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        GLUtils.b("glGenFramebuffers");
        int i12 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i12);
        GLUtils.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
        GLUtils.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        GLUtils.b("glActiveTexture");
        GLES20.glBindTexture(36197, lVar.f8667m);
        GLUtils.b("glBindTexture");
        lVar.f8663i = null;
        GLES20.glViewport(0, 0, sizeH.getWidth(), sizeH.getHeight());
        GLES20.glScissor(0, 0, sizeH.getWidth(), sizeH.getHeight());
        GLUtils.e eVar = lVar.f8665k;
        eVar.getClass();
        if (eVar instanceof GLUtils.f) {
            GLES20.glUniformMatrix4fv(((GLUtils.f) eVar).f13931f, 1, false, fArr2, 0);
            GLUtils.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeH.getWidth(), sizeH.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        GLUtils.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i11}, 0);
        GLUtils.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i12}, 0);
        GLUtils.b("glDeleteFramebuffers");
        int i13 = lVar.f8667m;
        GLES20.glActiveTexture(33984);
        GLUtils.b("glActiveTexture");
        GLES20.glBindTexture(36197, i13);
        GLUtils.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeH.getWidth(), sizeH.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.f(bitmapCreateBitmap, byteBufferAllocateDirect, sizeH.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void h(Triple<Surface, Size, float[]> triple) {
        ArrayList arrayList = this.f8649k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (triple == null) {
            f(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapG = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (iC != aVar.c() || bitmapG == null) {
                        iC = aVar.c();
                        if (bitmapG != null) {
                            bitmapG.recycle();
                        }
                        bitmapG = g(triple.f10361b, triple.f10362c, iC);
                        iB = -1;
                    }
                    if (iB != aVar.b()) {
                        byteArrayOutputStream.reset();
                        iB = aVar.b();
                        bitmapG.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = triple.f10360a;
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.k(byteArray, surface);
                    aVar.a().a(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            f(e10);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f8643e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f8644f;
        surfaceTexture.getTransformMatrix(fArr);
        Triple<Surface, Size, float[]> triple = null;
        for (Map.Entry entry : this.f8646h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            w0 w0Var = (w0) entry.getKey();
            float[] fArr2 = this.f8645g;
            w0Var.C(fArr2, fArr);
            if (w0Var.getFormat() == 34) {
                try {
                    this.f8639a.k(surfaceTexture.getTimestamp(), fArr2, surface);
                } catch (RuntimeException e10) {
                    h0.c("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                D0.f.g("Unsupported format: " + w0Var.getFormat(), w0Var.getFormat() == 256);
                D0.f.g("Only one JPEG output is supported.", triple == null);
                triple = new Triple<>(surface, w0Var.g(), (float[]) fArr2.clone());
            }
        }
        try {
            h(triple);
        } catch (RuntimeException e11) {
            f(e11);
        }
    }

    @Override // W.u
    public final void release() {
        if (this.f8643e.getAndSet(true)) {
            return;
        }
        e(new E(this, 8), new Cc.d(1));
    }
}
