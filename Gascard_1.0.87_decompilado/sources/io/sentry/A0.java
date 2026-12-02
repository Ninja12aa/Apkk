package io.sentry;

import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A0 implements I {
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        B0 b02 = new B0(SentryId.EMPTY_ID);
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("profiler_id")) {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                objectReader.s(iLogger, concurrentHashMap, M6);
            } else {
                SentryId sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                if (sentryId != null) {
                    b02.f8474H = sentryId;
                }
            }
        }
        b02.f8475L = concurrentHashMap;
        objectReader.f();
        return b02;
    }
}
