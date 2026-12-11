package com.google.firebase.sessions;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import q5.k;
import q5.p;
import x1.W;

/* loaded from: classes.dex */
public final class SessionDetails {
    public static final Companion Companion = new Companion(null);
    private final String firstSessionId;
    private final String sessionId;
    private final int sessionIndex;
    private final long sessionStartTimestampUs;

    public static final class Companion {
        private Companion() {
        }

        public final m5.a serializer() {
            return SessionDetails$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public /* synthetic */ SessionDetails(int i5, String str, String str2, int i6, long j, p pVar) {
        if (15 != (i5 & 15)) {
            k.d(i5, 15, SessionDetails$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.sessionId = str;
        this.firstSessionId = str2;
        this.sessionIndex = i6;
        this.sessionStartTimestampUs = j;
    }

    public static /* synthetic */ SessionDetails copy$default(SessionDetails sessionDetails, String str, String str2, int i5, long j, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = sessionDetails.sessionId;
        }
        if ((i6 & 2) != 0) {
            str2 = sessionDetails.firstSessionId;
        }
        if ((i6 & 4) != 0) {
            i5 = sessionDetails.sessionIndex;
        }
        if ((i6 & 8) != 0) {
            j = sessionDetails.sessionStartTimestampUs;
        }
        int i7 = i5;
        return sessionDetails.copy(str, str2, i7, j);
    }

    public static final void write$Self$com_google_firebase_firebase_sessions(SessionDetails sessionDetails, p5.a aVar, o5.d dVar) {
        Y0.b bVar = (Y0.b) aVar;
        bVar.o(dVar, 0, sessionDetails.sessionId);
        bVar.o(dVar, 1, sessionDetails.firstSessionId);
        int i5 = sessionDetails.sessionIndex;
        bVar.l(dVar, 2);
        bVar.h(i5);
        bVar.m(dVar, 3, sessionDetails.sessionStartTimestampUs);
    }

    public final String component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.firstSessionId;
    }

    public final int component3() {
        return this.sessionIndex;
    }

    public final long component4() {
        return this.sessionStartTimestampUs;
    }

    public final SessionDetails copy(String sessionId, String firstSessionId, int i5, long j) {
        l.f(sessionId, "sessionId");
        l.f(firstSessionId, "firstSessionId");
        return new SessionDetails(sessionId, firstSessionId, i5, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionDetails)) {
            return false;
        }
        SessionDetails sessionDetails = (SessionDetails) obj;
        return l.a(this.sessionId, sessionDetails.sessionId) && l.a(this.firstSessionId, sessionDetails.firstSessionId) && this.sessionIndex == sessionDetails.sessionIndex && this.sessionStartTimestampUs == sessionDetails.sessionStartTimestampUs;
    }

    public final String getFirstSessionId() {
        return this.firstSessionId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getSessionIndex() {
        return this.sessionIndex;
    }

    public final long getSessionStartTimestampUs() {
        return this.sessionStartTimestampUs;
    }

    public int hashCode() {
        return Long.hashCode(this.sessionStartTimestampUs) + ((Integer.hashCode(this.sessionIndex) + W.a(this.sessionId.hashCode() * 31, this.firstSessionId, 31)) * 31);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.sessionId + ", firstSessionId=" + this.firstSessionId + ", sessionIndex=" + this.sessionIndex + ", sessionStartTimestampUs=" + this.sessionStartTimestampUs + ')';
    }

    public SessionDetails(String sessionId, String firstSessionId, int i5, long j) {
        l.f(sessionId, "sessionId");
        l.f(firstSessionId, "firstSessionId");
        this.sessionId = sessionId;
        this.firstSessionId = firstSessionId;
        this.sessionIndex = i5;
        this.sessionStartTimestampUs = j;
    }
}
