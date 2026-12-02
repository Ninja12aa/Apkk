package io.sentry;

import io.sentry.android.core.BuildConfig;
import io.sentry.protocol.SentryPackage;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1149d1 {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C1149d1 f9867c;

    /* renamed from: d, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9868d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static volatile Boolean f9869e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9870f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f9871a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f9872b = new CopyOnWriteArraySet();

    public static C1149d1 d() {
        if (f9867c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = f9868d;
            autoClosableReentrantLock.a();
            try {
                if (f9867c == null) {
                    f9867c = new C1149d1();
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
        return f9867c;
    }

    public final void a(String str) {
        io.sentry.util.a.s("integration is required.", str);
        this.f9871a.add(str);
    }

    public final void b(String str, String str2) {
        io.sentry.util.a.s("name is required.", str);
        io.sentry.util.a.s("version is required.", str2);
        this.f9872b.add(new SentryPackage(str, str2));
        AutoClosableReentrantLock autoClosableReentrantLock = f9870f;
        autoClosableReentrantLock.a();
        try {
            f9869e = null;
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

    public final boolean c(ILogger iLogger) {
        Boolean bool = f9869e;
        if (bool != null) {
            return bool.booleanValue();
        }
        AutoClosableReentrantLock autoClosableReentrantLock = f9870f;
        autoClosableReentrantLock.a();
        try {
            Iterator it = this.f9872b.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                SentryPackage sentryPackage = (SentryPackage) it.next();
                if (sentryPackage.getName().startsWith("maven:io.sentry:") && !BuildConfig.VERSION_NAME.equalsIgnoreCase(sentryPackage.getVersion())) {
                    iLogger.r(SentryLevel.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", sentryPackage.getName(), BuildConfig.VERSION_NAME, sentryPackage.getVersion());
                    z3 = true;
                }
            }
            if (z3) {
                SentryLevel sentryLevel = SentryLevel.ERROR;
                iLogger.r(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.r(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.r(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.r(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
            }
            f9869e = Boolean.valueOf(z3);
            autoClosableReentrantLock.close();
            return z3;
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
