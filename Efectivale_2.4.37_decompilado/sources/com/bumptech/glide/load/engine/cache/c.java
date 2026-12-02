package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import o0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements DiskCache {

    /* renamed from: b, reason: collision with root package name */
    private final File f6194b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6195c;

    /* renamed from: e, reason: collision with root package name */
    private o0.a f6197e;

    /* renamed from: d, reason: collision with root package name */
    private final b f6196d = new b();

    /* renamed from: a, reason: collision with root package name */
    private final f f6193a = new f();

    protected c(File file, long j6) {
        this.f6194b = file;
        this.f6195c = j6;
    }

    public static DiskCache c(File file, long j6) {
        return new c(file, j6);
    }

    private synchronized o0.a d() {
        try {
            if (this.f6197e == null) {
                this.f6197e = o0.a.x0(this.f6194b, 1, 1, this.f6195c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6197e;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void a(Key key, DiskCache.Writer writer) {
        String b7 = this.f6193a.b(key);
        this.f6196d.a(b7);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(key);
            }
            try {
                o0.a d6 = d();
                if (d6.v0(b7) == null) {
                    a.c m02 = d6.m0(b7);
                    if (m02 != null) {
                        try {
                            if (writer.a(m02.f(0))) {
                                m02.e();
                            }
                            m02.b();
                        } catch (Throwable th) {
                            m02.b();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: " + b7);
                    }
                }
            } catch (IOException e6) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e6);
                }
            }
        } finally {
            this.f6196d.b(b7);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public File b(Key key) {
        String b7 = this.f6193a.b(key);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(key);
        }
        try {
            a.e v02 = d().v0(b7);
            if (v02 != null) {
                return v02.a(0);
            }
            return null;
        } catch (IOException e6) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e6);
                return null;
            }
            return null;
        }
    }
}
