package M;

import B.C0023k;
import B.J;
import B.RunnableC0008c;
import D.F;
import F.s;
import X2.AbstractC0288n;
import X2.K3;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class o implements Closeable {

    /* renamed from: T, reason: collision with root package name */
    public final Surface f2444T;

    /* renamed from: U, reason: collision with root package name */
    public final int f2445U;

    /* renamed from: V, reason: collision with root package name */
    public final Size f2446V;

    /* renamed from: W, reason: collision with root package name */
    public final float[] f2447W;

    /* renamed from: X, reason: collision with root package name */
    public v0.a f2448X;

    /* renamed from: Y, reason: collision with root package name */
    public G.e f2449Y;

    /* renamed from: b0, reason: collision with root package name */
    public final androidx.concurrent.futures.n f2452b0;

    /* renamed from: c0, reason: collision with root package name */
    public androidx.concurrent.futures.k f2453c0;

    /* renamed from: S, reason: collision with root package name */
    public final Object f2443S = new Object();

    /* renamed from: Z, reason: collision with root package name */
    public boolean f2450Z = false;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f2451a0 = false;

    public o(Surface surface, int i5, Size size, C0023k c0023k, C0023k c0023k2) {
        float[] fArr = new float[16];
        this.f2447W = fArr;
        this.f2444T = surface;
        this.f2445U = i5;
        this.f2446V = size;
        a(fArr, new float[16], c0023k);
        a(new float[16], new float[16], c0023k2);
        this.f2452b0 = K3.a(new J(11, this));
    }

    public static void a(float[] fArr, float[] fArr2, C0023k c0023k) {
        Matrix.setIdentityM(fArr, 0);
        if (c0023k == null) {
            return;
        }
        AbstractC0288n.b(fArr);
        int i5 = c0023k.f226d;
        AbstractC0288n.a(fArr, i5);
        boolean z2 = c0023k.f227e;
        if (z2) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size g2 = s.g(c0023k.f223a, i5);
        float f6 = 0;
        android.graphics.Matrix a3 = s.a(new RectF(f6, f6, r6.getWidth(), r6.getHeight()), new RectF(f6, f6, g2.getWidth(), g2.getHeight()), i5, z2);
        RectF rectF = new RectF(c0023k.f224b);
        a3.mapRect(rectF);
        float width = rectF.left / g2.getWidth();
        float height = ((g2.getHeight() - rectF.height()) - rectF.top) / g2.getHeight();
        float width2 = rectF.width() / g2.getWidth();
        float height2 = rectF.height() / g2.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, width2, height2, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
        AbstractC0288n.b(fArr2);
        F f7 = c0023k.f225c;
        if (f7 != null) {
            v0.e.g(f7.i(), "Camera has no transform.");
            AbstractC0288n.a(fArr2, f7.k().b());
            if (f7.k().c() == 0) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public final Surface c(G.e eVar, v0.a aVar) {
        boolean z2;
        synchronized (this.f2443S) {
            this.f2449Y = eVar;
            this.f2448X = aVar;
            z2 = this.f2450Z;
        }
        if (z2) {
            d();
        }
        return this.f2444T;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2443S) {
            try {
                if (!this.f2451a0) {
                    this.f2451a0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2453c0.b(null);
    }

    public final void d() {
        G.e eVar;
        v0.a aVar;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f2443S) {
            try {
                if (this.f2449Y != null && (aVar = this.f2448X) != null) {
                    if (!this.f2451a0) {
                        atomicReference.set(aVar);
                        eVar = this.f2449Y;
                        this.f2450Z = false;
                    }
                    eVar = null;
                }
                this.f2450Z = true;
                eVar = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eVar != null) {
            try {
                eVar.execute(new RunnableC0008c(23, this, atomicReference));
            } catch (RejectedExecutionException e6) {
                String g2 = B5.a.g("SurfaceOutputImpl");
                if (B5.a.f(3, g2)) {
                    Log.d(g2, "Processor executor closed. Close request not posted.", e6);
                }
            }
        }
    }
}
