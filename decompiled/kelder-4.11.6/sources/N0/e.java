package N0;

import B.C0007b0;
import C0.C0058o;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Handler;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e implements AutoCloseable, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: S, reason: collision with root package name */
    public MediaCodec f2527S;

    /* renamed from: T, reason: collision with root package name */
    public final C0007b0 f2528T;

    /* renamed from: U, reason: collision with root package name */
    public final Handler f2529U;

    /* renamed from: V, reason: collision with root package name */
    public final int f2530V;

    /* renamed from: W, reason: collision with root package name */
    public final int f2531W;

    /* renamed from: X, reason: collision with root package name */
    public final int f2532X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f2533Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f2534Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f2535a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f2536b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f2537c0;

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f2538d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f2539e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f2540f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f2541g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Rect f2542h0;

    /* renamed from: i0, reason: collision with root package name */
    public ByteBuffer f2543i0;
    public final d m0;

    /* renamed from: n0, reason: collision with root package name */
    public SurfaceTexture f2547n0;

    /* renamed from: o0, reason: collision with root package name */
    public C0058o f2548o0;
    public a p0;
    public final int q0;

    /* renamed from: j0, reason: collision with root package name */
    public final ArrayList f2544j0 = new ArrayList();

    /* renamed from: k0, reason: collision with root package name */
    public final ArrayList f2545k0 = new ArrayList();

    /* renamed from: l0, reason: collision with root package name */
    public final ArrayList f2546l0 = new ArrayList();

    /* renamed from: r0, reason: collision with root package name */
    public final float[] f2549r0 = new float[16];

    /* JADX WARN: Removed duplicated region for block: B:53:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(int r18, int r19, int r20, android.os.Handler r21, B.C0007b0 r22) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N0.e.<init>(int, int, int, android.os.Handler, B.b0):void");
    }

    public final void a(Bitmap bitmap) {
        if (this.f2530V != 2) {
            throw new IllegalStateException("addBitmap is only allowed in bitmap input mode");
        }
        if (this.m0.b(c(this.f2539e0) * 1000, c((this.f2539e0 + this.f2537c0) - 1))) {
            synchronized (this) {
                try {
                    C0058o c0058o = this.f2548o0;
                    if (c0058o == null) {
                        return;
                    }
                    c0058o.t();
                    a aVar = this.p0;
                    int i5 = this.q0;
                    int i6 = aVar.f2514e.f2569f;
                    GLES20.glBindTexture(i6, i5);
                    GLUtils.texImage2D(i6, 0, bitmap, 0);
                    d();
                    this.f2548o0.u();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final long c(int i5) {
        return ((i5 * 1000000) / this.f2537c0) + 132;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2544j0) {
            this.f2540f0 = true;
            this.f2544j0.notifyAll();
        }
        this.f2529U.postAtFrontOfQueue(new b(this, 1));
    }

    public final void d() {
        int i5 = this.f2533Y;
        int i6 = this.f2534Z;
        GLES20.glViewport(0, 0, i5, i6);
        for (int i7 = 0; i7 < this.f2535a0; i7++) {
            for (int i8 = 0; i8 < this.f2536b0; i8++) {
                int i9 = i8 * i5;
                int i10 = i7 * i6;
                Rect rect = this.f2541g0;
                rect.set(i9, i10, i9 + i5, i10 + i6);
                a aVar = this.p0;
                float[] fArr = g.f2563h;
                aVar.getClass();
                float f6 = rect.left;
                float f7 = aVar.f2512c;
                float f8 = f6 / f7;
                float[] fArr2 = aVar.f2510a;
                fArr2[0] = f8;
                float f9 = rect.bottom;
                float f10 = aVar.f2513d;
                float f11 = 1.0f - (f9 / f10);
                fArr2[1] = f11;
                float f12 = rect.right / f7;
                fArr2[2] = f12;
                fArr2[3] = f11;
                fArr2[4] = f8;
                float f13 = 1.0f - (rect.top / f10);
                fArr2[5] = f13;
                fArr2[6] = f12;
                fArr2[7] = f13;
                FloatBuffer floatBuffer = aVar.f2511b;
                floatBuffer.put(fArr2);
                floatBuffer.position(0);
                g gVar = aVar.f2514e;
                float[] fArr3 = g.f2562g;
                gVar.getClass();
                g.a("draw start");
                GLES20.glUseProgram(gVar.f2564a);
                g.a("glUseProgram");
                GLES20.glActiveTexture(33984);
                int i11 = gVar.f2569f;
                GLES20.glBindTexture(i11, this.q0);
                GLES20.glUniformMatrix4fv(gVar.f2565b, 1, false, fArr3, 0);
                g.a("glUniformMatrix4fv");
                GLES20.glUniformMatrix4fv(gVar.f2566c, 1, false, fArr, 0);
                g.a("glUniformMatrix4fv");
                int i12 = gVar.f2567d;
                GLES20.glEnableVertexAttribArray(i12);
                g.a("glEnableVertexAttribArray");
                GLES20.glVertexAttribPointer(gVar.f2567d, 2, 5126, false, 8, (Buffer) a.f2509f);
                g.a("glVertexAttribPointer");
                int i13 = gVar.f2568e;
                GLES20.glEnableVertexAttribArray(i13);
                g.a("glEnableVertexAttribArray");
                GLES20.glVertexAttribPointer(gVar.f2568e, 2, 5126, false, 8, (Buffer) aVar.f2511b);
                g.a("glVertexAttribPointer");
                GLES20.glDrawArrays(5, 0, 4);
                g.a("glDrawArrays");
                GLES20.glDisableVertexAttribArray(i12);
                GLES20.glDisableVertexAttribArray(i13);
                GLES20.glBindTexture(i11, 0);
                GLES20.glUseProgram(0);
                C0058o c0058o = this.f2548o0;
                int i14 = this.f2539e0;
                this.f2539e0 = i14 + 1;
                EGLExt.eglPresentationTimeANDROID((EGLDisplay) c0058o.f700S, (EGLSurface) c0058o.f702U, c(i14) * 1000);
                C0058o c0058o2 = this.f2548o0;
                EGL14.eglSwapBuffers((EGLDisplay) c0058o2.f700S, (EGLSurface) c0058o2.f702U);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0178, code lost:
    
        throw new java.lang.IllegalArgumentException("src and dst rect size are different!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N0.e.f():void");
    }

    public final void i() {
        ByteBuffer byteBuffer;
        int i5 = this.f2530V;
        if (i5 == 2) {
            d dVar = this.m0;
            synchronized (dVar) {
                try {
                    if (dVar.f2519a) {
                        if (dVar.f2520b < 0) {
                            dVar.f2520b = 0L;
                        }
                    } else if (dVar.f2522d < 0) {
                        dVar.f2522d = 0L;
                    }
                    dVar.a();
                } finally {
                }
            }
            return;
        }
        if (i5 == 0) {
            synchronized (this.f2544j0) {
                while (!this.f2540f0 && this.f2544j0.isEmpty()) {
                    try {
                        this.f2544j0.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                byteBuffer = this.f2540f0 ? null : (ByteBuffer) this.f2544j0.remove(0);
            }
            if (byteBuffer == null) {
                return;
            }
            byteBuffer.clear();
            byteBuffer.flip();
            synchronized (this.f2545k0) {
                this.f2545k0.add(byteBuffer);
            }
            this.f2529U.post(new b(this, 0));
        }
    }

    public final void k() {
        MediaCodec mediaCodec = this.f2527S;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f2527S.release();
            this.f2527S = null;
        }
        synchronized (this.f2544j0) {
            this.f2540f0 = true;
            this.f2544j0.notifyAll();
        }
        synchronized (this) {
            try {
                a aVar = this.p0;
                if (aVar != null) {
                    if (aVar.f2514e != null) {
                        aVar.f2514e = null;
                    }
                    this.p0 = null;
                }
                C0058o c0058o = this.f2548o0;
                if (c0058o != null) {
                    c0058o.v();
                    this.f2548o0 = null;
                }
                SurfaceTexture surfaceTexture = this.f2547n0;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.f2547n0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            try {
                C0058o c0058o = this.f2548o0;
                if (c0058o == null) {
                    return;
                }
                c0058o.t();
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(this.f2549r0);
                if (this.m0.b(surfaceTexture.getTimestamp(), c((this.f2539e0 + this.f2537c0) - 1))) {
                    d();
                }
                surfaceTexture.releaseTexImage();
                this.f2548o0.u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
