package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum SlhDsaHashType implements C2432z.a {
    SLH_DSA_HASH_TYPE_UNSPECIFIED(0),
    SHA2(1),
    SHAKE(2),
    UNRECOGNIZED(-1);

    public static final int SHA2_VALUE = 1;
    public static final int SHAKE_VALUE = 2;
    public static final int SLH_DSA_HASH_TYPE_UNSPECIFIED_VALUE = 0;
    private static final C2432z.b<SlhDsaHashType> internalValueMap = new C2432z.b<SlhDsaHashType>() { // from class: com.google.crypto.tink.proto.SlhDsaHashType.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return SlhDsaHashType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21158a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return SlhDsaHashType.forNumber(i10) != null;
        }
    }

    SlhDsaHashType(int i10) {
        this.value = i10;
    }

    public static SlhDsaHashType forNumber(int i10) {
        if (i10 == 0) {
            return SLH_DSA_HASH_TYPE_UNSPECIFIED;
        }
        if (i10 == 1) {
            return SHA2;
        }
        if (i10 != 2) {
            return null;
        }
        return SHAKE;
    }

    public static C2432z.b<SlhDsaHashType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21158a;
    }

    @Deprecated
    public static SlhDsaHashType valueOf(int i10) {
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
