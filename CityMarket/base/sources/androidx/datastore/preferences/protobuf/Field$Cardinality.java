package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum Field$Cardinality implements C1463z.a {
    CARDINALITY_UNKNOWN(0),
    CARDINALITY_OPTIONAL(1),
    CARDINALITY_REQUIRED(2),
    CARDINALITY_REPEATED(3),
    UNRECOGNIZED(-1);

    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final int CARDINALITY_UNKNOWN_VALUE = 0;
    private static final C1463z.b<Field$Cardinality> internalValueMap = new C1463z.b<Field$Cardinality>() { // from class: androidx.datastore.preferences.protobuf.Field$Cardinality.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return Field$Cardinality.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14629a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return Field$Cardinality.forNumber(i10) != null;
        }
    }

    Field$Cardinality(int i10) {
        this.value = i10;
    }

    public static Field$Cardinality forNumber(int i10) {
        if (i10 == 0) {
            return CARDINALITY_UNKNOWN;
        }
        if (i10 == 1) {
            return CARDINALITY_OPTIONAL;
        }
        if (i10 == 2) {
            return CARDINALITY_REQUIRED;
        }
        if (i10 != 3) {
            return null;
        }
        return CARDINALITY_REPEATED;
    }

    public static C1463z.b<Field$Cardinality> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14629a;
    }

    @Deprecated
    public static Field$Cardinality valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
