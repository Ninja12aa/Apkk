package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q0 implements I {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.I, java.lang.Object] */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryId sentryId = null;
        SdkVersion sdkVersion = null;
        TraceContext traceContext = null;
        Date date = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case 113722:
                    if (M6.equals(SentryBaseEvent.JsonKeys.SDK)) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 110620997:
                    if (M6.equals("trace")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 278118624:
                    if (M6.equals(SentryBaseEvent.JsonKeys.EVENT_ID)) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 1980389946:
                    if (M6.equals("sent_at")) {
                        c6 = 3;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    sdkVersion = (SdkVersion) objectReader.v(iLogger, new SdkVersion.Deserializer());
                    break;
                case 1:
                    traceContext = (TraceContext) objectReader.v(iLogger, new Object());
                    break;
                case 2:
                    sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                    break;
                case 3:
                    date = objectReader.O(iLogger);
                    break;
                default:
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.s(iLogger, hashMap, M6);
                    break;
            }
        }
        R0 r02 = new R0(sentryId, sdkVersion, traceContext);
        r02.f8654Q = date;
        r02.f8655X = hashMap;
        objectReader.f();
        return r02;
    }
}
