package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public enum zznj {
    DOUBLE(0, 1, zzob.DOUBLE),
    FLOAT(1, 1, zzob.FLOAT),
    INT64(2, 1, zzob.LONG),
    UINT64(3, 1, zzob.LONG),
    INT32(4, 1, zzob.INT),
    FIXED64(5, 1, zzob.LONG),
    FIXED32(6, 1, zzob.INT),
    BOOL(7, 1, zzob.BOOLEAN),
    STRING(8, 1, zzob.STRING),
    MESSAGE(9, 1, zzob.MESSAGE),
    BYTES(10, 1, zzob.BYTE_STRING),
    UINT32(11, 1, zzob.INT),
    ENUM(12, 1, zzob.ENUM),
    SFIXED32(13, 1, zzob.INT),
    SFIXED64(14, 1, zzob.LONG),
    SINT32(15, 1, zzob.INT),
    SINT64(16, 1, zzob.LONG),
    GROUP(17, 1, zzob.MESSAGE),
    DOUBLE_LIST(18, 2, zzob.DOUBLE),
    FLOAT_LIST(19, 2, zzob.FLOAT),
    INT64_LIST(20, 2, zzob.LONG),
    UINT64_LIST(21, 2, zzob.LONG),
    INT32_LIST(22, 2, zzob.INT),
    FIXED64_LIST(23, 2, zzob.LONG),
    FIXED32_LIST(24, 2, zzob.INT),
    BOOL_LIST(25, 2, zzob.BOOLEAN),
    STRING_LIST(26, 2, zzob.STRING),
    MESSAGE_LIST(27, 2, zzob.MESSAGE),
    BYTES_LIST(28, 2, zzob.BYTE_STRING),
    UINT32_LIST(29, 2, zzob.INT),
    ENUM_LIST(30, 2, zzob.ENUM),
    SFIXED32_LIST(31, 2, zzob.INT),
    SFIXED64_LIST(32, 2, zzob.LONG),
    SINT32_LIST(33, 2, zzob.INT),
    SINT64_LIST(34, 2, zzob.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzob.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzob.FLOAT),
    INT64_LIST_PACKED(37, 3, zzob.LONG),
    UINT64_LIST_PACKED(38, 3, zzob.LONG),
    INT32_LIST_PACKED(39, 3, zzob.INT),
    FIXED64_LIST_PACKED(40, 3, zzob.LONG),
    FIXED32_LIST_PACKED(41, 3, zzob.INT),
    BOOL_LIST_PACKED(42, 3, zzob.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzob.INT),
    ENUM_LIST_PACKED(44, 3, zzob.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzob.INT),
    SFIXED64_LIST_PACKED(46, 3, zzob.LONG),
    SINT32_LIST_PACKED(47, 3, zzob.INT),
    SINT64_LIST_PACKED(48, 3, zzob.LONG),
    GROUP_LIST(49, 2, zzob.MESSAGE),
    MAP(50, 4, zzob.VOID);

    private static final zznj[] zzZ;
    private final zzob zzab;
    private final int zzac;
    private final Class<?> zzad;

    static {
        zznj[] values = values();
        zzZ = new zznj[values.length];
        for (zznj zznjVar : values) {
            zzZ[zznjVar.zzac] = zznjVar;
        }
    }

    zznj(int i, int i2, zzob zzobVar) {
        this.zzac = i;
        this.zzab = zzobVar;
        zzob zzobVar2 = zzob.VOID;
        int i3 = i2 - 1;
        if (i3 == 1) {
            this.zzad = zzobVar.zza();
        } else if (i3 != 3) {
            this.zzad = null;
        } else {
            this.zzad = zzobVar.zza();
        }
        if (i2 == 1) {
            zzobVar.ordinal();
        }
    }

    public final int zza() {
        return this.zzac;
    }
}
