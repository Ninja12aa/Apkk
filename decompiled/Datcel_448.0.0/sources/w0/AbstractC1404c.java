package w0;

import J5.B;
import L0.o;
import L0.p;
import L0.v;
import L0.y;
import Z6.n;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Looper;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.tika.fork.ForkServer;
import q.M0;
import r2.AbstractC1198l;
import u7.C1319i;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import x4.i0;
import y0.AbstractC1506a;
import y0.C1510e;

/* renamed from: w0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1404c {

    /* renamed from: a, reason: collision with root package name */
    public static AudioManager f17232a;

    public static final List a(Throwable th) {
        return y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void c(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                android.support.v4.media.session.b.a(th, th2);
            }
        }
    }

    public static void d(Object obj, String str, String str2) {
        String o8 = o(str);
        if (Log.isLoggable(o8, 3)) {
            Log.d(o8, String.format(str2, obj));
        }
    }

    public static byte[] e(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int digit = Character.digit(str.charAt(i10), 16);
            int digit2 = Character.digit(str.charAt(i10 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i9] = (byte) ((digit * 16) + digit2);
        }
        return bArr;
    }

    public static boolean f(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable fVar = new M7.f(0, objArr.length - 1, 1);
                if (!(fVar instanceof Collection) || !((Collection) fVar).isEmpty()) {
                    Iterator it = fVar.iterator();
                    while (((M7.e) it).f4416c) {
                        int a2 = ((M7.e) it).a();
                        if (!f(objArr[a2], objArr2[a2])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable I8 = y7.h.I((Collection) obj);
                if (!(I8 instanceof Collection) || !((Collection) I8).isEmpty()) {
                    Iterator it2 = I8.iterator();
                    while (((M7.e) it2).f4416c) {
                        int a4 = ((M7.e) it2).a();
                        if (!f(list.get(a4), list2.get(a4))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return kotlin.jvm.internal.k.a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (map2.containsKey(entry.getKey()) && f(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean g(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable fVar = new M7.f(0, objArr.length - 1, 1);
                if (!(fVar instanceof Collection) || !((Collection) fVar).isEmpty()) {
                    Iterator it = fVar.iterator();
                    while (((M7.e) it).f4416c) {
                        int a2 = ((M7.e) it).a();
                        if (!g(objArr[a2], objArr2[a2])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable I8 = y7.h.I((Collection) obj);
                if (!(I8 instanceof Collection) || !((Collection) I8).isEmpty()) {
                    Iterator it2 = I8.iterator();
                    while (((M7.e) it2).f4416c) {
                        int a4 = ((M7.e) it2).a();
                        if (!g(list.get(a4), list2.get(a4))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return kotlin.jvm.internal.k.a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (map2.containsKey(entry.getKey()) && g(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void h(Exception exc, String str, String str2) {
        String o8 = o(str);
        if (Log.isLoggable(o8, 6)) {
            Log.e(o8, str2, exc);
        }
    }

    public static String i(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b9 : bArr) {
            int i9 = b9 & ForkServer.ERROR;
            sb.append("0123456789abcdef".charAt(i9 / 16));
            sb.append("0123456789abcdef".charAt(i9 % 16));
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r2 = r2.getSupportedPerformancePoints();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(boolean z8) {
        List supportedPerformancePoints;
        boolean covers;
        try {
            C1371n c1371n = new C1371n();
            c1371n.m = AbstractC1341D.n("video/avc");
            C1372o c1372o = new C1372o(c1371n);
            if (c1372o.f16970n != null) {
                i0 f9 = y.f(L0.j.f4184b, c1372o, z8, false);
                for (int i9 = 0; i9 < f9.f17554d; i9++) {
                    if (((o) f9.get(i9)).f4189d != null && (r2 = ((o) f9.get(i9)).f4189d.getVideoCapabilities()) != null && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
                        p.k();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint h9 = A3.a.h();
                        for (int i10 = 0; i10 < supportedPerformancePoints.size(); i10++) {
                            covers = A3.a.i(supportedPerformancePoints.get(i10)).covers(h9);
                            if (covers) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (v unused) {
        }
        return 0;
    }

    public static synchronized AudioManager k(Context context) {
        synchronized (AbstractC1404c.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    f17232a = null;
                }
                AudioManager audioManager = f17232a;
                if (audioManager != null) {
                    return audioManager;
                }
                Looper myLooper = Looper.myLooper();
                if (myLooper != null && myLooper != Looper.getMainLooper()) {
                    C1510e c1510e = new C1510e();
                    AbstractC1506a.o().execute(new s2.d(6, applicationContext, c1510e));
                    c1510e.a();
                    AudioManager audioManager2 = f17232a;
                    audioManager2.getClass();
                    return audioManager2;
                }
                AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
                f17232a = audioManager3;
                audioManager3.getClass();
                return audioManager3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Drawable l(Context context, int i9) {
        return M0.b().c(context, i9);
    }

    public static long n(double d4) {
        if (!q(d4)) {
            throw new IllegalArgumentException("not a normal value");
        }
        int exponent = Math.getExponent(d4);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d4) & 4503599627370495L;
        return exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L;
    }

    public static String o(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String concat = "TRuntime.".concat(str);
        return concat.length() > 23 ? concat.substring(0, 23) : concat;
    }

    public static boolean q(double d4) {
        return Math.getExponent(d4) <= 1023;
    }

    public static String r(String str, Object... objArr) {
        int indexOf;
        String sb;
        int i9 = 0;
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (Exception e9) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e9);
                    StringBuilder l = h.e.l("<", str2, " threw ");
                    l.append(e9.getClass().getName());
                    l.append(">");
                    sb = l.toString();
                }
            }
            objArr[i10] = sb;
        }
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + str.length());
        int i11 = 0;
        while (i9 < objArr.length && (indexOf = str.indexOf("%s", i11)) != -1) {
            sb2.append((CharSequence) str, i11, indexOf);
            sb2.append(objArr[i9]);
            i11 = indexOf + 2;
            i9++;
        }
        sb2.append((CharSequence) str, i11, str.length());
        if (i9 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i9]);
            for (int i12 = i9 + 1; i12 < objArr.length; i12++) {
                sb2.append(", ");
                sb2.append(objArr[i12]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static void s(S6.d dVar, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i9 = 0; i9 < trackCount; i9++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i9);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i10 = dVar.f6301g;
                    int i11 = dVar.f6300f;
                    if (integer != 90 && integer != 270) {
                        i11 = i10;
                        i10 = i11;
                    }
                    dVar.f6297c = i10;
                    dVar.f6295a = i11;
                    dVar.f6298d = integer;
                    return;
                }
            }
        } catch (Exception e9) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e9);
        }
    }

    public static void v(Z6.f binaryMessenger, final C1319i c1319i) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        n fVar = (c1319i == null || (kVar = c1319i.f16671a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i9) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i10) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i11) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i12) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i13 = 4;
            b13.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i13) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode", (Object) fVar, obj, 16);
        if (c1319i == null) {
            b14.F(null);
        } else {
            final int i14 = 5;
            b14.F(new Z6.b() { // from class: u7.E
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i14) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                c1319i2.getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                c1319i3.getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        case 2:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(new X(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                        case 3:
                            C1319i c1319i5 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                c1319i5.getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            return;
                        case 4:
                            C1319i c1319i6 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                c1319i6.getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            return;
                        default:
                            C1319i c1319i7 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1332v enumC1332v = (EnumC1332v) obj15;
                            try {
                                c1319i7.getClass();
                                int ordinal = enumC1332v.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    EnumC1332v enumC1332v2 = EnumC1332v.f16708c;
                                    c1319i7.f16671a.getClass();
                                    throw new IllegalArgumentException(enumC1332v2 + " doesn't represent a native value.");
                                }
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            return;
                    }
                }
            });
        }
    }

    public static ArrayList w(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public abstract InputFilter[] m(InputFilter[] inputFilterArr);

    public abstract boolean p();

    public abstract void t(boolean z8);

    public abstract void u(boolean z8);

    public abstract TransformationMethod x(TransformationMethod transformationMethod);
}
