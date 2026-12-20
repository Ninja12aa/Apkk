package com.google.common.hash;

import com.google.common.base.A;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LongAddables.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A<k> f20916a;

    /* JADX INFO: compiled from: LongAddables.java */
    public class a implements A<k> {
        @Override // com.google.common.base.A
        public final k get() {
            return new m();
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    public class b implements A<k> {
        @Override // com.google.common.base.A
        public final k get() {
            return new c(null);
        }
    }

    /* JADX INFO: compiled from: LongAddables.java */
    public static final class c extends AtomicLong implements k {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // com.google.common.hash.k
        public final void a() {
            getAndIncrement();
        }

        @Override // com.google.common.hash.k
        public final void b(long j10) {
            getAndAdd(j10);
        }
    }

    static {
        A<k> bVar;
        try {
            new m();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f20916a = bVar;
    }
}
