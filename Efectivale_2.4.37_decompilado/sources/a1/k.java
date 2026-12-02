package a1;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.model.Model;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f50a = "0123456789abcdef".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f51b = new char[64];

    /* renamed from: c, reason: collision with root package name */
    private static volatile Handler f52c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53a;

        static {
            Bitmap.Config config;
            int[] iArr = new int[Bitmap.Config.values().length];
            f53a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr2 = f53a;
                config = Bitmap.Config.RGBA_F16;
                iArr2[config.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f53a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void a() {
        if (r()) {
        } else {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean b(x0.a aVar, x0.a aVar2) {
        if (aVar == null) {
            if (aVar2 == null) {
                return true;
            }
            return false;
        }
        return aVar.A(aVar2);
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        if (obj instanceof Model) {
            return ((Model) obj).a(obj2);
        }
        return obj.equals(obj2);
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    private static String e(byte[] bArr, char[] cArr) {
        for (int i6 = 0; i6 < bArr.length; i6++) {
            byte b7 = bArr[i6];
            int i7 = i6 * 2;
            char[] cArr2 = f50a;
            cArr[i7] = cArr2[(b7 & 255) >>> 4];
            cArr[i7 + 1] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    public static Queue f(int i6) {
        return new ArrayDeque(i6);
    }

    public static int g(int i6, int i7, Bitmap.Config config) {
        return i6 * i7 * i(config);
    }

    public static int h(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static int i(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i6 = a.f53a[config.ordinal()];
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2 && i6 != 3) {
                if (i6 != 4) {
                    return 4;
                }
                return 8;
            }
        }
        return i7;
    }

    public static List j(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private static Handler k() {
        if (f52c == null) {
            synchronized (k.class) {
                try {
                    if (f52c == null) {
                        f52c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f52c;
    }

    public static int l(float f6) {
        return m(f6, 17);
    }

    public static int m(float f6, int i6) {
        return n(Float.floatToIntBits(f6), i6);
    }

    public static int n(int i6, int i7) {
        return (i7 * 31) + i6;
    }

    public static int o(Object obj, int i6) {
        int hashCode;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return n(hashCode, i6);
    }

    public static int p(boolean z6, int i6) {
        return n(z6 ? 1 : 0, i6);
    }

    public static boolean q() {
        return !r();
    }

    public static boolean r() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static boolean s(int i6) {
        if (i6 <= 0 && i6 != Integer.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public static boolean t(int i6, int i7) {
        if (s(i6) && s(i7)) {
            return true;
        }
        return false;
    }

    public static void u(Runnable runnable) {
        k().postAtFrontOfQueue(runnable);
    }

    public static void v(Runnable runnable) {
        k().post(runnable);
    }

    public static void w(Runnable runnable) {
        k().removeCallbacks(runnable);
    }

    public static String x(byte[] bArr) {
        String e6;
        char[] cArr = f51b;
        synchronized (cArr) {
            e6 = e(bArr, cArr);
        }
        return e6;
    }
}
