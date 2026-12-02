package R;

import B.E;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.util.Locale;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: e, reason: collision with root package name */
    public final int f3898e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3899f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3900g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(E e5, d dVar) {
        super(r3, r4);
        String str;
        String str2 = e5.a() ? i.f3904d : i.f3903c;
        try {
            switch (dVar.f3893a) {
                case 0:
                    Locale locale = Locale.US;
                    str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(sTexture, vTextureCoord);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n";
                    break;
                case 1:
                    Locale locale2 = Locale.US;
                    str = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\nuniform float uAlphaScale;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(sTexture, vTextureCoord);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}";
                    break;
                default:
                    Locale locale3 = Locale.US;
                    str = "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT sTexture;\nuniform float uAlphaScale;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(sTexture, vTextureCoord).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}";
                    break;
            }
            if (str.contains("vTextureCoord") && str.contains("sTexture")) {
                this.f3898e = -1;
                this.f3899f = -1;
                this.f3900g = -1;
                a();
                int i6 = this.f3894a;
                int glGetUniformLocation = GLES20.glGetUniformLocation(i6, "sTexture");
                this.f3898e = glGetUniformLocation;
                i.e(glGetUniformLocation, "sTexture");
                int glGetAttribLocation = GLES20.glGetAttribLocation(i6, "aTextureCoord");
                this.f3900g = glGetAttribLocation;
                i.e(glGetAttribLocation, "aTextureCoord");
                int glGetUniformLocation2 = GLES20.glGetUniformLocation(i6, "uTexMatrix");
                this.f3899f = glGetUniformLocation2;
                i.e(glGetUniformLocation2, "uTexMatrix");
                return;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th);
        }
    }

    @Override // R.g
    public final void b() {
        super.b();
        GLES20.glUniform1i(this.f3898e, 0);
        GLES20.glEnableVertexAttribArray(this.f3900g);
        i.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f3900g, 2, 5126, false, 0, (Buffer) i.f3909i);
        i.b("glVertexAttribPointer");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(E e5, f fVar) {
        this(e5, r5);
        d dVar;
        if (e5.a()) {
            AbstractC1394c.a("No default sampler shader available for" + fVar, fVar != f.UNKNOWN);
            if (fVar == f.YUV) {
                dVar = i.f3907g;
            } else {
                dVar = i.f3906f;
            }
        } else {
            dVar = i.f3905e;
        }
    }
}
