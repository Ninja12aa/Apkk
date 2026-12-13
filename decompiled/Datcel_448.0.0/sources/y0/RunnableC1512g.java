package y0;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* renamed from: y0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1512g implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f17684t = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17685a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17686b = new int[1];

    /* renamed from: c, reason: collision with root package name */
    public EGLDisplay f17687c;

    /* renamed from: d, reason: collision with root package name */
    public EGLContext f17688d;

    /* renamed from: e, reason: collision with root package name */
    public EGLSurface f17689e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f17690f;

    public RunnableC1512g(Handler handler) {
        this.f17685a = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f17685a.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f17690f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
