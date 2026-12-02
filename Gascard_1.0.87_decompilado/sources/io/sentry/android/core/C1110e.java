package io.sentry.android.core;

import android.app.Activity;
import android.content.Context;
import io.sentry.B1;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1110e implements Scope.IWithTransaction, B1, Sentry.OptionsConfiguration {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Object f9104H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9105L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9106M;

    public /* synthetic */ C1110e(Object obj, Object obj2, Object obj3) {
        this.f9104H = obj;
        this.f9105L = obj2;
        this.f9106M = obj3;
    }

    @Override // io.sentry.B1
    public void a(ITransaction iTransaction) {
        C1106c e5;
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.f9104H;
        WeakReference weakReference = (WeakReference) this.f9105L;
        String str = (String) this.f9106M;
        int i6 = ActivityLifecycleIntegration.f8825p0;
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            n.H0 h0 = activityLifecycleIntegration.f8842k0;
            SentryId j = iTransaction.j();
            AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) h0.f11852Y;
            autoClosableReentrantLock.a();
            try {
                if (!h0.h()) {
                    autoClosableReentrantLock.close();
                    return;
                }
                C1106c c1106c = null;
                h0.m(new RunnableC1104b(h0, activity, 1), null);
                C1106c c1106c2 = (C1106c) ((WeakHashMap) h0.f11850Q).remove(activity);
                if (c1106c2 != null && (e5 = h0.e()) != null) {
                    c1106c = new C1106c(e5.f9088a - c1106c2.f9088a, e5.f9089b - c1106c2.f9089b, e5.f9090c - c1106c2.f9090c);
                }
                if (c1106c != null) {
                    int i7 = c1106c.f9090c;
                    int i8 = c1106c.f9089b;
                    int i9 = c1106c.f9088a;
                    if (i9 != 0 || i8 != 0 || i7 != 0) {
                        io.sentry.protocol.j jVar = new io.sentry.protocol.j("none", Integer.valueOf(i9));
                        io.sentry.protocol.j jVar2 = new io.sentry.protocol.j("none", Integer.valueOf(i8));
                        io.sentry.protocol.j jVar3 = new io.sentry.protocol.j("none", Integer.valueOf(i7));
                        HashMap hashMap = new HashMap();
                        hashMap.put("frames_total", jVar);
                        hashMap.put("frames_slow", jVar2);
                        hashMap.put("frames_frozen", jVar3);
                        ((ConcurrentHashMap) h0.f11849M).put(j, hashMap);
                        autoClosableReentrantLock.close();
                        return;
                    }
                }
                autoClosableReentrantLock.close();
                return;
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f8829Q;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.f9104H;
        IScope iScope = (IScope) this.f9105L;
        ITransaction iTransaction2 = (ITransaction) this.f9106M;
        if (iTransaction == null) {
            int i6 = ActivityLifecycleIntegration.f8825p0;
            iScope.setTransaction(iTransaction2);
        } else {
            SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f8829Q;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction2.getName());
            }
        }
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        SentryAndroid.c((ILogger) this.f9104H, (Context) this.f9105L, (Sentry.OptionsConfiguration) this.f9106M, (SentryAndroidOptions) sentryOptions);
    }
}
