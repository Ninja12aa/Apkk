package P;

import B.E;
import E1.x;
import O3.y;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.AbstractC1394c;
import m0.C1393b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public Thread f3341c;

    /* renamed from: g, reason: collision with root package name */
    public EGLConfig f3345g;

    /* renamed from: i, reason: collision with root package name */
    public Surface f3347i;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3339a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3340b = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f3342d = EGL14.EGL_NO_DISPLAY;

    /* renamed from: e, reason: collision with root package name */
    public EGLContext f3343e = EGL14.EGL_NO_CONTEXT;

    /* renamed from: f, reason: collision with root package name */
    public int[] f3344f = R.i.f3901a;

    /* renamed from: h, reason: collision with root package name */
    public EGLSurface f3346h = EGL14.EGL_NO_SURFACE;
    public Map j = Collections.EMPTY_MAP;

    /* renamed from: k, reason: collision with root package name */
    public R.g f3348k = null;

    /* renamed from: l, reason: collision with root package name */
    public R.f f3349l = R.f.UNKNOWN;

    /* renamed from: m, reason: collision with root package name */
    public int f3350m = -1;

    public final void a(E e5, y yVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f3342d = eglGetDisplay;
        if (!Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            int i10 = 2;
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(this.f3342d, iArr, 0, iArr, 1)) {
                if (yVar != null) {
                    String str = iArr[0] + "." + iArr[1];
                    if (str != null) {
                        yVar.f3285L = str;
                    } else {
                        throw new NullPointerException("Null eglVersion");
                    }
                }
                if (e5.a()) {
                    i6 = 10;
                } else {
                    i6 = 8;
                }
                if (e5.a()) {
                    i7 = 2;
                } else {
                    i7 = 8;
                }
                if (e5.a()) {
                    i8 = 64;
                } else {
                    i8 = 4;
                }
                int i11 = i8;
                if (e5.a()) {
                    i9 = -1;
                } else {
                    i9 = 1;
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig(this.f3342d, new int[]{12324, i6, 12323, i6, 12322, i6, 12321, i7, 12325, 0, 12326, 0, 12352, i11, 12610, i9, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    if (e5.a()) {
                        i10 = 3;
                    }
                    EGLContext eglCreateContext = EGL14.eglCreateContext(this.f3342d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, i10, 12344}, 0);
                    R.i.a("eglCreateContext");
                    this.f3345g = eGLConfig;
                    this.f3343e = eglCreateContext;
                    int[] iArr2 = new int[1];
                    EGL14.eglQueryContext(this.f3342d, eglCreateContext, 12440, iArr2, 0);
                    Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
                    return;
                }
                throw new IllegalStateException("Unable to find a suitable EGLConfig");
            }
            this.f3342d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        throw new IllegalStateException("Unable to get EGL14 display");
    }

    public final R.c b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f3342d;
            EGLConfig eGLConfig = this.f3345g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface i6 = R.i.i(eGLDisplay, eGLConfig, surface, this.f3344f);
            EGLDisplay eGLDisplay2 = this.f3342d;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i6, 12375, iArr, 0);
            int i7 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i6, 12374, iArr2, 0);
            Size size = new Size(i7, iArr2[0]);
            return new R.c(i6, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e5) {
            x.n("OpenGlRenderer", "Failed to create EGL surface: " + e5.getMessage(), e5);
            return null;
        }
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.f3342d;
        EGLConfig eGLConfig = this.f3345g;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = R.i.f3901a;
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        R.i.a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            this.f3346h = eglCreatePbufferSurface;
            return;
        }
        throw new IllegalStateException("surface was null");
    }

    public final C1393b d(E e5) {
        R.i.d(this.f3339a, false);
        try {
            a(e5, null);
            c();
            f(this.f3346h);
            String glGetString = GLES20.glGetString(7939);
            String eglQueryString = EGL14.eglQueryString(this.f3342d, 12373);
            if (glGetString == null) {
                glGetString = "";
            }
            if (eglQueryString == null) {
                eglQueryString = "";
            }
            return new C1393b(glGetString, eglQueryString);
        } catch (IllegalStateException e6) {
            x.n("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e6.getMessage(), e6);
            return new C1393b("", "");
        } finally {
            h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, O3.y] */
    public R.a e(E e5) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = this.f3339a;
        R.i.d(atomicBoolean, false);
        ?? obj = new Object();
        obj.f3284H = "0.0";
        obj.f3285L = "0.0";
        String str = "";
        obj.f3286M = "";
        obj.f3287Q = "";
        try {
            if (e5.a()) {
                C1393b d6 = d(e5);
                String str2 = (String) d6.f11702a;
                String str3 = (String) d6.f11703b;
                if (!str2.contains("GL_EXT_YUV_target")) {
                    x.m("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    e5 = E.f107d;
                }
                this.f3344f = R.i.f(str3, e5);
                obj.f3286M = str2;
                obj.f3287Q = str3;
            }
            a(e5, obj);
            c();
            f(this.f3346h);
            String j = R.i.j();
            if (j != null) {
                obj.f3284H = j;
                this.j = R.i.g(e5);
                int h6 = R.i.h();
                this.f3350m = h6;
                k(h6);
                this.f3341c = Thread.currentThread();
                atomicBoolean.set(true);
                if (((String) obj.f3284H) == null) {
                    str = " glVersion";
                }
                if (((String) obj.f3285L) == null) {
                    str = str.concat(" eglVersion");
                }
                if (str.isEmpty()) {
                    return new R.a((String) obj.f3284H, (String) obj.f3285L, (String) obj.f3286M, (String) obj.f3287Q);
                }
                throw new IllegalStateException("Missing required properties:".concat(str));
            }
            throw new NullPointerException("Null glVersion");
        } catch (IllegalArgumentException e6) {
            e = e6;
            h();
            throw e;
        } catch (IllegalStateException e7) {
            e = e7;
            h();
            throw e;
        }
    }

    public final void f(EGLSurface eGLSurface) {
        this.f3342d.getClass();
        this.f3343e.getClass();
        if (EGL14.eglMakeCurrent(this.f3342d, eGLSurface, eGLSurface, this.f3343e)) {
        } else {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public final void g(Surface surface) {
        R.i.d(this.f3339a, true);
        R.i.c(this.f3341c);
        HashMap hashMap = this.f3340b;
        if (!hashMap.containsKey(surface)) {
            hashMap.put(surface, R.i.j);
        }
    }

    public final void h() {
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((R.g) it.next()).f3894a);
        }
        this.j = Collections.EMPTY_MAP;
        this.f3348k = null;
        if (!Objects.equals(this.f3342d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f3342d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap hashMap = this.f3340b;
            for (R.c cVar : hashMap.values()) {
                if (!Objects.equals(cVar.f3890a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f3342d, cVar.f3890a)) {
                    try {
                        R.i.a("eglDestroySurface");
                    } catch (IllegalStateException e5) {
                        x.d("GLUtils", e5.toString(), e5);
                    }
                }
            }
            hashMap.clear();
            if (!Objects.equals(this.f3346h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f3342d, this.f3346h);
                this.f3346h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f3343e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f3342d, this.f3343e);
                this.f3343e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f3342d);
            this.f3342d = EGL14.EGL_NO_DISPLAY;
        }
        this.f3345g = null;
        this.f3350m = -1;
        this.f3349l = R.f.UNKNOWN;
        this.f3347i = null;
        this.f3341c = null;
    }

    public final void i(Surface surface, boolean z3) {
        R.c cVar;
        if (this.f3347i == surface) {
            this.f3347i = null;
            f(this.f3346h);
        }
        HashMap hashMap = this.f3340b;
        if (z3) {
            cVar = (R.c) hashMap.remove(surface);
        } else {
            cVar = (R.c) hashMap.put(surface, R.i.j);
        }
        if (cVar != null && cVar != R.i.j) {
            try {
                EGL14.eglDestroySurface(this.f3342d, cVar.f3890a);
            } catch (RuntimeException e5) {
                x.n("OpenGlRenderer", "Failed to destroy EGL surface: " + e5.getMessage(), e5);
            }
        }
    }

    public final void j(long j, float[] fArr, Surface surface) {
        R.i.d(this.f3339a, true);
        R.i.c(this.f3341c);
        HashMap hashMap = this.f3340b;
        AbstractC1394c.f("The surface is not registered.", hashMap.containsKey(surface));
        R.c cVar = (R.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == R.i.j) {
            cVar = b(surface);
            if (cVar != null) {
                hashMap.put(surface, cVar);
            } else {
                return;
            }
        }
        int i6 = cVar.f3892c;
        int i7 = cVar.f3891b;
        EGLSurface eGLSurface = cVar.f3890a;
        if (surface != this.f3347i) {
            f(eGLSurface);
            this.f3347i = surface;
            GLES20.glViewport(0, 0, i7, i6);
            GLES20.glScissor(0, 0, i7, i6);
        }
        R.g gVar = this.f3348k;
        gVar.getClass();
        if (gVar instanceof R.h) {
            GLES20.glUniformMatrix4fv(((R.h) gVar).f3899f, 1, false, fArr, 0);
            R.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        R.i.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f3342d, eGLSurface, j);
        if (!EGL14.eglSwapBuffers(this.f3342d, eGLSurface)) {
            x.m("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            i(surface, false);
        }
    }

    public final void k(int i6) {
        R.g gVar = (R.g) this.j.get(this.f3349l);
        if (gVar != null) {
            if (this.f3348k != gVar) {
                this.f3348k = gVar;
                gVar.b();
                Log.d("OpenGlRenderer", "Using program for input format " + this.f3349l + ": " + this.f3348k);
            }
            GLES20.glActiveTexture(33984);
            R.i.b("glActiveTexture");
            GLES20.glBindTexture(36197, i6);
            R.i.b("glBindTexture");
            return;
        }
        throw new IllegalStateException("Unable to configure program for input format: " + this.f3349l);
    }
}
