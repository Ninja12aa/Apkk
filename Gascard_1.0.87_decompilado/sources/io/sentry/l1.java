package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l1 implements I {
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.sentry.SentryMetricsEvent, java.lang.Object] */
    @Override // io.sentry.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryId sentryId = null;
        Double d6 = null;
        String str = null;
        HashMap hashMap = null;
        String str2 = null;
        Double d7 = null;
        HashMap hashMap2 = null;
        SpanId spanId = null;
        String str3 = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -2011840976:
                    if (M6.equals("span_id")) {
                        c6 = 0;
                    }
                    switch (c6) {
                        case 0:
                            spanId = (SpanId) objectReader.v(iLogger, new C0(10));
                            break;
                        case 1:
                            str2 = objectReader.z();
                            break;
                        case 2:
                            str = objectReader.z();
                            break;
                        case 3:
                            str3 = objectReader.z();
                            break;
                        case 4:
                            d6 = objectReader.K();
                            break;
                        case 5:
                            d7 = objectReader.K();
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            hashMap2 = objectReader.D(iLogger, new C0(6));
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M6);
                            break;
                    }
                case 3373707:
                    if (M6.equals("name")) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    break;
                case 3575610:
                    if (M6.equals("type")) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    break;
                case 3594628:
                    if (M6.equals("unit")) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                case 55126294:
                    if (M6.equals("timestamp")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    break;
                case 111972721:
                    if (M6.equals("value")) {
                        c6 = 5;
                    }
                    switch (c6) {
                    }
                    break;
                case 405645655:
                    if (M6.equals("attributes")) {
                        c6 = 6;
                    }
                    switch (c6) {
                    }
                    break;
                case 1270300245:
                    if (M6.equals("trace_id")) {
                        c6 = 7;
                    }
                    switch (c6) {
                    }
                    break;
                default:
                    switch (c6) {
                    }
                    break;
            }
        }
        objectReader.f();
        if (sentryId != null) {
            if (d6 != null) {
                if (str != null) {
                    if (str2 != null) {
                        if (d7 != null) {
                            ?? obj = new Object();
                            obj.f8699H = sentryId;
                            obj.f8701M = d6;
                            obj.f8702Q = str2;
                            obj.f8704Y = str;
                            obj.f8705Z = d7;
                            obj.f8706a0 = hashMap2;
                            obj.f8700L = spanId;
                            obj.f8703X = str3;
                            obj.f8707b0 = hashMap;
                            return obj;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
                        iLogger.E(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException);
                        throw illegalStateException;
                    }
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"name\"");
                    iLogger.E(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException2);
                    throw illegalStateException2;
                }
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"type\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException3);
                throw illegalStateException3;
            }
            IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"timestamp\"");
            iLogger.E(SentryLevel.ERROR, "Missing required field \"timestamp\"", illegalStateException4);
            throw illegalStateException4;
        }
        IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"trace_id\"");
        iLogger.E(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException5);
        throw illegalStateException5;
    }
}
