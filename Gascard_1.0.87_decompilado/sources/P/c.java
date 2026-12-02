package P;

import B.E;
import B0.RunnableC0042e;
import E1.x;
import O2.AbstractC0161a6;
import O2.L0;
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
import m0.AbstractC1394c;
import s5.C1683k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final e f3327a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f3328b;

    /* renamed from: c, reason: collision with root package name */
    public final J.c f3329c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f3330d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f3331e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f3332f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f3333g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f3334h;

    /* renamed from: i, reason: collision with root package name */
    public int f3335i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f3336k;

    public c(E e5) {
        Map map = Collections.EMPTY_MAP;
        this.f3331e = new AtomicBoolean(false);
        this.f3332f = new float[16];
        this.f3333g = new float[16];
        this.f3334h = new LinkedHashMap();
        this.f3335i = 0;
        this.j = false;
        this.f3336k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f3328b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f3330d = handler;
        this.f3329c = new J.c(handler);
        this.f3327a = new e();
        try {
            try {
                AbstractC0161a6.a(new A.h(this, e5)).get();
            } catch (InterruptedException | ExecutionException e6) {
                e = e6;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
        } catch (RuntimeException e7) {
            e();
            throw e7;
        }
    }

    public final void a() {
        if (this.j && this.f3335i == 0) {
            LinkedHashMap linkedHashMap = this.f3334h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((m) it.next()).close();
            }
            Iterator it2 = this.f3336k.iterator();
            if (!it2.hasNext()) {
                linkedHashMap.clear();
                e eVar = this.f3327a;
                if (eVar.f3339a.getAndSet(false)) {
                    R.i.c(eVar.f3341c);
                    eVar.h();
                }
                this.f3328b.quit();
                return;
            }
            ((a) it2.next()).getClass();
            new Exception("Failed to snapshot: DefaultSurfaceProcessor is released.");
            throw null;
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.f3329c.execute(new RunnableC0042e(this, runnable2, runnable, 7));
        } catch (RejectedExecutionException e5) {
            x.n("DefaultSurfaceProcessor", "Unable to executor runnable", e5);
            runnable2.run();
        }
    }

    public final void c(Exception exc) {
        ArrayList arrayList = this.f3336k;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
        } else {
            ((a) it.next()).getClass();
            throw null;
        }
    }

    public final Bitmap d(Size size, float[] fArr, int i6) {
        boolean z3;
        float[] fArr2 = (float[]) fArr.clone();
        L0.a(fArr2, i6);
        L0.b(fArr2);
        Size g6 = I.i.g(size, i6);
        e eVar = this.f3327a;
        eVar.getClass();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(g6.getHeight() * g6.getWidth() * 4);
        if (allocateDirect.capacity() == g6.getHeight() * g6.getWidth() * 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("ByteBuffer capacity is not equal to width * height * 4.", z3);
        AbstractC1394c.a("ByteBuffer is not direct.", allocateDirect.isDirect());
        int[] iArr = R.i.f3901a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        R.i.b("glGenTextures");
        int i7 = iArr2[0];
        GLES20.glActiveTexture(33985);
        R.i.b("glActiveTexture");
        GLES20.glBindTexture(3553, i7);
        R.i.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, g6.getWidth(), g6.getHeight(), 0, 6407, 5121, null);
        R.i.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        R.i.b("glGenFramebuffers");
        int i8 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i8);
        R.i.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i7, 0);
        R.i.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        R.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, eVar.f3350m);
        R.i.b("glBindTexture");
        eVar.f3347i = null;
        GLES20.glViewport(0, 0, g6.getWidth(), g6.getHeight());
        GLES20.glScissor(0, 0, g6.getWidth(), g6.getHeight());
        R.g gVar = eVar.f3348k;
        gVar.getClass();
        if (gVar instanceof R.h) {
            GLES20.glUniformMatrix4fv(((R.h) gVar).f3899f, 1, false, fArr2, 0);
            R.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        R.i.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, g6.getWidth(), g6.getHeight(), 6408, 5121, allocateDirect);
        R.i.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i7}, 0);
        R.i.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i8}, 0);
        R.i.b("glDeleteFramebuffers");
        int i9 = eVar.f3350m;
        GLES20.glActiveTexture(33984);
        R.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, i9);
        R.i.b("glBindTexture");
        Bitmap createBitmap = Bitmap.createBitmap(g6.getWidth(), g6.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.d(createBitmap, allocateDirect, g6.getWidth() * 4);
        return createBitmap;
    }

    public final void e() {
        if (this.f3331e.getAndSet(true)) {
            return;
        }
        b(new A.d(21, this), new E1.c(13));
    }

    public final void f(C1683k c1683k) {
        ArrayList arrayList = this.f3336k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (c1683k == null) {
            c(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    byteArrayOutputStream.close();
                    return;
                }
                ((a) it.next()).getClass();
                Bitmap d6 = d((Size) c1683k.f12849L, c1683k.f12850M, 0);
                byteArrayOutputStream.reset();
                d6.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Surface surface = (Surface) c1683k.f12848H;
                Objects.requireNonNull(byteArray);
                ImageProcessingUtil.i(byteArray, surface);
                throw null;
            } finally {
            }
        } catch (IOException e5) {
            c(e5);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean z3;
        if (!this.f3331e.get()) {
            surfaceTexture.updateTexImage();
            float[] fArr = this.f3332f;
            surfaceTexture.getTransformMatrix(fArr);
            C1683k c1683k = null;
            for (Map.Entry entry : this.f3334h.entrySet()) {
                Surface surface = (Surface) entry.getValue();
                m mVar = (m) entry.getKey();
                float[] fArr2 = mVar.f3387X;
                float[] fArr3 = this.f3333g;
                Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
                int i6 = mVar.f3385M;
                if (i6 == 34) {
                    try {
                        this.f3327a.j(surfaceTexture.getTimestamp(), fArr3, surface);
                    } catch (RuntimeException e5) {
                        x.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e5);
                    }
                } else {
                    boolean z4 = false;
                    if (i6 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC1394c.f("Unsupported format: " + i6, z3);
                    if (c1683k == null) {
                        z4 = true;
                    }
                    AbstractC1394c.f("Only one JPEG output is supported.", z4);
                    c1683k = new C1683k(surface, mVar.f3386Q, (float[]) fArr3.clone());
                }
            }
            try {
                f(c1683k);
            } catch (RuntimeException e6) {
                c(e6);
            }
        }
    }
}
