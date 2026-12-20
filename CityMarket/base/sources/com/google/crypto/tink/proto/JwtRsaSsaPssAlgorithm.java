package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum JwtRsaSsaPssAlgorithm implements C2432z.a {
    PS_UNKNOWN(0),
    PS256(1),
    PS384(2),
    PS512(3),
    UNRECOGNIZED(-1);

    public static final int PS256_VALUE = 1;
    public static final int PS384_VALUE = 2;
    public static final int PS512_VALUE = 3;
    public static final int PS_UNKNOWN_VALUE = 0;
    private static final C2432z.b<JwtRsaSsaPssAlgorithm> internalValueMap = new C2432z.b<JwtRsaSsaPssAlgorithm>() { // from class: com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return JwtRsaSsaPssAlgorithm.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21152a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return JwtRsaSsaPssAlgorithm.forNumber(i10) != null;
        }
    }

    JwtRsaSsaPssAlgorithm(int i10) {
        this.value = i10;
    }

    public static JwtRsaSsaPssAlgorithm forNumber(int i10) {
        if (i10 == 0) {
            return PS_UNKNOWN;
        }
        if (i10 == 1) {
            return PS256;
        }
        if (i10 == 2) {
            return PS384;
        }
        if (i10 != 3) {
            return null;
        }
        return PS512;
    }

    public static C2432z.b<JwtRsaSsaPssAlgorithm> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21152a;
    }

    @Deprecated
    public static JwtRsaSsaPssAlgorithm valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
