package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$SymbolVisibility implements C2432z.a {
    VISIBILITY_UNSET(0),
    VISIBILITY_LOCAL(1),
    VISIBILITY_EXPORT(2);

    public static final int VISIBILITY_EXPORT_VALUE = 2;
    public static final int VISIBILITY_LOCAL_VALUE = 1;
    public static final int VISIBILITY_UNSET_VALUE = 0;
    private static final C2432z.b<DescriptorProtos$SymbolVisibility> internalValueMap = new C2432z.b<DescriptorProtos$SymbolVisibility>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$SymbolVisibility.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$SymbolVisibility.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21188a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$SymbolVisibility.forNumber(i10) != null;
        }
    }

    DescriptorProtos$SymbolVisibility(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$SymbolVisibility forNumber(int i10) {
        if (i10 == 0) {
            return VISIBILITY_UNSET;
        }
        if (i10 == 1) {
            return VISIBILITY_LOCAL;
        }
        if (i10 != 2) {
            return null;
        }
        return VISIBILITY_EXPORT;
    }

    public static C2432z.b<DescriptorProtos$SymbolVisibility> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21188a;
    }

    @Deprecated
    public static DescriptorProtos$SymbolVisibility valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
