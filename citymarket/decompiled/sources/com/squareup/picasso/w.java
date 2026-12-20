package com.squareup.picasso;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import org.apache.commons.io.FileUtils;

/* loaded from: classes3.dex */
abstract class w {

    /* renamed from: a, reason: collision with root package name */
    static final StringBuilder f26023a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    private static final kb.i f26024b = kb.i.d("RIFF");

    /* renamed from: c, reason: collision with root package name */
    private static final kb.i f26025c = kb.i.d("WEBP");

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendMessageDelayed(obtainMessage(), 1000L);
        }
    }

    private static class b extends Thread {
        b(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class c implements ThreadFactory {
        c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new b(runnable);
        }
    }

    static long a(File file) {
        long j10;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            j10 = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            j10 = 5242880;
        }
        return Math.max(Math.min(j10, 52428800L), 5242880L);
    }

    static int b(Context context) {
        ActivityManager activityManager = (ActivityManager) n(context, "activity");
        return (int) ((((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass()) * FileUtils.ONE_MB) / 7);
    }

    static void c() {
        if (!q()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static void d() {
        if (q()) {
            throw new IllegalStateException("Method call should not happen from the main thread.");
        }
    }

    static Object e(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    static File f(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static String g(r rVar, StringBuilder sb2) {
        String uri;
        List list;
        String str = rVar.f25961f;
        if (str != null) {
            sb2.ensureCapacity(str.length() + 50);
            uri = rVar.f25961f;
        } else {
            Uri uri2 = rVar.f25959d;
            if (uri2 == null) {
                sb2.ensureCapacity(50);
                sb2.append(rVar.f25960e);
                sb2.append('\n');
                if (rVar.f25969n != 0.0f) {
                    sb2.append("rotation:");
                    sb2.append(rVar.f25969n);
                    if (rVar.f25972q) {
                        sb2.append('@');
                        sb2.append(rVar.f25970o);
                        sb2.append('x');
                        sb2.append(rVar.f25971p);
                    }
                    sb2.append('\n');
                }
                if (rVar.c()) {
                    sb2.append("resize:");
                    sb2.append(rVar.f25963h);
                    sb2.append('x');
                    sb2.append(rVar.f25964i);
                    sb2.append('\n');
                }
                if (rVar.f25965j) {
                    if (rVar.f25967l) {
                        sb2.append("centerInside");
                    }
                    list = rVar.f25962g;
                    if (list != null || list.size() <= 0) {
                        return sb2.toString();
                    }
                    android.support.v4.media.session.b.a(rVar.f25962g.get(0));
                    throw null;
                }
                sb2.append("centerCrop:");
                sb2.append(rVar.f25966k);
                sb2.append('\n');
                list = rVar.f25962g;
                if (list != null) {
                }
                return sb2.toString();
            }
            uri = uri2.toString();
            sb2.ensureCapacity(uri.length() + 50);
        }
        sb2.append(uri);
        sb2.append('\n');
        if (rVar.f25969n != 0.0f) {
        }
        if (rVar.c()) {
        }
        if (rVar.f25965j) {
        }
        sb2.append('\n');
        list = rVar.f25962g;
        if (list != null) {
        }
        return sb2.toString();
    }

    static void h(Looper looper) {
        a aVar = new a(looper);
        aVar.sendMessageDelayed(aVar.obtainMessage(), 1000L);
    }

    static int i(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    static String j(com.squareup.picasso.c cVar) {
        return k(cVar, "");
    }

    static String k(com.squareup.picasso.c cVar, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        com.squareup.picasso.a h10 = cVar.h();
        if (h10 != null) {
            sb2.append(h10.f25817b.d());
        }
        List i10 = cVar.i();
        if (i10 != null) {
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (i11 > 0 || h10 != null) {
                    sb2.append(", ");
                }
                sb2.append(((com.squareup.picasso.a) i10.get(i11)).f25817b.d());
            }
        }
        return sb2.toString();
    }

    static int l(Resources resources, r rVar) {
        Uri uri;
        int i10 = rVar.f25960e;
        if (i10 != 0 || (uri = rVar.f25959d) == null) {
            return i10;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + rVar.f25959d);
        }
        List<String> pathSegments = rVar.f25959d.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + rVar.f25959d);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + rVar.f25959d);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + rVar.f25959d);
    }

    static Resources m(Context context, r rVar) {
        Uri uri;
        if (rVar.f25960e != 0 || (uri = rVar.f25959d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + rVar.f25959d);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + rVar.f25959d);
        }
    }

    static Object n(Context context, String str) {
        return context.getSystemService(str);
    }

    static boolean o(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static boolean p(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException | SecurityException unused) {
            return false;
        }
    }

    static boolean q() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static boolean r(kb.h hVar) {
        return hVar.y(0L, f26024b) && hVar.y(8L, f26025c);
    }

    static void s(String str, String str2, String str3) {
        t(str, str2, str3, "");
    }

    static void t(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }
}
