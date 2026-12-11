package t0;

import h0.C1438i;
import h0.C1439j;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final C1438i f11798a = new C1438i(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f11799b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f11800c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1439j f11801d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new G.f(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f11799b = threadPoolExecutor;
        f11800c = new Object();
        f11801d = new C1439j(0);
    }

    public static String a(List list, int i5) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < list.size(); i6++) {
            sb.append(((c) list.get(i6)).f11790g);
            sb.append("-");
            sb.append(i5);
            if (i6 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: all -> 0x00c2, TRY_ENTER, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00c2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static t0.e b(java.lang.String r8, android.content.Context r9, java.util.List r10, int r11) {
        /*
            r0 = 1
            java.lang.String r1 = "getFontSync"
            java.lang.String r1 = X2.AbstractC0239e4.d(r1)
            android.os.Trace.beginSection(r1)
            h0.i r1 = t0.f.f11798a
            java.lang.Object r2 = r1.b(r8)     // Catch: java.lang.Throwable -> Lc2
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.Throwable -> Lc2
            if (r2 == 0) goto L1d
            t0.e r8 = new t0.e     // Catch: java.lang.Throwable -> Lc2
            r8.<init>(r2)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.endSection()
            return r8
        L1d:
            c4.a r10 = t0.AbstractC1739b.a(r9, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lb8 java.lang.Throwable -> Lc2
            int r2 = r10.f6550T     // Catch: java.lang.Throwable -> Lc2
            r3 = 0
            java.lang.Object r10 = r10.f6551U
            java.util.List r10 = (java.util.List) r10
            r4 = -3
            if (r2 == 0) goto L31
            if (r2 == r0) goto L2f
        L2d:
            r2 = r4
            goto L51
        L2f:
            r2 = -2
            goto L51
        L31:
            java.lang.Object r2 = r10.get(r3)     // Catch: java.lang.Throwable -> Lc2
            t0.g[] r2 = (t0.g[]) r2     // Catch: java.lang.Throwable -> Lc2
            if (r2 == 0) goto L50
            int r5 = r2.length     // Catch: java.lang.Throwable -> Lc2
            if (r5 != 0) goto L3d
            goto L50
        L3d:
            int r5 = r2.length     // Catch: java.lang.Throwable -> Lc2
            r6 = r3
        L3f:
            if (r6 >= r5) goto L4e
            r7 = r2[r6]     // Catch: java.lang.Throwable -> Lc2
            int r7 = r7.f11807f     // Catch: java.lang.Throwable -> Lc2
            if (r7 == 0) goto L4c
            if (r7 >= 0) goto L4a
            goto L2d
        L4a:
            r2 = r7
            goto L51
        L4c:
            int r6 = r6 + r0
            goto L3f
        L4e:
            r2 = r3
            goto L51
        L50:
            r2 = r0
        L51:
            if (r2 == 0) goto L5c
            t0.e r8 = new t0.e     // Catch: java.lang.Throwable -> Lc2
            r8.<init>(r2)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.endSection()
            return r8
        L5c:
            int r2 = r10.size()     // Catch: java.lang.Throwable -> Lc2
            if (r2 <= r0) goto L82
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lc2
            r2 = 29
            if (r0 < r2) goto L82
            Y2.b0 r0 = o0.c.f11400a     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "TypefaceCompat.createFromFontInfoWithFallback"
            java.lang.String r0 = X2.AbstractC0239e4.d(r0)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> Lc2
            Y2.b0 r0 = o0.c.f11400a     // Catch: java.lang.Throwable -> L7d
            android.graphics.Typeface r9 = r0.c(r9, r10, r11)     // Catch: java.lang.Throwable -> L7d
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lc2
            goto L9c
        L7d:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lc2
            throw r8     // Catch: java.lang.Throwable -> Lc2
        L82:
            java.lang.Object r10 = r10.get(r3)     // Catch: java.lang.Throwable -> Lc2
            t0.g[] r10 = (t0.g[]) r10     // Catch: java.lang.Throwable -> Lc2
            Y2.b0 r0 = o0.c.f11400a     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "TypefaceCompat.createFromFontInfo"
            java.lang.String r0 = X2.AbstractC0239e4.d(r0)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> Lc2
            Y2.b0 r0 = o0.c.f11400a     // Catch: java.lang.Throwable -> Lb3
            android.graphics.Typeface r9 = r0.b(r9, r10, r11)     // Catch: java.lang.Throwable -> Lb3
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lc2
        L9c:
            if (r9 == 0) goto Laa
            r1.c(r8, r9)     // Catch: java.lang.Throwable -> Lc2
            t0.e r8 = new t0.e     // Catch: java.lang.Throwable -> Lc2
            r8.<init>(r9)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.endSection()
            return r8
        Laa:
            t0.e r8 = new t0.e     // Catch: java.lang.Throwable -> Lc2
            r8.<init>(r4)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.endSection()
            return r8
        Lb3:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lc2
            throw r8     // Catch: java.lang.Throwable -> Lc2
        Lb8:
            t0.e r8 = new t0.e     // Catch: java.lang.Throwable -> Lc2
            r9 = -1
            r8.<init>(r9)     // Catch: java.lang.Throwable -> Lc2
            android.os.Trace.endSection()
            return r8
        Lc2:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.f.b(java.lang.String, android.content.Context, java.util.List, int):t0.e");
    }
}
