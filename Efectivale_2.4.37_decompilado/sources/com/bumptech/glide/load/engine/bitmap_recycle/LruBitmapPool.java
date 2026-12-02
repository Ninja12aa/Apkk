package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f6131k = Bitmap.Config.ARGB_8888;

    /* renamed from: a, reason: collision with root package name */
    private final LruPoolStrategy f6132a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f6133b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6134c;

    /* renamed from: d, reason: collision with root package name */
    private final BitmapTracker f6135d;

    /* renamed from: e, reason: collision with root package name */
    private long f6136e;

    /* renamed from: f, reason: collision with root package name */
    private long f6137f;

    /* renamed from: g, reason: collision with root package name */
    private int f6138g;

    /* renamed from: h, reason: collision with root package name */
    private int f6139h;

    /* renamed from: i, reason: collision with root package name */
    private int f6140i;

    /* renamed from: j, reason: collision with root package name */
    private int f6141j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface BitmapTracker {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    LruBitmapPool(long j6, LruPoolStrategy lruPoolStrategy, Set set) {
        this.f6134c = j6;
        this.f6136e = j6;
        this.f6132a = lruPoolStrategy;
        this.f6133b = set;
        this.f6135d = new a();
    }

    private static void f(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.HARDWARE;
            if (config != config2) {
                return;
            }
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    private static Bitmap g(int i6, int i7, Bitmap.Config config) {
        if (config == null) {
            config = f6131k;
        }
        return Bitmap.createBitmap(i6, i7, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Objects.toString(this.f6132a);
    }

    private void j() {
        q(this.f6136e);
    }

    private static Set k() {
        Bitmap.Config config;
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i6 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i6 >= 26) {
            config = Bitmap.Config.HARDWARE;
            hashSet.remove(config);
        }
        return DesugarCollections.unmodifiableSet(hashSet);
    }

    private static LruPoolStrategy l() {
        return new i();
    }

    private synchronized Bitmap m(int i6, int i7, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap d6;
        try {
            f(config);
            LruPoolStrategy lruPoolStrategy = this.f6132a;
            if (config != null) {
                config2 = config;
            } else {
                config2 = f6131k;
            }
            d6 = lruPoolStrategy.d(i6, i7, config2);
            if (d6 == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f6132a.a(i6, i7, config);
                }
                this.f6139h++;
            } else {
                this.f6138g++;
                this.f6137f -= this.f6132a.b(d6);
                this.f6135d.a(d6);
                p(d6);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f6132a.a(i6, i7, config);
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return d6;
    }

    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j6) {
        while (this.f6137f > j6) {
            try {
                Bitmap removeLast = this.f6132a.removeLast();
                if (removeLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        i();
                    }
                    this.f6137f = 0L;
                    return;
                }
                this.f6135d.a(removeLast);
                this.f6137f -= this.f6132a.b(removeLast);
                this.f6141j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f6132a.e(removeLast);
                }
                h();
                removeLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void a(int i6) {
        if (i6 < 40 && i6 < 20) {
            if (i6 < 20 && i6 != 15) {
                return;
            }
            q(n() / 2);
            return;
        }
        b();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void b() {
        q(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && this.f6132a.b(bitmap) <= this.f6136e && this.f6133b.contains(bitmap.getConfig())) {
                        int b7 = this.f6132a.b(bitmap);
                        this.f6132a.c(bitmap);
                        this.f6135d.b(bitmap);
                        this.f6140i++;
                        this.f6137f += b7;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            this.f6132a.e(bitmap);
                        }
                        h();
                        j();
                        return;
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f6132a.e(bitmap);
                        bitmap.isMutable();
                        this.f6133b.contains(bitmap.getConfig());
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            throw new NullPointerException("Bitmap must not be null");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap d(int i6, int i7, Bitmap.Config config) {
        Bitmap m6 = m(i6, i7, config);
        if (m6 != null) {
            m6.eraseColor(0);
            return m6;
        }
        return g(i6, i7, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap e(int i6, int i7, Bitmap.Config config) {
        Bitmap m6 = m(i6, i7, config);
        if (m6 == null) {
            return g(i6, i7, config);
        }
        return m6;
    }

    public long n() {
        return this.f6136e;
    }

    public LruBitmapPool(long j6) {
        this(j6, l(), k());
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a implements BitmapTracker {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void b(Bitmap bitmap) {
        }
    }
}
