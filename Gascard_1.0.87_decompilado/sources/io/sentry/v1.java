package io.sentry;

import io.sentry.Breadcrumb;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v1 implements I {
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w1 a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryId sentryId = null;
        SpanId spanId = null;
        String str = null;
        ConcurrentHashMap concurrentHashMap = null;
        SpanId spanId2 = null;
        String str2 = null;
        y1 y1Var = null;
        String str3 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        Map map = null;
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
                            spanId = new SpanId(objectReader.j());
                            break;
                        case 1:
                            spanId2 = (SpanId) objectReader.v(iLogger, new C0(10));
                            break;
                        case 2:
                            str2 = objectReader.j();
                            break;
                        case 3:
                            str3 = objectReader.j();
                            break;
                        case 4:
                            y1Var = (y1) objectReader.v(iLogger, new C0(11));
                            break;
                        case 5:
                            str = objectReader.j();
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            map = (Map) objectReader.y();
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            concurrentHashMap2 = io.sentry.util.a.p((Map) objectReader.y());
                            break;
                        case '\b':
                            sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M6);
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
                case -1008619738:
                    if (M6.equals(Breadcrumb.JsonKeys.ORIGIN)) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                case -892481550:
                    if (M6.equals("status")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    break;
                case 3553:
                    if (M6.equals("op")) {
                        c6 = 5;
                    }
                    switch (c6) {
                    }
                    break;
                case 3076010:
                    if (M6.equals("data")) {
                        c6 = 6;
                    }
                    switch (c6) {
                    }
                    break;
                case 3552281:
                    if (M6.equals(SentryBaseEvent.JsonKeys.TAGS)) {
                        c6 = 7;
                    }
                    switch (c6) {
                    }
                    break;
                case 1270300245:
                    if (M6.equals("trace_id")) {
                        c6 = '\b';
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
        if (sentryId != null) {
            if (spanId != null) {
                if (str == null) {
                    str = "";
                }
                w1 w1Var = new w1(sentryId, spanId, str, spanId2);
                w1Var.f10466Y = str2;
                w1Var.f10467Z = y1Var;
                w1Var.f10469b0 = str3;
                if (concurrentHashMap2 != null) {
                    w1Var.f10468a0 = concurrentHashMap2;
                }
                if (map != null) {
                    w1Var.f10470c0 = map;
                }
                w1Var.f10471d0 = concurrentHashMap;
                objectReader.f();
                return w1Var;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"span_id\"");
            iLogger.E(SentryLevel.ERROR, "Missing required field \"span_id\"", illegalStateException);
            throw illegalStateException;
        }
        IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"trace_id\"");
        iLogger.E(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException2);
        throw illegalStateException2;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
