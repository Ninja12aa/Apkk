package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$ExtensionRangeOptions$VerificationState implements C1463z.a {
    DECLARATION(0),
    UNVERIFIED(1);

    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final C1463z.b<DescriptorProtos$ExtensionRangeOptions$VerificationState> internalValueMap = new C1463z.b<DescriptorProtos$ExtensionRangeOptions$VerificationState>() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$ExtensionRangeOptions$VerificationState.a
        @Override // androidx.datastore.preferences.protobuf.C1463z.b
        public final C1463z.a a(int i10) {
            return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C1463z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14613a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1463z.c
        public final boolean a(int i10) {
            return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i10) != null;
        }
    }

    DescriptorProtos$ExtensionRangeOptions$VerificationState(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$ExtensionRangeOptions$VerificationState forNumber(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 != 1) {
            return null;
        }
        return UNVERIFIED;
    }

    public static C1463z.b<DescriptorProtos$ExtensionRangeOptions$VerificationState> internalGetValueMap() {
        return internalValueMap;
    }

    public static C1463z.c internalGetVerifier() {
        return b.f14613a;
    }

    @Deprecated
    public static DescriptorProtos$ExtensionRangeOptions$VerificationState valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.a
    public final int getNumber() {
        return this.value;
    }
}
