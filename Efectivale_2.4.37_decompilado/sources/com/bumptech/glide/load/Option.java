package com.bumptech.glide.load;

import a1.j;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Option {

    /* renamed from: e, reason: collision with root package name */
    private static final CacheKeyUpdater f5987e = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Object f5988a;

    /* renamed from: b, reason: collision with root package name */
    private final CacheKeyUpdater f5989b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5990c;

    /* renamed from: d, reason: collision with root package name */
    private volatile byte[] f5991d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface CacheKeyUpdater<T> {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private Option(String str, Object obj, CacheKeyUpdater cacheKeyUpdater) {
        this.f5990c = j.c(str);
        this.f5988a = obj;
        this.f5989b = (CacheKeyUpdater) j.e(cacheKeyUpdater);
    }

    public static Option a(String str, Object obj, CacheKeyUpdater cacheKeyUpdater) {
        return new Option(str, obj, cacheKeyUpdater);
    }

    private static CacheKeyUpdater b() {
        return f5987e;
    }

    private byte[] d() {
        if (this.f5991d == null) {
            this.f5991d = this.f5990c.getBytes(Key.f5986a);
        }
        return this.f5991d;
    }

    public static Option e(String str) {
        return new Option(str, null, b());
    }

    public static Option f(String str, Object obj) {
        return new Option(str, obj, b());
    }

    public Object c() {
        return this.f5988a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f5990c.equals(((Option) obj).f5990c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f5989b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f5990c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f5990c + "'}";
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements CacheKeyUpdater {
        a() {
        }

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
