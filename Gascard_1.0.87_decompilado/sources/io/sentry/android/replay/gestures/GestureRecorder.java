package io.sentry.android.replay.gestures;

import G5.i;
import N2.s;
import O2.Y6;
import android.view.View;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.A;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.g;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class GestureRecorder implements g {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9599H;

    /* renamed from: L, reason: collision with root package name */
    public final ReplayIntegration f9600L;

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f9601M;

    /* renamed from: Q, reason: collision with root package name */
    public final AutoClosableReentrantLock f9602Q;

    /* renamed from: X, reason: collision with root package name */
    public final WeakHashMap f9603X;

    /* renamed from: Y, reason: collision with root package name */
    public final AutoClosableReentrantLock f9604Y;

    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public GestureRecorder(SentryOptions sentryOptions, ReplayIntegration replayIntegration) {
        i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9599H = sentryOptions;
        this.f9600L = replayIntegration;
        this.f9601M = new ArrayList();
        this.f9602Q = new Object();
        this.f9603X = new WeakHashMap();
        this.f9604Y = new Object();
    }

    @Override // io.sentry.android.replay.g
    public final void a(View view, boolean z3) {
        i.f("root", view);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9602Q;
        autoClosableReentrantLock.a();
        ArrayList arrayList = this.f9601M;
        try {
            if (z3) {
                arrayList.add(new WeakReference(view));
                b(view);
            } else {
                c(view);
                AbstractC1735n.i(arrayList, new A(view, 1));
            }
            s.a(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final void b(View view) {
        a aVar;
        WeakHashMap weakHashMap = this.f9603X;
        Window a6 = Y6.a(view);
        SentryOptions sentryOptions = this.f9599H;
        if (a6 == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9604Y;
        autoClosableReentrantLock.a();
        try {
            WeakReference weakReference = (WeakReference) weakHashMap.get(a6);
            if (weakReference != null) {
                aVar = (a) weakReference.get();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                s.a(autoClosableReentrantLock, null);
                return;
            }
            s.a(autoClosableReentrantLock, null);
            a aVar2 = new a(sentryOptions, this.f9600L, a6.getCallback());
            a6.setCallback(aVar2);
            autoClosableReentrantLock.a();
            try {
                weakHashMap.put(a6, new WeakReference(aVar2));
                s.a(autoClosableReentrantLock, null);
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void c(View view) {
        AutoClosableReentrantLock autoClosableReentrantLock;
        a aVar;
        Window a6 = Y6.a(view);
        if (a6 == null) {
            this.f9599H.getLogger().r(SentryLevel.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = a6.getCallback();
        if (callback instanceof a) {
            a6.setCallback(((a) callback).f9719H);
            autoClosableReentrantLock = this.f9604Y;
            autoClosableReentrantLock.a();
            try {
                s.a(autoClosableReentrantLock, null);
                return;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        autoClosableReentrantLock = this.f9604Y;
        autoClosableReentrantLock.a();
        try {
            WeakReference weakReference = (WeakReference) this.f9603X.get(a6);
            if (weakReference != null) {
                aVar = (a) weakReference.get();
            } else {
                aVar = null;
            }
            s.a(autoClosableReentrantLock, null);
            if (aVar != null) {
                aVar.f9606M = null;
            }
        } catch (Throwable th) {
        }
    }
}
