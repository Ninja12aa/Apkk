package io.sentry.android.core;

import H.C0097r0;
import io.sentry.C1175q0;
import io.sentry.C1178s0;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.P0;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.n1;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 implements io.sentry.F, io.sentry.android.core.internal.util.p {

    /* renamed from: h, reason: collision with root package name */
    public static final long f8912h = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: i, reason: collision with root package name */
    public static final n1 f8913i = new n1(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8914a;

    /* renamed from: c, reason: collision with root package name */
    public final SentryFrameMetricsCollector f8916c;

    /* renamed from: d, reason: collision with root package name */
    public volatile String f8917d;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f8915b = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final TreeSet f8918e = new TreeSet(new C0097r0(4));

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentSkipListSet f8919f = new ConcurrentSkipListSet();

    /* renamed from: g, reason: collision with root package name */
    public long f8920g = 16666666;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public G0(SentryAndroidOptions sentryAndroidOptions, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        boolean z3;
        this.f8916c = sentryFrameMetricsCollector;
        if (sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f8914a = z3;
    }

    public static long g(P0 p02) {
        if (p02 instanceof n1) {
            return p02.b(f8913i);
        }
        return System.nanoTime() - ((System.currentTimeMillis() * 1000000) - p02.e());
    }

    @Override // io.sentry.android.core.internal.util.p
    public final void c(long j, long j6, long j7, long j8, boolean z3, boolean z4, float f2) {
        ConcurrentSkipListSet concurrentSkipListSet = this.f8919f;
        if (concurrentSkipListSet.size() <= 3600) {
            long j9 = (long) (f8912h / f2);
            this.f8920g = j9;
            if (!z3 && !z4) {
                return;
            }
            concurrentSkipListSet.add(new F0(j, j6, j7, j8, z3, z4, j9));
        }
    }

    public final void d() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8915b;
        autoClosableReentrantLock.a();
        try {
            if (this.f8917d != null) {
                this.f8916c.d(this.f8917d);
                this.f8917d = null;
            }
            this.f8919f.clear();
            this.f8918e.clear();
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ff A[Catch: all -> 0x0203, TryCatch #2 {all -> 0x0203, blocks: (B:25:0x01f9, B:27:0x01ff, B:30:0x0206), top: B:24:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0206 A[Catch: all -> 0x0203, TRY_LEAVE, TryCatch #2 {all -> 0x0203, blocks: (B:25:0x01f9, B:27:0x01ff, B:30:0x0206), top: B:24:0x01f9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(ISpan iSpan) {
        AutoClosableReentrantLock autoClosableReentrantLock;
        P0 r6;
        TreeSet treeSet;
        ConcurrentSkipListSet concurrentSkipListSet;
        int i6;
        int i7;
        long j;
        long j6;
        long j7;
        boolean z3;
        boolean z4;
        Iterator it;
        ConcurrentSkipListSet concurrentSkipListSet2;
        boolean z6;
        boolean z7;
        TreeSet treeSet2 = this.f8918e;
        if (!this.f8914a || (iSpan instanceof C1175q0) || (iSpan instanceof C1178s0)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock2 = this.f8915b;
        autoClosableReentrantLock2.a();
        try {
            if (!treeSet2.contains(iSpan)) {
                autoClosableReentrantLock2.close();
                return;
            }
            autoClosableReentrantLock2.close();
            autoClosableReentrantLock2.a();
            try {
                boolean remove = treeSet2.remove(iSpan);
                ConcurrentSkipListSet concurrentSkipListSet3 = this.f8919f;
                try {
                    if (remove && (r6 = iSpan.r()) != null) {
                        long g6 = g(iSpan.x());
                        long g7 = g(r6);
                        long j8 = g7 - g6;
                        if (j8 > 0) {
                            long j9 = this.f8920g;
                            int i8 = 1;
                            int i9 = 0;
                            if (!concurrentSkipListSet3.isEmpty()) {
                                Iterator it2 = concurrentSkipListSet3.tailSet((ConcurrentSkipListSet) new F0(g6)).iterator();
                                j = 0;
                                j6 = 0;
                                j7 = 0;
                                i6 = 0;
                                i7 = 0;
                                while (true) {
                                    if (it2.hasNext()) {
                                        F0 f02 = (F0) it2.next();
                                        treeSet = treeSet2;
                                        autoClosableReentrantLock = autoClosableReentrantLock2;
                                        try {
                                            long j10 = f02.f8898H;
                                            long j11 = f02.f8901Q;
                                            long j12 = f02.f8904Z;
                                            long j13 = f02.f8899L;
                                            if (j10 > g7) {
                                                break;
                                            }
                                            if (j10 >= g6 && j13 <= g7) {
                                                long j14 = f02.f8900M;
                                                boolean z8 = f02.f8902X;
                                                j += j14;
                                                if (f02.f8903Y) {
                                                    j7 += j11;
                                                    i7++;
                                                } else if (z8) {
                                                    j6 += j11;
                                                    i6++;
                                                }
                                            } else if ((g6 > j10 && g6 < j13) || (g7 > j10 && g7 < j13)) {
                                                it = it2;
                                                concurrentSkipListSet2 = concurrentSkipListSet3;
                                                long min = Math.min(j11 - Math.max(0L, Math.max(0L, g6 - j10) - j12), j8);
                                                long min2 = Math.min(g7, j13) - Math.max(g6, f02.f8898H);
                                                int i10 = SentryFrameMetricsCollector.f9229k0;
                                                if (min2 > j12) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (min2 > SentryFrameMetricsCollector.f9228j0) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                j += min2;
                                                if (z7) {
                                                    j7 += min;
                                                    i7++;
                                                } else if (z6) {
                                                    j6 += min;
                                                    i6++;
                                                }
                                                treeSet2 = treeSet;
                                                autoClosableReentrantLock2 = autoClosableReentrantLock;
                                                concurrentSkipListSet3 = concurrentSkipListSet2;
                                                it2 = it;
                                                j9 = j12;
                                            }
                                            it = it2;
                                            concurrentSkipListSet2 = concurrentSkipListSet3;
                                            treeSet2 = treeSet;
                                            autoClosableReentrantLock2 = autoClosableReentrantLock;
                                            concurrentSkipListSet3 = concurrentSkipListSet2;
                                            it2 = it;
                                            j9 = j12;
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            try {
                                                autoClosableReentrantLock.close();
                                                throw th2;
                                            } catch (Throwable th3) {
                                                th2.addSuppressed(th3);
                                                throw th2;
                                            }
                                        }
                                    } else {
                                        treeSet = treeSet2;
                                        autoClosableReentrantLock = autoClosableReentrantLock2;
                                        break;
                                    }
                                }
                                concurrentSkipListSet = concurrentSkipListSet3;
                            } else {
                                treeSet = treeSet2;
                                autoClosableReentrantLock = autoClosableReentrantLock2;
                                concurrentSkipListSet = concurrentSkipListSet3;
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                j6 = 0;
                                j7 = 0;
                            }
                            int i11 = i6 + i7;
                            long b6 = this.f8916c.b();
                            if (b6 != -1) {
                                long max = Math.max(0L, g7 - b6);
                                if (max > j9) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    if (max > SentryFrameMetricsCollector.f9228j0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    long max2 = Math.max(0L, max - j9);
                                    j += max;
                                    if (z4) {
                                        j7 += max2;
                                        i7++;
                                    } else {
                                        j6 += max2;
                                        i6++;
                                    }
                                } else {
                                    i8 = 0;
                                }
                                int i12 = i11 + i8;
                                long j15 = j8 - j;
                                if (j15 > 0) {
                                    i9 = (int) Math.ceil(j15 / j9);
                                }
                                i11 = i12 + i9;
                            }
                            double d6 = (j6 + j7) / 1.0E9d;
                            iSpan.g("frames.total", Integer.valueOf(i11));
                            iSpan.g("frames.slow", Integer.valueOf(i6));
                            iSpan.g("frames.frozen", Integer.valueOf(i7));
                            iSpan.g("frames.delay", Double.valueOf(d6));
                            if (iSpan instanceof ITransaction) {
                                iSpan.s("frames_total", Integer.valueOf(i11));
                                iSpan.s("frames_slow", Integer.valueOf(i6));
                                iSpan.s("frames_frozen", Integer.valueOf(i7));
                                iSpan.s("frames_delay", Double.valueOf(d6));
                            }
                            autoClosableReentrantLock.close();
                            autoClosableReentrantLock.a();
                            if (!treeSet.isEmpty()) {
                                d();
                            } else {
                                concurrentSkipListSet.headSet((ConcurrentSkipListSet) new F0(g(((ISpan) treeSet.first()).x()))).clear();
                            }
                            autoClosableReentrantLock.close();
                            return;
                        }
                    }
                    if (!treeSet.isEmpty()) {
                    }
                    autoClosableReentrantLock.close();
                    return;
                } catch (Throwable th4) {
                    try {
                        autoClosableReentrantLock.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
                autoClosableReentrantLock2.close();
                treeSet = treeSet2;
                autoClosableReentrantLock = autoClosableReentrantLock2;
                concurrentSkipListSet = concurrentSkipListSet3;
                autoClosableReentrantLock.a();
            } catch (Throwable th6) {
                th = th6;
                autoClosableReentrantLock = autoClosableReentrantLock2;
            }
        } finally {
        }
    }

    public final void f(ISpan iSpan) {
        if (!this.f8914a || (iSpan instanceof C1175q0) || (iSpan instanceof C1178s0)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8915b;
        autoClosableReentrantLock.a();
        try {
            this.f8918e.add(iSpan);
            if (this.f8917d == null) {
                this.f8917d = this.f8916c.c(this);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
