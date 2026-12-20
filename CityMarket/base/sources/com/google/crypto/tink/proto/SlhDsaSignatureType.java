package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum SlhDsaSignatureType implements C2432z.a {
    SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED(0),
    FAST_SIGNING(1),
    SMALL_SIGNATURE(2),
    UNRECOGNIZED(-1);

    public static final int FAST_SIGNING_VALUE = 1;
    public static final int SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int SMALL_SIGNATURE_VALUE = 2;
    private static final C2432z.b<SlhDsaSignatureType> internalValueMap = new C2432z.b<SlhDsaSignatureType>() { // from class: com.google.crypto.tink.proto.SlhDsaSignatureType.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return SlhDsaSignatureType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21159a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return SlhDsaSignatureType.forNumber(i10) != null;
        }
    }

    SlhDsaSignatureType(int i10) {
        this.value = i10;
    }

    public static SlhDsaSignatureType forNumber(int i10) {
        if (i10 == 0) {
            return SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED;
        }
        if (i10 == 1) {
            return FAST_SIGNING;
        }
        if (i10 != 2) {
            return null;
        }
        return SMALL_SIGNATURE;
    }

    public static C2432z.b<SlhDsaSignatureType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21159a;
    }

    @Deprecated
    public static SlhDsaSignatureType valueOf(int i10) {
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
