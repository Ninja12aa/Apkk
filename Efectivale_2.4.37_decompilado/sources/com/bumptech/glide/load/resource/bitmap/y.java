package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f6574e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f6575f;

    /* renamed from: g, reason: collision with root package name */
    private static final File f6576g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile y f6577h;

    /* renamed from: b, reason: collision with root package name */
    private int f6579b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6580c = true;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f6581d = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    private final int f6578a = 20000;

    static {
        boolean z6;
        int i6 = Build.VERSION.SDK_INT;
        boolean z7 = false;
        if (i6 < 29) {
            z6 = true;
        } else {
            z6 = false;
        }
        f6574e = z6;
        if (i6 >= 28) {
            z7 = true;
        }
        f6575f = z7;
        f6576g = new File("/proc/self/fd");
    }

    y() {
    }

    private boolean a() {
        if (f6574e && !this.f6581d.get()) {
            return true;
        }
        return false;
    }

    public static y b() {
        if (f6577h == null) {
            synchronized (y.class) {
                try {
                    if (f6577h == null) {
                        f6577h = new y();
                    }
                } finally {
                }
            }
        }
        return f6577h;
    }

    private int c() {
        if (e()) {
            return 500;
        }
        return this.f6578a;
    }

    private synchronized boolean d() {
        try {
            boolean z6 = true;
            int i6 = this.f6579b + 1;
            this.f6579b = i6;
            if (i6 >= 50) {
                this.f6579b = 0;
                int length = f6576g.list().length;
                long c7 = c();
                if (length >= c7) {
                    z6 = false;
                }
                this.f6580c = z6;
                if (!z6 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + c7);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6580c;
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i6, int i7, boolean z6, boolean z7) {
        if (!z6 || !f6575f || a() || z7 || i6 < 0 || i7 < 0 || !d()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g(int i6, int i7, BitmapFactory.Options options, boolean z6, boolean z7) {
        Bitmap.Config config;
        boolean f6 = f(i6, i7, z6, z7);
        if (f6) {
            config = Bitmap.Config.HARDWARE;
            options.inPreferredConfig = config;
            options.inMutable = false;
        }
        return f6;
    }

    public void h() {
        a1.k.a();
        this.f6581d.set(true);
    }
}
