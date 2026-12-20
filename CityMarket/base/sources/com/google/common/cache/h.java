package com.google.common.cache;

import com.google.common.base.A;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LongAddables.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A<g> f20679a;

    /* JADX INFO: compiled from: LongAddables.java */
    public class a implements A<g> {
        @Override // com.google.common.base.A
        public final g get() {
            return new i();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    public class b implements A<g> {
        @Override // com.google.common.base.A
        public final g get() {
            return new c(null);
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    public static final class c extends AtomicLong implements g {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // com.google.common.cache.g
        public final void a() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.g
        public final void b(long j10) {
            getAndAdd(j10);
        }
    }

    static {
        A<g> bVar;
        try {
            new i();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f20679a = bVar;
    }

    public static g a() {
        return f20679a.get();
    }
}
