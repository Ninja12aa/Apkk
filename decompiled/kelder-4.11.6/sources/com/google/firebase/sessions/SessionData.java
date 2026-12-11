package com.google.firebase.sessions;

import X2.AbstractC0317s;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import q5.h;
import q5.k;
import q5.p;
import q5.q;

/* loaded from: classes.dex */
public final class SessionData {
    private static final F4.d[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private final Time backgroundTime;
    private final Map<String, ProcessData> processDataMap;
    private final SessionDetails sessionDetails;

    public static final class Companion {
        private Companion() {
        }

        public final m5.a serializer() {
            return SessionData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    static {
        F4.e[] eVarArr = F4.e.f1644S;
        $childSerializers = new F4.d[]{null, null, AbstractC0317s.a(new com.google.firebase.crashlytics.internal.concurrency.b(3))};
    }

    public /* synthetic */ SessionData(int i5, SessionDetails sessionDetails, Time time, Map map, p pVar) {
        if (1 != (i5 & 1)) {
            k.d(i5, 1, SessionData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.sessionDetails = sessionDetails;
        if ((i5 & 2) == 0) {
            this.backgroundTime = null;
        } else {
            this.backgroundTime = time;
        }
        if ((i5 & 4) == 0) {
            this.processDataMap = null;
        } else {
            this.processDataMap = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ m5.a _childSerializers$_anonymous_() {
        q qVar = q.f11586a;
        return new h(ProcessData$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionData copy$default(SessionData sessionData, SessionDetails sessionDetails, Time time, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            sessionDetails = sessionData.sessionDetails;
        }
        if ((i5 & 2) != 0) {
            time = sessionData.backgroundTime;
        }
        if ((i5 & 4) != 0) {
            map = sessionData.processDataMap;
        }
        return sessionData.copy(sessionDetails, time, map);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(SessionData sessionData, p5.a aVar, o5.d dVar) {
        F4.d[] dVarArr = $childSerializers;
        Y0.b bVar = (Y0.b) aVar;
        bVar.n(dVar, 0, SessionDetails$$serializer.INSTANCE, sessionData.sessionDetails);
        if (bVar.k(dVar) || sessionData.backgroundTime != null) {
            bVar.f(dVar, 1, Time$$serializer.INSTANCE, sessionData.backgroundTime);
        }
        if (!bVar.k(dVar) && sessionData.processDataMap == null) {
            return;
        }
        bVar.f(dVar, 2, (m5.a) dVarArr[2].getValue(), sessionData.processDataMap);
    }

    public final SessionDetails component1() {
        return this.sessionDetails;
    }

    public final Time component2() {
        return this.backgroundTime;
    }

    public final Map<String, ProcessData> component3() {
        return this.processDataMap;
    }

    public final SessionData copy(SessionDetails sessionDetails, Time time, Map<String, ProcessData> map) {
        l.f(sessionDetails, "sessionDetails");
        return new SessionData(sessionDetails, time, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionData)) {
            return false;
        }
        SessionData sessionData = (SessionData) obj;
        return l.a(this.sessionDetails, sessionData.sessionDetails) && l.a(this.backgroundTime, sessionData.backgroundTime) && l.a(this.processDataMap, sessionData.processDataMap);
    }

    public final Time getBackgroundTime() {
        return this.backgroundTime;
    }

    public final Map<String, ProcessData> getProcessDataMap() {
        return this.processDataMap;
    }

    public final SessionDetails getSessionDetails() {
        return this.sessionDetails;
    }

    public int hashCode() {
        int hashCode = this.sessionDetails.hashCode() * 31;
        Time time = this.backgroundTime;
        int hashCode2 = (hashCode + (time == null ? 0 : time.hashCode())) * 31;
        Map<String, ProcessData> map = this.processDataMap;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SessionData(sessionDetails=" + this.sessionDetails + ", backgroundTime=" + this.backgroundTime + ", processDataMap=" + this.processDataMap + ')';
    }

    public SessionData(SessionDetails sessionDetails, Time time, Map<String, ProcessData> map) {
        l.f(sessionDetails, "sessionDetails");
        this.sessionDetails = sessionDetails;
        this.backgroundTime = time;
        this.processDataMap = map;
    }

    public /* synthetic */ SessionData(SessionDetails sessionDetails, Time time, Map map, int i5, f fVar) {
        this(sessionDetails, (i5 & 2) != 0 ? null : time, (i5 & 4) != 0 ? null : map);
    }
}
