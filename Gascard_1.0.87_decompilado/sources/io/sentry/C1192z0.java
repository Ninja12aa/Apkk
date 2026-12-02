package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1192z0 implements I {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0035. Please report as an issue. */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryId sentryId = SentryId.EMPTY_ID;
        ProfileChunk profileChunk = new ProfileChunk(sentryId, sentryId, null, new HashMap(), Double.valueOf(0.0d), "android", SentryOptions.empty());
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -1840434063:
                    if (M6.equals(SentryBaseEvent.JsonKeys.DEBUG_META)) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -362243017:
                    if (M6.equals("measurements")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -309425751:
                    if (M6.equals("profile")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -85904877:
                    if (M6.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 55126294:
                    if (M6.equals("timestamp")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 178573617:
                    if (M6.equals("profiler_id")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 351608024:
                    if (M6.equals("version")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 831846208:
                    if (M6.equals("content_type")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 1090594823:
                    if (M6.equals("release")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case 1102774726:
                    if (M6.equals("client_sdk")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case 1874684019:
                    if (M6.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case 1953158756:
                    if (M6.equals("sampled_profile")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 2005113901:
                    if (M6.equals("chunk_id")) {
                        c6 = '\f';
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    DebugMeta debugMeta = (DebugMeta) objectReader.v(iLogger, new io.sentry.clientreport.a(8));
                    if (debugMeta == null) {
                        break;
                    } else {
                        profileChunk.f8604H = debugMeta;
                        break;
                    }
                case 1:
                    HashMap D4 = objectReader.D(iLogger, new io.sentry.clientreport.a(2));
                    if (D4 == null) {
                        break;
                    } else {
                        profileChunk.f8608X.putAll(D4);
                        break;
                    }
                case 2:
                    io.sentry.protocol.profiling.a aVar = (io.sentry.protocol.profiling.a) objectReader.v(iLogger, new io.sentry.clientreport.a(28));
                    if (aVar == null) {
                        break;
                    } else {
                        profileChunk.f8617g0 = aVar;
                        break;
                    }
                case 3:
                    String z3 = objectReader.z();
                    if (z3 == null) {
                        break;
                    } else {
                        profileChunk.f8611a0 = z3;
                        break;
                    }
                case 4:
                    Double K6 = objectReader.K();
                    if (K6 == null) {
                        break;
                    } else {
                        profileChunk.f8613c0 = K6.doubleValue();
                        break;
                    }
                case 5:
                    SentryId sentryId2 = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                    if (sentryId2 == null) {
                        break;
                    } else {
                        profileChunk.f8605L = sentryId2;
                        break;
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    String z4 = objectReader.z();
                    if (z4 == null) {
                        break;
                    } else {
                        profileChunk.f8612b0 = z4;
                        break;
                    }
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    String z6 = objectReader.z();
                    if (z6 == null) {
                        break;
                    } else {
                        profileChunk.f8614d0 = z6;
                        break;
                    }
                case '\b':
                    String z7 = objectReader.z();
                    if (z7 == null) {
                        break;
                    } else {
                        profileChunk.f8610Z = z7;
                        break;
                    }
                case '\t':
                    SdkVersion sdkVersion = (SdkVersion) objectReader.v(iLogger, new SdkVersion.Deserializer());
                    if (sdkVersion == null) {
                        break;
                    } else {
                        profileChunk.f8607Q = sdkVersion;
                        break;
                    }
                case '\n':
                    String z8 = objectReader.z();
                    if (z8 == null) {
                        break;
                    } else {
                        profileChunk.f8609Y = z8;
                        break;
                    }
                case 11:
                    String z9 = objectReader.z();
                    if (z9 == null) {
                        break;
                    } else {
                        profileChunk.f8616f0 = z9;
                        break;
                    }
                case '\f':
                    SentryId sentryId3 = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                    if (sentryId3 == null) {
                        break;
                    } else {
                        profileChunk.f8606M = sentryId3;
                        break;
                    }
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        profileChunk.h0 = concurrentHashMap;
        objectReader.f();
        return profileChunk;
    }
}
