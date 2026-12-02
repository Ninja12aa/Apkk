package io.sentry;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A1 implements I {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String D4 = AbstractC0025m0.D("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(D4);
        iLogger.E(SentryLevel.ERROR, D4, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6 A[SYNTHETIC] */
    @Override // io.sentry.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ConcurrentHashMap concurrentHashMap = null;
        SentryId sentryId = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        SentryId sentryId2 = null;
        String str8 = null;
        while (true) {
            SentryId sentryId3 = sentryId;
            if (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                char c6 = 65535;
                switch (M6.hashCode()) {
                    case -454767501:
                        if (M6.equals(SentryReplayEvent.JsonKeys.REPLAY_ID)) {
                            c6 = 0;
                        }
                        switch (c6) {
                            case 0:
                                sentryId2 = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                                break;
                            case 1:
                                str4 = objectReader.z();
                                break;
                            case 2:
                                str3 = objectReader.z();
                                break;
                            case 3:
                                str8 = objectReader.z();
                                break;
                            case 4:
                                str6 = objectReader.z();
                                break;
                            case 5:
                                str2 = objectReader.z();
                                break;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                str7 = objectReader.z();
                                break;
                            case '\b':
                                str = objectReader.j();
                                break;
                            case '\t':
                                str5 = objectReader.z();
                                break;
                            default:
                                if (concurrentHashMap == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap, M6);
                                break;
                        }
                        sentryId = sentryId3;
                    case -147132913:
                        if (M6.equals("user_id")) {
                            c6 = 1;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case -85904877:
                        if (M6.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                            c6 = 2;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 153192858:
                        if (M6.equals("sample_rand")) {
                            c6 = 3;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 153193045:
                        if (M6.equals("sample_rate")) {
                            c6 = 4;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 1090594823:
                        if (M6.equals("release")) {
                            c6 = 5;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 1270300245:
                        if (M6.equals("trace_id")) {
                            c6 = 6;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 1864843258:
                        if (M6.equals("sampled")) {
                            c6 = 7;
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 1904812937:
                        if (M6.equals("public_key")) {
                            c6 = '\b';
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    case 2141246174:
                        if (M6.equals(SentryEvent.JsonKeys.TRANSACTION)) {
                            c6 = '\t';
                        }
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                    default:
                        switch (c6) {
                        }
                        sentryId = sentryId3;
                        break;
                }
            } else {
                if (sentryId3 != null) {
                    if (str != null) {
                        TraceContext traceContext = new TraceContext(sentryId3, str, str2, str3, str4, str5, str6, str7, sentryId2, str8);
                        traceContext.f8744d0 = concurrentHashMap;
                        objectReader.f();
                        return traceContext;
                    }
                    throw a("public_key", iLogger);
                }
                throw a("trace_id", iLogger);
            }
        }
    }
}
