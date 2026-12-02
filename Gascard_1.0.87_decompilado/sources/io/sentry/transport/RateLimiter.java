package io.sentry.transport;

import androidx.lifecycle.G;
import io.sentry.DataCategory;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class RateLimiter implements Closeable {

    /* renamed from: L, reason: collision with root package name */
    public final SentryOptions f10340L;

    /* renamed from: M, reason: collision with root package name */
    public final ConcurrentHashMap f10341M = new ConcurrentHashMap();

    /* renamed from: Q, reason: collision with root package name */
    public final CopyOnWriteArrayList f10342Q = new CopyOnWriteArrayList();

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f10343X = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public final AutoClosableReentrantLock f10344Y = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final d f10339H = d.f10359H;

    /* JADX WARN: Type inference failed for: r0v3, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public RateLimiter(SentryOptions sentryOptions) {
        this.f10340L = sentryOptions;
    }

    public final void a(DataCategory dataCategory, Date date, long j) {
        SentryOptions sentryOptions = this.f10340L;
        ArrayList arrayList = this.f10343X;
        ConcurrentHashMap concurrentHashMap = this.f10341M;
        Date date2 = (Date) concurrentHashMap.get(dataCategory);
        if (date2 != null && !date.after(date2)) {
            return;
        }
        concurrentHashMap.put(dataCategory, date);
        Iterator it = this.f10342Q.iterator();
        while (it.hasNext()) {
            ((m) it.next()).onRateLimitChanged(this);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10344Y;
        autoClosableReentrantLock.a();
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((Future) it2.next()).isDone()) {
                    it2.remove();
                }
            }
            try {
                arrayList.add(sentryOptions.getTimerExecutorService().b(new G(24, this), j));
            } catch (RejectedExecutionException e5) {
                sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to schedule rate limit lifted notification.", e5);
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

    public final boolean b(DataCategory dataCategory) {
        Date date;
        this.f10339H.getClass();
        Date date2 = new Date(System.currentTimeMillis());
        DataCategory dataCategory2 = DataCategory.All;
        ConcurrentHashMap concurrentHashMap = this.f10341M;
        Date date3 = (Date) concurrentHashMap.get(dataCategory2);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (!DataCategory.Unknown.equals(dataCategory) && (date = (Date) concurrentHashMap.get(dataCategory)) != null) {
            return !date2.after(date);
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f10343X;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10344Y;
        autoClosableReentrantLock.a();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(false);
            }
            arrayList.clear();
            autoClosableReentrantLock.close();
            this.f10342Q.clear();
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
