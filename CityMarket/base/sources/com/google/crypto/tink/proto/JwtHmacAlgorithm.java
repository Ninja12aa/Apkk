package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum JwtHmacAlgorithm implements C2432z.a {
    HS_UNKNOWN(0),
    HS256(1),
    HS384(2),
    HS512(3),
    UNRECOGNIZED(-1);

    public static final int HS256_VALUE = 1;
    public static final int HS384_VALUE = 2;
    public static final int HS512_VALUE = 3;
    public static final int HS_UNKNOWN_VALUE = 0;
    private static final C2432z.b<JwtHmacAlgorithm> internalValueMap = new C2432z.b<JwtHmacAlgorithm>() { // from class: com.google.crypto.tink.proto.JwtHmacAlgorithm.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return JwtHmacAlgorithm.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21150a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return JwtHmacAlgorithm.forNumber(i10) != null;
        }
    }

    JwtHmacAlgorithm(int i10) {
        this.value = i10;
    }

    public static JwtHmacAlgorithm forNumber(int i10) {
        if (i10 == 0) {
            return HS_UNKNOWN;
        }
        if (i10 == 1) {
            return HS256;
        }
        if (i10 == 2) {
            return HS384;
        }
        if (i10 != 3) {
            return null;
        }
        return HS512;
    }

    public static C2432z.b<JwtHmacAlgorithm> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21150a;
    }

    @Deprecated
    public static JwtHmacAlgorithm valueOf(int i10) {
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
