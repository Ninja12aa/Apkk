package com.google.firebase.perf.v1;

import com.google.protobuf.M;
import com.google.protobuf.N;
import com.google.protobuf.O;

/* loaded from: classes.dex */
public enum ApplicationProcessState implements M {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    private static final N internalValueMap = new N() { // from class: com.google.firebase.perf.v1.ApplicationProcessState.1
        /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public ApplicationProcessState m0findValueByNumber(int i5) {
            return ApplicationProcessState.forNumber(i5);
        }
    };
    private final int value;

    public static final class ApplicationProcessStateVerifier implements O {
        static final O INSTANCE = new ApplicationProcessStateVerifier();

        private ApplicationProcessStateVerifier() {
        }

        @Override // com.google.protobuf.O
        public boolean isInRange(int i5) {
            return ApplicationProcessState.forNumber(i5) != null;
        }
    }

    ApplicationProcessState(int i5) {
        this.value = i5;
    }

    public static ApplicationProcessState forNumber(int i5) {
        if (i5 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i5 == 1) {
            return FOREGROUND;
        }
        if (i5 == 2) {
            return BACKGROUND;
        }
        if (i5 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static N internalGetValueMap() {
        return internalValueMap;
    }

    public static O internalGetVerifier() {
        return ApplicationProcessStateVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.M
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ApplicationProcessState valueOf(int i5) {
        return forNumber(i5);
    }
}
