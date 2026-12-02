package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import io.sentry.ILogger;
import io.sentry.ITransaction;
import io.sentry.ITransactionProfiler;
import io.sentry.ProfilingTraceData;
import io.sentry.ScopesAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.s1;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1136y implements ITransactionProfiler {

    /* renamed from: H, reason: collision with root package name */
    public final Context f9446H;

    /* renamed from: L, reason: collision with root package name */
    public final ILogger f9447L;

    /* renamed from: M, reason: collision with root package name */
    public final String f9448M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f9449Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f9450X;

    /* renamed from: Y, reason: collision with root package name */
    public final io.sentry.util.f f9451Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Q f9452Z;

    /* renamed from: c0, reason: collision with root package name */
    public final SentryFrameMetricsCollector f9455c0;

    /* renamed from: d0, reason: collision with root package name */
    public volatile io.sentry.D0 f9456d0;

    /* renamed from: f0, reason: collision with root package name */
    public long f9458f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f9459g0;
    public Date h0;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9453a0 = false;

    /* renamed from: b0, reason: collision with root package name */
    public final AtomicBoolean f9454b0 = new AtomicBoolean(false);

    /* renamed from: e0, reason: collision with root package name */
    public volatile C1134w f9457e0 = null;

    /* renamed from: i0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9460i0 = new Object();

    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1136y(Context context, Q q6, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, boolean z3, int i6, io.sentry.util.f fVar) {
        Context applicationContext = context.getApplicationContext();
        this.f9446H = applicationContext != null ? applicationContext : context;
        io.sentry.util.a.s("ILogger is required", iLogger);
        this.f9447L = iLogger;
        this.f9455c0 = sentryFrameMetricsCollector;
        io.sentry.util.a.s("The BuildInfoProvider is required.", q6);
        this.f9452Z = q6;
        this.f9448M = str;
        this.f9449Q = z3;
        this.f9450X = i6;
        this.f9451Y = fVar;
        this.h0 = new Date();
    }

    @Override // io.sentry.ITransactionProfiler
    public final ProfilingTraceData a(s1 s1Var, List list, SentryOptions sentryOptions) {
        return b(s1Var.f10319e, s1Var.f10315a.toString(), s1Var.f10316b.f10382c.f10461H.toString(), false, list, sentryOptions);
    }

    public final ProfilingTraceData b(String str, String str2, String str3, boolean z3, List list, SentryOptions sentryOptions) {
        Long l4;
        String str4;
        String str5;
        String str6;
        this.f9452Z.getClass();
        int i6 = Build.VERSION.SDK_INT;
        if (this.f9457e0 != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9460i0;
            autoClosableReentrantLock.a();
            try {
                io.sentry.D0 d02 = this.f9456d0;
                if (d02 != null && d02.f8491H.equals(str2)) {
                    this.f9456d0 = null;
                    autoClosableReentrantLock.close();
                    this.f9447L.r(SentryLevel.DEBUG, "Transaction %s (%s) finished.", str, str3);
                    C1132u a6 = this.f9457e0.a(list, false);
                    this.f9454b0.set(false);
                    if (a6 != null) {
                        long j = a6.f9415a - this.f9458f0;
                        ArrayList arrayList = new ArrayList(1);
                        arrayList.add(d02);
                        long j6 = a6.f9415a;
                        long j7 = this.f9458f0;
                        long j8 = a6.f9416b;
                        long j9 = this.f9459g0;
                        if (d02.f8495X == null) {
                            d02.f8495X = Long.valueOf(j6 - j7);
                            d02.f8494Q = Long.valueOf(d02.f8494Q.longValue() - j7);
                            d02.f8497Z = Long.valueOf(j8 - j9);
                            d02.f8496Y = Long.valueOf(d02.f8496Y.longValue() - j9);
                        }
                        if (sentryOptions instanceof SentryAndroidOptions) {
                            l4 = V.c(this.f9446H, (SentryAndroidOptions) sentryOptions).f9022h;
                        } else {
                            l4 = null;
                        }
                        if (l4 != null) {
                            str4 = Long.toString(l4.longValue());
                        } else {
                            str4 = "0";
                        }
                        String str7 = str4;
                        String[] strArr = Build.SUPPORTED_ABIS;
                        File file = a6.f9417c;
                        Date date = this.h0;
                        String l6 = Long.toString(j);
                        this.f9452Z.getClass();
                        if (strArr != null && strArr.length > 0) {
                            str5 = strArr[0];
                        } else {
                            str5 = "";
                        }
                        String str8 = str5;
                        io.sentry.A a7 = new io.sentry.A(2);
                        this.f9452Z.getClass();
                        String str9 = Build.MANUFACTURER;
                        this.f9452Z.getClass();
                        String str10 = Build.MODEL;
                        this.f9452Z.getClass();
                        String str11 = Build.VERSION.RELEASE;
                        Boolean b6 = this.f9452Z.b();
                        String proguardUuid = sentryOptions.getProguardUuid();
                        String release = sentryOptions.getRelease();
                        String environment = sentryOptions.getEnvironment();
                        if (!a6.f9419e && !z3) {
                            str6 = "normal";
                        } else {
                            str6 = "timeout";
                        }
                        return new ProfilingTraceData(file, date, arrayList, str, str2, str3, l6, i6, str8, a7, str9, str10, str11, b6, str7, proguardUuid, release, environment, str6, a6.f9418d);
                    }
                } else {
                    this.f9447L.r(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
                    autoClosableReentrantLock.close();
                    return null;
                }
            } finally {
            }
        }
        return null;
    }

    @Override // io.sentry.ITransactionProfiler
    public final void close() {
        C1136y c1136y;
        io.sentry.D0 d02 = this.f9456d0;
        if (d02 != null) {
            c1136y = this;
            c1136y.b(d02.f8493M, d02.f8491H, d02.f8492L, true, null, ScopesAdapter.getInstance().getOptions());
        } else {
            c1136y = this;
        }
        c1136y.f9454b0.set(false);
        if (c1136y.f9457e0 != null) {
            C1134w c1134w = c1136y.f9457e0;
            AutoClosableReentrantLock autoClosableReentrantLock = c1134w.f9442o;
            autoClosableReentrantLock.a();
            try {
                Future future = c1134w.f9432d;
                if (future != null) {
                    future.cancel(true);
                    c1134w.f9432d = null;
                }
                if (c1134w.f9441n) {
                    c1134w.a(null, true);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public final boolean d() {
        return this.f9454b0.get();
    }

    @Override // io.sentry.ITransactionProfiler
    public final void f(ITransaction iTransaction) {
        if (this.f9454b0.get() && this.f9456d0 == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9460i0;
            autoClosableReentrantLock.a();
            try {
                if (this.f9454b0.get() && this.f9456d0 == null) {
                    this.f9456d0 = new io.sentry.D0(iTransaction, Long.valueOf(this.f9458f0), Long.valueOf(this.f9459g0));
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

    @Override // io.sentry.ITransactionProfiler
    public final void start() {
        C1133v c6;
        this.f9452Z.getClass();
        if (!this.f9454b0.getAndSet(true)) {
            if (!this.f9453a0) {
                this.f9453a0 = true;
                if (!this.f9449Q) {
                    this.f9447L.r(SentryLevel.INFO, "Profiling is disabled in options.", new Object[0]);
                } else {
                    String str = this.f9448M;
                    if (str == null) {
                        this.f9447L.r(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                    } else {
                        int i6 = this.f9450X;
                        if (i6 <= 0) {
                            this.f9447L.r(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i6));
                        } else {
                            this.f9457e0 = new C1134w(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f9450X, this.f9455c0, this.f9451Y, this.f9447L);
                        }
                    }
                }
            }
            if (this.f9457e0 == null || (c6 = this.f9457e0.c()) == null) {
                if (this.f9457e0 != null && this.f9457e0.f9441n) {
                    this.f9447L.r(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
                    return;
                }
                AutoClosableReentrantLock autoClosableReentrantLock = this.f9460i0;
                autoClosableReentrantLock.a();
                try {
                    this.f9456d0 = null;
                    autoClosableReentrantLock.close();
                    this.f9454b0.set(false);
                } finally {
                }
            } else {
                this.f9458f0 = c6.f9422a;
                this.f9459g0 = c6.f9423b;
                this.h0 = (Date) c6.f9424c;
                this.f9447L.r(SentryLevel.DEBUG, "Profiler started.", new Object[0]);
            }
        }
    }
}
