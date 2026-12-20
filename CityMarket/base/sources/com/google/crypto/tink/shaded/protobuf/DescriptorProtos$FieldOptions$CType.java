package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public enum DescriptorProtos$FieldOptions$CType implements C2432z.a {
    STRING(0),
    CORD(1),
    STRING_PIECE(2);

    public static final int CORD_VALUE = 1;
    public static final int STRING_PIECE_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final C2432z.b<DescriptorProtos$FieldOptions$CType> internalValueMap = new C2432z.b<DescriptorProtos$FieldOptions$CType>() { // from class: com.google.crypto.tink.shaded.protobuf.DescriptorProtos$FieldOptions$CType.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.b
        public final C2432z.a a(int i10) {
            return DescriptorProtos$FieldOptions$CType.forNumber(i10);
        }
    };
    private final int value;

    public static final class b implements C2432z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21181a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2432z.c
        public final boolean a(int i10) {
            return DescriptorProtos$FieldOptions$CType.forNumber(i10) != null;
        }
    }

    DescriptorProtos$FieldOptions$CType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$CType forNumber(int i10) {
        if (i10 == 0) {
            return STRING;
        }
        if (i10 == 1) {
            return CORD;
        }
        if (i10 != 2) {
            return null;
        }
        return STRING_PIECE;
    }

    public static C2432z.b<DescriptorProtos$FieldOptions$CType> internalGetValueMap() {
        return internalValueMap;
    }

    public static C2432z.c internalGetVerifier() {
        return b.f21181a;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$CType valueOf(int i10) {
        return forNumber(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.a
    public final int getNumber() {
        return this.value;
    }
}
