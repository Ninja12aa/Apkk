package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$JsonFormat implements C2432z.a {
    JSON_FORMAT_UNKNOWN(0),
    ALLOW(1),
    LEGACY_BEST_EFFORT(2);

    public static final int ALLOW_VALUE = 1;
    public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
    public static final int LEGACY_BEST_EFFORT_VALUE = 2;
    private static final C2432z.b<DescriptorProtos$FeatureSet$JsonFormat> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$JsonFormat>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$JsonFormat.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$JsonFormat.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21174a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$JsonFormat.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$JsonFormat(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$JsonFormat forNumber(int i10) {
        if (i10 == 0) {
            return JSON_FORMAT_UNKNOWN;
        }
        if (i10 == 1) {
            return ALLOW;
        }
        if (i10 != 2) {
            return null;
        }
        return LEGACY_BEST_EFFORT;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$JsonFormat> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21174a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$JsonFormat valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
