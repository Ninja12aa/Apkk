package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A0 implements J0 {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f6686l = new int[0];

    /* renamed from: m, reason: collision with root package name */
    public static final Unsafe f6687m = T0.i();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f6688a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f6689b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6690c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6691d;

    /* renamed from: e, reason: collision with root package name */
    public final J f6692e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6693f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f6694g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6695h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6696i;
    public final C0826c0 j;

    /* renamed from: k, reason: collision with root package name */
    public final C0826c0 f6697k;

    public A0(int[] iArr, Object[] objArr, int i6, int i7, J j, int[] iArr2, int i8, int i9, C0826c0 c0826c0, C0826c0 c0826c02) {
        this.f6688a = iArr;
        this.f6689b = objArr;
        this.f6690c = i6;
        this.f6691d = i7;
        boolean z3 = false;
        if (c0826c02 != null && (j instanceof AbstractC0831e0)) {
            z3 = true;
        }
        this.f6693f = z3;
        this.f6694g = iArr2;
        this.f6695h = i8;
        this.f6696i = i9;
        this.j = c0826c0;
        this.f6697k = c0826c02;
        this.f6692e = j;
    }

    public static long A(long j, Object obj) {
        return ((Long) T0.h(j, obj)).longValue();
    }

    public static Field F(Class cls, String str) {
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

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0837h0) {
            return ((AbstractC0837h0) obj).k();
        }
        return true;
    }

    public static O0 u(Object obj) {
        AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
        O0 o02 = abstractC0837h0.zzc;
        if (o02 == O0.f6758f) {
            O0 b6 = O0.b();
            abstractC0837h0.zzc = b6;
            return b6;
        }
        return o02;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static A0 v(F0 f02, C0826c0 c0826c0, C0826c0 c0826c02) {
        int i6;
        int charAt;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char charAt2;
        int i14;
        char charAt3;
        int i15;
        char charAt4;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        int i22;
        Object[] objArr;
        int i23;
        Class<?> cls;
        int objectFieldOffset;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Field F6;
        char charAt10;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        Object obj;
        Field F7;
        Object obj2;
        Field F8;
        int i37;
        char charAt11;
        int i38;
        char charAt12;
        int i39;
        char charAt13;
        int i40;
        char charAt14;
        if (f02 instanceof F0) {
            String str = f02.f6723b;
            int length = str.length();
            int i41 = 55296;
            if (str.charAt(0) >= 55296) {
                int i42 = 1;
                while (true) {
                    i6 = i42 + 1;
                    if (str.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i6;
                }
            } else {
                i6 = 1;
            }
            int i43 = i6 + 1;
            int charAt15 = str.charAt(i6);
            if (charAt15 >= 55296) {
                int i44 = charAt15 & 8191;
                int i45 = 13;
                while (true) {
                    i40 = i43 + 1;
                    charAt14 = str.charAt(i43);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i44 |= (charAt14 & 8191) << i45;
                    i45 += 13;
                    i43 = i40;
                }
                charAt15 = i44 | (charAt14 << i45);
                i43 = i40;
            }
            if (charAt15 == 0) {
                i9 = 0;
                i11 = 0;
                charAt = 0;
                i8 = 0;
                i10 = 0;
                i12 = 0;
                iArr = f6686l;
                i7 = 0;
            } else {
                int i46 = i43 + 1;
                int charAt16 = str.charAt(i43);
                if (charAt16 >= 55296) {
                    int i47 = charAt16 & 8191;
                    int i48 = 13;
                    while (true) {
                        i20 = i46 + 1;
                        charAt9 = str.charAt(i46);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i47 |= (charAt9 & 8191) << i48;
                        i48 += 13;
                        i46 = i20;
                    }
                    charAt16 = i47 | (charAt9 << i48);
                    i46 = i20;
                }
                int i49 = i46 + 1;
                int charAt17 = str.charAt(i46);
                if (charAt17 >= 55296) {
                    int i50 = charAt17 & 8191;
                    int i51 = 13;
                    while (true) {
                        i19 = i49 + 1;
                        charAt8 = str.charAt(i49);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i50 |= (charAt8 & 8191) << i51;
                        i51 += 13;
                        i49 = i19;
                    }
                    charAt17 = i50 | (charAt8 << i51);
                    i49 = i19;
                }
                int i52 = i49 + 1;
                int charAt18 = str.charAt(i49);
                if (charAt18 >= 55296) {
                    int i53 = charAt18 & 8191;
                    int i54 = 13;
                    while (true) {
                        i18 = i52 + 1;
                        charAt7 = str.charAt(i52);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i53 |= (charAt7 & 8191) << i54;
                        i54 += 13;
                        i52 = i18;
                    }
                    charAt18 = i53 | (charAt7 << i54);
                    i52 = i18;
                }
                int i55 = i52 + 1;
                int charAt19 = str.charAt(i52);
                if (charAt19 >= 55296) {
                    int i56 = charAt19 & 8191;
                    int i57 = 13;
                    while (true) {
                        i17 = i55 + 1;
                        charAt6 = str.charAt(i55);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i56 |= (charAt6 & 8191) << i57;
                        i57 += 13;
                        i55 = i17;
                    }
                    charAt19 = i56 | (charAt6 << i57);
                    i55 = i17;
                }
                int i58 = i55 + 1;
                charAt = str.charAt(i55);
                if (charAt >= 55296) {
                    int i59 = charAt & 8191;
                    int i60 = 13;
                    while (true) {
                        i16 = i58 + 1;
                        charAt5 = str.charAt(i58);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i59 |= (charAt5 & 8191) << i60;
                        i60 += 13;
                        i58 = i16;
                    }
                    charAt = i59 | (charAt5 << i60);
                    i58 = i16;
                }
                int i61 = i58 + 1;
                int charAt20 = str.charAt(i58);
                if (charAt20 >= 55296) {
                    int i62 = charAt20 & 8191;
                    int i63 = 13;
                    while (true) {
                        i15 = i61 + 1;
                        charAt4 = str.charAt(i61);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i62 |= (charAt4 & 8191) << i63;
                        i63 += 13;
                        i61 = i15;
                    }
                    charAt20 = i62 | (charAt4 << i63);
                    i61 = i15;
                }
                int i64 = i61 + 1;
                int charAt21 = str.charAt(i61);
                if (charAt21 >= 55296) {
                    int i65 = charAt21 & 8191;
                    int i66 = 13;
                    while (true) {
                        i14 = i64 + 1;
                        charAt3 = str.charAt(i64);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i65 |= (charAt3 & 8191) << i66;
                        i66 += 13;
                        i64 = i14;
                    }
                    charAt21 = i65 | (charAt3 << i66);
                    i64 = i14;
                }
                int i67 = i64 + 1;
                int charAt22 = str.charAt(i64);
                if (charAt22 >= 55296) {
                    int i68 = charAt22 & 8191;
                    int i69 = 13;
                    while (true) {
                        i13 = i67 + 1;
                        charAt2 = str.charAt(i67);
                        if (charAt2 < 55296) {
                            break;
                        }
                        i68 |= (charAt2 & 8191) << i69;
                        i69 += 13;
                        i67 = i13;
                    }
                    charAt22 = i68 | (charAt2 << i69);
                    i67 = i13;
                }
                int i70 = charAt16 + charAt16 + charAt17;
                i7 = charAt16;
                i43 = i67;
                iArr = new int[charAt22 + charAt20 + charAt21];
                int i71 = charAt20;
                i8 = charAt18;
                i9 = i71;
                i10 = charAt19;
                i11 = i70;
                i12 = charAt22;
            }
            Unsafe unsafe = f6687m;
            Object[] objArr2 = f02.f6724c;
            Class<?> cls2 = f02.f6722a.getClass();
            int i72 = i12 + i9;
            int i73 = charAt + charAt;
            int[] iArr2 = new int[charAt * 3];
            Object[] objArr3 = new Object[i73];
            int i74 = i72;
            int i75 = i12;
            int i76 = 0;
            int i77 = 0;
            while (i43 < length) {
                int i78 = i43 + 1;
                int charAt23 = str.charAt(i43);
                if (charAt23 >= i41) {
                    int i79 = charAt23 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i39 = i80 + 1;
                        charAt13 = str.charAt(i80);
                        i21 = length;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i79 |= (charAt13 & 8191) << i81;
                        i81 += 13;
                        i80 = i39;
                        length = i21;
                    }
                    charAt23 = i79 | (charAt13 << i81);
                    i22 = i39;
                } else {
                    i21 = length;
                    i22 = i78;
                }
                int i82 = i22 + 1;
                int charAt24 = str.charAt(i22);
                Object[] objArr4 = objArr2;
                char c6 = 55296;
                if (charAt24 >= 55296) {
                    int i83 = charAt24 & 8191;
                    int i84 = 13;
                    while (true) {
                        i38 = i82 + 1;
                        charAt12 = str.charAt(i82);
                        if (charAt12 < c6) {
                            break;
                        }
                        i83 |= (charAt12 & 8191) << i84;
                        i84 += 13;
                        i82 = i38;
                        c6 = 55296;
                    }
                    charAt24 = i83 | (charAt12 << i84);
                    i82 = i38;
                }
                if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                    iArr[i76] = i77;
                    i76++;
                }
                int i85 = charAt24 & 255;
                int i86 = charAt23;
                int i87 = charAt24 & RecognitionOptions.PDF417;
                if (i85 >= 51) {
                    int i88 = i82 + 1;
                    int charAt25 = str.charAt(i82);
                    char c7 = 55296;
                    if (charAt25 >= 55296) {
                        int i89 = charAt25 & 8191;
                        int i90 = i88;
                        int i91 = 13;
                        while (true) {
                            i37 = i90 + 1;
                            charAt11 = str.charAt(i90);
                            if (charAt11 < c7) {
                                break;
                            }
                            i89 |= (charAt11 & 8191) << i91;
                            i91 += 13;
                            i90 = i37;
                            c7 = 55296;
                        }
                        charAt25 = i89 | (charAt11 << i91);
                        i34 = i37;
                    } else {
                        i34 = i88;
                    }
                    int i92 = i34;
                    int i93 = i85 - 51;
                    int i94 = charAt25;
                    if (i93 != 9 && i93 != 17) {
                        if (i93 == 12) {
                            if (f02.a() != 1 && i87 == 0) {
                                i36 = 0;
                                int i95 = i94 + i94;
                                i87 = i36;
                                obj = objArr4[i95];
                                if (obj instanceof Field) {
                                    F7 = (Field) obj;
                                } else {
                                    F7 = F(cls2, (String) obj);
                                    objArr4[i95] = F7;
                                }
                                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(F7);
                                int i96 = i95 + 1;
                                obj2 = objArr4[i96];
                                if (obj2 instanceof Field) {
                                    F8 = (Field) obj2;
                                } else {
                                    F8 = F(cls2, (String) obj2);
                                    objArr4[i96] = F8;
                                }
                                i26 = i92;
                                i29 = objectFieldOffset2;
                                i25 = 55296;
                                objArr = objArr3;
                                i23 = i7;
                                cls = cls2;
                                i28 = 0;
                                i24 = (int) unsafe.objectFieldOffset(F8);
                            } else {
                                i35 = i11 + 1;
                                int i97 = i77 / 3;
                                objArr3[i97 + i97 + 1] = objArr4[i11];
                            }
                        }
                        i36 = i87;
                        int i952 = i94 + i94;
                        i87 = i36;
                        obj = objArr4[i952];
                        if (obj instanceof Field) {
                        }
                        int objectFieldOffset22 = (int) unsafe.objectFieldOffset(F7);
                        int i962 = i952 + 1;
                        obj2 = objArr4[i962];
                        if (obj2 instanceof Field) {
                        }
                        i26 = i92;
                        i29 = objectFieldOffset22;
                        i25 = 55296;
                        objArr = objArr3;
                        i23 = i7;
                        cls = cls2;
                        i28 = 0;
                        i24 = (int) unsafe.objectFieldOffset(F8);
                    } else {
                        i35 = i11 + 1;
                        int i98 = i77 / 3;
                        objArr3[i98 + i98 + 1] = objArr4[i11];
                    }
                    i11 = i35;
                    i36 = i87;
                    int i9522 = i94 + i94;
                    i87 = i36;
                    obj = objArr4[i9522];
                    if (obj instanceof Field) {
                    }
                    int objectFieldOffset222 = (int) unsafe.objectFieldOffset(F7);
                    int i9622 = i9522 + 1;
                    obj2 = objArr4[i9622];
                    if (obj2 instanceof Field) {
                    }
                    i26 = i92;
                    i29 = objectFieldOffset222;
                    i25 = 55296;
                    objArr = objArr3;
                    i23 = i7;
                    cls = cls2;
                    i28 = 0;
                    i24 = (int) unsafe.objectFieldOffset(F8);
                } else {
                    int i99 = i11 + 1;
                    Field F9 = F(cls2, (String) objArr4[i11]);
                    objArr = objArr3;
                    if (i85 == 9 || i85 == 17) {
                        i23 = i7;
                        int i100 = i77 / 3;
                        objArr[i100 + i100 + 1] = F9.getType();
                    } else {
                        if (i85 != 27) {
                            if (i85 == 49) {
                                i11 += 2;
                                i23 = i7;
                                i30 = 1;
                            } else {
                                if (i85 != 12 && i85 != 30 && i85 != 44) {
                                    if (i85 == 50) {
                                        int i101 = i11 + 2;
                                        int i102 = i75 + 1;
                                        iArr[i75] = i77;
                                        int i103 = i77 / 3;
                                        int i104 = i103 + i103;
                                        objArr[i104] = objArr4[i99];
                                        if (i87 != 0) {
                                            i11 += 3;
                                            objArr[i104 + 1] = objArr4[i101];
                                            cls = cls2;
                                            i75 = i102;
                                        } else {
                                            i11 = i101;
                                            cls = cls2;
                                            i75 = i102;
                                            i87 = 0;
                                        }
                                        i23 = i7;
                                    } else {
                                        i23 = i7;
                                    }
                                } else {
                                    i23 = i7;
                                    if (f02.a() != 1 && i87 == 0) {
                                        cls = cls2;
                                        i11 = i99;
                                        i87 = 0;
                                    } else {
                                        i11 += 2;
                                        int i105 = i77 / 3;
                                        objArr[i105 + i105 + 1] = objArr4[i99];
                                        cls = cls2;
                                    }
                                }
                                objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                                i24 = 1048575;
                                if ((charAt24 & RecognitionOptions.AZTEC) == 0 && i85 <= 17) {
                                    int i106 = i82 + 1;
                                    int charAt26 = str.charAt(i82);
                                    if (charAt26 >= 55296) {
                                        int i107 = charAt26 & 8191;
                                        int i108 = 13;
                                        while (true) {
                                            i26 = i106 + 1;
                                            charAt10 = str.charAt(i106);
                                            if (charAt10 < 55296) {
                                                break;
                                            }
                                            i107 |= (charAt10 & 8191) << i108;
                                            i108 += 13;
                                            i106 = i26;
                                        }
                                        charAt26 = i107 | (charAt10 << i108);
                                    } else {
                                        i26 = i106;
                                    }
                                    int i109 = (charAt26 / 32) + i23 + i23;
                                    Object obj3 = objArr4[i109];
                                    if (obj3 instanceof Field) {
                                        F6 = (Field) obj3;
                                    } else {
                                        F6 = F(cls, (String) obj3);
                                        objArr4[i109] = F6;
                                    }
                                    i27 = charAt26 % 32;
                                    i24 = (int) unsafe.objectFieldOffset(F6);
                                    i25 = 55296;
                                } else {
                                    i25 = 55296;
                                    i26 = i82;
                                    i27 = 0;
                                }
                                if (i85 >= 18 && i85 <= 49) {
                                    iArr[i74] = objectFieldOffset;
                                    i74++;
                                }
                                i28 = i27;
                                i29 = objectFieldOffset;
                            }
                        } else {
                            i23 = i7;
                            i30 = 1;
                            i11 += 2;
                        }
                        int i110 = i77 / 3;
                        objArr[i110 + i110 + i30] = objArr4[i99];
                        cls = cls2;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                        i24 = 1048575;
                        if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                        }
                        i25 = 55296;
                        i26 = i82;
                        i27 = 0;
                        if (i85 >= 18) {
                            iArr[i74] = objectFieldOffset;
                            i74++;
                        }
                        i28 = i27;
                        i29 = objectFieldOffset;
                    }
                    cls = cls2;
                    i11 = i99;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                    i24 = 1048575;
                    if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                    }
                    i25 = 55296;
                    i26 = i82;
                    i27 = 0;
                    if (i85 >= 18) {
                    }
                    i28 = i27;
                    i29 = objectFieldOffset;
                }
                int i111 = i87;
                int i112 = i77 + 1;
                iArr2[i77] = i86;
                int i113 = i77 + 2;
                String str2 = str;
                if ((charAt24 & RecognitionOptions.UPC_A) != 0) {
                    i31 = 536870912;
                } else {
                    i31 = 0;
                }
                if ((charAt24 & RecognitionOptions.QR_CODE) != 0) {
                    i32 = 268435456;
                } else {
                    i32 = 0;
                }
                if (i111 != 0) {
                    i33 = Integer.MIN_VALUE;
                } else {
                    i33 = 0;
                }
                iArr2[i112] = i31 | i32 | i33 | (i85 << 20) | i29;
                i77 += 3;
                iArr2[i113] = (i28 << 20) | i24;
                cls2 = cls;
                objArr2 = objArr4;
                i41 = i25;
                length = i21;
                objArr3 = objArr;
                i7 = i23;
                i43 = i26;
                str = str2;
            }
            return new A0(iArr2, objArr3, i8, i10, f02.f6722a, iArr, i12, i72, c0826c0, c0826c02);
        }
        f02.getClass();
        throw new ClassCastException();
    }

    public static int w(long j, Object obj) {
        return ((Integer) T0.h(j, obj)).intValue();
    }

    public static int y(int i6) {
        return (i6 >>> 20) & 255;
    }

    public final InterfaceC0843k0 B(int i6) {
        int i7 = i6 / 3;
        return (InterfaceC0843k0) this.f6689b[i7 + i7 + 1];
    }

    public final J0 C(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        Object[] objArr = this.f6689b;
        J0 j02 = (J0) objArr[i8];
        if (j02 != null) {
            return j02;
        }
        J0 a6 = D0.f6711c.a((Class) objArr[i8 + 1]);
        objArr[i8] = a6;
        return a6;
    }

    public final Object D(int i6, Object obj) {
        J0 C6 = C(i6);
        int z3 = z(i6) & 1048575;
        if (!p(i6, obj)) {
            return C6.a();
        }
        Object object = f6687m.getObject(obj, z3);
        if (r(object)) {
            return object;
        }
        Object a6 = C6.a();
        if (object != null) {
            C6.e(a6, object);
        }
        return a6;
    }

    public final Object E(Object obj, int i6, int i7) {
        J0 C6 = C(i7);
        if (!s(obj, i6, i7)) {
            return C6.a();
        }
        Object object = f6687m.getObject(obj, z(i7) & 1048575);
        if (r(object)) {
            return object;
        }
        Object a6 = C6.a();
        if (object != null) {
            C6.e(a6, object);
        }
        return a6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final Object a() {
        return (AbstractC0837h0) ((AbstractC0837h0) this.f6692e).m(4, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void b(Object obj) {
        if (r(obj)) {
            if (obj instanceof AbstractC0837h0) {
                AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
                abstractC0837h0.i();
                abstractC0837h0.zza = 0;
                abstractC0837h0.g();
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f6688a;
                if (i6 < iArr.length) {
                    int z3 = z(i6);
                    int i7 = 1048575 & z3;
                    int y2 = y(z3);
                    long j = i7;
                    if (y2 != 9) {
                        if (y2 != 60 && y2 != 68) {
                            switch (y2) {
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
                                case RecognitionOptions.EAN_13 /* 32 */:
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
                                    K k6 = (K) ((InterfaceC0849n0) T0.h(j, obj));
                                    if (!k6.f6737H) {
                                        break;
                                    } else {
                                        k6.f6737H = false;
                                        break;
                                    }
                                case 50:
                                    Unsafe unsafe = f6687m;
                                    Object object = unsafe.getObject(obj, j);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((C0864v0) object).f6911H = false;
                                        unsafe.putObject(obj, j, object);
                                        break;
                                    }
                            }
                        } else if (s(obj, iArr[i6], i6)) {
                            C(i6).b(f6687m.getObject(obj, j));
                        }
                        i6 += 3;
                    }
                    if (p(i6, obj)) {
                        C(i6).b(f6687m.getObject(obj, j));
                    }
                    i6 += 3;
                } else {
                    this.j.getClass();
                    O0 o02 = ((AbstractC0837h0) obj).zzc;
                    if (o02.f6763e) {
                        o02.f6763e = false;
                    }
                    if (this.f6693f) {
                        this.f6697k.getClass();
                        ((AbstractC0831e0) obj).zzb.d();
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x004e. Please report as an issue. */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final int c(J j) {
        int i6;
        int r6;
        int s6;
        int i7;
        int b6;
        int h6;
        int r7;
        int size;
        int n6;
        int r8;
        int r9;
        int r10;
        int i8;
        int r11;
        int s7;
        A0 a02 = this;
        J j6 = j;
        Unsafe unsafe = f6687m;
        int i9 = 1048575;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = a02.f6688a;
            if (i11 < iArr.length) {
                int z3 = a02.z(i11);
                int y2 = y(z3);
                int i14 = iArr[i11];
                int i15 = iArr[i11 + 2];
                int i16 = i15 & i9;
                if (y2 <= 17) {
                    if (i16 != i10) {
                        if (i16 == i9) {
                            i12 = 0;
                        } else {
                            i12 = unsafe.getInt(j6, i16);
                        }
                        i10 = i16;
                    }
                    i6 = 1 << (i15 >>> 20);
                } else {
                    i6 = 0;
                }
                int i17 = z3 & i9;
                if (y2 >= EnumC0820a0.zzJ.a()) {
                    EnumC0820a0.zzW.getClass();
                }
                long j7 = i17;
                switch (y2) {
                    case 0:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 1:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 2:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            long j8 = unsafe.getLong(j6, j7);
                            r6 = U.r(i14 << 3);
                            s6 = U.s(j8);
                            i13 += s6 + r6;
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 3:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            long j9 = unsafe.getLong(j6, j7);
                            r6 = U.r(i14 << 3);
                            s6 = U.s(j9);
                            i13 += s6 + r6;
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 4:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            long j10 = unsafe.getInt(j6, j7);
                            r6 = U.r(i14 << 3);
                            s6 = U.s(j10);
                            i13 += s6 + r6;
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 5:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 1, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 8:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            int i18 = i14 << 3;
                            Object object = unsafe.getObject(j6, j7);
                            if (object instanceof T) {
                                int r12 = U.r(i18);
                                int g6 = ((T) object).g();
                                i13 = AbstractC0025m0.b(g6, g6, r12, i13);
                            } else {
                                r6 = U.r(i18);
                                s6 = U.I((String) object);
                                i13 += s6 + r6;
                            }
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 9:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            Object object2 = unsafe.getObject(j6, j7);
                            J0 C6 = a02.C(i11);
                            C0826c0 c0826c0 = K0.f6738a;
                            int r13 = U.r(i14 << 3);
                            int b7 = ((J) object2).b(C6);
                            i13 = AbstractC0025m0.b(b7, b7, r13, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 10:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            T t6 = (T) unsafe.getObject(j6, j7);
                            int r14 = U.r(i14 << 3);
                            int g7 = t6.g();
                            i13 = AbstractC0025m0.b(g7, g7, r14, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 11:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(unsafe.getInt(j6, j7), U.r(i14 << 3), i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 12:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            long j11 = unsafe.getInt(j6, j7);
                            r6 = U.r(i14 << 3);
                            s6 = U.s(j11);
                            i13 += s6 + r6;
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 13:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 14:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 15:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            int i19 = unsafe.getInt(j6, j7);
                            i13 = AbstractC0025m0.a((i19 >> 31) ^ (i19 + i19), U.r(i14 << 3), i13);
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            long j12 = unsafe.getLong(j6, j7);
                            r6 = U.r(i14 << 3);
                            s6 = U.s((j12 >> 63) ^ (j12 + j12));
                            i13 += s6 + r6;
                        }
                        a02 = this;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 17:
                        if (a02.q(j6, i11, i10, i12, i6)) {
                            J j13 = (J) unsafe.getObject(j6, j7);
                            J0 C7 = a02.C(i11);
                            int r15 = U.r(i14 << 3);
                            i7 = r15 + r15;
                            b6 = j13.b(C7);
                            h6 = b6 + i7;
                            i13 += h6;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case 18:
                        h6 = K0.h(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 19:
                        h6 = K0.g(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 20:
                        List list = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c02 = K0.f6738a;
                        if (list.size() != 0) {
                            r7 = (U.r(i14 << 3) * list.size()) + K0.j(list);
                            i13 += r7;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r7 = 0;
                        i13 += r7;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 21:
                        List list2 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c03 = K0.f6738a;
                        size = list2.size();
                        if (size != 0) {
                            n6 = K0.n(list2);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 22:
                        List list3 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c04 = K0.f6738a;
                        size = list3.size();
                        if (size != 0) {
                            n6 = K0.i(list3);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 23:
                        h6 = K0.h(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 24:
                        h6 = K0.g(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 25:
                        List list4 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c05 = K0.f6738a;
                        int size2 = list4.size();
                        if (size2 != 0) {
                            r7 = (U.r(i14 << 3) + 1) * size2;
                            i13 += r7;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r7 = 0;
                        i13 += r7;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 26:
                        List list5 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c06 = K0.f6738a;
                        int size3 = list5.size();
                        if (size3 != 0) {
                            r9 = U.r(i14 << 3) * size3;
                            for (int i20 = 0; i20 < size3; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof T) {
                                    int g8 = ((T) obj).g();
                                    r9 = AbstractC0025m0.a(g8, g8, r9);
                                } else {
                                    r9 = U.I((String) obj) + r9;
                                }
                            }
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 27:
                        List list6 = (List) unsafe.getObject(j6, j7);
                        J0 C8 = a02.C(i11);
                        C0826c0 c0826c07 = K0.f6738a;
                        int size4 = list6.size();
                        if (size4 == 0) {
                            r10 = 0;
                        } else {
                            r10 = U.r(i14 << 3) * size4;
                            for (int i21 = 0; i21 < size4; i21++) {
                                int b8 = ((J) list6.get(i21)).b(C8);
                                r10 = AbstractC0025m0.a(b8, b8, r10);
                            }
                        }
                        i13 += r10;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 28:
                        List list7 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c08 = K0.f6738a;
                        int size5 = list7.size();
                        if (size5 != 0) {
                            r9 = U.r(i14 << 3) * size5;
                            for (int i22 = 0; i22 < list7.size(); i22++) {
                                int g9 = ((T) list7.get(i22)).g();
                                r9 = AbstractC0025m0.a(g9, g9, r9);
                            }
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 29:
                        List list8 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c09 = K0.f6738a;
                        size = list8.size();
                        if (size != 0) {
                            n6 = K0.m(list8);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 30:
                        List list9 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c010 = K0.f6738a;
                        size = list9.size();
                        if (size != 0) {
                            n6 = K0.f(list9);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 31:
                        h6 = K0.g(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        h6 = K0.h(i14, (List) unsafe.getObject(j6, j7));
                        i13 += h6;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 33:
                        List list10 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c011 = K0.f6738a;
                        size = list10.size();
                        if (size != 0) {
                            n6 = K0.k(list10);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 34:
                        List list11 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c012 = K0.f6738a;
                        size = list11.size();
                        if (size != 0) {
                            n6 = K0.l(list11);
                            r8 = U.r(i14 << 3);
                            r9 = (r8 * size) + n6;
                            i13 += r9;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                        r9 = 0;
                        i13 += r9;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 35:
                        List list12 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c013 = K0.f6738a;
                        int size6 = list12.size() * 8;
                        if (size6 > 0) {
                            i13 = AbstractC0025m0.b(size6, U.r(i14 << 3), size6, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 36:
                        List list13 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c014 = K0.f6738a;
                        int size7 = list13.size() * 4;
                        if (size7 > 0) {
                            i13 = AbstractC0025m0.b(size7, U.r(i14 << 3), size7, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 37:
                        int j14 = K0.j((List) unsafe.getObject(j6, j7));
                        if (j14 > 0) {
                            i13 = AbstractC0025m0.b(j14, U.r(i14 << 3), j14, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 38:
                        int n7 = K0.n((List) unsafe.getObject(j6, j7));
                        if (n7 > 0) {
                            i13 = AbstractC0025m0.b(n7, U.r(i14 << 3), n7, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 39:
                        int i23 = K0.i((List) unsafe.getObject(j6, j7));
                        if (i23 > 0) {
                            i13 = AbstractC0025m0.b(i23, U.r(i14 << 3), i23, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 40:
                        List list14 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c015 = K0.f6738a;
                        int size8 = list14.size() * 8;
                        if (size8 > 0) {
                            i13 = AbstractC0025m0.b(size8, U.r(i14 << 3), size8, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 41:
                        List list15 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c016 = K0.f6738a;
                        int size9 = list15.size() * 4;
                        if (size9 > 0) {
                            i13 = AbstractC0025m0.b(size9, U.r(i14 << 3), size9, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 42:
                        List list16 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c017 = K0.f6738a;
                        int size10 = list16.size();
                        if (size10 > 0) {
                            i13 = AbstractC0025m0.b(size10, U.r(i14 << 3), size10, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 43:
                        int m6 = K0.m((List) unsafe.getObject(j6, j7));
                        if (m6 > 0) {
                            i13 = AbstractC0025m0.b(m6, U.r(i14 << 3), m6, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 44:
                        int f2 = K0.f((List) unsafe.getObject(j6, j7));
                        if (f2 > 0) {
                            i13 = AbstractC0025m0.b(f2, U.r(i14 << 3), f2, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 45:
                        List list17 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c018 = K0.f6738a;
                        int size11 = list17.size() * 4;
                        if (size11 > 0) {
                            i13 = AbstractC0025m0.b(size11, U.r(i14 << 3), size11, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 46:
                        List list18 = (List) unsafe.getObject(j6, j7);
                        C0826c0 c0826c019 = K0.f6738a;
                        int size12 = list18.size() * 8;
                        if (size12 > 0) {
                            i13 = AbstractC0025m0.b(size12, U.r(i14 << 3), size12, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 47:
                        int k6 = K0.k((List) unsafe.getObject(j6, j7));
                        if (k6 > 0) {
                            i13 = AbstractC0025m0.b(k6, U.r(i14 << 3), k6, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 48:
                        int l4 = K0.l((List) unsafe.getObject(j6, j7));
                        if (l4 > 0) {
                            i13 = AbstractC0025m0.b(l4, U.r(i14 << 3), l4, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 49:
                        List list19 = (List) unsafe.getObject(j6, j7);
                        J0 C9 = a02.C(i11);
                        C0826c0 c0826c020 = K0.f6738a;
                        int size13 = list19.size();
                        if (size13 == 0) {
                            i8 = 0;
                        } else {
                            i8 = 0;
                            for (int i24 = 0; i24 < size13; i24++) {
                                J j15 = (J) list19.get(i24);
                                int r16 = U.r(i14 << 3);
                                i8 += j15.b(C9) + r16 + r16;
                            }
                        }
                        i13 += i8;
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 50:
                        Object object3 = unsafe.getObject(j6, j7);
                        int i25 = i11 / 3;
                        C0864v0 c0864v0 = (C0864v0) object3;
                        if (a02.f6689b[i25 + i25] == null) {
                            if (c0864v0.isEmpty()) {
                                continue;
                            } else {
                                Iterator it = c0864v0.entrySet().iterator();
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    entry.getKey();
                                    entry.getValue();
                                    throw null;
                                }
                            }
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            throw new ClassCastException();
                        }
                    case 51:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 52:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 53:
                        if (a02.s(j6, i14, i11)) {
                            long A6 = A(j7, j6);
                            r11 = U.r(i14 << 3);
                            s7 = U.s(A6);
                            i13 += s7 + r11;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case 54:
                        if (a02.s(j6, i14, i11)) {
                            long A7 = A(j7, j6);
                            r11 = U.r(i14 << 3);
                            s7 = U.s(A7);
                            i13 += s7 + r11;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case 55:
                        if (a02.s(j6, i14, i11)) {
                            long w6 = w(j7, j6);
                            r11 = U.r(i14 << 3);
                            s7 = U.s(w6);
                            i13 += s7 + r11;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case 56:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 57:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 58:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 1, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 59:
                        if (a02.s(j6, i14, i11)) {
                            int i26 = i14 << 3;
                            Object object4 = unsafe.getObject(j6, j7);
                            if (object4 instanceof T) {
                                int r17 = U.r(i26);
                                int g10 = ((T) object4).g();
                                i13 = AbstractC0025m0.b(g10, g10, r17, i13);
                            } else {
                                r11 = U.r(i26);
                                s7 = U.I((String) object4);
                                i13 += s7 + r11;
                            }
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 60:
                        if (a02.s(j6, i14, i11)) {
                            Object object5 = unsafe.getObject(j6, j7);
                            J0 C10 = a02.C(i11);
                            C0826c0 c0826c021 = K0.f6738a;
                            int r18 = U.r(i14 << 3);
                            int b9 = ((J) object5).b(C10);
                            i13 = AbstractC0025m0.b(b9, b9, r18, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 61:
                        if (a02.s(j6, i14, i11)) {
                            T t7 = (T) unsafe.getObject(j6, j7);
                            int r19 = U.r(i14 << 3);
                            int g11 = t7.g();
                            i13 = AbstractC0025m0.b(g11, g11, r19, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 62:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(w(j7, j6), U.r(i14 << 3), i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 63:
                        if (a02.s(j6, i14, i11)) {
                            long w7 = w(j7, j6);
                            r11 = U.r(i14 << 3);
                            s7 = U.s(w7);
                            i13 += s7 + r11;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 4, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 65:
                        if (a02.s(j6, i14, i11)) {
                            i13 = AbstractC0025m0.a(i14 << 3, 8, i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 66:
                        if (a02.s(j6, i14, i11)) {
                            int w8 = w(j7, j6);
                            i13 = AbstractC0025m0.a((w8 >> 31) ^ (w8 + w8), U.r(i14 << 3), i13);
                        }
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                    case 67:
                        if (a02.s(j6, i14, i11)) {
                            long A8 = A(j7, j6);
                            r11 = U.r(i14 << 3);
                            s7 = U.s((A8 >> 63) ^ (A8 + A8));
                            i13 += s7 + r11;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    case 68:
                        if (a02.s(j6, i14, i11)) {
                            J j16 = (J) unsafe.getObject(j6, j7);
                            J0 C11 = a02.C(i11);
                            int r20 = U.r(i14 << 3);
                            i7 = r20 + r20;
                            b6 = j16.b(C11);
                            h6 = b6 + i7;
                            i13 += h6;
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        } else {
                            i11 += 3;
                            j6 = j;
                            i9 = 1048575;
                        }
                    default:
                        i11 += 3;
                        j6 = j;
                        i9 = 1048575;
                }
            } else {
                int a6 = ((AbstractC0837h0) j).zzc.a() + i13;
                if (a02.f6693f) {
                    L0 l02 = ((AbstractC0831e0) j).zzb.f6790a;
                    int i27 = l02.f6742L;
                    int i28 = 0;
                    for (int i29 = 0; i29 < i27; i29++) {
                        M0 c6 = l02.c(i29);
                        i28 = Z.a((AbstractC0833f0) c6.f6752H, c6.f6753L) + i28;
                    }
                    for (Map.Entry entry2 : l02.a()) {
                        i28 = Z.a((AbstractC0833f0) entry2.getKey(), entry2.getValue()) + i28;
                    }
                    return a6 + i28;
                }
                return a6;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void d(Object obj, byte[] bArr, int i6, int i7, M m6) {
        t(obj, bArr, i6, i7, 0, m6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void e(Object obj, Object obj2) {
        Object obj3;
        if (r(obj)) {
            obj2.getClass();
            int i6 = 0;
            while (true) {
                int[] iArr = this.f6688a;
                if (i6 < iArr.length) {
                    int z3 = z(i6);
                    int i7 = z3 & 1048575;
                    int y2 = y(z3);
                    int i8 = iArr[i6];
                    long j = i7;
                    switch (y2) {
                        case 0:
                            if (p(i6, obj2)) {
                                S0 s02 = T0.f6772c;
                                obj3 = obj;
                                s02.e(obj3, j, s02.a(j, obj2));
                                l(i6, obj3);
                                break;
                            }
                            break;
                        case 1:
                            if (p(i6, obj2)) {
                                S0 s03 = T0.f6772c;
                                s03.f(obj, j, s03.b(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (p(i6, obj2)) {
                                T0.k(obj, j, T0.f(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (p(i6, obj2)) {
                                T0.k(obj, j, T0.f(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (p(i6, obj2)) {
                                T0.k(obj, j, T0.f(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (p(i6, obj2)) {
                                S0 s04 = T0.f6772c;
                                s04.c(obj, j, s04.g(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (p(i6, obj2)) {
                                T0.l(j, obj, T0.h(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 9:
                            j(obj, i6, obj2);
                            break;
                        case 10:
                            if (p(i6, obj2)) {
                                T0.l(j, obj, T0.h(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (p(i6, obj2)) {
                                T0.k(obj, j, T0.f(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (p(i6, obj2)) {
                                T0.j(T0.e(j, obj2), j, obj);
                                l(i6, obj);
                                break;
                            }
                            break;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            if (p(i6, obj2)) {
                                T0.k(obj, j, T0.f(j, obj2));
                                l(i6, obj);
                                break;
                            }
                            break;
                        case 17:
                            j(obj, i6, obj2);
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
                        case RecognitionOptions.EAN_13 /* 32 */:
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
                            InterfaceC0849n0 interfaceC0849n0 = (InterfaceC0849n0) T0.h(j, obj);
                            InterfaceC0849n0 interfaceC0849n02 = (InterfaceC0849n0) T0.h(j, obj2);
                            int size = interfaceC0849n0.size();
                            int size2 = interfaceC0849n02.size();
                            if (size > 0 && size2 > 0) {
                                if (!((K) interfaceC0849n0).f6737H) {
                                    interfaceC0849n0 = interfaceC0849n0.b(size2 + size);
                                }
                                interfaceC0849n0.addAll(interfaceC0849n02);
                            }
                            if (size > 0) {
                                interfaceC0849n02 = interfaceC0849n0;
                            }
                            T0.l(j, obj, interfaceC0849n02);
                            break;
                        case 50:
                            C0826c0 c0826c0 = K0.f6738a;
                            T0.l(j, obj, C0826c0.d(T0.h(j, obj), T0.h(j, obj2)));
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (s(obj2, i8, i6)) {
                                T0.l(j, obj, T0.h(j, obj2));
                                T0.j(i8, iArr[i6 + 2] & 1048575, obj);
                                break;
                            }
                            break;
                        case 60:
                            k(obj, i6, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case RecognitionOptions.EAN_8 /* 64 */:
                        case 65:
                        case 66:
                        case 67:
                            if (s(obj2, i8, i6)) {
                                T0.l(j, obj, T0.h(j, obj2));
                                T0.j(i8, iArr[i6 + 2] & 1048575, obj);
                                break;
                            }
                            break;
                        case 68:
                            k(obj, i6, obj2);
                            break;
                    }
                    obj3 = obj;
                    i6 += 3;
                    obj = obj3;
                } else {
                    Object obj4 = obj;
                    K0.q(obj4, obj2);
                    if (this.f6693f) {
                        K0.p(obj4, obj2);
                        return;
                    }
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(AbstractC0837h0 abstractC0837h0, AbstractC0837h0 abstractC0837h02) {
        boolean e5;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f6688a;
            if (i6 < iArr.length) {
                int z3 = z(i6);
                long j = z3 & 1048575;
                switch (y(z3)) {
                    case 0:
                        if (!o(abstractC0837h0, abstractC0837h02, i6)) {
                            break;
                        } else {
                            S0 s02 = T0.f6772c;
                            if (Double.doubleToLongBits(s02.a(j, abstractC0837h0)) != Double.doubleToLongBits(s02.a(j, abstractC0837h02))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 1:
                        if (!o(abstractC0837h0, abstractC0837h02, i6)) {
                            break;
                        } else {
                            S0 s03 = T0.f6772c;
                            if (Float.floatToIntBits(s03.b(j, abstractC0837h0)) != Float.floatToIntBits(s03.b(j, abstractC0837h02))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 2:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.f(j, abstractC0837h0) == T0.f(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 3:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.f(j, abstractC0837h0) == T0.f(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 4:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 5:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.f(j, abstractC0837h0) == T0.f(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!o(abstractC0837h0, abstractC0837h02, i6)) {
                            break;
                        } else {
                            S0 s04 = T0.f6772c;
                            if (s04.g(j, abstractC0837h0) != s04.g(j, abstractC0837h02)) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 8:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02))) {
                            i6 += 3;
                        }
                        break;
                    case 9:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02))) {
                            i6 += 3;
                        }
                        break;
                    case 10:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02))) {
                            i6 += 3;
                        }
                        break;
                    case 11:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 12:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 13:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 14:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.f(j, abstractC0837h0) == T0.f(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 15:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.e(j, abstractC0837h0) == T0.e(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && T0.f(j, abstractC0837h0) == T0.f(j, abstractC0837h02)) {
                            i6 += 3;
                        }
                        break;
                    case 17:
                        if (o(abstractC0837h0, abstractC0837h02, i6) && K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02))) {
                            i6 += 3;
                        }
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
                    case RecognitionOptions.EAN_13 /* 32 */:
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
                        e5 = K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02));
                        if (e5) {
                            break;
                        } else {
                            i6 += 3;
                        }
                    case 50:
                        e5 = K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02));
                        if (e5) {
                        }
                        break;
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
                    case RecognitionOptions.EAN_8 /* 64 */:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j6 = iArr[i6 + 2] & 1048575;
                        if (T0.e(j6, abstractC0837h0) == T0.e(j6, abstractC0837h02) && K0.e(T0.h(j, abstractC0837h0), T0.h(j, abstractC0837h02))) {
                            i6 += 3;
                        }
                        break;
                    default:
                        i6 += 3;
                }
            } else if (abstractC0837h0.zzc.equals(abstractC0837h02.zzc)) {
                if (this.f6693f) {
                    return ((AbstractC0831e0) abstractC0837h0).zzb.equals(((AbstractC0831e0) abstractC0837h02).zzb);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ea, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001e. Please report as an issue. */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(AbstractC0837h0 abstractC0837h0) {
        int i6;
        long doubleToLongBits;
        int i7;
        int floatToIntBits;
        int i8;
        int i9;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f6688a;
            if (i10 < iArr.length) {
                int z3 = z(i10);
                int i12 = 1048575 & z3;
                int y2 = y(z3);
                int i13 = iArr[i10];
                long j = i12;
                int i14 = 1237;
                int i15 = 37;
                switch (y2) {
                    case 0:
                        i6 = i11 * 53;
                        doubleToLongBits = Double.doubleToLongBits(T0.f6772c.a(j, abstractC0837h0));
                        Charset charset = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 1:
                        i7 = i11 * 53;
                        floatToIntBits = Float.floatToIntBits(T0.f6772c.b(j, abstractC0837h0));
                        i11 = floatToIntBits + i7;
                        break;
                    case 2:
                        i6 = i11 * 53;
                        doubleToLongBits = T0.f(j, abstractC0837h0);
                        Charset charset2 = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 3:
                        i6 = i11 * 53;
                        doubleToLongBits = T0.f(j, abstractC0837h0);
                        Charset charset3 = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 4:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case 5:
                        i6 = i11 * 53;
                        doubleToLongBits = T0.f(j, abstractC0837h0);
                        Charset charset4 = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        i8 = i11 * 53;
                        boolean g6 = T0.f6772c.g(j, abstractC0837h0);
                        Charset charset5 = AbstractC0851o0.f6879a;
                        break;
                    case 8:
                        i7 = i11 * 53;
                        floatToIntBits = ((String) T0.h(j, abstractC0837h0)).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 9:
                        i9 = i11 * 53;
                        Object h6 = T0.h(j, abstractC0837h0);
                        if (h6 != null) {
                            i15 = h6.hashCode();
                        }
                        i11 = i9 + i15;
                        break;
                    case 10:
                        i7 = i11 * 53;
                        floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 11:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case 12:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case 13:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case 14:
                        i6 = i11 * 53;
                        doubleToLongBits = T0.f(j, abstractC0837h0);
                        Charset charset6 = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 15:
                        i7 = i11 * 53;
                        floatToIntBits = T0.e(j, abstractC0837h0);
                        i11 = floatToIntBits + i7;
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        i6 = i11 * 53;
                        doubleToLongBits = T0.f(j, abstractC0837h0);
                        Charset charset7 = AbstractC0851o0.f6879a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 17:
                        i9 = i11 * 53;
                        Object h7 = T0.h(j, abstractC0837h0);
                        if (h7 != null) {
                            i15 = h7.hashCode();
                        }
                        i11 = i9 + i15;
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
                    case RecognitionOptions.EAN_13 /* 32 */:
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
                        i7 = i11 * 53;
                        floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 50:
                        i7 = i11 * 53;
                        floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 51:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = Double.doubleToLongBits(((Double) T0.h(j, abstractC0837h0)).doubleValue());
                            Charset charset8 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 52:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = Float.floatToIntBits(((Float) T0.h(j, abstractC0837h0)).floatValue());
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 53:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = A(j, abstractC0837h0);
                            Charset charset9 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 54:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = A(j, abstractC0837h0);
                            Charset charset10 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 55:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 56:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = A(j, abstractC0837h0);
                            Charset charset11 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 57:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 58:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i8 = i11 * 53;
                            boolean booleanValue = ((Boolean) T0.h(j, abstractC0837h0)).booleanValue();
                            Charset charset12 = AbstractC0851o0.f6879a;
                            break;
                        }
                    case 59:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = ((String) T0.h(j, abstractC0837h0)).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 60:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 61:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 62:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 63:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 65:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = A(j, abstractC0837h0);
                            Charset charset13 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 66:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = w(j, abstractC0837h0);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 67:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = A(j, abstractC0837h0);
                            Charset charset14 = AbstractC0851o0.f6879a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 68:
                        if (!s(abstractC0837h0, i13, i10)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = T0.h(j, abstractC0837h0).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                }
                i10 += 3;
            } else {
                int hashCode = abstractC0837h0.zzc.hashCode() + (i11 * 53);
                if (this.f6693f) {
                    return ((AbstractC0831e0) abstractC0837h0).zzb.f6790a.hashCode() + (hashCode * 53);
                }
                return hashCode;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ee, code lost:
    
        return false;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        loop0: while (true) {
            if (i10 < this.f6695h) {
                int i12 = this.f6694g[i10];
                int[] iArr = this.f6688a;
                int i13 = iArr[i12];
                int z3 = z(i12);
                int i14 = iArr[i12 + 2];
                int i15 = i14 & 1048575;
                int i16 = 1 << (i14 >>> 20);
                if (i15 != i11) {
                    if (i15 != 1048575) {
                        i9 = f6687m.getInt(obj, i15);
                    }
                    i7 = i12;
                    i8 = i9;
                    i6 = i15;
                } else {
                    int i17 = i9;
                    i6 = i11;
                    i7 = i12;
                    i8 = i17;
                }
                if ((268435456 & z3) != 0 && !q(obj, i7, i6, i8, i16)) {
                    break;
                }
                int y2 = y(z3);
                if (y2 != 9 && y2 != 17) {
                    if (y2 != 27) {
                        if (y2 != 60 && y2 != 68) {
                            if (y2 != 49) {
                                if (y2 == 50 && !((C0864v0) T0.h(z3 & 1048575, obj)).isEmpty()) {
                                    int i18 = i7 / 3;
                                    throw AbstractC0025m0.f(this.f6689b[i18 + i18]);
                                }
                            }
                        } else if (s(obj, i13, i7) && !C(i7).h(T0.h(z3 & 1048575, obj))) {
                            break;
                        }
                        i10++;
                        i11 = i6;
                        i9 = i8;
                    }
                    List list = (List) T0.h(z3 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        J0 C6 = C(i7);
                        for (int i19 = 0; i19 < list.size(); i19++) {
                            if (!C6.h(list.get(i19))) {
                                break loop0;
                            }
                        }
                    }
                    i10++;
                    i11 = i6;
                    i9 = i8;
                } else {
                    if (q(obj, i7, i6, i8, i16) && !C(i7).h(T0.h(z3 & 1048575, obj))) {
                        break;
                    }
                    i10++;
                    i11 = i6;
                    i9 = i8;
                }
            } else if (!this.f6693f || ((AbstractC0831e0) obj).zzb.f()) {
                return true;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x009b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0614 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, C0862u0 c0862u0) {
        Map.Entry entry;
        Iterator it;
        int i6;
        int i7;
        int i8;
        int length;
        boolean z3;
        int i9;
        int i10;
        Map.Entry entry2;
        int i11;
        boolean z4;
        A0 a02 = this;
        if (a02.f6693f) {
            Z z6 = ((AbstractC0831e0) obj).zzb;
            if (!z6.f6790a.isEmpty()) {
                Iterator c6 = z6.c();
                entry = (Map.Entry) c6.next();
                it = c6;
                Unsafe unsafe = f6687m;
                i6 = 0;
                i7 = 1048575;
                i8 = 0;
                while (true) {
                    int[] iArr = a02.f6688a;
                    length = iArr.length;
                    C0826c0 c0826c0 = a02.f6697k;
                    if (i6 >= length) {
                        int z7 = a02.z(i6);
                        int y2 = y(z7);
                        int i12 = iArr[i6];
                        if (y2 <= 17) {
                            int i13 = iArr[i6 + 2];
                            z3 = true;
                            int i14 = i13 & 1048575;
                            Map.Entry entry3 = entry;
                            if (i14 != i7) {
                                if (i14 == 1048575) {
                                    i8 = 0;
                                } else {
                                    i8 = unsafe.getInt(obj, i14);
                                }
                                i7 = i14;
                            }
                            int i15 = i8;
                            i11 = 1 << (i13 >>> 20);
                            i9 = i7;
                            i10 = i15;
                            entry2 = entry3;
                        } else {
                            Map.Entry entry4 = entry;
                            z3 = true;
                            i9 = i7;
                            i10 = i8;
                            entry2 = entry4;
                            i11 = 0;
                        }
                        while (entry2 != null) {
                            ((AbstractC0833f0) entry2.getKey()).getClass();
                            if (i12 >= 0) {
                                c0826c0.getClass();
                                C0826c0.e(c0862u0, entry2);
                                if (it.hasNext()) {
                                    entry2 = (Map.Entry) it.next();
                                } else {
                                    entry2 = null;
                                }
                            } else {
                                long j = z7 & 1048575;
                                switch (y2) {
                                    case 0:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).y(Double.doubleToRawLongBits(T0.f6772c.a(j, obj)), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 1:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).w(i12, Float.floatToRawIntBits(T0.f6772c.b(j, obj)));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 2:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).G(unsafe.getLong(obj, j), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 3:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).G(unsafe.getLong(obj, j), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 4:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).A(i12, unsafe.getInt(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 5:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).y(unsafe.getLong(obj, j), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).w(i12, unsafe.getInt(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            boolean g6 = T0.f6772c.g(j, obj);
                                            U u6 = (U) c0862u0.f6906a;
                                            u6.F(i12 << 3);
                                            u6.t(g6 ? (byte) 1 : (byte) 0);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 8:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            Object object = unsafe.getObject(obj, j);
                                            if (object instanceof String) {
                                                ((U) c0862u0.f6906a).C(i12, (String) object);
                                            } else {
                                                ((U) c0862u0.f6906a).v(i12, (T) object);
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 9:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            c0862u0.e(i12, unsafe.getObject(obj, j), a02.C(i6));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 10:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).v(i12, (T) unsafe.getObject(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 11:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).E(i12, unsafe.getInt(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 12:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).A(i12, unsafe.getInt(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 13:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).w(i12, unsafe.getInt(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 14:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            ((U) c0862u0.f6906a).y(unsafe.getLong(obj, j), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 15:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            int i16 = unsafe.getInt(obj, j);
                                            ((U) c0862u0.f6906a).E(i12, (i16 >> 31) ^ (i16 + i16));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            long j6 = unsafe.getLong(obj, j);
                                            ((U) c0862u0.f6906a).G((j6 + j6) ^ (j6 >> 63), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 17:
                                        if (a02.q(obj, i6, i9, i10, i11)) {
                                            c0862u0.d(i12, unsafe.getObject(obj, j), a02.C(i6));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 18:
                                        K0.s(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 19:
                                        K0.w(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 20:
                                        K0.y(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 21:
                                        K0.d(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 22:
                                        K0.x(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 23:
                                        K0.v(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 24:
                                        K0.u(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 25:
                                        K0.r(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 26:
                                        int i17 = iArr[i6];
                                        List list = (List) unsafe.getObject(obj, j);
                                        C0826c0 c0826c02 = K0.f6738a;
                                        if (list != null && !list.isEmpty()) {
                                            c0862u0.getClass();
                                            for (int i18 = 0; i18 < list.size(); i18++) {
                                                ((U) c0862u0.f6906a).C(i17, (String) list.get(i18));
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                        break;
                                    case 27:
                                        int i19 = iArr[i6];
                                        List list2 = (List) unsafe.getObject(obj, j);
                                        J0 C6 = a02.C(i6);
                                        C0826c0 c0826c03 = K0.f6738a;
                                        if (list2 != null && !list2.isEmpty()) {
                                            for (int i20 = 0; i20 < list2.size(); i20++) {
                                                c0862u0.e(i19, list2.get(i20), C6);
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                        break;
                                    case 28:
                                        int i21 = iArr[i6];
                                        List list3 = (List) unsafe.getObject(obj, j);
                                        C0826c0 c0826c04 = K0.f6738a;
                                        if (list3 != null && !list3.isEmpty()) {
                                            c0862u0.getClass();
                                            for (int i22 = 0; i22 < list3.size(); i22++) {
                                                ((U) c0862u0.f6906a).v(i21, (T) list3.get(i22));
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                        break;
                                    case 29:
                                        z4 = false;
                                        K0.c(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 30:
                                        z4 = false;
                                        K0.t(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 31:
                                        z4 = false;
                                        K0.z(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case RecognitionOptions.EAN_13 /* 32 */:
                                        z4 = false;
                                        K0.A(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 33:
                                        z4 = false;
                                        K0.a(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 34:
                                        z4 = false;
                                        K0.b(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, false);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 35:
                                        K0.s(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 36:
                                        K0.w(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 37:
                                        K0.y(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 38:
                                        K0.d(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 39:
                                        K0.x(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 40:
                                        K0.v(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 41:
                                        K0.u(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 42:
                                        K0.r(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 43:
                                        K0.c(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 44:
                                        K0.t(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 45:
                                        K0.z(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 46:
                                        K0.A(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 47:
                                        K0.a(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 48:
                                        K0.b(iArr[i6], (List) unsafe.getObject(obj, j), c0862u0, z3);
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 49:
                                        int i23 = iArr[i6];
                                        List list4 = (List) unsafe.getObject(obj, j);
                                        J0 C7 = a02.C(i6);
                                        C0826c0 c0826c05 = K0.f6738a;
                                        if (list4 != null && !list4.isEmpty()) {
                                            for (int i24 = 0; i24 < list4.size(); i24++) {
                                                c0862u0.d(i23, list4.get(i24), C7);
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                        break;
                                    case 50:
                                        if (unsafe.getObject(obj, j) != null) {
                                            int i25 = i6 / 3;
                                            throw AbstractC0025m0.f(a02.f6689b[i25 + i25]);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 51:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).y(Double.doubleToRawLongBits(((Double) T0.h(j, obj)).doubleValue()), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 52:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).w(i12, Float.floatToRawIntBits(((Float) T0.h(j, obj)).floatValue()));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 53:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).G(A(j, obj), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 54:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).G(A(j, obj), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 55:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).A(i12, w(j, obj));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 56:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).y(A(j, obj), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 57:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).w(i12, w(j, obj));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 58:
                                        if (a02.s(obj, i12, i6)) {
                                            boolean booleanValue = ((Boolean) T0.h(j, obj)).booleanValue();
                                            U u7 = (U) c0862u0.f6906a;
                                            u7.F(i12 << 3);
                                            u7.t(booleanValue ? (byte) 1 : (byte) 0);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 59:
                                        if (a02.s(obj, i12, i6)) {
                                            Object object2 = unsafe.getObject(obj, j);
                                            if (object2 instanceof String) {
                                                ((U) c0862u0.f6906a).C(i12, (String) object2);
                                            } else {
                                                ((U) c0862u0.f6906a).v(i12, (T) object2);
                                            }
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 60:
                                        if (a02.s(obj, i12, i6)) {
                                            c0862u0.e(i12, unsafe.getObject(obj, j), a02.C(i6));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 61:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).v(i12, (T) unsafe.getObject(obj, j));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 62:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).E(i12, w(j, obj));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 63:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).A(i12, w(j, obj));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case RecognitionOptions.EAN_8 /* 64 */:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).w(i12, w(j, obj));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 65:
                                        if (a02.s(obj, i12, i6)) {
                                            ((U) c0862u0.f6906a).y(A(j, obj), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 66:
                                        if (a02.s(obj, i12, i6)) {
                                            int w6 = w(j, obj);
                                            ((U) c0862u0.f6906a).E(i12, (w6 >> 31) ^ (w6 + w6));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 67:
                                        if (a02.s(obj, i12, i6)) {
                                            long A6 = A(j, obj);
                                            ((U) c0862u0.f6906a).G((A6 >> 63) ^ (A6 + A6), i12);
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    case 68:
                                        if (a02.s(obj, i12, i6)) {
                                            c0862u0.d(i12, unsafe.getObject(obj, j), a02.C(i6));
                                        }
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                    default:
                                        i6 += 3;
                                        a02 = this;
                                        i8 = i10;
                                        i7 = i9;
                                        entry = entry2;
                                }
                            }
                        }
                        long j7 = z7 & 1048575;
                        switch (y2) {
                        }
                    } else {
                        while (entry != null) {
                            c0826c0.getClass();
                            C0826c0.e(c0862u0, entry);
                            if (it.hasNext()) {
                                entry = (Map.Entry) it.next();
                            } else {
                                entry = null;
                            }
                        }
                        ((AbstractC0837h0) obj).zzc.d(c0862u0);
                        return;
                    }
                }
            }
        }
        entry = null;
        it = null;
        Unsafe unsafe2 = f6687m;
        i6 = 0;
        i7 = 1048575;
        i8 = 0;
        while (true) {
            int[] iArr2 = a02.f6688a;
            length = iArr2.length;
            C0826c0 c0826c06 = a02.f6697k;
            if (i6 >= length) {
            }
            i6 += 3;
            a02 = this;
            i8 = i10;
            i7 = i9;
            entry = entry2;
        }
    }

    public final void j(Object obj, int i6, Object obj2) {
        if (!p(i6, obj2)) {
            return;
        }
        int z3 = z(i6) & 1048575;
        Unsafe unsafe = f6687m;
        long j = z3;
        Object object = unsafe.getObject(obj2, j);
        if (object != null) {
            J0 C6 = C(i6);
            if (!p(i6, obj)) {
                if (!r(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object a6 = C6.a();
                    C6.e(a6, object);
                    unsafe.putObject(obj, j, a6);
                }
                l(i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object a7 = C6.a();
                C6.e(a7, object2);
                unsafe.putObject(obj, j, a7);
                object2 = a7;
            }
            C6.e(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f6688a[i6] + " is present but null: " + obj2.toString());
    }

    public final void k(Object obj, int i6, Object obj2) {
        int[] iArr = this.f6688a;
        int i7 = iArr[i6];
        if (!s(obj2, i7, i6)) {
            return;
        }
        int z3 = z(i6) & 1048575;
        Unsafe unsafe = f6687m;
        long j = z3;
        Object object = unsafe.getObject(obj2, j);
        if (object != null) {
            J0 C6 = C(i6);
            if (!s(obj, i7, i6)) {
                if (!r(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object a6 = C6.a();
                    C6.e(a6, object);
                    unsafe.putObject(obj, j, a6);
                }
                T0.j(i7, iArr[i6 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object a7 = C6.a();
                C6.e(a7, object2);
                unsafe.putObject(obj, j, a7);
                object2 = a7;
            }
            C6.e(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2.toString());
    }

    public final void l(int i6, Object obj) {
        int i7 = this.f6688a[i6 + 2];
        long j = 1048575 & i7;
        if (j == 1048575) {
            return;
        }
        T0.j((1 << (i7 >>> 20)) | T0.e(j, obj), j, obj);
    }

    public final void m(Object obj, int i6, Object obj2) {
        f6687m.putObject(obj, z(i6) & 1048575, obj2);
        l(i6, obj);
    }

    public final void n(Object obj, int i6, Object obj2, int i7) {
        f6687m.putObject(obj, z(i7) & 1048575, obj2);
        T0.j(i6, this.f6688a[i7 + 2] & 1048575, obj);
    }

    public final boolean o(AbstractC0837h0 abstractC0837h0, AbstractC0837h0 abstractC0837h02, int i6) {
        if (p(i6, abstractC0837h0) == p(i6, abstractC0837h02)) {
            return true;
        }
        return false;
    }

    public final boolean p(int i6, Object obj) {
        int i7 = this.f6688a[i6 + 2];
        long j = i7 & 1048575;
        if (j == 1048575) {
            int z3 = z(i6);
            long j6 = z3 & 1048575;
            switch (y(z3)) {
                case 0:
                    if (Double.doubleToRawLongBits(T0.f6772c.a(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(T0.f6772c.b(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (T0.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (T0.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (T0.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return T0.f6772c.g(j6, obj);
                case 8:
                    Object h6 = T0.h(j6, obj);
                    if (h6 instanceof String) {
                        if (((String) h6).isEmpty()) {
                            return false;
                        }
                    } else if (h6 instanceof T) {
                        if (T.f6768L.equals(h6)) {
                            return false;
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
                case 9:
                    if (T0.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (T.f6768L.equals(T0.h(j6, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (T0.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (T0.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    if (T0.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (T0.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & T0.e(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean q(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return p(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    public final boolean s(Object obj, int i6, int i7) {
        if (T0.e(this.f6688a[i7 + 2] & 1048575, obj) == i6) {
            return true;
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int t(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.mlkit_vision_barcode_bundled.M r40) {
        /*
            Method dump skipped, instructions count: 3644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.A0.t(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.M):int");
    }

    public final int x(int i6, int i7) {
        int[] iArr = this.f6688a;
        int length = (iArr.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = iArr[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    public final int z(int i6) {
        return this.f6688a[i6 + 1];
    }
}
