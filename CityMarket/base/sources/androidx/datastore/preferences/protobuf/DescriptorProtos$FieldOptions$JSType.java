package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FieldOptions$JSType implements C1463z.a {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);

    public static final int JS_NORMAL_VALUE = 0;
    public static final int JS_NUMBER_VALUE = 2;
    public static final int JS_STRING_VALUE = 1;
    private static final C1463z.b<DescriptorProtos$FieldOptions$JSType> internalValueMap = new C1463z.b<DescriptorProtos$FieldOptions$JSType>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$JSType.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14623a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$JSType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$JSType forNumber(int i10) {
        if (i10 == 0) {
            return JS_NORMAL;
        }
        if (i10 == 1) {
            return JS_STRING;
        }
        if (i10 != 2) {
            return null;
        }
        return JS_NUMBER;
    }

    public static C1463z.b<DescriptorProtos$FieldOptions$JSType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14623a;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$JSType valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
