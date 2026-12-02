package R;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f3894a;

    /* renamed from: b, reason: collision with root package name */
    public int f3895b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f3896c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f3897d = -1;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(String str, String str2) {
        int i6;
        int i7;
        int i8;
        try {
            i6 = i.k(35633, str);
        } catch (IllegalArgumentException | IllegalStateException e5) {
            e = e5;
            i6 = -1;
            i7 = -1;
        }
        try {
            i7 = i.k(35632, str2);
            try {
                i8 = GLES20.glCreateProgram();
            } catch (IllegalArgumentException | IllegalStateException e6) {
                e = e6;
                i8 = -1;
            }
            try {
                i.b("glCreateProgram");
                GLES20.glAttachShader(i8, i6);
                i.b("glAttachShader");
                GLES20.glAttachShader(i8, i7);
                i.b("glAttachShader");
                GLES20.glLinkProgram(i8);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(i8, 35714, iArr, 0);
                if (iArr[0] == 1) {
                    this.f3894a = i8;
                    a();
                } else {
                    throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(i8));
                }
            } catch (IllegalArgumentException e7) {
                e = e7;
                if (i6 != -1) {
                    GLES20.glDeleteShader(i6);
                }
                if (i7 != -1) {
                    GLES20.glDeleteShader(i7);
                }
                if (i8 != -1) {
                    GLES20.glDeleteProgram(i8);
                }
                throw e;
            } catch (IllegalStateException e8) {
                e = e8;
                if (i6 != -1) {
                }
                if (i7 != -1) {
                }
                if (i8 != -1) {
                }
                throw e;
            }
        } catch (IllegalArgumentException | IllegalStateException e9) {
            e = e9;
            i7 = -1;
            i8 = i7;
            if (i6 != -1) {
            }
            if (i7 != -1) {
            }
            if (i8 != -1) {
            }
            throw e;
        }
    }

    public final void a() {
        int i6 = this.f3894a;
        int glGetAttribLocation = GLES20.glGetAttribLocation(i6, "aPosition");
        this.f3897d = glGetAttribLocation;
        i.e(glGetAttribLocation, "aPosition");
        int glGetUniformLocation = GLES20.glGetUniformLocation(i6, "uTransMatrix");
        this.f3895b = glGetUniformLocation;
        i.e(glGetUniformLocation, "uTransMatrix");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(i6, "uAlphaScale");
        this.f3896c = glGetUniformLocation2;
        i.e(glGetUniformLocation2, "uAlphaScale");
    }

    public void b() {
        GLES20.glUseProgram(this.f3894a);
        i.b("glUseProgram");
        GLES20.glEnableVertexAttribArray(this.f3897d);
        i.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f3897d, 2, 5126, false, 0, (Buffer) i.f3908h);
        i.b("glVertexAttribPointer");
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        GLES20.glUniformMatrix4fv(this.f3895b, 1, false, fArr, 0);
        i.b("glUniformMatrix4fv");
        GLES20.glUniform1f(this.f3896c, 1.0f);
        i.b("glUniform1f");
    }
}
