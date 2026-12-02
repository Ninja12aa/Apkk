package com.bumptech.glide.load.engine.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class MemorySizeCalculator {

    /* renamed from: a, reason: collision with root package name */
    private final int f6174a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6175b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f6176c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6177d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    interface ScreenDimensions {
        int a();

        int b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: i, reason: collision with root package name */
        static final int f6178i;

        /* renamed from: a, reason: collision with root package name */
        final Context f6179a;

        /* renamed from: b, reason: collision with root package name */
        ActivityManager f6180b;

        /* renamed from: c, reason: collision with root package name */
        ScreenDimensions f6181c;

        /* renamed from: e, reason: collision with root package name */
        float f6183e;

        /* renamed from: d, reason: collision with root package name */
        float f6182d = 2.0f;

        /* renamed from: f, reason: collision with root package name */
        float f6184f = 0.4f;

        /* renamed from: g, reason: collision with root package name */
        float f6185g = 0.33f;

        /* renamed from: h, reason: collision with root package name */
        int f6186h = 4194304;

        static {
            int i6;
            if (Build.VERSION.SDK_INT < 26) {
                i6 = 4;
            } else {
                i6 = 1;
            }
            f6178i = i6;
        }

        public a(Context context) {
            this.f6183e = f6178i;
            this.f6179a = context;
            this.f6180b = (ActivityManager) context.getSystemService("activity");
            this.f6181c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && MemorySizeCalculator.e(this.f6180b)) {
                this.f6183e = 0.0f;
            }
        }

        public MemorySizeCalculator a() {
            return new MemorySizeCalculator(this);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b implements ScreenDimensions {

        /* renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f6187a;

        b(DisplayMetrics displayMetrics) {
            this.f6187a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public int a() {
            return this.f6187a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public int b() {
            return this.f6187a.widthPixels;
        }
    }

    MemorySizeCalculator(a aVar) {
        int i6;
        this.f6176c = aVar.f6179a;
        if (e(aVar.f6180b)) {
            i6 = aVar.f6186h / 2;
        } else {
            i6 = aVar.f6186h;
        }
        this.f6177d = i6;
        int c7 = c(aVar.f6180b, aVar.f6184f, aVar.f6185g);
        float b7 = aVar.f6181c.b() * aVar.f6181c.a() * 4;
        int round = Math.round(aVar.f6183e * b7);
        int round2 = Math.round(b7 * aVar.f6182d);
        int i7 = c7 - i6;
        if (round2 + round <= i7) {
            this.f6175b = round2;
            this.f6174a = round;
        } else {
            float f6 = i7;
            float f7 = aVar.f6183e;
            float f8 = aVar.f6182d;
            float f9 = f6 / (f7 + f8);
            this.f6175b = Math.round(f8 * f9);
            this.f6174a = Math.round(f9 * aVar.f6183e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            f(this.f6175b);
            f(this.f6174a);
            f(i6);
            f(c7);
            aVar.f6180b.getMemoryClass();
            e(aVar.f6180b);
        }
    }

    private static int c(ActivityManager activityManager, float f6, float f7) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f6 = f7;
        }
        return Math.round(memoryClass * f6);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i6) {
        return Formatter.formatFileSize(this.f6176c, i6);
    }

    public int a() {
        return this.f6177d;
    }

    public int b() {
        return this.f6174a;
    }

    public int d() {
        return this.f6175b;
    }
}
