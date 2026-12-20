package com.onesignal.common.threading;

import android.os.Process;
import android.os.SystemClock;
import com.huawei.hms.android.SystemUtils;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupTimeline.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/onesignal/common/threading/C;", "", "<init>", "()V", "a", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f25610a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static volatile String f25613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static volatile String f25614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final AtomicInteger f25617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final AtomicInteger f25618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final AtomicLong f25621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static volatile String f25622m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f25623n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final a f25624o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final a f25625p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f25626q;

    /* JADX INFO: compiled from: StartupTimeline.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/threading/C$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f25629c = -1;

        @NotNull
        public final synchronized b a() {
            long j10;
            long jD;
            try {
                j10 = this.f25627a;
                if (this.f25629c != -1) {
                    C.f25610a.getClass();
                    jD = C.d() - this.f25629c;
                } else {
                    jD = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
            return new b(j10 + jD, this.f25628b, this.f25629c != -1);
        }

        public final <T> T b(@NotNull Function0<? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            C.f25610a.getClass();
            long jD = C.d();
            synchronized (this) {
                this.f25629c = jD;
                this.f25628b++;
            }
            try {
                T tInvoke = block.invoke();
                long jD2 = C.d();
                synchronized (this) {
                    this.f25629c = -1L;
                    this.f25627a = (jD2 - jD) + this.f25627a;
                    Unit unit = Unit.f31176a;
                }
                return tInvoke;
            } catch (Throwable th) {
                C.f25610a.getClass();
                long jD3 = C.d();
                synchronized (this) {
                    this.f25629c = -1L;
                    this.f25627a = (jD3 - jD) + this.f25627a;
                    Unit unit2 = Unit.f31176a;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: StartupTimeline.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/onesignal/common/threading/C$b;", "", "", "ms", "", "count", "", "running", "<init>", "(JIZ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f25630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f25632c;

        public b(long j10, int i10, boolean z10) {
            this.f25630a = j10;
            this.f25631b = i10;
            this.f25632c = z10;
        }

        @NotNull
        public final String a(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f25632c ? android.support.v4.media.session.c.k(" ", name, "_ongoing=true") : "";
        }
    }

    static {
        long startUptimeMillis;
        AtomicLong atomicLong = new AtomicLong(-1L);
        f25611b = atomicLong;
        f25612c = new AtomicLong(-1L);
        f25613d = SystemUtils.UNKNOWN;
        f25614e = SystemUtils.UNKNOWN;
        f25615f = new AtomicLong(-1L);
        f25616g = new AtomicLong(-1L);
        f25617h = new AtomicInteger(0);
        f25618i = new AtomicInteger(0);
        f25619j = new AtomicLong(-1L);
        f25620k = new AtomicLong(-1L);
        f25621l = new AtomicLong(-1L);
        f25622m = "pending";
        f25623n = new AtomicBoolean(false);
        f25624o = new a();
        f25625p = new a();
        try {
            startUptimeMillis = Process.getStartUptimeMillis();
        } catch (RuntimeException unused) {
            startUptimeMillis = -1;
        }
        atomicLong.set(startUptimeMillis);
        Iterator it = p174kotlin.collections.p.g(f25612c, f25615f, f25616g, f25619j, f25620k, f25621l).iterator();
        while (it.hasNext()) {
            ((AtomicLong) it.next()).set(-1L);
        }
        a aVar = f25624o;
        synchronized (aVar) {
            aVar.f25627a = 0L;
            aVar.f25628b = 0;
            aVar.f25629c = -1L;
        }
        a aVar2 = f25625p;
        synchronized (aVar2) {
            aVar2.f25627a = 0L;
            aVar2.f25628b = 0;
            aVar2.f25629c = -1L;
        }
        f25617h.set(0);
        f25618i.set(0);
        f25613d = SystemUtils.UNKNOWN;
        f25614e = SystemUtils.UNKNOWN;
        f25622m = "pending";
        f25623n.set(false);
    }

    private C() {
    }

    @Nullable
    public static String a() {
        long j10 = f25621l.get();
        if (j10 == -1 || d() - j10 < 30000) {
            return e();
        }
        return null;
    }

    public static void b() {
        if (f25618i.incrementAndGet() == 1) {
            return;
        }
        Iterator it = p174kotlin.collections.p.g(f25619j, f25620k, f25621l).iterator();
        while (it.hasNext()) {
            ((AtomicLong) it.next()).set(-1L);
        }
        f25622m = "pending";
        f25623n.set(false);
    }

    public static void c(@NotNull Lane lane) {
        AtomicInteger atomicInteger;
        int i10;
        int iOrdinal;
        Intrinsics.checkNotNullParameter(lane, "lane");
        long jD = d();
        if (lane == Lane.IO) {
            f25615f.compareAndSet(-1L, jD);
        }
        int length = (1 << Lane.values().length) - 1;
        do {
            atomicInteger = f25617h;
            i10 = atomicInteger.get();
            iOrdinal = (1 << lane.ordinal()) | i10;
            if (i10 == iOrdinal) {
                break;
            }
        } while (!atomicInteger.compareAndSet(i10, iOrdinal));
        if (iOrdinal == length) {
            f25616g.compareAndSet(-1L, jD);
        }
    }

    public static long d() {
        try {
            return SystemClock.uptimeMillis();
        } catch (RuntimeException unused) {
            return System.nanoTime() / 1000000;
        }
    }

    @NotNull
    public static String e() {
        AtomicLong atomicLong = f25611b;
        long j10 = atomicLong.get();
        Long lValueOf = Long.valueOf(j10);
        if (j10 == -1) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : f25612c.get();
        b bVarA = f25624o.a();
        b bVarA2 = f25625p.a();
        StringBuilder sb2 = new StringBuilder("startup_timeline pools=");
        sb2.append(f25613d);
        sb2.append(" choice=\"");
        sb2.append(f25614e);
        sb2.append("\" pools_chosen_ms=");
        sb2.append(f(jLongValue, f25612c.get()));
        sb2.append(" io_ready_ms=");
        sb2.append(f(jLongValue, f25615f.get()));
        sb2.append(" lanes_ready_ms=");
        sb2.append(f(jLongValue, f25616g.get()));
        sb2.append(" init_attempts=");
        sb2.append(f25618i.get());
        sb2.append(" init_queued_ms=");
        sb2.append(f(jLongValue, f25619j.get()));
        sb2.append(" init_started_ms=");
        sb2.append(f(jLongValue, f25620k.get()));
        sb2.append(" init_ended_ms=");
        sb2.append(f(jLongValue, f25621l.get()));
        sb2.append(" init_result=");
        sb2.append(f25622m);
        sb2.append(" main_wait_ms=");
        sb2.append(bVarA.f25630a);
        sb2.append(" main_waits=");
        sb2.append(bVarA.f25631b);
        sb2.append(bVarA.a("main_wait"));
        sb2.append(" main_lane_build_ms=");
        sb2.append(bVarA2.f25630a);
        sb2.append(bVarA2.a("main_lane_build"));
        sb2.append(" origin=");
        sb2.append(atomicLong.get() != -1 ? "process" : "pools");
        return sb2.toString();
    }

    public static final String f(long j10, long j11) {
        return (j11 == -1 || j10 == -1) ? "-" : String.valueOf(j11 - j10);
    }
}
