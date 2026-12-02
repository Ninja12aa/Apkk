package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public enum zzbp {
    DOUBLE(0, 1, zzcf.DOUBLE),
    FLOAT(1, 1, zzcf.FLOAT),
    INT64(2, 1, zzcf.LONG),
    UINT64(3, 1, zzcf.LONG),
    INT32(4, 1, zzcf.INT),
    FIXED64(5, 1, zzcf.LONG),
    FIXED32(6, 1, zzcf.INT),
    BOOL(7, 1, zzcf.BOOLEAN),
    STRING(8, 1, zzcf.STRING),
    MESSAGE(9, 1, zzcf.MESSAGE),
    BYTES(10, 1, zzcf.BYTE_STRING),
    UINT32(11, 1, zzcf.INT),
    ENUM(12, 1, zzcf.ENUM),
    SFIXED32(13, 1, zzcf.INT),
    SFIXED64(14, 1, zzcf.LONG),
    SINT32(15, 1, zzcf.INT),
    SINT64(16, 1, zzcf.LONG),
    GROUP(17, 1, zzcf.MESSAGE),
    DOUBLE_LIST(18, 2, zzcf.DOUBLE),
    FLOAT_LIST(19, 2, zzcf.FLOAT),
    INT64_LIST(20, 2, zzcf.LONG),
    UINT64_LIST(21, 2, zzcf.LONG),
    INT32_LIST(22, 2, zzcf.INT),
    FIXED64_LIST(23, 2, zzcf.LONG),
    FIXED32_LIST(24, 2, zzcf.INT),
    BOOL_LIST(25, 2, zzcf.BOOLEAN),
    STRING_LIST(26, 2, zzcf.STRING),
    MESSAGE_LIST(27, 2, zzcf.MESSAGE),
    BYTES_LIST(28, 2, zzcf.BYTE_STRING),
    UINT32_LIST(29, 2, zzcf.INT),
    ENUM_LIST(30, 2, zzcf.ENUM),
    SFIXED32_LIST(31, 2, zzcf.INT),
    SFIXED64_LIST(32, 2, zzcf.LONG),
    SINT32_LIST(33, 2, zzcf.INT),
    SINT64_LIST(34, 2, zzcf.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzcf.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzcf.FLOAT),
    INT64_LIST_PACKED(37, 3, zzcf.LONG),
    UINT64_LIST_PACKED(38, 3, zzcf.LONG),
    INT32_LIST_PACKED(39, 3, zzcf.INT),
    FIXED64_LIST_PACKED(40, 3, zzcf.LONG),
    FIXED32_LIST_PACKED(41, 3, zzcf.INT),
    BOOL_LIST_PACKED(42, 3, zzcf.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzcf.INT),
    ENUM_LIST_PACKED(44, 3, zzcf.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzcf.INT),
    SFIXED64_LIST_PACKED(46, 3, zzcf.LONG),
    SINT32_LIST_PACKED(47, 3, zzcf.INT),
    SINT64_LIST_PACKED(48, 3, zzcf.LONG),
    GROUP_LIST(49, 2, zzcf.MESSAGE),
    MAP(50, 4, zzcf.VOID);

    private static final zzbp[] zzZ;
    private final zzcf zzab;
    private final int zzac;
    private final Class<?> zzad;

    static {
        zzbp[] values = values();
        zzZ = new zzbp[values.length];
        for (zzbp zzbpVar : values) {
            zzZ[zzbpVar.zzac] = zzbpVar;
        }
    }

    zzbp(int i, int i2, zzcf zzcfVar) {
        this.zzac = i;
        this.zzab = zzcfVar;
        zzcf zzcfVar2 = zzcf.VOID;
        int i3 = i2 - 1;
        if (i3 == 1) {
            this.zzad = zzcfVar.zza();
        } else if (i3 != 3) {
            this.zzad = null;
        } else {
            this.zzad = zzcfVar.zza();
        }
        if (i2 == 1) {
            zzcfVar.ordinal();
        }
    }

    public final int zza() {
        return this.zzac;
    }
}
