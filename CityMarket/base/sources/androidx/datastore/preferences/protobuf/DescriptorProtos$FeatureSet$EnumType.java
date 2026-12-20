package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$EnumType implements C1463z.a {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);

    public static final int CLOSED_VALUE = 2;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final int OPEN_VALUE = 1;
    private static final C1463z.b<DescriptorProtos$FeatureSet$EnumType> internalValueMap = new C1463z.b<DescriptorProtos$FeatureSet$EnumType>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$EnumType.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$FeatureSet$EnumType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14614a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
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

    public static C1463z.b<DescriptorProtos$FeatureSet$EnumType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14614a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$EnumType valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
