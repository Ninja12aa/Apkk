package androidx.camera.core.processing.util;

import B.l;
import W.n;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class GLUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f13916a = {12344};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f13917b = {12445, 13632, 12344};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f13918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f13919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f13920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f13921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f13922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FloatBuffer f13923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f13924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Y.c f13925j;

    public enum InputFormat {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    public class a implements n {
        @Override // W.n
        public final String a() {
            Locale locale = Locale.US;
            return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(sTexture, vTextureCoord);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n";
        }
    }

    public class b implements n {
        @Override // W.n
        public final String a() {
            Locale locale = Locale.US;
            return "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\nuniform float uAlphaScale;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(sTexture, vTextureCoord);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}";
        }
    }

    public class c implements n {
        @Override // W.n
        public final String a() {
            Locale locale = Locale.US;
            return "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT sTexture;\nuniform float uAlphaScale;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(sTexture, vTextureCoord).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}";
        }
    }

    public static class d extends e {
        public d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13927b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13928c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13929d = -1;

        /* JADX WARN: Code duplicated, block: B:32:0x0075  */
        /* JADX WARN: Code duplicated, block: B:34:0x007a  */
        /* JADX WARN: Code duplicated, block: B:36:0x007f  */
        public e(String str, String str2) throws Throwable {
            int iK;
            int iK2;
            int iGlCreateProgram;
            try {
                iK = GLUtils.k(35633, str);
                try {
                    iK2 = GLUtils.k(35632, str2);
                    try {
                        iGlCreateProgram = GLES20.glCreateProgram();
                        try {
                            GLUtils.b("glCreateProgram");
                            GLES20.glAttachShader(iGlCreateProgram, iK);
                            GLUtils.b("glAttachShader");
                            GLES20.glAttachShader(iGlCreateProgram, iK2);
                            GLUtils.b("glAttachShader");
                            GLES20.glLinkProgram(iGlCreateProgram);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                            if (iArr[0] == 1) {
                                this.f13926a = iGlCreateProgram;
                                a();
                            } else {
                                throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            if (iK != -1) {
                                GLES20.glDeleteShader(iK);
                            }
                            if (iK2 != -1) {
                                GLES20.glDeleteShader(iK2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        } catch (IllegalStateException e11) {
                            e = e11;
                            if (iK != -1) {
                                GLES20.glDeleteShader(iK);
                            }
                            if (iK2 != -1) {
                                GLES20.glDeleteShader(iK2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        }
                    } catch (IllegalArgumentException | IllegalStateException e12) {
                        e = e12;
                        iGlCreateProgram = -1;
                    }
                } catch (IllegalArgumentException | IllegalStateException e13) {
                    e = e13;
                    iK2 = -1;
                    iGlCreateProgram = iK2;
                    if (iK != -1) {
                        GLES20.glDeleteShader(iK);
                    }
                    if (iK2 != -1) {
                        GLES20.glDeleteShader(iK2);
                    }
                    if (iGlCreateProgram != -1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                    }
                    throw e;
                }
            } catch (IllegalArgumentException | IllegalStateException e14) {
                e = e14;
                iK = -1;
                iK2 = -1;
            }
        }

        public final void a() {
            int i10 = this.f13926a;
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(i10, "aPosition");
            this.f13929d = iGlGetAttribLocation;
            GLUtils.e(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(i10, "uTransMatrix");
            this.f13927b = iGlGetUniformLocation;
            GLUtils.e(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i10, "uAlphaScale");
            this.f13928c = iGlGetUniformLocation2;
            GLUtils.e(iGlGetUniformLocation2, "uAlphaScale");
        }

        public void b() {
            GLES20.glUseProgram(this.f13926a);
            GLUtils.b("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f13929d);
            GLUtils.b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f13929d, 2, 5126, false, 0, (Buffer) GLUtils.f13923h);
            GLUtils.b("glVertexAttribPointer");
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            GLES20.glUniformMatrix4fv(this.f13927b, 1, false, fArr, 0);
            GLUtils.b("glUniformMatrix4fv");
            GLES20.glUniform1f(this.f13928c, 1.0f);
            GLUtils.b("glUniform1f");
        }
    }

    public static class f extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f13930e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13931f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f13932g;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(F f10, n nVar) {
            String str = f10.a() ? GLUtils.f13919d : GLUtils.f13918c;
            try {
                String strA = nVar.a();
                if (strA == null || !strA.contains("vTextureCoord") || !strA.contains("sTexture")) {
                    throw new IllegalArgumentException("Invalid fragment shader");
                }
                super(str, strA);
                this.f13930e = -1;
                this.f13931f = -1;
                this.f13932g = -1;
                a();
                int i10 = this.f13926a;
                int iGlGetUniformLocation = GLES20.glGetUniformLocation(i10, "sTexture");
                this.f13930e = iGlGetUniformLocation;
                GLUtils.e(iGlGetUniformLocation, "sTexture");
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(i10, "aTextureCoord");
                this.f13932g = iGlGetAttribLocation;
                GLUtils.e(iGlGetAttribLocation, "aTextureCoord");
                int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i10, "uTexMatrix");
                this.f13931f = iGlGetUniformLocation2;
                GLUtils.e(iGlGetUniformLocation2, "uTexMatrix");
            } catch (Throwable th) {
                if (!(th instanceof IllegalArgumentException)) {
                    throw new IllegalArgumentException("Unable retrieve fragment shader source", th);
                }
                throw th;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(F f10, InputFormat inputFormat) {
            n nVar;
            if (f10.a()) {
                D0.f.a("No default sampler shader available for" + inputFormat, inputFormat != InputFormat.UNKNOWN);
                nVar = inputFormat == InputFormat.YUV ? GLUtils.f13922g : GLUtils.f13921f;
            } else {
                nVar = GLUtils.f13920e;
            }
            this(f10, nVar);
        }

        @Override // androidx.camera.core.processing.util.GLUtils.e
        public final void b() {
            super.b();
            GLES20.glUniform1i(this.f13930e, 0);
            GLES20.glEnableVertexAttribArray(this.f13932g);
            GLUtils.b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f13932g, 2, 5126, false, 0, (Buffer) GLUtils.f13924i);
            GLUtils.b("glVertexAttribPointer");
        }
    }

    static {
        Locale locale = Locale.US;
        f13918c = "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f13919d = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f13920e = new a();
        f13921f = new b();
        f13922g = new c();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        f13923h = floatBufferAsFloatBuffer;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer2.position(0);
        f13924i = floatBufferAsFloatBuffer2;
        f13925j = new Y.c(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    private GLUtils() {
    }

    public static void a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sbL = l.l(str, ": EGL error: 0x");
        sbL.append(Integer.toHexString(iEglGetError));
        throw new IllegalStateException(sbL.toString());
    }

    public static void b(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sbL = l.l(str, ": GL error 0x");
        sbL.append(Integer.toHexString(iGlGetError));
        throw new IllegalStateException(sbL.toString());
    }

    public static void c(Thread thread) {
        D0.f.g("Method call must be called on the GL thread.", thread == Thread.currentThread());
    }

    public static void d(AtomicBoolean atomicBoolean, boolean z10) {
        D0.f.g(z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized", z10 == atomicBoolean.get());
    }

    public static void e(int i10, String str) {
        if (i10 < 0) {
            throw new IllegalStateException(android.support.v4.media.session.c.k("Unable to locate '", str, "' in program"));
        }
    }

    public static int[] f(String str, F f10) {
        int[] iArr = f13916a;
        if (f10.f13468a != 3) {
            return iArr;
        }
        if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
            return f13917b;
        }
        h0.f("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        return iArr;
    }

    public static HashMap g(F f10, Map map) {
        Object fVar;
        InputFormat inputFormat;
        HashMap map2 = new HashMap();
        InputFormat[] inputFormatArrValues = InputFormat.values();
        int length = inputFormatArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            InputFormat inputFormat2 = inputFormatArrValues[i10];
            n nVar = (n) map.get(inputFormat2);
            if (nVar != null) {
                fVar = new f(f10, nVar);
            } else if (inputFormat2 == InputFormat.YUV || inputFormat2 == (inputFormat = InputFormat.DEFAULT)) {
                fVar = new f(f10, inputFormat2);
            } else {
                D0.f.g("Unhandled input format: " + inputFormat2, inputFormat2 == InputFormat.UNKNOWN);
                if (f10.a()) {
                    fVar = new d();
                } else {
                    n nVar2 = (n) map.get(inputFormat);
                    fVar = nVar2 != null ? new f(f10, nVar2) : new f(f10, inputFormat);
                }
            }
            Log.d("GLUtils", "Shader program for input format " + inputFormat2 + " created: " + fVar);
            map2.put(inputFormat2, fVar);
        }
        return map2;
    }

    public static int h() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        b("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        return i10;
    }

    public static EGLSurface i(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static String j() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return "0.0";
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        return Dc.a.l(strGroup, ".", strGroup2);
    }

    public static int k(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        b("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        h0.f("GLUtils", "Could not compile shader: " + str);
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + strGlGetShaderInfoLog);
    }
}
