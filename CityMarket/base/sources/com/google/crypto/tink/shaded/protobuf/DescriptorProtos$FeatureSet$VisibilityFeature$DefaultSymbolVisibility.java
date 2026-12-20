package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility implements C2432z.a {
    DEFAULT_SYMBOL_VISIBILITY_UNKNOWN(0),
    EXPORT_ALL(1),
    EXPORT_TOP_LEVEL(2),
    LOCAL_ALL(3),
    STRICT(4);

    public static final int DEFAULT_SYMBOL_VISIBILITY_UNKNOWN_VALUE = 0;
    public static final int EXPORT_ALL_VALUE = 1;
    public static final int EXPORT_TOP_LEVEL_VALUE = 2;
    public static final int LOCAL_ALL_VALUE = 3;
    public static final int STRICT_VALUE = 4;
    private static final C2432z.b<DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21178a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility forNumber(int i10) {
        if (i10 == 0) {
            return DEFAULT_SYMBOL_VISIBILITY_UNKNOWN;
        }
        if (i10 == 1) {
            return EXPORT_ALL;
        }
        if (i10 == 2) {
            return EXPORT_TOP_LEVEL;
        }
        if (i10 == 3) {
            return LOCAL_ALL;
        }
        if (i10 != 4) {
            return null;
        }
        return STRICT;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21178a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$VisibilityFeature$DefaultSymbolVisibility valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
