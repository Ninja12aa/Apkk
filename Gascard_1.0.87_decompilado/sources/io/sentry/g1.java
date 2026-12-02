package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g1 implements I {
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, io.sentry.SentryLogEvent] */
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
        i1 i1Var = null;
        HashMap hashMap2 = null;
        Integer num = null;
        SpanId spanId = null;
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
                            num = objectReader.n();
                            break;
                        case 2:
                            str = objectReader.z();
                            break;
                        case 3:
                            d6 = objectReader.K();
                            break;
                        case 4:
                            i1Var = (i1) objectReader.v(iLogger, new C0(8));
                            break;
                        case 5:
                            hashMap2 = objectReader.D(iLogger, new C0(6));
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M6);
                            break;
                    }
                case -1615012149:
                    if (M6.equals("severity_number")) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    break;
                case 3029410:
                    if (M6.equals("body")) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    break;
                case 55126294:
                    if (M6.equals("timestamp")) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                case 102865796:
                    if (M6.equals("level")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    break;
                case 405645655:
                    if (M6.equals("attributes")) {
                        c6 = 5;
                    }
                    switch (c6) {
                    }
                    break;
                case 1270300245:
                    if (M6.equals("trace_id")) {
                        c6 = 6;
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
                    if (i1Var != null) {
                        ?? obj = new Object();
                        obj.f8691H = sentryId;
                        obj.f8693M = d6;
                        obj.f8694Q = str;
                        obj.f8695X = i1Var;
                        obj.f8697Z = hashMap2;
                        obj.f8696Y = num;
                        obj.f8692L = spanId;
                        obj.f8698a0 = hashMap;
                        return obj;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"level\"");
                    iLogger.E(SentryLevel.ERROR, "Missing required field \"level\"", illegalStateException);
                    throw illegalStateException;
                }
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"body\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"body\"", illegalStateException2);
                throw illegalStateException2;
            }
            IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"timestamp\"");
            iLogger.E(SentryLevel.ERROR, "Missing required field \"timestamp\"", illegalStateException3);
            throw illegalStateException3;
        }
        IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"trace_id\"");
        iLogger.E(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException4);
        throw illegalStateException4;
    }
}
