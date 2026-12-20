package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FieldOptions$OptionRetention implements C2432z.a {
    RETENTION_UNKNOWN(0),
    RETENTION_RUNTIME(1),
    RETENTION_SOURCE(2);

    public static final int RETENTION_RUNTIME_VALUE = 1;
    public static final int RETENTION_SOURCE_VALUE = 2;
    public static final int RETENTION_UNKNOWN_VALUE = 0;
    private static final C2432z.b<DescriptorProtos$FieldOptions$OptionRetention> internalValueMap = new C2432z.b<DescriptorProtos$FieldOptions$OptionRetention>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FieldOptions$OptionRetention.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21183a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$OptionRetention(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$OptionRetention forNumber(int i10) {
        if (i10 == 0) {
            return RETENTION_UNKNOWN;
        }
        if (i10 == 1) {
            return RETENTION_RUNTIME;
        }
        if (i10 != 2) {
            return null;
        }
        return RETENTION_SOURCE;
    }

    public static C2432z.b<DescriptorProtos$FieldOptions$OptionRetention> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21183a;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$OptionRetention valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
