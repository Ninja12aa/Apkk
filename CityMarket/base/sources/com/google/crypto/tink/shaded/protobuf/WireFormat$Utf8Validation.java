package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
abstract class WireFormat$Utf8Validation {
    public static final WireFormat$Utf8Validation LOOSE = new AnonymousClass1();
    public static final WireFormat$Utf8Validation STRICT = new AnonymousClass2();
    public static final WireFormat$Utf8Validation LAZY = new AnonymousClass3();
    private static final /* synthetic */ WireFormat$Utf8Validation[] $VALUES = $values();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation$1, reason: invalid class name */
    public final enum AnonymousClass1 extends WireFormat$Utf8Validation {
        public /* synthetic */ AnonymousClass1() {
            this("LOOSE", 0);
        }

        private AnonymousClass1(String str, int i10) {
            super(str, i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC2417j abstractC2417j) {
            return abstractC2417j.v();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation$2, reason: invalid class name */
    public final enum AnonymousClass2 extends WireFormat$Utf8Validation {
        public /* synthetic */ AnonymousClass2() {
            this("STRICT", 1);
        }

        private AnonymousClass2(String str, int i10) {
            super(str, i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC2417j abstractC2417j) {
            return abstractC2417j.w();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation$3, reason: invalid class name */
    public final enum AnonymousClass3 extends WireFormat$Utf8Validation {
        public /* synthetic */ AnonymousClass3() {
            this("LAZY", 2);
        }

        private AnonymousClass3(String str, int i10) {
            super(str, i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(AbstractC2417j abstractC2417j) {
            return abstractC2417j.j();
        }
    }

    private static /* synthetic */ WireFormat$Utf8Validation[] $values() {
        return new WireFormat$Utf8Validation[]{LOOSE, STRICT, LAZY};
    }

    private WireFormat$Utf8Validation(String str, int i10) {
        super(str, i10);
    }

    public /* synthetic */ WireFormat$Utf8Validation(String str, int i10, int i11) {
        this(str, i10);
    }

    public static WireFormat$Utf8Validation valueOf(String str) {
        return (WireFormat$Utf8Validation) Enum.valueOf(WireFormat$Utf8Validation.class, str);
    }

    public static WireFormat$Utf8Validation[] values() {
        return (WireFormat$Utf8Validation[]) $VALUES.clone();
    }

    public abstract Object readString(AbstractC2417j abstractC2417j);
}
