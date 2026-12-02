package k0;

import O2.AbstractC0379w5;
import O2.D6;
import Y.j;
import Y.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import f0.AbstractC0932e;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final j f11404a = new j(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f11405b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f11406c;

    /* renamed from: d, reason: collision with root package name */
    public static final k f11407d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ModuleDescriptor.MODULE_VERSION, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new J.d(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f11405b = threadPoolExecutor;
        f11406c = new Object();
        f11407d = new k(0);
    }

    public static String a(int i6, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < list.size(); i7++) {
            sb.append(((c) list.get(i7)).f11396g);
            sb.append("-");
            sb.append(i6);
            if (i7 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, NameNotFoundException -> 0x00b9, all -> 0x00b4, all -> 0x007e, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001c, B:11:0x0020, B:16:0x0054, B:19:0x005d, B:21:0x0063, B:23:0x0069, B:26:0x007a, B:28:0x009f, B:31:0x00ab, B:36:0x007f, B:37:0x0082, B:38:0x0083, B:41:0x009a, B:44:0x00b5, B:45:0x00b8, B:47:0x0031, B:49:0x0039, B:52:0x003d, B:54:0x0041, B:56:0x004c, B:65:0x00b9, B:40:0x0094, B:25:0x0074), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: all -> 0x00c3, TRY_ENTER, TryCatch #1 {all -> 0x00c3, NameNotFoundException -> 0x00b9, all -> 0x00b4, all -> 0x007e, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001c, B:11:0x0020, B:16:0x0054, B:19:0x005d, B:21:0x0063, B:23:0x0069, B:26:0x007a, B:28:0x009f, B:31:0x00ab, B:36:0x007f, B:37:0x0082, B:38:0x0083, B:41:0x009a, B:44:0x00b5, B:45:0x00b8, B:47:0x0031, B:49:0x0039, B:52:0x003d, B:54:0x0041, B:56:0x004c, B:65:0x00b9, B:40:0x0094, B:25:0x0074), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, NameNotFoundException -> 0x00b9, all -> 0x00b4, all -> 0x007e, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001c, B:11:0x0020, B:16:0x0054, B:19:0x005d, B:21:0x0063, B:23:0x0069, B:26:0x007a, B:28:0x009f, B:31:0x00ab, B:36:0x007f, B:37:0x0082, B:38:0x0083, B:41:0x009a, B:44:0x00b5, B:45:0x00b8, B:47:0x0031, B:49:0x0039, B:52:0x003d, B:54:0x0041, B:56:0x004c, B:65:0x00b9, B:40:0x0094, B:25:0x0074), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[Catch: all -> 0x00c3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, NameNotFoundException -> 0x00b9, all -> 0x00b4, all -> 0x007e, blocks: (B:3:0x000b, B:5:0x0013, B:10:0x001c, B:11:0x0020, B:16:0x0054, B:19:0x005d, B:21:0x0063, B:23:0x0069, B:26:0x007a, B:28:0x009f, B:31:0x00ab, B:36:0x007f, B:37:0x0082, B:38:0x0083, B:41:0x009a, B:44:0x00b5, B:45:0x00b8, B:47:0x0031, B:49:0x0039, B:52:0x003d, B:54:0x0041, B:56:0x004c, B:65:0x00b9, B:40:0x0094, B:25:0x0074), top: B:2:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e b(String str, Context context, List list, int i6) {
        Typeface typeface;
        int i7;
        Typeface b6;
        j jVar = f11404a;
        Trace.beginSection(AbstractC0379w5.d("getFontSync"));
        try {
            typeface = (Typeface) jVar.a(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
        }
        if (typeface != null) {
            return new e(typeface);
        }
        D3.b a6 = b.a(context, list);
        List list2 = (List) a6.f748b;
        int i8 = a6.f747a;
        if (i8 != 0) {
            if (i8 == 1) {
                i7 = -2;
                if (i7 == 0) {
                    return new e(i7);
                }
                if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                    D6 d6 = AbstractC0932e.f7372a;
                    Trace.beginSection(AbstractC0379w5.d("TypefaceCompat.createFromFontInfoWithFallback"));
                    b6 = AbstractC0932e.f7372a.c(context, list2, i6);
                    Trace.endSection();
                    if (b6 == null) {
                    }
                } else {
                    g[] gVarArr = (g[]) list2.get(0);
                    D6 d62 = AbstractC0932e.f7372a;
                    Trace.beginSection(AbstractC0379w5.d("TypefaceCompat.createFromFontInfo"));
                    b6 = AbstractC0932e.f7372a.b(context, gVarArr, i6);
                    Trace.endSection();
                    if (b6 == null) {
                        jVar.b(str, b6);
                        return new e(b6);
                    }
                    return new e(-3);
                }
            }
            i7 = -3;
            if (i7 == 0) {
            }
        } else {
            g[] gVarArr2 = (g[]) list2.get(0);
            if (gVarArr2 != null && gVarArr2.length != 0) {
                int length = gVarArr2.length;
                int i9 = 0;
                while (true) {
                    if (i9 < length) {
                        int i10 = gVarArr2[i9].f11413f;
                        if (i10 != 0) {
                            if (i10 >= 0) {
                                i7 = i10;
                            }
                        } else {
                            i9++;
                        }
                    } else {
                        i7 = 0;
                        break;
                    }
                }
                if (i7 == 0) {
                }
            }
            i7 = 1;
            if (i7 == 0) {
            }
        }
        Trace.endSection();
    }
}
