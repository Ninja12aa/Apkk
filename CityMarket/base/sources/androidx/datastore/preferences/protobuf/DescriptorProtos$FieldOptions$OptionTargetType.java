package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FieldOptions$OptionTargetType implements C1463z.a {
    TARGET_TYPE_UNKNOWN(0),
    TARGET_TYPE_FILE(1),
    TARGET_TYPE_EXTENSION_RANGE(2),
    TARGET_TYPE_MESSAGE(3),
    TARGET_TYPE_FIELD(4),
    TARGET_TYPE_ONEOF(5),
    TARGET_TYPE_ENUM(6),
    TARGET_TYPE_ENUM_ENTRY(7),
    TARGET_TYPE_SERVICE(8),
    TARGET_TYPE_METHOD(9);

    public static final int TARGET_TYPE_ENUM_ENTRY_VALUE = 7;
    public static final int TARGET_TYPE_ENUM_VALUE = 6;
    public static final int TARGET_TYPE_EXTENSION_RANGE_VALUE = 2;
    public static final int TARGET_TYPE_FIELD_VALUE = 4;
    public static final int TARGET_TYPE_FILE_VALUE = 1;
    public static final int TARGET_TYPE_MESSAGE_VALUE = 3;
    public static final int TARGET_TYPE_METHOD_VALUE = 9;
    public static final int TARGET_TYPE_ONEOF_VALUE = 5;
    public static final int TARGET_TYPE_SERVICE_VALUE = 8;
    public static final int TARGET_TYPE_UNKNOWN_VALUE = 0;
    private static final C1463z.b<DescriptorProtos$FieldOptions$OptionTargetType> internalValueMap = new C1463z.b<DescriptorProtos$FieldOptions$OptionTargetType>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionTargetType.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$FieldOptions$OptionTargetType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14625a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FieldOptions$OptionTargetType.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$OptionTargetType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$OptionTargetType forNumber(int i10) {
        switch (i10) {
            case 0:
                return TARGET_TYPE_UNKNOWN;
            case 1:
                return TARGET_TYPE_FILE;
            case 2:
                return TARGET_TYPE_EXTENSION_RANGE;
            case 3:
                return TARGET_TYPE_MESSAGE;
            case 4:
                return TARGET_TYPE_FIELD;
            case 5:
                return TARGET_TYPE_ONEOF;
            case 6:
                return TARGET_TYPE_ENUM;
            case 7:
                return TARGET_TYPE_ENUM_ENTRY;
            case 8:
                return TARGET_TYPE_SERVICE;
            case 9:
                return TARGET_TYPE_METHOD;
            default:
                return null;
        }
    }

    public static C1463z.b<DescriptorProtos$FieldOptions$OptionTargetType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14625a;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$OptionTargetType valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
