package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O implements Runnable {

    /* renamed from: Y, reason: collision with root package name */
    public static final long f8955Y = TimeUnit.DAYS.toMillis(91);

    /* renamed from: H, reason: collision with root package name */
    public final Context f8956H;

    /* renamed from: L, reason: collision with root package name */
    public final IScopes f8957L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryAndroidOptions f8958M;

    /* renamed from: Q, reason: collision with root package name */
    public final N f8959Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f8960X;

    public O(Context context, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions, io.sentry.transport.d dVar, N n6) {
        Context applicationContext = context.getApplicationContext();
        this.f8956H = applicationContext != null ? applicationContext : context;
        this.f8957L = iScopes;
        this.f8958M = sentryAndroidOptions;
        this.f8959Q = n6;
        dVar.getClass();
        this.f8960X = System.currentTimeMillis() - f8955Y;
    }

    public final void a(ApplicationExitInfo applicationExitInfo, boolean z3) {
        N n6 = this.f8959Q;
        e3.m f2 = n6.f(applicationExitInfo, z3);
        if (f2 != null) {
            Hint hint = (Hint) f2.f7338Q;
            SentryEvent sentryEvent = (SentryEvent) f2.f7337M;
            boolean equals = this.f8957L.captureEvent(sentryEvent, hint).equals(SentryId.EMPTY_ID);
            SentryAndroidOptions sentryAndroidOptions = this.f8958M;
            if (equals) {
                if (Boolean.TRUE.equals(hint.getAs("sentry:captureFailed", Boolean.class))) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Capturing the %s event failed, leaving the exit for the next app start.", n6.d());
                    return;
                } else {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "%s event was dropped, marking the exit as reported.", n6.d());
                    n6.b(applicationExitInfo.getTimestamp());
                    return;
                }
            }
            if (!((io.sentry.hints.c) f2.f7336L).c()) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", n6.d(), sentryEvent.getEventId());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityManager activityManager = (ActivityManager) this.f8956H.getSystemService("activity");
        SentryAndroidOptions sentryAndroidOptions = this.f8958M;
        if (activityManager == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
            return;
        }
        ApplicationExitInfo applicationExitInfo = null;
        List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.isEmpty()) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof io.sentry.cache.c) && sentryAndroidOptions.isEnableAutoSessionTracking()) {
            io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
            if (!cVar.k()) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                cVar.f9817Y.countDown();
            }
        }
        ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
        N n6 = this.f8959Q;
        Long c6 = n6.c();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ApplicationExitInfo e5 = f3.p.e(it.next());
            if (e5.getReason() == n6.a()) {
                it.remove();
                applicationExitInfo = e5;
                break;
            }
        }
        if (applicationExitInfo == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "No %ss have been found in the historical exit reasons list.", n6.d());
            return;
        }
        long timestamp = applicationExitInfo.getTimestamp();
        long j = this.f8960X;
        if (timestamp < j) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Latest %s happened too long ago, returning early.", n6.d());
            return;
        }
        if (c6 != null && applicationExitInfo.getTimestamp() <= c6.longValue()) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Latest %s has already been reported, returning early.", n6.d());
            return;
        }
        if (n6.e()) {
            Collections.reverse(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ApplicationExitInfo e6 = f3.p.e(it2.next());
                if (e6.getReason() == n6.a()) {
                    if (e6.getTimestamp() < j) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "%s happened too long ago %s.", n6.d(), e6);
                    } else if (c6 != null && e6.getTimestamp() <= c6.longValue()) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "%s has already been reported %s.", n6.d(), e6);
                    } else {
                        a(e6, false);
                    }
                }
            }
        }
        a(applicationExitInfo, true);
    }
}
