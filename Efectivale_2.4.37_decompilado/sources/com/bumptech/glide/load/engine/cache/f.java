package com.bumptech.glide.load.engine.cache;

import a1.g;
import a1.j;
import a1.k;
import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.pool.FactoryPools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final g f6201a = new g(1000);

    /* renamed from: b, reason: collision with root package name */
    private final Pools$Pool f6202b = FactoryPools.d(10, new a());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements FactoryPools.Factory {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements FactoryPools.Poolable {

        /* renamed from: b, reason: collision with root package name */
        final MessageDigest f6204b;

        /* renamed from: e, reason: collision with root package name */
        private final com.bumptech.glide.util.pool.a f6205e = com.bumptech.glide.util.pool.a.a();

        b(MessageDigest messageDigest) {
            this.f6204b = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        public com.bumptech.glide.util.pool.a e() {
            return this.f6205e;
        }
    }

    private String a(Key key) {
        b bVar = (b) j.e((b) this.f6202b.b());
        try {
            key.a(bVar.f6204b);
            return k.x(bVar.f6204b.digest());
        } finally {
            this.f6202b.a(bVar);
        }
    }

    public String b(Key key) {
        String str;
        synchronized (this.f6201a) {
            str = (String) this.f6201a.g(key);
        }
        if (str == null) {
            str = a(key);
        }
        synchronized (this.f6201a) {
            this.f6201a.k(key, str);
        }
        return str;
    }
}
