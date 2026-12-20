package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FeatureSet$MessageEncoding implements C2432z.a {
    MESSAGE_ENCODING_UNKNOWN(0),
    LENGTH_PREFIXED(1),
    DELIMITED(2);

    public static final int DELIMITED_VALUE = 2;
    public static final int LENGTH_PREFIXED_VALUE = 1;
    public static final int MESSAGE_ENCODING_UNKNOWN_VALUE = 0;
    private static final C2432z.b<DescriptorProtos$FeatureSet$MessageEncoding> internalValueMap = new C2432z.b<DescriptorProtos$FeatureSet$MessageEncoding>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FeatureSet$MessageEncoding.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FeatureSet$MessageEncoding.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21175a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FeatureSet$MessageEncoding.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FeatureSet$MessageEncoding(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FeatureSet$MessageEncoding forNumber(int i10) {
        if (i10 == 0) {
            return MESSAGE_ENCODING_UNKNOWN;
        }
        if (i10 == 1) {
            return LENGTH_PREFIXED;
        }
        if (i10 != 2) {
            return null;
        }
        return DELIMITED;
    }

    public static C2432z.b<DescriptorProtos$FeatureSet$MessageEncoding> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21175a;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$MessageEncoding valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
