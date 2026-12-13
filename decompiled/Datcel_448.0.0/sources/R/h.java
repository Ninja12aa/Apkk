package R;

import H1.C0048f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.tika.pipes.PipesConfigBase;
import x.C1431i;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final C1431i f5648a = new C1431i(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f5649b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f5650c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1432j f5651d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new k());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5649b = threadPoolExecutor;
        f5650c = new Object();
        f5651d = new C1432j(0);
    }

    public static String a(int i9, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb.append(((d) list.get(i10)).f5638g);
            sb.append("-");
            sb.append(i9);
            if (i10 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, all -> 0x00b1, NameNotFoundException -> 0x00b6, all -> 0x007b, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0051, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:27:0x0077, B:29:0x009c, B:32:0x00a8, B:37:0x007c, B:38:0x007f, B:39:0x0080, B:42:0x0097, B:45:0x00b2, B:46:0x00b5, B:48:0x002f, B:50:0x0037, B:53:0x003b, B:55:0x003f, B:57:0x004a, B:66:0x00b6, B:41:0x0091, B:26:0x0071), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[Catch: all -> 0x00c0, TRY_ENTER, TryCatch #0 {all -> 0x00c0, all -> 0x00b1, NameNotFoundException -> 0x00b6, all -> 0x007b, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0051, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:27:0x0077, B:29:0x009c, B:32:0x00a8, B:37:0x007c, B:38:0x007f, B:39:0x0080, B:42:0x0097, B:45:0x00b2, B:46:0x00b5, B:48:0x002f, B:50:0x0037, B:53:0x003b, B:55:0x003f, B:57:0x004a, B:66:0x00b6, B:41:0x0091, B:26:0x0071), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, all -> 0x00b1, NameNotFoundException -> 0x00b6, all -> 0x007b, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0051, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:27:0x0077, B:29:0x009c, B:32:0x00a8, B:37:0x007c, B:38:0x007f, B:39:0x0080, B:42:0x0097, B:45:0x00b2, B:46:0x00b5, B:48:0x002f, B:50:0x0037, B:53:0x003b, B:55:0x003f, B:57:0x004a, B:66:0x00b6, B:41:0x0091, B:26:0x0071), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8 A[Catch: all -> 0x00c0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, all -> 0x00b1, NameNotFoundException -> 0x00b6, all -> 0x007b, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0051, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:27:0x0077, B:29:0x009c, B:32:0x00a8, B:37:0x007c, B:38:0x007f, B:39:0x0080, B:42:0x0097, B:45:0x00b2, B:46:0x00b5, B:48:0x002f, B:50:0x0037, B:53:0x003b, B:55:0x003f, B:57:0x004a, B:66:0x00b6, B:41:0x0091, B:26:0x0071), top: B:2:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g b(String str, Context context, List list, int i9) {
        Typeface typeface;
        int i10;
        Typeface c3;
        Trace.beginSection(android.support.v4.media.session.b.B("getFontSync"));
        C1431i c1431i = f5648a;
        try {
            typeface = (Typeface) c1431i.get(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
        if (typeface != null) {
            return new g(typeface);
        }
        C0048f a2 = c.a(context, list);
        int i11 = a2.f2601a;
        List list2 = a2.f2602b;
        if (i11 != 0) {
            if (i11 == 1) {
                i10 = -2;
                if (i10 == 0) {
                    return new g(i10);
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    i[] iVarArr = (i[]) list2.get(0);
                    t2.c cVar = L.f.f4127a;
                    Trace.beginSection(android.support.v4.media.session.b.B("TypefaceCompat.createFromFontInfo"));
                    c3 = L.f.f4127a.c(context, iVarArr, i9);
                    Trace.endSection();
                    if (c3 != null) {
                        return new g(-3);
                    }
                    c1431i.put(str, c3);
                    return new g(c3);
                }
                t2.c cVar2 = L.f.f4127a;
                Trace.beginSection(android.support.v4.media.session.b.B("TypefaceCompat.createFromFontInfoWithFallback"));
                c3 = L.f.f4127a.d(context, list2, i9);
                Trace.endSection();
                if (c3 != null) {
                }
            }
            i10 = -3;
            if (i10 == 0) {
            }
        } else {
            i[] iVarArr2 = (i[]) list2.get(0);
            if (iVarArr2 != null && iVarArr2.length != 0) {
                int length = iVarArr2.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        i10 = 0;
                        break;
                    }
                    int i13 = iVarArr2[i12].f5657f;
                    if (i13 == 0) {
                        i12++;
                    } else if (i13 >= 0) {
                        i10 = i13;
                    }
                }
                if (i10 == 0) {
                }
            }
            i10 = 1;
            if (i10 == 0) {
            }
        }
        Trace.endSection();
    }
}
