package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q1<T> implements InterfaceC2263g2<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f19163l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Unsafe f19164m = C2357z2.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f19165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f19166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N1 f19169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f19171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC2322s2 f19174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V0 f19175k;

    private Q1(int[] iArr, Object[] objArr, int i10, int i11, N1 n10, boolean z10, int[] iArr2, int i12, int i13, T1 t10, C2356z1 c2356z1, AbstractC2322s2 abstractC2322s2, V0 v10, I1 i14) {
        this.f19165a = iArr;
        this.f19166b = objArr;
        this.f19167c = i10;
        this.f19168d = i11;
        boolean z11 = false;
        if (v10 != null && (n10 instanceof AbstractC2257f1)) {
            z11 = true;
        }
        this.f19170f = z11;
        this.f19171g = iArr2;
        this.f19172h = i12;
        this.f19173i = i13;
        this.f19174j = abstractC2322s2;
        this.f19175k = v10;
        this.f19169e = n10;
    }

    public static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbM = B.l.m("Field ", str, " for ", name, " not found. Known fields are ");
            sbM.append(string);
            throw new RuntimeException(sbM.toString());
        }
    }

    public static boolean q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2272i1) {
            return ((AbstractC2272i1) obj).n();
        }
        return true;
    }

    public static C2327t2 t(Object obj) {
        AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) obj;
        C2327t2 c2327t2 = abstractC2272i1.zzc;
        if (c2327t2 != C2327t2.f19323f) {
            return c2327t2;
        }
        C2327t2 c2327t2C = C2327t2.c();
        abstractC2272i1.zzc = c2327t2C;
        return c2327t2C;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0395  */
    /* JADX WARN: Code duplicated, block: B:188:0x039d  */
    public static Q1 u(K1 k10, T1 t10, C2356z1 c2356z1, C2332u2 c2332u2, W0 w10, I1 i10) {
        int i11;
        int iCharAt;
        int iCharAt2;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int i31;
        Field fieldE;
        int i32;
        char cCharAt9;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldE2;
        int i38;
        Object obj2;
        Field fieldE3;
        int i39;
        char cCharAt10;
        int i40;
        char cCharAt11;
        int i41;
        char cCharAt12;
        int i42;
        char cCharAt13;
        if (!(k10 instanceof X1)) {
            throw null;
        }
        X1 x10 = (X1) k10;
        String strA = x10.a();
        int length = strA.length();
        char c10 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i43 = 1;
            while (true) {
                i11 = i43 + 1;
                if (strA.charAt(i43) < 55296) {
                    break;
                }
                i43 = i11;
            }
        } else {
            i11 = 1;
        }
        int i44 = i11 + 1;
        int iCharAt3 = strA.charAt(i11);
        if (iCharAt3 >= 55296) {
            int i45 = iCharAt3 & 8191;
            int i46 = 13;
            while (true) {
                i42 = i44 + 1;
                cCharAt13 = strA.charAt(i44);
                if (cCharAt13 < 55296) {
                    break;
                }
                i45 |= (cCharAt13 & 8191) << i46;
                i46 += 13;
                i44 = i42;
            }
            iCharAt3 = i45 | (cCharAt13 << i46);
            i44 = i42;
        }
        if (iCharAt3 == 0) {
            i14 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
            iArr = f19163l;
            i16 = 0;
        } else {
            int i47 = i44 + 1;
            int iCharAt4 = strA.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i24 = i47 + 1;
                    cCharAt8 = strA.charAt(i47);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt8 & 8191) << i49;
                    i49 += 13;
                    i47 = i24;
                }
                iCharAt4 = i48 | (cCharAt8 << i49);
                i47 = i24;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strA.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i23 = i50 + 1;
                    cCharAt7 = strA.charAt(i50);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt7 & 8191) << i52;
                    i52 += 13;
                    i50 = i23;
                }
                iCharAt5 = i51 | (cCharAt7 << i52);
                i50 = i23;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strA.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i22 = i53 + 1;
                    cCharAt6 = strA.charAt(i53);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i22;
                }
                iCharAt6 = i54 | (cCharAt6 << i55);
                i53 = i22;
            }
            int i56 = i53 + 1;
            int iCharAt7 = strA.charAt(i53);
            if (iCharAt7 >= 55296) {
                int i57 = iCharAt7 & 8191;
                int i58 = 13;
                while (true) {
                    i21 = i56 + 1;
                    cCharAt5 = strA.charAt(i56);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i21;
                }
                iCharAt7 = i57 | (cCharAt5 << i58);
                i56 = i21;
            }
            int i59 = i56 + 1;
            iCharAt = strA.charAt(i56);
            if (iCharAt >= 55296) {
                int i60 = iCharAt & 8191;
                int i61 = 13;
                while (true) {
                    i20 = i59 + 1;
                    cCharAt4 = strA.charAt(i59);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i20;
                }
                iCharAt = i60 | (cCharAt4 << i61);
                i59 = i20;
            }
            int i62 = i59 + 1;
            iCharAt2 = strA.charAt(i59);
            if (iCharAt2 >= 55296) {
                int i63 = iCharAt2 & 8191;
                int i64 = 13;
                while (true) {
                    i19 = i62 + 1;
                    cCharAt3 = strA.charAt(i62);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt3 & 8191) << i64;
                    i64 += 13;
                    i62 = i19;
                }
                iCharAt2 = i63 | (cCharAt3 << i64);
                i62 = i19;
            }
            int i65 = i62 + 1;
            int iCharAt8 = strA.charAt(i62);
            if (iCharAt8 >= 55296) {
                int i66 = iCharAt8 & 8191;
                int i67 = 13;
                while (true) {
                    i18 = i65 + 1;
                    cCharAt2 = strA.charAt(i65);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt2 & 8191) << i67;
                    i67 += 13;
                    i65 = i18;
                }
                iCharAt8 = i66 | (cCharAt2 << i67);
                i65 = i18;
            }
            int i68 = i65 + 1;
            int iCharAt9 = strA.charAt(i65);
            if (iCharAt9 >= 55296) {
                int i69 = iCharAt9 & 8191;
                int i70 = 13;
                while (true) {
                    i17 = i68 + 1;
                    cCharAt = strA.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i70;
                    i70 += 13;
                    i68 = i17;
                }
                iCharAt9 = i69 | (cCharAt << i70);
                i68 = i17;
            }
            int i71 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i12 = iCharAt6;
            i13 = iCharAt9;
            i14 = i71;
            iArr = iArr2;
            i15 = iCharAt7;
            i16 = iCharAt4;
            i44 = i68;
        }
        Unsafe unsafe = f19164m;
        Object[] objArrB = x10.b();
        Class<?> cls = x10.zza().getClass();
        int i72 = i13 + iCharAt2;
        int i73 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i73];
        int i74 = i13;
        int i75 = i72;
        int i76 = 0;
        int i77 = 0;
        while (i44 < length) {
            int i78 = i44 + 1;
            int iCharAt10 = strA.charAt(i44);
            if (iCharAt10 >= c10) {
                int i79 = iCharAt10 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i41 = i80 + 1;
                    cCharAt12 = strA.charAt(i80);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i79 |= (cCharAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i41;
                }
                iCharAt10 = i79 | (cCharAt12 << i81);
                i25 = i41;
            } else {
                i25 = i78;
            }
            int i82 = i25 + 1;
            int iCharAt11 = strA.charAt(i25);
            if (iCharAt11 >= c10) {
                int i83 = iCharAt11 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i40 = i84 + 1;
                    cCharAt11 = strA.charAt(i84);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i83 |= (cCharAt11 & 8191) << i85;
                    i85 += 13;
                    i84 = i40;
                }
                iCharAt11 = i83 | (cCharAt11 << i85);
                i26 = i40;
            } else {
                i26 = i82;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i76] = i77;
                i76++;
            }
            int i86 = iCharAt11 & C2606t1.f25309c;
            int i87 = length;
            int i88 = iCharAt11 & 2048;
            int i89 = i15;
            if (i86 >= 51) {
                int i90 = i26 + 1;
                int iCharAt12 = strA.charAt(i26);
                if (iCharAt12 >= 55296) {
                    int i91 = iCharAt12 & 8191;
                    int i92 = i90;
                    int i93 = 13;
                    while (true) {
                        i39 = i92 + 1;
                        cCharAt10 = strA.charAt(i92);
                        i27 = i12;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i91 |= (cCharAt10 & 8191) << i93;
                        i93 += 13;
                        i92 = i39;
                        i12 = i27;
                    }
                    iCharAt12 = i91 | (cCharAt10 << i93);
                    i35 = i39;
                } else {
                    i27 = i12;
                    i35 = i90;
                }
                int i94 = i86 - 51;
                int i95 = i35;
                if (i94 == 9 || i94 == 17) {
                    i36 = i14 + 1;
                    int i96 = i77 / 3;
                    objArr[i96 + i96 + 1] = objArrB[i14];
                } else {
                    if (i94 == 12) {
                        if (x10.zzc() == 1 || i88 != 0) {
                            i36 = i14 + 1;
                            int i97 = i77 / 3;
                            objArr[i97 + i97 + 1] = objArrB[i14];
                        } else {
                            i88 = 0;
                        }
                    }
                    i37 = iCharAt12 + iCharAt12;
                    obj = objArrB[i37];
                    if (obj instanceof Field) {
                        fieldE2 = (Field) obj;
                    } else {
                        fieldE2 = E(cls, (String) obj);
                        objArrB[i37] = fieldE2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                    i38 = i37 + 1;
                    obj2 = objArrB[i38];
                    int i98 = i88;
                    if (obj2 instanceof Field) {
                        fieldE3 = (Field) obj2;
                    } else {
                        fieldE3 = E(cls, (String) obj2);
                        objArrB[i38] = fieldE3;
                    }
                    i28 = i14;
                    i29 = i95;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                    i30 = 0;
                    strA = strA;
                    x10 = x10;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i31 = i98;
                }
                i14 = i36;
                i37 = iCharAt12 + iCharAt12;
                obj = objArrB[i37];
                if (obj instanceof Field) {
                    fieldE2 = (Field) obj;
                } else {
                    fieldE2 = E(cls, (String) obj);
                    objArrB[i37] = fieldE2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE2);
                i38 = i37 + 1;
                obj2 = objArrB[i38];
                int i99 = i88;
                if (obj2 instanceof Field) {
                    fieldE3 = (Field) obj2;
                } else {
                    fieldE3 = E(cls, (String) obj2);
                    objArrB[i38] = fieldE3;
                }
                i28 = i14;
                i29 = i95;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                i30 = 0;
                strA = strA;
                x10 = x10;
                iObjectFieldOffset = iObjectFieldOffset4;
                i31 = i99;
            } else {
                i27 = i12;
                i28 = i14 + 1;
                Field fieldE4 = E(cls, (String) objArrB[i14]);
                if (i86 == 9 || i86 == 17) {
                    int i100 = i77 / 3;
                    objArr[i100 + i100 + 1] = fieldE4.getType();
                } else {
                    if (i86 != 27) {
                        if (i86 == 49) {
                            i34 = i14 + 2;
                            i33 = 1;
                        } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                            x10 = x10;
                            if (x10.zzc() == 1 || i88 != 0) {
                                i34 = i14 + 2;
                                int i101 = i77 / 3;
                                objArr[i101 + i101 + 1] = objArrB[i28];
                                i28 = i34;
                            } else {
                                i88 = 0;
                            }
                        } else if (i86 == 50) {
                            int i102 = i14 + 2;
                            int i103 = i74 + 1;
                            iArr[i74] = i77;
                            int i104 = i77 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrB[i28];
                            if (i88 != 0) {
                                i28 = i14 + 3;
                                objArr[i105 + 1] = objArrB[i102];
                                i74 = i103;
                                x10 = x10;
                            } else {
                                i28 = i102;
                                i74 = i103;
                                i88 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i86 > 17) {
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strA.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i32 = i106 + 1;
                                    cCharAt9 = strA.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i32;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                                i106 = i32;
                            }
                            int i109 = (iCharAt13 / 32) + i16 + i16;
                            Object obj3 = objArrB[i109];
                            if (obj3 instanceof Field) {
                                fieldE = (Field) obj3;
                            } else {
                                fieldE = E(cls, (String) obj3);
                                objArrB[i109] = fieldE;
                            }
                            i29 = i106;
                            i30 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                        }
                        if (i86 >= 18 && i86 <= 49) {
                            iArr[i75] = iObjectFieldOffset;
                            i75++;
                        }
                        i31 = i88;
                    } else {
                        i33 = 1;
                        i34 = i14 + 2;
                    }
                    int i110 = i77 / 3;
                    objArr[i110 + i110 + i33] = objArrB[i28];
                    i28 = i34;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i29 = i26;
                        i30 = 0;
                    } else {
                        i29 = i26;
                        i30 = 0;
                    }
                    if (i86 >= 18) {
                        iArr[i75] = iObjectFieldOffset;
                        i75++;
                    }
                    i31 = i88;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i29 = i26;
                    i30 = 0;
                } else {
                    i29 = i26;
                    i30 = 0;
                }
                if (i86 >= 18) {
                    iArr[i75] = iObjectFieldOffset;
                    i75++;
                }
                i31 = i88;
            }
            int i111 = i77 + 1;
            iArr3[i77] = iCharAt10;
            int i112 = i77 + 2;
            Class<?> cls2 = cls;
            iArr3[i111] = iObjectFieldOffset | (i31 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i86 << 20);
            i77 += 3;
            iArr3[i112] = (i30 << 20) | iObjectFieldOffset2;
            strA = strA;
            i14 = i28;
            i44 = i29;
            length = i87;
            i15 = i89;
            cls = cls2;
            x10 = x10;
            i12 = i27;
            c10 = 55296;
        }
        return new Q1(iArr3, objArr, i12, i15, x10.zza(), false, iArr, i13, i72, t10, c2356z1, c2332u2, w10, i10);
    }

    public static int v(long j10, Object obj) {
        return ((Integer) C2357z2.i(j10, obj)).intValue();
    }

    public static int x(int i10) {
        return (i10 >>> 20) & C2606t1.f25309c;
    }

    public static long z(long j10, Object obj) {
        return ((Long) C2357z2.i(j10, obj)).longValue();
    }

    public final InterfaceC2292m1 A(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2292m1) this.f19166b[i11 + i11 + 1];
    }

    public final InterfaceC2263g2 B(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f19166b;
        InterfaceC2263g2 interfaceC2263g2 = (InterfaceC2263g2) objArr[i12];
        if (interfaceC2263g2 != null) {
            return interfaceC2263g2;
        }
        InterfaceC2263g2 interfaceC2263g2A = V1.f19195c.a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC2263g2A;
        return interfaceC2263g2A;
    }

    public final Object C(int i10, Object obj) {
        InterfaceC2263g2 interfaceC2263g2B = B(i10);
        int iY = y(i10) & 1048575;
        if (!o(i10, obj)) {
            return interfaceC2263g2B.zze();
        }
        Object object = f19164m.getObject(obj, iY);
        if (q(object)) {
            return object;
        }
        Object objZze = interfaceC2263g2B.zze();
        if (object != null) {
            interfaceC2263g2B.f(objZze, object);
        }
        return objZze;
    }

    public final Object D(Object obj, int i10, int i11) {
        InterfaceC2263g2 interfaceC2263g2B = B(i11);
        if (!r(obj, i10, i11)) {
            return interfaceC2263g2B.zze();
        }
        Object object = f19164m.getObject(obj, y(i11) & 1048575);
        if (q(object)) {
            return object;
        }
        Object objZze = interfaceC2263g2B.zze();
        if (object != null) {
            interfaceC2263g2B.f(objZze, object);
        }
        return objZze;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9 A[LOOP:1: B:45:0x00b8->B:50:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final boolean a(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC2263g2 interfaceC2263g2B;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.f19172h) {
            int i16 = this.f19171g[i14];
            int[] iArr = this.f19165a;
            int i17 = iArr[i16];
            int iY = y(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i13 = f19164m.getInt(obj, i19);
                }
                i11 = i13;
                i10 = i19;
            } else {
                i10 = i15;
                i11 = i13;
            }
            if ((268435456 & iY) != 0 && !p(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iX = x(iY);
            if (iX == 9 || iX == 17) {
                if (p(obj, i16, i10, i11, i20) && !B(i16).a(C2357z2.i(iY & 1048575, obj))) {
                    return false;
                }
            } else if (iX == 27) {
                list = (List) C2357z2.i(iY & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC2263g2B = B(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC2263g2B.a(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iX == 60 || iX == 68) {
                if (r(obj, i17, i16) && !B(i16).a(C2357z2.i(iY & 1048575, obj))) {
                    return false;
                }
            } else if (iX == 49) {
                list = (List) C2357z2.i(iY & 1048575, obj);
                if (list.isEmpty()) {
                    interfaceC2263g2B = B(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC2263g2B.a(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iX == 50 && !((H1) C2357z2.i(iY & 1048575, obj)).isEmpty()) {
                int i21 = i16 / 3;
                throw null;
            }
            i14++;
            i15 = i10;
            i13 = i11;
        }
        return !this.f19170f || ((AbstractC2257f1) obj).zzb.f();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void b(Object obj) {
        if (!q(obj)) {
            return;
        }
        int i10 = 0;
        if (obj instanceof AbstractC2272i1) {
            AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) obj;
            abstractC2272i1.k();
            abstractC2272i1.zza = 0;
            abstractC2272i1.i();
        }
        while (true) {
            int[] iArr = this.f19165a;
            if (i10 >= iArr.length) {
                this.f19174j.a(obj);
                if (this.f19170f) {
                    this.f19175k.a(obj);
                    return;
                }
                return;
            }
            int iY = y(i10);
            int i11 = 1048575 & iY;
            int iX = x(iY);
            long j10 = i11;
            if (iX != 9) {
                if (iX != 60 && iX != 68) {
                    switch (iX) {
                        case 17:
                            if (o(i10, obj)) {
                                B(i10).b(f19164m.getObject(obj, j10));
                            }
                            break;
                        case 18:
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            ((InterfaceC2307p1) C2357z2.i(j10, obj)).zzb();
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            Unsafe unsafe = f19164m;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((H1) object).d();
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (r(obj, iArr[i10], i10)) {
                    B(i10).b(f19164m.getObject(obj, j10));
                }
            } else if (o(i10, obj)) {
                B(i10).b(f19164m.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void c(Object obj, byte[] bArr, int i10, int i11, C2340w0 c2340w0) throws C2321s1 {
        s(obj, bArr, i10, i11, 0, c2340w0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void d(Object obj, F2 f10) {
        Map.Entry entry;
        Iterator it;
        int i10;
        int i11;
        Map.Entry entry2;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f19170f) {
            Z0 z13 = ((AbstractC2257f1) obj).zzb;
            if (z13.f19216a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itC = z13.c();
                entry = (Map.Entry) itC.next();
                it = itC;
            }
        } else {
            entry = null;
            it = null;
        }
        Unsafe unsafe = f19164m;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = this.f19165a;
            int length = iArr.length;
            V0 v10 = this.f19175k;
            if (i16 >= length) {
                while (entry != null) {
                    v10.b(f10, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                ((AbstractC2272i1) obj).zzc.e(f10);
                return;
            }
            int iY = y(i16);
            int iX = x(iY);
            int i17 = iArr[i16];
            if (iX <= 17) {
                int i18 = iArr[i16 + 2];
                Map.Entry entry3 = entry;
                int i19 = i18 & i13;
                if (i19 != i14) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i14 = i19;
                } else {
                    iX = iX;
                }
                int i20 = 1 << (i18 >>> 20);
                i10 = i14;
                i11 = i15;
                entry2 = entry3;
                i12 = i20;
            } else {
                iX = iX;
                i10 = i14;
                i11 = i15;
                entry2 = entry;
                i12 = 0;
            }
            while (entry2 != null && ((C2262g1) entry2.getKey()).f19244a <= i17) {
                v10.b(f10, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j10 = iY & 1048575;
            switch (iX) {
                case 0:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).j(i17, C2357z2.d(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 1:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).n(i17, C2357z2.e(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 2:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).q(i17, unsafe.getLong(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 3:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).e(i17, unsafe.getLong(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 4:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).p(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 5:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).m(i17, unsafe.getLong(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 6:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).l(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 7:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).g(i17, C2357z2.t(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 8:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            ((Q0) f10).f19162a.o(i17, (String) object);
                        } else {
                            ((Q0) f10).h(i17, (H0) object);
                        }
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 9:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).r(i17, unsafe.getObject(obj, j10), B(i16));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 10:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).h(i17, (H0) unsafe.getObject(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 11:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).d(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 12:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).k(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 13:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).t(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 14:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).u(i17, unsafe.getLong(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 15:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).a(i17, unsafe.getInt(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 16:
                    i10 = i10;
                    entry2 = entry2;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).b(i17, unsafe.getLong(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 17:
                    i10 = i10;
                    if (p(obj, i16, i10, i11, i12)) {
                        ((Q0) f10).o(i17, unsafe.getObject(obj, j10), B(i16));
                    }
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 18:
                    z10 = false;
                    C2268h2.v(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    z10 = false;
                    C2268h2.z(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 20:
                    z10 = false;
                    C2268h2.B(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 21:
                    z10 = false;
                    C2268h2.d(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    z10 = false;
                    C2268h2.A(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    z10 = false;
                    C2268h2.y(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 24:
                    z10 = false;
                    C2268h2.x(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 25:
                    z10 = false;
                    C2268h2.u(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i10 = i10;
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 26:
                    int i21 = iArr[i16];
                    List list = (List) unsafe.getObject(obj, j10);
                    C2332u2 c2332u2 = C2268h2.f19250a;
                    if (list != null && !list.isEmpty()) {
                        ((Q0) f10).c(i21, list);
                    }
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 27:
                    int i22 = iArr[i16];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2263g2 interfaceC2263g2B = B(i16);
                    C2332u2 c2332u3 = C2268h2.f19250a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i23 = 0; i23 < list2.size(); i23++) {
                            ((Q0) f10).r(i22, list2.get(i23), interfaceC2263g2B);
                        }
                    }
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 28:
                    int i24 = iArr[i16];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    C2332u2 c2332u4 = C2268h2.f19250a;
                    if (list3 != null && !list3.isEmpty()) {
                        ((Q0) f10).i(i24, list3);
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 29:
                    z11 = false;
                    C2268h2.c(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 30:
                    z11 = false;
                    C2268h2.w(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 31:
                    z11 = false;
                    C2268h2.C(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 32:
                    z11 = false;
                    C2268h2.D(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    z11 = false;
                    C2268h2.a(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    z11 = false;
                    C2268h2.b(iArr[i16], (List) unsafe.getObject(obj, j10), f10, false);
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 35:
                    z12 = true;
                    C2268h2.v(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    z12 = true;
                    C2268h2.z(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 37:
                    z12 = true;
                    C2268h2.B(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 38:
                    z12 = true;
                    C2268h2.d(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 39:
                    z12 = true;
                    C2268h2.A(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    z12 = true;
                    C2268h2.y(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    z12 = true;
                    C2268h2.x(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 42:
                    z12 = true;
                    C2268h2.u(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 43:
                    z12 = true;
                    C2268h2.c(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 44:
                    z12 = true;
                    C2268h2.w(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 45:
                    z12 = true;
                    C2268h2.C(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 46:
                    z12 = true;
                    C2268h2.D(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 47:
                    z12 = true;
                    C2268h2.a(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 48:
                    z12 = true;
                    C2268h2.b(iArr[i16], (List) unsafe.getObject(obj, j10), f10, true);
                    entry2 = entry2;
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 49:
                    int i25 = iArr[i16];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2263g2 interfaceC2263g2B2 = B(i16);
                    C2332u2 c2332u5 = C2268h2.f19250a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            ((Q0) f10).o(i25, list4.get(i26), interfaceC2263g2B2);
                        }
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    if (unsafe.getObject(obj, j10) != null) {
                        int i27 = i16 / 3;
                        throw null;
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 51:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).j(i17, ((Double) C2357z2.i(j10, obj)).doubleValue());
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 52:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).n(i17, ((Float) C2357z2.i(j10, obj)).floatValue());
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 53:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).q(i17, z(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 54:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).e(i17, z(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 55:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).p(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 56:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).m(i17, z(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 57:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).l(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 58:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).g(i17, ((Boolean) C2357z2.i(j10, obj)).booleanValue());
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 59:
                    if (r(obj, i17, i16)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof String) {
                            ((Q0) f10).f19162a.o(i17, (String) object2);
                        } else {
                            ((Q0) f10).h(i17, (H0) object2);
                        }
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).r(i17, unsafe.getObject(obj, j10), B(i16));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).h(i17, (H0) unsafe.getObject(obj, j10));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 62:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).d(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 63:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).k(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 64:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).t(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 65:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).u(i17, z(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 66:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).a(i17, v(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 67:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).b(i17, z(j10, obj));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                case 68:
                    if (r(obj, i17, i16)) {
                        ((Q0) f10).o(i17, unsafe.getObject(obj, j10), B(i16));
                    }
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
                default:
                    i16 += 3;
                    i15 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry2;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final int e(AbstractC2272i1 abstractC2272i1) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f19165a;
            if (i14 >= iArr.length) {
                int iHashCode = abstractC2272i1.zzc.hashCode() + (i15 * 53);
                if (!this.f19170f) {
                    return iHashCode;
                }
                return ((AbstractC2257f1) abstractC2272i1).zzb.f19216a.hashCode() + (iHashCode * 53);
            }
            int iY = y(i14);
            int i16 = 1048575 & iY;
            int iX = x(iY);
            int i17 = iArr[i14];
            long j10 = i16;
            int i18 = 1237;
            int iHashCode2 = 37;
            switch (iX) {
                case 0:
                    i10 = i15 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C2357z2.f19377c.a(j10, abstractC2272i1));
                    Charset charset = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i11 = i15 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C2357z2.f19377c.b(j10, abstractC2272i1));
                    i15 = iFloatToIntBits + i11;
                    break;
                case 2:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C2357z2.g(j10, abstractC2272i1);
                    Charset charset2 = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C2357z2.g(j10, abstractC2272i1);
                    Charset charset3 = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 5:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C2357z2.g(j10, abstractC2272i1);
                    Charset charset4 = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 7:
                    i12 = i15 * 53;
                    boolean zG = C2357z2.f19377c.g(j10, abstractC2272i1);
                    Charset charset5 = C2312q1.f19299a;
                    if (zG) {
                        i18 = 1231;
                    }
                    i15 = i18 + i12;
                    break;
                case 8:
                    i11 = i15 * 53;
                    iFloatToIntBits = ((String) C2357z2.i(j10, abstractC2272i1)).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 9:
                    i13 = i15 * 53;
                    Object objI = C2357z2.i(j10, abstractC2272i1);
                    if (objI != null) {
                        iHashCode2 = objI.hashCode();
                    }
                    i15 = i13 + iHashCode2;
                    break;
                case 10:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 11:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 12:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 13:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 14:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C2357z2.g(j10, abstractC2272i1);
                    Charset charset6 = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.f(j10, abstractC2272i1);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 16:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C2357z2.g(j10, abstractC2272i1);
                    Charset charset7 = C2312q1.f19299a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i13 = i15 * 53;
                    Object objI2 = C2357z2.i(j10, abstractC2272i1);
                    if (objI2 != null) {
                        iHashCode2 = objI2.hashCode();
                    }
                    i15 = i13 + iHashCode2;
                    break;
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 20:
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case 35:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 37:
                case 38:
                case 39:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i11 = i15 * 53;
                    iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 51:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) C2357z2.i(j10, abstractC2272i1)).doubleValue());
                        Charset charset8 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) C2357z2.i(j10, abstractC2272i1)).floatValue());
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 53:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = z(j10, abstractC2272i1);
                        Charset charset9 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = z(j10, abstractC2272i1);
                        Charset charset10 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 56:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = z(j10, abstractC2272i1);
                        Charset charset11 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 58:
                    if (r(abstractC2272i1, i17, i14)) {
                        i12 = i15 * 53;
                        boolean zBooleanValue = ((Boolean) C2357z2.i(j10, abstractC2272i1)).booleanValue();
                        Charset charset12 = C2312q1.f19299a;
                        if (zBooleanValue) {
                            i18 = 1231;
                        }
                        i15 = i18 + i12;
                    }
                    break;
                case 59:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = ((String) C2357z2.i(j10, abstractC2272i1)).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 62:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 63:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 64:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 65:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = z(j10, abstractC2272i1);
                        Charset charset13 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = v(j10, abstractC2272i1);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 67:
                    if (r(abstractC2272i1, i17, i14)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = z(j10, abstractC2272i1);
                        Charset charset14 = C2312q1.f19299a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (r(abstractC2272i1, i17, i14)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C2357z2.i(j10, abstractC2272i1).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
            }
            i14 += 3;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void f(Object obj, Object obj2) {
        if (!q(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f19165a;
            if (i10 >= iArr.length) {
                C2268h2.t(obj, obj2);
                if (this.f19170f) {
                    C2268h2.s(obj, obj2);
                    return;
                }
                return;
            }
            int iY = y(i10);
            int i11 = iY & 1048575;
            int iX = x(iY);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iX) {
                case 0:
                    if (o(i10, obj2)) {
                        C2357z2.l(obj, j10, C2357z2.f19377c.a(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 1:
                    if (o(i10, obj2)) {
                        C2357z2.m(obj, j10, C2357z2.f19377c.b(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 2:
                    if (o(i10, obj2)) {
                        C2357z2.o(obj, j10, C2357z2.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 3:
                    if (o(i10, obj2)) {
                        C2357z2.o(obj, j10, C2357z2.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 4:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 5:
                    if (o(i10, obj2)) {
                        C2357z2.o(obj, j10, C2357z2.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 6:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 7:
                    if (o(i10, obj2)) {
                        C2357z2.k(obj, j10, C2357z2.f19377c.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 8:
                    if (o(i10, obj2)) {
                        C2357z2.p(j10, obj, C2357z2.i(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 9:
                    i(i10, obj, obj2);
                    break;
                case 10:
                    if (o(i10, obj2)) {
                        C2357z2.p(j10, obj, C2357z2.i(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 11:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 12:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 13:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 14:
                    if (o(i10, obj2)) {
                        C2357z2.o(obj, j10, C2357z2.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 15:
                    if (o(i10, obj2)) {
                        C2357z2.n(C2357z2.f(j10, obj2), j10, obj);
                        k(i10, obj);
                    }
                    break;
                case 16:
                    if (o(i10, obj2)) {
                        C2357z2.o(obj, j10, C2357z2.g(j10, obj2));
                        k(i10, obj);
                    }
                    break;
                case 17:
                    i(i10, obj, obj2);
                    break;
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 20:
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case 35:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 37:
                case 38:
                case 39:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    InterfaceC2307p1 interfaceC2307p1U = (InterfaceC2307p1) C2357z2.i(j10, obj);
                    InterfaceC2307p1 interfaceC2307p1 = (InterfaceC2307p1) C2357z2.i(j10, obj2);
                    int size = interfaceC2307p1U.size();
                    int size2 = interfaceC2307p1.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC2307p1U.zzc()) {
                            interfaceC2307p1U = interfaceC2307p1U.u(size2 + size);
                        }
                        interfaceC2307p1U.addAll(interfaceC2307p1);
                    }
                    if (size > 0) {
                        interfaceC2307p1 = interfaceC2307p1U;
                    }
                    C2357z2.p(j10, obj, interfaceC2307p1);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    C2332u2 c2332u2 = C2268h2.f19250a;
                    C2357z2.p(j10, obj, I1.a(C2357z2.i(j10, obj), C2357z2.i(j10, obj2)));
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
                    if (r(obj2, i12, i10)) {
                        C2357z2.p(j10, obj, C2357z2.i(j10, obj2));
                        C2357z2.n(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    j(i10, obj, obj2);
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(obj2, i12, i10)) {
                        C2357z2.p(j10, obj, C2357z2.i(j10, obj2));
                        C2357z2.n(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    break;
                case 68:
                    j(i10, obj, obj2);
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0394  */
    /* JADX WARN: Code duplicated, block: B:195:0x04e2  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final int g(AbstractC2272i1 abstractC2272i1) {
        int i10;
        int i11;
        int i12;
        int iA;
        int iB;
        int iA2;
        int iE;
        int iA3;
        int iM;
        int iA4;
        int size;
        int iQ;
        int iA5;
        int iA6;
        int iA7;
        int iU;
        Unsafe unsafe = f19164m;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int iT = 0;
        while (true) {
            int[] iArr = this.f19165a;
            if (i16 < iArr.length) {
                int iY = y(i16);
                int iX = x(iY);
                int i17 = iArr[i16];
                int i18 = iArr[i16 + 2];
                int i19 = i18 & i13;
                if (iX <= 17) {
                    if (i19 != i14) {
                        i15 = i19 == i13 ? 0 : unsafe.getInt(abstractC2272i1, i19);
                        i14 = i19;
                    }
                    i10 = i14;
                    i11 = i15;
                    i12 = 1 << (i18 >>> 20);
                } else {
                    i10 = i14;
                    i11 = i15;
                    i12 = 0;
                }
                int i20 = iY & i13;
                if (iX >= zzdy.zzJ.zza()) {
                    zzdy.zzW.zza();
                }
                long j10 = i20;
                switch (iX) {
                    case 0:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 1:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 2:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            long j11 = unsafe.getLong(abstractC2272i1, j10);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(j11);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 3:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            long j12 = unsafe.getLong(abstractC2272i1, j10);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(j12);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 4:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            long j13 = unsafe.getInt(abstractC2272i1, j10);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(j13);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 5:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 6:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 7:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 1, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 8:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            int i21 = i17 << 3;
                            Object object = unsafe.getObject(abstractC2272i1, j10);
                            if (object instanceof H0) {
                                iA2 = P0.a(i21);
                                iE = ((H0) object).e();
                                iA3 = P0.a(iE);
                                iT += iA3 + iE + iA2;
                            } else {
                                iA = P0.a(i21);
                                iB = P0.w((String) object);
                                iT += iB + iA;
                            }
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 9:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iM = C2268h2.m(i17, unsafe.getObject(abstractC2272i1, j10), B(i16));
                            iT += iM;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 10:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            H0 h10 = (H0) unsafe.getObject(abstractC2272i1, j10);
                            iA2 = P0.a(i17 << 3);
                            iE = h10.e();
                            iA3 = P0.a(iE);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 11:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(unsafe.getInt(abstractC2272i1, j10), P0.a(i17 << 3), iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 12:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            long j14 = unsafe.getInt(abstractC2272i1, j10);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(j14);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 13:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 14:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 15:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            int i22 = unsafe.getInt(abstractC2272i1, j10);
                            iT = androidx.camera.camera2.pipe.internal.j.t((i22 >> 31) ^ (i22 + i22), P0.a(i17 << 3), iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 16:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            long j15 = unsafe.getLong(abstractC2272i1, j10);
                            iA = P0.a(i17 << 3);
                            iB = P0.b((j15 >> 63) ^ (j15 + j15));
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 17:
                        if (p(abstractC2272i1, i16, i10, i11, i12)) {
                            iM = P0.u(i17, (N1) unsafe.getObject(abstractC2272i1, j10), B(i16));
                            iT += iM;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 18:
                        iM = C2268h2.i(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        iM = C2268h2.g(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u2 = C2268h2.f19250a;
                        if (list.size() == 0) {
                            iA4 = 0;
                        } else {
                            iA4 = (P0.a(i17 << 3) * list.size()) + C2268h2.l(list);
                        }
                        iT += iA4;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 21:
                        List list2 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u3 = C2268h2.f19250a;
                        size = list2.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.q(list2);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case Build.API_LEVELS.API_22 /* 22 */:
                        List list3 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u4 = C2268h2.f19250a;
                        size = list3.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.k(list3);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case Build.API_LEVELS.API_23 /* 23 */:
                        iM = C2268h2.i(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 24:
                        iM = C2268h2.g(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 25:
                        List list4 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u5 = C2268h2.f19250a;
                        int size2 = list4.size();
                        if (size2 == 0) {
                            iA4 = 0;
                        } else {
                            iA4 = (P0.a(i17 << 3) + 1) * size2;
                        }
                        iT += iA4;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 26:
                        List list5 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u6 = C2268h2.f19250a;
                        int size3 = list5.size();
                        if (size3 == 0) {
                            iA6 = 0;
                        } else {
                            iA6 = P0.a(i17 << 3) * size3;
                            if (list5 instanceof InterfaceC2351y1) {
                                InterfaceC2351y1 interfaceC2351y1 = (InterfaceC2351y1) list5;
                                for (int i23 = 0; i23 < size3; i23++) {
                                    Object objZza = interfaceC2351y1.zza();
                                    if (objZza instanceof H0) {
                                        int iE2 = ((H0) objZza).e();
                                        iA6 = androidx.camera.camera2.pipe.internal.j.t(iE2, iE2, iA6);
                                    } else {
                                        iA6 = P0.w((String) objZza) + iA6;
                                    }
                                }
                            } else {
                                for (int i24 = 0; i24 < size3; i24++) {
                                    Object obj = list5.get(i24);
                                    if (obj instanceof H0) {
                                        int iE3 = ((H0) obj).e();
                                        iA6 = androidx.camera.camera2.pipe.internal.j.t(iE3, iE3, iA6);
                                    } else {
                                        iA6 = P0.w((String) obj) + iA6;
                                    }
                                }
                            }
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 27:
                        List list6 = (List) unsafe.getObject(abstractC2272i1, j10);
                        InterfaceC2263g2 interfaceC2263g2B = B(i16);
                        C2332u2 c2332u7 = C2268h2.f19250a;
                        int size4 = list6.size();
                        if (size4 == 0) {
                            iA7 = 0;
                        } else {
                            iA7 = P0.a(i17 << 3) * size4;
                            for (int i25 = 0; i25 < size4; i25++) {
                                Object obj2 = list6.get(i25);
                                if (obj2 instanceof C2346x1) {
                                    int iA8 = ((C2346x1) obj2).a();
                                    iA7 = androidx.camera.camera2.pipe.internal.j.t(iA8, iA8, iA7);
                                } else {
                                    iA7 = P0.v((N1) obj2, interfaceC2263g2B) + iA7;
                                }
                            }
                        }
                        iT += iA7;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 28:
                        List list7 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u8 = C2268h2.f19250a;
                        int size5 = list7.size();
                        if (size5 == 0) {
                            iA6 = 0;
                        } else {
                            iA6 = P0.a(i17 << 3) * size5;
                            for (int i26 = 0; i26 < list7.size(); i26++) {
                                int iE4 = ((H0) list7.get(i26)).e();
                                iA6 = androidx.camera.camera2.pipe.internal.j.t(iE4, iE4, iA6);
                            }
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 29:
                        List list8 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u9 = C2268h2.f19250a;
                        size = list8.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.p(list8);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 30:
                        List list9 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u10 = C2268h2.f19250a;
                        size = list9.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.f(list9);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 31:
                        iM = C2268h2.g(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 32:
                        iM = C2268h2.i(i17, (List) unsafe.getObject(abstractC2272i1, j10));
                        iT += iM;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case Build.API_LEVELS.API_33 /* 33 */:
                        List list10 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u11 = C2268h2.f19250a;
                        size = list10.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.n(list10);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case Build.API_LEVELS.API_34 /* 34 */:
                        List list11 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u12 = C2268h2.f19250a;
                        size = list11.size();
                        if (size == 0) {
                            iA6 = 0;
                        } else {
                            iQ = C2268h2.o(list11);
                            iA5 = P0.a(i17 << 3);
                            iA6 = (iA5 * size) + iQ;
                        }
                        iT += iA6;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 35:
                        iA2 = C2268h2.j((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case Build.API_LEVELS.API_36 /* 36 */:
                        iA2 = C2268h2.h((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 37:
                        iA2 = C2268h2.l((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 38:
                        iA2 = C2268h2.q((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 39:
                        iA2 = C2268h2.k((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        iA2 = C2268h2.j((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        iA2 = C2268h2.h((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 42:
                        List list12 = (List) unsafe.getObject(abstractC2272i1, j10);
                        C2332u2 c2332u13 = C2268h2.f19250a;
                        iA2 = list12.size();
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 43:
                        iA2 = C2268h2.p((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 44:
                        iA2 = C2268h2.f((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 45:
                        iA2 = C2268h2.h((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 46:
                        iA2 = C2268h2.j((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 47:
                        iA2 = C2268h2.n((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 48:
                        iA2 = C2268h2.o((List) unsafe.getObject(abstractC2272i1, j10));
                        if (iA2 > 0) {
                            iE = P0.a(i17 << 3);
                            iA3 = P0.a(iA2);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 49:
                        List list13 = (List) unsafe.getObject(abstractC2272i1, j10);
                        InterfaceC2263g2 interfaceC2263g2B2 = B(i16);
                        C2332u2 c2332u14 = C2268h2.f19250a;
                        int size6 = list13.size();
                        if (size6 == 0) {
                            iU = 0;
                        } else {
                            iU = 0;
                            for (int i27 = 0; i27 < size6; i27++) {
                                iU += P0.u(i17, (N1) list13.get(i27), interfaceC2263g2B2);
                            }
                        }
                        iT += iU;
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        int i28 = i16 / 3;
                        H1 h11 = (H1) unsafe.getObject(abstractC2272i1, j10);
                        if (h11.isEmpty()) {
                            continue;
                        } else {
                            Iterator it = h11.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getKey();
                                entry.getValue();
                                throw null;
                            }
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                    case 51:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 52:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 53:
                        if (r(abstractC2272i1, i17, i16)) {
                            long jZ = z(j10, abstractC2272i1);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(jZ);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 54:
                        if (r(abstractC2272i1, i17, i16)) {
                            long jZ2 = z(j10, abstractC2272i1);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(jZ2);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 55:
                        if (r(abstractC2272i1, i17, i16)) {
                            long jV = v(j10, abstractC2272i1);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(jV);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 56:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 57:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 58:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 1, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 59:
                        if (r(abstractC2272i1, i17, i16)) {
                            int i29 = i17 << 3;
                            Object object2 = unsafe.getObject(abstractC2272i1, j10);
                            if (object2 instanceof H0) {
                                iA2 = P0.a(i29);
                                iE = ((H0) object2).e();
                                iA3 = P0.a(iE);
                                iT += iA3 + iE + iA2;
                            } else {
                                iA = P0.a(i29);
                                iB = P0.w((String) object2);
                                iT += iB + iA;
                            }
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case AbstractActivityC2525f2.f24701q /* 60 */:
                        if (r(abstractC2272i1, i17, i16)) {
                            iM = C2268h2.m(i17, unsafe.getObject(abstractC2272i1, j10), B(i16));
                            iT += iM;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                        if (r(abstractC2272i1, i17, i16)) {
                            H0 h12 = (H0) unsafe.getObject(abstractC2272i1, j10);
                            iA2 = P0.a(i17 << 3);
                            iE = h12.e();
                            iA3 = P0.a(iE);
                            iT += iA3 + iE + iA2;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 62:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(v(j10, abstractC2272i1), P0.a(i17 << 3), iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 63:
                        if (r(abstractC2272i1, i17, i16)) {
                            long jV2 = v(j10, abstractC2272i1);
                            iA = P0.a(i17 << 3);
                            iB = P0.b(jV2);
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 64:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 4, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 65:
                        if (r(abstractC2272i1, i17, i16)) {
                            iT = androidx.camera.camera2.pipe.internal.j.t(i17 << 3, 8, iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 66:
                        if (r(abstractC2272i1, i17, i16)) {
                            int iV = v(j10, abstractC2272i1);
                            iT = androidx.camera.camera2.pipe.internal.j.t((iV >> 31) ^ (iV + iV), P0.a(i17 << 3), iT);
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 67:
                        if (r(abstractC2272i1, i17, i16)) {
                            long jZ3 = z(j10, abstractC2272i1);
                            iA = P0.a(i17 << 3);
                            iB = P0.b((jZ3 >> 63) ^ (jZ3 + jZ3));
                            iT += iB + iA;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    case 68:
                        if (r(abstractC2272i1, i17, i16)) {
                            iM = P0.u(i17, (N1) unsafe.getObject(abstractC2272i1, j10), B(i16));
                            iT += iM;
                        }
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                    default:
                        i16 += 3;
                        i14 = i10;
                        i15 = i11;
                        i13 = 1048575;
                        break;
                }
            } else {
                int iA9 = abstractC2272i1.zzc.a() + iT;
                if (!this.f19170f) {
                    return iA9;
                }
                Z0 z10 = ((AbstractC2257f1) abstractC2272i1).zzb;
                int iB2 = z10.f19216a.b();
                int i30 = 0;
                int iA10 = 0;
                while (true) {
                    C2273i2 c2273i2 = z10.f19216a;
                    if (i30 >= iB2) {
                        for (Map.Entry entry2 : c2273i2.c()) {
                            iA10 = Z0.a((Y0) entry2.getKey(), entry2.getValue()) + iA10;
                        }
                        return iA9 + iA10;
                    }
                    C2278j2 c2278j2E = c2273i2.e(i30);
                    iA10 = Z0.a((Y0) c2278j2E.a(), c2278j2E.getValue()) + iA10;
                    i30++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final boolean h(AbstractC2272i1 abstractC2272i1, Object obj) {
        boolean zE;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f19165a;
            if (i10 >= iArr.length) {
                if (!abstractC2272i1.zzc.equals(((AbstractC2272i1) obj).zzc)) {
                    return false;
                }
                if (this.f19170f) {
                    return ((AbstractC2257f1) abstractC2272i1).zzb.equals(((AbstractC2257f1) obj).zzb);
                }
                return true;
            }
            int iY = y(i10);
            long j10 = iY & 1048575;
            switch (x(iY)) {
                case 0:
                    if (n(abstractC2272i1, obj, i10)) {
                        AbstractC2352y2 abstractC2352y2 = C2357z2.f19377c;
                        if (Double.doubleToLongBits(abstractC2352y2.a(j10, abstractC2272i1)) == Double.doubleToLongBits(abstractC2352y2.a(j10, obj))) {
                            continue;
                            i10 += 3;
                            break;
                        }
                    }
                    return false;
                case 1:
                    if (n(abstractC2272i1, obj, i10)) {
                        AbstractC2352y2 abstractC2352y3 = C2357z2.f19377c;
                        if (Float.floatToIntBits(abstractC2352y3.b(j10, abstractC2272i1)) == Float.floatToIntBits(abstractC2352y3.b(j10, obj))) {
                            continue;
                            i10 += 3;
                            break;
                        }
                    }
                    return false;
                case 2:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.g(j10, abstractC2272i1) != C2357z2.g(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 3:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.g(j10, abstractC2272i1) != C2357z2.g(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 4:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 5:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.g(j10, abstractC2272i1) != C2357z2.g(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 6:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 7:
                    if (n(abstractC2272i1, obj, i10)) {
                        AbstractC2352y2 abstractC2352y4 = C2357z2.f19377c;
                        if (abstractC2352y4.g(j10, abstractC2272i1) == abstractC2352y4.g(j10, obj)) {
                            continue;
                            i10 += 3;
                            break;
                        }
                    }
                    return false;
                case 8:
                    if (!n(abstractC2272i1, obj, i10) || !C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj))) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 9:
                    if (!n(abstractC2272i1, obj, i10) || !C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj))) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 10:
                    if (!n(abstractC2272i1, obj, i10) || !C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj))) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 11:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 12:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 13:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 14:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.g(j10, abstractC2272i1) != C2357z2.g(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 15:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.f(j10, abstractC2272i1) != C2357z2.f(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 16:
                    if (!n(abstractC2272i1, obj, i10) || C2357z2.g(j10, abstractC2272i1) != C2357z2.g(j10, obj)) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 17:
                    if (!n(abstractC2272i1, obj, i10) || !C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj))) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 20:
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case 35:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 37:
                case 38:
                case 39:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zE = C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    zE = C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj));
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
                case AbstractActivityC2525f2.f24701q /* 60 */:
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j11 = iArr[i10 + 2] & 1048575;
                    if (C2357z2.f(j11, abstractC2272i1) != C2357z2.f(j11, obj) || !C2268h2.e(C2357z2.i(j10, abstractC2272i1), C2357z2.i(j10, obj))) {
                        return false;
                    }
                    continue;
                    i10 += 3;
                    break;
                    break;
                default:
                    continue;
                    i10 += 3;
                    break;
            }
            if (!zE) {
                return false;
            }
            i10 += 3;
        }
    }

    public final void i(int i10, Object obj, Object obj2) {
        if (o(i10, obj2)) {
            int iY = y(i10) & 1048575;
            Unsafe unsafe = f19164m;
            long j10 = iY;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f19165a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2263g2 interfaceC2263g2B = B(i10);
            if (!o(i10, obj)) {
                if (q(object)) {
                    Object objZze = interfaceC2263g2B.zze();
                    interfaceC2263g2B.f(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                k(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!q(object2)) {
                Object objZze2 = interfaceC2263g2B.zze();
                interfaceC2263g2B.f(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            interfaceC2263g2B.f(object2, object);
        }
    }

    public final void j(int i10, Object obj, Object obj2) {
        int[] iArr = this.f19165a;
        int i11 = iArr[i10];
        if (r(obj2, i11, i10)) {
            int iY = y(i10) & 1048575;
            Unsafe unsafe = f19164m;
            long j10 = iY;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2263g2 interfaceC2263g2B = B(i10);
            if (!r(obj, i11, i10)) {
                if (q(object)) {
                    Object objZze = interfaceC2263g2B.zze();
                    interfaceC2263g2B.f(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                C2357z2.n(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!q(object2)) {
                Object objZze2 = interfaceC2263g2B.zze();
                interfaceC2263g2B.f(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            interfaceC2263g2B.f(object2, object);
        }
    }

    public final void k(int i10, Object obj) {
        int i11 = this.f19165a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C2357z2.n((1 << (i11 >>> 20)) | C2357z2.f(j10, obj), j10, obj);
    }

    public final void l(int i10, Object obj, Object obj2) {
        f19164m.putObject(obj, y(i10) & 1048575, obj2);
        k(i10, obj);
    }

    public final void m(Object obj, int i10, int i11, Object obj2) {
        f19164m.putObject(obj, y(i11) & 1048575, obj2);
        C2357z2.n(i10, this.f19165a[i11 + 2] & 1048575, obj);
    }

    public final boolean n(AbstractC2272i1 abstractC2272i1, Object obj, int i10) {
        return o(i10, abstractC2272i1) == o(i10, obj);
    }

    public final boolean o(int i10, Object obj) {
        int i11 = this.f19165a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 != 1048575) {
            return ((1 << (i11 >>> 20)) & C2357z2.f(j10, obj)) != 0;
        }
        int iY = y(i10);
        long j11 = iY & 1048575;
        switch (x(iY)) {
            case 0:
                return Double.doubleToRawLongBits(C2357z2.f19377c.a(j11, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2357z2.f19377c.b(j11, obj)) != 0;
            case 2:
                return C2357z2.g(j11, obj) != 0;
            case 3:
                return C2357z2.g(j11, obj) != 0;
            case 4:
                return C2357z2.f(j11, obj) != 0;
            case 5:
                return C2357z2.g(j11, obj) != 0;
            case 6:
                return C2357z2.f(j11, obj) != 0;
            case 7:
                return C2357z2.f19377c.g(j11, obj);
            case 8:
                Object objI = C2357z2.i(j11, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof H0) {
                    return !H0.f19146b.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return C2357z2.i(j11, obj) != null;
            case 10:
                return !H0.f19146b.equals(C2357z2.i(j11, obj));
            case 11:
                return C2357z2.f(j11, obj) != 0;
            case 12:
                return C2357z2.f(j11, obj) != 0;
            case 13:
                return C2357z2.f(j11, obj) != 0;
            case 14:
                return C2357z2.g(j11, obj) != 0;
            case 15:
                return C2357z2.f(j11, obj) != 0;
            case 16:
                return C2357z2.g(j11, obj) != 0;
            case 17:
                return C2357z2.i(j11, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean p(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return o(i10, obj);
        }
        return (i12 & i13) != 0;
    }

    public final boolean r(Object obj, int i10, int i11) {
        return C2357z2.f((long) (this.f19165a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x02df  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:110:0x0303  */
    /* JADX WARN: Code duplicated, block: B:114:0x031f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0323  */
    /* JADX WARN: Code duplicated, block: B:125:0x037a  */
    /* JADX WARN: Code duplicated, block: B:133:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:134:0x03be  */
    /* JADX WARN: Code duplicated, block: B:163:0x0502  */
    /* JADX WARN: Code duplicated, block: B:166:0x050b  */
    /* JADX WARN: Code duplicated, block: B:174:0x058d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0598  */
    /* JADX WARN: Code duplicated, block: B:179:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:182:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:186:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:188:0x05de A[LOOP:2: B:185:0x05d1->B:188:0x05de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x061a  */
    /* JADX WARN: Code duplicated, block: B:194:0x062e  */
    /* JADX WARN: Code duplicated, block: B:196:0x063a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0645 A[LOOP:3: B:197:0x0643->B:198:0x0645, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x065c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x065e  */
    /* JADX WARN: Code duplicated, block: B:206:0x066f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0677 A[LOOP:4: B:205:0x066d->B:208:0x0677, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:212:0x0694  */
    /* JADX WARN: Code duplicated, block: B:214:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:216:0x06ab A[LOOP:5: B:215:0x06a9->B:216:0x06ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x06c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:224:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:226:0x06de A[LOOP:6: B:223:0x06d4->B:226:0x06de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:229:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:230:0x06fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:234:0x0714  */
    /* JADX WARN: Code duplicated, block: B:236:0x071f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0731 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x0733  */
    /* JADX WARN: Code duplicated, block: B:241:0x073e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0756  */
    /* JADX WARN: Code duplicated, block: B:246:0x075e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0774  */
    /* JADX WARN: Code duplicated, block: B:250:0x077a  */
    /* JADX WARN: Code duplicated, block: B:252:0x0788  */
    /* JADX WARN: Code duplicated, block: B:254:0x0790  */
    /* JADX WARN: Code duplicated, block: B:256:0x0794 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x0796  */
    /* JADX WARN: Code duplicated, block: B:258:0x079c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:261:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:263:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:265:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:267:0x07ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:280:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:282:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:283:0x0829  */
    /* JADX WARN: Code duplicated, block: B:284:0x0837  */
    /* JADX WARN: Code duplicated, block: B:286:0x084d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0855  */
    /* JADX WARN: Code duplicated, block: B:290:0x085f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x0861  */
    /* JADX WARN: Code duplicated, block: B:292:0x0867  */
    /* JADX WARN: Code duplicated, block: B:295:0x0876  */
    /* JADX WARN: Code duplicated, block: B:297:0x087e  */
    /* JADX WARN: Code duplicated, block: B:299:0x0886 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:310:0x08b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:312:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:314:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:317:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:319:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:321:0x08df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:334:0x0914  */
    /* JADX WARN: Code duplicated, block: B:335:0x091b  */
    /* JADX WARN: Code duplicated, block: B:337:0x0930  */
    /* JADX WARN: Code duplicated, block: B:339:0x093b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:341:0x0945  */
    /* JADX WARN: Code duplicated, block: B:342:0x0947  */
    /* JADX WARN: Code duplicated, block: B:349:0x095a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x095c  */
    /* JADX WARN: Code duplicated, block: B:352:0x0968  */
    /* JADX WARN: Code duplicated, block: B:353:0x096a  */
    /* JADX WARN: Code duplicated, block: B:356:0x0971  */
    /* JADX WARN: Code duplicated, block: B:358:0x0979  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:360:0x0983  */
    /* JADX WARN: Code duplicated, block: B:361:0x0985  */
    /* JADX WARN: Code duplicated, block: B:364:0x0990  */
    /* JADX WARN: Code duplicated, block: B:366:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:368:0x09b0 A[LOOP:13: B:367:0x09ae->B:368:0x09b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:373:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:375:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:377:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:379:0x09db A[LOOP:14: B:376:0x09d1->B:379:0x09db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:382:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:384:0x0a05 A[LOOP:15: B:383:0x0a03->B:384:0x0a05, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:389:0x0a19 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a30 A[LOOP:16: B:391:0x0a26->B:394:0x0a30, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:395:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a55 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:399:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:400:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:404:0x0a89 A[LOOP:17: B:403:0x0a87->B:404:0x0a89, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:410:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:412:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:414:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:416:0x0ac1 A[LOOP:18: B:413:0x0ab5->B:416:0x0ac1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:417:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:419:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:421:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:423:0x0af1 A[LOOP:19: B:422:0x0aef->B:423:0x0af1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:428:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:430:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:432:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b25 A[LOOP:20: B:431:0x0b1b->B:434:0x0b25, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:435:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:439:0x0b52 A[LOOP:21: B:438:0x0b50->B:439:0x0b52, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:444:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:446:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b88 A[LOOP:22: B:447:0x0b7e->B:450:0x0b88, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:451:0x0b96 A[PHI: r0 r3 r4 r8 r10 r12 r13 r14 r16 r24 r33
      0x0b96: PHI (r0v50 int) = (r0v19 int), (r0v23 int), (r0v31 int), (r0v37 int), (r12v41 int), (r0v55 int) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r3v89 boolean) = (r3v53 boolean), (r3v57 boolean), (r3v63 boolean), (r3v71 boolean), (r3v84 boolean), (r3v94 boolean) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r4v59 byte[]) = (r4v18 byte[]), (r4v20 byte[]), (r4v28 byte[]), (r4v35 byte[]), (r4v56 byte[]), (r4v63 byte[]) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r8v87 int) = (r8v57 int), (r8v59 int), (r8v64 int), (r8v69 int), (r8v83 int), (r8v93 int) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r10v79 int) = (r10v50 int), (r10v52 int), (r10v55 int), (r10v59 int), (r10v75 int), (r10v85 int) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r12v67 int) = (r12v42 int), (r12v44 int), (r12v54 int), (r12v59 int), (r14v39 int), (r12v71 int) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r13v84 sun.misc.Unsafe) = 
      (r13v64 sun.misc.Unsafe)
      (r13v66 sun.misc.Unsafe)
      (r13v71 sun.misc.Unsafe)
      (r13v76 sun.misc.Unsafe)
      (r13v82 sun.misc.Unsafe)
      (r13v88 sun.misc.Unsafe)
     binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r14v56 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0) = 
      (r14v40 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
      (r14v42 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
      (r14v47 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
      (r14v52 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
      (r14v55 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
      (r14v60 com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0)
     binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r16v78 int[]) = (r16v59 int[]), (r16v61 int[]), (r16v66 int[]), (r16v71 int[]), (r20v8 int[]), (r16v84 int[]) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r24v28 java.lang.Object[]) = 
      (r24v6 java.lang.Object[])
      (r24v8 java.lang.Object[])
      (r24v13 java.lang.Object[])
      (r24v18 java.lang.Object[])
      (r24v24 java.lang.Object[])
      (r24v32 java.lang.Object[])
     binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]
      0x0b96: PHI (r33v19 int) = (r33v0 int), (r33v2 int), (r33v7 int), (r33v12 int), (r13v63 int), (r33v23 int) binds: [B:445:0x0b6d, B:418:0x0acf, B:363:0x098b, B:334:0x0914, B:211:0x068f, B:193:0x061a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:462:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:465:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:467:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:469:0x0c17 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:470:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c23  */
    /* JADX WARN: Code duplicated, block: B:473:0x0c53  */
    /* JADX WARN: Code duplicated, block: B:474:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:476:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:480:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c8d  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:485:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:491:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:492:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:494:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:495:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:497:0x0d05  */
    /* JADX WARN: Code duplicated, block: B:498:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:499:0x0d26  */
    /* JADX WARN: Code duplicated, block: B:501:0x0d33  */
    /* JADX WARN: Code duplicated, block: B:503:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d3f  */
    /* JADX WARN: Code duplicated, block: B:513:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d6c  */
    /* JADX WARN: Code duplicated, block: B:517:0x0d76  */
    /* JADX WARN: Code duplicated, block: B:518:0x0d78  */
    /* JADX WARN: Code duplicated, block: B:520:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:522:0x0d90  */
    /* JADX WARN: Code duplicated, block: B:523:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:525:0x0dac  */
    /* JADX WARN: Code duplicated, block: B:526:0x0dbe  */
    /* JADX WARN: Code duplicated, block: B:528:0x0dc7  */
    /* JADX WARN: Code duplicated, block: B:529:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:531:0x0de1  */
    /* JADX WARN: Code duplicated, block: B:532:0x0df2  */
    /* JADX WARN: Code duplicated, block: B:534:0x0dfc  */
    /* JADX WARN: Code duplicated, block: B:535:0x0e11  */
    /* JADX WARN: Code duplicated, block: B:537:0x0e1b  */
    /* JADX WARN: Code duplicated, block: B:538:0x0e30 A[PHI: r7 r8 r13 r34 r39
      0x0e30: PHI (r7v50 int) = 
      (r7v30 int)
      (r7v31 int)
      (r7v32 int)
      (r7v33 int)
      (r7v34 int)
      (r7v35 int)
      (r7v36 int)
      (r7v37 int)
      (r7v42 int)
      (r7v51 int)
     binds: [B:536:0x0e19, B:533:0x0dfa, B:530:0x0ddf, B:527:0x0dc5, B:524:0x0daa, B:521:0x0d8e, B:514:0x0d6a, B:500:0x0d31, B:479:0x0c7c, B:469:0x0c17] A[DONT_GENERATE, DONT_INLINE]
      0x0e30: PHI (r8v123 int) = 
      (r8v102 int)
      (r8v103 int)
      (r8v104 int)
      (r8v105 int)
      (r8v106 int)
      (r8v107 int)
      (r8v108 int)
      (r8v109 int)
      (r8v114 int)
      (r8v124 int)
     binds: [B:536:0x0e19, B:533:0x0dfa, B:530:0x0ddf, B:527:0x0dc5, B:524:0x0daa, B:521:0x0d8e, B:514:0x0d6a, B:500:0x0d31, B:479:0x0c7c, B:469:0x0c17] A[DONT_GENERATE, DONT_INLINE]
      0x0e30: PHI (r13v110 int) = 
      (r13v90 int)
      (r13v91 int)
      (r13v92 int)
      (r13v93 int)
      (r13v94 int)
      (r13v95 int)
      (r13v96 int)
      (r13v97 int)
      (r13v102 int)
      (r13v111 int)
     binds: [B:536:0x0e19, B:533:0x0dfa, B:530:0x0ddf, B:527:0x0dc5, B:524:0x0daa, B:521:0x0d8e, B:514:0x0d6a, B:500:0x0d31, B:479:0x0c7c, B:469:0x0c17] A[DONT_GENERATE, DONT_INLINE]
      0x0e30: PHI (r34v24 sun.misc.Unsafe) = 
      (r34v6 sun.misc.Unsafe)
      (r34v7 sun.misc.Unsafe)
      (r34v8 sun.misc.Unsafe)
      (r34v9 sun.misc.Unsafe)
      (r34v10 sun.misc.Unsafe)
      (r34v11 sun.misc.Unsafe)
      (r34v12 sun.misc.Unsafe)
      (r34v13 sun.misc.Unsafe)
      (r34v18 sun.misc.Unsafe)
      (r34v25 sun.misc.Unsafe)
     binds: [B:536:0x0e19, B:533:0x0dfa, B:530:0x0ddf, B:527:0x0dc5, B:524:0x0daa, B:521:0x0d8e, B:514:0x0d6a, B:500:0x0d31, B:479:0x0c7c, B:469:0x0c17] A[DONT_GENERATE, DONT_INLINE]
      0x0e30: PHI (r39v18 int) = 
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v14 int)
      (r39v15 int)
      (r39v14 int)
     binds: [B:536:0x0e19, B:533:0x0dfa, B:530:0x0ddf, B:527:0x0dc5, B:524:0x0daa, B:521:0x0d8e, B:514:0x0d6a, B:500:0x0d31, B:479:0x0c7c, B:469:0x0c17] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:548:0x0e66  */
    /* JADX WARN: Code duplicated, block: B:550:0x0e70  */
    /* JADX WARN: Code duplicated, block: B:552:0x0e78  */
    /* JADX WARN: Code duplicated, block: B:553:0x0e8f  */
    /* JADX WARN: Code duplicated, block: B:554:0x0eae  */
    /* JADX WARN: Code duplicated, block: B:590:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x03fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x042d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x047f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x04a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0656 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x06bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x07de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x07d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x07ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x08a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0897 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x090e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0906 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0900 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x08f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0954 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x09bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0a13 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0aa0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0b03 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0b66 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0b99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0bd2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0e33 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x041f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x04f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x0bb9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0baf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0e4a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x057a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0bcf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0568 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x054c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x0605 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x060b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x060b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x07d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x07c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x07bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x089d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x088c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0888 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x08e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x089d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x08e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x094f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x094f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x094f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x0a9c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x089f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:0x089f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x0b97 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0265  */
    /* JADX WARN: Code duplicated, block: B:79:0x026d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0271  */
    /* JADX WARN: Code duplicated, block: B:82:0x027f  */
    /* JADX WARN: Code duplicated, block: B:84:0x028a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0291  */
    /* JADX WARN: Code duplicated, block: B:88:0x0299 A[LOOP:23: B:85:0x028f->B:88:0x0299, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c9 A[LOOP:25: B:94:0x02bf->B:97:0x02c9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r11v25 java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:173)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:280)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:129)
    	at java.base/java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:527)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:513)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:637)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:173)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference failed for: r13v121 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v58, types: [java.lang.Object] */
    public final int s(Object obj, byte[] bArr, int i10, int i11, int i12, C2340w0 c2340w0) throws C2321s1 {
        Q1<T> q10;
        Object[] objArr;
        int i13;
        Object obj2;
        Unsafe unsafe;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        int i18;
        int iW;
        int i19;
        int i20;
        int i21;
        C2340w0 c2340w1;
        int i22;
        int i23;
        Q1<T> q11;
        U0 u10;
        U0 u11;
        C2267h1 c2267h1A;
        int i24;
        int i25;
        int iX;
        long j10;
        int i26;
        String str;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        Unsafe unsafe2;
        int i32;
        int i33;
        int i34;
        boolean z10;
        int iJ;
        int i35;
        int iH;
        int i36;
        int i37;
        int iJ2;
        boolean z11;
        int i38;
        int i39;
        int i40;
        int i41;
        int length;
        int i42;
        char[] cArr;
        int i43;
        int i44;
        int i45;
        byte b10;
        byte b11;
        byte b12;
        int i46;
        int iA;
        C2340w0 c2340w2;
        int i47;
        Unsafe unsafe3;
        int i48;
        Unsafe unsafe4;
        Unsafe unsafe5;
        int i49;
        int i50;
        int i51;
        int i52;
        Unsafe unsafe6;
        long j11;
        Unsafe unsafe7;
        InterfaceC2307p1 interfaceC2307p1;
        int i53;
        int i54;
        byte[] bArr2;
        boolean z12;
        int iJ3;
        R0 r10;
        int iJ4;
        R0 r11;
        int i55;
        C2232a1 c2232a1;
        int iJ5;
        C2232a1 c2232a2;
        int i56;
        int i57;
        int i58;
        C1 c10;
        int iJ6;
        int i59;
        C1 c11;
        int i60;
        byte[] bArr3;
        boolean z13;
        int i61;
        C1 c12;
        int iJ7;
        C1 c13;
        int i62;
        C2277j1 c2277j1;
        int iJ8;
        C2277j1 c2277j2;
        int i63;
        C2350y0 c2350y0;
        boolean z14;
        int iJ9;
        boolean z15;
        C2350y0 c2350y1;
        int i64;
        boolean z16;
        int i65;
        int i66;
        int i67;
        int iJ10;
        int i68;
        int i69;
        int i70;
        ?? r12;
        int iJ11;
        int i71;
        int i72;
        C2340w0 c2340w3;
        int i73;
        boolean z17;
        int i74;
        int iJ12;
        int i75;
        byte[] bArr4;
        int iL;
        InterfaceC2292m1 interfaceC2292m1A;
        int i76;
        byte[] bArr5;
        int size;
        int i77;
        int i78;
        Object objR;
        Integer num;
        int iIntValue;
        byte[] bArr6;
        C2277j1 c2277j3;
        int iJ13;
        C2277j1 c2277j4;
        int i79;
        C1 c14;
        int iJ14;
        C1 c15;
        int i80;
        int i81;
        InterfaceC2263g2 interfaceC2263g2B;
        C2340w0 c2340w4;
        Unsafe unsafe8;
        int i82;
        C2340w0 c2340w5;
        int iJ15;
        int i83;
        byte[] bArr7;
        Unsafe unsafe9;
        Object object;
        Unsafe unsafe10;
        int i84;
        long j12;
        int i85;
        int iM;
        boolean z18;
        int iJ16;
        int i86;
        int i87;
        int i88;
        int iA2;
        int i89;
        InterfaceC2292m1 interfaceC2292m1A2;
        InterfaceC2307p1 interfaceC2307p1U;
        Q1<T> q12 = this;
        Object obj3 = obj;
        byte[] bArr8 = bArr;
        i11 = i11;
        i12 = i12;
        C2340w0 c2340w6 = c2340w0;
        int i90 = 3;
        if (!q(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        Unsafe unsafe11 = f19164m;
        int i91 = i10;
        int i92 = -1;
        int i93 = 0;
        int i94 = 1048575;
        int i95 = 0;
        int i96 = 0;
        while (true) {
            Object[] objArr2 = q12.f19166b;
            int[] iArr2 = q12.f19165a;
            if (i91 < i11) {
                int iK = i91 + 1;
                int i97 = bArr8[i91];
                if (i97 < 0) {
                    iK = C2345x0.k(i97, bArr8, iK, c2340w6);
                    i97 = c2340w6.f19345a;
                }
                int i98 = i97 >>> 3;
                int i99 = q12.f19168d;
                int i100 = q12.f19167c;
                if (i98 > i92) {
                    iW = (i98 < i100 || i98 > i99) ? -1 : q12.w(i98, i93 / i90);
                    i17 = 0;
                } else {
                    if (i98 < i100 || i98 > i99) {
                        i17 = 0;
                        i18 = -1;
                        iW = -1;
                    } else {
                        i17 = 0;
                        iW = q12.w(i98, 0);
                    }
                    if (iW == i18) {
                        i24 = i97 & 7;
                        i25 = iArr2[iW + 1];
                        iX = x(i25);
                        j10 = i25 & 1048575;
                        i26 = i97;
                        str = "Protocol message had invalid UTF-8.";
                        if (iX <= 17) {
                            int i101 = iArr2[iW + 2];
                            i27 = 1 << (i101 >>> 20);
                            i28 = 1048575;
                            i29 = i101 & 1048575;
                            i30 = i94;
                            if (i29 != i30) {
                                if (i30 != 1048575) {
                                    unsafe11.putInt(obj3, i30, i95);
                                    i28 = 1048575;
                                }
                                if (i29 == i28) {
                                    i31 = 0;
                                } else {
                                    i31 = unsafe11.getInt(obj3, i29);
                                }
                                i94 = i29;
                            } else {
                                i31 = i95;
                                i94 = i30;
                            }
                            switch (iX) {
                                case 0:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 1) {
                                        iJ = iK + 8;
                                        int i102 = i31 | i27;
                                        C2357z2.l(obj3, j10, Double.longBitsToDouble(C2345x0.q(iK, bArr8)));
                                        i90 = 3;
                                        i92 = i32;
                                        i96 = i33 == true ? 1 : 0;
                                        i95 = i102;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                        c2340w2 = c2340w0;
                                        i91 = iJ;
                                        c2340w6 = c2340w2;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 1:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i35 = 3;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 5) {
                                        iH = iK + 4;
                                        i36 = i31 | i27;
                                        C2357z2.m(obj3, j10, Float.intBitsToFloat(C2345x0.c(iK, bArr8)));
                                        c2340w6 = c2340w0;
                                        i92 = i32;
                                        i96 = i33;
                                        i91 = iH;
                                        i95 = i36;
                                        i90 = i35;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 0) {
                                        int i103 = i31 | i27;
                                        int iM2 = C2345x0.m(bArr8, iK, c2340w0);
                                        unsafe2.putLong(obj, j10, c2340w0.f19346b);
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i91 = iM2;
                                        i90 = 3;
                                        i96 = i33 == true ? 1 : 0;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                        int i104 = i94;
                                        i95 = i103;
                                        i92 = i32;
                                        i94 = i104;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i35 = 3;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 0) {
                                        i37 = i31 | i27;
                                        iJ2 = C2345x0.j(bArr8, iK, c2340w0);
                                        unsafe2.putInt(obj3, j10, c2340w0.f19345a);
                                        c2340w6 = c2340w0;
                                        i92 = i32;
                                        i96 = i33;
                                        i95 = i37;
                                        i91 = iJ2;
                                        i90 = i35;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 1) {
                                        int i105 = i31 | i27;
                                        unsafe2.putLong(obj, j10, C2345x0.q(iK, bArr8));
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i91 = iK + 8;
                                        i90 = 3;
                                        i92 = i32;
                                        i94 = i94;
                                        i96 = i33 == true ? 1 : 0;
                                        unsafe11 = unsafe2;
                                        i95 = i105;
                                        i93 = i34;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i35 = 3;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 5) {
                                        iH = iK + 4;
                                        i36 = i31 | i27;
                                        unsafe2.putInt(obj3, j10, C2345x0.c(iK, bArr8));
                                        c2340w6 = c2340w0;
                                        i92 = i32;
                                        i96 = i33;
                                        i91 = iH;
                                        i95 = i36;
                                        i90 = i35;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 7:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i35 = 3;
                                    i34 = iW;
                                    z10 = false;
                                    if (i24 == 0) {
                                        i37 = i31 | i27;
                                        iJ2 = C2345x0.m(bArr8, iK, c2340w0);
                                        if (c2340w0.f19346b != 0) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        C2357z2.k(obj3, j10, z11);
                                        c2340w6 = c2340w0;
                                        i92 = i32;
                                        i96 = i33;
                                        i95 = i37;
                                        i91 = iJ2;
                                        i90 = i35;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                    } else {
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 8:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i38 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    i39 = i98;
                                    if (i24 == 2) {
                                        if ((i25 & 536870912) != 0) {
                                            iH = C2345x0.j(bArr8, iK, c2340w0);
                                            i40 = c2340w0.f19345a;
                                            if (i40 >= 0) {
                                                throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            i41 = i31 | i27;
                                            if (i40 == 0) {
                                                c2340w0.f19347c = "";
                                                i44 = i41;
                                                i32 = i39;
                                                i33 = i38 == true ? 1 : 0;
                                                i35 = 3;
                                            } else {
                                                length = bArr8.length;
                                                C2 c16 = E2.f19141a;
                                                if ((iH | i40 | ((length - iH) - i40)) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iH), Integer.valueOf(i40)));
                                                }
                                                i42 = iH + i40;
                                                cArr = new char[i40];
                                                i43 = 0;
                                                while (iH < i42) {
                                                    b12 = bArr8[iH];
                                                    if (K6.C.j(b12)) {
                                                        iH++;
                                                        cArr[i43] = (char) b12;
                                                        i39 = i39;
                                                        i43++;
                                                    } else {
                                                        i32 = i39;
                                                        while (iH < i42) {
                                                            i45 = iH + 1;
                                                            b10 = bArr8[iH];
                                                            if (K6.C.j(b10)) {
                                                                cArr[i43] = (char) b10;
                                                                i43++;
                                                                iH = i45;
                                                                while (iH < i42) {
                                                                    b11 = bArr8[iH];
                                                                    if (K6.C.j(b11)) {
                                                                        iH++;
                                                                        cArr[i43] = (char) b11;
                                                                        i43++;
                                                                    }
                                                                }
                                                            } else {
                                                                int i106 = i41;
                                                                if (b10 < -32) {
                                                                    ?? r19 = i38 == true ? 1 : 0;
                                                                    str = str;
                                                                    if (b10 < -16) {
                                                                        if (i45 < i42 - 1) {
                                                                            throw new C2321s1(str);
                                                                        }
                                                                        int i107 = iH + 2;
                                                                        iH += 3;
                                                                        K6.C.h(b10, bArr8[i45], bArr8[i107], cArr, i43);
                                                                        i43++;
                                                                    } else {
                                                                        if (i45 < i42 - 2) {
                                                                            throw new C2321s1(str);
                                                                        }
                                                                        byte b13 = bArr8[i45];
                                                                        int i108 = iH + 3;
                                                                        byte b14 = bArr8[iH + 2];
                                                                        iH += 4;
                                                                        K6.C.e(b10, b13, b14, bArr8[i108], cArr, i43);
                                                                        i43 += 2;
                                                                    }
                                                                    i38 = r19 == true ? 1 : 0;
                                                                } else {
                                                                    if (i45 < i42) {
                                                                        throw new C2321s1(str);
                                                                    }
                                                                    iH += 2;
                                                                    K6.C.i(b10, bArr8[i45], cArr, i43);
                                                                    i43++;
                                                                }
                                                                i41 = i106;
                                                            }
                                                        }
                                                        i44 = i41;
                                                        i33 = i38 == true ? 1 : 0;
                                                        i35 = 3;
                                                        c2340w0.f19347c = new String(cArr, 0, i43);
                                                        iH = i42;
                                                    }
                                                }
                                                i32 = i39;
                                                while (iH < i42) {
                                                    i45 = iH + 1;
                                                    b10 = bArr8[iH];
                                                    if (K6.C.j(b10)) {
                                                        cArr[i43] = (char) b10;
                                                        i43++;
                                                        iH = i45;
                                                        while (iH < i42) {
                                                            b11 = bArr8[iH];
                                                            if (K6.C.j(b11)) {
                                                                iH++;
                                                                cArr[i43] = (char) b11;
                                                                i43++;
                                                            }
                                                        }
                                                    } else {
                                                        int i109 = i41;
                                                        if (b10 < -32) {
                                                            ?? r110 = i38 == true ? 1 : 0;
                                                            str = str;
                                                            if (b10 < -16) {
                                                                if (i45 < i42 - 1) {
                                                                    throw new C2321s1(str);
                                                                }
                                                                int i1010 = iH + 2;
                                                                iH += 3;
                                                                K6.C.h(b10, bArr8[i45], bArr8[i1010], cArr, i43);
                                                                i43++;
                                                            } else {
                                                                if (i45 < i42 - 2) {
                                                                    throw new C2321s1(str);
                                                                }
                                                                byte b15 = bArr8[i45];
                                                                int i1011 = iH + 3;
                                                                byte b16 = bArr8[iH + 2];
                                                                iH += 4;
                                                                K6.C.e(b10, b15, b16, bArr8[i1011], cArr, i43);
                                                                i43 += 2;
                                                            }
                                                            i38 = r110 == true ? 1 : 0;
                                                        } else {
                                                            if (i45 < i42) {
                                                                throw new C2321s1(str);
                                                            }
                                                            iH += 2;
                                                            K6.C.i(b10, bArr8[i45], cArr, i43);
                                                            i43++;
                                                        }
                                                        i41 = i109;
                                                    }
                                                }
                                                i44 = i41;
                                                i33 = i38 == true ? 1 : 0;
                                                i35 = 3;
                                                c2340w0.f19347c = new String(cArr, 0, i43);
                                                iH = i42;
                                            }
                                            i36 = i44;
                                        } else {
                                            i32 = i39;
                                            i33 = i38 == true ? 1 : 0;
                                            i35 = 3;
                                            i36 = i31 | i27;
                                            iH = C2345x0.h(bArr8, iK, c2340w0);
                                        }
                                        unsafe2.putObject(obj3, j10, c2340w0.f19347c);
                                        c2340w6 = c2340w0;
                                        i92 = i32;
                                        i96 = i33;
                                        i91 = iH;
                                        i95 = i36;
                                        i90 = i35;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                    } else {
                                        i32 = i39;
                                        i33 = i38;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 9:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i38 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    i39 = i98;
                                    if (i24 == 2) {
                                        int i110 = i31 | i27;
                                        Object objC = q12.C(i34, obj3);
                                        i11 = i11;
                                        int iO = C2345x0.o(objC, q12.B(i34), bArr, iK, i11, c2340w0);
                                        q12.l(i34, obj3, objC);
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i96 = i38 == true ? 1 : 0;
                                        i94 = i94;
                                        i90 = 3;
                                        i91 = iO;
                                        i95 = i110;
                                        unsafe11 = unsafe2;
                                        i92 = i39;
                                        i93 = i34;
                                    } else {
                                        i32 = i39;
                                        i33 = i38;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 10:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i38 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    i39 = i98;
                                    if (i24 == 2) {
                                        i46 = i31 | i27;
                                        iA = C2345x0.a(bArr8, iK, c2340w0);
                                        unsafe2.putObject(obj3, j10, c2340w0.f19347c);
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i92 = i39;
                                        i96 = i38;
                                        i94 = i94;
                                        i95 = i46;
                                        i91 = iA;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                        i90 = 3;
                                    } else {
                                        i32 = i39;
                                        i33 = i38;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 12:
                                    c2340w0 = c2340w0;
                                    unsafe2 = unsafe11;
                                    i38 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    i39 = i98;
                                    if (i24 == 0) {
                                        iJ = C2345x0.j(bArr8, iK, c2340w0);
                                        i47 = c2340w0.f19345a;
                                        InterfaceC2292m1 interfaceC2292m1A3 = q12.A(i34);
                                        if ((i25 & Integer.MIN_VALUE) != 0 || interfaceC2292m1A3 == null || interfaceC2292m1A3.a(i47)) {
                                            int i111 = i31 | i27;
                                            unsafe2.putInt(obj3, j10, i47);
                                            i92 = i39;
                                            i96 = i38 == true ? 1 : 0;
                                            i90 = 3;
                                            i95 = i111;
                                            unsafe11 = unsafe2;
                                            i93 = i34;
                                        } else {
                                            t(obj).d(i38 == true ? 1 : 0, Long.valueOf(i47));
                                            i11 = i11;
                                            i12 = i12;
                                            i92 = i39;
                                            i96 = i38 == true ? 1 : 0;
                                            i94 = i94;
                                            i95 = i31;
                                            unsafe11 = unsafe2;
                                            i93 = i34;
                                            i90 = 3;
                                        }
                                        c2340w2 = c2340w0;
                                        i91 = iJ;
                                        c2340w6 = c2340w2;
                                    } else {
                                        i32 = i39;
                                        i33 = i38;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 15:
                                    c2340w0 = c2340w0;
                                    unsafe3 = unsafe11;
                                    i38 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    i39 = i98;
                                    if (i24 == 0) {
                                        i46 = i31 | i27;
                                        iA = C2345x0.j(bArr8, iK, c2340w0);
                                        unsafe2 = unsafe3;
                                        unsafe2.putInt(obj3, j10, L0.a(c2340w0.f19345a));
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i92 = i39;
                                        i96 = i38;
                                        i94 = i94;
                                        i95 = i46;
                                        i91 = iA;
                                        unsafe11 = unsafe2;
                                        i93 = i34;
                                        i90 = 3;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i32 = i39;
                                        i33 = i38;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                case 16:
                                    i48 = iW;
                                    unsafe4 = unsafe11;
                                    if (i24 == 0) {
                                        int i112 = i31 | i27;
                                        int iM3 = C2345x0.m(bArr8, iK, c2340w0);
                                        i34 = i48;
                                        unsafe4.putLong(obj, j10, L0.b(c2340w0.f19346b));
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i92 = i98;
                                        i96 = i26 == true ? 1 : 0;
                                        unsafe11 = unsafe4;
                                        i94 = i94;
                                        i90 = 3;
                                        i95 = i112;
                                        i91 = iM3;
                                        i93 = i34;
                                    } else {
                                        i34 = i48;
                                        i33 = i26 == true ? 1 : 0;
                                        unsafe2 = unsafe4;
                                        i32 = i98;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                                default:
                                    if (i24 == 3) {
                                        int i113 = i31 | i27;
                                        Object objC2 = q12.C(iW, obj3);
                                        int i114 = iW;
                                        i91 = C2345x0.n(objC2, q12.B(iW), bArr, iK, i11, (i98 << 3) | 4, c2340w0);
                                        q12.l(i114, obj3, objC2);
                                        i93 = i114;
                                        i92 = i98;
                                        i96 = i26 == true ? 1 : 0;
                                        unsafe11 = unsafe11;
                                        i94 = i94;
                                        i90 = 3;
                                        i11 = i11;
                                        i12 = i12;
                                        c2340w6 = c2340w0;
                                        i95 = i113;
                                    } else {
                                        unsafe2 = unsafe11;
                                        i32 = i98;
                                        i33 = i26 == true ? 1 : 0;
                                        i34 = iW;
                                        z10 = false;
                                        objArr = objArr2;
                                        i22 = iK;
                                        unsafe = unsafe2;
                                        i19 = i34;
                                        i21 = i32;
                                        i14 = i94;
                                        iArr = iArr2;
                                        i95 = i31;
                                        obj2 = obj3;
                                        c2340w1 = c2340w0;
                                        i16 = i33;
                                        i20 = i12;
                                    }
                                    break;
                            }
                        } else {
                            iArr = iArr2;
                            unsafe5 = unsafe11;
                            i49 = i94;
                            i50 = iW;
                            if (iX == 27) {
                                i14 = i49;
                                i19 = i50;
                                i51 = i26 == true ? 1 : 0;
                                i52 = i98;
                                unsafe6 = unsafe5;
                                if (iX <= 49) {
                                    j11 = i25;
                                    unsafe7 = f19164m;
                                    interfaceC2307p1 = (InterfaceC2307p1) unsafe7.getObject(obj3, j10);
                                    if (interfaceC2307p1.zzc()) {
                                        int size2 = interfaceC2307p1.size();
                                        InterfaceC2307p1 interfaceC2307p1U2 = interfaceC2307p1.u(size2 != 0 ? size2 + size2 : 10);
                                        unsafe7.putObject(obj3, j10, interfaceC2307p1U2);
                                        interfaceC2307p1 = interfaceC2307p1U2;
                                    }
                                    switch (iX) {
                                        case 18:
                                        case 35:
                                            objArr = objArr2;
                                            i53 = i11;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            bArr2 = bArr;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                r11 = (R0) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                                i55 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i55) {
                                                    r11.c(Double.longBitsToDouble(C2345x0.q(iJ3, bArr2)));
                                                    iJ3 += 8;
                                                }
                                                if (iJ3 != i55) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                z12 = true;
                                            } else {
                                                z12 = true;
                                                if (i24 == 1) {
                                                    iJ3 = i54 + 8;
                                                    r10 = (R0) interfaceC2307p1;
                                                    r10.c(Double.longBitsToDouble(C2345x0.q(i54, bArr2)));
                                                    while (iJ3 < i53) {
                                                        iJ4 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            r10.c(Double.longBitsToDouble(C2345x0.q(iJ4, bArr2)));
                                                            iJ3 = iJ4 + 8;
                                                        }
                                                    }
                                                } else {
                                                    iJ3 = i54;
                                                }
                                            }
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                                        case Build.API_LEVELS.API_36 /* 36 */:
                                            objArr = objArr2;
                                            i53 = i11;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            bArr2 = bArr;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if (i24 == 5) {
                                                    iJ3 = i54 + 4;
                                                    c2232a1 = (C2232a1) interfaceC2307p1;
                                                    c2232a1.d(Float.intBitsToFloat(C2345x0.c(i54, bArr2)));
                                                    while (iJ3 < i53) {
                                                        iJ5 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            c2232a1.d(Float.intBitsToFloat(C2345x0.c(iJ5, bArr2)));
                                                            iJ3 = iJ5 + 4;
                                                        }
                                                    }
                                                }
                                                z12 = true;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c2232a2 = (C2232a1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                                i56 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i56) {
                                                    c2232a2.d(Float.intBitsToFloat(C2345x0.c(iJ3, bArr2)));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i56) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            z12 = true;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            objArr = objArr2;
                                            i53 = i11;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i57 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            bArr2 = bArr;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                i58 = i57 == true ? 1 : 0;
                                                if (i24 == 0) {
                                                    c10 = (C1) interfaceC2307p1;
                                                    iJ3 = C2345x0.m(bArr2, i54, c2340w1);
                                                    c10.d(c2340w1.f19346b);
                                                    while (true) {
                                                        if (iJ3 < i53) {
                                                            iJ6 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                            i59 = c2340w1.f19345a;
                                                            i51 = i58 == true ? 1 : 0;
                                                            if (i51 == i59) {
                                                                iJ3 = C2345x0.m(bArr2, iJ6, c2340w1);
                                                                c10.d(c2340w1.f19346b);
                                                                i58 = i51 == true ? 1 : 0;
                                                            }
                                                        }
                                                    }
                                                    z12 = true;
                                                    if (iJ3 != i54) {
                                                        obj3 = obj;
                                                        i12 = i12;
                                                        i91 = iJ3;
                                                        bArr8 = bArr2;
                                                        i11 = i53;
                                                        i96 = i51;
                                                        i94 = i14;
                                                        i92 = i52;
                                                        i90 = 3;
                                                        i93 = i19;
                                                        q12 = this;
                                                        c2340w2 = c2340w1;
                                                        c2340w6 = c2340w2;
                                                    } else {
                                                        obj2 = obj;
                                                        i22 = iJ3;
                                                        i16 = i51;
                                                        unsafe = unsafe11;
                                                        i21 = i52;
                                                        i20 = i12;
                                                    }
                                                } else {
                                                    i51 = i58 == true ? 1 : 0;
                                                    z12 = true;
                                                    iJ3 = i54;
                                                    if (iJ3 != i54) {
                                                        obj3 = obj;
                                                        i12 = i12;
                                                        i91 = iJ3;
                                                        bArr8 = bArr2;
                                                        i11 = i53;
                                                        i96 = i51;
                                                        i94 = i14;
                                                        i92 = i52;
                                                        i90 = 3;
                                                        i93 = i19;
                                                        q12 = this;
                                                        c2340w2 = c2340w1;
                                                        c2340w6 = c2340w2;
                                                    } else {
                                                        obj2 = obj;
                                                        i22 = iJ3;
                                                        i16 = i51;
                                                        unsafe = unsafe11;
                                                        i21 = i52;
                                                        i20 = i12;
                                                    }
                                                }
                                            } else {
                                                c11 = (C1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                                i60 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i60) {
                                                    iJ3 = C2345x0.m(bArr2, iJ3, c2340w1);
                                                    c11.d(c2340w1.f19346b);
                                                    i57 = i57 == true ? 1 : 0;
                                                }
                                                i58 = i57;
                                                if (iJ3 != i60) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i51 = i58;
                                            z12 = true;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case Build.API_LEVELS.API_22 /* 22 */:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            z13 = true;
                                            i61 = i11;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if (i24 == 0) {
                                                    i53 = i61;
                                                    iJ3 = C2345x0.l(i51 == true ? 1 : 0, bArr, i54, i11, interfaceC2307p1, c2340w0);
                                                    bArr2 = bArr3;
                                                }
                                                i53 = i61;
                                                bArr2 = bArr3;
                                                z12 = z13;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                iJ3 = C2345x0.g(bArr3, i54, interfaceC2307p1, c2340w1);
                                                i53 = i61;
                                                bArr2 = bArr3;
                                            }
                                            z12 = z13;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case Build.API_LEVELS.API_23 /* 23 */:
                                        case 32:
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case 46:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            z13 = true;
                                            i61 = i11;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if (i24 == 1) {
                                                    iJ3 = i54 + 8;
                                                    c12 = (C1) interfaceC2307p1;
                                                    c12.d(C2345x0.q(i54, bArr3));
                                                    while (iJ3 < i61) {
                                                        iJ7 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            c12.d(C2345x0.q(iJ7, bArr3));
                                                            iJ3 = iJ7 + 8;
                                                        }
                                                    }
                                                }
                                                i53 = i61;
                                                bArr2 = bArr3;
                                                z12 = z13;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c13 = (C1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                                i62 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i62) {
                                                    c13.d(C2345x0.q(iJ3, bArr3));
                                                    iJ3 += 8;
                                                }
                                                if (iJ3 != i62) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 45:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            z13 = true;
                                            i61 = i11;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if (i24 == 5) {
                                                    iJ3 = i54 + 4;
                                                    c2277j1 = (C2277j1) interfaceC2307p1;
                                                    c2277j1.d(C2345x0.c(i54, bArr3));
                                                    while (iJ3 < i61) {
                                                        iJ8 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            c2277j1.d(C2345x0.c(iJ8, bArr3));
                                                            iJ3 = iJ8 + 4;
                                                        }
                                                    }
                                                }
                                                i53 = i61;
                                                bArr2 = bArr3;
                                                z12 = z13;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c2277j2 = (C2277j1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                                i63 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i63) {
                                                    c2277j2.d(C2345x0.c(iJ3, bArr3));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i63) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            z13 = true;
                                            i61 = i11;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if (i24 == 0) {
                                                    c2350y0 = (C2350y0) interfaceC2307p1;
                                                    iJ3 = C2345x0.m(bArr3, i54, c2340w1);
                                                    if (c2340w1.f19346b != 0) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    c2350y0.c(z14);
                                                    while (iJ3 < i61) {
                                                        iJ9 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            iJ3 = C2345x0.m(bArr3, iJ9, c2340w1);
                                                            if (c2340w1.f19346b != 0) {
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            c2350y0.c(z15);
                                                        }
                                                    }
                                                }
                                                i53 = i61;
                                                bArr2 = bArr3;
                                                z12 = z13;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c2350y1 = (C2350y0) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                                i64 = c2340w1.f19345a + iJ3;
                                                while (iJ3 < i64) {
                                                    iJ3 = C2345x0.m(bArr3, iJ3, c2340w1);
                                                    if (c2340w1.f19346b != 0) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    c2350y1.c(z16);
                                                }
                                                if (iJ3 != i64) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case 26:
                                            objArr = objArr2;
                                            i65 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            c2340w1 = c2340w0;
                                            if (i24 == 2) {
                                                if ((j11 & 536870912) == 0) {
                                                    i54 = i65;
                                                    iJ3 = C2345x0.j(bArr, i54, c2340w1);
                                                    i70 = c2340w1.f19345a;
                                                    if (i70 >= 0) {
                                                        throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i70 == 0) {
                                                        r12 = "";
                                                        interfaceC2307p1.add(r12);
                                                    } else {
                                                        r12 = r11;
                                                        interfaceC2307p1.add(new String(bArr, iJ3, i70, C2312q1.f19299a));
                                                        iJ3 += i70;
                                                    }
                                                    while (iJ3 < i11) {
                                                        iJ11 = C2345x0.j(bArr, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            iJ3 = C2345x0.j(bArr, iJ11, c2340w1);
                                                            i71 = c2340w1.f19345a;
                                                            if (i71 >= 0) {
                                                                throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i71 == 0) {
                                                                interfaceC2307p1.add(r12);
                                                            } else {
                                                                interfaceC2307p1.add(new String(bArr, iJ3, i71, C2312q1.f19299a));
                                                                iJ3 += i71;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    i54 = i65;
                                                    iJ3 = C2345x0.j(bArr, i54, c2340w1);
                                                    i66 = c2340w1.f19345a;
                                                    if (i66 >= 0) {
                                                        throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i66 == 0) {
                                                        interfaceC2307p1.add(r11);
                                                    } else {
                                                        i67 = iJ3 + i66;
                                                        if (E2.d(iJ3, i67, bArr)) {
                                                            throw new C2321s1(str);
                                                        }
                                                        interfaceC2307p1.add(new String(bArr, iJ3, i66, C2312q1.f19299a));
                                                        iJ3 = i67;
                                                    }
                                                    while (iJ3 < i11) {
                                                        iJ10 = C2345x0.j(bArr, iJ3, c2340w1);
                                                        if (i51 == c2340w1.f19345a) {
                                                            iJ3 = C2345x0.j(bArr, iJ10, c2340w1);
                                                            i68 = c2340w1.f19345a;
                                                            if (i68 >= 0) {
                                                                throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i68 == 0) {
                                                                interfaceC2307p1.add(r11);
                                                            } else {
                                                                i69 = iJ3 + i68;
                                                                if (E2.d(iJ3, i69, bArr)) {
                                                                    throw new C2321s1(str);
                                                                }
                                                                interfaceC2307p1.add(new String(bArr, iJ3, i68, C2312q1.f19299a));
                                                                iJ3 = i69;
                                                            }
                                                        }
                                                    }
                                                }
                                                i53 = i11;
                                                bArr2 = bArr;
                                                z12 = true;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                i54 = i65;
                                                i53 = i11;
                                                z12 = true;
                                                bArr2 = bArr;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            }
                                            break;
                                        case 27:
                                            objArr = objArr2;
                                            i72 = i11;
                                            c2340w3 = c2340w0;
                                            i73 = iK;
                                            if (i24 == 2) {
                                                InterfaceC2263g2 interfaceC2263g2B2 = q12.B(i19);
                                                iArr = iArr;
                                                i19 = i19;
                                                i52 = i52;
                                                int iF = C2345x0.f(interfaceC2263g2B2, i51 == true ? 1 : 0, bArr, i73, i11, interfaceC2307p1, c2340w0);
                                                c2340w1 = c2340w3;
                                                unsafe11 = unsafe6;
                                                i53 = i72;
                                                z12 = true;
                                                bArr2 = bArr;
                                                iJ3 = iF;
                                                i51 = i51 == true ? 1 : 0;
                                                i54 = i73;
                                            } else {
                                                unsafe11 = unsafe6;
                                                bArr2 = bArr;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                iJ3 = i54;
                                            }
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case 28:
                                            objArr = objArr2;
                                            i72 = i11;
                                            c2340w3 = c2340w0;
                                            i73 = iK;
                                            z17 = true;
                                            if (i24 == 2) {
                                                iJ3 = C2345x0.j(bArr, i73, c2340w3);
                                                i74 = c2340w3.f19345a;
                                                if (i74 >= 0) {
                                                    throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i74 <= bArr.length - iJ3) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i74 == 0) {
                                                    interfaceC2307p1.add(H0.f19146b);
                                                } else {
                                                    interfaceC2307p1.add(H0.y(iJ3, i74, bArr));
                                                    iJ3 += i74;
                                                }
                                                while (iJ3 < i72) {
                                                    iJ12 = C2345x0.j(bArr, iJ3, c2340w3);
                                                    if (i51 == c2340w3.f19345a) {
                                                        bArr2 = bArr;
                                                        unsafe11 = unsafe6;
                                                        z12 = z17;
                                                        c2340w1 = c2340w3;
                                                        i53 = i72;
                                                        i54 = i73;
                                                        if (iJ3 != i54) {
                                                            obj3 = obj;
                                                            i12 = i12;
                                                            i91 = iJ3;
                                                            bArr8 = bArr2;
                                                            i11 = i53;
                                                            i96 = i51;
                                                            i94 = i14;
                                                            i92 = i52;
                                                            i90 = 3;
                                                            i93 = i19;
                                                            q12 = this;
                                                            c2340w2 = c2340w1;
                                                            c2340w6 = c2340w2;
                                                        } else {
                                                            obj2 = obj;
                                                            i22 = iJ3;
                                                            i16 = i51;
                                                            unsafe = unsafe11;
                                                            i21 = i52;
                                                            i20 = i12;
                                                        }
                                                        break;
                                                    } else {
                                                        iJ3 = C2345x0.j(bArr, iJ12, c2340w3);
                                                        i75 = c2340w3.f19345a;
                                                        if (i75 >= 0) {
                                                            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i75 <= bArr.length - iJ3) {
                                                            throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i75 == 0) {
                                                            interfaceC2307p1.add(H0.f19146b);
                                                        } else {
                                                            interfaceC2307p1.add(H0.y(iJ3, i75, bArr));
                                                            iJ3 += i75;
                                                        }
                                                    }
                                                }
                                                bArr2 = bArr;
                                                unsafe11 = unsafe6;
                                                z12 = z17;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                unsafe11 = unsafe6;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr4 = bArr;
                                            objArr = objArr2;
                                            i72 = i11;
                                            c2340w3 = c2340w0;
                                            i73 = iK;
                                            if (i24 == 2) {
                                                iL = C2345x0.g(bArr4, i73, interfaceC2307p1, c2340w3);
                                            } else if (i24 == 0) {
                                                bArr2 = bArr4;
                                                unsafe11 = unsafe6;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                iL = C2345x0.l(i51 == true ? 1 : 0, bArr, i73, i11, interfaceC2307p1, c2340w0);
                                            }
                                            interfaceC2292m1A = q12.A(i19);
                                            C2332u2 c2332u2 = C2268h2.f19250a;
                                            if (interfaceC2292m1A != null) {
                                                size = interfaceC2307p1.size();
                                                i77 = 0;
                                                i78 = 0;
                                                objR = null;
                                                while (i77 < size) {
                                                    num = (Integer) interfaceC2307p1.get(i77);
                                                    int i115 = iL;
                                                    iIntValue = num.intValue();
                                                    if (interfaceC2292m1A.a(iIntValue)) {
                                                        if (i77 != i78) {
                                                            interfaceC2307p1.set(i78, num);
                                                        }
                                                        i78++;
                                                    } else {
                                                        objR = C2268h2.r(obj, i52, iIntValue, objR);
                                                    }
                                                    i77++;
                                                    iL = i115;
                                                    bArr4 = bArr4;
                                                }
                                                i76 = iL;
                                                bArr5 = bArr4;
                                                z17 = true;
                                                if (i78 != size) {
                                                    interfaceC2307p1.subList(i78, size).clear();
                                                }
                                            } else {
                                                i76 = iL;
                                                bArr5 = bArr4;
                                                z17 = true;
                                            }
                                            iJ3 = i76;
                                            bArr2 = bArr5;
                                            unsafe11 = unsafe6;
                                            z12 = z17;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case Build.API_LEVELS.API_33 /* 33 */:
                                        case 47:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            i72 = i11;
                                            c2340w3 = c2340w0;
                                            i73 = iK;
                                            if (i24 == 2) {
                                                if (i24 == 0) {
                                                    c2277j3 = (C2277j1) interfaceC2307p1;
                                                    iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                                    c2277j3.d(L0.a(c2340w3.f19345a));
                                                    while (iJ3 < i72) {
                                                        iJ13 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                        if (i51 == c2340w3.f19345a) {
                                                            iJ3 = C2345x0.j(bArr6, iJ13, c2340w3);
                                                            c2277j3.d(L0.a(c2340w3.f19345a));
                                                        }
                                                    }
                                                }
                                                bArr2 = bArr6;
                                                unsafe11 = unsafe6;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c2277j4 = (C2277j1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                                i79 = c2340w3.f19345a + iJ3;
                                                while (iJ3 < i79) {
                                                    iJ3 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                    c2277j4.d(L0.a(c2340w3.f19345a));
                                                }
                                                if (iJ3 != i79) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            bArr2 = bArr6;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        case Build.API_LEVELS.API_34 /* 34 */:
                                        case 48:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            i72 = i11;
                                            c2340w3 = c2340w0;
                                            i73 = iK;
                                            if (i24 == 2) {
                                                if (i24 == 0) {
                                                    c14 = (C1) interfaceC2307p1;
                                                    iJ3 = C2345x0.m(bArr6, i73, c2340w3);
                                                    c14.d(L0.b(c2340w3.f19346b));
                                                    while (iJ3 < i72) {
                                                        iJ14 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                        if (i51 == c2340w3.f19345a) {
                                                            iJ3 = C2345x0.m(bArr6, iJ14, c2340w3);
                                                            c14.d(L0.b(c2340w3.f19346b));
                                                        }
                                                    }
                                                }
                                                bArr2 = bArr6;
                                                unsafe11 = unsafe6;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                c15 = (C1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                                i80 = c2340w3.f19345a + iJ3;
                                                while (iJ3 < i80) {
                                                    iJ3 = C2345x0.m(bArr6, iJ3, c2340w3);
                                                    c15.d(L0.b(c2340w3.f19346b));
                                                }
                                                if (iJ3 != i80) {
                                                    throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            bArr2 = bArr6;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                            break;
                                        default:
                                            if (i24 == 3) {
                                                i81 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                                interfaceC2263g2B = q12.B(i19);
                                                objArr = objArr2;
                                                i73 = iK;
                                                iJ3 = C2345x0.d(interfaceC2263g2B, bArr, iK, i11, i81, c2340w0);
                                                c2340w4 = c2340w0;
                                                unsafe8 = unsafe6;
                                                interfaceC2307p1.add(c2340w4.f19347c);
                                                i82 = i11;
                                                while (true) {
                                                    if (iJ3 < i82) {
                                                        c2340w5 = c2340w4;
                                                        iJ15 = C2345x0.j(bArr, iJ3, c2340w5);
                                                        if (i51 == c2340w5.f19345a) {
                                                            iJ3 = C2345x0.d(interfaceC2263g2B, bArr, iJ15, i11, i81, c2340w0);
                                                            interfaceC2307p1.add(c2340w5.f19347c);
                                                            i82 = i82;
                                                            c2340w4 = c2340w5;
                                                            unsafe8 = unsafe8;
                                                            i81 = i81;
                                                        } else {
                                                            bArr6 = bArr;
                                                            i72 = i82;
                                                            unsafe6 = unsafe8;
                                                            c2340w3 = c2340w5;
                                                        }
                                                    } else {
                                                        bArr6 = bArr;
                                                        i72 = i82;
                                                        unsafe6 = unsafe8;
                                                        c2340w3 = c2340w4;
                                                    }
                                                }
                                                bArr2 = bArr6;
                                                unsafe11 = unsafe6;
                                                z12 = true;
                                                c2340w1 = c2340w3;
                                                i53 = i72;
                                                i54 = i73;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                objArr = objArr2;
                                                i53 = i11;
                                                i54 = iK;
                                                i19 = i19;
                                                i52 = i52;
                                                i51 = i51 == true ? 1 : 0;
                                                unsafe11 = unsafe6;
                                                iArr = iArr;
                                                z12 = true;
                                                bArr2 = bArr;
                                                c2340w1 = c2340w0;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    objArr = objArr2;
                                    i83 = iK;
                                    i19 = i19;
                                    i52 = i52;
                                    i51 = i51 == true ? 1 : 0;
                                    unsafe11 = unsafe6;
                                    iArr = iArr;
                                    bArr7 = bArr;
                                    c2340w1 = c2340w0;
                                    if (iX == 50) {
                                        obj2 = obj;
                                        unsafe10 = f19164m;
                                        i84 = i19;
                                        j12 = iArr[i19 + 2] & 1048575;
                                        switch (iX) {
                                            case 51:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 1) {
                                                    iM = i85 + 8;
                                                    unsafe10.putObject(obj2, j10, Double.valueOf(Double.longBitsToDouble(C2345x0.q(i85, bArr7))));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 52:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 5) {
                                                    iM = i85 + 4;
                                                    unsafe10.putObject(obj2, j10, Float.valueOf(Float.intBitsToFloat(C2345x0.c(i85, bArr7))));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iM = C2345x0.m(bArr7, i85, c2340w1);
                                                    unsafe10.putObject(obj2, j10, Long.valueOf(c2340w1.f19346b));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iM = C2345x0.j(bArr7, i85, c2340w1);
                                                    unsafe10.putObject(obj2, j10, Integer.valueOf(c2340w1.f19345a));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 1) {
                                                    iM = i85 + 8;
                                                    unsafe10.putObject(obj2, j10, Long.valueOf(C2345x0.q(i85, bArr7)));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 5) {
                                                    iM = i85 + 4;
                                                    unsafe10.putObject(obj2, j10, Integer.valueOf(C2345x0.c(i85, bArr7)));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 58:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iM = C2345x0.m(bArr7, i85, c2340w1);
                                                    if (c2340w1.f19346b != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    unsafe10.putObject(obj2, j10, Boolean.valueOf(z18));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 59:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 2) {
                                                    iJ16 = C2345x0.j(bArr7, i85, c2340w1);
                                                    i86 = c2340w1.f19345a;
                                                    if (i86 == 0) {
                                                        unsafe10.putObject(obj2, j10, "");
                                                    } else {
                                                        i87 = iJ16 + i86;
                                                        if ((i25 & 536870912) == 0 && !E2.d(iJ16, i87, bArr7)) {
                                                            throw new C2321s1(str);
                                                        }
                                                        unsafe10.putObject(obj2, j10, new String(bArr7, iJ16, i86, C2312q1.f19299a));
                                                        iJ16 = i87;
                                                    }
                                                    unsafe10.putInt(obj2, j12, i21);
                                                    iM = iJ16;
                                                } else {
                                                    iM = i85;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case AbstractActivityC2525f2.f24701q /* 60 */:
                                                i88 = i84;
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 2) {
                                                    Object objD = D(obj2, i21, i88);
                                                    int iO2 = C2345x0.o(objD, B(i88), bArr, i85, i11, c2340w0);
                                                    m(obj2, i21, i88, objD);
                                                    iM = iO2;
                                                    bArr7 = bArr7;
                                                    i84 = i88;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                } else {
                                                    i84 = i88;
                                                    iM = i85;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                }
                                                break;
                                            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                                i88 = i84;
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 2) {
                                                    iA2 = C2345x0.a(bArr7, i85, c2340w1);
                                                    unsafe10.putObject(obj2, j10, c2340w1.f19347c);
                                                    unsafe10.putInt(obj2, j12, i21);
                                                    iM = iA2;
                                                    i84 = i88;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                }
                                                i84 = i88;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 63:
                                                i88 = i84;
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iA2 = C2345x0.j(bArr7, i85, c2340w1);
                                                    i89 = c2340w1.f19345a;
                                                    interfaceC2292m1A2 = A(i88);
                                                    if (interfaceC2292m1A2 != null || interfaceC2292m1A2.a(i89)) {
                                                        unsafe10.putObject(obj2, j10, Integer.valueOf(i89));
                                                        unsafe10.putInt(obj2, j12, i21);
                                                    } else {
                                                        t(obj).d(i16 == true ? 1 : 0, Long.valueOf(i89));
                                                    }
                                                    iM = iA2;
                                                    i84 = i88;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                }
                                                i84 = i88;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 66:
                                                i88 = i84;
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iA2 = C2345x0.j(bArr7, i85, c2340w1);
                                                    unsafe10.putObject(obj2, j10, Integer.valueOf(L0.a(c2340w1.f19345a)));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                    iM = iA2;
                                                    i84 = i88;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                }
                                                i84 = i88;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 67:
                                                i88 = i84;
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                if (i24 == 0) {
                                                    iA2 = C2345x0.m(bArr7, i85, c2340w1);
                                                    unsafe10.putObject(obj2, j10, Long.valueOf(L0.b(c2340w1.f19346b)));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                    iM = iA2;
                                                    i84 = i88;
                                                    if (iM != i85) {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        q12 = this;
                                                        i93 = i84;
                                                        i11 = i11;
                                                        i12 = i12;
                                                        i91 = iM;
                                                        i96 = i16 == true ? 1 : 0;
                                                        i92 = i21;
                                                        c2340w6 = c2340w1;
                                                        obj3 = obj2;
                                                        i94 = i14;
                                                        unsafe11 = unsafe;
                                                        i90 = 3;
                                                        bArr8 = bArr7;
                                                    } else {
                                                        c2340w1 = c2340w1;
                                                        i85 = i83;
                                                        i19 = i84;
                                                        i20 = i12;
                                                        i22 = iM;
                                                    }
                                                }
                                                i84 = i88;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                            case 68:
                                                if (i24 == 3) {
                                                    break;
                                                } else {
                                                    int i116 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objD2 = D(obj2, i52, i84);
                                                    InterfaceC2263g2 interfaceC2263g2B3 = B(i84);
                                                    i16 = i51 == true ? 1 : 0;
                                                    unsafe = unsafe11;
                                                    int iN = C2345x0.n(objD2, interfaceC2263g2B3, bArr, i83, i11, i116, c2340w0);
                                                    m(obj2, i52, i84, objD2);
                                                    i21 = i52;
                                                    iM = iN;
                                                }
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                    break;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                    break;
                                                }
                                            default:
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                i85 = i83;
                                                i21 = i52;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i24 == 2) {
                                            unsafe9 = f19164m;
                                            int i117 = i19 / 3;
                                            Object obj4 = objArr[i117 + i117];
                                            object = unsafe9.getObject(obj, j10);
                                            if (!((H1) object).g()) {
                                                H1 h1C = H1.a().c();
                                                I1.a(h1C, object);
                                                unsafe9.putObject(obj, j10, h1C);
                                            }
                                            throw null;
                                        }
                                        obj2 = obj;
                                        i22 = i83;
                                        i16 = i51;
                                        unsafe = unsafe11;
                                        i21 = i52;
                                        i20 = i12;
                                    }
                                }
                            } else if (i24 == 2) {
                                interfaceC2307p1U = (InterfaceC2307p1) unsafe5.getObject(obj3, j10);
                                if (!interfaceC2307p1U.zzc()) {
                                    int size3 = interfaceC2307p1U.size();
                                    interfaceC2307p1U = interfaceC2307p1U.u(size3 != 0 ? size3 + size3 : 10);
                                    unsafe5.putObject(obj3, j10, interfaceC2307p1U);
                                }
                                i91 = C2345x0.f(q12.B(i50), i26 == true ? 1 : 0, bArr, iK, i11, interfaceC2307p1U, c2340w0);
                                c2340w6 = c2340w0;
                                i93 = i50;
                                i96 = i26 == true ? 1 : 0;
                                i92 = i98;
                                i90 = 3;
                                unsafe11 = unsafe5;
                                i94 = i49;
                                bArr8 = bArr;
                                i11 = i11;
                                i12 = i12;
                            } else {
                                i14 = i49;
                                objArr = objArr2;
                                i19 = i50;
                                i83 = iK;
                                i51 = i26 == true ? 1 : 0;
                                unsafe11 = unsafe5;
                                i52 = i98;
                                iArr = iArr;
                                c2340w1 = c2340w0;
                                obj2 = obj3;
                                i22 = i83;
                                i16 = i51;
                                unsafe = unsafe11;
                                i21 = i52;
                                i20 = i12;
                            }
                        }
                    } else {
                        objArr = objArr2;
                        i19 = i17;
                        i20 = i12;
                        unsafe = unsafe11;
                        i21 = i98;
                        i14 = i94;
                        c2340w1 = c2340w6;
                        i22 = iK;
                        iArr = iArr2;
                        obj2 = obj3;
                        i16 = i97;
                    }
                    if (i16 == i20 || i20 == 0) {
                        if (this.f19170f) {
                            U0 u12 = U0.f19192b;
                            V1 v10 = V1.f19195c;
                            u10 = U0.f19192b;
                            u11 = c2340w1.f19348d;
                            if (u11 != u10) {
                                c2267h1A = u11.a(i21, this.f19169e);
                                if (c2267h1A == null) {
                                    i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                                    q11 = this;
                                    i23 = i20;
                                } else {
                                    AbstractC2257f1 abstractC2257f1 = (AbstractC2257f1) obj2;
                                    abstractC2257f1.t();
                                    i91 = C2345x0.b((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, abstractC2257f1, c2267h1A, c2340w0);
                                    i23 = i20;
                                    q11 = this;
                                }
                            } else {
                                i23 = i20;
                                q11 = this;
                                i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                            }
                        } else {
                            i23 = i20;
                            q11 = this;
                            i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                        }
                        i11 = i11;
                        c2340w6 = c2340w0;
                        i96 = i16 == true ? 1 : 0;
                        i12 = i23;
                        obj3 = obj2;
                        i92 = i21;
                        i94 = i14;
                        unsafe11 = unsafe;
                        i90 = 3;
                        bArr8 = bArr;
                        Q1<T> q13 = q11;
                        i93 = i19;
                        q12 = q13;
                    } else {
                        q10 = this;
                        i91 = i22;
                        i13 = i20;
                        i15 = i95;
                    }
                }
                i18 = -1;
                if (iW == i18) {
                    i24 = i97 & 7;
                    i25 = iArr2[iW + 1];
                    iX = x(i25);
                    j10 = i25 & 1048575;
                    i26 = i97;
                    str = "Protocol message had invalid UTF-8.";
                    if (iX <= 17) {
                        int i1012 = iArr2[iW + 2];
                        i27 = 1 << (i1012 >>> 20);
                        i28 = 1048575;
                        i29 = i1012 & 1048575;
                        i30 = i94;
                        if (i29 != i30) {
                            if (i30 != 1048575) {
                                unsafe11.putInt(obj3, i30, i95);
                                i28 = 1048575;
                            }
                            if (i29 == i28) {
                                i31 = 0;
                            } else {
                                i31 = unsafe11.getInt(obj3, i29);
                            }
                            i94 = i29;
                        } else {
                            i31 = i95;
                            i94 = i30;
                        }
                        switch (iX) {
                            case 0:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 1) {
                                    iJ = iK + 8;
                                    int i1013 = i31 | i27;
                                    C2357z2.l(obj3, j10, Double.longBitsToDouble(C2345x0.q(iK, bArr8)));
                                    i90 = 3;
                                    i92 = i32;
                                    i96 = i33 == true ? 1 : 0;
                                    i95 = i1013;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                    c2340w2 = c2340w0;
                                    i91 = iJ;
                                    c2340w6 = c2340w2;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 1:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i35 = 3;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 5) {
                                    iH = iK + 4;
                                    i36 = i31 | i27;
                                    C2357z2.m(obj3, j10, Float.intBitsToFloat(C2345x0.c(iK, bArr8)));
                                    c2340w6 = c2340w0;
                                    i92 = i32;
                                    i96 = i33;
                                    i91 = iH;
                                    i95 = i36;
                                    i90 = i35;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 2:
                            case 3:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 0) {
                                    int i1014 = i31 | i27;
                                    int iM4 = C2345x0.m(bArr8, iK, c2340w0);
                                    unsafe2.putLong(obj, j10, c2340w0.f19346b);
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i91 = iM4;
                                    i90 = 3;
                                    i96 = i33 == true ? 1 : 0;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                    int i1015 = i94;
                                    i95 = i1014;
                                    i92 = i32;
                                    i94 = i1015;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 4:
                            case 11:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i35 = 3;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 0) {
                                    i37 = i31 | i27;
                                    iJ2 = C2345x0.j(bArr8, iK, c2340w0);
                                    unsafe2.putInt(obj3, j10, c2340w0.f19345a);
                                    c2340w6 = c2340w0;
                                    i92 = i32;
                                    i96 = i33;
                                    i95 = i37;
                                    i91 = iJ2;
                                    i90 = i35;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 5:
                            case 14:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 1) {
                                    int i1016 = i31 | i27;
                                    unsafe2.putLong(obj, j10, C2345x0.q(iK, bArr8));
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i91 = iK + 8;
                                    i90 = 3;
                                    i92 = i32;
                                    i94 = i94;
                                    i96 = i33 == true ? 1 : 0;
                                    unsafe11 = unsafe2;
                                    i95 = i1016;
                                    i93 = i34;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 6:
                            case 13:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i35 = 3;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 5) {
                                    iH = iK + 4;
                                    i36 = i31 | i27;
                                    unsafe2.putInt(obj3, j10, C2345x0.c(iK, bArr8));
                                    c2340w6 = c2340w0;
                                    i92 = i32;
                                    i96 = i33;
                                    i91 = iH;
                                    i95 = i36;
                                    i90 = i35;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 7:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i32 = i98;
                                i33 = i26 == true ? 1 : 0;
                                i35 = 3;
                                i34 = iW;
                                z10 = false;
                                if (i24 == 0) {
                                    i37 = i31 | i27;
                                    iJ2 = C2345x0.m(bArr8, iK, c2340w0);
                                    if (c2340w0.f19346b != 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    C2357z2.k(obj3, j10, z11);
                                    c2340w6 = c2340w0;
                                    i92 = i32;
                                    i96 = i33;
                                    i95 = i37;
                                    i91 = iJ2;
                                    i90 = i35;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                } else {
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 8:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i38 = i26 == true ? 1 : 0;
                                i34 = iW;
                                i39 = i98;
                                if (i24 == 2) {
                                    if ((i25 & 536870912) != 0) {
                                        iH = C2345x0.j(bArr8, iK, c2340w0);
                                        i40 = c2340w0.f19345a;
                                        if (i40 >= 0) {
                                            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        i41 = i31 | i27;
                                        if (i40 == 0) {
                                            c2340w0.f19347c = "";
                                            i44 = i41;
                                            i32 = i39;
                                            i33 = i38 == true ? 1 : 0;
                                            i35 = 3;
                                        } else {
                                            length = bArr8.length;
                                            C2 c17 = E2.f19141a;
                                            if ((iH | i40 | ((length - iH) - i40)) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iH), Integer.valueOf(i40)));
                                            }
                                            i42 = iH + i40;
                                            cArr = new char[i40];
                                            i43 = 0;
                                            while (iH < i42) {
                                                b12 = bArr8[iH];
                                                if (K6.C.j(b12)) {
                                                    iH++;
                                                    cArr[i43] = (char) b12;
                                                    i39 = i39;
                                                    i43++;
                                                } else {
                                                    i32 = i39;
                                                    while (iH < i42) {
                                                        i45 = iH + 1;
                                                        b10 = bArr8[iH];
                                                        if (K6.C.j(b10)) {
                                                            cArr[i43] = (char) b10;
                                                            i43++;
                                                            iH = i45;
                                                            while (iH < i42) {
                                                                b11 = bArr8[iH];
                                                                if (K6.C.j(b11)) {
                                                                    iH++;
                                                                    cArr[i43] = (char) b11;
                                                                    i43++;
                                                                }
                                                            }
                                                        } else {
                                                            int i1017 = i41;
                                                            if (b10 < -32) {
                                                                ?? r111 = i38 == true ? 1 : 0;
                                                                str = str;
                                                                if (b10 < -16) {
                                                                    if (i45 < i42 - 1) {
                                                                        throw new C2321s1(str);
                                                                    }
                                                                    int i1018 = iH + 2;
                                                                    iH += 3;
                                                                    K6.C.h(b10, bArr8[i45], bArr8[i1018], cArr, i43);
                                                                    i43++;
                                                                } else {
                                                                    if (i45 < i42 - 2) {
                                                                        throw new C2321s1(str);
                                                                    }
                                                                    byte b17 = bArr8[i45];
                                                                    int i1019 = iH + 3;
                                                                    byte b18 = bArr8[iH + 2];
                                                                    iH += 4;
                                                                    K6.C.e(b10, b17, b18, bArr8[i1019], cArr, i43);
                                                                    i43 += 2;
                                                                }
                                                                i38 = r111 == true ? 1 : 0;
                                                            } else {
                                                                if (i45 < i42) {
                                                                    throw new C2321s1(str);
                                                                }
                                                                iH += 2;
                                                                K6.C.i(b10, bArr8[i45], cArr, i43);
                                                                i43++;
                                                            }
                                                            i41 = i1017;
                                                        }
                                                    }
                                                    i44 = i41;
                                                    i33 = i38 == true ? 1 : 0;
                                                    i35 = 3;
                                                    c2340w0.f19347c = new String(cArr, 0, i43);
                                                    iH = i42;
                                                }
                                            }
                                            i32 = i39;
                                            while (iH < i42) {
                                                i45 = iH + 1;
                                                b10 = bArr8[iH];
                                                if (K6.C.j(b10)) {
                                                    cArr[i43] = (char) b10;
                                                    i43++;
                                                    iH = i45;
                                                    while (iH < i42) {
                                                        b11 = bArr8[iH];
                                                        if (K6.C.j(b11)) {
                                                            iH++;
                                                            cArr[i43] = (char) b11;
                                                            i43++;
                                                        }
                                                    }
                                                } else {
                                                    int i10110 = i41;
                                                    if (b10 < -32) {
                                                        ?? r112 = i38 == true ? 1 : 0;
                                                        str = str;
                                                        if (b10 < -16) {
                                                            if (i45 < i42 - 1) {
                                                                throw new C2321s1(str);
                                                            }
                                                            int i10111 = iH + 2;
                                                            iH += 3;
                                                            K6.C.h(b10, bArr8[i45], bArr8[i10111], cArr, i43);
                                                            i43++;
                                                        } else {
                                                            if (i45 < i42 - 2) {
                                                                throw new C2321s1(str);
                                                            }
                                                            byte b19 = bArr8[i45];
                                                            int i10112 = iH + 3;
                                                            byte b110 = bArr8[iH + 2];
                                                            iH += 4;
                                                            K6.C.e(b10, b19, b110, bArr8[i10112], cArr, i43);
                                                            i43 += 2;
                                                        }
                                                        i38 = r112 == true ? 1 : 0;
                                                    } else {
                                                        if (i45 < i42) {
                                                            throw new C2321s1(str);
                                                        }
                                                        iH += 2;
                                                        K6.C.i(b10, bArr8[i45], cArr, i43);
                                                        i43++;
                                                    }
                                                    i41 = i10110;
                                                }
                                            }
                                            i44 = i41;
                                            i33 = i38 == true ? 1 : 0;
                                            i35 = 3;
                                            c2340w0.f19347c = new String(cArr, 0, i43);
                                            iH = i42;
                                        }
                                        i36 = i44;
                                    } else {
                                        i32 = i39;
                                        i33 = i38 == true ? 1 : 0;
                                        i35 = 3;
                                        i36 = i31 | i27;
                                        iH = C2345x0.h(bArr8, iK, c2340w0);
                                    }
                                    unsafe2.putObject(obj3, j10, c2340w0.f19347c);
                                    c2340w6 = c2340w0;
                                    i92 = i32;
                                    i96 = i33;
                                    i91 = iH;
                                    i95 = i36;
                                    i90 = i35;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                } else {
                                    i32 = i39;
                                    i33 = i38;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 9:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i38 = i26 == true ? 1 : 0;
                                i34 = iW;
                                i39 = i98;
                                if (i24 == 2) {
                                    int i118 = i31 | i27;
                                    Object objC3 = q12.C(i34, obj3);
                                    i11 = i11;
                                    int iO3 = C2345x0.o(objC3, q12.B(i34), bArr, iK, i11, c2340w0);
                                    q12.l(i34, obj3, objC3);
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i96 = i38 == true ? 1 : 0;
                                    i94 = i94;
                                    i90 = 3;
                                    i91 = iO3;
                                    i95 = i118;
                                    unsafe11 = unsafe2;
                                    i92 = i39;
                                    i93 = i34;
                                } else {
                                    i32 = i39;
                                    i33 = i38;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 10:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i38 = i26 == true ? 1 : 0;
                                i34 = iW;
                                i39 = i98;
                                if (i24 == 2) {
                                    i46 = i31 | i27;
                                    iA = C2345x0.a(bArr8, iK, c2340w0);
                                    unsafe2.putObject(obj3, j10, c2340w0.f19347c);
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i92 = i39;
                                    i96 = i38;
                                    i94 = i94;
                                    i95 = i46;
                                    i91 = iA;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                    i90 = 3;
                                } else {
                                    i32 = i39;
                                    i33 = i38;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 12:
                                c2340w0 = c2340w0;
                                unsafe2 = unsafe11;
                                i38 = i26 == true ? 1 : 0;
                                i34 = iW;
                                i39 = i98;
                                if (i24 == 0) {
                                    iJ = C2345x0.j(bArr8, iK, c2340w0);
                                    i47 = c2340w0.f19345a;
                                    InterfaceC2292m1 interfaceC2292m1A4 = q12.A(i34);
                                    if ((i25 & Integer.MIN_VALUE) != 0) {
                                    }
                                    int i119 = i31 | i27;
                                    unsafe2.putInt(obj3, j10, i47);
                                    i92 = i39;
                                    i96 = i38 == true ? 1 : 0;
                                    i90 = 3;
                                    i95 = i119;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                    c2340w2 = c2340w0;
                                    i91 = iJ;
                                    c2340w6 = c2340w2;
                                } else {
                                    i32 = i39;
                                    i33 = i38;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 15:
                                c2340w0 = c2340w0;
                                unsafe3 = unsafe11;
                                i38 = i26 == true ? 1 : 0;
                                i34 = iW;
                                i39 = i98;
                                if (i24 == 0) {
                                    i46 = i31 | i27;
                                    iA = C2345x0.j(bArr8, iK, c2340w0);
                                    unsafe2 = unsafe3;
                                    unsafe2.putInt(obj3, j10, L0.a(c2340w0.f19345a));
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i92 = i39;
                                    i96 = i38;
                                    i94 = i94;
                                    i95 = i46;
                                    i91 = iA;
                                    unsafe11 = unsafe2;
                                    i93 = i34;
                                    i90 = 3;
                                } else {
                                    unsafe2 = unsafe3;
                                    i32 = i39;
                                    i33 = i38;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            case 16:
                                i48 = iW;
                                unsafe4 = unsafe11;
                                if (i24 == 0) {
                                    int i1110 = i31 | i27;
                                    int iM5 = C2345x0.m(bArr8, iK, c2340w0);
                                    i34 = i48;
                                    unsafe4.putLong(obj, j10, L0.b(c2340w0.f19346b));
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i92 = i98;
                                    i96 = i26 == true ? 1 : 0;
                                    unsafe11 = unsafe4;
                                    i94 = i94;
                                    i90 = 3;
                                    i95 = i1110;
                                    i91 = iM5;
                                    i93 = i34;
                                } else {
                                    i34 = i48;
                                    i33 = i26 == true ? 1 : 0;
                                    unsafe2 = unsafe4;
                                    i32 = i98;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                            default:
                                if (i24 == 3) {
                                    int i1111 = i31 | i27;
                                    Object objC4 = q12.C(iW, obj3);
                                    int i1112 = iW;
                                    i91 = C2345x0.n(objC4, q12.B(iW), bArr, iK, i11, (i98 << 3) | 4, c2340w0);
                                    q12.l(i1112, obj3, objC4);
                                    i93 = i1112;
                                    i92 = i98;
                                    i96 = i26 == true ? 1 : 0;
                                    unsafe11 = unsafe11;
                                    i94 = i94;
                                    i90 = 3;
                                    i11 = i11;
                                    i12 = i12;
                                    c2340w6 = c2340w0;
                                    i95 = i1111;
                                } else {
                                    unsafe2 = unsafe11;
                                    i32 = i98;
                                    i33 = i26 == true ? 1 : 0;
                                    i34 = iW;
                                    z10 = false;
                                    objArr = objArr2;
                                    i22 = iK;
                                    unsafe = unsafe2;
                                    i19 = i34;
                                    i21 = i32;
                                    i14 = i94;
                                    iArr = iArr2;
                                    i95 = i31;
                                    obj2 = obj3;
                                    c2340w1 = c2340w0;
                                    i16 = i33;
                                    i20 = i12;
                                }
                                break;
                        }
                    } else {
                        iArr = iArr2;
                        unsafe5 = unsafe11;
                        i49 = i94;
                        i50 = iW;
                        if (iX == 27) {
                            i14 = i49;
                            i19 = i50;
                            i51 = i26 == true ? 1 : 0;
                            i52 = i98;
                            unsafe6 = unsafe5;
                            if (iX <= 49) {
                                j11 = i25;
                                unsafe7 = f19164m;
                                interfaceC2307p1 = (InterfaceC2307p1) unsafe7.getObject(obj3, j10);
                                if (interfaceC2307p1.zzc()) {
                                    int size4 = interfaceC2307p1.size();
                                    InterfaceC2307p1 interfaceC2307p1U3 = interfaceC2307p1.u(size4 != 0 ? size4 + size4 : 10);
                                    unsafe7.putObject(obj3, j10, interfaceC2307p1U3);
                                    interfaceC2307p1 = interfaceC2307p1U3;
                                }
                                switch (iX) {
                                    case 18:
                                    case 35:
                                        objArr = objArr2;
                                        i53 = i11;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        bArr2 = bArr;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            r11 = (R0) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                            i55 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i55) {
                                                r11.c(Double.longBitsToDouble(C2345x0.q(iJ3, bArr2)));
                                                iJ3 += 8;
                                            }
                                            if (iJ3 != i55) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            z12 = true;
                                        } else {
                                            z12 = true;
                                            if (i24 == 1) {
                                                iJ3 = i54 + 8;
                                                r10 = (R0) interfaceC2307p1;
                                                r10.c(Double.longBitsToDouble(C2345x0.q(i54, bArr2)));
                                                while (iJ3 < i53) {
                                                    iJ4 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        r10.c(Double.longBitsToDouble(C2345x0.q(iJ4, bArr2)));
                                                        iJ3 = iJ4 + 8;
                                                    }
                                                }
                                            } else {
                                                iJ3 = i54;
                                            }
                                        }
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                                    case Build.API_LEVELS.API_36 /* 36 */:
                                        objArr = objArr2;
                                        i53 = i11;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        bArr2 = bArr;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if (i24 == 5) {
                                                iJ3 = i54 + 4;
                                                c2232a1 = (C2232a1) interfaceC2307p1;
                                                c2232a1.d(Float.intBitsToFloat(C2345x0.c(i54, bArr2)));
                                                while (iJ3 < i53) {
                                                    iJ5 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        c2232a1.d(Float.intBitsToFloat(C2345x0.c(iJ5, bArr2)));
                                                        iJ3 = iJ5 + 4;
                                                    }
                                                }
                                            }
                                            z12 = true;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c2232a2 = (C2232a1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                            i56 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i56) {
                                                c2232a2.d(Float.intBitsToFloat(C2345x0.c(iJ3, bArr2)));
                                                iJ3 += 4;
                                            }
                                            if (iJ3 != i56) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        z12 = true;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        objArr = objArr2;
                                        i53 = i11;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i57 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        bArr2 = bArr;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            i58 = i57 == true ? 1 : 0;
                                            if (i24 == 0) {
                                                c10 = (C1) interfaceC2307p1;
                                                iJ3 = C2345x0.m(bArr2, i54, c2340w1);
                                                c10.d(c2340w1.f19346b);
                                                while (true) {
                                                    if (iJ3 < i53) {
                                                        iJ6 = C2345x0.j(bArr2, iJ3, c2340w1);
                                                        i59 = c2340w1.f19345a;
                                                        i51 = i58 == true ? 1 : 0;
                                                        if (i51 == i59) {
                                                            iJ3 = C2345x0.m(bArr2, iJ6, c2340w1);
                                                            c10.d(c2340w1.f19346b);
                                                            i58 = i51 == true ? 1 : 0;
                                                        }
                                                    }
                                                }
                                                z12 = true;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            } else {
                                                i51 = i58 == true ? 1 : 0;
                                                z12 = true;
                                                iJ3 = i54;
                                                if (iJ3 != i54) {
                                                    obj3 = obj;
                                                    i12 = i12;
                                                    i91 = iJ3;
                                                    bArr8 = bArr2;
                                                    i11 = i53;
                                                    i96 = i51;
                                                    i94 = i14;
                                                    i92 = i52;
                                                    i90 = 3;
                                                    i93 = i19;
                                                    q12 = this;
                                                    c2340w2 = c2340w1;
                                                    c2340w6 = c2340w2;
                                                } else {
                                                    obj2 = obj;
                                                    i22 = iJ3;
                                                    i16 = i51;
                                                    unsafe = unsafe11;
                                                    i21 = i52;
                                                    i20 = i12;
                                                }
                                            }
                                        } else {
                                            c11 = (C1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr2, i54, c2340w1);
                                            i60 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i60) {
                                                iJ3 = C2345x0.m(bArr2, iJ3, c2340w1);
                                                c11.d(c2340w1.f19346b);
                                                i57 = i57 == true ? 1 : 0;
                                            }
                                            i58 = i57;
                                            if (iJ3 != i60) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i51 = i58;
                                        z12 = true;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_22 /* 22 */:
                                    case 29:
                                    case 39:
                                    case 43:
                                        bArr3 = bArr;
                                        objArr = objArr2;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        z13 = true;
                                        i61 = i11;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if (i24 == 0) {
                                                i53 = i61;
                                                iJ3 = C2345x0.l(i51 == true ? 1 : 0, bArr, i54, i11, interfaceC2307p1, c2340w0);
                                                bArr2 = bArr3;
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            iJ3 = C2345x0.g(bArr3, i54, interfaceC2307p1, c2340w1);
                                            i53 = i61;
                                            bArr2 = bArr3;
                                        }
                                        z12 = z13;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_23 /* 23 */:
                                    case 32:
                                    case RequestError.NETWORK_FAILURE /* 40 */:
                                    case 46:
                                        bArr3 = bArr;
                                        objArr = objArr2;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        z13 = true;
                                        i61 = i11;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if (i24 == 1) {
                                                iJ3 = i54 + 8;
                                                c12 = (C1) interfaceC2307p1;
                                                c12.d(C2345x0.q(i54, bArr3));
                                                while (iJ3 < i61) {
                                                    iJ7 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        c12.d(C2345x0.q(iJ7, bArr3));
                                                        iJ3 = iJ7 + 8;
                                                    }
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c13 = (C1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                            i62 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i62) {
                                                c13.d(C2345x0.q(iJ3, bArr3));
                                                iJ3 += 8;
                                            }
                                            if (iJ3 != i62) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i53 = i61;
                                        bArr2 = bArr3;
                                        z12 = z13;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                    case 45:
                                        bArr3 = bArr;
                                        objArr = objArr2;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        z13 = true;
                                        i61 = i11;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if (i24 == 5) {
                                                iJ3 = i54 + 4;
                                                c2277j1 = (C2277j1) interfaceC2307p1;
                                                c2277j1.d(C2345x0.c(i54, bArr3));
                                                while (iJ3 < i61) {
                                                    iJ8 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        c2277j1.d(C2345x0.c(iJ8, bArr3));
                                                        iJ3 = iJ8 + 4;
                                                    }
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c2277j2 = (C2277j1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                            i63 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i63) {
                                                c2277j2.d(C2345x0.c(iJ3, bArr3));
                                                iJ3 += 4;
                                            }
                                            if (iJ3 != i63) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i53 = i61;
                                        bArr2 = bArr3;
                                        z12 = z13;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        bArr3 = bArr;
                                        objArr = objArr2;
                                        i54 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        z13 = true;
                                        i61 = i11;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if (i24 == 0) {
                                                c2350y0 = (C2350y0) interfaceC2307p1;
                                                iJ3 = C2345x0.m(bArr3, i54, c2340w1);
                                                if (c2340w1.f19346b != 0) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                c2350y0.c(z14);
                                                while (iJ3 < i61) {
                                                    iJ9 = C2345x0.j(bArr3, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        iJ3 = C2345x0.m(bArr3, iJ9, c2340w1);
                                                        if (c2340w1.f19346b != 0) {
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        c2350y0.c(z15);
                                                    }
                                                }
                                            }
                                            i53 = i61;
                                            bArr2 = bArr3;
                                            z12 = z13;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c2350y1 = (C2350y0) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr3, i54, c2340w1);
                                            i64 = c2340w1.f19345a + iJ3;
                                            while (iJ3 < i64) {
                                                iJ3 = C2345x0.m(bArr3, iJ3, c2340w1);
                                                if (c2340w1.f19346b != 0) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                c2350y1.c(z16);
                                            }
                                            if (iJ3 != i64) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i53 = i61;
                                        bArr2 = bArr3;
                                        z12 = z13;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case 26:
                                        objArr = objArr2;
                                        i65 = iK;
                                        i19 = i19;
                                        i52 = i52;
                                        i51 = i51 == true ? 1 : 0;
                                        unsafe11 = unsafe6;
                                        iArr = iArr;
                                        c2340w1 = c2340w0;
                                        if (i24 == 2) {
                                            if ((j11 & 536870912) == 0) {
                                                i54 = i65;
                                                iJ3 = C2345x0.j(bArr, i54, c2340w1);
                                                i70 = c2340w1.f19345a;
                                                if (i70 >= 0) {
                                                    throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i70 == 0) {
                                                    r12 = "";
                                                    interfaceC2307p1.add(r12);
                                                } else {
                                                    r12 = r11;
                                                    interfaceC2307p1.add(new String(bArr, iJ3, i70, C2312q1.f19299a));
                                                    iJ3 += i70;
                                                }
                                                while (iJ3 < i11) {
                                                    iJ11 = C2345x0.j(bArr, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        iJ3 = C2345x0.j(bArr, iJ11, c2340w1);
                                                        i71 = c2340w1.f19345a;
                                                        if (i71 >= 0) {
                                                            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i71 == 0) {
                                                            interfaceC2307p1.add(r12);
                                                        } else {
                                                            interfaceC2307p1.add(new String(bArr, iJ3, i71, C2312q1.f19299a));
                                                            iJ3 += i71;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i54 = i65;
                                                iJ3 = C2345x0.j(bArr, i54, c2340w1);
                                                i66 = c2340w1.f19345a;
                                                if (i66 >= 0) {
                                                    throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i66 == 0) {
                                                    interfaceC2307p1.add(r11);
                                                } else {
                                                    i67 = iJ3 + i66;
                                                    if (E2.d(iJ3, i67, bArr)) {
                                                        throw new C2321s1(str);
                                                    }
                                                    interfaceC2307p1.add(new String(bArr, iJ3, i66, C2312q1.f19299a));
                                                    iJ3 = i67;
                                                }
                                                while (iJ3 < i11) {
                                                    iJ10 = C2345x0.j(bArr, iJ3, c2340w1);
                                                    if (i51 == c2340w1.f19345a) {
                                                        iJ3 = C2345x0.j(bArr, iJ10, c2340w1);
                                                        i68 = c2340w1.f19345a;
                                                        if (i68 >= 0) {
                                                            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i68 == 0) {
                                                            interfaceC2307p1.add(r11);
                                                        } else {
                                                            i69 = iJ3 + i68;
                                                            if (E2.d(iJ3, i69, bArr)) {
                                                                throw new C2321s1(str);
                                                            }
                                                            interfaceC2307p1.add(new String(bArr, iJ3, i68, C2312q1.f19299a));
                                                            iJ3 = i69;
                                                        }
                                                    }
                                                }
                                            }
                                            i53 = i11;
                                            bArr2 = bArr;
                                            z12 = true;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            i54 = i65;
                                            i53 = i11;
                                            z12 = true;
                                            bArr2 = bArr;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        }
                                        break;
                                    case 27:
                                        objArr = objArr2;
                                        i72 = i11;
                                        c2340w3 = c2340w0;
                                        i73 = iK;
                                        if (i24 == 2) {
                                            InterfaceC2263g2 interfaceC2263g2B4 = q12.B(i19);
                                            iArr = iArr;
                                            i19 = i19;
                                            i52 = i52;
                                            int iF2 = C2345x0.f(interfaceC2263g2B4, i51 == true ? 1 : 0, bArr, i73, i11, interfaceC2307p1, c2340w0);
                                            c2340w1 = c2340w3;
                                            unsafe11 = unsafe6;
                                            i53 = i72;
                                            z12 = true;
                                            bArr2 = bArr;
                                            iJ3 = iF2;
                                            i51 = i51 == true ? 1 : 0;
                                            i54 = i73;
                                        } else {
                                            unsafe11 = unsafe6;
                                            bArr2 = bArr;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            iJ3 = i54;
                                        }
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case 28:
                                        objArr = objArr2;
                                        i72 = i11;
                                        c2340w3 = c2340w0;
                                        i73 = iK;
                                        z17 = true;
                                        if (i24 == 2) {
                                            iJ3 = C2345x0.j(bArr, i73, c2340w3);
                                            i74 = c2340w3.f19345a;
                                            if (i74 >= 0) {
                                                throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i74 <= bArr.length - iJ3) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i74 == 0) {
                                                interfaceC2307p1.add(H0.f19146b);
                                            } else {
                                                interfaceC2307p1.add(H0.y(iJ3, i74, bArr));
                                                iJ3 += i74;
                                            }
                                            while (iJ3 < i72) {
                                                iJ12 = C2345x0.j(bArr, iJ3, c2340w3);
                                                if (i51 == c2340w3.f19345a) {
                                                    bArr2 = bArr;
                                                    unsafe11 = unsafe6;
                                                    z12 = z17;
                                                    c2340w1 = c2340w3;
                                                    i53 = i72;
                                                    i54 = i73;
                                                    if (iJ3 != i54) {
                                                        obj3 = obj;
                                                        i12 = i12;
                                                        i91 = iJ3;
                                                        bArr8 = bArr2;
                                                        i11 = i53;
                                                        i96 = i51;
                                                        i94 = i14;
                                                        i92 = i52;
                                                        i90 = 3;
                                                        i93 = i19;
                                                        q12 = this;
                                                        c2340w2 = c2340w1;
                                                        c2340w6 = c2340w2;
                                                    } else {
                                                        obj2 = obj;
                                                        i22 = iJ3;
                                                        i16 = i51;
                                                        unsafe = unsafe11;
                                                        i21 = i52;
                                                        i20 = i12;
                                                    }
                                                    break;
                                                } else {
                                                    iJ3 = C2345x0.j(bArr, iJ12, c2340w3);
                                                    i75 = c2340w3.f19345a;
                                                    if (i75 >= 0) {
                                                        throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i75 <= bArr.length - iJ3) {
                                                        throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i75 == 0) {
                                                        interfaceC2307p1.add(H0.f19146b);
                                                    } else {
                                                        interfaceC2307p1.add(H0.y(iJ3, i75, bArr));
                                                        iJ3 += i75;
                                                    }
                                                }
                                            }
                                            bArr2 = bArr;
                                            unsafe11 = unsafe6;
                                            z12 = z17;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            bArr2 = bArr;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        bArr4 = bArr;
                                        objArr = objArr2;
                                        i72 = i11;
                                        c2340w3 = c2340w0;
                                        i73 = iK;
                                        if (i24 == 2) {
                                            iL = C2345x0.g(bArr4, i73, interfaceC2307p1, c2340w3);
                                        } else if (i24 == 0) {
                                            bArr2 = bArr4;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            iL = C2345x0.l(i51 == true ? 1 : 0, bArr, i73, i11, interfaceC2307p1, c2340w0);
                                        }
                                        interfaceC2292m1A = q12.A(i19);
                                        C2332u2 c2332u3 = C2268h2.f19250a;
                                        if (interfaceC2292m1A != null) {
                                            size = interfaceC2307p1.size();
                                            i77 = 0;
                                            i78 = 0;
                                            objR = null;
                                            while (i77 < size) {
                                                num = (Integer) interfaceC2307p1.get(i77);
                                                int i1113 = iL;
                                                iIntValue = num.intValue();
                                                if (interfaceC2292m1A.a(iIntValue)) {
                                                    if (i77 != i78) {
                                                        interfaceC2307p1.set(i78, num);
                                                    }
                                                    i78++;
                                                } else {
                                                    objR = C2268h2.r(obj, i52, iIntValue, objR);
                                                }
                                                i77++;
                                                iL = i1113;
                                                bArr4 = bArr4;
                                            }
                                            i76 = iL;
                                            bArr5 = bArr4;
                                            z17 = true;
                                            if (i78 != size) {
                                                interfaceC2307p1.subList(i78, size).clear();
                                            }
                                        } else {
                                            i76 = iL;
                                            bArr5 = bArr4;
                                            z17 = true;
                                        }
                                        iJ3 = i76;
                                        bArr2 = bArr5;
                                        unsafe11 = unsafe6;
                                        z12 = z17;
                                        c2340w1 = c2340w3;
                                        i53 = i72;
                                        i54 = i73;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_33 /* 33 */:
                                    case 47:
                                        bArr6 = bArr;
                                        objArr = objArr2;
                                        i72 = i11;
                                        c2340w3 = c2340w0;
                                        i73 = iK;
                                        if (i24 == 2) {
                                            if (i24 == 0) {
                                                c2277j3 = (C2277j1) interfaceC2307p1;
                                                iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                                c2277j3.d(L0.a(c2340w3.f19345a));
                                                while (iJ3 < i72) {
                                                    iJ13 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                    if (i51 == c2340w3.f19345a) {
                                                        iJ3 = C2345x0.j(bArr6, iJ13, c2340w3);
                                                        c2277j3.d(L0.a(c2340w3.f19345a));
                                                    }
                                                }
                                            }
                                            bArr2 = bArr6;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c2277j4 = (C2277j1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                            i79 = c2340w3.f19345a + iJ3;
                                            while (iJ3 < i79) {
                                                iJ3 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                c2277j4.d(L0.a(c2340w3.f19345a));
                                            }
                                            if (iJ3 != i79) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        bArr2 = bArr6;
                                        unsafe11 = unsafe6;
                                        z12 = true;
                                        c2340w1 = c2340w3;
                                        i53 = i72;
                                        i54 = i73;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_34 /* 34 */:
                                    case 48:
                                        bArr6 = bArr;
                                        objArr = objArr2;
                                        i72 = i11;
                                        c2340w3 = c2340w0;
                                        i73 = iK;
                                        if (i24 == 2) {
                                            if (i24 == 0) {
                                                c14 = (C1) interfaceC2307p1;
                                                iJ3 = C2345x0.m(bArr6, i73, c2340w3);
                                                c14.d(L0.b(c2340w3.f19346b));
                                                while (iJ3 < i72) {
                                                    iJ14 = C2345x0.j(bArr6, iJ3, c2340w3);
                                                    if (i51 == c2340w3.f19345a) {
                                                        iJ3 = C2345x0.m(bArr6, iJ14, c2340w3);
                                                        c14.d(L0.b(c2340w3.f19346b));
                                                    }
                                                }
                                            }
                                            bArr2 = bArr6;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            c15 = (C1) interfaceC2307p1;
                                            iJ3 = C2345x0.j(bArr6, i73, c2340w3);
                                            i80 = c2340w3.f19345a + iJ3;
                                            while (iJ3 < i80) {
                                                iJ3 = C2345x0.m(bArr6, iJ3, c2340w3);
                                                c15.d(L0.b(c2340w3.f19346b));
                                            }
                                            if (iJ3 != i80) {
                                                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        bArr2 = bArr6;
                                        unsafe11 = unsafe6;
                                        z12 = true;
                                        c2340w1 = c2340w3;
                                        i53 = i72;
                                        i54 = i73;
                                        if (iJ3 != i54) {
                                            obj3 = obj;
                                            i12 = i12;
                                            i91 = iJ3;
                                            bArr8 = bArr2;
                                            i11 = i53;
                                            i96 = i51;
                                            i94 = i14;
                                            i92 = i52;
                                            i90 = 3;
                                            i93 = i19;
                                            q12 = this;
                                            c2340w2 = c2340w1;
                                            c2340w6 = c2340w2;
                                        } else {
                                            obj2 = obj;
                                            i22 = iJ3;
                                            i16 = i51;
                                            unsafe = unsafe11;
                                            i21 = i52;
                                            i20 = i12;
                                        }
                                        break;
                                    default:
                                        if (i24 == 3) {
                                            i81 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                            interfaceC2263g2B = q12.B(i19);
                                            objArr = objArr2;
                                            i73 = iK;
                                            iJ3 = C2345x0.d(interfaceC2263g2B, bArr, iK, i11, i81, c2340w0);
                                            c2340w4 = c2340w0;
                                            unsafe8 = unsafe6;
                                            interfaceC2307p1.add(c2340w4.f19347c);
                                            i82 = i11;
                                            while (true) {
                                                if (iJ3 < i82) {
                                                    c2340w5 = c2340w4;
                                                    iJ15 = C2345x0.j(bArr, iJ3, c2340w5);
                                                    if (i51 == c2340w5.f19345a) {
                                                        iJ3 = C2345x0.d(interfaceC2263g2B, bArr, iJ15, i11, i81, c2340w0);
                                                        interfaceC2307p1.add(c2340w5.f19347c);
                                                        i82 = i82;
                                                        c2340w4 = c2340w5;
                                                        unsafe8 = unsafe8;
                                                        i81 = i81;
                                                    } else {
                                                        bArr6 = bArr;
                                                        i72 = i82;
                                                        unsafe6 = unsafe8;
                                                        c2340w3 = c2340w5;
                                                    }
                                                } else {
                                                    bArr6 = bArr;
                                                    i72 = i82;
                                                    unsafe6 = unsafe8;
                                                    c2340w3 = c2340w4;
                                                }
                                            }
                                            bArr2 = bArr6;
                                            unsafe11 = unsafe6;
                                            z12 = true;
                                            c2340w1 = c2340w3;
                                            i53 = i72;
                                            i54 = i73;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        } else {
                                            objArr = objArr2;
                                            i53 = i11;
                                            i54 = iK;
                                            i19 = i19;
                                            i52 = i52;
                                            i51 = i51 == true ? 1 : 0;
                                            unsafe11 = unsafe6;
                                            iArr = iArr;
                                            z12 = true;
                                            bArr2 = bArr;
                                            c2340w1 = c2340w0;
                                            iJ3 = i54;
                                            if (iJ3 != i54) {
                                                obj3 = obj;
                                                i12 = i12;
                                                i91 = iJ3;
                                                bArr8 = bArr2;
                                                i11 = i53;
                                                i96 = i51;
                                                i94 = i14;
                                                i92 = i52;
                                                i90 = 3;
                                                i93 = i19;
                                                q12 = this;
                                                c2340w2 = c2340w1;
                                                c2340w6 = c2340w2;
                                            } else {
                                                obj2 = obj;
                                                i22 = iJ3;
                                                i16 = i51;
                                                unsafe = unsafe11;
                                                i21 = i52;
                                                i20 = i12;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                objArr = objArr2;
                                i83 = iK;
                                i19 = i19;
                                i52 = i52;
                                i51 = i51 == true ? 1 : 0;
                                unsafe11 = unsafe6;
                                iArr = iArr;
                                bArr7 = bArr;
                                c2340w1 = c2340w0;
                                if (iX == 50) {
                                    obj2 = obj;
                                    unsafe10 = f19164m;
                                    i84 = i19;
                                    j12 = iArr[i19 + 2] & 1048575;
                                    switch (iX) {
                                        case 51:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 1) {
                                                iM = i85 + 8;
                                                unsafe10.putObject(obj2, j10, Double.valueOf(Double.longBitsToDouble(C2345x0.q(i85, bArr7))));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 52:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 5) {
                                                iM = i85 + 4;
                                                unsafe10.putObject(obj2, j10, Float.valueOf(Float.intBitsToFloat(C2345x0.c(i85, bArr7))));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iM = C2345x0.m(bArr7, i85, c2340w1);
                                                unsafe10.putObject(obj2, j10, Long.valueOf(c2340w1.f19346b));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iM = C2345x0.j(bArr7, i85, c2340w1);
                                                unsafe10.putObject(obj2, j10, Integer.valueOf(c2340w1.f19345a));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 1) {
                                                iM = i85 + 8;
                                                unsafe10.putObject(obj2, j10, Long.valueOf(C2345x0.q(i85, bArr7)));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 5) {
                                                iM = i85 + 4;
                                                unsafe10.putObject(obj2, j10, Integer.valueOf(C2345x0.c(i85, bArr7)));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 58:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iM = C2345x0.m(bArr7, i85, c2340w1);
                                                if (c2340w1.f19346b != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                unsafe10.putObject(obj2, j10, Boolean.valueOf(z18));
                                                unsafe10.putInt(obj2, j12, i21);
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 59:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 2) {
                                                iJ16 = C2345x0.j(bArr7, i85, c2340w1);
                                                i86 = c2340w1.f19345a;
                                                if (i86 == 0) {
                                                    unsafe10.putObject(obj2, j10, "");
                                                } else {
                                                    i87 = iJ16 + i86;
                                                    if ((i25 & 536870912) == 0) {
                                                    }
                                                    unsafe10.putObject(obj2, j10, new String(bArr7, iJ16, i86, C2312q1.f19299a));
                                                    iJ16 = i87;
                                                }
                                                unsafe10.putInt(obj2, j12, i21);
                                                iM = iJ16;
                                            } else {
                                                iM = i85;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                            i88 = i84;
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 2) {
                                                Object objD3 = D(obj2, i21, i88);
                                                int iO4 = C2345x0.o(objD3, B(i88), bArr, i85, i11, c2340w0);
                                                m(obj2, i21, i88, objD3);
                                                iM = iO4;
                                                bArr7 = bArr7;
                                                i84 = i88;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            } else {
                                                i84 = i88;
                                                iM = i85;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            }
                                            break;
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                            i88 = i84;
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 2) {
                                                iA2 = C2345x0.a(bArr7, i85, c2340w1);
                                                unsafe10.putObject(obj2, j10, c2340w1.f19347c);
                                                unsafe10.putInt(obj2, j12, i21);
                                                iM = iA2;
                                                i84 = i88;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            }
                                            i84 = i88;
                                            iM = i85;
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 63:
                                            i88 = i84;
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iA2 = C2345x0.j(bArr7, i85, c2340w1);
                                                i89 = c2340w1.f19345a;
                                                interfaceC2292m1A2 = A(i88);
                                                if (interfaceC2292m1A2 != null) {
                                                    unsafe10.putObject(obj2, j10, Integer.valueOf(i89));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                } else {
                                                    unsafe10.putObject(obj2, j10, Integer.valueOf(i89));
                                                    unsafe10.putInt(obj2, j12, i21);
                                                }
                                                iM = iA2;
                                                i84 = i88;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            }
                                            i84 = i88;
                                            iM = i85;
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 66:
                                            i88 = i84;
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iA2 = C2345x0.j(bArr7, i85, c2340w1);
                                                unsafe10.putObject(obj2, j10, Integer.valueOf(L0.a(c2340w1.f19345a)));
                                                unsafe10.putInt(obj2, j12, i21);
                                                iM = iA2;
                                                i84 = i88;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            }
                                            i84 = i88;
                                            iM = i85;
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 67:
                                            i88 = i84;
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            if (i24 == 0) {
                                                iA2 = C2345x0.m(bArr7, i85, c2340w1);
                                                unsafe10.putObject(obj2, j10, Long.valueOf(L0.b(c2340w1.f19346b)));
                                                unsafe10.putInt(obj2, j12, i21);
                                                iM = iA2;
                                                i84 = i88;
                                                if (iM != i85) {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    q12 = this;
                                                    i93 = i84;
                                                    i11 = i11;
                                                    i12 = i12;
                                                    i91 = iM;
                                                    i96 = i16 == true ? 1 : 0;
                                                    i92 = i21;
                                                    c2340w6 = c2340w1;
                                                    obj3 = obj2;
                                                    i94 = i14;
                                                    unsafe11 = unsafe;
                                                    i90 = 3;
                                                    bArr8 = bArr7;
                                                } else {
                                                    c2340w1 = c2340w1;
                                                    i85 = i83;
                                                    i19 = i84;
                                                    i20 = i12;
                                                    i22 = iM;
                                                }
                                            }
                                            i84 = i88;
                                            iM = i85;
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                        case 68:
                                            if (i24 == 3) {
                                                break;
                                            } else {
                                                int i1114 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                                Object objD4 = D(obj2, i52, i84);
                                                InterfaceC2263g2 interfaceC2263g2B5 = B(i84);
                                                i16 = i51 == true ? 1 : 0;
                                                unsafe = unsafe11;
                                                int iN2 = C2345x0.n(objD4, interfaceC2263g2B5, bArr, i83, i11, i1114, c2340w0);
                                                m(obj2, i52, i84, objD4);
                                                i21 = i52;
                                                iM = iN2;
                                            }
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                                break;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                                break;
                                            }
                                        default:
                                            i16 = i51 == true ? 1 : 0;
                                            unsafe = unsafe11;
                                            i85 = i83;
                                            i21 = i52;
                                            iM = i85;
                                            if (iM != i85) {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                q12 = this;
                                                i93 = i84;
                                                i11 = i11;
                                                i12 = i12;
                                                i91 = iM;
                                                i96 = i16 == true ? 1 : 0;
                                                i92 = i21;
                                                c2340w6 = c2340w1;
                                                obj3 = obj2;
                                                i94 = i14;
                                                unsafe11 = unsafe;
                                                i90 = 3;
                                                bArr8 = bArr7;
                                            } else {
                                                c2340w1 = c2340w1;
                                                i85 = i83;
                                                i19 = i84;
                                                i20 = i12;
                                                i22 = iM;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i24 == 2) {
                                        unsafe9 = f19164m;
                                        int i1115 = i19 / 3;
                                        Object obj5 = objArr[i1115 + i1115];
                                        object = unsafe9.getObject(obj, j10);
                                        if (!((H1) object).g()) {
                                            H1 h1C2 = H1.a().c();
                                            I1.a(h1C2, object);
                                            unsafe9.putObject(obj, j10, h1C2);
                                        }
                                        throw null;
                                    }
                                    obj2 = obj;
                                    i22 = i83;
                                    i16 = i51;
                                    unsafe = unsafe11;
                                    i21 = i52;
                                    i20 = i12;
                                }
                            }
                        } else if (i24 == 2) {
                            interfaceC2307p1U = (InterfaceC2307p1) unsafe5.getObject(obj3, j10);
                            if (!interfaceC2307p1U.zzc()) {
                                int size5 = interfaceC2307p1U.size();
                                interfaceC2307p1U = interfaceC2307p1U.u(size5 != 0 ? size5 + size5 : 10);
                                unsafe5.putObject(obj3, j10, interfaceC2307p1U);
                            }
                            i91 = C2345x0.f(q12.B(i50), i26 == true ? 1 : 0, bArr, iK, i11, interfaceC2307p1U, c2340w0);
                            c2340w6 = c2340w0;
                            i93 = i50;
                            i96 = i26 == true ? 1 : 0;
                            i92 = i98;
                            i90 = 3;
                            unsafe11 = unsafe5;
                            i94 = i49;
                            bArr8 = bArr;
                            i11 = i11;
                            i12 = i12;
                        } else {
                            i14 = i49;
                            objArr = objArr2;
                            i19 = i50;
                            i83 = iK;
                            i51 = i26 == true ? 1 : 0;
                            unsafe11 = unsafe5;
                            i52 = i98;
                            iArr = iArr;
                            c2340w1 = c2340w0;
                            obj2 = obj3;
                            i22 = i83;
                            i16 = i51;
                            unsafe = unsafe11;
                            i21 = i52;
                            i20 = i12;
                        }
                    }
                } else {
                    objArr = objArr2;
                    i19 = i17;
                    i20 = i12;
                    unsafe = unsafe11;
                    i21 = i98;
                    i14 = i94;
                    c2340w1 = c2340w6;
                    i22 = iK;
                    iArr = iArr2;
                    obj2 = obj3;
                    i16 = i97;
                }
                if (i16 == i20) {
                }
                if (this.f19170f) {
                    U0 u13 = U0.f19192b;
                    V1 v11 = V1.f19195c;
                    u10 = U0.f19192b;
                    u11 = c2340w1.f19348d;
                    if (u11 != u10) {
                        c2267h1A = u11.a(i21, this.f19169e);
                        if (c2267h1A == null) {
                            i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                            q11 = this;
                            i23 = i20;
                        } else {
                            AbstractC2257f1 abstractC2257f2 = (AbstractC2257f1) obj2;
                            abstractC2257f2.t();
                            i91 = C2345x0.b((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, abstractC2257f2, c2267h1A, c2340w0);
                            i23 = i20;
                            q11 = this;
                        }
                    } else {
                        i23 = i20;
                        q11 = this;
                        i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                    }
                } else {
                    i23 = i20;
                    q11 = this;
                    i91 = C2345x0.i((i16 == true ? 1 : 0) == true ? 1 : 0, bArr, i22, i11, t(obj), c2340w0);
                }
                i11 = i11;
                c2340w6 = c2340w0;
                i96 = i16 == true ? 1 : 0;
                i12 = i23;
                obj3 = obj2;
                i92 = i21;
                i94 = i14;
                unsafe11 = unsafe;
                i90 = 3;
                bArr8 = bArr;
                Q1<T> q14 = q11;
                i93 = i19;
                q12 = q14;
            } else {
                q10 = q12;
                objArr = objArr2;
                i13 = i12;
                obj2 = obj3;
                unsafe = unsafe11;
                i14 = i94;
                iArr = iArr2;
                i15 = i95;
                i16 = i96;
            }
        }
        int i120 = i14;
        if (i120 != 1048575) {
            unsafe.putInt(obj2, i120, i15);
        }
        for (int i121 = q10.f19172h; i121 < q10.f19173i; i121++) {
            int i122 = q10.f19171g[i121];
            int i123 = iArr[i122];
            Object objI = C2357z2.i(q10.y(i122) & 1048575, obj2);
            if (objI != null && q10.A(i122) != null) {
                int i124 = i122 / 3;
                throw null;
            }
        }
        if (i13 == 0) {
            if (i91 != i11) {
                throw new C2321s1("Failed to parse the message.");
            }
        } else if (i91 > i11 || i16 != i13) {
            throw new C2321s1("Failed to parse the message.");
        }
        return i91;
    }

    public final int w(int i10, int i11) {
        int[] iArr = this.f19165a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final int y(int i10) {
        return this.f19165a[i10 + 1];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final Object zze() {
        return (AbstractC2272i1) ((AbstractC2272i1) this.f19169e).q(4, null);
    }
}
