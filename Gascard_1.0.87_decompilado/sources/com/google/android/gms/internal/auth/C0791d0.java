package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;
import O2.AbstractC0311p6;
import O2.AbstractC0330r6;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0791d0 implements k0 {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6591k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f6592l = w0.e();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f6593a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f6594b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6595c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6596d;

    /* renamed from: e, reason: collision with root package name */
    public final A f6597e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f6598f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6599g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6600h;

    /* renamed from: i, reason: collision with root package name */
    public final V f6601i;
    public final o0 j;

    public C0791d0(int[] iArr, Object[] objArr, int i6, int i7, A a6, int[] iArr2, int i8, int i9, V v6, o0 o0Var) {
        this.f6593a = iArr;
        this.f6594b = objArr;
        this.f6595c = i6;
        this.f6596d = i7;
        this.f6598f = iArr2;
        this.f6599g = i8;
        this.f6600h = i9;
        this.f6601i = v6;
        this.j = o0Var;
        this.f6597e = a6;
    }

    public static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof L) {
            return ((L) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0791d0 o(C0803j0 c0803j0, V v6, o0 o0Var) {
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
        int objectFieldOffset;
        String str;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Field x6;
        int i30;
        char charAt10;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field x7;
        Object obj2;
        Field x8;
        int i36;
        char charAt11;
        int i37;
        char charAt12;
        int i38;
        char charAt13;
        int i39;
        char charAt14;
        if (c0803j0 instanceof C0803j0) {
            int i40 = c0803j0.f6637c;
            String str2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";
            if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0) >= 55296) {
                int i41 = 1;
                while (true) {
                    i6 = i41 + 1;
                    if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i41) < 55296) {
                        break;
                    }
                    i41 = i6;
                }
            } else {
                i6 = 1;
            }
            int i42 = i6 + 1;
            int charAt15 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i6);
            if (charAt15 >= 55296) {
                int i43 = charAt15 & 8191;
                int i44 = 13;
                while (true) {
                    i39 = i42 + 1;
                    charAt14 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i43 |= (charAt14 & 8191) << i44;
                    i44 += 13;
                    i42 = i39;
                }
                charAt15 = i43 | (charAt14 << i44);
                i42 = i39;
            }
            if (charAt15 == 0) {
                i9 = 0;
                i11 = 0;
                charAt = 0;
                i8 = 0;
                i10 = 0;
                i12 = 0;
                iArr = f6591k;
                i7 = 0;
            } else {
                int i45 = i42 + 1;
                int charAt16 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
                if (charAt16 >= 55296) {
                    int i46 = charAt16 & 8191;
                    int i47 = 13;
                    while (true) {
                        i20 = i45 + 1;
                        charAt9 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i46 |= (charAt9 & 8191) << i47;
                        i47 += 13;
                        i45 = i20;
                    }
                    charAt16 = i46 | (charAt9 << i47);
                    i45 = i20;
                }
                int i48 = i45 + 1;
                int charAt17 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
                if (charAt17 >= 55296) {
                    int i49 = charAt17 & 8191;
                    int i50 = 13;
                    while (true) {
                        i19 = i48 + 1;
                        charAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i49 |= (charAt8 & 8191) << i50;
                        i50 += 13;
                        i48 = i19;
                    }
                    charAt17 = i49 | (charAt8 << i50);
                    i48 = i19;
                }
                int i51 = i48 + 1;
                int charAt18 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
                if (charAt18 >= 55296) {
                    int i52 = charAt18 & 8191;
                    int i53 = 13;
                    while (true) {
                        i18 = i51 + 1;
                        charAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i52 |= (charAt7 & 8191) << i53;
                        i53 += 13;
                        i51 = i18;
                    }
                    charAt18 = i52 | (charAt7 << i53);
                    i51 = i18;
                }
                int i54 = i51 + 1;
                int charAt19 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
                if (charAt19 >= 55296) {
                    int i55 = charAt19 & 8191;
                    int i56 = 13;
                    while (true) {
                        i17 = i54 + 1;
                        charAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i54);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i55 |= (charAt6 & 8191) << i56;
                        i56 += 13;
                        i54 = i17;
                    }
                    charAt19 = i55 | (charAt6 << i56);
                    i54 = i17;
                }
                int i57 = i54 + 1;
                charAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i54);
                if (charAt >= 55296) {
                    int i58 = charAt & 8191;
                    int i59 = 13;
                    while (true) {
                        i16 = i57 + 1;
                        charAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i57);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i58 |= (charAt5 & 8191) << i59;
                        i59 += 13;
                        i57 = i16;
                    }
                    charAt = i58 | (charAt5 << i59);
                    i57 = i16;
                }
                int i60 = i57 + 1;
                int charAt20 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i57);
                if (charAt20 >= 55296) {
                    int i61 = charAt20 & 8191;
                    int i62 = 13;
                    while (true) {
                        i15 = i60 + 1;
                        charAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i60);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i61 |= (charAt4 & 8191) << i62;
                        i62 += 13;
                        i60 = i15;
                    }
                    charAt20 = i61 | (charAt4 << i62);
                    i60 = i15;
                }
                int i63 = i60 + 1;
                int charAt21 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i60);
                if (charAt21 >= 55296) {
                    int i64 = charAt21 & 8191;
                    int i65 = 13;
                    while (true) {
                        i14 = i63 + 1;
                        charAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i63);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i64 |= (charAt3 & 8191) << i65;
                        i65 += 13;
                        i63 = i14;
                    }
                    charAt21 = i64 | (charAt3 << i65);
                    i63 = i14;
                }
                int i66 = i63 + 1;
                int charAt22 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i63);
                if (charAt22 >= 55296) {
                    int i67 = charAt22 & 8191;
                    int i68 = 13;
                    while (true) {
                        i13 = i66 + 1;
                        charAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i66);
                        if (charAt2 < 55296) {
                            break;
                        }
                        i67 |= (charAt2 & 8191) << i68;
                        i68 += 13;
                        i66 = i13;
                    }
                    charAt22 = i67 | (charAt2 << i68);
                    i66 = i13;
                }
                int i69 = charAt16 + charAt16 + charAt17;
                i7 = charAt16;
                i42 = i66;
                iArr = new int[charAt22 + charAt20 + charAt21];
                int i70 = charAt20;
                i8 = charAt18;
                i9 = i70;
                i10 = charAt19;
                i11 = i69;
                i12 = charAt22;
            }
            Unsafe unsafe = f6592l;
            Object[] objArr2 = c0803j0.f6636b;
            Class<?> cls = c0803j0.f6635a.getClass();
            int i71 = i12 + i9;
            int i72 = charAt + charAt;
            int[] iArr2 = new int[charAt * 3];
            Object[] objArr3 = new Object[i72];
            int i73 = i71;
            int i74 = i12;
            int i75 = 0;
            int i76 = 0;
            while (i42 < 12) {
                int i77 = i42 + 1;
                int charAt23 = str2.charAt(i42);
                if (charAt23 >= 55296) {
                    int i78 = charAt23 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i38 = i79 + 1;
                        charAt13 = str2.charAt(i79);
                        i21 = i40;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i78 |= (charAt13 & 8191) << i80;
                        i80 += 13;
                        i79 = i38;
                        i40 = i21;
                    }
                    charAt23 = i78 | (charAt13 << i80);
                    i22 = i38;
                } else {
                    i21 = i40;
                    i22 = i77;
                }
                int i81 = i22 + 1;
                int charAt24 = str2.charAt(i22);
                Object[] objArr4 = objArr2;
                char c6 = 55296;
                if (charAt24 >= 55296) {
                    int i82 = charAt24 & 8191;
                    int i83 = 13;
                    while (true) {
                        i37 = i81 + 1;
                        charAt12 = str2.charAt(i81);
                        if (charAt12 < c6) {
                            break;
                        }
                        i82 |= (charAt12 & 8191) << i83;
                        i83 += 13;
                        i81 = i37;
                        c6 = 55296;
                    }
                    charAt24 = i82 | (charAt12 << i83);
                    i81 = i37;
                }
                if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                    iArr[i75] = i76;
                    i75++;
                }
                int i84 = charAt24 & 255;
                int i85 = charAt23;
                int i86 = i7;
                if (i84 >= 51) {
                    int i87 = i81 + 1;
                    int charAt25 = str2.charAt(i81);
                    char c7 = 55296;
                    if (charAt25 >= 55296) {
                        int i88 = charAt25 & 8191;
                        int i89 = 13;
                        while (true) {
                            i36 = i87 + 1;
                            charAt11 = str2.charAt(i87);
                            if (charAt11 < c7) {
                                break;
                            }
                            i88 |= (charAt11 & 8191) << i89;
                            i89 += 13;
                            i87 = i36;
                            c7 = 55296;
                        }
                        charAt25 = i88 | (charAt11 << i89);
                        i87 = i36;
                    }
                    int i90 = i84 - 51;
                    int i91 = i87;
                    if (i90 != 9 && i90 != 17) {
                        if (i90 == 12 && ((i21 & 1) != 0 || (charAt24 & RecognitionOptions.PDF417) != 0)) {
                            int i92 = i76 / 3;
                            i35 = i11 + 1;
                            objArr3[i92 + i92 + 1] = objArr4[i11];
                        }
                        int i93 = charAt25 + charAt25;
                        obj = objArr4[i93];
                        if (!(obj instanceof Field)) {
                            x7 = (Field) obj;
                        } else {
                            x7 = x(cls, (String) obj);
                            objArr4[i93] = x7;
                        }
                        int objectFieldOffset2 = (int) unsafe.objectFieldOffset(x7);
                        int i94 = i93 + 1;
                        obj2 = objArr4[i94];
                        if (!(obj2 instanceof Field)) {
                            x8 = (Field) obj2;
                        } else {
                            x8 = x(cls, (String) obj2);
                            objArr4[i94] = x8;
                        }
                        str = str2;
                        i28 = (int) unsafe.objectFieldOffset(x8);
                        i24 = i11;
                        i29 = objectFieldOffset2;
                        i27 = 0;
                        objArr = objArr3;
                        i25 = i91;
                    } else {
                        int i95 = i76 / 3;
                        i35 = i11 + 1;
                        objArr3[i95 + i95 + 1] = objArr4[i11];
                    }
                    i11 = i35;
                    int i932 = charAt25 + charAt25;
                    obj = objArr4[i932];
                    if (!(obj instanceof Field)) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(x7);
                    int i942 = i932 + 1;
                    obj2 = objArr4[i942];
                    if (!(obj2 instanceof Field)) {
                    }
                    str = str2;
                    i28 = (int) unsafe.objectFieldOffset(x8);
                    i24 = i11;
                    i29 = objectFieldOffset22;
                    i27 = 0;
                    objArr = objArr3;
                    i25 = i91;
                } else {
                    int i96 = i11 + 1;
                    Field x9 = x(cls, (String) objArr4[i11]);
                    if (i84 != 9 && i84 != 17) {
                        if (i84 != 27 && i84 != 49) {
                            if (i84 != 12 && i84 != 30 && i84 != 44) {
                                if (i84 == 50) {
                                    int i97 = i74 + 1;
                                    iArr[i74] = i76;
                                    int i98 = i76 / 3;
                                    int i99 = i11 + 2;
                                    int i100 = i98 + i98;
                                    objArr3[i100] = objArr4[i96];
                                    if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                                        i23 = i11 + 3;
                                        objArr3[i100 + 1] = objArr4[i99];
                                        objArr = objArr3;
                                    } else {
                                        objArr = objArr3;
                                        i23 = i99;
                                    }
                                    i74 = i97;
                                    objectFieldOffset = (int) unsafe.objectFieldOffset(x9);
                                    if ((charAt24 & RecognitionOptions.AZTEC) == 0 && i84 <= 17) {
                                        i25 = i81 + 1;
                                        int charAt26 = str2.charAt(i81);
                                        i24 = i23;
                                        if (charAt26 >= 55296) {
                                            int i101 = charAt26 & 8191;
                                            int i102 = 13;
                                            while (true) {
                                                i30 = i25 + 1;
                                                charAt10 = str2.charAt(i25);
                                                if (charAt10 < 55296) {
                                                    break;
                                                }
                                                i101 |= (charAt10 & 8191) << i102;
                                                i102 += 13;
                                                i25 = i30;
                                            }
                                            charAt26 = i101 | (charAt10 << i102);
                                            i25 = i30;
                                        }
                                        int i103 = (charAt26 / 32) + i86 + i86;
                                        Object obj3 = objArr4[i103];
                                        str = str2;
                                        if (obj3 instanceof Field) {
                                            x6 = (Field) obj3;
                                        } else {
                                            x6 = x(cls, (String) obj3);
                                            objArr4[i103] = x6;
                                        }
                                        int i104 = charAt26;
                                        i26 = (int) unsafe.objectFieldOffset(x6);
                                        i27 = i104 % 32;
                                    } else {
                                        str = str2;
                                        i24 = i23;
                                        i25 = i81;
                                        i26 = 1048575;
                                        i27 = 0;
                                    }
                                    if (i84 >= 18 && i84 <= 49) {
                                        iArr[i73] = objectFieldOffset;
                                        i73++;
                                    }
                                    i28 = i26;
                                    i29 = objectFieldOffset;
                                }
                            } else if ((i21 & 1) != 0 || (charAt24 & RecognitionOptions.PDF417) != 0) {
                                int i105 = i76 / 3;
                                i31 = i11 + 2;
                                objArr3[i105 + i105 + 1] = objArr4[i96];
                            }
                        } else {
                            int i106 = i76 / 3;
                            i31 = i11 + 2;
                            objArr3[i106 + i106 + 1] = objArr4[i96];
                        }
                        i23 = i31;
                        objArr = objArr3;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(x9);
                        if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                        }
                        str = str2;
                        i24 = i23;
                        i25 = i81;
                        i26 = 1048575;
                        i27 = 0;
                        if (i84 >= 18) {
                            iArr[i73] = objectFieldOffset;
                            i73++;
                        }
                        i28 = i26;
                        i29 = objectFieldOffset;
                    } else {
                        int i107 = i76 / 3;
                        objArr3[i107 + i107 + 1] = x9.getType();
                    }
                    objArr = objArr3;
                    i23 = i96;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(x9);
                    if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                    }
                    str = str2;
                    i24 = i23;
                    i25 = i81;
                    i26 = 1048575;
                    i27 = 0;
                    if (i84 >= 18) {
                    }
                    i28 = i26;
                    i29 = objectFieldOffset;
                }
                int i108 = i76 + 1;
                iArr2[i76] = i85;
                int i109 = i76 + 2;
                int i110 = i28;
                if ((charAt24 & RecognitionOptions.UPC_A) != 0) {
                    i32 = 536870912;
                } else {
                    i32 = 0;
                }
                int i111 = i32;
                if ((charAt24 & RecognitionOptions.QR_CODE) != 0) {
                    i33 = 268435456;
                } else {
                    i33 = 0;
                }
                if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                    i34 = Integer.MIN_VALUE;
                } else {
                    i34 = 0;
                }
                iArr2[i108] = i34 | i111 | i33 | (i84 << 20) | i29;
                i76 += 3;
                iArr2[i109] = (i27 << 20) | i110;
                i42 = i25;
                objArr3 = objArr;
                objArr2 = objArr4;
                i40 = i21;
                i7 = i86;
                i11 = i24;
                str2 = str;
            }
            return new C0791d0(iArr2, objArr3, i8, i10, c0803j0.f6635a, iArr, i12, i71, v6, o0Var);
        }
        c0803j0.getClass();
        throw new ClassCastException();
    }

    public static int p(L l4, long j) {
        return ((Integer) w0.d(j, l4)).intValue();
    }

    public static int r(int i6) {
        return (i6 >>> 20) & 255;
    }

    public static Field x(Class cls, String str) {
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

    public final void A(int i6, Object obj) {
        int i7 = this.f6593a[i6 + 2];
        long j = 1048575 & i7;
        if (j == 1048575) {
            return;
        }
        w0.h((1 << (i7 >>> 20)) | w0.a(j, obj), j, obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(L l4, L l6) {
        boolean b6;
        int[] iArr = this.f6593a;
        int length = iArr.length;
        int i6 = 0;
        while (true) {
            if (i6 < length) {
                int s6 = s(i6);
                long j = s6 & 1048575;
                switch (r(s6)) {
                    case 0:
                        if (!j(l4, l6, i6)) {
                            break;
                        } else {
                            v0 v0Var = w0.f6675c;
                            if (Double.doubleToLongBits(v0Var.a(j, l4)) != Double.doubleToLongBits(v0Var.a(j, l6))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 1:
                        if (!j(l4, l6, i6)) {
                            break;
                        } else {
                            v0 v0Var2 = w0.f6675c;
                            if (Float.floatToIntBits(v0Var2.b(j, l4)) != Float.floatToIntBits(v0Var2.b(j, l6))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 2:
                        if (j(l4, l6, i6) && w0.b(j, l4) == w0.b(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 3:
                        if (j(l4, l6, i6) && w0.b(j, l4) == w0.b(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 4:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 5:
                        if (j(l4, l6, i6) && w0.b(j, l4) == w0.b(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!j(l4, l6, i6)) {
                            break;
                        } else {
                            v0 v0Var3 = w0.f6675c;
                            if (v0Var3.f(j, l4) != v0Var3.f(j, l6)) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 8:
                        if (j(l4, l6, i6) && l0.b(w0.d(j, l4), w0.d(j, l6))) {
                            i6 += 3;
                        }
                        break;
                    case 9:
                        if (j(l4, l6, i6) && l0.b(w0.d(j, l4), w0.d(j, l6))) {
                            i6 += 3;
                        }
                        break;
                    case 10:
                        if (j(l4, l6, i6) && l0.b(w0.d(j, l4), w0.d(j, l6))) {
                            i6 += 3;
                        }
                        break;
                    case 11:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 12:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 13:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 14:
                        if (j(l4, l6, i6) && w0.b(j, l4) == w0.b(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 15:
                        if (j(l4, l6, i6) && w0.a(j, l4) == w0.a(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (j(l4, l6, i6) && w0.b(j, l4) == w0.b(j, l6)) {
                            i6 += 3;
                        }
                        break;
                    case 17:
                        if (j(l4, l6, i6) && l0.b(w0.d(j, l4), w0.d(j, l6))) {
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
                        b6 = l0.b(w0.d(j, l4), w0.d(j, l6));
                        if (b6) {
                            break;
                        } else {
                            i6 += 3;
                        }
                    case 50:
                        b6 = l0.b(w0.d(j, l4), w0.d(j, l6));
                        if (b6) {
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
                        if (w0.a(j6, l4) == w0.a(j6, l6) && l0.b(w0.d(j, l4), w0.d(j, l6))) {
                            i6 += 3;
                        }
                        break;
                    default:
                        i6 += 3;
                }
            } else {
                this.j.getClass();
                if (l4.zzc.equals(l6.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0207, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001e. Please report as an issue. */
    @Override // com.google.android.gms.internal.auth.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(L l4) {
        int i6;
        long doubleToLongBits;
        int i7;
        int floatToIntBits;
        int i8;
        int[] iArr = this.f6593a;
        int length = iArr.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int s6 = s(i10);
            int i11 = iArr[i10];
            long j = 1048575 & s6;
            int i12 = 1237;
            int i13 = 37;
            switch (r(s6)) {
                case 0:
                    i6 = i9 * 53;
                    doubleToLongBits = Double.doubleToLongBits(w0.f6675c.a(j, l4));
                    Charset charset = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i7 = i9 * 53;
                    floatToIntBits = Float.floatToIntBits(w0.f6675c.b(j, l4));
                    i9 = floatToIntBits + i7;
                    break;
                case 2:
                    i6 = i9 * 53;
                    doubleToLongBits = w0.b(j, l4);
                    Charset charset2 = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i6 = i9 * 53;
                    doubleToLongBits = w0.b(j, l4);
                    Charset charset3 = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case 5:
                    i6 = i9 * 53;
                    doubleToLongBits = w0.b(j, l4);
                    Charset charset4 = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i8 = i9 * 53;
                    boolean f2 = w0.f6675c.f(j, l4);
                    Charset charset5 = O.f6573a;
                    break;
                case 8:
                    i7 = i9 * 53;
                    floatToIntBits = ((String) w0.d(j, l4)).hashCode();
                    i9 = floatToIntBits + i7;
                    break;
                case 9:
                    Object d6 = w0.d(j, l4);
                    if (d6 != null) {
                        i13 = d6.hashCode();
                    }
                    i9 = (i9 * 53) + i13;
                    break;
                case 10:
                    i7 = i9 * 53;
                    floatToIntBits = w0.d(j, l4).hashCode();
                    i9 = floatToIntBits + i7;
                    break;
                case 11:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case 12:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case 13:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case 14:
                    i6 = i9 * 53;
                    doubleToLongBits = w0.b(j, l4);
                    Charset charset6 = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i7 = i9 * 53;
                    floatToIntBits = w0.a(j, l4);
                    i9 = floatToIntBits + i7;
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    i6 = i9 * 53;
                    doubleToLongBits = w0.b(j, l4);
                    Charset charset7 = O.f6573a;
                    i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object d7 = w0.d(j, l4);
                    if (d7 != null) {
                        i13 = d7.hashCode();
                    }
                    i9 = (i9 * 53) + i13;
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
                    i7 = i9 * 53;
                    floatToIntBits = w0.d(j, l4).hashCode();
                    i9 = floatToIntBits + i7;
                    break;
                case 50:
                    i7 = i9 * 53;
                    floatToIntBits = w0.d(j, l4).hashCode();
                    i9 = floatToIntBits + i7;
                    break;
                case 51:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) w0.d(j, l4)).doubleValue());
                        Charset charset8 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) w0.d(j, l4)).floatValue());
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = ((Long) w0.d(j, l4)).longValue();
                        Charset charset9 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = ((Long) w0.d(j, l4)).longValue();
                        Charset charset10 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = ((Long) w0.d(j, l4)).longValue();
                        Charset charset11 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m(l4, i11, i10)) {
                        i8 = i9 * 53;
                        boolean booleanValue = ((Boolean) w0.d(j, l4)).booleanValue();
                        Charset charset12 = O.f6573a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = ((String) w0.d(j, l4)).hashCode();
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = w0.d(j, l4).hashCode();
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = w0.d(j, l4).hashCode();
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case RecognitionOptions.EAN_8 /* 64 */:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = ((Long) w0.d(j, l4)).longValue();
                        Charset charset13 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = p(l4, j);
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m(l4, i11, i10)) {
                        i6 = i9 * 53;
                        doubleToLongBits = ((Long) w0.d(j, l4)).longValue();
                        Charset charset14 = O.f6573a;
                        i9 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m(l4, i11, i10)) {
                        i7 = i9 * 53;
                        floatToIntBits = w0.d(j, l4).hashCode();
                        i9 = floatToIntBits + i7;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.j.getClass();
        return l4.zzc.hashCode() + (i9 * 53);
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final L c() {
        return ((L) this.f6597e).b();
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void d(Object obj) {
        if (l(obj)) {
            if (obj instanceof L) {
                L l4 = (L) obj;
                l4.f();
                l4.zza = 0;
                l4.d();
            }
            int[] iArr = this.f6593a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int s6 = s(i6);
                int i7 = 1048575 & s6;
                int r6 = r(s6);
                long j = i7;
                if (r6 != 9) {
                    if (r6 != 60 && r6 != 68) {
                        switch (r6) {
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
                                this.f6601i.a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f6592l;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((Y) object).f6584H = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m(obj, iArr[i6], i6)) {
                        u(i6).d(f6592l.getObject(obj, j));
                    }
                }
                if (k(i6, obj)) {
                    u(i6).d(f6592l.getObject(obj, j));
                }
            }
            this.j.getClass();
            n0 n0Var = ((L) obj).zzc;
            if (n0Var.f6652d) {
                n0Var.f6652d = false;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void e(Object obj, byte[] bArr, int i6, int i7, D d6) {
        n(obj, bArr, i6, i7, 0, d6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e1, code lost:
    
        return false;
     */
    @Override // com.google.android.gms.internal.auth.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(Object obj) {
        boolean z3;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        loop0: while (true) {
            boolean z4 = true;
            if (i6 >= this.f6599g) {
                return true;
            }
            int i9 = this.f6598f[i6];
            int[] iArr = this.f6593a;
            int i10 = iArr[i9];
            int s6 = s(i9);
            int i11 = iArr[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i8) {
                if (i12 != 1048575) {
                    i7 = f6592l.getInt(obj, i12);
                }
                i8 = i12;
            }
            if ((268435456 & s6) != 0) {
                if (i8 == 1048575) {
                    z3 = k(i9, obj);
                } else if ((i7 & i13) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    break;
                }
            }
            int r6 = r(s6);
            if (r6 != 9 && r6 != 17) {
                if (r6 != 27) {
                    if (r6 != 60 && r6 != 68) {
                        if (r6 != 49) {
                            if (r6 == 50 && !((Y) w0.d(s6 & 1048575, obj)).isEmpty()) {
                                int i14 = i9 / 3;
                                throw AbstractC0025m0.f(this.f6594b[i14 + i14]);
                            }
                        }
                    } else if (m(obj, i10, i9) && !u(i9).f(w0.d(s6 & 1048575, obj))) {
                        break;
                    }
                    i6++;
                }
                List list = (List) w0.d(s6 & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    k0 u6 = u(i9);
                    for (int i15 = 0; i15 < list.size(); i15++) {
                        if (!u6.f(list.get(i15))) {
                            break loop0;
                        }
                    }
                }
                i6++;
            } else {
                if (i8 == 1048575) {
                    z4 = k(i9, obj);
                } else if ((i13 & i7) == 0) {
                    z4 = false;
                }
                if (z4 && !u(i9).f(w0.d(s6 & 1048575, obj))) {
                    break;
                }
                i6++;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void g(Object obj, Object obj2) {
        Object obj3;
        if (l(obj)) {
            obj2.getClass();
            int i6 = 0;
            while (true) {
                int[] iArr = this.f6593a;
                if (i6 < iArr.length) {
                    int s6 = s(i6);
                    int i7 = iArr[i6];
                    long j = s6 & 1048575;
                    switch (r(s6)) {
                        case 0:
                            if (k(i6, obj2)) {
                                v0 v0Var = w0.f6675c;
                                obj3 = obj;
                                v0Var.d(obj3, j, v0Var.a(j, obj2));
                                A(i6, obj3);
                                break;
                            }
                            break;
                        case 1:
                            if (k(i6, obj2)) {
                                v0 v0Var2 = w0.f6675c;
                                v0Var2.e(obj, j, v0Var2.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (k(i6, obj2)) {
                                w0.i(obj, j, w0.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (k(i6, obj2)) {
                                w0.i(obj, j, w0.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (k(i6, obj2)) {
                                w0.i(obj, j, w0.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (k(i6, obj2)) {
                                v0 v0Var3 = w0.f6675c;
                                v0Var3.c(obj, j, v0Var3.f(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (k(i6, obj2)) {
                                w0.j(j, obj, w0.d(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 9:
                            y(obj, i6, obj2);
                            break;
                        case 10:
                            if (k(i6, obj2)) {
                                w0.j(j, obj, w0.d(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (k(i6, obj2)) {
                                w0.i(obj, j, w0.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (k(i6, obj2)) {
                                w0.h(w0.a(j, obj2), j, obj);
                                A(i6, obj);
                                break;
                            }
                            break;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            if (k(i6, obj2)) {
                                w0.i(obj, j, w0.b(j, obj2));
                                A(i6, obj);
                                break;
                            }
                            break;
                        case 17:
                            y(obj, i6, obj2);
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
                            this.f6601i.b(j, obj, obj2);
                            break;
                        case 50:
                            Class cls = l0.f6642a;
                            w0.j(j, obj, Z.a(w0.d(j, obj), w0.d(j, obj2)));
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
                            if (m(obj2, i7, i6)) {
                                w0.j(j, obj, w0.d(j, obj2));
                                w0.h(i7, iArr[i6 + 2] & 1048575, obj);
                                break;
                            }
                            break;
                        case 60:
                            z(obj, i6, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case RecognitionOptions.EAN_8 /* 64 */:
                        case 65:
                        case 66:
                        case 67:
                            if (m(obj2, i7, i6)) {
                                w0.j(j, obj, w0.d(j, obj2));
                                w0.h(i7, iArr[i6 + 2] & 1048575, obj);
                                break;
                            }
                            break;
                        case 68:
                            z(obj, i6, obj2);
                            break;
                    }
                    obj3 = obj;
                    i6 += 3;
                    obj = obj3;
                } else {
                    l0.a(this.j, obj, obj2);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public final void h(Object obj, int i6, Object obj2) {
        f6592l.putObject(obj, s(i6) & 1048575, obj2);
        A(i6, obj);
    }

    public final void i(Object obj, int i6, Object obj2, int i7) {
        f6592l.putObject(obj, s(i7) & 1048575, obj2);
        w0.h(i6, this.f6593a[i7 + 2] & 1048575, obj);
    }

    public final boolean j(L l4, L l6, int i6) {
        if (k(i6, l4) == k(i6, l6)) {
            return true;
        }
        return false;
    }

    public final boolean k(int i6, Object obj) {
        int i7 = this.f6593a[i6 + 2];
        long j = i7 & 1048575;
        if (j == 1048575) {
            int s6 = s(i6);
            long j6 = s6 & 1048575;
            switch (r(s6)) {
                case 0:
                    if (Double.doubleToRawLongBits(w0.f6675c.a(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(w0.f6675c.b(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (w0.b(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (w0.b(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (w0.b(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return w0.f6675c.f(j6, obj);
                case 8:
                    Object d6 = w0.d(j6, obj);
                    if (d6 instanceof String) {
                        if (((String) d6).isEmpty()) {
                            return false;
                        }
                    } else if (d6 instanceof G) {
                        if (G.f6563M.equals(d6)) {
                            return false;
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
                case 9:
                    if (w0.d(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (G.f6563M.equals(w0.d(j6, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (w0.b(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (w0.a(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    if (w0.b(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (w0.d(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & w0.a(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean m(Object obj, int i6, int i7) {
        if (w0.a(this.f6593a[i7 + 2] & 1048575, obj) == i6) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0cde, code lost:
    
        if (r9 == 1048575) goto L608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0ce0, code lost:
    
        r1.putInt(r13, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0ce4, code lost:
    
        r1 = r33.f6599g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0ce8, code lost:
    
        if (r1 >= r33.f6600h) goto L762;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0cea, code lost:
    
        r2 = r33.f6598f[r1];
        r3 = r36[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0cfe, code lost:
    
        if (com.google.android.gms.internal.auth.w0.d(s(r2) & 1048575, r13) != null) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0d01, code lost:
    
        t(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x00e8, code lost:
    
        r8 = r11;
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d04, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0429, code lost:
    
        r9 = r36;
        r5 = r37;
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x042e, code lost:
    
        r8 = r11;
        r6 = r12;
        r7 = r13;
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d09, code lost:
    
        if (r10 != 0) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d0b, code lost:
    
        if (r4 != r5) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d13, code lost:
    
        throw new java.io.IOException("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d18, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0d14, code lost:
    
        if (r4 > r5) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x02e2, code lost:
    
        throw com.google.android.gms.internal.auth.P.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0d16, code lost:
    
        if (r15 != r10) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0d1e, code lost:
    
        throw new java.io.IOException("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:704:0x0343, code lost:
    
        throw com.google.android.gms.internal.auth.P.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:720:0x028f, code lost:
    
        throw com.google.android.gms.internal.auth.P.a();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:161:0x059d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0ab5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:550:0x00b6. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0a1b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0a2e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0c7f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0c94 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x005b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v98, types: [java.util.LinkedHashMap, com.google.android.gms.internal.auth.Y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n(Object obj, byte[] bArr, int i6, int i7, int i8, D d6) {
        int i9;
        int[] iArr;
        Object obj2;
        int i10;
        int i11;
        byte[] bArr2;
        Unsafe unsafe;
        int i12;
        int i13;
        D d7;
        n0 n0Var;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe2;
        Object obj3;
        int[] iArr2;
        int i18;
        byte[] bArr3;
        D d8;
        int i19;
        byte[] bArr4;
        Object obj4;
        D d9;
        Unsafe unsafe3;
        byte b6;
        int i20;
        Unsafe unsafe4;
        D d10;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int e5;
        int e6;
        byte[] bArr5;
        int i29;
        D d11;
        int i30;
        Y y2;
        int i31;
        int i32;
        int i33;
        int i34;
        int g6;
        int i35;
        int a6;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i36 = i7;
        D d12 = d6;
        if (l(obj5)) {
            Unsafe unsafe5 = f6592l;
            int i37 = i6;
            int i38 = -1;
            int i39 = 0;
            int i40 = 1048575;
            int i41 = 0;
            int i42 = 0;
            while (true) {
                int i43 = 1048575;
                while (true) {
                    int[] iArr3 = this.f6593a;
                    if (i37 < i36) {
                        int i44 = i37 + 1;
                        int i45 = bArr6[i37];
                        if (i45 < 0) {
                            i44 = AbstractC0311p6.f(i45, bArr6, i44, d12);
                            i45 = d12.f6554a;
                        }
                        int i46 = i44;
                        i42 = i45;
                        int i47 = i42 >>> 3;
                        int i48 = this.f6596d;
                        int i49 = this.f6595c;
                        if (i47 > i38) {
                            i11 = (i47 < i49 || i47 > i48) ? -1 : q(i47, i39 / 3);
                        } else if (i47 < i49 || i47 > i48) {
                            i10 = -1;
                            i11 = -1;
                            if (i11 == i10) {
                                int i50 = i42 & 7;
                                int i51 = iArr3[i11 + 1];
                                int r6 = r(i51);
                                long j = i51 & i43;
                                if (r6 > 17) {
                                    Object obj6 = obj5;
                                    Unsafe unsafe6 = unsafe5;
                                    iArr = iArr3;
                                    if (r6 != 27) {
                                        obj2 = obj6;
                                        Unsafe unsafe7 = unsafe6;
                                        if (r6 > 49) {
                                            i22 = i46;
                                            i23 = i40;
                                            i25 = i41;
                                            bArr2 = bArr;
                                            i24 = i42;
                                            unsafe = unsafe7;
                                            d7 = d6;
                                            if (r6 != 50) {
                                                Unsafe unsafe8 = f6592l;
                                                long j6 = iArr[i11 + 2] & 1048575;
                                                switch (r6) {
                                                    case 51:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 1) {
                                                            unsafe8.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(AbstractC0311p6.i(bArr2, i33))));
                                                            i34 = i33 + 8;
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            if (i34 != i33) {
                                                                i9 = i8;
                                                                i12 = i34;
                                                                i13 = i31;
                                                                i39 = i32;
                                                                i41 = i25;
                                                                i40 = i23;
                                                                break;
                                                            } else {
                                                                bArr6 = bArr2;
                                                                i37 = i34;
                                                                i38 = i47;
                                                                obj5 = obj2;
                                                                d12 = d7;
                                                                i39 = i32;
                                                                i40 = i23;
                                                                unsafe5 = unsafe;
                                                                i43 = 1048575;
                                                                i36 = i7;
                                                                i42 = i31;
                                                                i41 = i25;
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                    case 52:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 5) {
                                                            unsafe8.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(AbstractC0311p6.b(bArr2, i33))));
                                                            i34 = i33 + 4;
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 53:
                                                    case 54:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 0) {
                                                            g6 = AbstractC0311p6.g(bArr2, i33, d7);
                                                            unsafe8.putObject(obj2, j, Long.valueOf(d7.f6555b));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i34 = g6;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 55:
                                                    case 62:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 0) {
                                                            i34 = AbstractC0311p6.e(bArr2, i33, d7);
                                                            unsafe8.putObject(obj2, j, Integer.valueOf(d7.f6554a));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 56:
                                                    case 65:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 1) {
                                                            unsafe8.putObject(obj2, j, Long.valueOf(AbstractC0311p6.i(bArr2, i33)));
                                                            i34 = i33 + 8;
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 57:
                                                    case RecognitionOptions.EAN_8 /* 64 */:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 5) {
                                                            unsafe8.putObject(obj2, j, Integer.valueOf(AbstractC0311p6.b(bArr2, i33)));
                                                            i34 = i33 + 4;
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 58:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        if (i50 == 0) {
                                                            g6 = AbstractC0311p6.g(bArr2, i33, d7);
                                                            unsafe8.putObject(obj2, j, Boolean.valueOf(d7.f6555b != 0));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i34 = g6;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 59:
                                                        i31 = i24;
                                                        i33 = i22;
                                                        if (i50 == 2) {
                                                            int e7 = AbstractC0311p6.e(bArr2, i33, d7);
                                                            int i52 = d7.f6554a;
                                                            if (i52 == 0) {
                                                                unsafe8.putObject(obj2, j, "");
                                                                i32 = i11;
                                                            } else {
                                                                if ((i51 & 536870912) != 0) {
                                                                    x0.f6680a.getClass();
                                                                    if (!C0816x.b(bArr2, e7, e7 + i52)) {
                                                                        throw P.a();
                                                                    }
                                                                }
                                                                i32 = i11;
                                                                unsafe8.putObject(obj2, j, new String(bArr2, e7, i52, O.f6573a));
                                                                e7 += i52;
                                                            }
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i34 = e7;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i32 = i11;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 60:
                                                        i31 = i24;
                                                        i35 = i22;
                                                        if (i50 == 2) {
                                                            Object w6 = w(obj2, i47, i11);
                                                            int h6 = AbstractC0311p6.h(w6, u(i11), bArr2, i35, i7, d7);
                                                            i33 = i35;
                                                            bArr2 = bArr2;
                                                            i(obj2, i47, w6, i11);
                                                            i34 = h6;
                                                            i32 = i11;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i33 = i35;
                                                        i32 = i11;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 61:
                                                        i31 = i24;
                                                        i35 = i22;
                                                        if (i50 == 2) {
                                                            a6 = AbstractC0311p6.a(bArr2, i35, d7);
                                                            unsafe8.putObject(obj2, j, d7.f6556c);
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i33 = i35;
                                                            i34 = a6;
                                                            i32 = i11;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i33 = i35;
                                                        i32 = i11;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 63:
                                                        i31 = i24;
                                                        i35 = i22;
                                                        if (i50 == 0) {
                                                            a6 = AbstractC0311p6.e(bArr2, i35, d7);
                                                            int i53 = d7.f6554a;
                                                            t(i11);
                                                            unsafe8.putObject(obj2, j, Integer.valueOf(i53));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i33 = i35;
                                                            i34 = a6;
                                                            i32 = i11;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i33 = i35;
                                                        i32 = i11;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 66:
                                                        i31 = i24;
                                                        i35 = i22;
                                                        if (i50 == 0) {
                                                            a6 = AbstractC0311p6.e(bArr2, i35, d7);
                                                            int i54 = d7.f6554a;
                                                            unsafe8.putObject(obj2, j, Integer.valueOf((i54 >>> 1) ^ (-(i54 & 1))));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i33 = i35;
                                                            i34 = a6;
                                                            i32 = i11;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        i33 = i35;
                                                        i32 = i11;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                    case 67:
                                                        i35 = i22;
                                                        if (i50 == 0) {
                                                            a6 = AbstractC0311p6.g(bArr2, i35, d7);
                                                            i31 = i24;
                                                            long j7 = d7.f6555b;
                                                            unsafe8.putObject(obj2, j, Long.valueOf((j7 >>> 1) ^ (-(j7 & 1))));
                                                            unsafe8.putInt(obj2, j6, i47);
                                                            i33 = i35;
                                                            i34 = a6;
                                                            i32 = i11;
                                                            if (i34 != i33) {
                                                            }
                                                        } else {
                                                            i31 = i24;
                                                            i33 = i35;
                                                            i32 = i11;
                                                            i34 = i33;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        break;
                                                    case 68:
                                                        if (i50 == 3) {
                                                            Object w7 = w(obj2, i47, i11);
                                                            int n6 = ((C0791d0) u(i11)).n(w7, bArr2, i22, i7, (i24 & (-8)) | 4, d7);
                                                            bArr2 = bArr2;
                                                            d7.f6556c = w7;
                                                            i(obj2, i47, w7, i11);
                                                            i33 = i22;
                                                            i31 = i24;
                                                            i32 = i11;
                                                            i34 = n6;
                                                            if (i34 != i33) {
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        i31 = i24;
                                                        i32 = i11;
                                                        i33 = i22;
                                                        i34 = i33;
                                                        if (i34 != i33) {
                                                        }
                                                        break;
                                                }
                                            } else {
                                                if (i50 == 2) {
                                                    Unsafe unsafe9 = f6592l;
                                                    int i55 = i11 / 3;
                                                    Object obj7 = this.f6594b[i55 + i55];
                                                    Object object = unsafe9.getObject(obj2, j);
                                                    if (!((Y) object).f6584H) {
                                                        Y y6 = Y.f6583L;
                                                        if (y6.isEmpty()) {
                                                            y2 = new Y();
                                                        } else {
                                                            ?? linkedHashMap = new LinkedHashMap(y6);
                                                            linkedHashMap.f6584H = true;
                                                            y2 = linkedHashMap;
                                                        }
                                                        Z.a(y2, object);
                                                        unsafe9.putObject(obj2, j, y2);
                                                    }
                                                    throw AbstractC0025m0.f(obj7);
                                                }
                                                i9 = i8;
                                                i13 = i24;
                                                i39 = i11;
                                                i41 = i25;
                                                i40 = i23;
                                                i12 = i22;
                                            }
                                        } else {
                                            long j8 = i51;
                                            Unsafe unsafe10 = f6592l;
                                            M m6 = (M) unsafe10.getObject(obj2, j);
                                            if (!((B) m6).f6551H) {
                                                int size = m6.size();
                                                m6 = m6.b(size != 0 ? size + size : 10);
                                                unsafe10.putObject(obj2, j, m6);
                                            }
                                            M m7 = m6;
                                            switch (r6) {
                                                case 18:
                                                case 35:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 1) {
                                                            if (m7 == null) {
                                                                Double.longBitsToDouble(AbstractC0311p6.i(bArr2, i27));
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i56 = d7.f6554a + e5;
                                                        if (e5 < i56) {
                                                            Double.longBitsToDouble(AbstractC0311p6.i(bArr2, e5));
                                                            throw null;
                                                        }
                                                        if (e5 != i56) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                            i9 = i8;
                                                            i12 = e5;
                                                            i13 = i26;
                                                            i39 = i11;
                                                            i41 = i25;
                                                            i40 = i23;
                                                            break;
                                                        } else {
                                                            bArr6 = bArr2;
                                                            i39 = i11;
                                                            i38 = i47;
                                                            i36 = i28;
                                                            d12 = d7;
                                                            i41 = i25;
                                                            unsafe5 = unsafe;
                                                            i43 = 1048575;
                                                            i37 = e5;
                                                            i42 = i26;
                                                            obj5 = obj2;
                                                            i40 = i23;
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                case 19:
                                                case 36:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 5) {
                                                            if (m7 == null) {
                                                                Float.intBitsToFloat(AbstractC0311p6.b(bArr2, i27));
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i57 = d7.f6554a + e5;
                                                        if (e5 < i57) {
                                                            Float.intBitsToFloat(AbstractC0311p6.b(bArr2, e5));
                                                            throw null;
                                                        }
                                                        if (e5 != i57) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 20:
                                                case 21:
                                                case 37:
                                                case 38:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.g(bArr2, i27, d7);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i58 = d7.f6554a + e5;
                                                        if (e5 < i58) {
                                                            AbstractC0311p6.g(bArr2, e5, d7);
                                                            throw null;
                                                        }
                                                        if (e5 != i58) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 22:
                                                case 29:
                                                case 39:
                                                case 43:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.e(bArr2, i27, d7);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i59 = d7.f6554a + e5;
                                                        if (e5 < i59) {
                                                            AbstractC0311p6.e(bArr2, e5, d7);
                                                            throw null;
                                                        }
                                                        if (e5 != i59) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 23:
                                                case RecognitionOptions.EAN_13 /* 32 */:
                                                case 40:
                                                case 46:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 1) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.i(bArr2, i27);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i60 = d7.f6554a + e5;
                                                        if (e5 < i60) {
                                                            AbstractC0311p6.i(bArr2, e5);
                                                            throw null;
                                                        }
                                                        if (e5 != i60) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 24:
                                                case 31:
                                                case 41:
                                                case 45:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 5) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.b(bArr2, i27);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i61 = d7.f6554a + e5;
                                                        if (e5 < i61) {
                                                            AbstractC0311p6.b(bArr2, e5);
                                                            throw null;
                                                        }
                                                        if (e5 != i61) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 25:
                                                case 42:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.g(bArr2, i27, d7);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr2, i27, d7);
                                                        int i62 = d7.f6554a + e5;
                                                        if (e5 < i62) {
                                                            AbstractC0311p6.g(bArr2, e5, d7);
                                                            throw null;
                                                        }
                                                        if (e5 != i62) {
                                                            throw P.c();
                                                        }
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 26:
                                                    bArr2 = bArr;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i27 = i46;
                                                    d7 = d6;
                                                    i25 = i41;
                                                    i28 = i7;
                                                    if (i50 == 2) {
                                                        if ((j8 & 536870912) == 0) {
                                                            e6 = AbstractC0311p6.e(bArr2, i27, d7);
                                                            int i63 = d7.f6554a;
                                                            if (i63 < 0) {
                                                                throw P.b();
                                                            }
                                                            if (i63 == 0) {
                                                                m7.add("");
                                                            } else {
                                                                m7.add(new String(bArr2, e6, i63, O.f6573a));
                                                                e6 += i63;
                                                            }
                                                            while (e6 < i28) {
                                                                int e8 = AbstractC0311p6.e(bArr2, e6, d7);
                                                                if (i26 == d7.f6554a) {
                                                                    e6 = AbstractC0311p6.e(bArr2, e8, d7);
                                                                    int i64 = d7.f6554a;
                                                                    if (i64 < 0) {
                                                                        throw P.b();
                                                                    }
                                                                    if (i64 == 0) {
                                                                        m7.add("");
                                                                    } else {
                                                                        m7.add(new String(bArr2, e6, i64, O.f6573a));
                                                                        e6 += i64;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            e6 = AbstractC0311p6.e(bArr2, i27, d7);
                                                            int i65 = d7.f6554a;
                                                            if (i65 < 0) {
                                                                throw P.b();
                                                            }
                                                            if (i65 == 0) {
                                                                m7.add("");
                                                            } else {
                                                                int i66 = e6 + i65;
                                                                x0.f6680a.getClass();
                                                                if (C0816x.b(bArr2, e6, i66)) {
                                                                    m7.add(new String(bArr2, e6, i65, O.f6573a));
                                                                    e6 = i66;
                                                                } else {
                                                                    throw P.a();
                                                                }
                                                            }
                                                            while (e6 < i28) {
                                                                int e9 = AbstractC0311p6.e(bArr2, e6, d7);
                                                                if (i26 == d7.f6554a) {
                                                                    e6 = AbstractC0311p6.e(bArr2, e9, d7);
                                                                    int i67 = d7.f6554a;
                                                                    if (i67 < 0) {
                                                                        throw P.b();
                                                                    }
                                                                    if (i67 == 0) {
                                                                        m7.add("");
                                                                    } else {
                                                                        int i68 = e6 + i67;
                                                                        x0.f6680a.getClass();
                                                                        if (C0816x.b(bArr2, e6, i68)) {
                                                                            m7.add(new String(bArr2, e6, i67, O.f6573a));
                                                                            e6 = i68;
                                                                        } else {
                                                                            throw P.a();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        e5 = e6;
                                                        if (e5 == i27) {
                                                        }
                                                    }
                                                    e5 = i27;
                                                    if (e5 == i27) {
                                                    }
                                                    break;
                                                case 27:
                                                    bArr5 = bArr;
                                                    i29 = i7;
                                                    d11 = d6;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i30 = i46;
                                                    i25 = i41;
                                                    if (i50 == 2) {
                                                        e6 = AbstractC0311p6.c(u(i11), i26, bArr5, i30, i29, m7, d11);
                                                        bArr2 = bArr5;
                                                        i27 = i30;
                                                        i26 = i26;
                                                        i28 = i29;
                                                        d7 = d11;
                                                        e5 = e6;
                                                        if (e5 == i27) {
                                                        }
                                                    }
                                                    bArr2 = bArr5;
                                                    i28 = i29;
                                                    i27 = i30;
                                                    d7 = d11;
                                                    e5 = i27;
                                                    if (e5 == i27) {
                                                    }
                                                    break;
                                                case 28:
                                                    bArr5 = bArr;
                                                    i29 = i7;
                                                    d11 = d6;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i30 = i46;
                                                    i25 = i41;
                                                    if (i50 == 2) {
                                                        int e10 = AbstractC0311p6.e(bArr5, i30, d11);
                                                        int i69 = d11.f6554a;
                                                        if (i69 >= 0) {
                                                            if (i69 > bArr5.length - e10) {
                                                                throw P.c();
                                                            }
                                                            if (i69 == 0) {
                                                                m7.add(G.f6563M);
                                                            } else {
                                                                m7.add(G.h(bArr5, e10, i69));
                                                                e10 += i69;
                                                            }
                                                            while (e10 < i29) {
                                                                int e11 = AbstractC0311p6.e(bArr5, e10, d11);
                                                                if (i26 == d11.f6554a) {
                                                                    e10 = AbstractC0311p6.e(bArr5, e11, d11);
                                                                    int i70 = d11.f6554a;
                                                                    if (i70 >= 0) {
                                                                        if (i70 > bArr5.length - e10) {
                                                                            throw P.c();
                                                                        }
                                                                        if (i70 == 0) {
                                                                            m7.add(G.f6563M);
                                                                        } else {
                                                                            m7.add(G.h(bArr5, e10, i70));
                                                                            e10 += i70;
                                                                        }
                                                                    } else {
                                                                        throw P.b();
                                                                    }
                                                                } else {
                                                                    e5 = e10;
                                                                    bArr2 = bArr5;
                                                                    i28 = i29;
                                                                    i27 = i30;
                                                                    d7 = d11;
                                                                    if (e5 == i27) {
                                                                    }
                                                                }
                                                            }
                                                            e5 = e10;
                                                            bArr2 = bArr5;
                                                            i28 = i29;
                                                            i27 = i30;
                                                            d7 = d11;
                                                            if (e5 == i27) {
                                                            }
                                                        } else {
                                                            throw P.b();
                                                        }
                                                    }
                                                    bArr2 = bArr5;
                                                    i28 = i29;
                                                    i27 = i30;
                                                    d7 = d11;
                                                    e5 = i27;
                                                    if (e5 == i27) {
                                                    }
                                                    break;
                                                case 30:
                                                case 44:
                                                    bArr5 = bArr;
                                                    i29 = i7;
                                                    d11 = d6;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i30 = i46;
                                                    i25 = i41;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.e(bArr5, i30, d11);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr5, i30, d11);
                                                        int i71 = d11.f6554a + e5;
                                                        if (e5 < i71) {
                                                            AbstractC0311p6.e(bArr5, e5, d11);
                                                            throw null;
                                                        }
                                                        if (e5 == i71) {
                                                            t(i11);
                                                            Class cls = l0.f6642a;
                                                            bArr2 = bArr5;
                                                            i28 = i29;
                                                            i27 = i30;
                                                            d7 = d11;
                                                            if (e5 == i27) {
                                                            }
                                                        } else {
                                                            throw P.c();
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 33:
                                                case 47:
                                                    bArr5 = bArr;
                                                    i29 = i7;
                                                    d11 = d6;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i30 = i46;
                                                    i25 = i41;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.e(bArr5, i30, d11);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr5, i30, d11);
                                                        int i72 = d11.f6554a + e5;
                                                        if (e5 < i72) {
                                                            AbstractC0311p6.e(bArr5, e5, d11);
                                                            throw null;
                                                        }
                                                        if (e5 != i72) {
                                                            throw P.c();
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                case 34:
                                                case 48:
                                                    bArr5 = bArr;
                                                    i29 = i7;
                                                    d11 = d6;
                                                    i23 = i40;
                                                    unsafe = unsafe7;
                                                    i26 = i42;
                                                    i30 = i46;
                                                    i25 = i41;
                                                    if (i50 != 2) {
                                                        if (i50 == 0) {
                                                            if (m7 == null) {
                                                                AbstractC0311p6.g(bArr5, i30, d11);
                                                                throw null;
                                                            }
                                                            throw new ClassCastException();
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    } else if (m7 == null) {
                                                        e5 = AbstractC0311p6.e(bArr5, i30, d11);
                                                        int i73 = d11.f6554a + e5;
                                                        if (e5 < i73) {
                                                            AbstractC0311p6.g(bArr5, e5, d11);
                                                            throw null;
                                                        }
                                                        if (e5 != i73) {
                                                            throw P.c();
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        throw new ClassCastException();
                                                    }
                                                    break;
                                                default:
                                                    if (i50 == 3) {
                                                        k0 u6 = u(i11);
                                                        int i74 = (i42 & (-8)) | 4;
                                                        L c6 = u6.c();
                                                        C0791d0 c0791d0 = (C0791d0) u6;
                                                        i29 = i7;
                                                        d11 = d6;
                                                        i23 = i40;
                                                        i26 = i42;
                                                        int i75 = i46;
                                                        i25 = i41;
                                                        bArr5 = bArr;
                                                        int n7 = c0791d0.n(c6, bArr5, i75, i29, i74, d11);
                                                        d11.f6556c = c6;
                                                        u6.d(c6);
                                                        d11.f6556c = c6;
                                                        m7.add(c6);
                                                        e5 = n7;
                                                        while (true) {
                                                            if (e5 < i29) {
                                                                int i76 = i75;
                                                                int e12 = AbstractC0311p6.e(bArr5, e5, d11);
                                                                C0791d0 c0791d02 = c0791d0;
                                                                if (i26 == d11.f6554a) {
                                                                    L c7 = u6.c();
                                                                    c0791d0 = c0791d02;
                                                                    int n8 = c0791d0.n(c7, bArr5, e12, i29, i74, d11);
                                                                    d11.f6556c = c7;
                                                                    u6.d(c7);
                                                                    d11.f6556c = c7;
                                                                    m7.add(c7);
                                                                    e5 = n8;
                                                                    i75 = i76;
                                                                    unsafe7 = unsafe7;
                                                                } else {
                                                                    unsafe = unsafe7;
                                                                    i30 = i76;
                                                                }
                                                            } else {
                                                                unsafe = unsafe7;
                                                                i30 = i75;
                                                            }
                                                        }
                                                        bArr2 = bArr5;
                                                        i28 = i29;
                                                        i27 = i30;
                                                        d7 = d11;
                                                        if (e5 == i27) {
                                                        }
                                                    } else {
                                                        i23 = i40;
                                                        unsafe = unsafe7;
                                                        i26 = i42;
                                                        i25 = i41;
                                                        bArr2 = bArr;
                                                        i28 = i7;
                                                        d7 = d6;
                                                        i27 = i46;
                                                        e5 = i27;
                                                        if (e5 == i27) {
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    } else if (i50 == 2) {
                                        M m8 = (M) unsafe6.getObject(obj6, j);
                                        if (!((B) m8).f6551H) {
                                            int size2 = m8.size();
                                            m8 = m8.b(size2 != 0 ? size2 + size2 : 10);
                                            unsafe6.putObject(obj6, j, m8);
                                        }
                                        M m9 = m8;
                                        bArr6 = bArr;
                                        i36 = i7;
                                        i37 = AbstractC0311p6.c(u(i11), i42, bArr6, i46, i36, m9, d6);
                                        d12 = d6;
                                        i39 = i11;
                                        i38 = i47;
                                        unsafe5 = unsafe6;
                                        i43 = 1048575;
                                        i42 = i42;
                                        obj5 = obj;
                                    } else {
                                        obj2 = obj6;
                                        i22 = i46;
                                        i23 = i40;
                                        unsafe = unsafe6;
                                        i24 = i42;
                                        bArr2 = bArr;
                                        d7 = d6;
                                        i25 = i41;
                                        i9 = i8;
                                        i13 = i24;
                                        i39 = i11;
                                        i41 = i25;
                                        i40 = i23;
                                        i12 = i22;
                                    }
                                } else {
                                    int i77 = iArr3[i11 + 2];
                                    int i78 = 1 << (i77 >>> 20);
                                    int i79 = i77 & i43;
                                    if (i79 != i40) {
                                        int i80 = i43;
                                        i14 = i51;
                                        if (i40 != i80) {
                                            unsafe5.putInt(obj5, i40, i41);
                                            i80 = 1048575;
                                        }
                                        i15 = i79 == i80 ? 0 : unsafe5.getInt(obj5, i79);
                                        i16 = i79;
                                    } else {
                                        i14 = i51;
                                        i15 = i41;
                                        i16 = i40;
                                    }
                                    switch (r6) {
                                        case 0:
                                            bArr4 = bArr;
                                            i21 = i46;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            d9 = d6;
                                            unsafe3 = unsafe5;
                                            i19 = i42;
                                            if (i50 == 1) {
                                                w0.f6675c.d(obj5, j, Double.longBitsToDouble(AbstractC0311p6.i(bArr4, i21)));
                                                i37 = i21 + 8;
                                                obj5 = obj5;
                                                unsafe5 = unsafe3;
                                                i41 = i15 | i78;
                                                break;
                                            }
                                            obj4 = obj5;
                                            i9 = i8;
                                            bArr2 = bArr4;
                                            i12 = i21;
                                            d7 = d9;
                                            unsafe = unsafe3;
                                            i13 = i19;
                                            i41 = i15;
                                            i40 = i18;
                                            obj2 = obj4;
                                            iArr = iArr2;
                                            i39 = i11;
                                            break;
                                        case 1:
                                            bArr4 = bArr;
                                            i21 = i46;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            d9 = d6;
                                            unsafe3 = unsafe5;
                                            i19 = i42;
                                            if (i50 == 5) {
                                                w0.f6675c.e(obj5, j, Float.intBitsToFloat(AbstractC0311p6.b(bArr4, i21)));
                                                i37 = i21 + 4;
                                                i41 = i15 | i78;
                                                unsafe5 = unsafe3;
                                                break;
                                            }
                                            obj4 = obj5;
                                            i9 = i8;
                                            bArr2 = bArr4;
                                            i12 = i21;
                                            d7 = d9;
                                            unsafe = unsafe3;
                                            i13 = i19;
                                            i41 = i15;
                                            i40 = i18;
                                            obj2 = obj4;
                                            iArr = iArr2;
                                            i39 = i11;
                                            break;
                                        case 2:
                                        case 3:
                                            bArr4 = bArr;
                                            i21 = i46;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            d9 = d6;
                                            i19 = i42;
                                            if (i50 == 0) {
                                                int g7 = AbstractC0311p6.g(bArr4, i21, d9);
                                                unsafe5.putLong(obj5, j, d9.f6555b);
                                                i41 = i15 | i78;
                                                unsafe5 = unsafe5;
                                                i40 = i18;
                                                i36 = i7;
                                                bArr6 = bArr4;
                                                i37 = g7;
                                                break;
                                            }
                                            unsafe3 = unsafe5;
                                            obj4 = obj5;
                                            i9 = i8;
                                            bArr2 = bArr4;
                                            i12 = i21;
                                            d7 = d9;
                                            unsafe = unsafe3;
                                            i13 = i19;
                                            i41 = i15;
                                            i40 = i18;
                                            obj2 = obj4;
                                            iArr = iArr2;
                                            i39 = i11;
                                            break;
                                        case 4:
                                        case 11:
                                            bArr4 = bArr;
                                            i21 = i46;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            d9 = d6;
                                            i19 = i42;
                                            if (i50 != 0) {
                                                unsafe3 = unsafe5;
                                                obj4 = obj5;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                int e13 = AbstractC0311p6.e(bArr4, i21, d9);
                                                unsafe5.putInt(obj5, j, d9.f6554a);
                                                i41 = i15 | i78;
                                                i40 = i18;
                                                i37 = e13;
                                                bArr6 = bArr4;
                                                i39 = i11;
                                                i38 = i47;
                                                d12 = d9;
                                                i42 = i19;
                                                i43 = 1048575;
                                                i36 = i7;
                                            }
                                        case 5:
                                        case 14:
                                            Unsafe unsafe11 = unsafe5;
                                            Object obj8 = obj5;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            i19 = i42;
                                            if (i50 != 1) {
                                                d9 = d6;
                                                obj5 = obj8;
                                                bArr4 = bArr;
                                                unsafe5 = unsafe11;
                                                i21 = i46;
                                                unsafe3 = unsafe5;
                                                obj4 = obj5;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                bArr4 = bArr;
                                                unsafe5 = unsafe11;
                                                d9 = d6;
                                                obj5 = obj8;
                                                unsafe5.putLong(obj5, j, AbstractC0311p6.i(bArr, i46));
                                                i37 = i46 + 8;
                                                i41 = i15 | i78;
                                                break;
                                            }
                                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 13:
                                            i17 = i46;
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            bArr3 = bArr;
                                            d8 = d6;
                                            i19 = i42;
                                            if (i50 != 5) {
                                                Object obj9 = obj3;
                                                bArr4 = bArr3;
                                                obj4 = obj9;
                                                d9 = d8;
                                                unsafe3 = unsafe2;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                unsafe2.putInt(obj3, j, AbstractC0311p6.b(bArr3, i17));
                                                i37 = i17 + 4;
                                                i41 = i15 | i78;
                                                Object obj10 = obj3;
                                                d12 = d8;
                                                obj5 = obj10;
                                                i36 = i7;
                                                bArr6 = bArr3;
                                                unsafe5 = unsafe2;
                                                i39 = i11;
                                                i38 = i47;
                                                i42 = i19;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            i17 = i46;
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            bArr3 = bArr;
                                            d8 = d6;
                                            i19 = i42;
                                            if (i50 != 0) {
                                                Object obj92 = obj3;
                                                bArr4 = bArr3;
                                                obj4 = obj92;
                                                d9 = d8;
                                                unsafe3 = unsafe2;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                i37 = AbstractC0311p6.g(bArr3, i17, d8);
                                                w0.f6675c.c(obj3, j, d8.f6555b != 0);
                                                i41 = i15 | i78;
                                                Object obj102 = obj3;
                                                d12 = d8;
                                                obj5 = obj102;
                                                i36 = i7;
                                                bArr6 = bArr3;
                                                unsafe5 = unsafe2;
                                                i39 = i11;
                                                i38 = i47;
                                                i42 = i19;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case 8:
                                            i17 = i46;
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            bArr3 = bArr;
                                            d8 = d6;
                                            if (i50 != 2) {
                                                i19 = i42;
                                                Object obj922 = obj3;
                                                bArr4 = bArr3;
                                                obj4 = obj922;
                                                d9 = d8;
                                                unsafe3 = unsafe2;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                if ((i14 & 536870912) != 0) {
                                                    int e14 = AbstractC0311p6.e(bArr3, i17, d8);
                                                    int i81 = d8.f6554a;
                                                    if (i81 < 0) {
                                                        throw P.b();
                                                    }
                                                    if (i81 == 0) {
                                                        d8.f6556c = "";
                                                        i37 = e14;
                                                        i19 = i42;
                                                    } else {
                                                        C0816x c0816x = x0.f6680a;
                                                        int length = bArr3.length;
                                                        if ((((length - e14) - i81) | e14 | i81) >= 0) {
                                                            int i82 = e14 + i81;
                                                            char[] cArr = new char[i81];
                                                            int i83 = 0;
                                                            while (e14 < i82) {
                                                                byte b7 = bArr3[e14];
                                                                if (b7 >= 0) {
                                                                    e14++;
                                                                    cArr[i83] = (char) b7;
                                                                    i83++;
                                                                } else {
                                                                    while (e14 < i82) {
                                                                        int i84 = e14 + 1;
                                                                        int i85 = e14;
                                                                        byte b8 = bArr3[i85];
                                                                        if (b8 >= 0) {
                                                                            int i86 = i83 + 1;
                                                                            cArr[i83] = (char) b8;
                                                                            e14 = i84;
                                                                            while (true) {
                                                                                i83 = i86;
                                                                                if (e14 < i82 && (b6 = bArr3[e14]) >= 0) {
                                                                                    e14++;
                                                                                    i86 = i83 + 1;
                                                                                    cArr[i83] = (char) b6;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            int i87 = i42;
                                                                            if (b8 >= -32) {
                                                                                i20 = i82;
                                                                                if (b8 < -16) {
                                                                                    if (i84 < i20 - 1) {
                                                                                        int i88 = i85 + 2;
                                                                                        byte b9 = bArr3[i84];
                                                                                        int i89 = i85 + 3;
                                                                                        byte b10 = bArr3[i88];
                                                                                        int i90 = i83 + 1;
                                                                                        if (!AbstractC0330r6.a(b9)) {
                                                                                            if (b8 == -32) {
                                                                                                if (b9 < -96) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    b8 = -32;
                                                                                                }
                                                                                            }
                                                                                            if (b8 == -19) {
                                                                                                if (b9 >= -96) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    b8 = -19;
                                                                                                }
                                                                                            }
                                                                                            if (AbstractC0330r6.a(b10)) {
                                                                                                break;
                                                                                            } else {
                                                                                                cArr[i83] = (char) (((b8 & 15) << 12) | ((b9 & 63) << 6) | (b10 & 63));
                                                                                                e14 = i89;
                                                                                                i42 = i87;
                                                                                                i82 = i20;
                                                                                                i83 = i90;
                                                                                            }
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        throw P.a();
                                                                                    }
                                                                                } else if (i84 < i20 - 2) {
                                                                                    byte b11 = bArr3[i84];
                                                                                    int i91 = i85 + 3;
                                                                                    byte b12 = bArr3[i85 + 2];
                                                                                    int i92 = i85 + 4;
                                                                                    byte b13 = bArr3[i91];
                                                                                    if (AbstractC0330r6.a(b11)) {
                                                                                        break;
                                                                                    } else if ((((b11 + 112) + (b8 << 28)) >> 30) == 0 && !AbstractC0330r6.a(b12) && !AbstractC0330r6.a(b13)) {
                                                                                        int i93 = ((b8 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
                                                                                        cArr[i83] = (char) ((i93 >>> 10) + 55232);
                                                                                        cArr[i83 + 1] = (char) ((i93 & 1023) + 56320);
                                                                                        i83 += 2;
                                                                                        e14 = i92;
                                                                                    }
                                                                                } else {
                                                                                    throw P.a();
                                                                                }
                                                                            } else if (i84 < i82) {
                                                                                int i94 = i85 + 2;
                                                                                byte b14 = bArr3[i84];
                                                                                int i95 = i83 + 1;
                                                                                i20 = i82;
                                                                                if (b8 >= -62 && !AbstractC0330r6.a(b14)) {
                                                                                    cArr[i83] = (char) (((b8 & 31) << 6) | (b14 & 63));
                                                                                    e14 = i94;
                                                                                    i83 = i95;
                                                                                }
                                                                            } else {
                                                                                throw P.a();
                                                                            }
                                                                            i42 = i87;
                                                                            i82 = i20;
                                                                        }
                                                                    }
                                                                    i19 = i42;
                                                                    d8.f6556c = new String(cArr, 0, i83);
                                                                    i37 = i82;
                                                                }
                                                            }
                                                            while (e14 < i82) {
                                                            }
                                                            i19 = i42;
                                                            d8.f6556c = new String(cArr, 0, i83);
                                                            i37 = i82;
                                                        } else {
                                                            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(e14), Integer.valueOf(i81)));
                                                        }
                                                    }
                                                } else {
                                                    i19 = i42;
                                                    int e15 = AbstractC0311p6.e(bArr3, i17, d8);
                                                    int i96 = d8.f6554a;
                                                    if (i96 < 0) {
                                                        throw P.b();
                                                    }
                                                    if (i96 == 0) {
                                                        d8.f6556c = "";
                                                    } else {
                                                        d8.f6556c = new String(bArr3, e15, i96, O.f6573a);
                                                        e15 += i96;
                                                    }
                                                    i37 = e15;
                                                }
                                                unsafe2.putObject(obj3, j, d8.f6556c);
                                                i41 = i15 | i78;
                                                Object obj1022 = obj3;
                                                d12 = d8;
                                                obj5 = obj1022;
                                                i36 = i7;
                                                bArr6 = bArr3;
                                                unsafe5 = unsafe2;
                                                i39 = i11;
                                                i38 = i47;
                                                i42 = i19;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                            break;
                                        case 9:
                                            Object obj11 = obj5;
                                            Unsafe unsafe12 = unsafe5;
                                            i17 = i46;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            if (i50 != 2) {
                                                bArr4 = bArr;
                                                obj4 = obj11;
                                                d9 = d6;
                                                unsafe3 = unsafe12;
                                                i19 = i42;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                Object v6 = v(i11, obj11);
                                                i36 = i7;
                                                i37 = AbstractC0311p6.h(v6, u(i11), bArr, i17, i36, d6);
                                                h(obj11, i11, v6);
                                                i41 = i15 | i78;
                                                d12 = d6;
                                                obj5 = obj11;
                                                bArr6 = bArr;
                                                unsafe5 = unsafe12;
                                                i39 = i11;
                                                i38 = i47;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case 10:
                                            Object obj12 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj12;
                                            bArr4 = bArr;
                                            i17 = i46;
                                            d10 = d6;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            if (i50 != 2) {
                                                unsafe3 = unsafe4;
                                                d9 = d10;
                                                i19 = i42;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                i37 = AbstractC0311p6.a(bArr4, i17, d10);
                                                unsafe4.putObject(obj4, j, d10.f6556c);
                                                i41 = i15 | i78;
                                                Unsafe unsafe13 = unsafe4;
                                                obj5 = obj4;
                                                unsafe5 = unsafe13;
                                                i36 = i7;
                                                bArr6 = bArr4;
                                                d12 = d10;
                                                i39 = i11;
                                                i38 = i47;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case 12:
                                            Object obj13 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj13;
                                            bArr4 = bArr;
                                            i17 = i46;
                                            d10 = d6;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            if (i50 != 0) {
                                                unsafe3 = unsafe4;
                                                d9 = d10;
                                                i19 = i42;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                i37 = AbstractC0311p6.e(bArr4, i17, d10);
                                                int i97 = d10.f6554a;
                                                t(i11);
                                                unsafe4.putInt(obj4, j, i97);
                                                i41 = i15 | i78;
                                                Unsafe unsafe132 = unsafe4;
                                                obj5 = obj4;
                                                unsafe5 = unsafe132;
                                                i36 = i7;
                                                bArr6 = bArr4;
                                                d12 = d10;
                                                i39 = i11;
                                                i38 = i47;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case 15:
                                            Object obj14 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj14;
                                            bArr4 = bArr;
                                            i17 = i46;
                                            d10 = d6;
                                            iArr2 = iArr3;
                                            i18 = i16;
                                            if (i50 != 0) {
                                                unsafe3 = unsafe4;
                                                d9 = d10;
                                                i19 = i42;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                i37 = AbstractC0311p6.e(bArr4, i17, d10);
                                                int i98 = d10.f6554a;
                                                unsafe4.putInt(obj4, j, (i98 >>> 1) ^ (-(i98 & 1)));
                                                i41 = i15 | i78;
                                                Unsafe unsafe1322 = unsafe4;
                                                obj5 = obj4;
                                                unsafe5 = unsafe1322;
                                                i36 = i7;
                                                bArr6 = bArr4;
                                                d12 = d10;
                                                i39 = i11;
                                                i38 = i47;
                                                i43 = 1048575;
                                                i40 = i18;
                                            }
                                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                                            bArr4 = bArr;
                                            i17 = i46;
                                            if (i50 != 0) {
                                                Object obj15 = obj5;
                                                Unsafe unsafe14 = unsafe5;
                                                obj4 = obj15;
                                                iArr2 = iArr3;
                                                i18 = i16;
                                                i19 = i42;
                                                unsafe3 = unsafe14;
                                                d9 = d6;
                                                i21 = i17;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                int g8 = AbstractC0311p6.g(bArr4, i17, d6);
                                                long j9 = d6.f6555b;
                                                unsafe5.putLong(obj5, j, (-(j9 & 1)) ^ (j9 >>> 1));
                                                obj5 = obj5;
                                                unsafe5 = unsafe5;
                                                int i99 = i16;
                                                i41 = i15 | i78;
                                                bArr6 = bArr4;
                                                d12 = d6;
                                                i40 = i99;
                                                i36 = i7;
                                                i37 = g8;
                                                break;
                                            }
                                        default:
                                            if (i50 != 3) {
                                                bArr4 = bArr;
                                                i21 = i46;
                                                iArr2 = iArr3;
                                                i18 = i16;
                                                i19 = i42;
                                                d9 = d6;
                                                unsafe3 = unsafe5;
                                                obj4 = obj5;
                                                i9 = i8;
                                                bArr2 = bArr4;
                                                i12 = i21;
                                                d7 = d9;
                                                unsafe = unsafe3;
                                                i13 = i19;
                                                i41 = i15;
                                                i40 = i18;
                                                obj2 = obj4;
                                                iArr = iArr2;
                                                i39 = i11;
                                                break;
                                            } else {
                                                Object v7 = v(i11, obj5);
                                                int n9 = ((C0791d0) u(i11)).n(v7, bArr, i46, i7, (i47 << 3) | 4, d6);
                                                d6.f6556c = v7;
                                                h(obj5, i11, v7);
                                                i37 = n9;
                                                bArr6 = bArr;
                                                d12 = d6;
                                                i40 = i16;
                                                i41 = i15 | i78;
                                                i36 = i7;
                                                break;
                                            }
                                    }
                                }
                            } else {
                                bArr2 = bArr;
                                i9 = i8;
                                unsafe = unsafe5;
                                i39 = 0;
                                i12 = i46;
                                iArr = iArr3;
                                obj2 = obj5;
                                i13 = i42;
                                d7 = d12;
                            }
                            if (i13 == i9 || i9 == 0) {
                                L l4 = (L) obj2;
                                n0Var = l4.zzc;
                                if (n0Var == n0.f6648e) {
                                    n0Var = n0.a();
                                    l4.zzc = n0Var;
                                }
                                int i100 = i13;
                                int d13 = AbstractC0311p6.d(i100, bArr2, i12, i7, n0Var, d7);
                                d12 = d6;
                                i42 = i100;
                                i36 = i7;
                                i38 = i47;
                                obj5 = obj2;
                                unsafe5 = unsafe;
                                i43 = 1048575;
                                i37 = d13;
                                bArr6 = bArr;
                            } else {
                                i36 = i7;
                                i42 = i13;
                                i37 = i12;
                                unsafe5 = unsafe;
                            }
                        } else {
                            i11 = q(i47, 0);
                        }
                        i10 = -1;
                        if (i11 == i10) {
                        }
                        if (i13 == i9) {
                        }
                        L l42 = (L) obj2;
                        n0Var = l42.zzc;
                        if (n0Var == n0.f6648e) {
                        }
                        int i1002 = i13;
                        int d132 = AbstractC0311p6.d(i1002, bArr2, i12, i7, n0Var, d7);
                        d12 = d6;
                        i42 = i1002;
                        i36 = i7;
                        i38 = i47;
                        obj5 = obj2;
                        unsafe5 = unsafe;
                        i43 = 1048575;
                        i37 = d132;
                        bArr6 = bArr;
                    } else {
                        i9 = i8;
                        iArr = iArr3;
                        obj2 = obj5;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj5)));
        }
    }

    public final int q(int i6, int i7) {
        int[] iArr = this.f6593a;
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

    public final int s(int i6) {
        return this.f6593a[i6 + 1];
    }

    public final void t(int i6) {
        int i7 = i6 / 3;
        if (this.f6594b[i7 + i7 + 1] == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public final k0 u(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        Object[] objArr = this.f6594b;
        k0 k0Var = (k0) objArr[i8];
        if (k0Var != null) {
            return k0Var;
        }
        k0 a6 = C0799h0.f6619c.a((Class) objArr[i8 + 1]);
        objArr[i8] = a6;
        return a6;
    }

    public final Object v(int i6, Object obj) {
        k0 u6 = u(i6);
        int s6 = s(i6) & 1048575;
        if (!k(i6, obj)) {
            return u6.c();
        }
        Object object = f6592l.getObject(obj, s6);
        if (l(object)) {
            return object;
        }
        L c6 = u6.c();
        if (object != null) {
            u6.g(c6, object);
        }
        return c6;
    }

    public final Object w(Object obj, int i6, int i7) {
        k0 u6 = u(i7);
        if (!m(obj, i6, i7)) {
            return u6.c();
        }
        Object object = f6592l.getObject(obj, s(i7) & 1048575);
        if (l(object)) {
            return object;
        }
        L c6 = u6.c();
        if (object != null) {
            u6.g(c6, object);
        }
        return c6;
    }

    public final void y(Object obj, int i6, Object obj2) {
        if (!k(i6, obj2)) {
            return;
        }
        int s6 = s(i6) & 1048575;
        Unsafe unsafe = f6592l;
        long j = s6;
        Object object = unsafe.getObject(obj2, j);
        if (object != null) {
            k0 u6 = u(i6);
            if (!k(i6, obj)) {
                if (!l(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    L c6 = u6.c();
                    u6.g(c6, object);
                    unsafe.putObject(obj, j, c6);
                }
                A(i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!l(object2)) {
                L c7 = u6.c();
                u6.g(c7, object2);
                unsafe.putObject(obj, j, c7);
                object2 = c7;
            }
            u6.g(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f6593a[i6] + " is present but null: " + obj2.toString());
    }

    public final void z(Object obj, int i6, Object obj2) {
        int[] iArr = this.f6593a;
        int i7 = iArr[i6];
        if (!m(obj2, i7, i6)) {
            return;
        }
        int s6 = s(i6) & 1048575;
        Unsafe unsafe = f6592l;
        long j = s6;
        Object object = unsafe.getObject(obj2, j);
        if (object != null) {
            k0 u6 = u(i6);
            if (!m(obj, i7, i6)) {
                if (!l(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    L c6 = u6.c();
                    u6.g(c6, object);
                    unsafe.putObject(obj, j, c6);
                }
                w0.h(i7, iArr[i6 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!l(object2)) {
                L c7 = u6.c();
                u6.g(c7, object2);
                unsafe.putObject(obj, j, c7);
                object2 = c7;
            }
            u6.g(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2.toString());
    }
}
