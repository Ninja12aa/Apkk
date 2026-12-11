package M;

import B.AbstractC0020i;
import B.E;
import B.E0;
import C0.C0058o;
import H1.u;
import V.RunnableC0201q;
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
import c0.C0736y;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2400a;

    /* renamed from: b, reason: collision with root package name */
    public Surface f2401b;

    /* renamed from: c, reason: collision with root package name */
    public int f2402c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2403d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2404e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2405f;

    /* renamed from: g, reason: collision with root package name */
    public Object f2406g;

    /* renamed from: h, reason: collision with root package name */
    public Object f2407h;

    /* renamed from: i, reason: collision with root package name */
    public Object f2408i;
    public Object j;

    /* renamed from: k, reason: collision with root package name */
    public Object f2409k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2410l;

    /* renamed from: m, reason: collision with root package name */
    public Object f2411m;

    /* renamed from: n, reason: collision with root package name */
    public Object f2412n;

    public h() {
        this.f2400a = 0;
        this.f2403d = new AtomicBoolean(false);
        this.f2404e = new HashMap();
        this.f2406g = EGL14.EGL_NO_DISPLAY;
        this.f2407h = EGL14.EGL_NO_CONTEXT;
        this.f2408i = O.i.f2793a;
        this.f2409k = EGL14.EGL_NO_SURFACE;
        this.f2410l = Collections.EMPTY_MAP;
        this.f2411m = null;
        this.f2412n = O.f.f2782S;
        this.f2402c = -1;
    }

    public void a() {
        int j = AbstractC1781v.j(this.f2402c);
        if (j == 0 || j == 1) {
            l();
            return;
        }
        if (j == 2 || j == 3) {
            B5.a.b("VideoEncoderSession", "closeInternal in " + AbstractC0020i.v(this.f2402c) + " state");
            this.f2402c = 3;
            return;
        }
        if (j == 4) {
            B5.a.b("VideoEncoderSession", "closeInternal in RELEASED state, No-op");
            return;
        }
        throw new IllegalStateException("State " + AbstractC0020i.v(this.f2402c) + " is not handled");
    }

    public void b(E e6, C0058o c0058o) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f2406g = eglGetDisplay;
        if (Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.f2406g, iArr, 0, iArr, 1)) {
            this.f2406g = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (c0058o != null) {
            String str = iArr[0] + "." + iArr[1];
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            c0058o.f701T = str;
        }
        int i5 = e6.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.f2406g, new int[]{12324, i5, 12323, i5, 12322, i5, 12321, e6.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, e6.a() ? 64 : 4, 12610, e6.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f2406g, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, e6.a() ? 3 : 2, 12344}, 0);
        O.i.a("eglCreateContext");
        this.j = eGLConfig;
        this.f2407h = eglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext((EGLDisplay) this.f2406g, eglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public O.c c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f2406g;
            EGLConfig eGLConfig = (EGLConfig) this.j;
            Objects.requireNonNull(eGLConfig);
            EGLSurface i5 = O.i.i(eGLDisplay, eGLConfig, surface, (int[]) this.f2408i);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.f2406g;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i5, 12375, iArr, 0);
            int i6 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i5, 12374, iArr2, 0);
            Size size = new Size(i6, iArr2[0]);
            return new O.c(i5, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e6) {
            B5.a.i("OpenGlRenderer", "Failed to create EGL surface: " + e6.getMessage(), e6);
            return null;
        }
    }

    public void d() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f2406g;
        EGLConfig eGLConfig = (EGLConfig) this.j;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = O.i.f2793a;
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        O.i.a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.f2409k = eglCreatePbufferSurface;
    }

    public v0.b e(E e6) {
        O.i.d((AtomicBoolean) this.f2403d, false);
        try {
            b(e6, null);
            d();
            g((EGLSurface) this.f2409k);
            String glGetString = GLES20.glGetString(7939);
            String eglQueryString = EGL14.eglQueryString((EGLDisplay) this.f2406g, 12373);
            if (glGetString == null) {
                glGetString = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            if (eglQueryString == null) {
                eglQueryString = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            return new v0.b(glGetString, eglQueryString);
        } catch (IllegalStateException e7) {
            B5.a.i("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e7.getMessage(), e7);
            return new v0.b(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        } finally {
            i();
        }
    }

    public O.a f(E e6) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f2403d;
        O.i.d(atomicBoolean, false);
        C0058o c0058o = new C0058o();
        c0058o.f700S = IdManager.DEFAULT_VERSION_NAME;
        c0058o.f701T = IdManager.DEFAULT_VERSION_NAME;
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        c0058o.f702U = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        c0058o.f703V = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        try {
            if (e6.a()) {
                v0.b e7 = e(e6);
                String str2 = (String) e7.f12236a;
                String str3 = (String) e7.f12237b;
                if (!str2.contains("GL_EXT_YUV_target")) {
                    B5.a.h("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    e6 = E.f71d;
                }
                this.f2408i = O.i.f(str3, e6);
                c0058o.f702U = str2;
                c0058o.f703V = str3;
            }
            b(e6, c0058o);
            d();
            g((EGLSurface) this.f2409k);
            String j = O.i.j();
            if (j == null) {
                throw new NullPointerException("Null glVersion");
            }
            c0058o.f700S = j;
            this.f2410l = O.i.g(e6);
            int h6 = O.i.h();
            this.f2402c = h6;
            m(h6);
            this.f2405f = Thread.currentThread();
            atomicBoolean.set(true);
            if (((String) c0058o.f700S) == null) {
                str = " glVersion";
            }
            if (((String) c0058o.f701T) == null) {
                str = str.concat(" eglVersion");
            }
            if (str.isEmpty()) {
                return new O.a((String) c0058o.f700S, (String) c0058o.f701T, (String) c0058o.f702U, (String) c0058o.f703V);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        } catch (IllegalArgumentException e8) {
            e = e8;
            i();
            throw e;
        } catch (IllegalStateException e9) {
            e = e9;
            i();
            throw e;
        }
    }

    public void g(EGLSurface eGLSurface) {
        ((EGLDisplay) this.f2406g).getClass();
        ((EGLContext) this.f2407h).getClass();
        if (!EGL14.eglMakeCurrent((EGLDisplay) this.f2406g, eGLSurface, eGLSurface, (EGLContext) this.f2407h)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void h(Surface surface) {
        O.i.d((AtomicBoolean) this.f2403d, true);
        O.i.c((Thread) this.f2405f);
        HashMap hashMap = (HashMap) this.f2404e;
        if (hashMap.containsKey(surface)) {
            return;
        }
        hashMap.put(surface, O.i.j);
    }

    public void i() {
        Iterator it = ((Map) this.f2410l).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((O.g) it.next()).f2786a);
        }
        this.f2410l = Collections.EMPTY_MAP;
        this.f2411m = null;
        if (!Objects.equals((EGLDisplay) this.f2406g, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f2406g;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap hashMap = (HashMap) this.f2404e;
            for (O.c cVar : hashMap.values()) {
                if (!Objects.equals(cVar.f2778a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.f2406g, cVar.f2778a)) {
                    try {
                        O.i.a("eglDestroySurface");
                    } catch (IllegalStateException e6) {
                        B5.a.d("GLUtils", e6.toString(), e6);
                    }
                }
            }
            hashMap.clear();
            if (!Objects.equals((EGLSurface) this.f2409k, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.f2406g, (EGLSurface) this.f2409k);
                this.f2409k = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.f2407h, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.f2406g, (EGLContext) this.f2407h);
                this.f2407h = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f2406g);
            this.f2406g = EGL14.EGL_NO_DISPLAY;
        }
        this.j = null;
        this.f2402c = -1;
        this.f2412n = O.f.f2782S;
        this.f2401b = null;
        this.f2405f = null;
    }

    public void j(Surface surface, boolean z2) {
        if (this.f2401b == surface) {
            this.f2401b = null;
            g((EGLSurface) this.f2409k);
        }
        HashMap hashMap = (HashMap) this.f2404e;
        O.c cVar = z2 ? (O.c) hashMap.remove(surface) : (O.c) hashMap.put(surface, O.i.j);
        if (cVar == null || cVar == O.i.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.f2406g, cVar.f2778a);
        } catch (RuntimeException e6) {
            B5.a.i("OpenGlRenderer", "Failed to destroy EGL surface: " + e6.getMessage(), e6);
        }
    }

    public void k(long j, float[] fArr, Surface surface) {
        O.i.d((AtomicBoolean) this.f2403d, true);
        O.i.c((Thread) this.f2405f);
        HashMap hashMap = (HashMap) this.f2404e;
        v0.e.g(hashMap.containsKey(surface), "The surface is not registered.");
        O.c cVar = (O.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == O.i.j) {
            cVar = c(surface);
            if (cVar == null) {
                return;
            } else {
                hashMap.put(surface, cVar);
            }
        }
        Surface surface2 = this.f2401b;
        EGLSurface eGLSurface = cVar.f2778a;
        if (surface != surface2) {
            g(eGLSurface);
            this.f2401b = surface;
            int i5 = cVar.f2779b;
            int i6 = cVar.f2780c;
            GLES20.glViewport(0, 0, i5, i6);
            GLES20.glScissor(0, 0, i5, i6);
        }
        O.g gVar = (O.g) this.f2411m;
        gVar.getClass();
        if (gVar instanceof O.h) {
            GLES20.glUniformMatrix4fv(((O.h) gVar).f2791f, 1, false, fArr, 0);
            O.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        O.i.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f2406g, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f2406g, eGLSurface)) {
            return;
        }
        B5.a.h("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public void l() {
        int j = AbstractC1781v.j(this.f2402c);
        if (j == 0) {
            this.f2402c = 5;
            return;
        }
        if (j != 1 && j != 2 && j != 3) {
            if (j != 4) {
                throw new IllegalStateException("State " + AbstractC0020i.v(this.f2402c) + " is not handled");
            }
            B5.a.b("VideoEncoderSession", "terminateNow in " + AbstractC0020i.v(this.f2402c) + ", No-op");
            return;
        }
        this.f2402c = 5;
        ((androidx.concurrent.futures.k) this.f2412n).b((C0736y) this.f2406g);
        this.f2407h = null;
        if (((C0736y) this.f2406g) == null) {
            B5.a.h("VideoEncoderSession", "There's no VideoEncoder to release! Finish release completer.");
            ((androidx.concurrent.futures.k) this.f2410l).b(null);
            return;
        }
        B5.a.b("VideoEncoderSession", "VideoEncoder is releasing: " + ((C0736y) this.f2406g));
        C0736y c0736y = (C0736y) this.f2406g;
        c0736y.getClass();
        c0736y.f6502h.execute(new RunnableC0201q(c0736y, 6));
        ((C0736y) this.f2406g).f6503i.addListener(new A.b(23, this), (G.k) this.f2404e);
        this.f2406g = null;
    }

    public void m(int i5) {
        O.g gVar = (O.g) ((Map) this.f2410l).get((O.f) this.f2412n);
        if (gVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + ((O.f) this.f2412n));
        }
        if (((O.g) this.f2411m) != gVar) {
            this.f2411m = gVar;
            gVar.b();
            Log.d("OpenGlRenderer", "Using program for input format " + ((O.f) this.f2412n) + ": " + ((O.g) this.f2411m));
        }
        GLES20.glActiveTexture(33984);
        O.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, i5);
        O.i.b("glBindTexture");
    }

    public String toString() {
        switch (this.f2400a) {
            case 1:
                return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString((E0) this.f2407h, "SURFACE_REQUEST_NOT_CONFIGURED");
            default:
                return super.toString();
        }
    }

    public h(u uVar, G.k kVar, Executor executor) {
        this.f2400a = 1;
        this.f2406g = null;
        this.f2401b = null;
        this.f2407h = null;
        this.f2408i = null;
        this.j = null;
        this.f2402c = 1;
        this.f2409k = new H.n(1, new IllegalStateException("Cannot close the encoder before configuring."));
        this.f2410l = null;
        this.f2411m = new H.n(1, new IllegalStateException("Cannot close the encoder before configuring."));
        this.f2412n = null;
        this.f2403d = executor;
        this.f2404e = kVar;
        this.f2405f = uVar;
    }
}
