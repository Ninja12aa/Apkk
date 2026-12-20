package com.google.common.cache;

import com.google.common.base.A;
import com.google.common.base.C;
import com.google.common.base.Suppliers;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class CacheBuilder<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Suppliers.c f20556b = new Suppliers.c(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f20557c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Suppliers.c f20558a = f20556b;

    public enum NullListener implements k<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.k
        public void onRemoval(l<Object, Object> lVar) {
        }
    }

    public enum OneWeigher implements n<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.n
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    public class a implements com.google.common.cache.b {
        @Override // com.google.common.cache.b
        public final void a() {
        }

        @Override // com.google.common.cache.b
        public final void b(long j10) {
        }

        @Override // com.google.common.cache.b
        public final void c(long j10) {
        }
    }

    public class b implements A<com.google.common.cache.b> {
        @Override // com.google.common.base.A
        public final com.google.common.cache.b get() {
            return new com.google.common.cache.a();
        }
    }

    public class c extends C {
        @Override // com.google.common.base.C
        public final long a() {
            return 0L;
        }
    }

    static {
        new d(0L, 0L, 0L, 0L, 0L, 0L);
        new b();
        f20557c = new c();
        Logger.getLogger(CacheBuilder.class.getName());
    }

    private CacheBuilder() {
    }

    public final String toString() {
        return new com.google.common.base.k.b(CacheBuilder.class.getSimpleName()).toString();
    }
}
