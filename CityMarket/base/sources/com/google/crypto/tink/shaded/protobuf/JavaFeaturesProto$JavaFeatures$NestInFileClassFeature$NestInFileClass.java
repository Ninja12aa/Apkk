package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass implements C2432z.a {
    NEST_IN_FILE_CLASS_UNKNOWN(0),
    NO(1),
    YES(2),
    LEGACY(3);

    public static final int LEGACY_VALUE = 3;
    public static final int NEST_IN_FILE_CLASS_UNKNOWN_VALUE = 0;
    public static final int NO_VALUE = 1;
    public static final int YES_VALUE = 2;
    private static final C2432z.b<JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass> internalValueMap = new C2432z.b<JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass>() { // from class: com.google.crypto.tink.shaded.protobuf.JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21221a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass.forNumber(i10) != null;
        }
    }

    JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass(int i10) {
        this.value = i10;
    }

    public static JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass forNumber(int i10) {
        if (i10 == 0) {
            return NEST_IN_FILE_CLASS_UNKNOWN;
        }
        if (i10 == 1) {
            return NO;
        }
        if (i10 == 2) {
            return YES;
        }
        if (i10 != 3) {
            return null;
        }
        return LEGACY;
    }

    public static C2432z.b<JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21221a;
    }

    @Deprecated
    public static JavaFeaturesProto$JavaFeatures$NestInFileClassFeature$NestInFileClass valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
