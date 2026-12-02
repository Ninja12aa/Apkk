package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1160j implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9953H;

    /* renamed from: L, reason: collision with root package name */
    public final Map f9954L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryOptions f9955M;

    public C1160j(SentryOptions sentryOptions) {
        this.f9953H = 1;
        this.f9954L = Collections.synchronizedMap(new WeakHashMap());
        this.f9955M = sentryOptions;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        SentryException unhandledException;
        String str;
        Long l4;
        switch (this.f9953H) {
            case 0:
                if (C1.class.isInstance(hint.get("sentry:typeCheckHint")) && (unhandledException = sentryEvent.getUnhandledException()) != null && (str = unhandledException.f10035H) != null && (l4 = unhandledException.f10038Q) != null) {
                    Map map = this.f9954L;
                    Long l6 = (Long) map.get(str);
                    if (l6 != null && !l6.equals(l4)) {
                        ((SentryAndroidOptions) this.f9955M).getLogger().r(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", sentryEvent.getEventId());
                        hint.set("sentry:eventDropReason", io.sentry.hints.e.MULTITHREADED_DEDUPLICATION);
                        return null;
                    }
                    map.put(str, l4);
                    return sentryEvent;
                }
                return sentryEvent;
            default:
                SentryOptions sentryOptions = this.f9955M;
                if (sentryOptions.isEnableDeduplication()) {
                    Throwable throwable = sentryEvent.getThrowable();
                    if (throwable != null) {
                        Map map2 = this.f9954L;
                        if (!map2.containsKey(throwable)) {
                            ArrayList arrayList = new ArrayList();
                            for (Throwable th = throwable; th.getCause() != null; th = th.getCause()) {
                                arrayList.add(th.getCause());
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (map2.containsKey(it.next())) {
                                }
                            }
                            map2.put(throwable, null);
                            return sentryEvent;
                        }
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", sentryEvent.getEventId());
                        return null;
                    }
                    return sentryEvent;
                }
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event deduplication is disabled.", new Object[0]);
                return sentryEvent;
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        switch (this.f9953H) {
            case 0:
                return 7000L;
            default:
                return 1000L;
        }
    }

    public C1160j(SentryAndroidOptions sentryAndroidOptions) {
        this.f9953H = 0;
        this.f9954L = Collections.synchronizedMap(new HashMap());
        this.f9955M = sentryAndroidOptions;
    }
}
