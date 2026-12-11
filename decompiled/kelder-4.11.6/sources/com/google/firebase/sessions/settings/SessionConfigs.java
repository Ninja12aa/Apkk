package com.google.firebase.sessions.settings;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import m5.a;
import o5.d;
import q5.c;
import q5.i;
import q5.k;
import q5.p;

/* loaded from: classes.dex */
public final class SessionConfigs {
    public static final Companion Companion = new Companion(null);
    private final Integer cacheDurationSeconds;
    private final Long cacheUpdatedTimeSeconds;
    private final Double sessionSamplingRate;
    private final Integer sessionTimeoutSeconds;
    private final Boolean sessionsEnabled;

    public static final class Companion {
        private Companion() {
        }

        public final a serializer() {
            return SessionConfigs$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public /* synthetic */ SessionConfigs(int i5, Boolean bool, Double d4, Integer num, Integer num2, Long l6, p pVar) {
        if (31 != (i5 & 31)) {
            k.d(i5, 31, SessionConfigs$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.sessionsEnabled = bool;
        this.sessionSamplingRate = d4;
        this.sessionTimeoutSeconds = num;
        this.cacheDurationSeconds = num2;
        this.cacheUpdatedTimeSeconds = l6;
    }

    public static /* synthetic */ SessionConfigs copy$default(SessionConfigs sessionConfigs, Boolean bool, Double d4, Integer num, Integer num2, Long l6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bool = sessionConfigs.sessionsEnabled;
        }
        if ((i5 & 2) != 0) {
            d4 = sessionConfigs.sessionSamplingRate;
        }
        if ((i5 & 4) != 0) {
            num = sessionConfigs.sessionTimeoutSeconds;
        }
        if ((i5 & 8) != 0) {
            num2 = sessionConfigs.cacheDurationSeconds;
        }
        if ((i5 & 16) != 0) {
            l6 = sessionConfigs.cacheUpdatedTimeSeconds;
        }
        Long l7 = l6;
        Integer num3 = num;
        return sessionConfigs.copy(bool, d4, num3, num2, l7);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(SessionConfigs sessionConfigs, p5.a aVar, d dVar) {
        aVar.f(dVar, 0, q5.a.f11548a, sessionConfigs.sessionsEnabled);
        aVar.f(dVar, 1, c.f11550a, sessionConfigs.sessionSamplingRate);
        q5.f fVar = q5.f.f11557a;
        aVar.f(dVar, 2, fVar, sessionConfigs.sessionTimeoutSeconds);
        aVar.f(dVar, 3, fVar, sessionConfigs.cacheDurationSeconds);
        aVar.f(dVar, 4, i.f11563a, sessionConfigs.cacheUpdatedTimeSeconds);
    }

    public final Boolean component1() {
        return this.sessionsEnabled;
    }

    public final Double component2() {
        return this.sessionSamplingRate;
    }

    public final Integer component3() {
        return this.sessionTimeoutSeconds;
    }

    public final Integer component4() {
        return this.cacheDurationSeconds;
    }

    public final Long component5() {
        return this.cacheUpdatedTimeSeconds;
    }

    public final SessionConfigs copy(Boolean bool, Double d4, Integer num, Integer num2, Long l6) {
        return new SessionConfigs(bool, d4, num, num2, l6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionConfigs)) {
            return false;
        }
        SessionConfigs sessionConfigs = (SessionConfigs) obj;
        return l.a(this.sessionsEnabled, sessionConfigs.sessionsEnabled) && l.a(this.sessionSamplingRate, sessionConfigs.sessionSamplingRate) && l.a(this.sessionTimeoutSeconds, sessionConfigs.sessionTimeoutSeconds) && l.a(this.cacheDurationSeconds, sessionConfigs.cacheDurationSeconds) && l.a(this.cacheUpdatedTimeSeconds, sessionConfigs.cacheUpdatedTimeSeconds);
    }

    public final Integer getCacheDurationSeconds() {
        return this.cacheDurationSeconds;
    }

    public final Long getCacheUpdatedTimeSeconds() {
        return this.cacheUpdatedTimeSeconds;
    }

    public final Double getSessionSamplingRate() {
        return this.sessionSamplingRate;
    }

    public final Integer getSessionTimeoutSeconds() {
        return this.sessionTimeoutSeconds;
    }

    public final Boolean getSessionsEnabled() {
        return this.sessionsEnabled;
    }

    public int hashCode() {
        Boolean bool = this.sessionsEnabled;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d4 = this.sessionSamplingRate;
        int hashCode2 = (hashCode + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num = this.sessionTimeoutSeconds;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.cacheDurationSeconds;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l6 = this.cacheUpdatedTimeSeconds;
        return hashCode4 + (l6 != null ? l6.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.sessionsEnabled + ", sessionSamplingRate=" + this.sessionSamplingRate + ", sessionTimeoutSeconds=" + this.sessionTimeoutSeconds + ", cacheDurationSeconds=" + this.cacheDurationSeconds + ", cacheUpdatedTimeSeconds=" + this.cacheUpdatedTimeSeconds + ')';
    }

    public SessionConfigs(Boolean bool, Double d4, Integer num, Integer num2, Long l6) {
        this.sessionsEnabled = bool;
        this.sessionSamplingRate = d4;
        this.sessionTimeoutSeconds = num;
        this.cacheDurationSeconds = num2;
        this.cacheUpdatedTimeSeconds = l6;
    }
}
