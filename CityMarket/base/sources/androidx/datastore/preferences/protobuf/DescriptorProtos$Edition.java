package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$Edition implements C1463z.a {
    EDITION_UNKNOWN(0),
    EDITION_LEGACY(900),
    EDITION_PROTO2(998),
    EDITION_PROTO3(999),
    EDITION_2023(1000),
    EDITION_2024(1001),
    EDITION_1_TEST_ONLY(1),
    EDITION_2_TEST_ONLY(2),
    EDITION_99997_TEST_ONLY(99997),
    EDITION_99998_TEST_ONLY(99998),
    EDITION_99999_TEST_ONLY(99999),
    EDITION_MAX(Integer.MAX_VALUE);

    public static final int EDITION_1_TEST_ONLY_VALUE = 1;
    public static final int EDITION_2023_VALUE = 1000;
    public static final int EDITION_2024_VALUE = 1001;
    public static final int EDITION_2_TEST_ONLY_VALUE = 2;
    public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
    public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
    public static final int EDITION_99999_TEST_ONLY_VALUE = 99999;
    public static final int EDITION_LEGACY_VALUE = 900;
    public static final int EDITION_MAX_VALUE = Integer.MAX_VALUE;
    public static final int EDITION_PROTO2_VALUE = 998;
    public static final int EDITION_PROTO3_VALUE = 999;
    public static final int EDITION_UNKNOWN_VALUE = 0;
    private static final C1463z.b<DescriptorProtos$Edition> internalValueMap = new C1463z.b<DescriptorProtos$Edition>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$Edition.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$Edition.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14612a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return DescriptorProtos$Edition.forNumber(i10) != null;
        }
    }

    DescriptorProtos$Edition(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$Edition forNumber(int i10) {
        if (i10 == 0) {
            return EDITION_UNKNOWN;
        }
        if (i10 == 1) {
            return EDITION_1_TEST_ONLY;
        }
        if (i10 == 2) {
            return EDITION_2_TEST_ONLY;
        }
        if (i10 == 900) {
            return EDITION_LEGACY;
        }
        if (i10 == Integer.MAX_VALUE) {
            return EDITION_MAX;
        }
        switch (i10) {
            case 998:
                return EDITION_PROTO2;
            case 999:
                return EDITION_PROTO3;
            case 1000:
                return EDITION_2023;
            case 1001:
                return EDITION_2024;
            default:
                switch (i10) {
                    case 99997:
                        return EDITION_99997_TEST_ONLY;
                    case 99998:
                        return EDITION_99998_TEST_ONLY;
                    case 99999:
                        return EDITION_99999_TEST_ONLY;
                    default:
                        return null;
                }
        }
    }

    public static C1463z.b<DescriptorProtos$Edition> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14612a;
    }

    @Deprecated
    public static DescriptorProtos$Edition valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
