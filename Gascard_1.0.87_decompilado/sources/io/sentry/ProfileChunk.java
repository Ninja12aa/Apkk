package io.sentry;

import O2.R6;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ProfileChunk implements T {

    /* renamed from: L, reason: collision with root package name */
    public SentryId f8605L;

    /* renamed from: M, reason: collision with root package name */
    public SentryId f8606M;

    /* renamed from: Q, reason: collision with root package name */
    public SdkVersion f8607Q;

    /* renamed from: X, reason: collision with root package name */
    public final Map f8608X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8609Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f8610Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f8611a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f8612b0;

    /* renamed from: c0, reason: collision with root package name */
    public double f8613c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f8614d0;

    /* renamed from: e0, reason: collision with root package name */
    public final File f8615e0;

    /* renamed from: g0, reason: collision with root package name */
    public io.sentry.protocol.profiling.a f8617g0;
    public ConcurrentHashMap h0;

    /* renamed from: f0, reason: collision with root package name */
    public String f8616f0 = null;

    /* renamed from: H, reason: collision with root package name */
    public DebugMeta f8604H = null;

    public ProfileChunk(SentryId sentryId, SentryId sentryId2, File file, AbstractMap abstractMap, Double d6, String str, SentryOptions sentryOptions) {
        String str2;
        this.f8605L = sentryId;
        this.f8606M = sentryId2;
        this.f8615e0 = file;
        this.f8608X = abstractMap;
        this.f8607Q = sentryOptions.getSdkVersion();
        if (sentryOptions.getRelease() != null) {
            str2 = sentryOptions.getRelease();
        } else {
            str2 = "";
        }
        this.f8610Z = str2;
        this.f8611a0 = sentryOptions.getEnvironment();
        this.f8609Y = str;
        this.f8612b0 = "2";
        this.f8613c0 = d6.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileChunk) {
                ProfileChunk profileChunk = (ProfileChunk) obj;
                if (Objects.equals(this.f8604H, profileChunk.f8604H) && Objects.equals(this.f8605L, profileChunk.f8605L) && Objects.equals(this.f8606M, profileChunk.f8606M) && Objects.equals(this.f8607Q, profileChunk.f8607Q) && Objects.equals(this.f8608X, profileChunk.f8608X) && Objects.equals(this.f8609Y, profileChunk.f8609Y) && Objects.equals(this.f8610Z, profileChunk.f8610Z) && Objects.equals(this.f8611a0, profileChunk.f8611a0) && Objects.equals(this.f8612b0, profileChunk.f8612b0) && Objects.equals(this.f8616f0, profileChunk.f8616f0) && Objects.equals(this.h0, profileChunk.h0) && Objects.equals(this.f8617g0, profileChunk.f8617g0)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f8604H, this.f8605L, this.f8606M, this.f8607Q, this.f8608X, this.f8609Y, this.f8610Z, this.f8611a0, this.f8612b0, this.f8616f0, this.f8617g0, this.h0);
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f8604H != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.DEBUG_META).v(iLogger, this.f8604H);
        }
        objectWriter.H("profiler_id").v(iLogger, this.f8605L);
        objectWriter.H("chunk_id").v(iLogger, this.f8606M);
        if (this.f8607Q != null) {
            objectWriter.H("client_sdk").v(iLogger, this.f8607Q);
        }
        Map map = this.f8608X;
        if (!map.isEmpty()) {
            String D4 = objectWriter.D();
            objectWriter.O("");
            objectWriter.H("measurements").v(iLogger, map);
            objectWriter.O(D4);
        }
        objectWriter.H(SentryBaseEvent.JsonKeys.PLATFORM).v(iLogger, this.f8609Y);
        objectWriter.H("release").v(iLogger, this.f8610Z);
        if (this.f8611a0 != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.ENVIRONMENT).v(iLogger, this.f8611a0);
        }
        objectWriter.H("version").v(iLogger, this.f8612b0);
        if (this.f8614d0 != null) {
            objectWriter.H("content_type").v(iLogger, this.f8614d0);
        }
        if (this.f8616f0 != null) {
            objectWriter.H("sampled_profile").v(iLogger, this.f8616f0);
        }
        objectWriter.H("timestamp").v(iLogger, R6.a(this.f8613c0));
        if (this.f8617g0 != null) {
            objectWriter.H("profile").v(iLogger, this.f8617g0);
        }
        ConcurrentHashMap concurrentHashMap = this.h0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.h0.get(k6));
            }
        }
        objectWriter.f();
    }
}
