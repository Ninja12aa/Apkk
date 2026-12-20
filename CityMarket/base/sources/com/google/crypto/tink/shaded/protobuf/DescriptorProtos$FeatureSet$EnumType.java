package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$EnumType implements C2432z.a {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);

    public static final int CLOSED_VALUE = 2;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final int OPEN_VALUE = 1;
    private static final C2432z.b<DescriptorProtos$FeatureSet$EnumType> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$EnumType>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$EnumType.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$EnumType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21172a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$EnumType.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$EnumType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$EnumType forNumber(int i10) {
        if (i10 == 0) {
            return ENUM_TYPE_UNKNOWN;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 != 2) {
            return null;
        }
        return CLOSED;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$EnumType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21172a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$EnumType valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
