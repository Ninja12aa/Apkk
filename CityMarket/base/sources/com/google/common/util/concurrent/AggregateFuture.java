package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2394s;
import com.google.common.collect.l0;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class AggregateFuture<InputT, OutputT> extends h<OutputT> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Logger f20976o = Logger.getLogger(AggregateFuture.class.getName());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC2394s<? extends ListenableFuture<? extends InputT>> f20977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f20978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f20979n;

    public enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public AggregateFuture(AbstractC2394s<? extends ListenableFuture<? extends InputT>> abstractC2394s, boolean z10, boolean z11) {
        super(abstractC2394s.size());
        this.f20977l = abstractC2394s;
        this.f20978m = z10;
        this.f20979n = z11;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        AbstractC2394s<? extends ListenableFuture<? extends InputT>> abstractC2394s = this.f20977l;
        v(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if ((this.f21026a instanceof AbstractC2403b.c) && (abstractC2394s != null)) {
            boolean zQ = q();
            l0<? extends ListenableFuture<? extends InputT>> it = abstractC2394s.iterator();
            while (it.hasNext()) {
                it.next().cancel(zQ);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        AbstractC2394s<? extends ListenableFuture<? extends InputT>> abstractC2394s = this.f20977l;
        if (abstractC2394s == null) {
            return super.l();
        }
        String strValueOf = String.valueOf(abstractC2394s);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
        sb2.append("futures=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    public final void r(AbstractC2394s<? extends Future<? extends InputT>> abstractC2394s) {
        int iB = h.f21058j.b(this);
        com.google.common.base.o.m("Less than 0 remaining futures", iB >= 0);
        if (iB == 0) {
            if (abstractC2394s != null) {
                l0<? extends Future<? extends InputT>> it = abstractC2394s.iterator();
                while (it.hasNext()) {
                    Future<? extends InputT> next = it.next();
                    if (!next.isCancelled()) {
                        try {
                            t.b(next);
                        } catch (ExecutionException e10) {
                            t(e10.getCause());
                        } catch (Throwable th) {
                            t(th);
                        }
                    }
                }
            }
            this.f21060h = null;
            s();
            v(ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
        }
    }

    public abstract void s();

    public final void t(Throwable th) {
        th.getClass();
        if (this.f20978m && !o(th)) {
            Set<Throwable> set = this.f21060h;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.f21026a instanceof AbstractC2403b.c)) {
                    Throwable thA = a();
                    Objects.requireNonNull(thA);
                    while (thA != null && setNewSetFromMap.add(thA)) {
                        thA = thA.getCause();
                    }
                }
                h.f21058j.a(this, setNewSetFromMap);
                set = this.f21060h;
                Objects.requireNonNull(set);
            }
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    f20976o.log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
                    return;
                } else if (!set.add(cause)) {
                    break;
                } else {
                    cause = cause.getCause();
                }
            }
        }
        boolean z10 = th instanceof Error;
        if (z10) {
            f20976o.log(Level.SEVERE, z10 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    public final void u() {
        Objects.requireNonNull(this.f20977l);
        if (this.f20977l.isEmpty()) {
            s();
            return;
        }
        if (!this.f20978m) {
            A3.c cVar = new A3.c(26, (l) this, this.f20979n ? this.f20977l : null);
            l0<? extends ListenableFuture<? extends InputT>> it = this.f20977l.iterator();
            while (it.hasNext()) {
                it.next().c(cVar, DirectExecutor.INSTANCE);
            }
            return;
        }
        l0<? extends ListenableFuture<? extends InputT>> it2 = this.f20977l.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            ListenableFuture<? extends InputT> next = it2.next();
            next.c(new A3.f((l) this, next, i10), DirectExecutor.INSTANCE);
            i10++;
        }
    }

    public void v(ReleaseResourcesReason releaseResourcesReason) {
        releaseResourcesReason.getClass();
        this.f20977l = null;
    }
}
