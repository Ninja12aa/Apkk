package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum JwtEcdsaAlgorithm implements C2432z.a {
    ES_UNKNOWN(0),
    ES256(1),
    ES384(2),
    ES512(3),
    UNRECOGNIZED(-1);

    public static final int ES256_VALUE = 1;
    public static final int ES384_VALUE = 2;
    public static final int ES512_VALUE = 3;
    public static final int ES_UNKNOWN_VALUE = 0;
    private static final C2432z.b<JwtEcdsaAlgorithm> internalValueMap = new C2432z.b<JwtEcdsaAlgorithm>() { // from class: com.google.crypto.tink.proto.JwtEcdsaAlgorithm.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return JwtEcdsaAlgorithm.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21149a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return JwtEcdsaAlgorithm.forNumber(i10) != null;
        }
    }

    JwtEcdsaAlgorithm(int i10) {
        this.value = i10;
    }

    public static JwtEcdsaAlgorithm forNumber(int i10) {
        if (i10 == 0) {
            return ES_UNKNOWN;
        }
        if (i10 == 1) {
            return ES256;
        }
        if (i10 == 2) {
            return ES384;
        }
        if (i10 != 3) {
            return null;
        }
        return ES512;
    }

    public static C2432z.b<JwtEcdsaAlgorithm> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21149a;
    }

    @Deprecated
    public static JwtEcdsaAlgorithm valueOf(int i10) {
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
