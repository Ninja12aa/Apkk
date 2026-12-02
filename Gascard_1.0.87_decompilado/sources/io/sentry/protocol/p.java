package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.Breadcrumb;
import io.sentry.C0;
import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.SpanId;
import io.sentry.protocol.SentryId;
import io.sentry.y1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p implements I {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String D4 = AbstractC0025m0.D("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(D4);
        iLogger.E(SentryLevel.ERROR, D4, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:43:0x00d8. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map] */
    @Override // io.sentry.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        HashMap hashMap;
        HashMap hashMap2;
        objectReader.d();
        ConcurrentHashMap concurrentHashMap = null;
        Double d6 = null;
        HashMap hashMap3 = null;
        SentryId sentryId = null;
        SpanId spanId = null;
        HashMap hashMap4 = null;
        String str = null;
        Double d7 = null;
        SpanId spanId2 = null;
        String str2 = null;
        y1 y1Var = null;
        String str3 = null;
        Map map = null;
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            Double d8 = d6;
            HashMap hashMap5 = hashMap3;
            SentryId sentryId2 = sentryId;
            SpanId spanId3 = spanId;
            if (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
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
                                spanId = new SpanId(objectReader.j());
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap3 = hashMap5;
                                sentryId = sentryId2;
                                break;
                            case 1:
                                spanId2 = (SpanId) objectReader.v(iLogger, new C0(10));
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case 2:
                                str2 = objectReader.z();
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case 3:
                                try {
                                    d6 = objectReader.K();
                                } catch (NumberFormatException unused) {
                                    if (objectReader.O(iLogger) != null) {
                                        d6 = Double.valueOf(r2.getTime() / 1000.0d);
                                    } else {
                                        d6 = null;
                                    }
                                }
                                concurrentHashMap = concurrentHashMap2;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case 4:
                                str3 = objectReader.z();
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case 5:
                                y1Var = (y1) objectReader.v(iLogger, new C0(11));
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                hashMap4 = objectReader.D(iLogger, new io.sentry.clientreport.a(14));
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                str = objectReader.z();
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case '\b':
                                map = (Map) objectReader.y();
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case '\t':
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = (Map) objectReader.y();
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case '\n':
                                try {
                                    d7 = objectReader.K();
                                } catch (NumberFormatException unused2) {
                                    if (objectReader.O(iLogger) != null) {
                                        d7 = Double.valueOf(r2.getTime() / 1000.0d);
                                    } else {
                                        d7 = null;
                                    }
                                }
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                            case 11:
                                sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                                concurrentHashMap = concurrentHashMap2;
                                d6 = d8;
                                hashMap3 = hashMap5;
                                spanId = spanId3;
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                } else {
                                    concurrentHashMap = concurrentHashMap2;
                                }
                                objectReader.s(iLogger, concurrentHashMap, M6);
                                d6 = d8;
                                hashMap2 = hashMap5;
                                sentryId = sentryId2;
                                hashMap3 = hashMap2;
                                spanId = spanId3;
                                break;
                        }
                    case -1757797477:
                        if (M6.equals("parent_span_id")) {
                            c6 = 1;
                        }
                        switch (c6) {
                        }
                        break;
                    case -1724546052:
                        if (M6.equals("description")) {
                            c6 = 2;
                        }
                        switch (c6) {
                        }
                        break;
                    case -1526966919:
                        if (M6.equals("start_timestamp")) {
                            c6 = 3;
                        }
                        switch (c6) {
                        }
                        break;
                    case -1008619738:
                        if (M6.equals(Breadcrumb.JsonKeys.ORIGIN)) {
                            c6 = 4;
                        }
                        switch (c6) {
                        }
                        break;
                    case -892481550:
                        if (M6.equals("status")) {
                            c6 = 5;
                        }
                        switch (c6) {
                        }
                        break;
                    case -362243017:
                        if (M6.equals("measurements")) {
                            c6 = 6;
                        }
                        switch (c6) {
                        }
                        break;
                    case 3553:
                        if (M6.equals("op")) {
                            c6 = 7;
                        }
                        switch (c6) {
                        }
                        break;
                    case 3076010:
                        if (M6.equals("data")) {
                            c6 = '\b';
                        }
                        switch (c6) {
                        }
                        break;
                    case 3552281:
                        if (M6.equals(SentryBaseEvent.JsonKeys.TAGS)) {
                            c6 = '\t';
                        }
                        switch (c6) {
                        }
                        break;
                    case 55126294:
                        if (M6.equals("timestamp")) {
                            c6 = '\n';
                        }
                        switch (c6) {
                        }
                        break;
                    case 1270300245:
                        if (M6.equals("trace_id")) {
                            c6 = 11;
                        }
                        switch (c6) {
                        }
                        break;
                    default:
                        switch (c6) {
                        }
                        break;
                }
            } else {
                if (d8 != null) {
                    if (sentryId2 != null) {
                        if (spanId3 != null) {
                            if (str != null) {
                                if (hashMap5 == null) {
                                    hashMap = new HashMap();
                                } else {
                                    hashMap = hashMap5;
                                }
                                if (hashMap4 == null) {
                                    hashMap4 = new HashMap();
                                }
                                q qVar = new q(d8, d7, sentryId2, spanId3, spanId2, str, str2, y1Var, str3, hashMap, hashMap4, map);
                                qVar.f10186f0 = concurrentHashMap2;
                                objectReader.f();
                                return qVar;
                            }
                            throw a("op", iLogger);
                        }
                        throw a("span_id", iLogger);
                    }
                    throw a("trace_id", iLogger);
                }
                throw a("start_timestamp", iLogger);
            }
        }
    }
}
