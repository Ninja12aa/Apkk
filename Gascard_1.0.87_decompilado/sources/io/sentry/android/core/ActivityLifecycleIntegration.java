package io.sentry.android.core;

import B.C0036y;
import O2.U6;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import f5.C0984g;
import io.sentry.BaggageHeader;
import io.sentry.C1141b;
import io.sentry.C1178s0;
import io.sentry.FullyDisplayedReporter;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.Integration;
import io.sentry.P0;
import io.sentry.PropagationContext;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSamplingDecision;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.j1;
import io.sentry.n1;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import io.sentry.y1;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: o0, reason: collision with root package name */
    public static final long f8824o0 = TimeUnit.MINUTES.toNanos(1);

    /* renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f8825p0 = 0;

    /* renamed from: H, reason: collision with root package name */
    public final Application f8826H;

    /* renamed from: L, reason: collision with root package name */
    public final Q f8827L;

    /* renamed from: M, reason: collision with root package name */
    public IScopes f8828M;

    /* renamed from: Q, reason: collision with root package name */
    public SentryAndroidOptions f8829Q;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f8832Z;

    /* renamed from: c0, reason: collision with root package name */
    public ISpan f8835c0;

    /* renamed from: d0, reason: collision with root package name */
    public ITransaction f8836d0;

    /* renamed from: k0, reason: collision with root package name */
    public final n.H0 f8842k0;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8830X = false;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8831Y = false;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f8833a0 = false;

    /* renamed from: b0, reason: collision with root package name */
    public FullyDisplayedReporter f8834b0 = null;

    /* renamed from: e0, reason: collision with root package name */
    public final WeakHashMap f8837e0 = new WeakHashMap();

    /* renamed from: f0, reason: collision with root package name */
    public final WeakHashMap f8838f0 = new WeakHashMap();

    /* renamed from: g0, reason: collision with root package name */
    public final WeakHashMap f8839g0 = new WeakHashMap();
    public P0 h0 = new n1(0, 0);

    /* renamed from: i0, reason: collision with root package name */
    public Future f8840i0 = null;

    /* renamed from: j0, reason: collision with root package name */
    public final WeakHashMap f8841j0 = new WeakHashMap();

    /* renamed from: l0, reason: collision with root package name */
    public final AutoClosableReentrantLock f8843l0 = new Object();

    /* renamed from: m0, reason: collision with root package name */
    public boolean f8844m0 = false;

    /* renamed from: n0, reason: collision with root package name */
    public final AutoClosableReentrantLock f8845n0 = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public ActivityLifecycleIntegration(Application application, Q q6, n.H0 h0) {
        this.f8826H = application;
        this.f8827L = q6;
        this.f8842k0 = h0;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f8832Z = true;
        }
    }

    public static void c(ISpan iSpan, ISpan iSpan2) {
        P0 p02;
        if (iSpan != null && !iSpan.i()) {
            String l4 = iSpan.l();
            if (l4 == null || !l4.endsWith(" - Deadline Exceeded")) {
                l4 = iSpan.l() + " - Deadline Exceeded";
            }
            iSpan.e(l4);
            if (iSpan2 != null) {
                p02 = iSpan2.r();
            } else {
                p02 = null;
            }
            if (p02 == null) {
                p02 = iSpan.x();
            }
            o(iSpan, p02, y1.DEADLINE_EXCEEDED);
        }
    }

    public static void o(ISpan iSpan, P0 p02, y1 y1Var) {
        if (iSpan != null && !iSpan.i()) {
            if (y1Var == null) {
                if (iSpan.a() != null) {
                    y1Var = iSpan.a();
                } else {
                    y1Var = y1.OK;
                }
            }
            iSpan.t(y1Var, p02);
        }
    }

    public final void C(Activity activity) {
        Boolean bool;
        j1 j1Var;
        Long valueOf;
        P0 p02;
        TracesSamplingDecision tracesSamplingDecision;
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        Boolean bool2;
        boolean z8;
        j1 j1Var2;
        boolean z9;
        String str;
        String str2;
        P0 p03;
        SentryAndroidOptions sentryAndroidOptions;
        List singletonList;
        double doubleValue;
        TracesSamplingDecision tracesSamplingDecision2;
        TransactionContext transactionContext;
        ITransaction startTransaction;
        ITransaction iTransaction;
        String str3;
        String str4;
        boolean z10;
        boolean z11;
        WeakReference weakReference = new WeakReference(activity);
        if (this.f8828M != null && !this.f8841j0.containsKey(activity)) {
            if (!this.f8830X) {
                this.f8841j0.put(activity, C1178s0.f10314a);
                if (this.f8829Q.isEnableAutoTraceIdGeneration()) {
                    this.f8828M.configureScope(new p0(9));
                    return;
                }
                return;
            }
            for (Map.Entry entry : this.f8841j0.entrySet()) {
                q((ITransaction) entry.getValue(), (ISpan) this.f8837e0.get(entry.getKey()), (ISpan) this.f8838f0.get(entry.getKey()));
            }
            String simpleName = activity.getClass().getSimpleName();
            TimeSpan b6 = io.sentry.android.core.performance.g.c().b(this.f8829Q);
            if (P.h() && b6.e()) {
                j1 c6 = b6.c();
                if (io.sentry.android.core.performance.g.c().f9370H == io.sentry.android.core.performance.f.COLD) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                bool = Boolean.valueOf(z11);
                j1Var = c6;
            } else {
                bool = null;
                j1Var = null;
            }
            TransactionOptions transactionOptions = new TransactionOptions();
            long deadlineTimeout = this.f8829Q.getDeadlineTimeout();
            if (deadlineTimeout <= 0) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(deadlineTimeout);
            }
            transactionOptions.f8758h = valueOf;
            if (this.f8829Q.isEnableActivityLifecycleTracingAutoFinish()) {
                transactionOptions.f8757g = this.f8829Q.getIdleTimeout();
                transactionOptions.f7541a = true;
            }
            transactionOptions.f8756f = true;
            transactionOptions.f8759i = new C1110e(this, weakReference, simpleName);
            if (!this.f8833a0 && j1Var != null && bool != null) {
                TracesSamplingDecision tracesSamplingDecision3 = io.sentry.android.core.performance.g.c().f9380d0;
                io.sentry.android.core.performance.g.c().f9380d0 = null;
                tracesSamplingDecision = tracesSamplingDecision3;
                p02 = j1Var;
            } else {
                p02 = this.h0;
                tracesSamplingDecision = null;
            }
            transactionOptions.f7542b = p02;
            if (tracesSamplingDecision != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            transactionOptions.f8755e = z3;
            transactionOptions.f7544d = "auto.ui.activity";
            boolean l4 = io.sentry.android.core.performance.g.c().f9392q0.l();
            SentryId sentryId = io.sentry.android.core.performance.g.c().f9387l0;
            if (!l4 && sentryId != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!this.f8833a0 && j1Var != null && bool != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && this.f8829Q.isEnableStandaloneAppStartTracing() && !z4 && !l4) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                TransactionOptions transactionOptions2 = new TransactionOptions();
                transactionOptions2.f7543c = io.sentry.E0.OFF;
                transactionOptions2.f7542b = j1Var;
                if (tracesSamplingDecision != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                transactionOptions2.f8755e = z10;
                transactionOptions2.f7544d = "auto.app.start";
                bool2 = bool;
                z8 = l4;
                j1Var2 = j1Var;
                z9 = z4;
                ITransaction startTransaction2 = this.f8828M.startTransaction(new TransactionContext("App Start", io.sentry.protocol.x.COMPONENT, "app.start", tracesSamplingDecision), transactionOptions2);
                this.f8836d0 = startTransaction2;
                startTransaction2.g("app.vitals.start.screen", simpleName);
                String a6 = io.sentry.android.core.performance.g.c().a();
                if (a6 != null) {
                    this.f8836d0.g("app.vitals.start.reason", a6);
                }
            } else {
                bool2 = bool;
                z8 = l4;
                j1Var2 = j1Var;
                z9 = z4;
            }
            if (z7) {
                str = this.f8836d0.f().getValue();
                BaggageHeader v6 = this.f8836d0.v();
                if (v6 != null) {
                    str2 = v6.f8476a;
                }
                str2 = null;
            } else if (!z8 && (!z9 || ((p03 = io.sentry.android.core.performance.g.c().f9390o0) != null && p02.b(p03) > f8824o0))) {
                str = null;
                str2 = null;
            } else {
                str = io.sentry.android.core.performance.g.c().f9388m0;
                str2 = io.sentry.android.core.performance.g.c().f9389n0;
            }
            if (z8 && z6) {
                u.f0 f0Var = io.sentry.android.core.performance.g.c().f9392q0;
                AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) f0Var.f13240L;
                autoClosableReentrantLock.a();
                try {
                    ITransaction iTransaction2 = (ITransaction) f0Var.f13244Y;
                    if (iTransaction2 != null && !iTransaction2.i()) {
                        ((ITransaction) f0Var.f13244Y).g("app.vitals.start.screen", simpleName);
                    }
                    autoClosableReentrantLock.close();
                } finally {
                }
            }
            if (str == null || (sentryAndroidOptions = this.f8829Q) == null || !sentryAndroidOptions.isTracingEnabled()) {
                transactionContext = null;
            } else {
                ILogger logger = this.f8829Q.getLogger();
                if (str2 == null) {
                    singletonList = null;
                } else {
                    singletonList = Collections.singletonList(str2);
                }
                PropagationContext a7 = PropagationContext.a(logger, str, singletonList, this.f8829Q);
                Boolean bool3 = a7.f8648d;
                C1141b c1141b = a7.f8649e;
                if (bool3 == null) {
                    tracesSamplingDecision2 = null;
                } else {
                    Double d6 = c1141b.f9786c;
                    Double d7 = c1141b.f9787d;
                    if (d7 == null) {
                        doubleValue = 0.0d;
                    } else {
                        doubleValue = d7.doubleValue();
                    }
                    tracesSamplingDecision2 = new TracesSamplingDecision(bool3, d6, Double.valueOf(doubleValue));
                }
                transactionContext = new TransactionContext(a7.f8645a, a7.f8646b, null, tracesSamplingDecision2, c1141b);
                transactionContext.f8752i0 = simpleName;
                transactionContext.f8753j0 = io.sentry.protocol.x.COMPONENT;
                transactionContext.f10465X = "ui.load";
            }
            if (transactionContext != null) {
                startTransaction = this.f8828M.startTransaction(transactionContext, transactionOptions);
            } else {
                startTransaction = this.f8828M.startTransaction(new TransactionContext(simpleName, io.sentry.protocol.x.COMPONENT, "ui.load", tracesSamplingDecision), transactionOptions);
            }
            ITransaction iTransaction3 = startTransaction;
            if (z9 || z8) {
                io.sentry.android.core.performance.g.c().f9387l0 = null;
                io.sentry.android.core.performance.g.c().f9388m0 = null;
                io.sentry.android.core.performance.g.c().f9389n0 = null;
            }
            boolean z12 = z6;
            C0984g c0984g = new C0984g(1);
            c0984g.f7544d = "auto.ui.activity";
            if (z12 && !z7 && !this.f8829Q.isEnableStandaloneAppStartTracing()) {
                if (bool2.booleanValue()) {
                    str3 = "app.start.cold";
                } else {
                    str3 = "app.start.warm";
                }
                String str5 = str3;
                if (bool2.booleanValue()) {
                    str4 = "Cold Start";
                } else {
                    str4 = "Warm Start";
                }
                iTransaction = iTransaction3;
                this.f8835c0 = iTransaction.c(str5, str4, j1Var2, Instrumenter.SENTRY, c0984g);
                b(null);
            } else {
                iTransaction = iTransaction3;
            }
            String concat = simpleName.concat(" initial display");
            Instrumenter instrumenter = Instrumenter.SENTRY;
            P0 p04 = p02;
            ISpan c7 = iTransaction.c("ui.load.initial_display", concat, p04, instrumenter, c0984g);
            this.f8837e0.put(activity, c7);
            if (this.f8831Y && this.f8834b0 != null && this.f8829Q != null) {
                ISpan c8 = iTransaction.c("ui.load.full_display", simpleName.concat(" full display"), p04, instrumenter, c0984g);
                try {
                    this.f8838f0.put(activity, c8);
                    this.f8840i0 = this.f8829Q.getExecutorService().b(new U1.y(this, c8, c7), 25000L);
                } catch (RejectedExecutionException e5) {
                    this.f8829Q.getLogger().E(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e5);
                }
            }
            this.f8828M.configureScope(new A.h(this, 20, iTransaction));
            this.f8841j0.put(activity, iTransaction);
        }
    }

    public final ITransaction a(j1 j1Var, TracesSamplingDecision tracesSamplingDecision, boolean z3) {
        boolean z4;
        Long valueOf;
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.f7543c = io.sentry.E0.OFF;
        transactionOptions.f7542b = j1Var;
        transactionOptions.f7544d = "auto.app.start";
        if (tracesSamplingDecision != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        transactionOptions.f8755e = z4;
        String str = null;
        if (z3) {
            transactionOptions.f8756f = true;
            long deadlineTimeout = this.f8829Q.getDeadlineTimeout();
            if (deadlineTimeout <= 0) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(deadlineTimeout);
            }
            transactionOptions.f8758h = valueOf;
            transactionOptions.f8759i = new f3.p(20);
        }
        ITransaction startTransaction = this.f8828M.startTransaction(new TransactionContext("App Start", io.sentry.protocol.x.COMPONENT, "app.start", tracesSamplingDecision), transactionOptions);
        String a6 = c6.a();
        if (a6 != null) {
            startTransaction.g("app.vitals.start.reason", a6);
        }
        c6.f9387l0 = startTransaction.o().f10461H;
        c6.f9388m0 = startTransaction.f().getValue();
        BaggageHeader v6 = startTransaction.v();
        if (v6 != null) {
            str = v6.f8476a;
        }
        c6.f9389n0 = str;
        return startTransaction;
    }

    public final void b(P0 p02) {
        if (p02 == null) {
            TimeSpan b6 = io.sentry.android.core.performance.g.c().b(this.f8829Q);
            if (b6.f()) {
                p02 = new j1(b6.b() * 1000000);
            } else {
                p02 = null;
            }
        }
        if (this.f8830X && p02 != null) {
            o(this.f8835c0, p02, null);
            ITransaction iTransaction = this.f8836d0;
            if (iTransaction != null && !iTransaction.i()) {
                this.f8836d0.t(y1.OK, p02);
            }
            io.sentry.android.core.performance.g.c().f9392q0.h(p02);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8826H.unregisterActivityLifecycleCallbacks(this);
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        c6.f9386k0 = null;
        u.f0 f0Var = c6.f9392q0;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) f0Var.f13240L;
        autoClosableReentrantLock.a();
        try {
            f0Var.f13242Q = null;
            autoClosableReentrantLock.close();
            SentryAndroidOptions sentryAndroidOptions = this.f8829Q;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
            }
            n.H0 h0 = this.f8842k0;
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) h0.f11852Y;
            autoClosableReentrantLock2.a();
            try {
                if (h0.h()) {
                    h0.m(new androidx.lifecycle.G(9, h0), "FrameMetricsAggregator.stop");
                    r2.o oVar = ((FrameMetricsAggregator) ((LazyEvaluator) h0.f11847H).a()).f5790a;
                    Object obj = oVar.f12532b;
                    oVar.f12532b = new SparseIntArray[9];
                }
                ((ConcurrentHashMap) h0.f11849M).clear();
                autoClosableReentrantLock2.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        FullyDisplayedReporter fullyDisplayedReporter;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.f8832Z) {
            onActivityPreCreated(activity, bundle);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8843l0;
        autoClosableReentrantLock.a();
        try {
            if (this.f8828M != null && (sentryAndroidOptions = this.f8829Q) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                this.f8828M.configureScope(new O3.n(U6.a(activity), 18));
            }
            C(activity);
            ISpan iSpan = (ISpan) this.f8837e0.get(activity);
            ISpan iSpan2 = (ISpan) this.f8838f0.get(activity);
            this.f8833a0 = true;
            if (this.f8830X && iSpan != null && iSpan2 != null && (fullyDisplayedReporter = this.f8834b0) != null) {
                fullyDisplayedReporter.f8554a.add(new C1112f(this, iSpan, iSpan2));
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap = this.f8838f0;
        WeakHashMap weakHashMap2 = this.f8837e0;
        WeakHashMap weakHashMap3 = this.f8839g0;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8843l0;
        autoClosableReentrantLock.a();
        try {
            io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) weakHashMap3.remove(activity);
            if (bVar != null) {
                ISpan iSpan = bVar.f9361d;
                if (iSpan != null && !iSpan.i()) {
                    bVar.f9361d.p(y1.CANCELLED);
                }
                bVar.f9361d = null;
                ISpan iSpan2 = bVar.f9362e;
                if (iSpan2 != null && !iSpan2.i()) {
                    bVar.f9362e.p(y1.CANCELLED);
                }
                bVar.f9362e = null;
            }
            boolean z3 = this.f8830X;
            WeakHashMap weakHashMap4 = this.f8841j0;
            if (z3) {
                ISpan iSpan3 = this.f8835c0;
                y1 y1Var = y1.CANCELLED;
                if (iSpan3 != null && !iSpan3.i()) {
                    iSpan3.p(y1Var);
                }
                ITransaction iTransaction = this.f8836d0;
                if (iTransaction != null && !iTransaction.i()) {
                    this.f8836d0.p(y1Var);
                }
                ISpan iSpan4 = (ISpan) weakHashMap2.get(activity);
                ISpan iSpan5 = (ISpan) weakHashMap.get(activity);
                y1 y1Var2 = y1.DEADLINE_EXCEEDED;
                if (iSpan4 != null && !iSpan4.i()) {
                    iSpan4.p(y1Var2);
                }
                c(iSpan5, iSpan4);
                Future future = this.f8840i0;
                if (future != null) {
                    future.cancel(false);
                    this.f8840i0 = null;
                }
                if (this.f8830X) {
                    q((ITransaction) weakHashMap4.get(activity), null, null);
                }
                this.f8835c0 = null;
                this.f8836d0 = null;
                weakHashMap2.remove(activity);
                weakHashMap.remove(activity);
            }
            weakHashMap4.remove(activity);
            if (weakHashMap4.isEmpty() && !activity.isChangingConfigurations()) {
                this.f8833a0 = false;
                this.h0 = new n1(0L, 0L);
                weakHashMap3.clear();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8843l0;
        autoClosableReentrantLock.a();
        try {
            if (!this.f8832Z) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.f8839g0.get(activity);
        if (bVar != null) {
            ISpan iSpan = this.f8836d0;
            if (iSpan == null && (iSpan = this.f8835c0) == null) {
                iSpan = (ISpan) this.f8841j0.get(activity);
            }
            if (bVar.f9359b != null && iSpan != null) {
                ISpan a6 = io.sentry.android.core.performance.b.a(iSpan, bVar.f9358a.concat(".onCreate"), bVar.f9359b);
                bVar.f9361d = a6;
                a6.u();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.f8839g0.get(activity);
        if (bVar != null) {
            ISpan iSpan = this.f8836d0;
            if (iSpan == null && (iSpan = this.f8835c0) == null) {
                iSpan = (ISpan) this.f8841j0.get(activity);
            }
            if (bVar.f9360c != null && iSpan != null) {
                ISpan a6 = io.sentry.android.core.performance.b.a(iSpan, bVar.f9358a.concat(".onStart"), bVar.f9360c);
                bVar.f9362e = a6;
                a6.u();
            }
            ISpan iSpan2 = bVar.f9361d;
            if (iSpan2 != null && bVar.f9362e != null) {
                P0 r6 = iSpan2.r();
                P0 r7 = bVar.f9362e.r();
                if (r6 != null && r7 != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    AbstractC1122k.f9307a.getClass();
                    n1 n1Var = new n1();
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long millis = timeUnit.toMillis(n1Var.b(bVar.f9361d.x()));
                    long millis2 = timeUnit.toMillis(n1Var.b(r6));
                    long millis3 = timeUnit.toMillis(n1Var.b(bVar.f9362e.x()));
                    long millis4 = timeUnit.toMillis(n1Var.b(r7));
                    io.sentry.android.core.performance.c cVar = new io.sentry.android.core.performance.c();
                    String l4 = bVar.f9361d.l();
                    long millis5 = timeUnit.toMillis(bVar.f9361d.x().e());
                    TimeSpan timeSpan = cVar.f9363H;
                    timeSpan.f9354H = l4;
                    timeSpan.f9355L = millis5;
                    timeSpan.f9356M = uptimeMillis - millis;
                    timeSpan.f9357Q = uptimeMillis - millis2;
                    String l6 = bVar.f9362e.l();
                    long millis6 = timeUnit.toMillis(bVar.f9362e.x().e());
                    TimeSpan timeSpan2 = cVar.f9364L;
                    timeSpan2.f9354H = l6;
                    timeSpan2.f9355L = millis6;
                    timeSpan2.f9356M = uptimeMillis - millis3;
                    timeSpan2.f9357Q = uptimeMillis - millis4;
                    io.sentry.android.core.performance.g.c().f9377a0.add(cVar);
                }
            }
        }
        b(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        P0 n1Var;
        io.sentry.android.core.performance.b bVar = new io.sentry.android.core.performance.b(activity.getClass().getName());
        this.f8839g0.put(activity, bVar);
        if (this.f8833a0) {
            return;
        }
        IScopes iScopes = this.f8828M;
        if (iScopes != null) {
            n1Var = iScopes.getOptions().getDateProvider().a();
        } else {
            AbstractC1122k.f9307a.getClass();
            n1Var = new n1();
        }
        this.h0 = n1Var;
        bVar.f9359b = n1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPrePaused(Activity activity) {
        P0 n1Var;
        this.f8833a0 = true;
        IScopes iScopes = this.f8828M;
        if (iScopes != null) {
            n1Var = iScopes.getOptions().getDateProvider().a();
        } else {
            AbstractC1122k.f9307a.getClass();
            n1Var = new n1();
        }
        this.h0 = n1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        P0 n1Var;
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.f8839g0.get(activity);
        if (bVar != null) {
            SentryAndroidOptions sentryAndroidOptions = this.f8829Q;
            if (sentryAndroidOptions != null) {
                n1Var = sentryAndroidOptions.getDateProvider().a();
            } else {
                AbstractC1122k.f9307a.getClass();
                n1Var = new n1();
            }
            bVar.f9360c = n1Var;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8843l0;
        autoClosableReentrantLock.a();
        try {
            if (!this.f8832Z) {
                onActivityPostStarted(activity);
            }
            if (this.f8830X) {
                final ISpan iSpan = (ISpan) this.f8837e0.get(activity);
                final ISpan iSpan2 = (ISpan) this.f8838f0.get(activity);
                if (activity.getWindow() != null) {
                    final int i6 = 0;
                    io.sentry.android.core.internal.util.i.a(activity, new Runnable(this) { // from class: io.sentry.android.core.g

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ ActivityLifecycleIntegration f9124L;

                        {
                            this.f9124L = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = i6;
                            ISpan iSpan3 = iSpan;
                            ISpan iSpan4 = iSpan2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f9124L;
                            switch (i7) {
                                case 0:
                                    int i8 = ActivityLifecycleIntegration.f8825p0;
                                    activityLifecycleIntegration.t(iSpan4, iSpan3);
                                    return;
                                default:
                                    int i9 = ActivityLifecycleIntegration.f8825p0;
                                    activityLifecycleIntegration.t(iSpan4, iSpan3);
                                    return;
                            }
                        }
                    }, this.f8827L);
                } else {
                    final int i7 = 1;
                    new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.g

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ ActivityLifecycleIntegration f9124L;

                        {
                            this.f9124L = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i72 = i7;
                            ISpan iSpan3 = iSpan;
                            ISpan iSpan4 = iSpan2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f9124L;
                            switch (i72) {
                                case 0:
                                    int i8 = ActivityLifecycleIntegration.f8825p0;
                                    activityLifecycleIntegration.t(iSpan4, iSpan3);
                                    return;
                                default:
                                    int i9 = ActivityLifecycleIntegration.f8825p0;
                                    activityLifecycleIntegration.t(iSpan4, iSpan3);
                                    return;
                            }
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8843l0;
        autoClosableReentrantLock.a();
        try {
            if (!this.f8832Z) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.f8830X) {
                this.f8842k0.a(activity);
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

    public final void q(ITransaction iTransaction, ISpan iSpan, ISpan iSpan2) {
        if (iTransaction != null && !iTransaction.i()) {
            y1 y1Var = y1.DEADLINE_EXCEEDED;
            if (iSpan != null && !iSpan.i()) {
                iSpan.p(y1Var);
            }
            c(iSpan2, iSpan);
            Future future = this.f8840i0;
            if (future != null) {
                future.cancel(false);
                this.f8840i0 = null;
            }
            y1 a6 = iTransaction.a();
            if (a6 == null) {
                a6 = y1.OK;
            }
            iTransaction.p(a6);
            IScopes iScopes = this.f8828M;
            if (iScopes != null) {
                iScopes.configureScope(new C0036y(this, 29, iTransaction));
            }
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        boolean z3;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8829Q = sentryAndroidOptions;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f8828M = iScopes;
        SentryAndroidOptions sentryAndroidOptions2 = this.f8829Q;
        if (sentryAndroidOptions2.isTracingEnabled() && sentryAndroidOptions2.isEnableAutoActivityLifecycleTracing()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f8830X = z3;
        this.f8834b0 = this.f8829Q.getFullyDisplayedReporter();
        this.f8831Y = this.f8829Q.isEnableTimeToFullDisplayTracing();
        this.f8826H.registerActivityLifecycleCallbacks(this);
        if (this.f8830X && this.f8829Q.isEnableStandaloneAppStartTracing()) {
            io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
            c6.f9386k0 = new C1108d(this);
            if (c6.f9381e0 && c6.f9383g0.get() == 0 && !c6.h0.get() && c6.f9384i0.compareAndSet(false, true)) {
                Looper.getMainLooper().getQueue().addIdleHandler(new io.sentry.android.core.performance.d(c6));
            }
            u.f0 f0Var = c6.f9392q0;
            C1108d c1108d = new C1108d(this);
            AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) f0Var.f13240L;
            autoClosableReentrantLock.a();
            try {
                f0Var.f13242Q = c1108d;
                autoClosableReentrantLock.close();
                io.sentry.util.a.a("StandaloneAppStart");
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        this.f8829Q.getLogger().r(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        io.sentry.util.a.a("ActivityLifecycle");
    }

    public final void t(ISpan iSpan, ISpan iSpan2) {
        P0 p02;
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        TimeSpan timeSpan = c6.f9373Q;
        TimeSpan timeSpan2 = c6.f9374X;
        SentryAndroidOptions sentryAndroidOptions = this.f8829Q;
        if (sentryAndroidOptions != null) {
            p02 = sentryAndroidOptions.getDateProvider().a();
        } else {
            p02 = null;
        }
        if (timeSpan.e() && timeSpan.d()) {
            j1 c7 = timeSpan.c();
            if (p02 != null && c7 != null) {
                timeSpan.f9357Q = timeSpan.f9356M + TimeUnit.NANOSECONDS.toMillis(p02.b(c7));
            } else {
                timeSpan.f9357Q = SystemClock.uptimeMillis();
            }
        }
        if (timeSpan2.e() && timeSpan2.d()) {
            j1 c8 = timeSpan2.c();
            if (p02 != null && c8 != null) {
                timeSpan2.f9357Q = timeSpan2.f9356M + TimeUnit.NANOSECONDS.toMillis(p02.b(c8));
            } else {
                timeSpan2.f9357Q = SystemClock.uptimeMillis();
            }
        }
        b(p02);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8845n0;
        autoClosableReentrantLock.a();
        try {
            if (this.f8829Q != null && iSpan2 != null && p02 != null) {
                long millis = TimeUnit.NANOSECONDS.toMillis(p02.b(iSpan2.x()));
                Long valueOf = Long.valueOf(millis);
                io.sentry.W w6 = io.sentry.W.MILLISECOND;
                iSpan2.n("time_to_initial_display", valueOf, w6);
                if (iSpan != null && this.f8844m0) {
                    this.f8844m0 = false;
                    iSpan2.n("time_to_full_display", Long.valueOf(millis), w6);
                    iSpan.n("time_to_full_display", Long.valueOf(millis), w6);
                    o(iSpan, p02, null);
                }
                o(iSpan2, p02, null);
            } else {
                if (iSpan2 != null && !iSpan2.i()) {
                    iSpan2.u();
                }
                if (this.f8844m0 && iSpan != null && !iSpan.i()) {
                    iSpan.u();
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
