package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$FieldPresence implements C1463z.a {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final C1463z.b<DescriptorProtos$FeatureSet$FieldPresence> internalValueMap = new C1463z.b<DescriptorProtos$FeatureSet$FieldPresence>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$FieldPresence.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14615a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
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

    public static C1463z.b<DescriptorProtos$FeatureSet$FieldPresence> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14615a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
