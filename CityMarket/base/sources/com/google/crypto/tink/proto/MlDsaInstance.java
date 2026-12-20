package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.C2432z;

/* JADX INFO: loaded from: classes.dex */
public enum MlDsaInstance implements C2432z.a {
    ML_DSA_UNKNOWN_INSTANCE(0),
    ML_DSA_65(1),
    ML_DSA_87(2),
    ML_DSA_44(3),
    UNRECOGNIZED(-1);

    public static final int ML_DSA_44_VALUE = 3;
    public static final int ML_DSA_65_VALUE = 1;
    public static final int ML_DSA_87_VALUE = 2;
    public static final int ML_DSA_UNKNOWN_INSTANCE_VALUE = 0;
    private static final C2432z.b<MlDsaInstance> internalValueMap = new C2432z.b<MlDsaInstance>() { // from class: com.google.crypto.tink.proto.MlDsaInstance.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return MlDsaInstance.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21156a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return MlDsaInstance.forNumber(i10) != null;
        }
    }

    MlDsaInstance(int i10) {
        this.value = i10;
    }

    public static MlDsaInstance forNumber(int i10) {
        if (i10 == 0) {
            return ML_DSA_UNKNOWN_INSTANCE;
        }
        if (i10 == 1) {
            return ML_DSA_65;
        }
        if (i10 == 2) {
            return ML_DSA_87;
        }
        if (i10 != 3) {
            return null;
        }
        return ML_DSA_44;
    }

    public static C2432z.b<MlDsaInstance> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21156a;
    }

    @Deprecated
    public static MlDsaInstance valueOf(int i10) {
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
