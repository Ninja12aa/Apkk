package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum CompositeMlDsaClassicalAlgorithm implements C2432z.a {
    CLASSICAL_ALGORITHM_UNKNOWN(0),
    CLASSICAL_ALGORITHM_ED25519(1),
    CLASSICAL_ALGORITHM_ECDSA_P256(2),
    CLASSICAL_ALGORITHM_ECDSA_P384(3),
    CLASSICAL_ALGORITHM_ECDSA_P521(4),
    CLASSICAL_ALGORITHM_RSA3072_PSS(5),
    CLASSICAL_ALGORITHM_RSA4096_PSS(6),
    CLASSICAL_ALGORITHM_RSA3072_PKCS1(7),
    CLASSICAL_ALGORITHM_RSA4096_PKCS1(8),
    UNRECOGNIZED(-1);

    public static final int CLASSICAL_ALGORITHM_ECDSA_P256_VALUE = 2;
    public static final int CLASSICAL_ALGORITHM_ECDSA_P384_VALUE = 3;
    public static final int CLASSICAL_ALGORITHM_ECDSA_P521_VALUE = 4;
    public static final int CLASSICAL_ALGORITHM_ED25519_VALUE = 1;
    public static final int CLASSICAL_ALGORITHM_RSA3072_PKCS1_VALUE = 7;
    public static final int CLASSICAL_ALGORITHM_RSA3072_PSS_VALUE = 5;
    public static final int CLASSICAL_ALGORITHM_RSA4096_PKCS1_VALUE = 8;
    public static final int CLASSICAL_ALGORITHM_RSA4096_PSS_VALUE = 6;
    public static final int CLASSICAL_ALGORITHM_UNKNOWN_VALUE = 0;
    private static final C2432z.b<CompositeMlDsaClassicalAlgorithm> internalValueMap = new C2432z.b<CompositeMlDsaClassicalAlgorithm>() { // from class: com.google.crypto.tink.proto.CompositeMlDsaClassicalAlgorithm.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return CompositeMlDsaClassicalAlgorithm.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21141a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return CompositeMlDsaClassicalAlgorithm.forNumber(i10) != null;
        }
    }

    CompositeMlDsaClassicalAlgorithm(int i10) {
        this.value = i10;
    }

    public static CompositeMlDsaClassicalAlgorithm forNumber(int i10) {
        switch (i10) {
            case 0:
                return CLASSICAL_ALGORITHM_UNKNOWN;
            case 1:
                return CLASSICAL_ALGORITHM_ED25519;
            case 2:
                return CLASSICAL_ALGORITHM_ECDSA_P256;
            case 3:
                return CLASSICAL_ALGORITHM_ECDSA_P384;
            case 4:
                return CLASSICAL_ALGORITHM_ECDSA_P521;
            case 5:
                return CLASSICAL_ALGORITHM_RSA3072_PSS;
            case 6:
                return CLASSICAL_ALGORITHM_RSA4096_PSS;
            case 7:
                return CLASSICAL_ALGORITHM_RSA3072_PKCS1;
            case 8:
                return CLASSICAL_ALGORITHM_RSA4096_PKCS1;
            default:
                return null;
        }
    }

    public static C2432z.b<CompositeMlDsaClassicalAlgorithm> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21141a;
    }

    @Deprecated
    public static CompositeMlDsaClassicalAlgorithm valueOf(int i10) {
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
