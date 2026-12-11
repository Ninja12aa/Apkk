package M;

import B.E;
import D.RunnableC0092l0;
import F.s;
import H1.RunnableC0146c;
import X2.AbstractC0288n;
import X2.K3;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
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

/* loaded from: classes.dex */
public final class f implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: S, reason: collision with root package name */
    public final h f2387S;

    /* renamed from: T, reason: collision with root package name */
    public final HandlerThread f2388T;

    /* renamed from: U, reason: collision with root package name */
    public final G.e f2389U;

    /* renamed from: V, reason: collision with root package name */
    public final Handler f2390V;

    /* renamed from: W, reason: collision with root package name */
    public final AtomicBoolean f2391W;

    /* renamed from: X, reason: collision with root package name */
    public final float[] f2392X;

    /* renamed from: Y, reason: collision with root package name */
    public final float[] f2393Y;

    /* renamed from: Z, reason: collision with root package name */
    public final LinkedHashMap f2394Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f2395a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f2396b0;

    /* renamed from: c0, reason: collision with root package name */
    public final ArrayList f2397c0;

    public f(E e6) {
        Map map = Collections.EMPTY_MAP;
        this.f2391W = new AtomicBoolean(false);
        this.f2392X = new float[16];
        this.f2393Y = new float[16];
        this.f2394Z = new LinkedHashMap();
        this.f2395a0 = 0;
        this.f2396b0 = false;
        this.f2397c0 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f2388T = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2390V = handler;
        this.f2389U = new G.e(handler);
        this.f2387S = new h();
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
            e();
            throw e8;
        }
    }

    public final void a() {
        if (this.f2396b0 && this.f2395a0 == 0) {
            LinkedHashMap linkedHashMap = this.f2394Z;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((o) it.next()).close();
            }
            Iterator it2 = this.f2397c0.iterator();
            while (it2.hasNext()) {
                ((a) it2.next()).f2369c.d(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            h hVar = this.f2387S;
            if (((AtomicBoolean) hVar.f2403d).getAndSet(false)) {
                O.i.c((Thread) hVar.f2405f);
                hVar.i();
            }
            this.f2388T.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.f2389U.execute(new RunnableC0092l0(this, runnable2, runnable, 3));
        } catch (RejectedExecutionException e6) {
            B5.a.i("DefaultSurfaceProcessor", "Unable to executor runnable", e6);
            runnable2.run();
        }
    }

    public final void c(Exception exc) {
        ArrayList arrayList = this.f2397c0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).f2369c.d(exc);
        }
        arrayList.clear();
    }

    public final Bitmap d(Size size, float[] fArr, int i5) {
        float[] fArr2 = (float[]) fArr.clone();
        AbstractC0288n.a(fArr2, i5);
        AbstractC0288n.b(fArr2);
        Size g2 = s.g(size, i5);
        h hVar = this.f2387S;
        hVar.getClass();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(g2.getHeight() * g2.getWidth() * 4);
        v0.e.b(allocateDirect.capacity() == (g2.getHeight() * g2.getWidth()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        v0.e.b(allocateDirect.isDirect(), "ByteBuffer is not direct.");
        int[] iArr = O.i.f2793a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        O.i.b("glGenTextures");
        int i6 = iArr2[0];
        GLES20.glActiveTexture(33985);
        O.i.b("glActiveTexture");
        GLES20.glBindTexture(3553, i6);
        O.i.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, g2.getWidth(), g2.getHeight(), 0, 6407, 5121, null);
        O.i.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        O.i.b("glGenFramebuffers");
        int i7 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i7);
        O.i.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i6, 0);
        O.i.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        O.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, hVar.f2402c);
        O.i.b("glBindTexture");
        hVar.f2401b = null;
        GLES20.glViewport(0, 0, g2.getWidth(), g2.getHeight());
        GLES20.glScissor(0, 0, g2.getWidth(), g2.getHeight());
        O.g gVar = (O.g) hVar.f2411m;
        gVar.getClass();
        if (gVar instanceof O.h) {
            GLES20.glUniformMatrix4fv(((O.h) gVar).f2791f, 1, false, fArr2, 0);
            O.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        O.i.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, g2.getWidth(), g2.getHeight(), 6408, 5121, allocateDirect);
        O.i.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i6}, 0);
        O.i.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
        O.i.b("glDeleteFramebuffers");
        int i8 = hVar.f2402c;
        GLES20.glActiveTexture(33984);
        O.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, i8);
        O.i.b("glBindTexture");
        Bitmap createBitmap = Bitmap.createBitmap(g2.getWidth(), g2.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.f(createBitmap, allocateDirect, g2.getWidth() * 4);
        return createBitmap;
    }

    public final void e() {
        if (this.f2391W.getAndSet(true)) {
            return;
        }
        b(new A.b(12, this), new RunnableC0146c(25));
    }

    public final void f(F4.m mVar) {
        ArrayList arrayList = this.f2397c0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (mVar == null) {
            c(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i5 = -1;
                int i6 = -1;
                Bitmap bitmap = null;
                byte[] bArr = null;
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    int i7 = aVar.f2368b;
                    if (i5 != i7 || bitmap == null) {
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        bitmap = d(mVar.f1657T, mVar.f1658U, i7);
                        i6 = -1;
                        i5 = i7;
                    }
                    int i8 = aVar.f2367a;
                    if (i6 != i8) {
                        byteArrayOutputStream.reset();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i8, byteArrayOutputStream);
                        bArr = byteArrayOutputStream.toByteArray();
                        i6 = i8;
                    }
                    Surface surface = mVar.f1656S;
                    Objects.requireNonNull(bArr);
                    ImageProcessingUtil.i(bArr, surface);
                    aVar.f2369c.b(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e6) {
            c(e6);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f2391W.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f2392X;
        surfaceTexture.getTransformMatrix(fArr);
        F4.m mVar = null;
        for (Map.Entry entry : this.f2394Z.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            o oVar = (o) entry.getKey();
            float[] fArr2 = oVar.f2447W;
            float[] fArr3 = this.f2393Y;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i5 = oVar.f2445U;
            if (i5 == 34) {
                try {
                    this.f2387S.k(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e6) {
                    B5.a.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e6);
                }
            } else {
                v0.e.g(i5 == 256, "Unsupported format: " + i5);
                v0.e.g(mVar == null, "Only one JPEG output is supported.");
                mVar = new F4.m(surface, oVar.f2446V, (float[]) fArr3.clone());
            }
        }
        try {
            f(mVar);
        } catch (RuntimeException e7) {
            c(e7);
        }
    }
}
