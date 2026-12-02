package io.sentry.android.core.cache;

import B.AbstractC0025m0;
import android.os.SystemClock;
import io.sentry.C1;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.C;
import io.sentry.android.core.J0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.d;
import io.sentry.android.core.p0;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.core.performance.g;
import io.sentry.cache.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: f0, reason: collision with root package name */
    public static final List f9097f0 = Arrays.asList(new a(C.class, "ANR", "last_anr_report", new p0(2)), new a(J0.class, "Tombstone", "last_tombstone_report", new p0(3)));

    /* renamed from: e0, reason: collision with root package name */
    public final d f9098e0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(SentryAndroidOptions sentryAndroidOptions) {
        super(sentryAndroidOptions, r0, sentryAndroidOptions.getMaxCacheItems());
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        io.sentry.util.a.s("cacheDirPath must not be null", cacheDirPath);
        this.f9098e0 = d.f9263H;
    }

    public static Long m(SentryOptions sentryOptions, String str, String str2) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        io.sentry.util.a.s("Cache dir path should be set for getting " + str2 + "s reported", cacheDirPath);
        File file = new File(cacheDirPath, str);
        try {
            String r6 = io.sentry.util.a.r(file);
            if (r6 != null && !r6.equals("null")) {
                return Long.valueOf(Long.parseLong(r6.trim()));
            }
            return null;
        } catch (Throwable th) {
            if (th instanceof FileNotFoundException) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("Last ", str2, " marker does not exist. %s."), file.getAbsolutePath());
                return null;
            }
            sentryOptions.getLogger().E(SentryLevel.ERROR, AbstractC0025m0.D("Error reading last ", str2, " marker"), th);
            return null;
        }
    }

    public static void p(SentryOptions sentryOptions, Long l4, String str, String str2) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("Cache dir path is null, the ", str2, " marker will not be written"), new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, str));
            try {
                fileOutputStream.write(String.valueOf(l4).getBytes(io.sentry.cache.a.f9810X));
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, AbstractC0025m0.D("Error writing the ", str2, " marker to the disk"), th);
        }
    }

    @Override // io.sentry.cache.c, io.sentry.cache.IEnvelopeCache
    public final void C(SentryEnvelope sentryEnvelope, Hint hint) {
        n(sentryEnvelope, hint);
    }

    @Override // io.sentry.cache.c, io.sentry.cache.IEnvelopeCache
    public final boolean L(SentryEnvelope sentryEnvelope, Hint hint) {
        return n(sentryEnvelope, hint);
    }

    public final boolean n(SentryEnvelope sentryEnvelope, Hint hint) {
        Long valueOf;
        boolean j = j(sentryEnvelope, hint);
        SentryOptions sentryOptions = this.f9811H;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        TimeSpan timeSpan = g.c().f9374X;
        if (C1.class.isInstance(hint.get("sentry:typeCheckHint")) && timeSpan.e()) {
            this.f9098e0.getClass();
            long uptimeMillis = SystemClock.uptimeMillis() - timeSpan.f9356M;
            if (uptimeMillis <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.r(sentryLevel, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(uptimeMillis));
                String outboxPath = sentryOptions.getOutboxPath();
                if (outboxPath == null) {
                    sentryOptions.getLogger().r(sentryLevel, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
                } else {
                    File file = new File(outboxPath);
                    if (!io.sentry.util.a.e(file)) {
                        sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to create outbox dir %s", outboxPath);
                    } else {
                        try {
                            new File(file, "startup_crash").createNewFile();
                        } catch (Throwable th) {
                            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", th);
                        }
                    }
                }
            }
        }
        for (a aVar : f9097f0) {
            Class cls = aVar.f9093a;
            Object obj = hint.get("sentry:typeCheckHint");
            if (cls.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                switch (aVar.f9096d.f9353H) {
                    case 2:
                        valueOf = Long.valueOf(((C) obj).f8868Q);
                        break;
                    default:
                        valueOf = Long.valueOf(((J0) obj).f8937Q);
                        break;
                }
                ILogger logger2 = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel2 = SentryLevel.DEBUG;
                String str = aVar.f9094b;
                logger2.r(sentryLevel2, "Writing last reported %s marker with timestamp %d", str, valueOf);
                p(sentryAndroidOptions, valueOf, aVar.f9095c, str);
            }
        }
        return j;
    }
}
