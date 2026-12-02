package io.sentry.android.core;

import O2.S6;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.C1186w0;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134w {

    /* renamed from: b, reason: collision with root package name */
    public final File f9430b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9431c;

    /* renamed from: f, reason: collision with root package name */
    public String f9434f;

    /* renamed from: g, reason: collision with root package name */
    public final SentryFrameMetricsCollector f9435g;

    /* renamed from: l, reason: collision with root package name */
    public final io.sentry.util.f f9439l;

    /* renamed from: m, reason: collision with root package name */
    public final ILogger f9440m;

    /* renamed from: a, reason: collision with root package name */
    public long f9429a = 0;

    /* renamed from: d, reason: collision with root package name */
    public Future f9432d = null;

    /* renamed from: e, reason: collision with root package name */
    public File f9433e = null;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f9436h = new ArrayDeque();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayDeque f9437i = new ArrayDeque();
    public final ArrayDeque j = new ArrayDeque();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f9438k = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f9441n = false;

    /* renamed from: o, reason: collision with root package name */
    public final AutoClosableReentrantLock f9442o = new Object();

    /* JADX WARN: Type inference failed for: r0v7, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1134w(String str, int i6, SentryFrameMetricsCollector sentryFrameMetricsCollector, io.sentry.util.f fVar, ILogger iLogger) {
        io.sentry.util.a.s("TracesFilesDirPath is required", str);
        this.f9430b = new File(str);
        this.f9431c = i6;
        io.sentry.util.a.s("Logger is required", iLogger);
        this.f9440m = iLogger;
        this.f9439l = fVar;
        io.sentry.util.a.s("SentryFrameMetricsCollector is required", sentryFrameMetricsCollector);
        this.f9435g = sentryFrameMetricsCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1132u a(List list, boolean z3) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9442o;
        autoClosableReentrantLock.a();
        try {
            if (!this.f9441n) {
                this.f9440m.r(SentryLevel.WARNING, "Profiler not running", new Object[0]);
                autoClosableReentrantLock.close();
                return null;
            }
            try {
                Debug.stopMethodTracing();
            } finally {
                try {
                    this.f9441n = false;
                    this.f9435g.d(this.f9434f);
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long elapsedCpuTime = Process.getElapsedCpuTime();
                    if (this.f9433e != null) {
                    }
                } catch (Throwable th) {
                }
            }
            this.f9441n = false;
            this.f9435g.d(this.f9434f);
            long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            long elapsedCpuTime2 = Process.getElapsedCpuTime();
            if (this.f9433e != null) {
                this.f9440m.r(SentryLevel.ERROR, "Trace file does not exists", new Object[0]);
                autoClosableReentrantLock.close();
                return null;
            }
            if (!this.f9437i.isEmpty()) {
                this.f9438k.put("slow_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", this.f9437i));
            }
            if (!this.j.isEmpty()) {
                this.f9438k.put("frozen_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", this.j));
            }
            if (!this.f9436h.isEmpty()) {
                this.f9438k.put("screen_frame_rates", new io.sentry.profilemeasurements.a("hz", this.f9436h));
            }
            b(list);
            Future future = this.f9432d;
            if (future != null) {
                future.cancel(true);
                this.f9432d = null;
            }
            C1132u c1132u = new C1132u(elapsedRealtimeNanos2, elapsedCpuTime2, z3, this.f9433e, this.f9438k);
            autoClosableReentrantLock.close();
            return c1132u;
        } finally {
        }
    }

    public final void b(List list) {
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f9429a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C1186w0 c1186w0 = (C1186w0) it.next();
                        long j = c1186w0.f10460g;
                        long j6 = j + elapsedRealtimeNanos;
                        if (c1186w0.f10455b) {
                            arrayDeque3.add(new io.sentry.profilemeasurements.b(Long.valueOf(j6), Double.valueOf(c1186w0.f10454a), j));
                        }
                        if (c1186w0.f10457d) {
                            arrayDeque.add(new io.sentry.profilemeasurements.b(Long.valueOf(j6), Long.valueOf(c1186w0.f10456c), j));
                        }
                        if (c1186w0.f10459f) {
                            arrayDeque2.add(new io.sentry.profilemeasurements.b(Long.valueOf(j6), Long.valueOf(c1186w0.f10458e), j));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f9438k.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f9438k.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque));
            }
            if (!arrayDeque2.isEmpty()) {
                this.f9438k.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
            }
        }
    }

    public final C1133v c() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9442o;
        autoClosableReentrantLock.a();
        try {
            int i6 = this.f9431c;
            if (i6 == 0) {
                this.f9440m.r(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i6));
                autoClosableReentrantLock.close();
                return null;
            }
            if (this.f9441n) {
                this.f9440m.r(SentryLevel.WARNING, "Profiling has already started...", new Object[0]);
                autoClosableReentrantLock.close();
                return null;
            }
            this.f9433e = new File(this.f9430b, S6.a().concat(".trace"));
            this.f9438k.clear();
            this.f9436h.clear();
            this.f9437i.clear();
            this.j.clear();
            this.f9434f = this.f9435g.c(new C1131t(0, this));
            try {
                io.sentry.util.f fVar = this.f9439l;
                if (fVar != null) {
                    this.f9432d = ((ISentryExecutorService) fVar.f()).b(new androidx.lifecycle.G(11, this), 30000L);
                }
            } catch (RejectedExecutionException e5) {
                this.f9440m.E(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e5);
            }
            this.f9429a = SystemClock.elapsedRealtimeNanos();
            Date date = new Date();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            try {
                Debug.startMethodTracingSampling(this.f9433e.getPath(), 3000000, this.f9431c);
                this.f9441n = true;
                C1133v c1133v = new C1133v(this.f9429a, elapsedCpuTime, date);
                autoClosableReentrantLock.close();
                return c1133v;
            } catch (Throwable th) {
                a(null, false);
                this.f9440m.E(SentryLevel.ERROR, "Unable to start a profile: ", th);
                this.f9441n = false;
                autoClosableReentrantLock.close();
                return null;
            }
        } finally {
        }
    }
}
