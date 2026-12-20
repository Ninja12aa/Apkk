package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$FieldPresence implements C2432z.a {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final C2432z.b<DescriptorProtos$FeatureSet$FieldPresence> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$FieldPresence>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$FieldPresence.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21173a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$FieldPresence(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$FieldPresence forNumber(int i10) {
        if (i10 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i10 == 1) {
            return EXPLICIT;
        }
        if (i10 == 2) {
            return IMPLICIT;
        }
        if (i10 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$FieldPresence> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21173a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
