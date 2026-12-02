package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.ISerializer;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {
    public static boolean a(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        ISerializer serializer = sentryOptions.getSerializer();
        ILogger logger = sentryOptions.getLogger();
        Charset charset = e.f10399a;
        long j = 0;
        if (sentryEvent != null) {
            try {
                d dVar = new d();
                serializer.b(sentryEvent, dVar);
                j = dVar.f10398H;
            } catch (Throwable th) {
                logger.E(SentryLevel.ERROR, "Could not calculate size of serializable", th);
            }
        }
        if (j <= SentryOptions.MAX_EVENT_SIZE_BYTES) {
            return true;
        }
        return false;
    }

    public static void b(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        List<SentryException> exceptions = sentryEvent.getExceptions();
        if (exceptions != null) {
            Iterator<SentryException> it = exceptions.iterator();
            while (it.hasNext()) {
                t tVar = it.next().f10039X;
                if (tVar != null) {
                    c(tVar, sentryEvent, sentryOptions, "Truncated exception stack frames of event %s");
                }
            }
        }
        List<u> threads = sentryEvent.getThreads();
        if (threads != null) {
            Iterator<u> it2 = threads.iterator();
            while (it2.hasNext()) {
                t tVar2 = it2.next().f10221b0;
                if (tVar2 != null) {
                    c(tVar2, sentryEvent, sentryOptions, "Truncated thread stack frames for event %s");
                }
            }
        }
    }

    public static void c(t tVar, SentryEvent sentryEvent, SentryOptions sentryOptions, String str) {
        List list = tVar.f10208H;
        if (list != null && list.size() > 500) {
            ArrayList arrayList = new ArrayList(500);
            arrayList.addAll(list.subList(0, 250));
            arrayList.addAll(list.subList(list.size() - 250, list.size()));
            tVar.f10208H = arrayList;
            sentryOptions.getLogger().r(SentryLevel.DEBUG, str, sentryEvent.getEventId());
        }
    }
}
