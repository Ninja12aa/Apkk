package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum JwtRsaSsaPkcs1Algorithm implements C2432z.a {
    RS_UNKNOWN(0),
    RS256(1),
    RS384(2),
    RS512(3),
    UNRECOGNIZED(-1);

    public static final int RS256_VALUE = 1;
    public static final int RS384_VALUE = 2;
    public static final int RS512_VALUE = 3;
    public static final int RS_UNKNOWN_VALUE = 0;
    private static final C2432z.b<JwtRsaSsaPkcs1Algorithm> internalValueMap = new C2432z.b<JwtRsaSsaPkcs1Algorithm>() { // from class: com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return JwtRsaSsaPkcs1Algorithm.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21151a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return JwtRsaSsaPkcs1Algorithm.forNumber(i10) != null;
        }
    }

    JwtRsaSsaPkcs1Algorithm(int i10) {
        this.value = i10;
    }

    public static JwtRsaSsaPkcs1Algorithm forNumber(int i10) {
        if (i10 == 0) {
            return RS_UNKNOWN;
        }
        if (i10 == 1) {
            return RS256;
        }
        if (i10 == 2) {
            return RS384;
        }
        if (i10 != 3) {
            return null;
        }
        return RS512;
    }

    public static C2432z.b<JwtRsaSsaPkcs1Algorithm> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21151a;
    }

    @Deprecated
    public static JwtRsaSsaPkcs1Algorithm valueOf(int i10) {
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
