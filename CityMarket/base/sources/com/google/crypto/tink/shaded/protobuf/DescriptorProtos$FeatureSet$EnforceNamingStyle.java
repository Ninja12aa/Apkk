package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$EnforceNamingStyle implements C2432z.a {
    ENFORCE_NAMING_STYLE_UNKNOWN(0),
    STYLE2024(1),
    STYLE_LEGACY(2);

    public static final int ENFORCE_NAMING_STYLE_UNKNOWN_VALUE = 0;
    public static final int STYLE2024_VALUE = 1;
    public static final int STYLE_LEGACY_VALUE = 2;
    private static final C2432z.b<DescriptorProtos$FeatureSet$EnforceNamingStyle> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$EnforceNamingStyle>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$EnforceNamingStyle.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$EnforceNamingStyle.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21171a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$EnforceNamingStyle.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$EnforceNamingStyle(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$EnforceNamingStyle forNumber(int i10) {
        if (i10 == 0) {
            return ENFORCE_NAMING_STYLE_UNKNOWN;
        }
        if (i10 == 1) {
            return STYLE2024;
        }
        if (i10 != 2) {
            return null;
        }
        return STYLE_LEGACY;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$EnforceNamingStyle> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21171a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$EnforceNamingStyle valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
