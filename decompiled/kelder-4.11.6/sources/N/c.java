package N;

import B.E;
import B.l0;
import M.h;
import M.o;
import O.g;
import O.i;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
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
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: o, reason: collision with root package name */
    public int f2485o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f2486p = -1;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f2487q;

    /* renamed from: r, reason: collision with root package name */
    public final l0 f2488r;

    public c(l0 l0Var, l0 l0Var2) {
        this.f2487q = l0Var;
        this.f2488r = l0Var2;
    }

    @Override // M.h
    public final O.a f(E e6) {
        Map map = Collections.EMPTY_MAP;
        O.a f6 = super.f(e6);
        this.f2485o = i.h();
        this.f2486p = i.h();
        return f6;
    }

    public final void n(long j, Surface surface, o oVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        i.d((AtomicBoolean) this.f2403d, true);
        i.c((Thread) this.f2405f);
        HashMap hashMap = (HashMap) this.f2404e;
        v0.e.g(hashMap.containsKey(surface), "The surface is not registered.");
        O.c cVar = (O.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == i.j) {
            cVar = c(surface);
            if (cVar == null) {
                return;
            } else {
                hashMap.put(surface, cVar);
            }
        }
        O.c cVar2 = cVar;
        Surface surface2 = this.f2401b;
        EGLSurface eGLSurface = cVar2.f2778a;
        if (surface != surface2) {
            g(eGLSurface);
            this.f2401b = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        o(cVar2, oVar, surfaceTexture, this.f2487q, this.f2485o);
        o(cVar2, oVar, surfaceTexture2, this.f2488r, this.f2486p);
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f2406g, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f2406g, eGLSurface)) {
            return;
        }
        B5.a.h("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public final void o(O.c cVar, o oVar, SurfaceTexture surfaceTexture, l0 l0Var, int i5) {
        m(i5);
        int i6 = cVar.f2779b;
        int i7 = cVar.f2780c;
        GLES20.glViewport(0, 0, i6, i7);
        GLES20.glScissor(0, 0, i6, i7);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, oVar.f2447W, 0);
        g gVar = (g) this.f2411m;
        gVar.getClass();
        if (gVar instanceof O.h) {
            GLES20.glUniformMatrix4fv(((O.h) gVar).f2791f, 1, false, fArr2, 0);
            i.b("glUniformMatrix4fv");
        }
        l0Var.getClass();
        Size size = new Size((int) (i6 * 1.0f), (int) (i7 * 1.0f));
        Size size2 = new Size(i6, i7);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArr4, 0, 0.0f, 0.0f, 0.0f);
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(gVar.f2787b, 1, false, fArr5, 0);
        i.b("glUniformMatrix4fv");
        GLES20.glUniform1f(gVar.f2788c, 1.0f);
        i.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        i.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
