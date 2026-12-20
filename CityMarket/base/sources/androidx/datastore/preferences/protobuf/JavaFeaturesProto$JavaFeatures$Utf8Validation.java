package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum JavaFeaturesProto$JavaFeatures$Utf8Validation implements C1463z.a {
    UTF8_VALIDATION_UNKNOWN(0),
    DEFAULT(1),
    VERIFY(2);

    public static final int DEFAULT_VALUE = 1;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final int VERIFY_VALUE = 2;
    private static final C1463z.b<JavaFeaturesProto$JavaFeatures$Utf8Validation> internalValueMap = new C1463z.b<JavaFeaturesProto$JavaFeatures$Utf8Validation>() { // from class: androidx.datastore.preferences.protobuf.JavaFeaturesProto$JavaFeatures$Utf8Validation.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return JavaFeaturesProto$JavaFeatures$Utf8Validation.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14661a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return JavaFeaturesProto$JavaFeatures$Utf8Validation.forNumber(i10) != null;
        }
    }

    JavaFeaturesProto$JavaFeatures$Utf8Validation(int i10) {
        this.value = i10;
    }

    public static JavaFeaturesProto$JavaFeatures$Utf8Validation forNumber(int i10) {
        if (i10 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i10 == 1) {
            return DEFAULT;
        }
        if (i10 != 2) {
            return null;
        }
        return VERIFY;
    }

    public static C1463z.b<JavaFeaturesProto$JavaFeatures$Utf8Validation> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14661a;
    }

    @Deprecated
    public static JavaFeaturesProto$JavaFeatures$Utf8Validation valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
