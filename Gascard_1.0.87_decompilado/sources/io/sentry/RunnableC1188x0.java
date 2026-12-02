package io.sentry;

import O2.R6;
import io.sentry.Session;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1188x0 implements Runnable {

    /* renamed from: M, reason: collision with root package name */
    public static final Charset f10478M = Charset.forName("UTF-8");

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f10479H;

    /* renamed from: L, reason: collision with root package name */
    public final IScopes f10480L;

    public RunnableC1188x0(IScopes iScopes, SentryOptions sentryOptions) {
        this.f10479H = sentryOptions;
        this.f10480L = iScopes;
    }

    public final Date a(File file) {
        SentryOptions sentryOptions = this.f10479H;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f10478M));
            try {
                String readLine = bufferedReader.readLine();
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", readLine);
                Date b6 = R6.b(readLine);
                bufferedReader.close();
                return b6;
            } finally {
            }
        } catch (IOException e5) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error reading the crash marker file.", e5);
            return null;
        } catch (IllegalArgumentException e6) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, e6, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SentryOptions sentryOptions = this.f10479H;
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof io.sentry.cache.c) && !((io.sentry.cache.c) envelopeDiskCache).k()) {
            sentryOptions.getLogger().r(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        int i6 = io.sentry.cache.c.f9816d0;
        File file = new File(cacheDirPath, "previous_session.json");
        ISerializer serializer = sentryOptions.getSerializer();
        if (file.exists()) {
            sentryOptions.getLogger().r(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f10478M));
                try {
                    Session session = (Session) serializer.a(bufferedReader, Session.class);
                    if (session == null) {
                        sentryOptions.getLogger().r(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        File file2 = new File(sentryOptions.getCacheDirPath(), ".sentry-native/last_crash");
                        Session.State state = session.f8715Z;
                        Session.State state2 = Session.State.Crashed;
                        if (state == state2) {
                            O0 o02 = O0.f8599d;
                            AutoClosableReentrantLock autoClosableReentrantLock = o02.f8602c;
                            autoClosableReentrantLock.a();
                            try {
                                o02.f8600a = false;
                                o02.f8601b = null;
                                autoClosableReentrantLock.close();
                                o02.a(true);
                            } finally {
                            }
                        } else if (file2.exists()) {
                            sentryOptions.getLogger().r(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date a6 = a(file2);
                            session.c(state2, null, true, null);
                            session.b(a6);
                        } else if (session.f8722g0 == null) {
                            session.b(new Date());
                        }
                        if (file2.exists() && !file2.delete()) {
                            sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file2.getAbsolutePath());
                        }
                        this.f10480L.captureEnvelope(new SentryEnvelope(null, sentryOptions.getSdkVersion(), W0.e(serializer, session)));
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Error processing previous session.", th);
            }
            if (!file.delete()) {
                sentryOptions.getLogger().r(SentryLevel.WARNING, "Failed to delete the previous session file.", new Object[0]);
            }
        }
    }
}
