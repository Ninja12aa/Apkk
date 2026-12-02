package B;

import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import H.R0;
import O2.AbstractC0161a6;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import d3.InterfaceFutureC0908a;
import j0.C1357e;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class T implements InterfaceC0078h0 {

    /* renamed from: H, reason: collision with root package name */
    public K f185H;

    /* renamed from: L, reason: collision with root package name */
    public volatile int f186L;

    /* renamed from: M, reason: collision with root package name */
    public volatile int f187M;

    /* renamed from: X, reason: collision with root package name */
    public volatile boolean f189X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile boolean f190Y;

    /* renamed from: Z, reason: collision with root package name */
    public Executor f191Z;

    /* renamed from: a0, reason: collision with root package name */
    public w0 f192a0;

    /* renamed from: b0, reason: collision with root package name */
    public ImageWriter f193b0;

    /* renamed from: g0, reason: collision with root package name */
    public ByteBuffer f198g0;
    public ByteBuffer h0;

    /* renamed from: i0, reason: collision with root package name */
    public ByteBuffer f199i0;

    /* renamed from: j0, reason: collision with root package name */
    public ByteBuffer f200j0;

    /* renamed from: k0, reason: collision with root package name */
    public ByteBuffer f201k0;

    /* renamed from: l0, reason: collision with root package name */
    public ByteBuffer f202l0;

    /* renamed from: Q, reason: collision with root package name */
    public volatile int f188Q = 1;

    /* renamed from: c0, reason: collision with root package name */
    public Rect f194c0 = new Rect();

    /* renamed from: d0, reason: collision with root package name */
    public Rect f195d0 = new Rect();

    /* renamed from: e0, reason: collision with root package name */
    public Matrix f196e0 = new Matrix();

    /* renamed from: f0, reason: collision with root package name */
    public Matrix f197f0 = new Matrix();

    /* renamed from: m0, reason: collision with root package name */
    public final Object f203m0 = new Object();

    /* renamed from: n0, reason: collision with root package name */
    public boolean f204n0 = true;

    public abstract InterfaceC0019j0 a(InterfaceC0080i0 interfaceC0080i0);

    @Override // H.InterfaceC0078h0
    public final void b(InterfaceC0080i0 interfaceC0080i0) {
        try {
            InterfaceC0019j0 a6 = a(interfaceC0080i0);
            if (a6 != null) {
                f(a6);
            }
        } catch (IllegalStateException e5) {
            E1.x.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e5);
        }
    }

    public final InterfaceFutureC0908a c(final InterfaceC0019j0 interfaceC0019j0) {
        int i6;
        Object obj;
        final Executor executor;
        final K k6;
        boolean z3;
        w0 w0Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        W h6;
        W w6;
        boolean z4;
        final InterfaceC0019j0 interfaceC0019j02;
        if (this.f189X) {
            i6 = this.f186L;
        } else {
            i6 = 0;
        }
        Object obj2 = this.f203m0;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f191Z;
                    k6 = this.f185H;
                    if (this.f189X && i6 != this.f187M) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        h(interfaceC0019j0, i6);
                    }
                    try {
                        try {
                            if (!this.f189X) {
                                if (this.f188Q == 3) {
                                }
                                w0Var = this.f192a0;
                                imageWriter = this.f193b0;
                                byteBuffer = this.f198g0;
                                byteBuffer2 = this.h0;
                                byteBuffer3 = this.f199i0;
                                byteBuffer4 = this.f200j0;
                                byteBuffer5 = this.f201k0;
                                byteBuffer6 = this.f202l0;
                            }
                            imageWriter = this.f193b0;
                            byteBuffer = this.f198g0;
                            byteBuffer2 = this.h0;
                            byteBuffer3 = this.f199i0;
                            byteBuffer4 = this.f200j0;
                            byteBuffer5 = this.f201k0;
                            byteBuffer6 = this.f202l0;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                            throw th;
                        }
                        w0Var = this.f192a0;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                    e(interfaceC0019j0);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        if (k6 != null && executor != null && this.f204n0) {
            if (w0Var != null) {
                if (this.f188Q == 2) {
                    h6 = ImageProcessingUtil.c(interfaceC0019j0, w0Var, byteBuffer, i6, this.f190Y);
                } else {
                    if (this.f188Q == 1) {
                        if (this.f190Y) {
                            ImageProcessingUtil.a(interfaceC0019j0);
                        }
                        if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                            h6 = ImageProcessingUtil.g(interfaceC0019j0, w0Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i6);
                        }
                    }
                    w6 = null;
                }
                w6 = h6;
            } else {
                if (this.f188Q == 3) {
                    if (this.f190Y) {
                        ImageProcessingUtil.a(interfaceC0019j0);
                    }
                    if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                        h6 = ImageProcessingUtil.h(interfaceC0019j0, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i6);
                        w6 = h6;
                    }
                }
                w6 = null;
            }
            if (w6 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                interfaceC0019j02 = interfaceC0019j0;
            } else {
                interfaceC0019j02 = w6;
            }
            final Rect rect = new Rect();
            final Matrix matrix = new Matrix();
            synchronized (this.f203m0) {
                if (z3 && !z4) {
                    try {
                        g(interfaceC0019j0.getWidth(), interfaceC0019j0.getHeight(), interfaceC0019j02.getWidth(), interfaceC0019j02.getHeight());
                    } finally {
                    }
                }
                this.f187M = i6;
                rect.set(this.f195d0);
                matrix.set(this.f197f0);
            }
            return AbstractC0161a6.a(new a0.k() { // from class: B.Q
                @Override // a0.k
                public final Object d(final a0.i iVar) {
                    final T t6 = T.this;
                    final InterfaceC0019j0 interfaceC0019j03 = interfaceC0019j0;
                    final Matrix matrix2 = matrix;
                    final InterfaceC0019j0 interfaceC0019j04 = interfaceC0019j02;
                    final Rect rect2 = rect;
                    final K k7 = k6;
                    executor.execute(new Runnable() { // from class: B.S
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7;
                            T t7 = T.this;
                            InterfaceC0019j0 interfaceC0019j05 = interfaceC0019j03;
                            Matrix matrix3 = matrix2;
                            InterfaceC0019j0 interfaceC0019j06 = interfaceC0019j04;
                            Rect rect3 = rect2;
                            K k8 = k7;
                            a0.i iVar2 = iVar;
                            if (t7.f204n0) {
                                R0 a6 = interfaceC0019j05.k().a();
                                long d6 = interfaceC0019j05.k().d();
                                if (t7.f189X) {
                                    i7 = 0;
                                } else {
                                    i7 = t7.f186L;
                                }
                                z0 z0Var = new z0(interfaceC0019j06, null, new C0014h(a6, d6, i7, matrix3, interfaceC0019j05.k().b()));
                                if (!rect3.isEmpty()) {
                                    Rect rect4 = new Rect(rect3);
                                    if (!rect4.intersect(0, 0, z0Var.f345Y, z0Var.f346Z)) {
                                        rect4.setEmpty();
                                    }
                                    synchronized (z0Var.f343Q) {
                                    }
                                }
                                k8.i(z0Var);
                                iVar2.a(null);
                                return;
                            }
                            iVar2.b(new C1357e("ImageAnalysis is detached"));
                        }
                    });
                    return "analyzeImage";
                }
            });
        }
        return new K.k(1, new C1357e("No analyzer or executor currently set."));
    }

    public abstract void d();

    public final void e(InterfaceC0019j0 interfaceC0019j0) {
        if (this.f188Q != 1 && this.f188Q != 3) {
            if (this.f188Q == 2 && this.f198g0 == null) {
                this.f198g0 = ByteBuffer.allocateDirect(interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.h0 == null) {
            this.h0 = ByteBuffer.allocateDirect(interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth());
        }
        this.h0.position(0);
        if (this.f199i0 == null) {
            this.f199i0 = ByteBuffer.allocateDirect((interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth()) / 4);
        }
        this.f199i0.position(0);
        if (this.f200j0 == null) {
            this.f200j0 = ByteBuffer.allocateDirect((interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth()) / 4);
        }
        this.f200j0.position(0);
        if (this.f188Q == 3) {
            if (this.f201k0 == null) {
                this.f201k0 = ByteBuffer.allocateDirect(interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth());
            }
            this.f201k0.position(0);
            if (this.f202l0 == null) {
                this.f202l0 = ByteBuffer.allocateDirect((interfaceC0019j0.getHeight() * interfaceC0019j0.getWidth()) / 2);
            }
            this.f202l0.position(0);
        }
    }

    public abstract void f(InterfaceC0019j0 interfaceC0019j0);

    public final void g(int i6, int i7, int i8, int i9) {
        int i10 = this.f186L;
        Matrix matrix = new Matrix();
        if (i10 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i6, i7);
            RectF rectF2 = I.i.f1448a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i10);
            RectF rectF3 = new RectF(0.0f, 0.0f, i8, i9);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.f194c0);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.f195d0 = rect;
        this.f197f0.setConcat(this.f196e0, matrix);
    }

    public final void h(InterfaceC0019j0 interfaceC0019j0, int i6) {
        boolean z3;
        int i7;
        w0 w0Var = this.f192a0;
        if (w0Var != null) {
            w0Var.f();
            int width = interfaceC0019j0.getWidth();
            int height = interfaceC0019j0.getHeight();
            int w6 = this.f192a0.w();
            int L3 = this.f192a0.L();
            if (i6 != 90 && i6 != 270) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                i7 = height;
            } else {
                i7 = width;
            }
            if (!z3) {
                width = height;
            }
            this.f192a0 = new w0(AbstractC0008e.a(i7, width, w6, L3));
            if (this.f188Q == 1) {
                ImageWriter imageWriter = this.f193b0;
                if (imageWriter != null) {
                    imageWriter.close();
                }
                this.f193b0 = ImageWriter.newInstance(this.f192a0.getSurface(), this.f192a0.L());
            }
        }
    }

    public final void i(Matrix matrix) {
        synchronized (this.f203m0) {
            this.f196e0 = matrix;
            this.f197f0 = new Matrix(this.f196e0);
        }
    }

    public final void j(Rect rect) {
        synchronized (this.f203m0) {
            this.f194c0 = rect;
            this.f195d0 = new Rect(this.f194c0);
        }
    }
}
