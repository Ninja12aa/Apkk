package y0;

import C0.C0007a0;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import android.util.Log;
import g0.ThreadFactoryC0728a;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.tika.utils.StringUtils;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: y0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1506a {

    /* renamed from: a, reason: collision with root package name */
    public static ExecutorService f17670a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f17671b = new Object();

    public static void A(String str, String str2) {
        synchronized (f17671b) {
            Log.w(str, a(str2, null));
        }
    }

    public static void B(String str, String str2, Throwable th) {
        synchronized (f17671b) {
            Log.w(str, a(str2, th));
        }
    }

    public static String a(String str, Throwable th) {
        String replace;
        if (th != null) {
            synchronized (f17671b) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        replace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th2 instanceof UnknownHostException) {
                            replace = "UnknownHostException (no network)";
                        } else {
                            th2 = th2.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            replace = null;
        }
        if (TextUtils.isEmpty(replace)) {
            return str;
        }
        StringBuilder c3 = B.j.c(str, "\n  ");
        c3.append(replace.replace("\n", "\n  "));
        c3.append('\n');
        return c3.toString();
    }

    public static void b(String str, boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void c(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    public static void d() {
        StringBuilder sb = new StringBuilder();
        boolean z8 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z8) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z8 = true;
        }
        if (z8) {
            throw new C1513h(sb.toString());
        }
    }

    public static void e(String str, boolean z8) {
        if (!z8) {
            throw new C1513h(str);
        }
    }

    public static void f(int i9, int i10) {
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void g(C0007a0 c0007a0) {
        c0007a0.getClass();
    }

    public static void h(String str, boolean z8) {
        if (!z8) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void i(boolean z8) {
        if (!z8) {
            throw new IllegalStateException();
        }
    }

    public static void j(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str);
        }
    }

    public static void l(String str, String str2) {
        synchronized (f17671b) {
            Log.d(str, a(str2, null));
        }
    }

    public static void m(String str, String str2) {
        synchronized (f17671b) {
            Log.e(str, a(str2, null));
        }
    }

    public static void n(String str, String str2, Throwable th) {
        synchronized (f17671b) {
            Log.e(str, a(str2, th));
        }
    }

    public static synchronized Executor o() {
        ExecutorService executorService;
        synchronized (AbstractC1506a.class) {
            try {
                if (f17670a == null) {
                    String str = AbstractC1527v.f17731a;
                    f17670a = Executors.newSingleThreadExecutor(new ThreadFactoryC0728a("ExoPlayer:BackgroundExecutor", 1));
                }
                executorService = f17670a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    public static String p(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i9 = 0; i9 < attributeCount; i9++) {
            if (xmlPullParser.getAttributeName(i9).equals(str)) {
                return xmlPullParser.getAttributeValue(i9);
            }
        }
        return null;
    }

    public static int[] q(String str) {
        int i9;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = str.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = str.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i10 = indexOf4 + 2;
        if (i10 < indexOf2 && str.charAt(indexOf4 + 1) == '/' && str.charAt(i10) == '/') {
            i9 = str.indexOf(47, indexOf4 + 3);
            if (i9 == -1 || i9 > indexOf2) {
                i9 = indexOf2;
            }
        } else {
            i9 = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i9;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }

    public static void r(String str, String str2) {
        synchronized (f17671b) {
            Log.i(str, a(str2, null));
        }
    }

    public static boolean s(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean t(String str) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        e("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        e("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        d();
        String eglQueryString = EGL14.eglQueryString(eglGetDisplay, 12373);
        return eglQueryString != null && eglQueryString.contains(str);
    }

    public static boolean u(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void v(MediaFormat mediaFormat, String str, int i9) {
        if (i9 != -1) {
            mediaFormat.setInteger(str, i9);
        }
    }

    public static String w(StringBuilder sb, int i9, int i10) {
        int i11;
        int i12;
        if (i9 >= i10) {
            return sb.toString();
        }
        if (sb.charAt(i9) == '/') {
            i9++;
        }
        int i13 = i9;
        int i14 = i13;
        while (i13 <= i10) {
            if (i13 == i10) {
                i11 = i13;
            } else if (sb.charAt(i13) == '/') {
                i11 = i13 + 1;
            } else {
                i13++;
            }
            int i15 = i14 + 1;
            if (i13 == i15 && sb.charAt(i14) == '.') {
                sb.delete(i14, i11);
                i10 -= i11 - i14;
            } else {
                if (i13 == i14 + 2 && sb.charAt(i14) == '.' && sb.charAt(i15) == '.') {
                    i12 = sb.lastIndexOf("/", i14 - 2) + 1;
                    int i16 = i12 > i9 ? i12 : i9;
                    sb.delete(i16, i11);
                    i10 -= i11 - i16;
                } else {
                    i12 = i13 + 1;
                }
                i14 = i12;
            }
            i13 = i14;
        }
        return sb.toString();
    }

    public static String x(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = StringUtils.EMPTY;
        }
        if (str2 == null) {
            str2 = StringUtils.EMPTY;
        }
        int[] q4 = q(str2);
        if (q4[0] != -1) {
            sb.append(str2);
            w(sb, q4[1], q4[2]);
            return sb.toString();
        }
        int[] q5 = q(str);
        if (q4[3] == 0) {
            sb.append((CharSequence) str, 0, q5[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (q4[2] == 0) {
            sb.append((CharSequence) str, 0, q5[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i9 = q4[1];
        if (i9 != 0) {
            int i10 = q5[0] + 1;
            sb.append((CharSequence) str, 0, i10);
            sb.append(str2);
            return w(sb, q4[1] + i10, i10 + q4[2]);
        }
        if (str2.charAt(i9) == '/') {
            sb.append((CharSequence) str, 0, q5[1]);
            sb.append(str2);
            int i11 = q5[1];
            return w(sb, i11, q4[2] + i11);
        }
        int i12 = q5[0] + 2;
        int i13 = q5[1];
        if (i12 >= i13 || i13 != q5[2]) {
            int lastIndexOf = str.lastIndexOf(47, q5[2] - 1);
            int i14 = lastIndexOf == -1 ? q5[1] : lastIndexOf + 1;
            sb.append((CharSequence) str, 0, i14);
            sb.append(str2);
            return w(sb, q5[1], i14 + q4[2]);
        }
        sb.append((CharSequence) str, 0, i13);
        sb.append('/');
        sb.append(str2);
        int i15 = q5[1];
        return w(sb, i15, q4[2] + i15 + 1);
    }

    public static Uri y(String str, String str2) {
        return Uri.parse(x(str, str2));
    }

    public static void z(MediaFormat mediaFormat, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            mediaFormat.setByteBuffer(h.e.i(i9, "csd-"), ByteBuffer.wrap((byte[]) list.get(i9)));
        }
    }
}
