package com.google.common.util.concurrent;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AggregateFutureState.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<OutputT> extends AbstractC2403b.j<OutputT> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f21058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Logger f21059k = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Set<Throwable> f21060h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f21061i;

    /* JADX INFO: compiled from: AggregateFutureState.java */
    public static abstract class b {
        private b() {
        }

        public abstract void a(AggregateFuture aggregateFuture, Set set);

        public abstract int b(AggregateFuture aggregateFuture);
    }

    /* JADX INFO: compiled from: AggregateFutureState.java */
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h<?>, Set<Throwable>> f21062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicIntegerFieldUpdater<h<?>> f21063b;

        public c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f21062a = atomicReferenceFieldUpdater;
            this.f21063b = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.h.b
        public final void a(AggregateFuture aggregateFuture, Set set) {
            AtomicReferenceFieldUpdater<h<?>, Set<Throwable>> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21062a;
                if (atomicReferenceFieldUpdater.compareAndSet(aggregateFuture, null, set)) {
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(aggregateFuture) == null);
        }

        @Override // com.google.common.util.concurrent.h.b
        public final int b(AggregateFuture aggregateFuture) {
            return this.f21063b.decrementAndGet(aggregateFuture);
        }
    }

    /* JADX INFO: compiled from: AggregateFutureState.java */
    public static final class d extends b {
        private d() {
            super();
        }

        @Override // com.google.common.util.concurrent.h.b
        public final void a(AggregateFuture aggregateFuture, Set set) {
            synchronized (aggregateFuture) {
                if (aggregateFuture.f21060h == null) {
                    aggregateFuture.f21060h = set;
                }
            }
        }

        @Override // com.google.common.util.concurrent.h.b
        public final int b(AggregateFuture aggregateFuture) {
            int i10;
            synchronized (aggregateFuture) {
                i10 = aggregateFuture.f21061i - 1;
                aggregateFuture.f21061i = i10;
            }
            return i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(h.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(h.class, "i"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        f21058j = dVar;
        if (th != null) {
            f21059k.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public h(int i10) {
        this.f21061i = i10;
    }
}
