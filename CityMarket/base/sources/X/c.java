package X;

import W.l;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.E;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.w0;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import okhttp3.internal.http2.Http2;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9211n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9212o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final E f9213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final E f9214q;

    public c(E e10, E e11) {
        this.f9213p = e10;
        this.f9214q = e11;
    }

    @Override // W.l
    public final Y.a e(F f10, Map map) {
        Y.a aVarE = super.e(f10, map);
        this.f9211n = GLUtils.h();
        this.f9212o = GLUtils.h();
        return aVarE;
    }

    @Override // W.l
    public final void h() {
        super.h();
        this.f9211n = -1;
        this.f9212o = -1;
    }

    public final void m(long j10, Surface surface, w0 w0Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        GLUtils.d(this.f8655a, true);
        GLUtils.c(this.f8657c);
        HashMap map = this.f8656b;
        D0.f.g("The surface is not registered.", map.containsKey(surface));
        Y.f fVarB = (Y.f) map.get(surface);
        Objects.requireNonNull(fVarB);
        if (fVarB == GLUtils.f13925j) {
            fVarB = b(surface);
            if (fVarB == null) {
                return;
            } else {
                map.put(surface, fVarB);
            }
        }
        if (surface != this.f8663i) {
            f(fVarB.a());
            this.f8663i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        Y.f fVar = fVarB;
        n(fVar, w0Var, surfaceTexture, this.f9213p, this.f9211n, true);
        n(fVar, w0Var, surfaceTexture2, this.f9214q, this.f9212o, false);
        EGLExt.eglPresentationTimeANDROID(this.f8658d, fVarB.a(), j10);
        if (EGL14.eglSwapBuffers(this.f8658d, fVarB.a())) {
            return;
        }
        h0.f("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public final void n(Y.f fVar, w0 w0Var, SurfaceTexture surfaceTexture, E e10, int i10, boolean z10) {
        l(i10);
        GLES20.glViewport(0, 0, fVar.c(), fVar.b());
        GLES20.glScissor(0, 0, fVar.c(), fVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        w0Var.B(fArr2, fArr, z10);
        GLUtils.e eVar = this.f8665k;
        eVar.getClass();
        if (eVar instanceof GLUtils.f) {
            GLES20.glUniformMatrix4fv(((GLUtils.f) eVar).f13931f, 1, false, fArr2, 0);
            GLUtils.b("glUniformMatrix4fv");
        }
        int iFloatValue = (int) (e10.f13459c.f1127a.floatValue() * fVar.c());
        float fB = fVar.b();
        D0.c<Float, Float> cVar = e10.f13459c;
        Size size = new Size(iFloatValue, (int) (cVar.f1128b.floatValue() * fB));
        Size size2 = new Size(fVar.c(), fVar.b());
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (cVar.f1127a.floatValue() != 0.0f || cVar.f1128b.floatValue() != 0.0f) {
            D0.c<Float, Float> cVar2 = e10.f13458b;
            Matrix.translateM(fArr4, 0, cVar2.f1127a.floatValue() / cVar.f1127a.floatValue(), cVar2.f1128b.floatValue() / cVar.f1128b.floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(eVar.f13927b, 1, false, fArr5, 0);
        GLUtils.b("glUniformMatrix4fv");
        GLES20.glUniform1f(eVar.f13928c, e10.f13457a);
        GLUtils.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
