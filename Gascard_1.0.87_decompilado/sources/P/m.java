package P;

import B.C0018j;
import B.C0036y;
import B.RunnableC0004c;
import E1.x;
import H.E;
import O2.AbstractC0161a6;
import O2.L0;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import m0.AbstractC1394c;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements Closeable {

    /* renamed from: L, reason: collision with root package name */
    public final Surface f3384L;

    /* renamed from: M, reason: collision with root package name */
    public final int f3385M;

    /* renamed from: Q, reason: collision with root package name */
    public final Size f3386Q;

    /* renamed from: X, reason: collision with root package name */
    public final float[] f3387X;

    /* renamed from: Y, reason: collision with root package name */
    public final float[] f3388Y;

    /* renamed from: Z, reason: collision with root package name */
    public InterfaceC1392a f3389Z;

    /* renamed from: a0, reason: collision with root package name */
    public Executor f3390a0;

    /* renamed from: d0, reason: collision with root package name */
    public final a0.m f3393d0;

    /* renamed from: e0, reason: collision with root package name */
    public a0.i f3394e0;

    /* renamed from: H, reason: collision with root package name */
    public final Object f3383H = new Object();

    /* renamed from: b0, reason: collision with root package name */
    public boolean f3391b0 = false;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f3392c0 = false;

    public m(Surface surface, int i6, Size size, C0018j c0018j, C0018j c0018j2) {
        float[] fArr = new float[16];
        this.f3387X = fArr;
        float[] fArr2 = new float[16];
        this.f3388Y = fArr2;
        this.f3384L = surface;
        this.f3385M = i6;
        this.f3386Q = size;
        a(fArr, new float[16], c0018j);
        a(fArr2, new float[16], c0018j2);
        this.f3393d0 = AbstractC0161a6.a(new C0036y(10, this));
    }

    public static void a(float[] fArr, float[] fArr2, C0018j c0018j) {
        Matrix.setIdentityM(fArr, 0);
        if (c0018j == null) {
            return;
        }
        Size size = c0018j.f258a;
        boolean z3 = c0018j.f262e;
        int i6 = c0018j.f261d;
        L0.b(fArr);
        L0.a(fArr, i6);
        if (z3) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        android.graphics.Matrix a6 = I.i.a(I.i.h(size), I.i.h(I.i.g(size, i6)), i6, z3);
        RectF rectF = new RectF(c0018j.f259b);
        a6.mapRect(rectF);
        float width = rectF.left / r7.getWidth();
        float height = ((r7.getHeight() - rectF.height()) - rectF.top) / r7.getHeight();
        float width2 = rectF.width() / r7.getWidth();
        float height2 = rectF.height() / r7.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, width2, height2, 1.0f);
        E e5 = c0018j.f260c;
        Matrix.setIdentityM(fArr2, 0);
        L0.b(fArr2);
        if (e5 != null) {
            AbstractC1394c.f("Camera has no transform.", e5.k());
            L0.a(fArr2, e5.a().b());
            if (e5.g()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public final Surface b(J.c cVar, InterfaceC1392a interfaceC1392a) {
        boolean z3;
        synchronized (this.f3383H) {
            this.f3390a0 = cVar;
            this.f3389Z = interfaceC1392a;
            z3 = this.f3391b0;
        }
        if (z3) {
            c();
        }
        return this.f3384L;
    }

    public final void c() {
        Executor executor;
        InterfaceC1392a interfaceC1392a;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f3383H) {
            try {
                if (this.f3390a0 != null && (interfaceC1392a = this.f3389Z) != null) {
                    if (!this.f3392c0) {
                        atomicReference.set(interfaceC1392a);
                        executor = this.f3390a0;
                        this.f3391b0 = false;
                    }
                    executor = null;
                }
                this.f3391b0 = true;
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new RunnableC0004c(this, 20, atomicReference));
            } catch (RejectedExecutionException e5) {
                x.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e5);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f3383H) {
            try {
                if (!this.f3392c0) {
                    this.f3392c0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3394e0.a(null);
    }
}
