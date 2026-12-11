package O;

import B.AbstractC0020i;
import B.E;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import com.google.firebase.crashlytics.internal.common.IdManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f2793a = {12344};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f2794b = {12445, 13632, 12344};

    /* renamed from: c, reason: collision with root package name */
    public static final String f2795c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f2796d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f2797e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f2798f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f2799g;

    /* renamed from: h, reason: collision with root package name */
    public static final FloatBuffer f2800h;

    /* renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f2801i;
    public static final c j;

    static {
        Locale locale = Locale.US;
        f2795c = "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f2796d = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f2797e = new d(0);
        f2798f = new d(1);
        f2799g = new d(2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer.position(0);
        f2800h = asFloatBuffer;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer2.position(0);
        f2801i = asFloatBuffer2;
        j = new c(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void a(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    public static void b(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
    }

    public static void c(Thread thread) {
        v0.e.g(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    public static void d(AtomicBoolean atomicBoolean, boolean z2) {
        v0.e.g(z2 == atomicBoolean.get(), z2 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    public static void e(int i5, String str) {
        if (i5 < 0) {
            throw new IllegalStateException(AbstractC0020i.j("Unable to locate '", str, "' in program"));
        }
    }

    public static int[] f(String str, E e6) {
        int[] iArr = f2793a;
        if (e6.f77a == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f2794b;
            }
            B5.a.h("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    public static HashMap g(E e6) {
        Object hVar;
        f fVar;
        Map map = Collections.EMPTY_MAP;
        HashMap hashMap = new HashMap();
        f[] values = f.values();
        int length = values.length;
        for (int i5 = 0; i5 < length; i5++) {
            f fVar2 = values[i5];
            d dVar = (d) map.get(fVar2);
            if (dVar != null) {
                hVar = new h(e6, dVar);
            } else if (fVar2 == f.f2784U || fVar2 == (fVar = f.f2783T)) {
                hVar = new h(e6, fVar2);
            } else {
                v0.e.g(fVar2 == f.f2782S, "Unhandled input format: " + fVar2);
                if (e6.a()) {
                    hVar = new e("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
                } else {
                    d dVar2 = (d) map.get(fVar);
                    hVar = dVar2 != null ? new h(e6, dVar2) : new h(e6, fVar);
                }
            }
            Log.d("GLUtils", "Shader program for input format " + fVar2 + " created: " + hVar);
            hashMap.put(fVar2, hVar);
        }
        return hashMap;
    }

    public static int h() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i5 = iArr[0];
        GLES20.glBindTexture(36197, i5);
        b("glBindTexture " + i5);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        return i5;
    }

    public static EGLSurface i(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        a("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static String j() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return IdManager.DEFAULT_VERSION_NAME;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        group2.getClass();
        return group + "." + group2;
    }

    public static int k(int i5, String str) {
        int glCreateShader = GLES20.glCreateShader(i5);
        b("glCreateShader type=" + i5);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        B5.a.h("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(glCreateShader);
        StringBuilder g2 = AbstractC1781v.g(i5, "Could not compile shader type ", ":");
        g2.append(GLES20.glGetShaderInfoLog(glCreateShader));
        throw new IllegalStateException(g2.toString());
    }
}
