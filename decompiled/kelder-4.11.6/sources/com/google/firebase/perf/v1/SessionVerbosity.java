package com.google.firebase.perf.v1;

import com.google.protobuf.M;
import com.google.protobuf.N;
import com.google.protobuf.O;

/* loaded from: classes.dex */
public enum SessionVerbosity implements M {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final N internalValueMap = new N() { // from class: com.google.firebase.perf.v1.SessionVerbosity.1
        /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public SessionVerbosity m5findValueByNumber(int i5) {
            return SessionVerbosity.forNumber(i5);
        }
    };
    private final int value;

    public static final class SessionVerbosityVerifier implements O {
        static final O INSTANCE = new SessionVerbosityVerifier();

        private SessionVerbosityVerifier() {
        }

        @Override // com.google.protobuf.O
        public boolean isInRange(int i5) {
            return SessionVerbosity.forNumber(i5) != null;
        }
    }

    SessionVerbosity(int i5) {
        this.value = i5;
    }

    public static SessionVerbosity forNumber(int i5) {
        if (i5 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i5 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static N internalGetValueMap() {
        return internalValueMap;
    }

    public static O internalGetVerifier() {
        return SessionVerbosityVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.M
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static SessionVerbosity valueOf(int i5) {
        return forNumber(i5);
    }
}
