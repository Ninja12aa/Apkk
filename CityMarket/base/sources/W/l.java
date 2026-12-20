package W;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import androidx.camera.core.processing.util.GLUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f8657c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EGLConfig f8661g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f8663i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f8655a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f8656b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EGLDisplay f8658d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EGLContext f8659e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f8660f = GLUtils.f13916a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EGLSurface f8662h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<GLUtils.InputFormat, GLUtils.e> f8664j = Collections.emptyMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public GLUtils.e f8665k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GLUtils.InputFormat f8666l = GLUtils.InputFormat.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8667m = -1;

    public final void a(F f10, Y.a.b bVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f8658d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f8658d, iArr, 0, iArr, 1)) {
            this.f8658d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (bVar != null) {
            String str = iArr[0] + "." + iArr[1];
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            bVar.f9859b = str;
        }
        int i10 = f10.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f8658d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, f10.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, f10.a() ? 64 : 4, 12610, f10.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f8658d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, f10.a() ? 3 : 2, 12344}, 0);
        GLUtils.a("eglCreateContext");
        this.f8661g = eGLConfig;
        this.f8659e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f8658d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public final Y.c b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f8658d;
            EGLConfig eGLConfig = this.f8661g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = GLUtils.i(eGLDisplay, eGLConfig, surface, this.f8660f);
            EGLDisplay eGLDisplay2 = this.f8658d;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i10 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i10, iArr2[0]);
            return new Y.c(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            h0.g("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.f8658d;
        EGLConfig eGLConfig = this.f8661g;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = GLUtils.f13916a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        GLUtils.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.f8662h = eGLSurfaceEglCreatePbufferSurface;
    }

    public final D0.c<String, String> d(F f10) {
        GLUtils.d(this.f8655a, false);
        try {
            a(f10, null);
            c();
            f(this.f8662h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f8658d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new D0.c<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            h0.g("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new D0.c<>("", "");
        } finally {
            i();
        }
    }

    public Y.a e(F f10, Map map) {
        AtomicBoolean atomicBoolean = this.f8655a;
        GLUtils.d(atomicBoolean, false);
        Y.a.b bVar = new Y.a.b();
        bVar.f9858a = "0.0";
        bVar.f9859b = "0.0";
        bVar.f9860c = "";
        bVar.f9861d = "";
        try {
            if (f10.a()) {
                D0.c<String, String> cVarD = d(f10);
                String str = cVarD.f1127a;
                str.getClass();
                String str2 = cVarD.f1128b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    h0.f("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    f10 = F.f13462d;
                }
                this.f8660f = GLUtils.f(str2, f10);
                bVar.f9860c = str;
                bVar.f9861d = str2;
            }
            a(f10, bVar);
            c();
            f(this.f8662h);
            String strJ = GLUtils.j();
            if (strJ == null) {
                throw new NullPointerException("Null glVersion");
            }
            bVar.f9858a = strJ;
            this.f8664j = GLUtils.g(f10, map);
            int iH = GLUtils.h();
            this.f8667m = iH;
            l(iH);
            this.f8657c = Thread.currentThread();
            atomicBoolean.set(true);
            String strL = bVar.f9858a == null ? " glVersion" : "";
            if (bVar.f9859b == null) {
                strL = strL.concat(" eglVersion");
            }
            if (bVar.f9860c == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " glExtensions");
            }
            if (bVar.f9861d == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " eglExtensions");
            }
            if (strL.isEmpty()) {
                return new Y.a(bVar.f9858a, bVar.f9859b, bVar.f9860c, bVar.f9861d);
            }
            throw new IllegalStateException("Missing required properties:".concat(strL));
        } catch (IllegalArgumentException e10) {
            e = e10;
            i();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            i();
            throw e;
        }
    }

    public final void f(EGLSurface eGLSurface) {
        this.f8658d.getClass();
        this.f8659e.getClass();
        if (!EGL14.eglMakeCurrent(this.f8658d, eGLSurface, eGLSurface, this.f8659e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public final void g(Surface surface) {
        GLUtils.d(this.f8655a, true);
        GLUtils.c(this.f8657c);
        HashMap map = this.f8656b;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, GLUtils.f13925j);
    }

    public void h() {
        if (this.f8655a.getAndSet(false)) {
            GLUtils.c(this.f8657c);
            i();
        }
    }

    public final void i() {
        Iterator<GLUtils.e> it = this.f8664j.values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(it.next().f13926a);
        }
        this.f8664j = Collections.emptyMap();
        this.f8665k = null;
        if (!Objects.equals(this.f8658d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f8658d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = this.f8656b;
            for (Y.f fVar : map.values()) {
                if (!Objects.equals(fVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f8658d, fVar.a())) {
                    try {
                        GLUtils.a("eglDestroySurface");
                    } catch (IllegalStateException e10) {
                        h0.c("GLUtils", e10.toString(), e10);
                    }
                }
            }
            map.clear();
            if (!Objects.equals(this.f8662h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f8658d, this.f8662h);
                this.f8662h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f8659e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f8658d, this.f8659e);
                this.f8659e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f8658d);
            this.f8658d = EGL14.EGL_NO_DISPLAY;
        }
        this.f8661g = null;
        this.f8667m = -1;
        this.f8666l = GLUtils.InputFormat.UNKNOWN;
        this.f8663i = null;
        this.f8657c = null;
    }

    public final void j(Surface surface, boolean z10) {
        if (this.f8663i == surface) {
            this.f8663i = null;
            f(this.f8662h);
        }
        HashMap map = this.f8656b;
        Y.f fVar = z10 ? (Y.f) map.remove(surface) : (Y.f) map.put(surface, GLUtils.f13925j);
        if (fVar == null || fVar == GLUtils.f13925j) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f8658d, fVar.a());
        } catch (RuntimeException e10) {
            h0.g("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public final void k(long j10, float[] fArr, Surface surface) {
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
            GLES20.glViewport(0, 0, fVarB.c(), fVarB.b());
            GLES20.glScissor(0, 0, fVarB.c(), fVarB.b());
        }
        GLUtils.e eVar = this.f8665k;
        eVar.getClass();
        if (eVar instanceof GLUtils.f) {
            GLES20.glUniformMatrix4fv(((GLUtils.f) eVar).f13931f, 1, false, fArr, 0);
            GLUtils.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f8658d, fVarB.a(), j10);
        if (EGL14.eglSwapBuffers(this.f8658d, fVarB.a())) {
            return;
        }
        h0.f("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public final void l(int i10) {
        GLUtils.e eVar = this.f8664j.get(this.f8666l);
        if (eVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f8666l);
        }
        if (this.f8665k != eVar) {
            this.f8665k = eVar;
            eVar.b();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f8666l + ": " + this.f8665k);
        }
        GLES20.glActiveTexture(33984);
        GLUtils.b("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        GLUtils.b("glBindTexture");
    }
}
