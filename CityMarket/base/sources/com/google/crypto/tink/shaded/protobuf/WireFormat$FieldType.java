package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class WireFormat$FieldType {
    private static final /* synthetic */ WireFormat$FieldType[] $VALUES;
    public static final WireFormat$FieldType BOOL;
    public static final WireFormat$FieldType BYTES;
    public static final WireFormat$FieldType ENUM;
    public static final WireFormat$FieldType FIXED32;
    public static final WireFormat$FieldType FIXED64;
    public static final WireFormat$FieldType GROUP;
    public static final WireFormat$FieldType INT32;
    public static final WireFormat$FieldType INT64;
    public static final WireFormat$FieldType MESSAGE;
    public static final WireFormat$FieldType SFIXED32;
    public static final WireFormat$FieldType SFIXED64;
    public static final WireFormat$FieldType SINT32;
    public static final WireFormat$FieldType SINT64;
    public static final WireFormat$FieldType STRING;
    public static final WireFormat$FieldType UINT32;
    public static final WireFormat$FieldType UINT64;
    private final WireFormat$JavaType javaType;
    private final int wireType;
    public static final WireFormat$FieldType DOUBLE = new WireFormat$FieldType("DOUBLE", 0, WireFormat$JavaType.DOUBLE, 1);
    public static final WireFormat$FieldType FLOAT = new WireFormat$FieldType("FLOAT", 1, WireFormat$JavaType.FLOAT, 5);

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$1, reason: invalid class name */
    public final enum AnonymousClass1 extends WireFormat$FieldType {
        public /* synthetic */ AnonymousClass1(WireFormat$JavaType wireFormat$JavaType) {
            this("STRING", 8, wireFormat$JavaType, 2);
        }

        private AnonymousClass1(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11) {
            super(str, i10, wireFormat$JavaType, i11, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType
        public boolean isPackable() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$2, reason: invalid class name */
    public final enum AnonymousClass2 extends WireFormat$FieldType {
        public /* synthetic */ AnonymousClass2(WireFormat$JavaType wireFormat$JavaType) {
            this("GROUP", 9, wireFormat$JavaType, 3);
        }

        private AnonymousClass2(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11) {
            super(str, i10, wireFormat$JavaType, i11, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType
        public boolean isPackable() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$3, reason: invalid class name */
    public final enum AnonymousClass3 extends WireFormat$FieldType {
        public /* synthetic */ AnonymousClass3(WireFormat$JavaType wireFormat$JavaType) {
            this("MESSAGE", 10, wireFormat$JavaType, 2);
        }

        private AnonymousClass3(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11) {
            super(str, i10, wireFormat$JavaType, i11, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType
        public boolean isPackable() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$4, reason: invalid class name */
    public final enum AnonymousClass4 extends WireFormat$FieldType {
        public /* synthetic */ AnonymousClass4(WireFormat$JavaType wireFormat$JavaType) {
            this("BYTES", 11, wireFormat$JavaType, 2);
        }

        private AnonymousClass4(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11) {
            super(str, i10, wireFormat$JavaType, i11, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType
        public boolean isPackable() {
            return false;
        }
    }

    private static /* synthetic */ WireFormat$FieldType[] $values() {
        return new WireFormat$FieldType[]{DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, GROUP, MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64};
    }

    static {
        WireFormat$JavaType wireFormat$JavaType = WireFormat$JavaType.LONG;
        INT64 = new WireFormat$FieldType("INT64", 2, wireFormat$JavaType, 0);
        UINT64 = new WireFormat$FieldType("UINT64", 3, wireFormat$JavaType, 0);
        WireFormat$JavaType wireFormat$JavaType2 = WireFormat$JavaType.INT;
        INT32 = new WireFormat$FieldType("INT32", 4, wireFormat$JavaType2, 0);
        FIXED64 = new WireFormat$FieldType("FIXED64", 5, wireFormat$JavaType, 1);
        FIXED32 = new WireFormat$FieldType("FIXED32", 6, wireFormat$JavaType2, 5);
        BOOL = new WireFormat$FieldType("BOOL", 7, WireFormat$JavaType.BOOLEAN, 0);
        STRING = new AnonymousClass1(WireFormat$JavaType.STRING);
        WireFormat$JavaType wireFormat$JavaType3 = WireFormat$JavaType.MESSAGE;
        GROUP = new AnonymousClass2(wireFormat$JavaType3);
        MESSAGE = new AnonymousClass3(wireFormat$JavaType3);
        BYTES = new AnonymousClass4(WireFormat$JavaType.BYTE_STRING);
        UINT32 = new WireFormat$FieldType("UINT32", 12, wireFormat$JavaType2, 0);
        ENUM = new WireFormat$FieldType("ENUM", 13, WireFormat$JavaType.ENUM, 0);
        SFIXED32 = new WireFormat$FieldType("SFIXED32", 14, wireFormat$JavaType2, 5);
        SFIXED64 = new WireFormat$FieldType("SFIXED64", 15, wireFormat$JavaType, 1);
        SINT32 = new WireFormat$FieldType("SINT32", 16, wireFormat$JavaType2, 0);
        SINT64 = new WireFormat$FieldType("SINT64", 17, wireFormat$JavaType, 0);
        $VALUES = $values();
    }

    private WireFormat$FieldType(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11) {
        super(str, i10);
        this.javaType = wireFormat$JavaType;
        this.wireType = i11;
    }

    public /* synthetic */ WireFormat$FieldType(String str, int i10, WireFormat$JavaType wireFormat$JavaType, int i11, int i12) {
        this(str, i10, wireFormat$JavaType, i11);
    }

    public static WireFormat$FieldType valueOf(String str) {
        return (WireFormat$FieldType) Enum.valueOf(WireFormat$FieldType.class, str);
    }

    public static WireFormat$FieldType[] values() {
        return (WireFormat$FieldType[]) $VALUES.clone();
    }

    public WireFormat$JavaType getJavaType() {
        return this.javaType;
    }

    public int getWireType() {
        return this.wireType;
    }

    public boolean isPackable() {
        return true;
    }
}
