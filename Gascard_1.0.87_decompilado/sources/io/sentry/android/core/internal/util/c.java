package io.sentry.android.core.internal.util;

import L0.C0115b;
import O2.W6;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import io.sentry.E;
import io.sentry.IConnectionStatusProvider;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.G;
import io.sentry.android.core.J;
import io.sentry.android.core.P;
import io.sentry.android.core.Q;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.time.MonotonicTicker;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements IConnectionStatusProvider, G {

    /* renamed from: f0, reason: collision with root package name */
    public static volatile ConnectivityManager f9248f0;

    /* renamed from: H, reason: collision with root package name */
    public final Context f9252H;

    /* renamed from: L, reason: collision with root package name */
    public final SentryAndroidOptions f9253L;

    /* renamed from: M, reason: collision with root package name */
    public final Q f9254M;

    /* renamed from: Q, reason: collision with root package name */
    public final MonotonicTicker f9255Q;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f9256X;

    /* renamed from: Z, reason: collision with root package name */
    public volatile b f9258Z;

    /* renamed from: a0, reason: collision with root package name */
    public volatile NetworkCapabilities f9259a0;

    /* renamed from: b0, reason: collision with root package name */
    public volatile Network f9260b0;

    /* renamed from: c0, reason: collision with root package name */
    public volatile C0115b f9261c0;

    /* renamed from: e0, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9247e0 = new Object();

    /* renamed from: g0, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9249g0 = new Object();
    public static final ArrayList h0 = new ArrayList();

    /* renamed from: i0, reason: collision with root package name */
    public static final int[] f9250i0 = {1, 0, 3, 2};

    /* renamed from: j0, reason: collision with root package name */
    public static final int[] f9251j0 = new int[2];

    /* renamed from: Y, reason: collision with root package name */
    public final AutoClosableReentrantLock f9257Y = new Object();

    /* renamed from: d0, reason: collision with root package name */
    public final AtomicBoolean f9262d0 = new AtomicBoolean(false);

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public c(Context context, SentryAndroidOptions sentryAndroidOptions, Q q6, MonotonicTicker monotonicTicker) {
        Context applicationContext = context.getApplicationContext();
        this.f9252H = applicationContext != null ? applicationContext : context;
        this.f9253L = sentryAndroidOptions;
        this.f9254M = q6;
        this.f9255Q = monotonicTicker;
        this.f9261c0 = new C0115b(2, monotonicTicker.a(), monotonicTicker);
        this.f9256X = new ArrayList();
        int[] iArr = f9251j0;
        iArr[0] = 12;
        iArr[1] = 16;
        H(new a(this, 0));
        J.f8932X.a(this);
    }

    public static ConnectivityManager E(Context context, ILogger iLogger) {
        if (f9248f0 != null) {
            return f9248f0;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = f9247e0;
        autoClosableReentrantLock.a();
        try {
            if (f9248f0 != null) {
                ConnectivityManager connectivityManager = f9248f0;
                autoClosableReentrantLock.close();
                return connectivityManager;
            }
            f9248f0 = (ConnectivityManager) context.getSystemService("connectivity");
            if (f9248f0 == null) {
                iLogger.r(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
            }
            ConnectivityManager connectivityManager2 = f9248f0;
            autoClosableReentrantLock.close();
            return connectivityManager2;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean a(Context context, ILogger iLogger, Q q6, ConnectivityManager.NetworkCallback networkCallback) {
        q6.getClass();
        if (!W6.a(context)) {
            iLogger.r(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = f9249g0;
        autoClosableReentrantLock.a();
        try {
            h0.add(networkCallback);
            autoClosableReentrantLock.close();
            return true;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String t(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final void B(E e5) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9257Y;
        autoClosableReentrantLock.a();
        try {
            this.f9256X.remove(e5);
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

    public final String C() {
        NetworkCapabilities networkCapabilities = this.f9259a0;
        if (networkCapabilities != null) {
            return t(networkCapabilities);
        }
        Context context = this.f9252H;
        ILogger logger = this.f9253L.getLogger();
        Q q6 = this.f9254M;
        ConnectivityManager E6 = E(context, logger);
        if (E6 != null) {
            if (!W6.a(context)) {
                logger.r(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                return null;
            }
            try {
                q6.getClass();
                Network activeNetwork = E6.getActiveNetwork();
                if (activeNetwork == null) {
                    logger.r(SentryLevel.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities2 = E6.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities2 == null) {
                    logger.r(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean hasTransport = networkCapabilities2.hasTransport(3);
                boolean hasTransport2 = networkCapabilities2.hasTransport(1);
                boolean hasTransport3 = networkCapabilities2.hasTransport(0);
                if (hasTransport) {
                    return "ethernet";
                }
                if (hasTransport2) {
                    return "wifi";
                }
                if (hasTransport3) {
                    return "cellular";
                }
            } catch (Throwable th) {
                logger.E(SentryLevel.ERROR, "Failed to retrieve network info", th);
                return null;
            }
        }
        return null;
    }

    public final void H(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f9253L;
        try {
            sentryAndroidOptions.getExecutorService().submit(runnable);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "AndroidConnectionStatusProvider submit failed", th);
        }
    }

    public final void L(boolean z3) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9257Y;
        autoClosableReentrantLock.a();
        if (z3) {
            try {
                this.f9256X.clear();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        b bVar = this.f9258Z;
        this.f9258Z = null;
        if (bVar != null) {
            Context context = this.f9252H;
            ILogger logger = this.f9253L.getLogger();
            ConnectivityManager E6 = E(context, logger);
            if (E6 != null) {
                try {
                    E6.unregisterNetworkCallback(bVar);
                } catch (Throwable th3) {
                    logger.E(SentryLevel.WARNING, "unregisterNetworkCallback failed", th3);
                }
            }
        }
        this.f9259a0 = null;
        this.f9260b0 = null;
        MonotonicTicker monotonicTicker = this.f9255Q;
        this.f9261c0 = new C0115b(2, monotonicTicker.a(), monotonicTicker);
        autoClosableReentrantLock.close();
        this.f9253L.getLogger().r(SentryLevel.DEBUG, "Network callback unregistered", new Object[0]);
    }

    public final void N(NetworkCapabilities networkCapabilities) {
        NetworkCapabilities networkCapabilities2;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9257Y;
        autoClosableReentrantLock.a();
        try {
            if (networkCapabilities != null) {
                this.f9259a0 = networkCapabilities;
            } else {
                if (!W6.a(this.f9252H)) {
                    this.f9253L.getLogger().r(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.f9259a0 = null;
                    MonotonicTicker monotonicTicker = this.f9255Q;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    this.f9261c0 = C0115b.a(monotonicTicker);
                    autoClosableReentrantLock.close();
                    return;
                }
                this.f9254M.getClass();
                ConnectivityManager E6 = E(this.f9252H, this.f9253L.getLogger());
                if (E6 != null) {
                    Network activeNetwork = E6.getActiveNetwork();
                    if (activeNetwork != null) {
                        networkCapabilities2 = E6.getNetworkCapabilities(activeNetwork);
                    } else {
                        networkCapabilities2 = null;
                    }
                    this.f9259a0 = networkCapabilities2;
                } else {
                    this.f9259a0 = null;
                }
            }
            MonotonicTicker monotonicTicker2 = this.f9255Q;
            TimeUnit timeUnit2 = TimeUnit.MINUTES;
            this.f9261c0 = C0115b.a(monotonicTicker2);
            this.f9253L.getLogger().r(SentryLevel.DEBUG, "Cache updated - Status: " + q() + ", Type: " + C(), new Object[0]);
        } catch (Throwable th) {
            try {
                this.f9253L.getLogger().E(SentryLevel.WARNING, "Failed to update connection status cache", th);
                this.f9259a0 = null;
                MonotonicTicker monotonicTicker3 = this.f9255Q;
                TimeUnit timeUnit3 = TimeUnit.MINUTES;
                this.f9261c0 = C0115b.a(monotonicTicker3);
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        autoClosableReentrantLock.close();
    }

    @Override // io.sentry.android.core.G
    public final void b() {
        if (this.f9258Z != null) {
            return;
        }
        H(new a(this, 3));
    }

    public final void c() {
        if (!P.h() || this.f9258Z != null) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9257Y;
        autoClosableReentrantLock.a();
        try {
            if (this.f9258Z != null) {
                autoClosableReentrantLock.close();
                return;
            }
            b bVar = new b(this);
            Context context = this.f9252H;
            ILogger logger = this.f9253L.getLogger();
            this.f9254M.getClass();
            ConnectivityManager E6 = E(context, logger);
            if (E6 != null) {
                if (!W6.a(context)) {
                    logger.r(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                } else {
                    try {
                        E6.registerDefaultNetworkCallback(bVar);
                        this.f9258Z = bVar;
                        this.f9253L.getLogger().r(SentryLevel.DEBUG, "Network callback registered successfully", new Object[0]);
                    } catch (Throwable th) {
                        logger.E(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", th);
                    }
                    autoClosableReentrantLock.close();
                }
            }
            this.f9253L.getLogger().r(SentryLevel.WARNING, "Failed to register network callback", new Object[0]);
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        H(new a(this, 1));
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final IConnectionStatusProvider.ConnectionStatus i() {
        boolean z3;
        C0115b c0115b = this.f9261c0;
        if (((MonotonicTicker) c0115b.f1788M).a() - c0115b.f1787L >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            N(null);
        }
        return q();
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final boolean l(E e5) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9257Y;
        autoClosableReentrantLock.a();
        try {
            this.f9256X.add(e5);
            autoClosableReentrantLock.close();
            c();
            if (this.f9258Z != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.G
    public final void o() {
        if (this.f9258Z == null) {
            return;
        }
        H(new a(this, 2));
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final String p() {
        boolean z3;
        C0115b c0115b = this.f9261c0;
        if (((MonotonicTicker) c0115b.f1788M).a() - c0115b.f1787L >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            N(null);
        }
        return C();
    }

    public final IConnectionStatusProvider.ConnectionStatus q() {
        if (this.f9259a0 != null) {
            NetworkCapabilities networkCapabilities = this.f9259a0;
            if (networkCapabilities != null) {
                boolean hasCapability = networkCapabilities.hasCapability(12);
                this.f9254M.getClass();
                if (hasCapability && networkCapabilities.hasCapability(16)) {
                    for (int i6 : f9250i0) {
                        if (networkCapabilities.hasTransport(i6)) {
                            return IConnectionStatusProvider.ConnectionStatus.CONNECTED;
                        }
                    }
                }
            }
            return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
        }
        ConnectivityManager E6 = E(this.f9252H, this.f9253L.getLogger());
        if (E6 != null) {
            Context context = this.f9252H;
            ILogger logger = this.f9253L.getLogger();
            if (!W6.a(context)) {
                logger.r(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                return IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION;
            }
            try {
                NetworkInfo activeNetworkInfo = E6.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    logger.r(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                    return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
                }
                if (activeNetworkInfo.isConnected()) {
                    return IConnectionStatusProvider.ConnectionStatus.CONNECTED;
                }
                return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
            } catch (Throwable th) {
                logger.E(SentryLevel.WARNING, "Could not retrieve Connection Status", th);
                return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
            }
        }
        return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
    }
}
