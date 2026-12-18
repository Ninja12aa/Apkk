package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.crypto.tink.shaded.protobuf.ArrayDecoders;
import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import com.google.crypto.tink.shaded.protobuf.Writer;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MessageSchema implements Schema {
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final UnknownFieldSchema unknownFieldSchema;
    private final boolean useCachedSizeField;

    private static boolean isEnforceUtf8(int i) {
        return (i & 536870912) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    private static boolean isRequired(int i) {
        return (i & 268435456) != 0;
    }

    private static long offset(int i) {
        return i & 1048575;
    }

    private static int type(int i) {
        return (i & 267386880) >>> 20;
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, ProtoSyntax protoSyntax, boolean z, int[] iArr2, int i3, int i4, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.syntax = protoSyntax;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MessageSchema newSchema(Class cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        if (messageInfo instanceof RawMessageInfo) {
            return newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
        }
        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(messageInfo);
        return newSchemaForMessageInfo(null, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static MessageSchema newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        char charAt2;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        char charAt9;
        int i16;
        int i17;
        int i18;
        int i19;
        int objectFieldOffset;
        String str;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field reflectField;
        char charAt10;
        int i26;
        int i27;
        Object obj;
        Field reflectField2;
        Object obj2;
        Field reflectField3;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        int i31;
        char charAt14;
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        char c = 55296;
        if (stringInfo.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (stringInfo.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int charAt15 = stringInfo.charAt(i);
        if (charAt15 >= 55296) {
            int i34 = charAt15 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                charAt14 = stringInfo.charAt(i33);
                if (charAt14 < 55296) {
                    break;
                }
                i34 |= (charAt14 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            charAt15 = i34 | (charAt14 << i35);
            i33 = i31;
        }
        if (charAt15 == 0) {
            i4 = 0;
            charAt = 0;
            i3 = 0;
            i7 = 0;
            i2 = 0;
            i6 = 0;
            iArr = EMPTY_INT_ARRAY;
            i5 = 0;
        } else {
            int i36 = i33 + 1;
            int charAt16 = stringInfo.charAt(i33);
            if (charAt16 >= 55296) {
                int i37 = charAt16 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    charAt9 = stringInfo.charAt(i36);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i37 |= (charAt9 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                charAt16 = i37 | (charAt9 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int charAt17 = stringInfo.charAt(i36);
            if (charAt17 >= 55296) {
                int i40 = charAt17 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    charAt8 = stringInfo.charAt(i39);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i40 |= (charAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                charAt17 = i40 | (charAt8 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int charAt18 = stringInfo.charAt(i39);
            if (charAt18 >= 55296) {
                int i43 = charAt18 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    charAt7 = stringInfo.charAt(i42);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i43 |= (charAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                charAt18 = i43 | (charAt7 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int charAt19 = stringInfo.charAt(i42);
            if (charAt19 >= 55296) {
                int i46 = charAt19 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    charAt6 = stringInfo.charAt(i45);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i46 |= (charAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                charAt19 = i46 | (charAt6 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            charAt = stringInfo.charAt(i45);
            if (charAt >= 55296) {
                int i49 = charAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    charAt5 = stringInfo.charAt(i48);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i49 |= (charAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                charAt = i49 | (charAt5 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int charAt20 = stringInfo.charAt(i48);
            if (charAt20 >= 55296) {
                int i52 = charAt20 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    charAt4 = stringInfo.charAt(i51);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i52 |= (charAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                charAt20 = i52 | (charAt4 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int charAt21 = stringInfo.charAt(i51);
            if (charAt21 >= 55296) {
                int i55 = charAt21 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    charAt3 = stringInfo.charAt(i54);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i55 |= (charAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                charAt21 = i55 | (charAt3 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int charAt22 = stringInfo.charAt(i54);
            if (charAt22 >= 55296) {
                int i58 = charAt22 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    charAt2 = stringInfo.charAt(i57);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i58 |= (charAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                charAt22 = i58 | (charAt2 << i59);
                i57 = i8;
            }
            int[] iArr2 = new int[charAt22 + charAt20 + charAt21];
            i2 = (charAt16 * 2) + charAt17;
            int i60 = charAt20;
            i3 = charAt18;
            i4 = i60;
            i5 = charAt16;
            iArr = iArr2;
            i6 = charAt22;
            i33 = i57;
            i7 = charAt19;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[charAt * 2];
        int i61 = i6 + i4;
        int i62 = i61;
        int i63 = i6;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int charAt23 = stringInfo.charAt(i33);
            if (charAt23 >= c) {
                int i67 = charAt23 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i30 = i68 + 1;
                    charAt13 = stringInfo.charAt(i68);
                    if (charAt13 < c) {
                        break;
                    }
                    i67 |= (charAt13 & 8191) << i69;
                    i69 += 13;
                    i68 = i30;
                }
                charAt23 = i67 | (charAt13 << i69);
                i16 = i30;
            } else {
                i16 = i66;
            }
            int i70 = i16 + 1;
            int charAt24 = stringInfo.charAt(i16);
            if (charAt24 >= c) {
                int i71 = charAt24 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i29 = i72 + 1;
                    charAt12 = stringInfo.charAt(i72);
                    if (charAt12 < c) {
                        break;
                    }
                    i71 |= (charAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i29;
                }
                charAt24 = i71 | (charAt12 << i73);
                i17 = i29;
            } else {
                i17 = i70;
            }
            int i74 = charAt24 & 255;
            int i75 = length;
            if ((charAt24 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            int[] iArr4 = iArr3;
            if (i74 >= 51) {
                int i76 = i17 + 1;
                int charAt25 = stringInfo.charAt(i17);
                char c2 = 55296;
                if (charAt25 >= 55296) {
                    int i77 = charAt25 & 8191;
                    int i78 = 13;
                    while (true) {
                        i28 = i76 + 1;
                        charAt11 = stringInfo.charAt(i76);
                        if (charAt11 < c2) {
                            break;
                        }
                        i77 |= (charAt11 & 8191) << i78;
                        i78 += 13;
                        i76 = i28;
                        c2 = 55296;
                    }
                    charAt25 = i77 | (charAt11 << i78);
                    i76 = i28;
                }
                int i79 = i74 - 51;
                int i80 = i76;
                if (i79 == 9 || i79 == 17) {
                    i27 = i2 + 1;
                    objArr[((i65 / 3) * 2) + 1] = objects[i2];
                } else {
                    if (i79 == 12 && (rawMessageInfo.getSyntax().equals(ProtoSyntax.PROTO2) || (charAt24 & 2048) != 0)) {
                        i27 = i2 + 1;
                        objArr[((i65 / 3) * 2) + 1] = objects[i2];
                    }
                    int i81 = charAt25 * 2;
                    obj = objects[i81];
                    if (!(obj instanceof Field)) {
                        reflectField2 = (Field) obj;
                    } else {
                        reflectField2 = reflectField(cls, (String) obj);
                        objects[i81] = reflectField2;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(reflectField2);
                    int i82 = i81 + 1;
                    obj2 = objects[i82];
                    if (!(obj2 instanceof Field)) {
                        reflectField3 = (Field) obj2;
                    } else {
                        reflectField3 = reflectField(cls, (String) obj2);
                        objects[i82] = reflectField3;
                    }
                    str = stringInfo;
                    i24 = (int) unsafe.objectFieldOffset(reflectField3);
                    i25 = objectFieldOffset2;
                    i23 = 0;
                    i18 = charAt23;
                    i33 = i80;
                }
                i2 = i27;
                int i812 = charAt25 * 2;
                obj = objects[i812];
                if (!(obj instanceof Field)) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(reflectField2);
                int i822 = i812 + 1;
                obj2 = objects[i822];
                if (!(obj2 instanceof Field)) {
                }
                str = stringInfo;
                i24 = (int) unsafe.objectFieldOffset(reflectField3);
                i25 = objectFieldOffset22;
                i23 = 0;
                i18 = charAt23;
                i33 = i80;
            } else {
                int i83 = i2 + 1;
                Field reflectField4 = reflectField(cls, (String) objects[i2]);
                if (i74 == 9 || i74 == 17) {
                    i18 = charAt23;
                    objArr[((i65 / 3) * 2) + 1] = reflectField4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i18 = charAt23;
                        i26 = i2 + 2;
                        objArr[((i65 / 3) * 2) + 1] = objects[i83];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        i18 = charAt23;
                        if (rawMessageInfo.getSyntax() == ProtoSyntax.PROTO2 || (charAt24 & 2048) != 0) {
                            i26 = i2 + 2;
                            objArr[((i65 / 3) * 2) + 1] = objects[i83];
                        }
                    } else if (i74 == 50) {
                        int i84 = i63 + 1;
                        iArr[i63] = i65;
                        int i85 = (i65 / 3) * 2;
                        int i86 = i2 + 2;
                        objArr[i85] = objects[i83];
                        if ((charAt24 & 2048) != 0) {
                            i19 = i2 + 3;
                            objArr[i85 + 1] = objects[i86];
                            i18 = charAt23;
                            i63 = i84;
                        } else {
                            i19 = i86;
                            i63 = i84;
                            i18 = charAt23;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                        if ((charAt24 & 4096) != 0 || i74 > 17) {
                            str = stringInfo;
                            i20 = i19;
                            i21 = 1048575;
                            i22 = i17;
                            i23 = 0;
                        } else {
                            int i87 = i17 + 1;
                            int charAt26 = stringInfo.charAt(i17);
                            if (charAt26 >= 55296) {
                                int i88 = charAt26 & 8191;
                                int i89 = 13;
                                while (true) {
                                    i22 = i87 + 1;
                                    charAt10 = stringInfo.charAt(i87);
                                    if (charAt10 < 55296) {
                                        break;
                                    }
                                    i88 |= (charAt10 & 8191) << i89;
                                    i89 += 13;
                                    i87 = i22;
                                }
                                charAt26 = i88 | (charAt10 << i89);
                            } else {
                                i22 = i87;
                            }
                            int i90 = (i5 * 2) + (charAt26 / 32);
                            Object obj3 = objects[i90];
                            str = stringInfo;
                            if (obj3 instanceof Field) {
                                reflectField = (Field) obj3;
                            } else {
                                reflectField = reflectField(cls, (String) obj3);
                                objects[i90] = reflectField;
                            }
                            i20 = i19;
                            i21 = (int) unsafe.objectFieldOffset(reflectField);
                            i23 = charAt26 % 32;
                        }
                        int i91 = i21;
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i62] = objectFieldOffset;
                            i62++;
                        }
                        i24 = i91;
                        i25 = objectFieldOffset;
                        i2 = i20;
                        i33 = i22;
                    } else {
                        i18 = charAt23;
                    }
                    i19 = i26;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                    if ((charAt24 & 4096) != 0) {
                    }
                    str = stringInfo;
                    i20 = i19;
                    i21 = 1048575;
                    i22 = i17;
                    i23 = 0;
                    int i912 = i21;
                    if (i74 >= 18) {
                        iArr[i62] = objectFieldOffset;
                        i62++;
                    }
                    i24 = i912;
                    i25 = objectFieldOffset;
                    i2 = i20;
                    i33 = i22;
                }
                i19 = i83;
                objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                if ((charAt24 & 4096) != 0) {
                }
                str = stringInfo;
                i20 = i19;
                i21 = 1048575;
                i22 = i17;
                i23 = 0;
                int i9122 = i21;
                if (i74 >= 18) {
                }
                i24 = i9122;
                i25 = objectFieldOffset;
                i2 = i20;
                i33 = i22;
            }
            int i92 = i65 + 1;
            iArr4[i65] = i18;
            int i93 = i65 + 2;
            int i94 = i24;
            iArr4[i92] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i25;
            i65 += 3;
            iArr4[i93] = (i23 << 20) | i94;
            length = i75;
            iArr3 = iArr4;
            stringInfo = str;
            c = 55296;
        }
        return new MessageSchema(iArr3, objArr, i3, i7, rawMessageInfo.getDefaultInstance(), rawMessageInfo.getSyntax(), false, iArr, i6, i61, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static Field reflectField(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    static MessageSchema newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public Object newInstance() {
        return this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public boolean equals(Object obj, Object obj2) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    private boolean equals(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(obj, obj2, i) && Double.doubleToLongBits(UnsafeUtil.getDouble(obj, offset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(obj2, offset));
            case 1:
                return arePresentForEquals(obj, obj2, i) && Float.floatToIntBits(UnsafeUtil.getFloat(obj, offset)) == Float.floatToIntBits(UnsafeUtil.getFloat(obj2, offset));
            case 2:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getLong(obj, offset) == UnsafeUtil.getLong(obj2, offset);
            case 3:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getLong(obj, offset) == UnsafeUtil.getLong(obj2, offset);
            case 4:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 5:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getLong(obj, offset) == UnsafeUtil.getLong(obj2, offset);
            case 6:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 7:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getBoolean(obj, offset) == UnsafeUtil.getBoolean(obj2, offset);
            case 8:
                return arePresentForEquals(obj, obj2, i) && SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 9:
                return arePresentForEquals(obj, obj2, i) && SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 10:
                return arePresentForEquals(obj, obj2, i) && SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 11:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 12:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 13:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 14:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getLong(obj, offset) == UnsafeUtil.getLong(obj2, offset);
            case 15:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getInt(obj, offset) == UnsafeUtil.getInt(obj2, offset);
            case 16:
                return arePresentForEquals(obj, obj2, i) && UnsafeUtil.getLong(obj, offset) == UnsafeUtil.getLong(obj2, offset);
            case 17:
                return arePresentForEquals(obj, obj2, i) && SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(obj, obj2, i) && SchemaUtil.safeEquals(UnsafeUtil.getObject(obj, offset), UnsafeUtil.getObject(obj2, offset));
            default:
                return true;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0019. Please report as an issue. */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int hashCode(Object obj) {
        int i;
        int hashLong;
        int length = this.buffer.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i3);
            int numberAt = numberAt(i3);
            long offset = offset(typeAndOffsetAt);
            int i4 = 37;
            switch (type(typeAndOffsetAt)) {
                case 0:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(obj, offset)));
                    i2 = i + hashLong;
                    break;
                case 1:
                    i = i2 * 53;
                    hashLong = Float.floatToIntBits(UnsafeUtil.getFloat(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 2:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 3:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 4:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 5:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 6:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 7:
                    i = i2 * 53;
                    hashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 8:
                    i = i2 * 53;
                    hashLong = ((String) UnsafeUtil.getObject(obj, offset)).hashCode();
                    i2 = i + hashLong;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(obj, offset);
                    if (object != null) {
                        i4 = object.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 10:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 11:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 12:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 13:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 14:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 15:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 16:
                    i = i2 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(obj, offset);
                    if (object2 != null) {
                        i4 = object2.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 50:
                    i = i2 * 53;
                    hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 51:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(obj, offset)));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Float.floatToIntBits(oneofFloatAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashBoolean(oneofBooleanAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = ((String) UnsafeUtil.getObject(obj, offset)).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = UnsafeUtil.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (hashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode() : hashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(Object obj, Object obj2) {
        checkMutable(obj);
        obj2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(obj, obj2, i);
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    private void mergeSingleField(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        int numberAt = numberAt(i);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putDouble(obj, offset, UnsafeUtil.getDouble(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 1:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putFloat(obj, offset, UnsafeUtil.getFloat(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 2:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putLong(obj, offset, UnsafeUtil.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 3:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putLong(obj, offset, UnsafeUtil.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 4:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 5:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putLong(obj, offset, UnsafeUtil.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 6:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 7:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putBoolean(obj, offset, UnsafeUtil.getBoolean(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 8:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putObject(obj, offset, UnsafeUtil.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 9:
                mergeMessage(obj, obj2, i);
                return;
            case 10:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putObject(obj, offset, UnsafeUtil.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 11:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 12:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 13:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 14:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putLong(obj, offset, UnsafeUtil.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 15:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putInt(obj, offset, UnsafeUtil.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 16:
                if (isFieldPresent(obj2, i)) {
                    UnsafeUtil.putLong(obj, offset, UnsafeUtil.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 17:
                mergeMessage(obj, obj2, i);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(obj, obj2, offset);
                return;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, obj, obj2, offset);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(obj2, numberAt, i)) {
                    UnsafeUtil.putObject(obj, offset, UnsafeUtil.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case 60:
                mergeOneofMessage(obj, obj2, i);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(obj2, numberAt, i)) {
                    UnsafeUtil.putObject(obj, offset, UnsafeUtil.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case 68:
                mergeOneofMessage(obj, obj2, i);
                return;
            default:
                return;
        }
    }

    private void mergeMessage(Object obj, Object obj2, int i) {
        if (isFieldPresent(obj2, i)) {
            long offset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, offset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(obj, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(obj, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, offset, newInstance);
                }
                setFieldPresent(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeOneofMessage(Object obj, Object obj2, int i) {
        int numberAt = numberAt(i);
        if (isOneofPresent(obj2, numberAt, i)) {
            long offset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, offset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(obj, numberAt, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(obj, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, offset, newInstance);
                }
                setOneofPresent(obj, numberAt, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x005b. Please report as an issue. */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int getSerializedSize(Object obj) {
        int i;
        int computeDoubleSize;
        int computeFloatSize;
        int computeInt64Size;
        int computeSizeFixed64ListNoTag;
        int computeTagSize;
        int computeUInt32SizeNoTag;
        MessageSchema messageSchema = this;
        Object obj2 = obj;
        Unsafe unsafe = UNSAFE;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < messageSchema.buffer.length) {
            int typeAndOffsetAt = messageSchema.typeAndOffsetAt(i3);
            int type = type(typeAndOffsetAt);
            int numberAt = messageSchema.numberAt(i3);
            int i7 = messageSchema.buffer[i3 + 2];
            int i8 = i7 & i2;
            if (type <= 17) {
                if (i8 != i6) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj2, i8);
                    i6 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i5;
            long offset = offset(typeAndOffsetAt);
            if (type < FieldType.DOUBLE_LIST_PACKED.id() || type > FieldType.SINT64_LIST_PACKED.id()) {
                i8 = 0;
            }
            switch (type) {
                case 0:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 1:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 2:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeInt64Size(numberAt, unsafe.getLong(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 3:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeUInt64Size(numberAt, unsafe.getLong(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 4:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeInt32Size(numberAt, unsafe.getInt(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 5:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 6:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 7:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 8:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(obj2, offset);
                        if (object instanceof ByteString) {
                            computeInt64Size = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object);
                        } else {
                            computeInt64Size = CodedOutputStream.computeStringSize(numberAt, (String) object);
                        }
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 9:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeDoubleSize = SchemaUtil.computeSizeMessage(numberAt, unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 10:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 11:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeUInt32Size(numberAt, unsafe.getInt(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 12:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeEnumSize(numberAt, unsafe.getInt(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 13:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 14:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeFloatSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i5 = i9 + computeFloatSize;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 15:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeSInt32Size(numberAt, unsafe.getInt(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 16:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeInt64Size = CodedOutputStream.computeSInt64Size(numberAt, unsafe.getLong(obj2, offset));
                        i5 = i9 + computeInt64Size;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 17:
                    if (messageSchema.isFieldPresent(obj2, i3, i6, i4, i)) {
                        computeDoubleSize = CodedOutputStream.computeGroupSize(numberAt, (MessageLite) unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 18:
                    computeDoubleSize = SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 19:
                    computeDoubleSize = SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 20:
                    computeDoubleSize = SchemaUtil.computeSizeInt64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 21:
                    computeDoubleSize = SchemaUtil.computeSizeUInt64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 22:
                    computeDoubleSize = SchemaUtil.computeSizeInt32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 23:
                    computeDoubleSize = SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 24:
                    computeDoubleSize = SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 25:
                    computeDoubleSize = SchemaUtil.computeSizeBoolList(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 26:
                    computeDoubleSize = SchemaUtil.computeSizeStringList(numberAt, (List) unsafe.getObject(obj2, offset));
                    i5 = i9 + computeDoubleSize;
                    break;
                case 27:
                    computeDoubleSize = SchemaUtil.computeSizeMessageList(numberAt, (List) unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                    i5 = i9 + computeDoubleSize;
                    break;
                case 28:
                    computeDoubleSize = SchemaUtil.computeSizeByteStringList(numberAt, (List) unsafe.getObject(obj2, offset));
                    i5 = i9 + computeDoubleSize;
                    break;
                case 29:
                    computeDoubleSize = SchemaUtil.computeSizeUInt32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 30:
                    computeDoubleSize = SchemaUtil.computeSizeEnumList(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 31:
                    computeDoubleSize = SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 32:
                    computeDoubleSize = SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 33:
                    computeDoubleSize = SchemaUtil.computeSizeSInt32List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 34:
                    computeDoubleSize = SchemaUtil.computeSizeSInt64List(numberAt, (List) unsafe.getObject(obj2, offset), false);
                    i5 = i9 + computeDoubleSize;
                    break;
                case 35:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 36:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 37:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 38:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 39:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 40:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 41:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 42:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 43:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 44:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 45:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 46:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 47:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 48:
                    computeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj2, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        i5 = i9 + computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 49:
                    computeDoubleSize = SchemaUtil.computeSizeGroupList(numberAt, (List) unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                    i5 = i9 + computeDoubleSize;
                    break;
                case 50:
                    computeDoubleSize = messageSchema.mapFieldSchema.getSerializedSize(numberAt, unsafe.getObject(obj2, offset), messageSchema.getMapFieldDefaultEntry(i3));
                    i5 = i9 + computeDoubleSize;
                    break;
                case 51:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 52:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 53:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 54:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 55:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 56:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 57:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 58:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 59:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        Object object2 = unsafe.getObject(obj2, offset);
                        if (object2 instanceof ByteString) {
                            computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object2);
                        } else {
                            computeDoubleSize = CodedOutputStream.computeStringSize(numberAt, (String) object2);
                        }
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 60:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = SchemaUtil.computeSizeMessage(numberAt, unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 61:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 62:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 63:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 64:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 65:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 66:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 67:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(obj2, offset));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 68:
                    if (messageSchema.isOneofPresent(obj2, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeGroupSize(numberAt, (MessageLite) unsafe.getObject(obj2, offset), messageSchema.getMessageFieldSchema(i3));
                        i5 = i9 + computeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                default:
                    i5 = i9;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        int unknownFieldsSerializedSize = i5 + messageSchema.getUnknownFieldsSerializedSize(messageSchema.unknownFieldSchema, obj2);
        return messageSchema.hasExtensions ? unknownFieldsSerializedSize + messageSchema.extensionSchema.getExtensions(obj2).getSerializedSize() : unknownFieldsSerializedSize;
    }

    private int getUnknownFieldsSerializedSize(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void writeTo(Object obj, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(obj, writer);
        } else {
            writeFieldsInAscendingOrder(obj, writer);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x008c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void writeFieldsInAscendingOrder(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        int length;
        int i;
        boolean z;
        Map.Entry entry2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        MessageSchema messageSchema = this;
        if (messageSchema.hasExtensions) {
            FieldSet extensions = messageSchema.extensionSchema.getExtensions(obj);
            if (!extensions.isEmpty()) {
                Iterator it2 = extensions.iterator();
                entry = (Map.Entry) it2.next();
                it = it2;
                length = messageSchema.buffer.length;
                Unsafe unsafe = UNSAFE;
                int i5 = 1048575;
                i = 0;
                int i6 = 0;
                while (i < length) {
                    int typeAndOffsetAt = messageSchema.typeAndOffsetAt(i);
                    int numberAt = messageSchema.numberAt(i);
                    int type = type(typeAndOffsetAt);
                    if (type <= 17) {
                        int i7 = messageSchema.buffer[i + 2];
                        z = true;
                        int i8 = i7 & 1048575;
                        if (i8 != i5) {
                            i6 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                            i5 = i8;
                        }
                        int i9 = 1 << (i7 >>> 20);
                        entry2 = entry;
                        i2 = i5;
                        i3 = i6;
                        i4 = i9;
                    } else {
                        z = true;
                        entry2 = entry;
                        i2 = i5;
                        i3 = i6;
                        i4 = 0;
                    }
                    while (entry2 != null && messageSchema.extensionSchema.extensionNumber(entry2) <= numberAt) {
                        messageSchema.extensionSchema.serializeExtension(writer, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    long offset = offset(typeAndOffsetAt);
                    switch (type) {
                        case 0:
                            if (!messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                break;
                            } else {
                                writer.writeDouble(numberAt, doubleAt(obj, offset));
                                break;
                            }
                        case 1:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeFloat(numberAt, floatAt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 2:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeInt64(numberAt, unsafe.getLong(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 3:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeUInt64(numberAt, unsafe.getLong(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 4:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeInt32(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 5:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeFixed64(numberAt, unsafe.getLong(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 6:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeFixed32(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 7:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeBool(numberAt, booleanAt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 8:
                            if (!messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                break;
                            } else {
                                messageSchema.writeString(numberAt, unsafe.getObject(obj, offset), writer);
                                break;
                            }
                        case 9:
                            if (!messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                break;
                            } else {
                                writer.writeMessage(numberAt, unsafe.getObject(obj, offset), messageSchema.getMessageFieldSchema(i));
                                break;
                            }
                        case 10:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeBytes(numberAt, (ByteString) unsafe.getObject(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 11:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeUInt32(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 12:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeEnum(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 13:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeSFixed32(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 14:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeSFixed64(numberAt, unsafe.getLong(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 15:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeSInt32(numberAt, unsafe.getInt(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 16:
                            if (messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                writer.writeSInt64(numberAt, unsafe.getLong(obj, offset));
                            }
                            messageSchema = this;
                            break;
                        case 17:
                            if (!messageSchema.isFieldPresent(obj, i, i2, i3, i4)) {
                                break;
                            } else {
                                writer.writeGroup(numberAt, unsafe.getObject(obj, offset), messageSchema.getMessageFieldSchema(i));
                                break;
                            }
                        case 18:
                            SchemaUtil.writeDoubleList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 19:
                            SchemaUtil.writeFloatList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 20:
                            SchemaUtil.writeInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 21:
                            SchemaUtil.writeUInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 22:
                            SchemaUtil.writeInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 23:
                            SchemaUtil.writeFixed64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 24:
                            SchemaUtil.writeFixed32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 25:
                            SchemaUtil.writeBoolList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 26:
                            SchemaUtil.writeStringList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer);
                            break;
                        case 27:
                            SchemaUtil.writeMessageList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, messageSchema.getMessageFieldSchema(i));
                            break;
                        case 28:
                            SchemaUtil.writeBytesList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer);
                            break;
                        case 29:
                            z2 = false;
                            SchemaUtil.writeUInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 30:
                            z2 = false;
                            SchemaUtil.writeEnumList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 31:
                            z2 = false;
                            SchemaUtil.writeSFixed32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 32:
                            z2 = false;
                            SchemaUtil.writeSFixed64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 33:
                            z2 = false;
                            SchemaUtil.writeSInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 34:
                            z2 = false;
                            SchemaUtil.writeSInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, false);
                            break;
                        case 35:
                            SchemaUtil.writeDoubleList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 36:
                            SchemaUtil.writeFloatList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 37:
                            SchemaUtil.writeInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 38:
                            SchemaUtil.writeUInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 39:
                            SchemaUtil.writeInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 40:
                            SchemaUtil.writeFixed64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 41:
                            SchemaUtil.writeFixed32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 42:
                            SchemaUtil.writeBoolList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 43:
                            SchemaUtil.writeUInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 44:
                            SchemaUtil.writeEnumList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 45:
                            SchemaUtil.writeSFixed32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 46:
                            SchemaUtil.writeSFixed64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 47:
                            SchemaUtil.writeSInt32List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 48:
                            SchemaUtil.writeSInt64List(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, z);
                            break;
                        case 49:
                            SchemaUtil.writeGroupList(messageSchema.numberAt(i), (List) unsafe.getObject(obj, offset), writer, messageSchema.getMessageFieldSchema(i));
                            break;
                        case 50:
                            messageSchema.writeMapHelper(writer, numberAt, unsafe.getObject(obj, offset), i);
                            break;
                        case 51:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeDouble(numberAt, oneofDoubleAt(obj, offset));
                            }
                            break;
                        case 52:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeFloat(numberAt, oneofFloatAt(obj, offset));
                            }
                            break;
                        case 53:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeInt64(numberAt, oneofLongAt(obj, offset));
                            }
                            break;
                        case 54:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeUInt64(numberAt, oneofLongAt(obj, offset));
                            }
                            break;
                        case 55:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeInt32(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 56:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeFixed64(numberAt, oneofLongAt(obj, offset));
                            }
                            break;
                        case 57:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeFixed32(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 58:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeBool(numberAt, oneofBooleanAt(obj, offset));
                            }
                            break;
                        case 59:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                messageSchema.writeString(numberAt, unsafe.getObject(obj, offset), writer);
                            }
                            break;
                        case 60:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeMessage(numberAt, unsafe.getObject(obj, offset), messageSchema.getMessageFieldSchema(i));
                            }
                            break;
                        case 61:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeBytes(numberAt, (ByteString) unsafe.getObject(obj, offset));
                            }
                            break;
                        case 62:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeUInt32(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 63:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeEnum(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 64:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeSFixed32(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 65:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeSFixed64(numberAt, oneofLongAt(obj, offset));
                            }
                            break;
                        case 66:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeSInt32(numberAt, oneofIntAt(obj, offset));
                            }
                            break;
                        case 67:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeSInt64(numberAt, oneofLongAt(obj, offset));
                            }
                            break;
                        case 68:
                            if (messageSchema.isOneofPresent(obj, numberAt, i)) {
                                writer.writeGroup(numberAt, unsafe.getObject(obj, offset), messageSchema.getMessageFieldSchema(i));
                            }
                            break;
                    }
                    i += 3;
                    i6 = i3;
                    i5 = i2;
                    entry = entry2;
                }
                while (entry != null) {
                    messageSchema.extensionSchema.serializeExtension(writer, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                messageSchema.writeUnknownInMessageTo(messageSchema.unknownFieldSchema, obj, writer);
            }
        }
        entry = null;
        it = null;
        length = messageSchema.buffer.length;
        Unsafe unsafe2 = UNSAFE;
        int i52 = 1048575;
        i = 0;
        int i62 = 0;
        while (i < length) {
        }
        while (entry != null) {
        }
        messageSchema.writeUnknownInMessageTo(messageSchema.unknownFieldSchema, obj, writer);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void writeFieldsInDescendingOrder(Object obj, Writer writer) {
        Iterator it;
        Map.Entry entry;
        int length;
        writeUnknownInMessageTo(this.unknownFieldSchema, obj, writer);
        if (this.hasExtensions) {
            FieldSet extensions = this.extensionSchema.getExtensions(obj);
            if (!extensions.isEmpty()) {
                it = extensions.descendingIterator();
                entry = (Map.Entry) it.next();
                for (length = this.buffer.length - 3; length >= 0; length -= 3) {
                    int typeAndOffsetAt = typeAndOffsetAt(length);
                    int numberAt = numberAt(length);
                    while (entry != null && this.extensionSchema.extensionNumber(entry) > numberAt) {
                        this.extensionSchema.serializeExtension(writer, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    switch (type(typeAndOffsetAt)) {
                        case 0:
                            if (isFieldPresent(obj, length)) {
                                writer.writeDouble(numberAt, doubleAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (isFieldPresent(obj, length)) {
                                writer.writeFloat(numberAt, floatAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (isFieldPresent(obj, length)) {
                                writer.writeInt64(numberAt, longAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (isFieldPresent(obj, length)) {
                                writer.writeUInt64(numberAt, longAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (isFieldPresent(obj, length)) {
                                writer.writeInt32(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (isFieldPresent(obj, length)) {
                                writer.writeFixed64(numberAt, longAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (isFieldPresent(obj, length)) {
                                writer.writeFixed32(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (isFieldPresent(obj, length)) {
                                writer.writeBool(numberAt, booleanAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (isFieldPresent(obj, length)) {
                                writeString(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if (isFieldPresent(obj, length)) {
                                writer.writeMessage(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), getMessageFieldSchema(length));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if (isFieldPresent(obj, length)) {
                                writer.writeBytes(numberAt, (ByteString) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if (isFieldPresent(obj, length)) {
                                writer.writeUInt32(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (isFieldPresent(obj, length)) {
                                writer.writeEnum(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (isFieldPresent(obj, length)) {
                                writer.writeSFixed32(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (isFieldPresent(obj, length)) {
                                writer.writeSFixed64(numberAt, longAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (isFieldPresent(obj, length)) {
                                writer.writeSInt32(numberAt, intAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (isFieldPresent(obj, length)) {
                                writer.writeSInt64(numberAt, longAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (isFieldPresent(obj, length)) {
                                writer.writeGroup(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), getMessageFieldSchema(length));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 19:
                            SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 20:
                            SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 21:
                            SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 22:
                            SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 23:
                            SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 24:
                            SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 25:
                            SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 26:
                            SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer);
                            break;
                        case 27:
                            SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, getMessageFieldSchema(length));
                            break;
                        case 28:
                            SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer);
                            break;
                        case 29:
                            SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 30:
                            SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 31:
                            SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 32:
                            SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 33:
                            SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 34:
                            SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, false);
                            break;
                        case 35:
                            SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 36:
                            SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 37:
                            SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 38:
                            SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 39:
                            SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 40:
                            SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 41:
                            SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 42:
                            SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 43:
                            SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 44:
                            SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 45:
                            SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 46:
                            SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 47:
                            SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 48:
                            SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, true);
                            break;
                        case 49:
                            SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer, getMessageFieldSchema(length));
                            break;
                        case 50:
                            writeMapHelper(writer, numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), length);
                            break;
                        case 51:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeDouble(numberAt, oneofDoubleAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeFloat(numberAt, oneofFloatAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeInt64(numberAt, oneofLongAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeUInt64(numberAt, oneofLongAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeInt32(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeFixed64(numberAt, oneofLongAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeFixed32(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeBool(numberAt, oneofBooleanAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writeString(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), writer);
                                break;
                            } else {
                                break;
                            }
                        case 60:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeMessage(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), getMessageFieldSchema(length));
                                break;
                            } else {
                                break;
                            }
                        case 61:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeBytes(numberAt, (ByteString) UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 62:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeUInt32(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeEnum(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeSFixed32(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeSFixed64(numberAt, oneofLongAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeSInt32(numberAt, oneofIntAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeSInt64(numberAt, oneofLongAt(obj, offset(typeAndOffsetAt)));
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (isOneofPresent(obj, numberAt, length)) {
                                writer.writeGroup(numberAt, UnsafeUtil.getObject(obj, offset(typeAndOffsetAt)), getMessageFieldSchema(length));
                                break;
                            } else {
                                break;
                            }
                    }
                }
                while (entry != null) {
                    this.extensionSchema.serializeExtension(writer, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
            }
        }
        it = null;
        entry = null;
        while (length >= 0) {
        }
        while (entry != null) {
        }
    }

    private void writeMapHelper(Writer writer, int i, Object obj, int i2) {
        if (obj != null) {
            this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2));
            writer.writeMap(i, null, this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeUnknownInMessageTo(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(obj), writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.getClass();
        checkMutable(obj);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, reader, extensionRegistryLite);
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x00a2, code lost:
    
        r0 = r9.checkInitializedCount;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x00a7, code lost:
    
        if (r0 >= r9.repeatedFieldOffsetStart) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x00a9, code lost:
    
        r1 = r9;
        r4 = r1.filterMapUnknownEnumValues(r2, r9.intArray[r0], r4, r17, r19);
        r6 = r17;
        r0 = r0 + 1;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x00bd, code lost:
    
        if (r4 == null) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x00bf, code lost:
    
        r6.setBuilderToMessage(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:?, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x00e5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0700 A[Catch: all -> 0x0724, TRY_LEAVE, TryCatch #2 {all -> 0x0724, blocks: (B:39:0x06fa, B:41:0x0700), top: B:38:0x06fa }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0764 A[LOOP:4: B:70:0x0760->B:72:0x0764, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0778  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void mergeFromHelper(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        UnknownFieldSchema unknownFieldSchema2;
        Object obj2;
        int i;
        Object obj3;
        ExtensionSchema extensionSchema2;
        Object findExtensionByNumber;
        Object obj4;
        ExtensionRegistryLite extensionRegistryLite2;
        UnknownFieldSchema unknownFieldSchema3;
        Object obj5;
        MessageSchema messageSchema;
        Reader reader2;
        Object obj6;
        Object obj7;
        List mutableListAt;
        Object obj8;
        Object obj9;
        MessageSchema messageSchema2 = this;
        ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite;
        Object obj10 = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int positionForFieldNumber = messageSchema2.positionForFieldNumber(fieldNumber);
                if (positionForFieldNumber >= 0) {
                    unknownFieldSchema2 = unknownFieldSchema;
                    Object obj11 = obj;
                    ExtensionRegistryLite extensionRegistryLite4 = extensionRegistryLite3;
                    obj4 = obj10;
                    Reader reader3 = reader;
                    try {
                        int typeAndOffsetAt = messageSchema2.typeAndOffsetAt(positionForFieldNumber);
                        try {
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            obj2 = obj11;
                            unknownFieldSchema3 = unknownFieldSchema2;
                        } catch (Throwable th) {
                            th = th;
                            obj2 = obj11;
                        }
                        switch (type(typeAndOffsetAt)) {
                            case 0:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putDouble(obj11, offset(typeAndOffsetAt), reader3.readDouble());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 1:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putFloat(obj11, offset(typeAndOffsetAt), reader3.readFloat());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 2:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putLong(obj11, offset(typeAndOffsetAt), reader3.readInt64());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 3:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putLong(obj11, offset(typeAndOffsetAt), reader3.readUInt64());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 4:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), reader3.readInt32());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 5:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putLong(obj11, offset(typeAndOffsetAt), reader3.readFixed64());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 6:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), reader3.readFixed32());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 7:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putBoolean(obj11, offset(typeAndOffsetAt), reader3.readBool());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 8:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                messageSchema2.readString(obj11, typeAndOffsetAt, reader3);
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 9:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                MessageLite messageLite = (MessageLite) messageSchema2.mutableMessageFieldForMerge(obj11, positionForFieldNumber);
                                reader3.mergeMessageField(messageLite, messageSchema2.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite4);
                                messageSchema2.storeMessageField(obj11, positionForFieldNumber, messageLite);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 10:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putObject(obj11, offset(typeAndOffsetAt), reader3.readBytes());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 11:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), reader3.readUInt32());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 12:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                int readEnum = reader3.readEnum();
                                messageSchema2.getEnumFieldVerifier(positionForFieldNumber);
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), readEnum);
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 13:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), reader3.readSFixed32());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 14:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putLong(obj11, offset(typeAndOffsetAt), reader3.readSFixed64());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 15:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putInt(obj11, offset(typeAndOffsetAt), reader3.readSInt32());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 16:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                UnsafeUtil.putLong(obj11, offset(typeAndOffsetAt), reader3.readSInt64());
                                messageSchema2.setFieldPresent(obj11, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 17:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                MessageLite messageLite2 = (MessageLite) messageSchema2.mutableMessageFieldForMerge(obj11, positionForFieldNumber);
                                reader3.mergeGroupField(messageLite2, messageSchema2.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite4);
                                messageSchema2.storeMessageField(obj11, positionForFieldNumber, messageLite2);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 18:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readDoubleList(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 19:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readFloatList(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 20:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readInt64List(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 21:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readUInt64List(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 22:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readInt32List(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 23:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readFixed64List(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 24:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readFixed32List(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 25:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader3.readBoolList(messageSchema2.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 26:
                                obj2 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    messageSchema2.readStringList(obj2, typeAndOffsetAt, reader3);
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                    obj10 = obj4;
                                    try {
                                        if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                        }
                                        unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 27:
                                MessageSchema messageSchema3 = messageSchema2;
                                obj2 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    messageSchema2 = messageSchema3;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    messageSchema2 = messageSchema3;
                                    reader3 = reader3;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    obj10 = obj4;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                }
                                try {
                                    try {
                                        messageSchema2.readMessageList(obj2, typeAndOffsetAt, reader3, messageSchema3.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite);
                                        extensionRegistryLite4 = extensionRegistryLite;
                                        obj10 = obj4;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        extensionRegistryLite4 = extensionRegistryLite;
                                        obj10 = obj4;
                                        if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                        }
                                        unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                    }
                                    extensionRegistryLite3 = extensionRegistryLite4;
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                            case 28:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader2.readBytesList(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 29:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj2 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    try {
                                        reader2.readUInt32List(messageSchema.listFieldSchema.mutableListAt(obj2, offset(typeAndOffsetAt)));
                                        messageSchema2 = messageSchema;
                                        extensionRegistryLite4 = extensionRegistryLite;
                                        obj10 = obj4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        messageSchema2 = messageSchema;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        obj10 = obj4;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                    messageSchema2 = messageSchema;
                                    obj10 = obj4;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 30:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj2 = obj11;
                                try {
                                    List mutableListAt2 = messageSchema.listFieldSchema.mutableListAt(obj2, offset(typeAndOffsetAt));
                                    reader2.readEnumList(mutableListAt2);
                                    messageSchema.getEnumFieldVerifier(positionForFieldNumber);
                                    obj6 = obj2;
                                    obj10 = obj4;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    try {
                                        obj10 = SchemaUtil.filterUnknownEnumList(obj6, fieldNumber, mutableListAt2, (Internal.EnumVerifier) null, obj10, unknownFieldSchema2);
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                        messageSchema2 = messageSchema;
                                        extensionRegistryLite4 = extensionRegistryLite;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                        obj2 = obj6;
                                        messageSchema2 = messageSchema;
                                        reader3 = reader2;
                                        extensionRegistryLite4 = extensionRegistryLite;
                                        if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                        }
                                        unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = obj6;
                                        messageSchema2 = messageSchema;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj4 = obj4;
                                    messageSchema2 = messageSchema;
                                    obj10 = obj4;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th6) {
                                    th = th6;
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj4 = obj4;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 31:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readSFixed32List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 32:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readSFixed64List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 33:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readSInt32List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 34:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readSInt64List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 35:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readDoubleList(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 36:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readFloatList(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 37:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readInt64List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 38:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readUInt64List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 39:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readInt32List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 40:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readFixed64List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 41:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readFixed32List(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 42:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj7 = obj4;
                                reader2.readBoolList(messageSchema.listFieldSchema.mutableListAt(obj11, offset(typeAndOffsetAt)));
                                unknownFieldSchema3 = unknownFieldSchema;
                                obj4 = obj7;
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 43:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj2 = obj11;
                                obj7 = obj4;
                                try {
                                    reader2.readUInt32List(messageSchema.listFieldSchema.mutableListAt(obj2, offset(typeAndOffsetAt)));
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj4 = obj7;
                                    messageSchema2 = messageSchema;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj10 = obj7;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th7) {
                                    th = th7;
                                    obj10 = obj7;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 44:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj6 = obj11;
                                try {
                                    mutableListAt = messageSchema.listFieldSchema.mutableListAt(obj6, offset(typeAndOffsetAt));
                                    reader2.readEnumList(mutableListAt);
                                    messageSchema.getEnumFieldVerifier(positionForFieldNumber);
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                    obj7 = obj4;
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj2 = obj6;
                                    obj10 = obj7;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj2 = obj6;
                                    obj7 = obj4;
                                    obj10 = obj7;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    obj10 = SchemaUtil.filterUnknownEnumList(obj6, fieldNumber, mutableListAt, (Internal.EnumVerifier) null, obj10, unknownFieldSchema2);
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    messageSchema2 = messageSchema;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                    unknownFieldSchema3 = unknownFieldSchema;
                                    obj2 = obj6;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th9) {
                                    th = th9;
                                    obj2 = obj6;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 45:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj8 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader2.readSFixed32List(messageSchema.listFieldSchema.mutableListAt(obj8, offset(typeAndOffsetAt)));
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 46:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj8 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader2.readSFixed64List(messageSchema.listFieldSchema.mutableListAt(obj8, offset(typeAndOffsetAt)));
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 47:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj8 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                reader2.readSInt32List(messageSchema.listFieldSchema.mutableListAt(obj8, offset(typeAndOffsetAt)));
                                messageSchema2 = messageSchema;
                                extensionRegistryLite4 = extensionRegistryLite;
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 48:
                                messageSchema = messageSchema2;
                                reader2 = reader3;
                                obj8 = obj11;
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    reader2.readSInt64List(messageSchema.listFieldSchema.mutableListAt(obj8, offset(typeAndOffsetAt)));
                                    messageSchema2 = messageSchema;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                    obj2 = obj8;
                                    messageSchema2 = messageSchema;
                                    obj10 = obj4;
                                    reader3 = reader2;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th10) {
                                    th = th10;
                                    obj2 = obj8;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 49:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    obj2 = obj;
                                } catch (Throwable th11) {
                                    th = th11;
                                    messageSchema = messageSchema2;
                                    obj8 = obj;
                                    obj2 = obj8;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    messageSchema2.readGroupList(obj2, offset(typeAndOffsetAt), reader, messageSchema2.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite);
                                    messageSchema = messageSchema2;
                                    obj8 = obj2;
                                    reader2 = reader;
                                    messageSchema2 = messageSchema;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    reader3 = reader;
                                    obj10 = obj4;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th12) {
                                    th = th12;
                                    messageSchema = messageSchema2;
                                    messageSchema2 = messageSchema;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 50:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                try {
                                    try {
                                        messageSchema2.mergeMap(obj11, positionForFieldNumber, messageSchema2.getMapFieldDefaultEntry(positionForFieldNumber), extensionRegistryLite4, reader);
                                        extensionRegistryLite4 = extensionRegistryLite;
                                        obj10 = obj4;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        obj10 = obj4;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                            obj3 = messageSchema2.filterMapUnknownEnumValues(obj2, messageSchema2.intArray[i], obj3, unknownFieldSchema, obj);
                                            unknownFieldSchema2 = unknownFieldSchema;
                                            i++;
                                            messageSchema2 = this;
                                        }
                                        if (obj3 != null) {
                                            unknownFieldSchema2.setBuilderToMessage(obj2, obj3);
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                                    obj2 = obj;
                                    reader3 = reader;
                                    extensionRegistryLite4 = extensionRegistryLite;
                                    obj10 = obj4;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                        if (!reader3.skipField()) {
                                            int i2 = messageSchema2.checkInitializedCount;
                                            obj5 = obj10;
                                            while (i2 < messageSchema2.repeatedFieldOffsetStart) {
                                                UnknownFieldSchema unknownFieldSchema4 = unknownFieldSchema3;
                                                obj5 = messageSchema2.filterMapUnknownEnumValues(obj2, messageSchema2.intArray[i2], obj5, unknownFieldSchema4, obj);
                                                i2++;
                                                unknownFieldSchema3 = unknownFieldSchema4;
                                            }
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            if (obj5 == null) {
                                                return;
                                            }
                                        }
                                        extensionRegistryLite3 = extensionRegistryLite4;
                                    } else {
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        if (obj10 == null) {
                                            try {
                                                obj10 = unknownFieldSchema2.getBuilderFromMessage(obj2);
                                            } catch (Throwable th14) {
                                                th = th14;
                                                i = messageSchema2.checkInitializedCount;
                                                obj3 = obj10;
                                                while (i < messageSchema2.repeatedFieldOffsetStart) {
                                                }
                                                if (obj3 != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        if (!unknownFieldSchema2.mergeOneFieldFrom(obj10, reader3, 0)) {
                                            obj5 = obj10;
                                            for (int i3 = messageSchema2.checkInitializedCount; i3 < messageSchema2.repeatedFieldOffsetStart; i3++) {
                                                obj5 = messageSchema2.filterMapUnknownEnumValues(obj2, messageSchema2.intArray[i3], obj5, unknownFieldSchema, obj);
                                                unknownFieldSchema2 = unknownFieldSchema;
                                            }
                                            if (obj5 == null) {
                                                return;
                                            }
                                        }
                                        extensionRegistryLite3 = extensionRegistryLite4;
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                            case 51:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Double.valueOf(reader3.readDouble()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 52:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Float.valueOf(reader3.readFloat()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 53:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Long.valueOf(reader3.readInt64()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 54:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Long.valueOf(reader3.readUInt64()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 55:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(reader3.readInt32()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 56:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Long.valueOf(reader3.readFixed64()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 57:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(reader3.readFixed32()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 58:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Boolean.valueOf(reader3.readBool()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 59:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                messageSchema2.readString(obj9, typeAndOffsetAt, reader3);
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 60:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                MessageLite messageLite3 = (MessageLite) messageSchema2.mutableOneofMessageFieldForMerge(obj9, fieldNumber, positionForFieldNumber);
                                reader3.mergeMessageField(messageLite3, messageSchema2.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite4);
                                messageSchema2.storeOneofMessageField(obj9, fieldNumber, positionForFieldNumber, messageLite3);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 61:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), reader3.readBytes());
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 62:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(reader3.readUInt32()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 63:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                int readEnum2 = reader3.readEnum();
                                messageSchema2.getEnumFieldVerifier(positionForFieldNumber);
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(readEnum2));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 64:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(reader3.readSFixed32()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 65:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Long.valueOf(reader3.readSFixed64()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 66:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Integer.valueOf(reader3.readSInt32()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 67:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                UnsafeUtil.putObject(obj9, offset(typeAndOffsetAt), Long.valueOf(reader3.readSInt64()));
                                messageSchema2.setOneofPresent(obj9, fieldNumber, positionForFieldNumber);
                                obj10 = obj4;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            case 68:
                                unknownFieldSchema3 = unknownFieldSchema2;
                                obj9 = obj11;
                                try {
                                    MessageLite messageLite4 = (MessageLite) messageSchema2.mutableOneofMessageFieldForMerge(obj9, fieldNumber, positionForFieldNumber);
                                    reader3.mergeGroupField(messageLite4, messageSchema2.getMessageFieldSchema(positionForFieldNumber), extensionRegistryLite4);
                                    messageSchema2.storeOneofMessageField(obj9, fieldNumber, positionForFieldNumber, messageLite4);
                                    obj10 = obj4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused14) {
                                    obj2 = obj9;
                                    obj10 = obj4;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj9;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                            default:
                                if (obj4 == null) {
                                    try {
                                        obj10 = unknownFieldSchema2.getBuilderFromMessage(obj11);
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused15) {
                                        obj2 = obj11;
                                        obj10 = obj4;
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                        if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                        }
                                        unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                    }
                                } else {
                                    obj10 = obj4;
                                }
                                try {
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused16) {
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj2 = obj11;
                                    if (unknownFieldSchema3.shouldDiscardUnknownFields(reader3)) {
                                    }
                                    unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
                                } catch (Throwable th16) {
                                    th = th16;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj2 = obj11;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                if (!unknownFieldSchema2.mergeOneFieldFrom(obj10, reader3, 0)) {
                                    int i4 = messageSchema2.checkInitializedCount;
                                    Object obj12 = obj10;
                                    while (i4 < messageSchema2.repeatedFieldOffsetStart) {
                                        Object obj13 = obj11;
                                        obj12 = messageSchema2.filterMapUnknownEnumValues(obj13, messageSchema2.intArray[i4], obj12, unknownFieldSchema, obj);
                                        i4++;
                                        obj11 = obj13;
                                        unknownFieldSchema2 = unknownFieldSchema;
                                    }
                                    Object obj14 = obj11;
                                    UnknownFieldSchema unknownFieldSchema5 = unknownFieldSchema2;
                                    if (obj12 != null) {
                                        unknownFieldSchema5.setBuilderToMessage(obj14, obj12);
                                        return;
                                    }
                                    return;
                                }
                                unknownFieldSchema3 = unknownFieldSchema2;
                                extensionRegistryLite3 = extensionRegistryLite4;
                                break;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        obj2 = obj11;
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        int i5 = messageSchema2.checkInitializedCount;
                        Object obj15 = obj10;
                        while (i5 < messageSchema2.repeatedFieldOffsetStart) {
                            obj15 = messageSchema2.filterMapUnknownEnumValues(obj, messageSchema2.intArray[i5], obj15, unknownFieldSchema, obj);
                            i5++;
                            messageSchema2 = messageSchema2;
                        }
                        if (obj15 != null) {
                            unknownFieldSchema.setBuilderToMessage(obj, obj15);
                            return;
                        }
                        return;
                    }
                    unknownFieldSchema2 = unknownFieldSchema;
                    MessageSchema messageSchema4 = messageSchema2;
                    try {
                        if (messageSchema4.hasExtensions) {
                            extensionSchema2 = extensionSchema;
                            findExtensionByNumber = extensionSchema2.findExtensionByNumber(extensionRegistryLite3, messageSchema4.defaultInstance, fieldNumber);
                        } else {
                            extensionSchema2 = extensionSchema;
                            findExtensionByNumber = null;
                        }
                        if (findExtensionByNumber != null) {
                            Object obj16 = obj10;
                            try {
                                try {
                                    obj10 = extensionSchema2.parseExtension(obj, reader, findExtensionByNumber, extensionRegistryLite3, extensionSchema.getMutableExtensions(obj), obj16, unknownFieldSchema);
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                } catch (Throwable th18) {
                                    th = th18;
                                    obj2 = obj;
                                    obj4 = obj16;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    messageSchema2 = messageSchema4;
                                    obj10 = obj4;
                                    i = messageSchema2.checkInitializedCount;
                                    obj3 = obj10;
                                    while (i < messageSchema2.repeatedFieldOffsetStart) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                obj2 = obj;
                                obj4 = obj16;
                                unknownFieldSchema2 = unknownFieldSchema;
                            }
                        } else {
                            obj2 = obj;
                            extensionRegistryLite2 = extensionRegistryLite3;
                            obj4 = obj10;
                            try {
                                if (unknownFieldSchema2.shouldDiscardUnknownFields(reader)) {
                                    try {
                                        if (reader.skipField()) {
                                            extensionRegistryLite3 = extensionRegistryLite2;
                                            messageSchema2 = messageSchema4;
                                            obj10 = obj4;
                                        } else {
                                            obj10 = obj4;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        messageSchema2 = messageSchema4;
                                        obj10 = obj4;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    obj10 = obj4 == null ? unknownFieldSchema2.getBuilderFromMessage(obj2) : obj4;
                                    try {
                                        if (!unknownFieldSchema2.mergeOneFieldFrom(obj10, reader, 0)) {
                                        }
                                    } catch (Throwable th21) {
                                        th = th21;
                                        messageSchema2 = messageSchema4;
                                        i = messageSchema2.checkInitializedCount;
                                        obj3 = obj10;
                                        while (i < messageSchema2.repeatedFieldOffsetStart) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                messageSchema2 = messageSchema4;
                                obj10 = obj4;
                                i = messageSchema2.checkInitializedCount;
                                obj3 = obj10;
                                while (i < messageSchema2.repeatedFieldOffsetStart) {
                                }
                                if (obj3 != null) {
                                }
                                throw th;
                            }
                        }
                        extensionRegistryLite3 = extensionRegistryLite2;
                        messageSchema2 = messageSchema4;
                    } catch (Throwable th23) {
                        th = th23;
                        messageSchema2 = messageSchema4;
                        obj2 = obj;
                    }
                }
            } catch (Throwable th24) {
                th = th24;
                unknownFieldSchema2 = unknownFieldSchema;
                obj2 = obj;
            }
        }
        unknownFieldSchema2.setBuilderToMessage(obj2, obj5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite newInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = newInstance;
        return newInstance;
    }

    private int decodeMapEntry(byte[] bArr, int i, int i2, MapEntryLite.Metadata metadata, Map map, ArrayDecoders.Registers registers) {
        int decodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i, registers);
        int i3 = registers.int1;
        if (i3 < 0 || i3 > i2 - decodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int parseRepeatedField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, ArrayDecoders.Registers registers) {
        int decodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufList = (Internal.ProtobufList) unsafe.getObject(obj, j2);
        if (!protobufList.isModifiable()) {
            int size = protobufList.size();
            protobufList = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, protobufList);
        }
        Internal.ProtobufList protobufList2 = protobufList;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedDoubleList(bArr, i, protobufList2, registers);
                }
                if (i5 == 1) {
                    return ArrayDecoders.decodeDoubleList(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedFloatList(bArr, i, protobufList2, registers);
                }
                if (i5 == 5) {
                    return ArrayDecoders.decodeFloatList(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedVarint64List(bArr, i, protobufList2, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.decodeVarint64List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedVarint32List(bArr, i, protobufList2, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.decodeVarint32List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedFixed64List(bArr, i, protobufList2, registers);
                }
                if (i5 == 1) {
                    return ArrayDecoders.decodeFixed64List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedFixed32List(bArr, i, protobufList2, registers);
                }
                if (i5 == 5) {
                    return ArrayDecoders.decodeFixed32List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedBoolList(bArr, i, protobufList2, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.decodeBoolList(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        return ArrayDecoders.decodeStringList(i3, bArr, i, i2, protobufList2, registers);
                    }
                    return ArrayDecoders.decodeStringListRequireUtf8(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return ArrayDecoders.decodeMessageList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return ArrayDecoders.decodeBytesList(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        decodeVarint32List = ArrayDecoders.decodeVarint32List(i3, bArr, i, i2, protobufList2, registers);
                    }
                    return i;
                }
                decodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i, protobufList2, registers);
                getEnumFieldVerifier(i6);
                SchemaUtil.filterUnknownEnumList(obj, i4, protobufList2, (Internal.EnumVerifier) null, (Object) null, this.unknownFieldSchema);
                return decodeVarint32List;
            case 33:
            case 47:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedSInt32List(bArr, i, protobufList2, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.decodeSInt32List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return ArrayDecoders.decodePackedSInt64List(bArr, i, protobufList2, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.decodeSInt64List(i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return ArrayDecoders.decodeGroupList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufList2, registers);
                }
                return i;
            default:
                return i;
        }
    }

    private int parseMapField(Object obj, byte[] bArr, int i, int i2, int i3, long j, ArrayDecoders.Registers registers) {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            unsafe.putObject(obj, j, newMapField);
            object = newMapField;
        }
        this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry);
        return decodeMapEntry(bArr, i, i2, null, this.mapFieldSchema.forMutableMapData(object), registers);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001c. Please report as an issue. */
    private int parseOneofField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ArrayDecoders.Registers registers) {
        int i9;
        Unsafe unsafe = UNSAFE;
        long j2 = this.buffer[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i)));
                int i10 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i)));
                int i11 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int decodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i, registers);
                unsafe.putObject(obj, j, Long.valueOf(registers.long1));
                unsafe.putInt(obj, j2, i4);
                return decodeVarint64;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int decodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i, registers);
                unsafe.putObject(obj, j, Integer.valueOf(registers.int1));
                unsafe.putInt(obj, j2, i4);
                return decodeVarint32;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i)));
                int i12 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i)));
                int i13 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int decodeVarint642 = ArrayDecoders.decodeVarint64(bArr, i, registers);
                unsafe.putObject(obj, j, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(obj, j2, i4);
                return decodeVarint642;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int decodeVarint322 = ArrayDecoders.decodeVarint32(bArr, i, registers);
                int i14 = registers.int1;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !Utf8.isValidUtf8(bArr, decodeVarint322, decodeVarint322 + i14)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j, new String(bArr, decodeVarint322, i14, Internal.UTF_8));
                    decodeVarint322 += i14;
                }
                unsafe.putInt(obj, j2, i4);
                return decodeVarint322;
            case 60:
                i9 = i;
                if (i5 == 2) {
                    Object mutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(obj, i4, i8);
                    int mergeMessageField = ArrayDecoders.mergeMessageField(mutableOneofMessageFieldForMerge, getMessageFieldSchema(i8), bArr, i9, i2, registers);
                    storeOneofMessageField(obj, i4, i8, mutableOneofMessageFieldForMerge);
                    return mergeMessageField;
                }
                return i9;
            case 61:
                i9 = i;
                if (i5 == 2) {
                    int decodeBytes = ArrayDecoders.decodeBytes(bArr, i9, registers);
                    unsafe.putObject(obj, j, registers.object1);
                    unsafe.putInt(obj, j2, i4);
                    return decodeBytes;
                }
                return i9;
            case 63:
                i9 = i;
                if (i5 == 0) {
                    int decodeVarint323 = ArrayDecoders.decodeVarint32(bArr, i9, registers);
                    int i15 = registers.int1;
                    getEnumFieldVerifier(i8);
                    unsafe.putObject(obj, j, Integer.valueOf(i15));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint323;
                }
                return i9;
            case 66:
                i9 = i;
                if (i5 == 0) {
                    int decodeVarint324 = ArrayDecoders.decodeVarint32(bArr, i9, registers);
                    unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint324;
                }
                return i9;
            case 67:
                i9 = i;
                if (i5 == 0) {
                    int decodeVarint643 = ArrayDecoders.decodeVarint64(bArr, i9, registers);
                    unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint643;
                }
                return i9;
            case 68:
                if (i5 == 3) {
                    Object mutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(obj, i4, i8);
                    int mergeGroupField = ArrayDecoders.mergeGroupField(mutableOneofMessageFieldForMerge2, getMessageFieldSchema(i8), bArr, i, i2, (i3 & (-8)) | 4, registers);
                    storeOneofMessageField(obj, i4, i8, mutableOneofMessageFieldForMerge2);
                    return mergeGroupField;
                }
            default:
                return i;
        }
    }

    private Schema getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        Schema schema = (Schema) this.objects[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i2 + 1]);
        this.objects[i2] = schemaFor;
        return schemaFor;
    }

    private Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i) {
        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(this.objects[((i / 3) * 2) + 1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x009c. Please report as an issue. */
    public int parseMessage(Object obj, byte[] bArr, int i, int i2, int i3, ArrayDecoders.Registers registers) {
        MessageSchema messageSchema;
        Object obj2;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int positionForFieldNumber;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayDecoders.Registers registers2;
        Object obj3;
        int decodeUnknownField;
        int i12;
        long j;
        int i13;
        ArrayDecoders.Registers registers3;
        int i14;
        Unsafe unsafe2;
        int i15;
        byte[] bArr2;
        int i16;
        Unsafe unsafe3;
        ArrayDecoders.Registers registers4;
        Object obj4;
        byte[] bArr3;
        int i17;
        int i18;
        byte[] bArr4;
        int i19;
        ArrayDecoders.Registers registers5;
        int i20;
        int i21;
        MessageSchema messageSchema2 = this;
        Object obj5 = obj;
        byte[] bArr5 = bArr;
        int i22 = i2;
        ArrayDecoders.Registers registers6 = registers;
        checkMutable(obj5);
        Unsafe unsafe4 = UNSAFE;
        int i23 = -1;
        int i24 = i;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 1048575;
        while (true) {
            if (i24 < i22) {
                int i30 = i24 + 1;
                int i31 = bArr5[i24];
                if (i31 < 0) {
                    i30 = ArrayDecoders.decodeVarint32(i31, bArr5, i30, registers6);
                    i31 = registers6.int1;
                }
                int i32 = i30;
                int i33 = i31;
                int i34 = i33 >>> 3;
                int i35 = i33 & 7;
                if (i34 > i25) {
                    positionForFieldNumber = messageSchema2.positionForFieldNumber(i34, i26 / 3);
                } else {
                    positionForFieldNumber = messageSchema2.positionForFieldNumber(i34);
                }
                if (positionForFieldNumber == i23) {
                    messageSchema = messageSchema2;
                    i7 = i32;
                    i5 = i29;
                    unsafe = unsafe4;
                    i8 = i23;
                    i9 = i33;
                    i10 = i34;
                    i11 = 0;
                    registers2 = registers;
                } else {
                    int i36 = messageSchema2.buffer[positionForFieldNumber + 1];
                    int i37 = i23;
                    int type = type(i36);
                    long offset = offset(i36);
                    if (type <= 17) {
                        int i38 = messageSchema2.buffer[positionForFieldNumber + 2];
                        int i39 = 1 << (i38 >>> 20);
                        int i40 = i38 & 1048575;
                        if (i40 != i29) {
                            i13 = i33;
                            j = offset;
                            if (i29 != 1048575) {
                                unsafe4.putInt(obj5, i29, i27);
                            }
                            i27 = i40 == 1048575 ? 0 : unsafe4.getInt(obj5, i40);
                        } else {
                            j = offset;
                            i13 = i33;
                            i40 = i29;
                        }
                        switch (type) {
                            case 0:
                                registers3 = registers;
                                i14 = positionForFieldNumber;
                                unsafe2 = unsafe4;
                                i15 = i32;
                                long j2 = j;
                                bArr2 = bArr;
                                if (i35 != 1) {
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    UnsafeUtil.putDouble(obj5, j2, ArrayDecoders.decodeDouble(bArr2, i15));
                                    i16 = i15 + 8;
                                    i27 |= i39;
                                    Unsafe unsafe5 = unsafe2;
                                    i24 = i16;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe5;
                                    i22 = i2;
                                    registers6 = registers3;
                                    i29 = i40;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                }
                            case 1:
                                registers3 = registers;
                                i14 = positionForFieldNumber;
                                unsafe2 = unsafe4;
                                i15 = i32;
                                long j3 = j;
                                bArr2 = bArr;
                                if (i35 != 5) {
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    UnsafeUtil.putFloat(obj5, j3, ArrayDecoders.decodeFloat(bArr2, i15));
                                    i16 = i15 + 4;
                                    i27 |= i39;
                                    Unsafe unsafe52 = unsafe2;
                                    i24 = i16;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe52;
                                    i22 = i2;
                                    registers6 = registers3;
                                    i29 = i40;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                }
                            case 2:
                            case 3:
                                registers3 = registers;
                                i14 = positionForFieldNumber;
                                unsafe3 = unsafe4;
                                i15 = i32;
                                long j4 = j;
                                if (i35 != 0) {
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    int decodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i15, registers3);
                                    Object obj6 = obj5;
                                    unsafe3.putLong(obj6, j4, registers3.long1);
                                    obj5 = obj6;
                                    i27 |= i39;
                                    i22 = i2;
                                    bArr5 = bArr;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    unsafe4 = unsafe3;
                                    i24 = decodeVarint64;
                                    registers6 = registers3;
                                    i29 = i40;
                                }
                            case 4:
                            case 11:
                                registers3 = registers;
                                i14 = positionForFieldNumber;
                                unsafe3 = unsafe4;
                                i15 = i32;
                                long j5 = j;
                                if (i35 != 0) {
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    int decodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i15, registers3);
                                    unsafe3.putInt(obj5, j5, registers3.int1);
                                    i27 |= i39;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr;
                                    i22 = i2;
                                    i24 = decodeVarint32;
                                    registers6 = registers3;
                                    i29 = i40;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                }
                            case 5:
                            case 14:
                                Object obj7 = obj5;
                                i14 = positionForFieldNumber;
                                i15 = i32;
                                long j6 = j;
                                if (i35 != 1) {
                                    unsafe3 = unsafe4;
                                    registers3 = registers;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    Unsafe unsafe6 = unsafe4;
                                    registers3 = registers;
                                    unsafe6.putLong(obj7, j6, ArrayDecoders.decodeFixed64(bArr, i15));
                                    obj5 = obj7;
                                    i24 = i15 + 8;
                                    i27 |= i39;
                                    unsafe4 = unsafe6;
                                    bArr5 = bArr;
                                    i22 = i2;
                                    registers6 = registers3;
                                    i29 = i40;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                }
                            case 6:
                            case 13:
                                registers4 = registers;
                                obj4 = obj5;
                                i14 = positionForFieldNumber;
                                i15 = i32;
                                long j7 = j;
                                bArr3 = bArr;
                                if (i35 != 5) {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    unsafe4.putInt(obj4, j7, ArrayDecoders.decodeFixed32(bArr3, i15));
                                    i17 = i15 + 4;
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers4;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    i24 = i17;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i29 = i40;
                                }
                            case 7:
                                registers4 = registers;
                                obj4 = obj5;
                                i14 = positionForFieldNumber;
                                i18 = i32;
                                long j8 = j;
                                bArr3 = bArr;
                                if (i35 != 0) {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i15 = i18;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    i17 = ArrayDecoders.decodeVarint64(bArr3, i18, registers4);
                                    UnsafeUtil.putBoolean(obj4, j8, registers4.long1 != 0);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers4;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    i24 = i17;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i29 = i40;
                                }
                            case 8:
                                registers4 = registers;
                                obj4 = obj5;
                                i14 = positionForFieldNumber;
                                i18 = i32;
                                long j9 = j;
                                bArr3 = bArr;
                                if (i35 != 2) {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i15 = i18;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    if (isEnforceUtf8(i36)) {
                                        i17 = ArrayDecoders.decodeStringRequireUtf8(bArr3, i18, registers4);
                                    } else {
                                        i17 = ArrayDecoders.decodeString(bArr3, i18, registers4);
                                    }
                                    unsafe4.putObject(obj4, j9, registers4.object1);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers4;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    i24 = i17;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i29 = i40;
                                }
                            case 9:
                                i14 = positionForFieldNumber;
                                Unsafe unsafe7 = unsafe4;
                                if (i35 != 2) {
                                    obj4 = obj5;
                                    bArr3 = bArr;
                                    unsafe4 = unsafe7;
                                    i18 = i32;
                                    registers4 = registers;
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i15 = i18;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    Object obj8 = obj5;
                                    Object mutableMessageFieldForMerge = messageSchema2.mutableMessageFieldForMerge(obj8, i14);
                                    obj4 = obj8;
                                    unsafe4 = unsafe7;
                                    i17 = ArrayDecoders.mergeMessageField(mutableMessageFieldForMerge, messageSchema2.getMessageFieldSchema(i14), bArr, i32, i2, registers);
                                    bArr3 = bArr;
                                    registers4 = registers;
                                    messageSchema2.storeMessageField(obj4, i14, mutableMessageFieldForMerge);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers4;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    i24 = i17;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i29 = i40;
                                }
                            case 10:
                                bArr4 = bArr;
                                i14 = positionForFieldNumber;
                                unsafe3 = unsafe4;
                                i19 = i32;
                                long j10 = j;
                                registers5 = registers;
                                if (i35 != 2) {
                                    registers3 = registers5;
                                    i15 = i19;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    i24 = ArrayDecoders.decodeBytes(bArr4, i19, registers5);
                                    unsafe3.putObject(obj5, j10, registers5.object1);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers5;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i29 = i40;
                                }
                            case 12:
                                bArr4 = bArr;
                                i14 = positionForFieldNumber;
                                unsafe3 = unsafe4;
                                i19 = i32;
                                long j11 = j;
                                registers5 = registers;
                                if (i35 != 0) {
                                    registers3 = registers5;
                                    i15 = i19;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    i24 = ArrayDecoders.decodeVarint32(bArr4, i19, registers5);
                                    int i41 = registers5.int1;
                                    messageSchema2.getEnumFieldVerifier(i14);
                                    isLegacyEnumIsClosed(i36);
                                    unsafe3.putInt(obj5, j11, i41);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers5;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i29 = i40;
                                }
                            case 15:
                                bArr4 = bArr;
                                i14 = positionForFieldNumber;
                                unsafe3 = unsafe4;
                                i19 = i32;
                                long j12 = j;
                                registers5 = registers;
                                if (i35 != 0) {
                                    registers3 = registers5;
                                    i15 = i19;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    i24 = ArrayDecoders.decodeVarint32(bArr4, i19, registers5);
                                    unsafe3.putInt(obj5, j12, CodedInputStream.decodeZigZag32(registers5.int1));
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers5;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i29 = i40;
                                }
                            case 16:
                                bArr4 = bArr;
                                i14 = positionForFieldNumber;
                                i19 = i32;
                                if (i35 != 0) {
                                    Unsafe unsafe8 = unsafe4;
                                    registers5 = registers;
                                    unsafe3 = unsafe8;
                                    registers3 = registers5;
                                    i15 = i19;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    int decodeVarint642 = ArrayDecoders.decodeVarint64(bArr4, i19, registers);
                                    Object obj9 = obj5;
                                    Unsafe unsafe9 = unsafe4;
                                    registers5 = registers;
                                    unsafe9.putLong(obj9, j, CodedInputStream.decodeZigZag64(registers.long1));
                                    unsafe3 = unsafe9;
                                    obj5 = obj9;
                                    i27 |= i39;
                                    i22 = i2;
                                    i24 = decodeVarint642;
                                    registers6 = registers5;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i29 = i40;
                                }
                            case 17:
                                if (i35 != 3) {
                                    i14 = positionForFieldNumber;
                                    registers3 = registers;
                                    unsafe2 = unsafe4;
                                    i15 = i32;
                                    unsafe = unsafe2;
                                    i5 = i40;
                                    i7 = i15;
                                    i10 = i34;
                                    i8 = i37;
                                    messageSchema = messageSchema2;
                                    registers2 = registers3;
                                    i11 = i14;
                                    i9 = i13;
                                    break;
                                } else {
                                    Object mutableMessageFieldForMerge2 = messageSchema2.mutableMessageFieldForMerge(obj5, positionForFieldNumber);
                                    i14 = positionForFieldNumber;
                                    i24 = ArrayDecoders.mergeGroupField(mutableMessageFieldForMerge2, messageSchema2.getMessageFieldSchema(positionForFieldNumber), bArr, i32, i2, (i34 << 3) | 4, registers);
                                    messageSchema2.storeMessageField(obj5, i14, mutableMessageFieldForMerge2);
                                    i27 |= i39;
                                    i22 = i2;
                                    registers6 = registers;
                                    bArr5 = bArr;
                                    i29 = i40;
                                    i26 = i14;
                                    i25 = i34;
                                    i23 = i37;
                                    i28 = i13;
                                }
                            default:
                                registers3 = registers;
                                i14 = positionForFieldNumber;
                                unsafe2 = unsafe4;
                                i15 = i32;
                                unsafe = unsafe2;
                                i5 = i40;
                                i7 = i15;
                                i10 = i34;
                                i8 = i37;
                                messageSchema = messageSchema2;
                                registers2 = registers3;
                                i11 = i14;
                                i9 = i13;
                                break;
                        }
                    } else {
                        int i42 = i29;
                        i13 = i33;
                        i11 = positionForFieldNumber;
                        Unsafe unsafe10 = unsafe4;
                        if (type != 27) {
                            i20 = i32;
                            if (type <= 49) {
                                unsafe = unsafe10;
                                i5 = i42;
                                i8 = i37;
                                i21 = i27;
                                int parseRepeatedField = messageSchema2.parseRepeatedField(obj, bArr, i20, i2, i13, i34, i35, i11, i36, type, offset, registers);
                                i13 = i13;
                                i10 = i34;
                                if (parseRepeatedField != i20) {
                                    messageSchema2 = this;
                                    obj5 = obj;
                                    bArr5 = bArr;
                                    i22 = i2;
                                    i24 = parseRepeatedField;
                                    i26 = i11;
                                    i25 = i10;
                                    i29 = i5;
                                    i27 = i21;
                                    i23 = i8;
                                    i28 = i13;
                                    unsafe4 = unsafe;
                                    registers6 = registers;
                                } else {
                                    messageSchema = this;
                                    registers2 = registers;
                                    i7 = parseRepeatedField;
                                }
                            } else {
                                i13 = i13;
                                unsafe = unsafe10;
                                i5 = i42;
                                i10 = i34;
                                i8 = i37;
                                i21 = i27;
                                if (type != 50) {
                                    registers2 = registers;
                                    int parseOneofField = parseOneofField(obj, bArr, i20, i2, i13, i10, i35, i36, type, offset, i11, registers2);
                                    messageSchema = this;
                                    i9 = i13;
                                    i10 = i10;
                                    i11 = i11;
                                    if (parseOneofField != i20) {
                                        obj5 = obj;
                                        bArr5 = bArr;
                                        i22 = i2;
                                        i24 = parseOneofField;
                                        i26 = i11;
                                        i25 = i10;
                                        registers6 = registers2;
                                        i29 = i5;
                                        i27 = i21;
                                        i23 = i8;
                                        unsafe4 = unsafe;
                                        i28 = i9;
                                        messageSchema2 = messageSchema;
                                    } else {
                                        i7 = parseOneofField;
                                        i27 = i21;
                                    }
                                } else if (i35 == 2) {
                                    int parseMapField = parseMapField(obj, bArr, i20, i2, i11, offset, registers);
                                    i11 = i11;
                                    if (parseMapField != i20) {
                                        messageSchema2 = this;
                                        obj5 = obj;
                                        bArr5 = bArr;
                                        i22 = i2;
                                        registers6 = registers;
                                        i24 = parseMapField;
                                        i26 = i11;
                                        i25 = i10;
                                        i29 = i5;
                                        i27 = i21;
                                        i23 = i8;
                                        i28 = i13;
                                        unsafe4 = unsafe;
                                    } else {
                                        messageSchema = this;
                                        registers2 = registers;
                                        i7 = parseMapField;
                                    }
                                } else {
                                    messageSchema = this;
                                    registers2 = registers;
                                    i7 = i20;
                                }
                            }
                        } else if (i35 == 2) {
                            Internal.ProtobufList protobufList = (Internal.ProtobufList) unsafe10.getObject(obj5, offset);
                            if (!protobufList.isModifiable()) {
                                int size = protobufList.size();
                                protobufList = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe10.putObject(obj5, offset, protobufList);
                            }
                            unsafe4 = unsafe10;
                            registers6 = registers;
                            i22 = i2;
                            i24 = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(i11), i13, bArr, i32, i2, protobufList, registers6);
                            i28 = i13;
                            i26 = i11;
                            i29 = i42;
                            i25 = i34;
                            i23 = i37;
                            obj5 = obj;
                            bArr5 = bArr;
                        } else {
                            unsafe = unsafe10;
                            i5 = i42;
                            i20 = i32;
                            i10 = i34;
                            i8 = i37;
                            i21 = i27;
                            messageSchema = this;
                            registers2 = registers;
                            i7 = i20;
                        }
                        i27 = i21;
                        i9 = i13;
                    }
                }
                if (i9 != i3 || i3 == 0) {
                    if (messageSchema.hasExtensions && registers2.extensionRegistry != ExtensionRegistryLite.getEmptyRegistry()) {
                        decodeUnknownField = ArrayDecoders.decodeExtensionOrUnknownField(i9, bArr, i7, i2, obj, messageSchema.defaultInstance, messageSchema.unknownFieldSchema, registers2);
                        obj3 = obj;
                        i12 = i2;
                    } else {
                        obj3 = obj;
                        decodeUnknownField = ArrayDecoders.decodeUnknownField(i9, bArr, i7, i2, getMutableUnknownFields(obj3), registers);
                        i12 = i2;
                    }
                    i24 = decodeUnknownField;
                    bArr5 = bArr;
                    i28 = i9;
                    obj5 = obj3;
                    i22 = i12;
                    i26 = i11;
                    i25 = i10;
                    messageSchema2 = messageSchema;
                    i29 = i5;
                    i23 = i8;
                    unsafe4 = unsafe;
                    registers6 = registers;
                } else {
                    obj2 = obj;
                    i4 = i2;
                    i28 = i9;
                    i6 = i7;
                }
            } else {
                messageSchema = messageSchema2;
                obj2 = obj5;
                i4 = i22;
                i5 = i29;
                unsafe = unsafe4;
                i6 = i24;
            }
        }
        int i43 = i5;
        if (i43 != 1048575) {
            unsafe.putInt(obj2, i43, i27);
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i44 = messageSchema.checkInitializedCount; i44 < messageSchema.repeatedFieldOffsetStart; i44++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(obj2, messageSchema.intArray[i44], unknownFieldSetLite, messageSchema.unknownFieldSchema, obj);
        }
        Object obj10 = obj2;
        MessageSchema messageSchema3 = messageSchema;
        if (unknownFieldSetLite != null) {
            messageSchema3.unknownFieldSchema.setBuilderToMessage(obj10, unknownFieldSetLite);
        }
        if (i3 == 0) {
            if (i6 != i4) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i6 > i4 || i28 != i3) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i6;
    }

    private Object mutableMessageFieldForMerge(Object obj, int i) {
        Schema messageFieldSchema = getMessageFieldSchema(i);
        long offset = offset(typeAndOffsetAt(i));
        if (!isFieldPresent(obj, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset);
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private void storeMessageField(Object obj, int i, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i)), obj2);
        setFieldPresent(obj, i);
    }

    private Object mutableOneofMessageFieldForMerge(Object obj, int i, int i2) {
        Schema messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(obj, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset(typeAndOffsetAt(i2)));
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private void storeOneofMessageField(Object obj, int i, int i2, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i2)), obj2);
        setOneofPresent(obj, i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(Object obj, byte[] bArr, int i, int i2, ArrayDecoders.Registers registers) {
        parseMessage(obj, bArr, i, i2, 0, registers);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void makeImmutable(Object obj) {
        if (isMutable(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.buffer.length;
            for (int i = 0; i < length; i += 3) {
                int typeAndOffsetAt = typeAndOffsetAt(i);
                long offset = offset(typeAndOffsetAt);
                int type = type(typeAndOffsetAt);
                if (type != 9) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(obj, numberAt(i), i)) {
                            getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(obj, offset));
                        }
                    } else {
                        switch (type) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.listFieldSchema.makeImmutableListAt(obj, offset);
                                break;
                            case 50:
                                Unsafe unsafe = UNSAFE;
                                Object object = unsafe.getObject(obj, offset);
                                if (object != null) {
                                    unsafe.putObject(obj, offset, this.mapFieldSchema.toImmutable(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                if (isFieldPresent(obj, i)) {
                    getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(obj, offset));
                }
            }
            this.unknownFieldSchema.makeImmutable(obj);
            if (this.hasExtensions) {
                this.extensionSchema.makeImmutable(obj);
            }
        }
    }

    private final void mergeMap(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long offset = offset(typeAndOffsetAt(i));
        Object object = UnsafeUtil.getObject(obj, offset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, offset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            UnsafeUtil.putObject(obj, offset, newMapField);
            object = newMapField;
        }
        Map forMutableMapData = this.mapFieldSchema.forMutableMapData(object);
        this.mapFieldSchema.forMapMetadata(obj2);
        reader.readMap(forMutableMapData, null, extensionRegistryLite);
    }

    private Object filterMapUnknownEnumValues(Object obj, int i, Object obj2, UnknownFieldSchema unknownFieldSchema, Object obj3) {
        numberAt(i);
        if (UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i))) == null) {
            return obj2;
        }
        getEnumFieldVerifier(i);
        return obj2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.checkInitializedCount) {
            int i6 = this.intArray[i4];
            int numberAt = this.numberAt(i6);
            int typeAndOffsetAt = this.typeAndOffsetAt(i6);
            int i7 = this.buffer[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = UNSAFE.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            MessageSchema messageSchema = this;
            Object obj2 = obj;
            if (isRequired(typeAndOffsetAt) && !messageSchema.isFieldPresent(obj2, i6, i, i2, i9)) {
                return false;
            }
            int type = type(typeAndOffsetAt);
            if (type == 9 || type == 17) {
                if (messageSchema.isFieldPresent(obj2, i6, i, i2, i9) && !isInitialized(obj2, typeAndOffsetAt, messageSchema.getMessageFieldSchema(i6))) {
                    return false;
                }
            } else {
                if (type != 27) {
                    if (type == 60 || type == 68) {
                        if (messageSchema.isOneofPresent(obj2, numberAt, i6) && !isInitialized(obj2, typeAndOffsetAt, messageSchema.getMessageFieldSchema(i6))) {
                            return false;
                        }
                    } else if (type != 49) {
                        if (type == 50 && !messageSchema.isMapInitialized(obj2, typeAndOffsetAt, i6)) {
                            return false;
                        }
                    }
                }
                if (!messageSchema.isListInitialized(obj2, typeAndOffsetAt, i6)) {
                    return false;
                }
            }
            i4++;
            this = messageSchema;
            obj = obj2;
            i3 = i;
            i5 = i2;
        }
        MessageSchema messageSchema2 = this;
        return !messageSchema2.hasExtensions || messageSchema2.extensionSchema.getExtensions(obj).isInitialized();
    }

    private static boolean isInitialized(Object obj, int i, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i)));
    }

    private boolean isListInitialized(Object obj, int i, int i2) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!messageFieldSchema.isInitialized(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean isMapInitialized(Object obj, int i, int i2) {
        if (this.mapFieldSchema.forMapData(UnsafeUtil.getObject(obj, offset(i))).isEmpty()) {
            return true;
        }
        this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2));
        throw null;
    }

    private void writeString(int i, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i, (String) obj);
        } else {
            writer.writeBytes(i, (ByteString) obj);
        }
    }

    private void readString(Object obj, int i, Reader reader) {
        if (isEnforceUtf8(i)) {
            UnsafeUtil.putObject(obj, offset(i), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i, Reader reader) {
        if (isEnforceUtf8(i)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i)));
        }
    }

    private void readMessageList(Object obj, int i, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i)), schema, extensionRegistryLite);
    }

    private void readGroupList(Object obj, long j, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j), schema, extensionRegistryLite);
    }

    private int numberAt(int i) {
        return this.buffer[i];
    }

    private int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    private int presenceMaskAndOffsetAt(int i) {
        return this.buffer[i + 2];
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private static void checkMutable(Object obj) {
        if (isMutable(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private static double doubleAt(Object obj, long j) {
        return UnsafeUtil.getDouble(obj, j);
    }

    private static float floatAt(Object obj, long j) {
        return UnsafeUtil.getFloat(obj, j);
    }

    private static int intAt(Object obj, long j) {
        return UnsafeUtil.getInt(obj, j);
    }

    private static long longAt(Object obj, long j) {
        return UnsafeUtil.getLong(obj, j);
    }

    private static boolean booleanAt(Object obj, long j) {
        return UnsafeUtil.getBoolean(obj, j);
    }

    private static double oneofDoubleAt(Object obj, long j) {
        return ((Double) UnsafeUtil.getObject(obj, j)).doubleValue();
    }

    private static float oneofFloatAt(Object obj, long j) {
        return ((Float) UnsafeUtil.getObject(obj, j)).floatValue();
    }

    private static int oneofIntAt(Object obj, long j) {
        return ((Integer) UnsafeUtil.getObject(obj, j)).intValue();
    }

    private static long oneofLongAt(Object obj, long j) {
        return ((Long) UnsafeUtil.getObject(obj, j)).longValue();
    }

    private static boolean oneofBooleanAt(Object obj, long j) {
        return ((Boolean) UnsafeUtil.getObject(obj, j)).booleanValue();
    }

    private boolean arePresentForEquals(Object obj, Object obj2, int i) {
        return isFieldPresent(obj, i) == isFieldPresent(obj2, i);
    }

    private boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private boolean isFieldPresent(Object obj, int i) {
        boolean equals;
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & presenceMaskAndOffsetAt;
        if (j != 1048575) {
            return ((1 << (presenceMaskAndOffsetAt >>> 20)) & UnsafeUtil.getInt(obj, j)) != 0;
        }
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.getDouble(obj, offset)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.getFloat(obj, offset)) != 0;
            case 2:
                return UnsafeUtil.getLong(obj, offset) != 0;
            case 3:
                return UnsafeUtil.getLong(obj, offset) != 0;
            case 4:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 5:
                return UnsafeUtil.getLong(obj, offset) != 0;
            case 6:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 7:
                return UnsafeUtil.getBoolean(obj, offset);
            case 8:
                Object object = UnsafeUtil.getObject(obj, offset);
                if (object instanceof String) {
                    equals = ((String) object).isEmpty();
                    break;
                } else if (object instanceof ByteString) {
                    equals = ByteString.EMPTY.equals(object);
                    break;
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return UnsafeUtil.getObject(obj, offset) != null;
            case 10:
                equals = ByteString.EMPTY.equals(UnsafeUtil.getObject(obj, offset));
                break;
            case 11:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 12:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 13:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 14:
                return UnsafeUtil.getLong(obj, offset) != 0;
            case 15:
                return UnsafeUtil.getInt(obj, offset) != 0;
            case 16:
                return UnsafeUtil.getLong(obj, offset) != 0;
            case 17:
                return UnsafeUtil.getObject(obj, offset) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !equals;
    }

    private void setFieldPresent(Object obj, int i) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & presenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.putInt(obj, j, (1 << (presenceMaskAndOffsetAt >>> 20)) | UnsafeUtil.getInt(obj, j));
    }

    private boolean isOneofPresent(Object obj, int i, int i2) {
        return UnsafeUtil.getInt(obj, (long) (presenceMaskAndOffsetAt(i2) & 1048575)) == i;
    }

    private boolean isOneofCaseEqual(Object obj, Object obj2, int i) {
        long presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i) & 1048575;
        return UnsafeUtil.getInt(obj, presenceMaskAndOffsetAt) == UnsafeUtil.getInt(obj2, presenceMaskAndOffsetAt);
    }

    private void setOneofPresent(Object obj, int i, int i2) {
        UnsafeUtil.putInt(obj, presenceMaskAndOffsetAt(i2) & 1048575, i);
    }

    private int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, 0);
    }

    private int positionForFieldNumber(int i, int i2) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, i2);
    }

    private int slowPositionForFieldNumber(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int numberAt = numberAt(i4);
            if (i == numberAt) {
                return i4;
            }
            if (i < numberAt) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
