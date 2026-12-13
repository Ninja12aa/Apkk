package Y0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1513h;
import y0.RunnableC1512g;

/* loaded from: classes.dex */
public final class m extends HandlerThread implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public RunnableC1512g f7734a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f7735b;

    /* renamed from: c, reason: collision with root package name */
    public Error f7736c;

    /* renamed from: d, reason: collision with root package name */
    public RuntimeException f7737d;

    /* renamed from: e, reason: collision with root package name */
    public n f7738e;

    public final void a(int i9) {
        EGLSurface eglCreatePbufferSurface;
        this.f7734a.getClass();
        RunnableC1512g runnableC1512g = this.f7734a;
        runnableC1512g.getClass();
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC1506a.e("eglGetDisplay failed", eglGetDisplay != null);
        int[] iArr = new int[2];
        AbstractC1506a.e("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1));
        runnableC1512g.f17687c = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, RunnableC1512g.f17684t, 0, eGLConfigArr, 0, 1, iArr2, 0);
        boolean z8 = eglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
        String str = AbstractC1527v.f17731a;
        AbstractC1506a.e(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z8);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(runnableC1512g.f17687c, eGLConfig, EGL14.EGL_NO_CONTEXT, i9 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC1506a.e("eglCreateContext failed", eglCreateContext != null);
        runnableC1512g.f17688d = eglCreateContext;
        EGLDisplay eGLDisplay = runnableC1512g.f17687c;
        if (i9 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i9 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC1506a.e("eglCreatePbufferSurface failed", eglCreatePbufferSurface != null);
        }
        AbstractC1506a.e("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        runnableC1512g.f17689e = eglCreatePbufferSurface;
        int[] iArr3 = runnableC1512g.f17686b;
        GLES20.glGenTextures(1, iArr3, 0);
        AbstractC1506a.d();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        runnableC1512g.f17690f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(runnableC1512g);
        SurfaceTexture surfaceTexture2 = this.f7734a.f17690f;
        surfaceTexture2.getClass();
        this.f7738e = new n(this, surfaceTexture2, i9 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f7734a.getClass();
        RunnableC1512g runnableC1512g = this.f7734a;
        runnableC1512g.f17685a.removeCallbacks(runnableC1512g);
        try {
            SurfaceTexture surfaceTexture = runnableC1512g.f17690f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, runnableC1512g.f17686b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = runnableC1512g.f17687c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = runnableC1512g.f17687c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = runnableC1512g.f17689e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(runnableC1512g.f17687c, runnableC1512g.f17689e);
            }
            EGLContext eGLContext = runnableC1512g.f17688d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(runnableC1512g.f17687c, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = runnableC1512g.f17687c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(runnableC1512g.f17687c);
            }
            runnableC1512g.f17687c = null;
            runnableC1512g.f17688d = null;
            runnableC1512g.f17689e = null;
            runnableC1512g.f17690f = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        try {
            if (i9 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e9) {
                    AbstractC1506a.n("PlaceholderSurface", "Failed to initialize placeholder surface", e9);
                    this.f7736c = e9;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e10) {
                    AbstractC1506a.n("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f7737d = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (C1513h e11) {
                    AbstractC1506a.n("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f7737d = new IllegalStateException(e11);
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i9 == 2) {
                try {
                    b();
                    return true;
                } catch (Throwable th) {
                    try {
                        AbstractC1506a.n("PlaceholderSurface", "Failed to release placeholder surface", th);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
