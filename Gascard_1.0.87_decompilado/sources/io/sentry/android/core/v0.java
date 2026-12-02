package io.sentry.android.core;

import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.C1190y0;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IScopes;
import io.sentry.ProfileChunk;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9425H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9426L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9427M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f9428Q;

    public /* synthetic */ v0(Object obj, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions, int i6) {
        this.f9425H = i6;
        this.f9426L = obj;
        this.f9428Q = iScopes;
        this.f9427M = sentryAndroidOptions;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9425H) {
            case 0:
                SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = (SendCachedEnvelopeIntegration) this.f9426L;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f9427M;
                IScopes iScopes = (IScopes) this.f9428Q;
                try {
                    if (sendCachedEnvelopeIntegration.f8981b0.get()) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                        return;
                    }
                    if (!sendCachedEnvelopeIntegration.f8980a0.getAndSet(true)) {
                        IConnectionStatusProvider connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                        sendCachedEnvelopeIntegration.f8976Q = connectionStatusProvider;
                        connectionStatusProvider.l(sendCachedEnvelopeIntegration);
                        sendCachedEnvelopeIntegration.f8979Z = sendCachedEnvelopeIntegration.f8973H.J(iScopes, sentryAndroidOptions);
                    }
                    IConnectionStatusProvider iConnectionStatusProvider = sendCachedEnvelopeIntegration.f8976Q;
                    if (iConnectionStatusProvider != null && iConnectionStatusProvider.i() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                        return;
                    }
                    RateLimiter rateLimiter = iScopes.getRateLimiter();
                    if (rateLimiter != null && rateLimiter.b(DataCategory.All)) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                        return;
                    }
                    U1.B b6 = sendCachedEnvelopeIntegration.f8979Z;
                    if (b6 == null) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
                        return;
                    } else {
                        b6.a();
                        return;
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed trying to send cached events.", th);
                    return;
                }
            case 1:
                n.H0 h0 = (n.H0) this.f9426L;
                Runnable runnable = (Runnable) this.f9427M;
                String str = (String) this.f9428Q;
                h0.getClass();
                try {
                    runnable.run();
                    return;
                } catch (Throwable unused) {
                    if (str != null) {
                        ((SentryAndroidOptions) h0.f11848L).getLogger().r(SentryLevel.WARNING, "Failed to execute ".concat(str), new Object[0]);
                        return;
                    }
                    return;
                }
            case 2:
                C1118i c1118i = (C1118i) this.f9426L;
                SentryOptions sentryOptions = (SentryOptions) this.f9427M;
                IScopes iScopes2 = (IScopes) this.f9428Q;
                ArrayList arrayList = c1118i.f9142f0;
                if (!c1118i.f9144i0.get()) {
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    AutoClosableReentrantLock autoClosableReentrantLock = c1118i.f9151p0;
                    autoClosableReentrantLock.a();
                    try {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C1190y0 c1190y0 = (C1190y0) it.next();
                            ProfileChunk profileChunk = new ProfileChunk(c1190y0.f10482a, c1190y0.f10483b, c1190y0.f10485d, c1190y0.f10484c, Double.valueOf(c1190y0.f10486e), c1190y0.f10487f, sentryOptions);
                            profileChunk.f8614d0 = c1190y0.f10488g;
                            arrayList2.add(profileChunk);
                        }
                        arrayList.clear();
                        autoClosableReentrantLock.close();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            iScopes2.captureProfileChunk((ProfileChunk) it2.next());
                        }
                        return;
                    } catch (Throwable th2) {
                        try {
                            autoClosableReentrantLock.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                }
                return;
            case 3:
                AnrIntegration anrIntegration = (AnrIntegration) this.f9426L;
                IScopes iScopes3 = (IScopes) this.f9428Q;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) this.f9427M;
                AutoClosableReentrantLock autoClosableReentrantLock2 = anrIntegration.f8850M;
                autoClosableReentrantLock2.a();
                try {
                    if (!anrIntegration.f8849L) {
                        anrIntegration.a(iScopes3, sentryAndroidOptions2);
                    }
                    autoClosableReentrantLock2.close();
                    return;
                } finally {
                }
            default:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.f9426L;
                IScopes iScopes4 = (IScopes) this.f9428Q;
                SentryAndroidOptions sentryAndroidOptions3 = (SentryAndroidOptions) this.f9427M;
                AutoClosableReentrantLock autoClosableReentrantLock3 = systemEventsBreadcrumbsIntegration.f8998d0;
                autoClosableReentrantLock3.a();
                try {
                    if (!systemEventsBreadcrumbsIntegration.f8993Y && !systemEventsBreadcrumbsIntegration.f8994Z && systemEventsBreadcrumbsIntegration.f8989L == null) {
                        systemEventsBreadcrumbsIntegration.f8989L = new I0(systemEventsBreadcrumbsIntegration, iScopes4, sentryAndroidOptions3);
                        if (systemEventsBreadcrumbsIntegration.f8995a0 == null) {
                            systemEventsBreadcrumbsIntegration.f8995a0 = new IntentFilter();
                            for (String str2 : systemEventsBreadcrumbsIntegration.f8992X) {
                                systemEventsBreadcrumbsIntegration.f8995a0.addAction(str2);
                            }
                        }
                        if (systemEventsBreadcrumbsIntegration.f8996b0 == null) {
                            systemEventsBreadcrumbsIntegration.f8996b0 = new HandlerThread("SystemEventsReceiver", 10);
                            systemEventsBreadcrumbsIntegration.f8996b0.start();
                        }
                        try {
                            P.i(systemEventsBreadcrumbsIntegration.f8988H, new Q(sentryAndroidOptions3.getLogger()), systemEventsBreadcrumbsIntegration.f8989L, systemEventsBreadcrumbsIntegration.f8995a0, new Handler(systemEventsBreadcrumbsIntegration.f8996b0.getLooper()));
                            if (!systemEventsBreadcrumbsIntegration.f8997c0.getAndSet(true)) {
                                sentryAndroidOptions3.getLogger().r(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                                io.sentry.util.a.a("SystemEventsBreadcrumbs");
                            }
                        } catch (Throwable th4) {
                            sentryAndroidOptions3.setEnableSystemEventBreadcrumbs(false);
                            sentryAndroidOptions3.getLogger().E(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th4);
                        }
                    }
                    autoClosableReentrantLock3.close();
                    return;
                } catch (Throwable th5) {
                    try {
                        autoClosableReentrantLock3.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
        }
    }

    public /* synthetic */ v0(Object obj, Object obj2, Object obj3, int i6) {
        this.f9425H = i6;
        this.f9426L = obj;
        this.f9427M = obj2;
        this.f9428Q = obj3;
    }
}
