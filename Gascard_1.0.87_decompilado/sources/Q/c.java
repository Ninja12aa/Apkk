package Q;

import B.D;
import B.E;
import E1.x;
import P.m;
import R.g;
import R.h;
import R.i;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import m0.AbstractC1394c;
import m0.C1393b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends P.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3835n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f3836o = -1;

    /* renamed from: p, reason: collision with root package name */
    public final D f3837p;

    /* renamed from: q, reason: collision with root package name */
    public final D f3838q;

    public c(D d6, D d7) {
        this.f3837p = d6;
        this.f3838q = d7;
    }

    @Override // P.e
    public final R.a e(E e5) {
        Map map = Collections.EMPTY_MAP;
        R.a e6 = super.e(e5);
        this.f3835n = i.h();
        this.f3836o = i.h();
        return e6;
    }

    public final void l(long j, Surface surface, m mVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        i.d(this.f3339a, true);
        i.c(this.f3341c);
        HashMap hashMap = this.f3340b;
        AbstractC1394c.f("The surface is not registered.", hashMap.containsKey(surface));
        R.c cVar = (R.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == i.j) {
            cVar = b(surface);
            if (cVar != null) {
                hashMap.put(surface, cVar);
            } else {
                return;
            }
        }
        R.c cVar2 = cVar;
        EGLSurface eGLSurface = cVar2.f3890a;
        if (surface != this.f3347i) {
            f(eGLSurface);
            this.f3347i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        m(cVar2, mVar, surfaceTexture, this.f3837p, this.f3835n, true);
        m(cVar2, mVar, surfaceTexture2, this.f3838q, this.f3836o, false);
        EGLExt.eglPresentationTimeANDROID(this.f3342d, eGLSurface, j);
        if (!EGL14.eglSwapBuffers(this.f3342d, eGLSurface)) {
            x.m("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            i(surface, false);
        }
    }

    public final void m(R.c cVar, m mVar, SurfaceTexture surfaceTexture, D d6, int i6, boolean z3) {
        float[] fArr;
        k(i6);
        int i7 = cVar.f3891b;
        int i8 = cVar.f3892c;
        GLES20.glViewport(0, 0, i7, i8);
        GLES20.glScissor(0, 0, i7, i8);
        float[] fArr2 = new float[16];
        surfaceTexture.getTransformMatrix(fArr2);
        float[] fArr3 = new float[16];
        if (z3) {
            fArr = mVar.f3387X;
        } else {
            fArr = mVar.f3388Y;
        }
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, fArr, 0);
        g gVar = this.f3348k;
        gVar.getClass();
        if (gVar instanceof h) {
            GLES20.glUniformMatrix4fv(((h) gVar).f3899f, 1, false, fArr3, 0);
            i.b("glUniformMatrix4fv");
        }
        C1393b c1393b = (C1393b) d6.f102M;
        Object obj = c1393b.f11702a;
        Object obj2 = c1393b.f11703b;
        Size size = new Size((int) (((Float) c1393b.f11702a).floatValue() * i7), (int) (((Float) obj2).floatValue() * i8));
        Size size2 = new Size(i7, i8);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        float[] fArr6 = new float[16];
        Matrix.setIdentityM(fArr6, 0);
        Matrix.scaleM(fArr4, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        C1393b c1393b2 = (C1393b) d6.f101L;
        if (((Float) obj).floatValue() != 0.0f || ((Float) obj2).floatValue() != 0.0f) {
            Matrix.translateM(fArr5, 0, ((Float) c1393b2.f11702a).floatValue() / ((Float) obj).floatValue(), ((Float) c1393b2.f11703b).floatValue() / ((Float) obj2).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr6, 0, fArr4, 0, fArr5, 0);
        GLES20.glUniformMatrix4fv(gVar.f3895b, 1, false, fArr6, 0);
        i.b("glUniformMatrix4fv");
        GLES20.glUniform1f(gVar.f3896c, 1.0f);
        i.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        i.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
