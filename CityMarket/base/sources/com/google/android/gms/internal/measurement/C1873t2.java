package com.google.android.gms.internal.measurement;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.Build;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1873t2<T> implements C2<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f18372l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Unsafe f18373m = T2.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f18374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f18375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1806p2 f18378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f18381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f18383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final L2 f18384k;

    private C1873t2(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC1806p2 interfaceC1806p2, boolean z10, int[] iArr2, int i12, int i13, C1907v2 c1907v2, C1637f2 c1637f2, L2 l9, B1 b10, C1738l2 c1738l2) {
        this.f18374a = iArr;
        this.f18375b = objArr;
        this.f18376c = i10;
        this.f18377d = i11;
        this.f18380g = interfaceC1806p2 instanceof O1;
        boolean z11 = false;
        if (b10 != null && (interfaceC1806p2 instanceof L1)) {
            z11 = true;
        }
        this.f18379f = z11;
        this.f18381h = iArr2;
        this.f18382i = i12;
        this.f18383j = i13;
        this.f18384k = l9;
        this.f18378e = interfaceC1806p2;
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof O1) {
            return ((O1) obj).l();
        }
        return true;
    }

    public static void l(Object obj) {
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int m(long j10, Object obj) {
        return ((Integer) T2.l(j10, obj)).intValue();
    }

    public static long n(long j10, Object obj) {
        return ((Long) T2.l(j10, obj)).longValue();
    }

    public static final int v(byte[] bArr, int i10, int i11, zzaig zzaigVar, Class cls, C1602d1 c1602d1) throws C1603d2 {
        int i12;
        zzaig zzaigVar2 = zzaig.zza;
        switch (zzaigVar.ordinal()) {
            case 0:
                i12 = i10 + 8;
                c1602d1.f17952c = Double.valueOf(Double.longBitsToDouble(C1619e1.f(i10, bArr)));
                break;
            case 1:
                i12 = i10 + 4;
                c1602d1.f17952c = Float.valueOf(Float.intBitsToFloat(C1619e1.e(i10, bArr)));
                break;
            case 2:
            case 3:
                int iD = C1619e1.d(bArr, i10, c1602d1);
                c1602d1.f17952c = Long.valueOf(c1602d1.f17951b);
                return iD;
            case 4:
            case 12:
            case 13:
                int iA = C1619e1.a(bArr, i10, c1602d1);
                c1602d1.f17952c = Integer.valueOf(c1602d1.f17950a);
                return iA;
            case 5:
            case 15:
                i12 = i10 + 8;
                c1602d1.f17952c = Long.valueOf(C1619e1.f(i10, bArr));
                break;
            case 6:
            case 14:
                i12 = i10 + 4;
                c1602d1.f17952c = Integer.valueOf(C1619e1.e(i10, bArr));
                break;
            case 7:
                int iD2 = C1619e1.d(bArr, i10, c1602d1);
                c1602d1.f17952c = Boolean.valueOf(c1602d1.f17951b != 0);
                return iD2;
            case 8:
                return C1619e1.g(bArr, i10, c1602d1);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                C2 c2B = C1975z2.f18520b.b(cls);
                O1 o1Zza = c2B.zza();
                int iJ = C1619e1.j(o1Zza, c2B, bArr, i10, i11, c1602d1);
                c2B.a(o1Zza);
                c1602d1.f17952c = o1Zza;
                return iJ;
            case 11:
                return C1619e1.h(bArr, i10, c1602d1);
            case 16:
                int iA2 = C1619e1.a(bArr, i10, c1602d1);
                int i13 = c1602d1.f17950a;
                c1602d1.f17952c = Integer.valueOf((-(i13 & 1)) ^ (i13 >>> 1));
                return iA2;
            case 17:
                int iD3 = C1619e1.d(bArr, i10, c1602d1);
                long j10 = c1602d1.f17951b;
                c1602d1.f17952c = Long.valueOf((-(j10 & 1)) ^ (j10 >>> 1));
                return iD3;
        }
        return i12;
    }

    public static M2 w(Object obj) {
        O1 o10 = (O1) obj;
        M2 m10 = o10.zzc;
        if (m10 != M2.f17560f) {
            return m10;
        }
        M2 m2A = M2.a();
        o10.zzc = m2A;
        return m2A;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0259  */
    /* JADX WARN: Code duplicated, block: B:127:0x025c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0279  */
    /* JADX WARN: Code duplicated, block: B:132:0x027d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0341  */
    /* JADX WARN: Code duplicated, block: B:187:0x0395  */
    public static C1873t2 y(InterfaceC1772n2 interfaceC1772n2, C1907v2 c1907v2, C1637f2 c1637f2, N2 n10, C1 c10, C1738l2 c1738l2) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        int i17;
        char cCharAt2;
        int i18;
        char cCharAt3;
        int i19;
        char cCharAt4;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        char cCharAt7;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i28;
        Field fieldZ;
        int i29;
        char cCharAt8;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldZ2;
        int i35;
        Object obj2;
        Field fieldZ3;
        int i36;
        char cCharAt9;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        Unsafe unsafe = f18373m;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(interfaceC1772n2 instanceof B2)) {
            throw null;
        }
        B2 b10 = (B2) interfaceC1772n2;
        String strA = b10.a();
        int length = strA.length();
        int i40 = 0;
        char c11 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strA.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt3 = strA.charAt(i10);
        if (iCharAt3 >= 55296) {
            int i43 = iCharAt3 & 8191;
            int i44 = 13;
            while (true) {
                i39 = i42 + 1;
                cCharAt12 = strA.charAt(i42);
                if (cCharAt12 < 55296) {
                    break;
                }
                i43 |= (cCharAt12 & 8191) << i44;
                i44 += 13;
                i42 = i39;
            }
            iCharAt3 = i43 | (cCharAt12 << i44);
            i42 = i39;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i14 = 0;
            i11 = 0;
            i13 = 0;
            iArr = f18372l;
            i12 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt4 = strA.charAt(i42);
            if (iCharAt4 >= 55296) {
                int i46 = iCharAt4 & 8191;
                int i47 = 13;
                while (true) {
                    i22 = i45 + 1;
                    cCharAt7 = strA.charAt(i45);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i22;
                }
                iCharAt4 = i46 | (cCharAt7 << i47);
                i45 = i22;
            }
            int i48 = i45 + 1;
            int iCharAt5 = strA.charAt(i45);
            if (iCharAt5 >= 55296) {
                int i49 = iCharAt5 & 8191;
                int i50 = 13;
                while (true) {
                    i21 = i48 + 1;
                    cCharAt6 = strA.charAt(i48);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i21;
                }
                iCharAt5 = i49 | (cCharAt6 << i50);
                i48 = i21;
            }
            int i51 = i48 + 1;
            int iCharAt6 = strA.charAt(i48);
            if (iCharAt6 >= 55296) {
                int i52 = iCharAt6 & 8191;
                int i53 = 13;
                while (true) {
                    i20 = i51 + 1;
                    cCharAt5 = strA.charAt(i51);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i20;
                }
                iCharAt6 = i52 | (cCharAt5 << i53);
                i51 = i20;
            }
            int i54 = i51 + 1;
            int iCharAt7 = strA.charAt(i51);
            if (iCharAt7 >= 55296) {
                int i55 = iCharAt7 & 8191;
                int i56 = 13;
                while (true) {
                    i19 = i54 + 1;
                    cCharAt4 = strA.charAt(i54);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i19;
                }
                iCharAt7 = i55 | (cCharAt4 << i56);
                i54 = i19;
            }
            int i57 = i54 + 1;
            iCharAt = strA.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i18 = i57 + 1;
                    cCharAt3 = strA.charAt(i57);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i18;
                }
                iCharAt = i58 | (cCharAt3 << i59);
                i57 = i18;
            }
            int i60 = i57 + 1;
            iCharAt2 = strA.charAt(i57);
            if (iCharAt2 >= 55296) {
                int i61 = iCharAt2 & 8191;
                int i62 = 13;
                while (true) {
                    i17 = i60 + 1;
                    cCharAt2 = strA.charAt(i60);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i17;
                }
                iCharAt2 = i61 | (cCharAt2 << i62);
                i60 = i17;
            }
            int i63 = i60 + 1;
            if (strA.charAt(i60) >= 55296) {
                while (true) {
                    i16 = i63 + 1;
                    if (strA.charAt(i63) < 55296) {
                        break;
                    }
                    i63 = i16;
                }
                i63 = i16;
            }
            int i64 = i63 + 1;
            int iCharAt8 = strA.charAt(i63);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i15 = i64 + 1;
                    cCharAt = strA.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i15;
                }
                iCharAt8 = i65 | (cCharAt << i66);
                i64 = i15;
            }
            i11 = iCharAt4 + iCharAt4 + iCharAt5;
            i40 = iCharAt4;
            iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i12 = iCharAt6;
            i42 = i64;
            i13 = iCharAt8;
            i14 = iCharAt7;
        }
        Object[] objArrB = b10.b();
        Class<?> cls = b10.zzb().getClass();
        int i67 = i13 + iCharAt2;
        int i68 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i68];
        int i69 = i13;
        int i70 = i67;
        int i71 = 0;
        int i72 = 0;
        while (i42 < length) {
            int i73 = i42 + 1;
            int iCharAt9 = strA.charAt(i42);
            if (iCharAt9 >= c11) {
                int i74 = iCharAt9 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i38 = i75 + 1;
                    cCharAt11 = strA.charAt(i75);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i38;
                }
                iCharAt9 = i74 | (cCharAt11 << i76);
                i23 = i38;
            } else {
                i23 = i73;
            }
            int i77 = i23 + 1;
            int iCharAt10 = strA.charAt(i23);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i37 = i79 + 1;
                    cCharAt10 = strA.charAt(i79);
                    if (cCharAt10 < c11) {
                        break;
                    }
                    i78 |= (cCharAt10 & 8191) << i80;
                    i80 += 13;
                    i79 = i37;
                }
                iCharAt10 = i78 | (cCharAt10 << i80);
                i24 = i37;
            } else {
                i24 = i77;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i81 = iCharAt10 & C2606t1.f25309c;
            int i82 = length;
            int i83 = iCharAt10 & 2048;
            int i84 = i71;
            if (i81 >= 51) {
                int i85 = i24 + 1;
                int iCharAt11 = strA.charAt(i24);
                if (iCharAt11 >= 55296) {
                    int i86 = iCharAt11 & 8191;
                    int i87 = i85;
                    int i88 = 13;
                    while (true) {
                        i36 = i87 + 1;
                        cCharAt9 = strA.charAt(i87);
                        i25 = i14;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i86 |= (cCharAt9 & 8191) << i88;
                        i88 += 13;
                        i87 = i36;
                        i14 = i25;
                    }
                    iCharAt11 = i86 | (cCharAt9 << i88);
                    i32 = i36;
                } else {
                    i25 = i14;
                    i32 = i85;
                }
                int i89 = i81 - 51;
                int i90 = i32;
                if (i89 == 9 || i89 == 17) {
                    i33 = i11 + 1;
                    int i91 = i72 / 3;
                    objArr[i91 + i91 + 1] = objArrB[i11];
                } else {
                    if (i89 == 12) {
                        if (b10.zzc() == 1 || i83 != 0) {
                            i33 = i11 + 1;
                            int i92 = i72 / 3;
                            objArr[i92 + i92 + 1] = objArrB[i11];
                        } else {
                            i83 = 0;
                        }
                    }
                    i34 = iCharAt11 + iCharAt11;
                    obj = objArrB[i34];
                    if (obj instanceof Field) {
                        fieldZ2 = (Field) obj;
                    } else {
                        fieldZ2 = z(cls, (String) obj);
                        objArrB[i34] = fieldZ2;
                        iArr[i70] = i72;
                        i70++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZ2);
                    i35 = i34 + 1;
                    obj2 = objArrB[i35];
                    int i93 = i83;
                    if (obj2 instanceof Field) {
                        fieldZ3 = (Field) obj2;
                    } else {
                        fieldZ3 = z(cls, (String) obj2);
                        objArrB[i35] = fieldZ3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i83 = i93;
                    b10 = b10;
                    i28 = 0;
                    int i94 = i11;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZ3);
                    i24 = i90;
                    i26 = i12;
                    i27 = i94;
                }
                i11 = i33;
                i34 = iCharAt11 + iCharAt11;
                obj = objArrB[i34];
                if (obj instanceof Field) {
                    fieldZ2 = (Field) obj;
                } else {
                    fieldZ2 = z(cls, (String) obj);
                    objArrB[i34] = fieldZ2;
                    iArr[i70] = i72;
                    i70++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZ2);
                i35 = i34 + 1;
                obj2 = objArrB[i35];
                int i95 = i83;
                if (obj2 instanceof Field) {
                    fieldZ3 = (Field) obj2;
                } else {
                    fieldZ3 = z(cls, (String) obj2);
                    objArrB[i35] = fieldZ3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i83 = i95;
                b10 = b10;
                i28 = 0;
                int i96 = i11;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZ3);
                i24 = i90;
                i26 = i12;
                i27 = i96;
            } else {
                i25 = i14;
                int i97 = i11 + 1;
                Field fieldZ4 = z(cls, (String) objArrB[i11]);
                i26 = i12;
                if (i81 == 9 || i81 == 17) {
                    int i98 = i72 / 3;
                    objArr[i98 + i98 + 1] = fieldZ4.getType();
                } else {
                    if (i81 != 27) {
                        if (i81 == 49) {
                            i31 = i11 + 2;
                            i30 = 1;
                        } else if (i81 == 12 || i81 == 30 || i81 == 44) {
                            b10 = b10;
                            if (b10.zzc() == 1 || i83 != 0) {
                                i31 = i11 + 2;
                                int i99 = i72 / 3;
                                objArr[i99 + i99 + 1] = objArrB[i97];
                                i27 = i31;
                            } else {
                                i27 = i97;
                                i83 = 0;
                            }
                        } else if (i81 == 50) {
                            i27 = i11 + 2;
                            i69++;
                            iArr[i69] = i72;
                            int i100 = i72 / 3;
                            int i101 = i100 + i100;
                            objArr[i101] = objArrB[i97];
                            if (i83 != 0) {
                                objArr[i101 + 1] = objArrB[i27];
                                i27 = i11 + 3;
                            } else {
                                i83 = 0;
                            }
                            b10 = b10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZ4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i81 > 17) {
                            i28 = 0;
                        } else {
                            int i102 = i24 + 1;
                            int iCharAt12 = strA.charAt(i24);
                            if (iCharAt12 >= 55296) {
                                int i103 = iCharAt12 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i29 = i102 + 1;
                                    cCharAt8 = strA.charAt(i102);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt8 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i29;
                                }
                                iCharAt12 = i103 | (cCharAt8 << i104);
                                i102 = i29;
                            }
                            int i105 = (iCharAt12 / 32) + i40 + i40;
                            Object obj3 = objArrB[i105];
                            if (obj3 instanceof Field) {
                                fieldZ = (Field) obj3;
                            } else {
                                fieldZ = z(cls, (String) obj3);
                                objArrB[i105] = fieldZ;
                            }
                            int i106 = i83;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZ);
                            i28 = iCharAt12 % 32;
                            i24 = i102;
                            i83 = i106;
                        }
                    } else {
                        i30 = 1;
                        i31 = i11 + 2;
                    }
                    int i107 = i72 / 3;
                    objArr[i107 + i107 + i30] = objArrB[i97];
                    i27 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZ4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                        i28 = 0;
                    } else {
                        i28 = 0;
                    }
                }
                i27 = i97;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZ4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    i28 = 0;
                } else {
                    i28 = 0;
                }
            }
            int i108 = i72 + 1;
            iArr2[i72] = iCharAt9;
            int i109 = i72 + 2;
            iArr2[i108] = (i83 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | (i81 << 20) | iObjectFieldOffset;
            i72 += 3;
            iArr2[i109] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i24;
            i11 = i27;
            length = i82;
            i71 = i84;
            i12 = i26;
            b10 = b10;
            strA = strA;
            i14 = i25;
            c11 = 55296;
        }
        return new C1873t2(iArr2, objArr, i12, i14, b10.zzb(), false, iArr, i13, i67, c1907v2, c1637f2, n10, c10, c1738l2);
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(p183l7.i.e(11, str) + name.length() + 29 + String.valueOf(string).length());
            Dc.a.q(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(p246p8.a.h(" not found. Known fields are ", string, sb2), e10);
        }
    }

    public final void A(int i10, Object obj, Object obj2) {
        if (q(i10, obj2)) {
            int iJ = j(i10) & 1048575;
            Unsafe unsafe = f18373m;
            long j10 = iJ;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f18374a[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            C2 c2C = C(i10);
            if (!q(i10, obj)) {
                if (k(object)) {
                    O1 o1Zza = c2C.zza();
                    c2C.c(o1Zza, object);
                    unsafe.putObject(obj, j10, o1Zza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                r(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!k(object2)) {
                O1 o1Zza2 = c2C.zza();
                c2C.c(o1Zza2, object2);
                unsafe.putObject(obj, j10, o1Zza2);
                object2 = o1Zza2;
            }
            c2C.c(object2, object);
        }
    }

    public final void B(int i10, Object obj, Object obj2) {
        int[] iArr = this.f18374a;
        int i11 = iArr[i10];
        if (s(obj2, i11, i10)) {
            int iJ = j(i10) & 1048575;
            Unsafe unsafe = f18373m;
            long j10 = iJ;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            C2 c2C = C(i10);
            if (!s(obj, i11, i10)) {
                if (k(object)) {
                    O1 o1Zza = c2C.zza();
                    c2C.c(o1Zza, object);
                    unsafe.putObject(obj, j10, o1Zza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                t(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!k(object2)) {
                O1 o1Zza2 = c2C.zza();
                c2C.c(o1Zza2, object2);
                unsafe.putObject(obj, j10, o1Zza2);
                object2 = o1Zza2;
            }
            c2C.c(object2, object);
        }
    }

    public final C2 C(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f18375b;
        C2 c10 = (C2) objArr[i12];
        if (c10 != null) {
            return c10;
        }
        C2 c2B = C1975z2.f18520b.b((Class) objArr[i12 + 1]);
        objArr[i12] = c2B;
        return c2B;
    }

    public final Object D(int i10) {
        int i11 = i10 / 3;
        return this.f18375b[i11 + i11];
    }

    public final S1 E(int i10) {
        int i11 = i10 / 3;
        return (S1) this.f18375b[i11 + i11 + 1];
    }

    public final Object F(int i10, Object obj) {
        C2 c2C = C(i10);
        int iJ = j(i10) & 1048575;
        if (!q(i10, obj)) {
            return c2C.zza();
        }
        Object object = f18373m.getObject(obj, iJ);
        if (k(object)) {
            return object;
        }
        O1 o1Zza = c2C.zza();
        if (object != null) {
            c2C.c(o1Zza, object);
        }
        return o1Zza;
    }

    public final void G(int i10, Object obj, Object obj2) {
        f18373m.putObject(obj, j(i10) & 1048575, obj2);
        r(i10, obj);
    }

    public final Object H(Object obj, int i10, int i11) {
        C2 c2C = C(i11);
        if (!s(obj, i10, i11)) {
            return c2C.zza();
        }
        Object object = f18373m.getObject(obj, j(i11) & 1048575);
        if (k(object)) {
            return object;
        }
        O1 o1Zza = c2C.zza();
        if (object != null) {
            c2C.c(o1Zza, object);
        }
        return o1Zza;
    }

    public final void I(Object obj, int i10, int i11, Object obj2) {
        f18373m.putObject(obj, j(i11) & 1048575, obj2);
        t(obj, i10, i11);
    }

    public final Object J(int i10, Object obj, Object obj2, Object obj3) {
        S1 s1E;
        int i11 = this.f18374a[i10];
        Object objL = T2.l(j(i10) & 1048575, obj);
        if (objL == null || (s1E = E(i10)) == null) {
            return obj2;
        }
        C1688i2 c1688i2 = ((C1704j2) D(i10)).f18085a;
        Iterator it = ((C1721k2) objL).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!s1E.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = N2.i(obj3);
                }
                int iC = C1704j2.c(c1688i2, entry.getKey(), entry.getValue());
                C1737l1 c1737l1 = AbstractC1754m1.f18152b;
                byte[] bArr = new byte[iC];
                C1838r1 c1838r1 = new C1838r1(bArr, 0, iC, null);
                try {
                    C1704j2.b(c1838r1, c1688i2, entry.getKey(), entry.getValue());
                    c1838r1.b();
                    ((M2) obj2).f((i11 << 3) | 2, new C1737l1(bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final void K(int i10, C1822q1 c1822q1, Object obj) throws C1586c2 {
        long j10 = i10 & 1048575;
        if ((536870912 & i10) != 0) {
            c1822q1.q(2);
            T2.m(j10, obj, c1822q1.f18263a.w());
        } else if (!this.f18380g) {
            T2.m(j10, obj, c1822q1.z());
        } else {
            c1822q1.q(2);
            T2.m(j10, obj, c1822q1.f18263a.v());
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.C2
    public final void a(Object obj) {
        if (!k(obj)) {
            return;
        }
        int i10 = 0;
        if (obj instanceof O1) {
            O1 o10 = (O1) obj;
            o10.q(Integer.MAX_VALUE);
            o10.zza = 0;
            o10.m();
        }
        while (true) {
            int[] iArr = this.f18374a;
            if (i10 >= iArr.length) {
                ((O1) obj).zzc.c();
                if (this.f18379f) {
                    ((L1) obj).zzb.a();
                    return;
                }
                return;
            }
            int iJ = j(i10);
            int i11 = 1048575 & iJ;
            int i12 = (iJ >>> 20) & C2606t1.f25309c;
            long j10 = i11;
            if (i12 != 9) {
                if (i12 != 60 && i12 != 68) {
                    switch (i12) {
                        case 17:
                            if (q(i10, obj)) {
                                C(i10).a(f18373m.getObject(obj, j10));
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
                            ((Y1) T2.l(j10, obj)).zzb();
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            Unsafe unsafe = f18373m;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((C1721k2) object).d();
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (s(obj, iArr[i10], i10)) {
                    C(i10).a(f18373m.getObject(obj, j10));
                }
            } else if (q(i10, obj)) {
                C(i10).a(f18373m.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final int b(O1 o10) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int iHashCode = 0;
        for (int i13 = 0; i13 < this.f18374a.length; i13 += 3) {
            int iJ = j(i13);
            int i14 = (iJ >>> 20) & C2606t1.f25309c;
            if (i14 <= 50 || i14 >= 69) {
                long j10 = iJ & 1048575;
                int iHashCode2 = 37;
                switch (i14) {
                    case 0:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(T2.f17707c.e(j10, o10));
                        byte[] bArr = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 1:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(T2.f17707c.c(j10, o10));
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = T2.d(j10, o10);
                        byte[] bArr2 = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = T2.d(j10, o10);
                        byte[] bArr3 = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 4:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = T2.d(j10, o10);
                        byte[] bArr4 = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 6:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 7:
                        i11 = iHashCode * 53;
                        boolean zA = T2.f17707c.a(j10, o10);
                        byte[] bArr5 = W1.f17788a;
                        iFloatToIntBits = zA ? 1231 : 1237;
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 8:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = ((String) T2.l(j10, o10)).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 9:
                        i12 = iHashCode * 53;
                        Object objL = T2.l(j10, o10);
                        if (objL != null) {
                            iHashCode2 = objL.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 10:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.l(j10, o10).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 11:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 12:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 13:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = T2.d(j10, o10);
                        byte[] bArr6 = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 15:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.b(j10, o10);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 16:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = T2.d(j10, o10);
                        byte[] bArr7 = W1.f17788a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 17:
                        i12 = iHashCode * 53;
                        Object objL2 = T2.l(j10, o10);
                        if (objL2 != null) {
                            iHashCode2 = objL2.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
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
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.l(j10, o10).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = T2.l(j10, o10).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i15 = this.f18383j;
        while (true) {
            int[] iArr = this.f18381h;
            if (i15 >= iArr.length) {
                int iHashCode3 = o10.zzc.hashCode() + (iHashCode * 53);
                if (this.f18379f) {
                    return ((L1) o10).zzb.f17398a.hashCode() + (iHashCode3 * 53);
                }
                return iHashCode3;
            }
            int i16 = iArr[i15];
            if (!s(o10, 0, i16)) {
                iHashCode = T2.l(j(i16) & 1048575, o10).hashCode() + (iHashCode * 53);
            }
            i15++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void c(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f18374a;
            if (i10 >= iArr.length) {
                D2.a(obj, obj2);
                if (!this.f18379f || ((L1) obj2).zzb.f17398a.isEmpty()) {
                    return;
                }
                throw null;
            }
            int iJ = j(i10);
            int i11 = iArr[i10];
            long j10 = 1048575 & iJ;
            switch ((iJ >>> 20) & C2606t1.f25309c) {
                case 0:
                    if (q(i10, obj2)) {
                        T2.k(obj, j10, T2.f17707c.e(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 1:
                    if (q(i10, obj2)) {
                        T2.i(obj, j10, T2.f17707c.c(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 2:
                    if (q(i10, obj2)) {
                        T2.e(obj, j10, T2.d(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 3:
                    if (q(i10, obj2)) {
                        T2.e(obj, j10, T2.d(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 4:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 5:
                    if (q(i10, obj2)) {
                        T2.e(obj, j10, T2.d(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 6:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 7:
                    if (q(i10, obj2)) {
                        T2.g(obj, j10, T2.f17707c.a(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 8:
                    if (q(i10, obj2)) {
                        T2.m(j10, obj, T2.l(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 9:
                    A(i10, obj, obj2);
                    break;
                case 10:
                    if (q(i10, obj2)) {
                        T2.m(j10, obj, T2.l(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 11:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 12:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 13:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 14:
                    if (q(i10, obj2)) {
                        T2.e(obj, j10, T2.d(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 15:
                    if (q(i10, obj2)) {
                        T2.c(T2.b(j10, obj2), j10, obj);
                        r(i10, obj);
                    }
                    break;
                case 16:
                    if (q(i10, obj2)) {
                        T2.e(obj, j10, T2.d(j10, obj2));
                        r(i10, obj);
                    }
                    break;
                case 17:
                    A(i10, obj, obj2);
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
                    Y1 y1U0 = (Y1) T2.l(j10, obj);
                    Y1 y10 = (Y1) T2.l(j10, obj2);
                    int size = y1U0.size();
                    int size2 = y10.size();
                    if (size > 0 && size2 > 0) {
                        if (!y1U0.zza()) {
                            y1U0 = y1U0.U0(size2 + size);
                        }
                        y1U0.addAll(y10);
                    }
                    if (size > 0) {
                        y10 = y1U0;
                    }
                    T2.m(j10, obj, y10);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    N2 n10 = D2.f17340a;
                    T2.m(j10, obj, C1738l2.b(T2.l(j10, obj), T2.l(j10, obj2)));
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
                    if (s(obj2, i11, i10)) {
                        T2.m(j10, obj, T2.l(j10, obj2));
                        t(obj, i11, i10);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    B(i10, obj, obj2);
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(obj2, i11, i10)) {
                        T2.m(j10, obj, T2.l(j10, obj2));
                        t(obj, i11, i10);
                    }
                    break;
                case 68:
                    B(i10, obj, obj2);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void d(Object obj, byte[] bArr, int i10, int i11, C1602d1 c1602d1) {
        x(obj, bArr, i10, i11, 0, c1602d1);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb A[LOOP:2: B:53:0x00ea->B:58:0x00fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x011f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean e(Object obj) {
        int i10;
        int i11;
        List list;
        C2 c2C;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.f18382i) {
            int i16 = this.f18381h[i14];
            int iJ = j(i16);
            int[] iArr = this.f18374a;
            int i17 = iArr[i16 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i15) {
                if (i18 != 1048575) {
                    i13 = f18373m.getInt(obj, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i15;
                i11 = i13;
            }
            if ((268435456 & iJ) != 0 && !p(obj, i16, i10, i11, i19)) {
                return false;
            }
            int i20 = (iJ >>> 20) & C2606t1.f25309c;
            if (i20 == 9 || i20 == 17) {
                if (p(obj, i16, i10, i11, i19) && !C(i16).e(T2.l(iJ & 1048575, obj))) {
                    return false;
                }
            } else if (i20 == 27) {
                list = (List) T2.l(iJ & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    c2C = C(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!c2C.e(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (i20 == 60 || i20 == 68) {
                if (s(obj, iArr[i16], i16) && !C(i16).e(T2.l(iJ & 1048575, obj))) {
                    return false;
                }
            } else if (i20 == 49) {
                list = (List) T2.l(iJ & 1048575, obj);
                if (list.isEmpty()) {
                    c2C = C(i16);
                    while (i12 < list.size()) {
                        if (!c2C.e(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i20 != 50) {
                continue;
            } else {
                C1721k2 c1721k2 = (C1721k2) T2.l(iJ & 1048575, obj);
                if (!c1721k2.isEmpty() && ((C1704j2) D(i16)).e().f18057b.zza() == zzaih.MESSAGE) {
                    C2 c2B = null;
                    for (Object obj2 : c1721k2.values()) {
                        if (c2B == null) {
                            c2B = C1975z2.a().b(((O1) obj2).getClass());
                        }
                        if (!c2B.e(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i14++;
            i15 = i10;
            i13 = i11;
        }
        if (this.f18379f) {
            ((L1) obj).zzb.c();
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:147:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x0227  */
    /* JADX WARN: Code duplicated, block: B:98:0x0261  */
    @Override // com.google.android.gms.internal.measurement.C2
    public final int f(O1 o10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iC;
        int iC2;
        int i14;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iC3;
        int iNumberOfLeadingZeros3;
        int iB;
        int iC4;
        int iC5;
        int i15;
        int iNumberOfLeadingZeros4;
        int iNumberOfLeadingZeros5;
        int i16;
        int iNumberOfLeadingZeros6;
        int iNumberOfLeadingZeros7;
        int i17;
        int i18;
        int iA;
        int size;
        int size2;
        int iS;
        int iC6;
        int iNumberOfLeadingZeros8;
        int iB2;
        int iC7;
        int iB3;
        int iC8;
        int iC9;
        int iC10;
        int iC11;
        int iC12;
        int iNumberOfLeadingZeros9;
        int iNumberOfLeadingZeros10;
        int iNumberOfLeadingZeros11;
        int iNumberOfLeadingZeros12;
        int iNumberOfLeadingZeros13;
        int iB4;
        int iC13;
        int iC14;
        int i19;
        int iNumberOfLeadingZeros14;
        int iNumberOfLeadingZeros15;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24 = 1;
        Unsafe unsafe = f18373m;
        int i25 = 1048575;
        int i26 = 1048575;
        int i27 = 0;
        int i28 = 0;
        int iC15 = 0;
        while (true) {
            int[] iArr = this.f18374a;
            if (i28 >= iArr.length) {
                int iE = o10.zzc.e() + iC15;
                if (!this.f18379f) {
                    return iE;
                }
                H2 h10 = ((L1) o10).zzb.f17398a;
                if (h10.size() <= 0) {
                    return iE;
                }
                E2 e2A = h10.a(0);
                F1.f(e2A.a(), e2A.getValue());
                throw null;
            }
            int iJ = j(i28);
            int i29 = iArr[i28];
            int i30 = iArr[i28 + 2];
            int i31 = i30 & i25;
            int i32 = (iJ >>> 20) & C2606t1.f25309c;
            if (i32 <= 17) {
                if (i31 != i26) {
                    i27 = i31 == i25 ? 0 : unsafe.getInt(o10, i31);
                    i26 = i31;
                }
                i10 = i26;
                i11 = i27;
                i12 = i24 << (i30 >>> 20);
            } else {
                i10 = i26;
                i11 = i27;
                i12 = 0;
            }
            int i33 = iJ & i25;
            if (i32 >= zzafm.zzJ.zza()) {
                zzafm.zzW.zza();
            }
            long j10 = i33;
            switch (i32) {
                case 0:
                    i13 = i24;
                    if (p(o10, i28, i10, i11, i12)) {
                        iC = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC3 = (iC >>> 6) + 8;
                        iC15 += iC3;
                    }
                    break;
                case 1:
                    i13 = i24;
                    if (p(o10, i28, i10, i11, i12)) {
                        iC2 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC3 = (iC2 >>> 6) + 4;
                        iC15 += iC3;
                    }
                    break;
                case 2:
                    i13 = i24;
                    i14 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        long j11 = unsafe.getLong(o10, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j11);
                        iC3 = ((352 - iNumberOfLeadingZeros) >>> 6) + ((640 - (iNumberOfLeadingZeros2 * i14)) >>> 6);
                        iC15 += iC3;
                    }
                    break;
                case 3:
                    i13 = i24;
                    i14 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        long j12 = unsafe.getLong(o10, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j12);
                        iC3 = ((352 - iNumberOfLeadingZeros) >>> 6) + ((640 - (iNumberOfLeadingZeros2 * i14)) >>> 6);
                        iC15 += iC3;
                    }
                    break;
                case 4:
                    i13 = i24;
                    i14 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        int i34 = unsafe.getInt(o10, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i34);
                        iC3 = ((352 - iNumberOfLeadingZeros) >>> 6) + ((640 - (iNumberOfLeadingZeros2 * i14)) >>> 6);
                        iC15 += iC3;
                    }
                    break;
                case 5:
                    i13 = i24;
                    if (p(o10, i28, i10, i11, i12)) {
                        iC = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC3 = (iC >>> 6) + 8;
                        iC15 += iC3;
                    }
                    break;
                case 6:
                    i13 = i24;
                    if (p(o10, i28, i10, i11, i12)) {
                        iC2 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC3 = (iC2 >>> 6) + 4;
                        iC15 += iC3;
                    }
                    break;
                case 7:
                    if (p(o10, i28, i10, i11, i12)) {
                        i13 = 1;
                        iC3 = (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) + 1;
                        iC15 += iC3;
                    } else {
                        i13 = 1;
                    }
                    break;
                case 8:
                    if (p(o10, i28, i10, i11, i12)) {
                        int i35 = i29 << 3;
                        Object object = unsafe.getObject(o10, j10);
                        if (object instanceof AbstractC1754m1) {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i35) * 9;
                            iB = ((AbstractC1754m1) object).c();
                            iC4 = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                        } else {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i35) * 9;
                            iB = V2.b((String) object);
                            iC4 = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                        }
                        iC5 = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iC4 >>> 6) + iB;
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 9:
                    if (p(o10, i28, i10, i11, i12)) {
                        Object object2 = unsafe.getObject(o10, j10);
                        C2 c2C = C(i28);
                        N2 n10 = D2.f17340a;
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iB = ((Z0) object2).e(c2C);
                        iC4 = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                        iC5 = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iC4 >>> 6) + iB;
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 10:
                    if (p(o10, i28, i10, i11, i12)) {
                        AbstractC1754m1 abstractC1754m1 = (AbstractC1754m1) unsafe.getObject(o10, j10);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iB = abstractC1754m1.c();
                        iC4 = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                        iC5 = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iC4 >>> 6) + iB;
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 11:
                    i15 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        int i36 = unsafe.getInt(o10, j10);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i36);
                        i17 = (352 - iNumberOfLeadingZeros4) >>> 6;
                        i18 = 352 - (iNumberOfLeadingZeros5 * i15);
                        iC5 = i17 + (i18 >>> 6);
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 12:
                    i16 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        int i37 = unsafe.getInt(o10, j10);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(i37);
                        i17 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i18 = 640 - (iNumberOfLeadingZeros7 * i16);
                        iC5 = i17 + (i18 >>> 6);
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 13:
                    if (p(o10, i28, i10, i11, i12)) {
                        iC5 = (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) + 4;
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 14:
                    if (p(o10, i28, i10, i11, i12)) {
                        iC5 = (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) + 8;
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 15:
                    i15 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        int i38 = unsafe.getInt(o10, j10);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros((i38 >> 31) ^ (i38 + i38));
                        i17 = (352 - iNumberOfLeadingZeros4) >>> 6;
                        i18 = 352 - (iNumberOfLeadingZeros5 * i15);
                        iC5 = i17 + (i18 >>> 6);
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 16:
                    i16 = 9;
                    if (p(o10, i28, i10, i11, i12)) {
                        long j13 = unsafe.getLong(o10, j10);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros((j13 >> 63) ^ (j13 + j13));
                        i17 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i18 = 640 - (iNumberOfLeadingZeros7 * i16);
                        iC5 = i17 + (i18 >>> 6);
                        iC15 += iC5;
                    }
                    i13 = 1;
                    break;
                case 17:
                    if (p(o10, i28, i10, i11, i12)) {
                        iA = D2.A(i29, (InterfaceC1806p2) unsafe.getObject(o10, j10), C(i28));
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 18:
                    iA = D2.z(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    iA = D2.y(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(o10, j10);
                    N2 n11 = D2.f17340a;
                    if (list.size() == 0) {
                        size = 0;
                    } else {
                        size = (list.size() * (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6)) + D2.r(list);
                    }
                    iC15 += size;
                    i13 = i24;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(o10, j10);
                    N2 n12 = D2.f17340a;
                    size2 = list2.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.s(list2);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    List list3 = (List) unsafe.getObject(o10, j10);
                    N2 n13 = D2.f17340a;
                    size2 = list3.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.v(list3);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    iA = D2.z(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case 24:
                    iA = D2.y(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(o10, j10);
                    N2 n14 = D2.f17340a;
                    int size3 = list4.size();
                    iC15 += size3 == 0 ? 0 : ((androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) + i24) * size3;
                    i13 = i24;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(o10, j10);
                    N2 n15 = D2.f17340a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iNumberOfLeadingZeros8 = 0;
                    } else {
                        boolean z10 = list5 instanceof InterfaceC1620e2;
                        iNumberOfLeadingZeros8 = ((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6) * size4;
                        if (z10) {
                            InterfaceC1620e2 interfaceC1620e2 = (InterfaceC1620e2) list5;
                            for (int i39 = 0; i39 < size4; i39 += i24) {
                                Object objZzc = interfaceC1620e2.zzc();
                                if (objZzc instanceof AbstractC1754m1) {
                                    iB3 = ((AbstractC1754m1) objZzc).c();
                                    iC8 = androidx.camera.camera2.pipe.internal.j.c(iB3, 9, 352);
                                } else {
                                    iB3 = V2.b((String) objZzc);
                                    iC8 = androidx.camera.camera2.pipe.internal.j.c(iB3, 9, 352);
                                }
                                iNumberOfLeadingZeros8 = (iC8 >>> 6) + iB3 + iNumberOfLeadingZeros8;
                            }
                        } else {
                            for (int i40 = 0; i40 < size4; i40 += i24) {
                                Object obj = list5.get(i40);
                                if (obj instanceof AbstractC1754m1) {
                                    iB2 = ((AbstractC1754m1) obj).c();
                                    iC7 = androidx.camera.camera2.pipe.internal.j.c(iB2, 9, 352);
                                } else {
                                    iB2 = V2.b((String) obj);
                                    iC7 = androidx.camera.camera2.pipe.internal.j.c(iB2, 9, 352);
                                }
                                iNumberOfLeadingZeros8 = (iC7 >>> 6) + iB2 + iNumberOfLeadingZeros8;
                            }
                        }
                    }
                    iC15 += iNumberOfLeadingZeros8;
                    i13 = i24;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(o10, j10);
                    C2 c2C2 = C(i28);
                    N2 n16 = D2.f17340a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) * size5;
                        for (int i41 = 0; i41 < size5; i41 += i24) {
                            int iE2 = ((Z0) list6.get(i41)).e(c2C2);
                            iC9 = (androidx.camera.camera2.pipe.internal.j.c(iE2, 9, 352) >>> 6) + iE2 + iC9;
                        }
                    }
                    iC15 += iC9;
                    i13 = i24;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(o10, j10);
                    N2 n17 = D2.f17340a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iC10 = 0;
                    } else {
                        iC10 = size6 * (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6);
                        for (int i42 = 0; i42 < list7.size(); i42 += i24) {
                            int iC16 = ((AbstractC1754m1) list7.get(i42)).c();
                            iC10 += (androidx.camera.camera2.pipe.internal.j.c(iC16, 9, 352) >>> 6) + iC16;
                        }
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(o10, j10);
                    N2 n18 = D2.f17340a;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.w(list8);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(o10, j10);
                    N2 n19 = D2.f17340a;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.u(list9);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case 31:
                    iA = D2.y(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case 32:
                    iA = D2.z(i29, (List) unsafe.getObject(o10, j10));
                    iC15 += iA;
                    i13 = i24;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    List list10 = (List) unsafe.getObject(o10, j10);
                    N2 n20 = D2.f17340a;
                    size2 = list10.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.x(list10);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    List list11 = (List) unsafe.getObject(o10, j10);
                    N2 n21 = D2.f17340a;
                    size2 = list11.size();
                    if (size2 == 0) {
                        iC10 = 0;
                    } else {
                        iS = D2.t(list11);
                        iC6 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iC10 = (size2 * (iC6 >>> 6)) + iS;
                    }
                    iC15 += iC10;
                    i13 = i24;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(o10, j10);
                    N2 n22 = D2.f17340a;
                    int size7 = list12.size() * 8;
                    if (size7 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size7) * 9)) >>> 6, size7, iC15);
                    }
                    i13 = i24;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    List list13 = (List) unsafe.getObject(o10, j10);
                    N2 n23 = D2.f17340a;
                    int size8 = list13.size() * 4;
                    if (size8 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size8) * 9)) >>> 6, size8, iC15);
                    }
                    i13 = i24;
                    break;
                case 37:
                    int iR = D2.r((List) unsafe.getObject(o10, j10));
                    if (iR > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iR) * 9)) >>> 6, iR, iC15);
                    }
                    i13 = i24;
                    break;
                case 38:
                    int iS2 = D2.s((List) unsafe.getObject(o10, j10));
                    if (iS2 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iS2) * 9)) >>> 6, iS2, iC15);
                    }
                    i13 = i24;
                    break;
                case 39:
                    int iV = D2.v((List) unsafe.getObject(o10, j10));
                    if (iV > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iV) * 9)) >>> 6, iV, iC15);
                    }
                    i13 = i24;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    List list14 = (List) unsafe.getObject(o10, j10);
                    N2 n24 = D2.f17340a;
                    int size9 = list14.size() * 8;
                    if (size9 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size9) * 9)) >>> 6, size9, iC15);
                    }
                    i13 = i24;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    List list15 = (List) unsafe.getObject(o10, j10);
                    N2 n25 = D2.f17340a;
                    int size10 = list15.size() * 4;
                    if (size10 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size10) * 9)) >>> 6, size10, iC15);
                    }
                    i13 = i24;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(o10, j10);
                    N2 n26 = D2.f17340a;
                    int size11 = list16.size();
                    if (size11 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size11) * 9)) >>> 6, size11, iC15);
                    }
                    i13 = i24;
                    break;
                case 43:
                    int iW = D2.w((List) unsafe.getObject(o10, j10));
                    if (iW > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iW) * 9)) >>> 6, iW, iC15);
                    }
                    i13 = i24;
                    break;
                case 44:
                    int iU = D2.u((List) unsafe.getObject(o10, j10));
                    if (iU > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iU) * 9)) >>> 6, iU, iC15);
                    }
                    i13 = i24;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(o10, j10);
                    N2 n27 = D2.f17340a;
                    int size12 = list17.size() * 4;
                    if (size12 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size12) * 9)) >>> 6, size12, iC15);
                    }
                    i13 = i24;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(o10, j10);
                    N2 n28 = D2.f17340a;
                    int size13 = list18.size() * 8;
                    if (size13 > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size13) * 9)) >>> 6, size13, iC15);
                    }
                    i13 = i24;
                    break;
                case 47:
                    int iX = D2.x((List) unsafe.getObject(o10, j10));
                    if (iX > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iX) * 9)) >>> 6, iX, iC15);
                    }
                    i13 = i24;
                    break;
                case 48:
                    int iT = D2.t((List) unsafe.getObject(o10, j10));
                    if (iT > 0) {
                        iC15 = p246p8.a.e((352 - (Integer.numberOfLeadingZeros(i29 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iT) * 9)) >>> 6, iT, iC15);
                    }
                    i13 = i24;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(o10, j10);
                    C2 c2C3 = C(i28);
                    N2 n29 = D2.f17340a;
                    int size14 = list19.size();
                    if (size14 == 0) {
                        iNumberOfLeadingZeros8 = 0;
                    } else {
                        iNumberOfLeadingZeros8 = 0;
                        for (int i43 = 0; i43 < size14; i43 += i24) {
                            iNumberOfLeadingZeros8 += D2.A(i29, (InterfaceC1806p2) list19.get(i43), c2C3);
                        }
                    }
                    iC15 += iNumberOfLeadingZeros8;
                    i13 = i24;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    C1721k2 c1721k2 = (C1721k2) unsafe.getObject(o10, j10);
                    C1704j2 c1704j2 = (C1704j2) D(i28);
                    if (c1721k2.isEmpty()) {
                        size = 0;
                    } else {
                        size = 0;
                        for (Map.Entry entry : c1721k2.entrySet()) {
                            size += c1704j2.d(i29, entry.getKey(), entry.getValue());
                        }
                    }
                    iC15 += size;
                    i13 = i24;
                    break;
                case 51:
                    if (s(o10, i29, i28)) {
                        iC11 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC11 >>> 6) + 8;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 52:
                    if (s(o10, i29, i28)) {
                        iC12 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC12 >>> 6) + 4;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 53:
                    if (s(o10, i29, i28)) {
                        long jN = n(j10, o10);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(jN);
                        i20 = iNumberOfLeadingZeros10 * 9;
                        i21 = 352 - iNumberOfLeadingZeros9;
                        i22 = i21 >>> 6;
                        i23 = 640 - i20;
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 54:
                    if (s(o10, i29, i28)) {
                        long jN2 = n(j10, o10);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(jN2);
                        i20 = iNumberOfLeadingZeros10 * 9;
                        i21 = 352 - iNumberOfLeadingZeros9;
                        i22 = i21 >>> 6;
                        i23 = 640 - i20;
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 55:
                    if (s(o10, i29, i28)) {
                        int iM = m(j10, o10);
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros12 = Long.numberOfLeadingZeros(iM);
                        i20 = iNumberOfLeadingZeros12 * 9;
                        i21 = 352 - iNumberOfLeadingZeros11;
                        i22 = i21 >>> 6;
                        i23 = 640 - i20;
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 56:
                    if (s(o10, i29, i28)) {
                        iC11 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC11 >>> 6) + 8;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 57:
                    if (s(o10, i29, i28)) {
                        iC12 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC12 >>> 6) + 4;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 58:
                    if (s(o10, i29, i28)) {
                        iA = (androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352) >>> 6) + i24;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 59:
                    if (s(o10, i29, i28)) {
                        int i44 = i29 << 3;
                        Object object3 = unsafe.getObject(o10, j10);
                        if (object3 instanceof AbstractC1754m1) {
                            iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i44) * 9;
                            iB4 = ((AbstractC1754m1) object3).c();
                            iC13 = androidx.camera.camera2.pipe.internal.j.c(iB4, 9, 352);
                        } else {
                            iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i44) * 9;
                            iB4 = V2.b((String) object3);
                            iC13 = androidx.camera.camera2.pipe.internal.j.c(iB4, 9, 352);
                        }
                        iC14 = (iC13 >>> 6) + iB4;
                        i19 = 352 - iNumberOfLeadingZeros13;
                        iC15 += (i19 >>> 6) + iC14;
                    }
                    i13 = i24;
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (s(o10, i29, i28)) {
                        Object object4 = unsafe.getObject(o10, j10);
                        C2 c2C4 = C(i28);
                        N2 n30 = D2.f17340a;
                        int iNumberOfLeadingZeros16 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        int iE3 = ((Z0) object4).e(c2C4);
                        iC14 = (androidx.camera.camera2.pipe.internal.j.c(iE3, 9, 352) >>> 6) + iE3;
                        i19 = 352 - iNumberOfLeadingZeros16;
                        iC15 += (i19 >>> 6) + iC14;
                    }
                    i13 = i24;
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (s(o10, i29, i28)) {
                        AbstractC1754m1 abstractC1754m2 = (AbstractC1754m1) unsafe.getObject(o10, j10);
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iB4 = abstractC1754m2.c();
                        iC13 = androidx.camera.camera2.pipe.internal.j.c(iB4, 9, 352);
                        iC14 = (iC13 >>> 6) + iB4;
                        i19 = 352 - iNumberOfLeadingZeros13;
                        iC15 += (i19 >>> 6) + iC14;
                    }
                    i13 = i24;
                    break;
                case 62:
                    if (s(o10, i29, i28)) {
                        int iM2 = m(j10, o10);
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros15 = Integer.numberOfLeadingZeros(iM2);
                        i22 = (352 - iNumberOfLeadingZeros14) >>> 6;
                        i23 = 352 - (iNumberOfLeadingZeros15 * 9);
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 63:
                    if (s(o10, i29, i28)) {
                        int iM3 = m(j10, o10);
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros12 = Long.numberOfLeadingZeros(iM3);
                        i20 = iNumberOfLeadingZeros12 * 9;
                        i21 = 352 - iNumberOfLeadingZeros11;
                        i22 = i21 >>> 6;
                        i23 = 640 - i20;
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 64:
                    if (s(o10, i29, i28)) {
                        iC12 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC12 >>> 6) + 4;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 65:
                    if (s(o10, i29, i28)) {
                        iC11 = androidx.camera.camera2.pipe.internal.j.c(i29 << 3, 9, 352);
                        iA = (iC11 >>> 6) + 8;
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 66:
                    if (s(o10, i29, i28)) {
                        int iM4 = m(j10, o10);
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros15 = Integer.numberOfLeadingZeros((iM4 >> 31) ^ (iM4 + iM4));
                        i22 = (352 - iNumberOfLeadingZeros14) >>> 6;
                        i23 = 352 - (iNumberOfLeadingZeros15 * 9);
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 67:
                    if (s(o10, i29, i28)) {
                        long jN3 = n(j10, o10);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i29 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros((jN3 + jN3) ^ (jN3 >> 63));
                        i20 = iNumberOfLeadingZeros10 * 9;
                        i21 = 352 - iNumberOfLeadingZeros9;
                        i22 = i21 >>> 6;
                        i23 = 640 - i20;
                        iA = i22 + (i23 >>> 6);
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                case 68:
                    if (s(o10, i29, i28)) {
                        iA = D2.A(i29, (InterfaceC1806p2) unsafe.getObject(o10, j10), C(i28));
                        iC15 += iA;
                    }
                    i13 = i24;
                    break;
                default:
                    i13 = i24;
                    break;
            }
            i28 += 3;
            i26 = i10;
            i27 = i11;
            i24 = i13;
            i25 = 1048575;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // com.google.android.gms.internal.measurement.C2
    public final void g(Object obj, C1940x1 c1940x1) {
        Map.Entry entry;
        int i10;
        int i11;
        int i12;
        int i13;
        Map.Entry entry2;
        boolean z10;
        boolean z11;
        ?? r10 = 1;
        if (this.f18379f) {
            F1 f10 = ((L1) obj).zzb;
            if (f10.f17398a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) f10.b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = f18373m;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = this.f18374a;
            if (i16 >= iArr.length) {
                Map.Entry entry3 = entry;
                if (entry3 == null) {
                    ((O1) obj).zzc.d(c1940x1);
                    return;
                } else {
                    throw null;
                }
            }
            int iJ = j(i16);
            int i17 = iArr[i16];
            int i18 = (iJ >>> 20) & C2606t1.f25309c;
            if (i18 <= 17) {
                int i19 = iArr[i16 + 2];
                int i20 = i19 & 1048575;
                if (i20 != i14) {
                    i15 = i20 == 1048575 ? 0 : unsafe.getInt(obj, i20);
                    i14 = i20;
                }
                i11 = i15;
                i12 = r10 << (i19 >>> 20);
                i10 = i14;
            } else {
                i10 = i14;
                i11 = i15;
                i12 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iJ & 1048575;
            switch (i18) {
                case 0:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.i(i17, T2.j(j10, obj));
                    }
                    break;
                case 1:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.h(i17, T2.h(j10, obj));
                    }
                    break;
                case 2:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.f(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.k(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.l(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.m(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 6:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.n(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 7:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.o(i17, T2.f(j10, obj));
                    }
                    break;
                case 8:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            c1940x1.f18465a.j(i17, (String) object);
                        } else {
                            c1940x1.p(i17, (AbstractC1754m1) object);
                        }
                    }
                    break;
                case 9:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.t(i17, unsafe.getObject(obj, j10), C(i16));
                    }
                    break;
                case 10:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.p(i17, (AbstractC1754m1) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.q(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.j(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.e(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.g(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i13, i11, i12)) {
                        c1940x1.r(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 16:
                    i13 = i10;
                    entry2 = entry;
                    if (p(obj, i16, i10, i11, i12)) {
                        c1940x1.s(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 17:
                    if (p(obj, i16, i10, i11, i12)) {
                        c1940x1.u(i17, unsafe.getObject(obj, j10), C(i16));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 18:
                    z10 = false;
                    D2.d(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    z10 = false;
                    D2.e(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 20:
                    z10 = false;
                    D2.f(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 21:
                    z10 = false;
                    D2.g(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    z10 = false;
                    D2.k(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    z10 = false;
                    D2.i(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 24:
                    z10 = false;
                    D2.n(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 25:
                    z10 = false;
                    D2.q(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 26:
                    int i21 = iArr[i16];
                    List list = (List) unsafe.getObject(obj, j10);
                    N2 n10 = D2.f17340a;
                    if (list != null && !list.isEmpty()) {
                        c1940x1.a(i21, list);
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 27:
                    int i22 = iArr[i16];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    C2 c2C = C(i16);
                    N2 n11 = D2.f17340a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i23 = 0; i23 < list2.size(); i23 += r10) {
                            c1940x1.t(i22, list2.get(i23), c2C);
                        }
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 28:
                    int i24 = iArr[i16];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    N2 n12 = D2.f17340a;
                    if (list3 != null && !list3.isEmpty()) {
                        c1940x1.b(i24, list3);
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 29:
                    z11 = false;
                    D2.l(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 30:
                    z11 = false;
                    D2.p(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 31:
                    z11 = false;
                    D2.o(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 32:
                    z11 = false;
                    D2.j(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    z11 = false;
                    D2.m(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    z11 = false;
                    D2.h(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, false);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 35:
                    D2.d(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    D2.e(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 37:
                    D2.f(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 38:
                    D2.g(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 39:
                    D2.k(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    D2.i(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    D2.n(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 42:
                    D2.q(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 43:
                    D2.l(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 44:
                    D2.p(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 45:
                    D2.o(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 46:
                    D2.j(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 47:
                    D2.m(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 48:
                    D2.h(iArr[i16], (List) unsafe.getObject(obj, j10), c1940x1, r10);
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 49:
                    int i25 = iArr[i16];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    C2 c2C2 = C(i16);
                    N2 n13 = D2.f17340a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26 += r10) {
                            c1940x1.u(i25, list4.get(i26), c2C2);
                        }
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Object object2 = unsafe.getObject(obj, j10);
                    if (object2 != null) {
                        c1940x1.c(i17, ((C1704j2) D(i16)).e(), (C1721k2) object2);
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 51:
                    if (s(obj, i17, i16)) {
                        c1940x1.i(i17, ((Double) T2.l(j10, obj)).doubleValue());
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 52:
                    if (s(obj, i17, i16)) {
                        c1940x1.h(i17, ((Float) T2.l(j10, obj)).floatValue());
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 53:
                    if (s(obj, i17, i16)) {
                        c1940x1.f(i17, n(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 54:
                    if (s(obj, i17, i16)) {
                        c1940x1.k(i17, n(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 55:
                    if (s(obj, i17, i16)) {
                        c1940x1.l(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 56:
                    if (s(obj, i17, i16)) {
                        c1940x1.m(i17, n(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 57:
                    if (s(obj, i17, i16)) {
                        c1940x1.n(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 58:
                    if (s(obj, i17, i16)) {
                        c1940x1.o(i17, ((Boolean) T2.l(j10, obj)).booleanValue());
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 59:
                    if (s(obj, i17, i16)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            c1940x1.f18465a.j(i17, (String) object3);
                        } else {
                            c1940x1.p(i17, (AbstractC1754m1) object3);
                        }
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (s(obj, i17, i16)) {
                        c1940x1.t(i17, unsafe.getObject(obj, j10), C(i16));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (s(obj, i17, i16)) {
                        c1940x1.p(i17, (AbstractC1754m1) unsafe.getObject(obj, j10));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 62:
                    if (s(obj, i17, i16)) {
                        c1940x1.q(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 63:
                    if (s(obj, i17, i16)) {
                        c1940x1.j(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 64:
                    if (s(obj, i17, i16)) {
                        c1940x1.e(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 65:
                    if (s(obj, i17, i16)) {
                        c1940x1.g(i17, n(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 66:
                    if (s(obj, i17, i16)) {
                        c1940x1.r(i17, m(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 67:
                    if (s(obj, i17, i16)) {
                        c1940x1.s(i17, n(j10, obj));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                case 68:
                    if (s(obj, i17, i16)) {
                        c1940x1.u(i17, unsafe.getObject(obj, j10), C(i16));
                    }
                    i13 = i10;
                    entry2 = entry;
                    break;
                default:
                    i13 = i10;
                    entry2 = entry;
                    break;
            }
            i16 += 3;
            i15 = i11;
            entry = entry2;
            i14 = i13;
            r10 = 1;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean h(O1 o10, Object obj) {
        boolean zB;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f18374a;
            if (i10 < iArr.length) {
                int iJ = j(i10);
                int i11 = (iJ >>> 20) & C2606t1.f25309c;
                if (i11 <= 50 || i11 >= 69) {
                    long j10 = iJ & 1048575;
                    switch (i11) {
                        case 0:
                            if (o(o10, obj, i10)) {
                                R2 r10 = T2.f17707c;
                                if (Double.doubleToLongBits(r10.e(j10, o10)) == Double.doubleToLongBits(r10.e(j10, obj))) {
                                    continue;
                                }
                            }
                            return false;
                        case 1:
                            if (o(o10, obj, i10)) {
                                R2 r11 = T2.f17707c;
                                if (Float.floatToIntBits(r11.c(j10, o10)) == Float.floatToIntBits(r11.c(j10, obj))) {
                                    continue;
                                }
                            }
                            return false;
                        case 2:
                            if (!o(o10, obj, i10) || T2.d(j10, o10) != T2.d(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 3:
                            if (!o(o10, obj, i10) || T2.d(j10, o10) != T2.d(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 4:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 5:
                            if (!o(o10, obj, i10) || T2.d(j10, o10) != T2.d(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 6:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 7:
                            if (o(o10, obj, i10)) {
                                R2 r12 = T2.f17707c;
                                if (r12.a(j10, o10) == r12.a(j10, obj)) {
                                    continue;
                                }
                            }
                            return false;
                        case 8:
                            if (!o(o10, obj, i10) || !D2.B(T2.l(j10, o10), T2.l(j10, obj))) {
                                return false;
                            }
                            continue;
                            break;
                        case 9:
                            if (!o(o10, obj, i10) || !D2.B(T2.l(j10, o10), T2.l(j10, obj))) {
                                return false;
                            }
                            continue;
                            break;
                        case 10:
                            if (!o(o10, obj, i10) || !D2.B(T2.l(j10, o10), T2.l(j10, obj))) {
                                return false;
                            }
                            continue;
                            break;
                        case 11:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 12:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 13:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 14:
                            if (!o(o10, obj, i10) || T2.d(j10, o10) != T2.d(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 15:
                            if (!o(o10, obj, i10) || T2.b(j10, o10) != T2.b(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 16:
                            if (!o(o10, obj, i10) || T2.d(j10, o10) != T2.d(j10, obj)) {
                                return false;
                            }
                            continue;
                            break;
                        case 17:
                            if (!o(o10, obj, i10) || !D2.B(T2.l(j10, o10), T2.l(j10, obj))) {
                                return false;
                            }
                            continue;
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
                            zB = D2.B(T2.l(j10, o10), T2.l(j10, obj));
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            zB = D2.B(T2.l(j10, o10), T2.l(j10, obj));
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
                            if (T2.b(j11, o10) != T2.b(j11, obj) || !D2.B(T2.l(j10, o10), T2.l(j10, obj))) {
                                return false;
                            }
                            continue;
                            break;
                        default:
                            continue;
                    }
                    if (!zB) {
                        return false;
                    }
                }
                i10 += 3;
            } else {
                int i12 = this.f18383j;
                while (true) {
                    int[] iArr2 = this.f18381h;
                    if (i12 >= iArr2.length) {
                        if (!o10.zzc.equals(((O1) obj).zzc)) {
                            return false;
                        }
                        if (this.f18379f) {
                            return ((L1) o10).zzb.equals(((L1) obj).zzb);
                        }
                        return true;
                    }
                    int i13 = iArr2[i12];
                    long j12 = iArr[i13 + 2] & 1048575;
                    if (!(T2.b(j12, o10) == T2.b(j12, obj))) {
                        return false;
                    }
                    if (!s(o10, 0, i13)) {
                        long j13 = j(i13) & 1048575;
                        if (!D2.B(T2.l(j13, o10), T2.l(j13, obj))) {
                            return false;
                        }
                    }
                    i12++;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0592 A[Catch: all -> 0x0028, TRY_ENTER, TryCatch #2 {all -> 0x0028, blocks: (B:3:0x0016, B:5:0x001f, B:7:0x0023, B:18:0x0040, B:24:0x0050, B:25:0x0054, B:29:0x0065, B:30:0x0068, B:21:0x0046, B:31:0x0069, B:35:0x007c, B:36:0x0081, B:139:0x0592, B:140:0x0597, B:42:0x0098, B:43:0x00ac, B:44:0x00c1, B:45:0x00d6, B:46:0x00ec, B:47:0x0102, B:49:0x010f, B:52:0x0116, B:53:0x011c, B:54:0x012b, B:55:0x0141, B:56:0x0150, B:57:0x0166, B:58:0x016e, B:59:0x0184, B:60:0x019b, B:61:0x01b2, B:62:0x01c8, B:63:0x01de, B:64:0x01f4, B:65:0x020b, B:66:0x0222, B:68:0x0233, B:72:0x0254, B:69:0x023f, B:71:0x0245, B:73:0x0261, B:74:0x0271, B:75:0x027d, B:76:0x0289, B:77:0x0295, B:78:0x02a1, B:79:0x02b5, B:80:0x02c1, B:81:0x02cd, B:82:0x02d9, B:83:0x02e5, B:84:0x02f1, B:85:0x02fd, B:86:0x0309, B:87:0x0315, B:88:0x0321, B:89:0x032d, B:90:0x0339, B:91:0x0345, B:92:0x0351, B:93:0x0365, B:94:0x0371, B:95:0x037d, B:96:0x038d, B:101:0x0397, B:102:0x03a4, B:103:0x03b0, B:104:0x03bc, B:105:0x03c8, B:106:0x03d4, B:107:0x03e0, B:108:0x03ec, B:109:0x03f8, B:110:0x0404, B:111:0x0410, B:112:0x0425, B:114:0x0431, B:115:0x0439, B:116:0x044e, B:117:0x0463, B:118:0x0478, B:120:0x0488, B:123:0x048f, B:124:0x0495, B:125:0x04a0, B:126:0x04b5, B:127:0x04c6, B:128:0x04de, B:129:0x04e8, B:130:0x04fd, B:131:0x0512, B:132:0x0527, B:133:0x053c, B:134:0x0551, B:135:0x0566, B:136:0x057b), top: B:157:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x05a2 A[LOOP:2: B:142:0x05a0->B:143:0x05a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:165:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.C2
    public final void i(Object obj, C1822q1 c1822q1, A1 a10) {
        int[] iArr = this.f18381h;
        int i10 = this.f18383j;
        int i11 = this.f18382i;
        a10.getClass();
        l(obj);
        Throwable th = null;
        Object objJ = null;
        while (true) {
            try {
                int iY = c1822q1.y();
                int iU = (iY < this.f18376c || iY > this.f18377d) ? -1 : u(iY, 0);
                L2 l9 = this.f18384k;
                if (iU >= 0) {
                    int iJ = j(iU);
                    int i12 = (iJ >>> 20) & C2606t1.f25309c;
                    AbstractC1805p1 abstractC1805p1 = c1822q1.f18263a;
                    switch (i12) {
                        case 0:
                            c1822q1.q(1);
                            T2.k(obj, iJ & 1048575, abstractC1805p1.n());
                            r(iU, obj);
                            th = null;
                            break;
                        case 1:
                            c1822q1.q(5);
                            T2.i(obj, iJ & 1048575, abstractC1805p1.o());
                            r(iU, obj);
                            th = null;
                            break;
                        case 2:
                            c1822q1.q(0);
                            T2.e(obj, iJ & 1048575, abstractC1805p1.q());
                            r(iU, obj);
                            th = null;
                            break;
                        case 3:
                            c1822q1.q(0);
                            T2.e(obj, iJ & 1048575, abstractC1805p1.p());
                            r(iU, obj);
                            th = null;
                            break;
                        case 4:
                            c1822q1.q(0);
                            T2.c(abstractC1805p1.r(), iJ & 1048575, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 5:
                            c1822q1.q(1);
                            T2.e(obj, iJ & 1048575, abstractC1805p1.s());
                            r(iU, obj);
                            th = null;
                            break;
                        case 6:
                            c1822q1.q(5);
                            T2.c(abstractC1805p1.t(), iJ & 1048575, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 7:
                            c1822q1.q(0);
                            T2.g(obj, iJ & 1048575, abstractC1805p1.u());
                            r(iU, obj);
                            th = null;
                            break;
                        case 8:
                            K(iJ, c1822q1, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 9:
                            InterfaceC1806p2 interfaceC1806p2 = (InterfaceC1806p2) F(iU, obj);
                            C2 c2C = C(iU);
                            c1822q1.q(2);
                            c1822q1.r(interfaceC1806p2, c2C, a10);
                            G(iU, obj, interfaceC1806p2);
                            th = null;
                            break;
                        case 10:
                            T2.m(iJ & 1048575, obj, c1822q1.z());
                            r(iU, obj);
                            th = null;
                            break;
                        case 11:
                            c1822q1.q(0);
                            T2.c(abstractC1805p1.z(), iJ & 1048575, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 12:
                            c1822q1.q(0);
                            int iA = abstractC1805p1.A();
                            S1 s1E = E(iU);
                            if (s1E == null || s1E.a(iA)) {
                                T2.c(iA, iJ & 1048575, obj);
                                r(iU, obj);
                            } else {
                                objJ = D2.c(obj, iY, iA, objJ);
                            }
                            th = null;
                            break;
                        case 13:
                            c1822q1.q(5);
                            T2.c(abstractC1805p1.B(), iJ & 1048575, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 14:
                            c1822q1.q(1);
                            T2.e(obj, iJ & 1048575, abstractC1805p1.C());
                            r(iU, obj);
                            th = null;
                            break;
                        case 15:
                            c1822q1.q(0);
                            T2.c(abstractC1805p1.D(), iJ & 1048575, obj);
                            r(iU, obj);
                            th = null;
                            break;
                        case 16:
                            int i13 = iJ & 1048575;
                            c1822q1.q(0);
                            try {
                                T2.e(obj, i13, abstractC1805p1.E());
                                r(iU, obj);
                            } catch (C1586c2 unused) {
                                if (objJ == null) {
                                    objJ = N2.i(obj);
                                }
                                if (!l9.h(0, c1822q1, objJ)) {
                                    while (i11 < i10) {
                                        objJ = J(iArr[i11], obj, objJ, obj);
                                        i11++;
                                    }
                                    if (objJ != null) {
                                        ((O1) obj).zzc = (M2) objJ;
                                    }
                                }
                            }
                            th = null;
                            break;
                        case 17:
                            InterfaceC1806p2 interfaceC1806p3 = (InterfaceC1806p2) F(iU, obj);
                            C2 c2C2 = C(iU);
                            c1822q1.q(3);
                            c1822q1.s(interfaceC1806p3, c2C2, a10);
                            G(iU, obj, interfaceC1806p3);
                            th = null;
                            break;
                        case 18:
                            c1822q1.A(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                            c1822q1.B(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 20:
                            c1822q1.a(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 21:
                            c1822q1.C(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            c1822q1.b(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            c1822q1.c(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 24:
                            c1822q1.d(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 25:
                            c1822q1.e(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 26:
                            if ((536870912 & iJ) != 0) {
                                c1822q1.f(C1637f2.a(iJ & 1048575, obj), true);
                            } else {
                                c1822q1.f(C1637f2.a(iJ & 1048575, obj), false);
                            }
                            th = null;
                            break;
                        case 27:
                            c1822q1.g(C1637f2.a(iJ & 1048575, obj), C(iU), a10);
                            th = null;
                            break;
                        case 28:
                            c1822q1.i(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 29:
                            c1822q1.j(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 30:
                            Y1 y1A = C1637f2.a(iJ & 1048575, obj);
                            c1822q1.k(y1A);
                            objJ = D2.b(obj, iY, y1A, E(iU), objJ);
                            th = null;
                            break;
                        case 31:
                            c1822q1.l(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 32:
                            c1822q1.m(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case Build.API_LEVELS.API_33 /* 33 */:
                            c1822q1.n(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            c1822q1.o(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 35:
                            c1822q1.A(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case Build.API_LEVELS.API_36 /* 36 */:
                            c1822q1.B(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 37:
                            c1822q1.a(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 38:
                            c1822q1.C(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 39:
                            c1822q1.b(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            c1822q1.c(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            c1822q1.d(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 42:
                            c1822q1.e(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 43:
                            c1822q1.j(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 44:
                            Y1 y1A2 = C1637f2.a(iJ & 1048575, obj);
                            c1822q1.k(y1A2);
                            objJ = D2.b(obj, iY, y1A2, E(iU), objJ);
                            th = null;
                            break;
                        case 45:
                            c1822q1.l(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 46:
                            c1822q1.m(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 47:
                            c1822q1.n(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 48:
                            c1822q1.o(C1637f2.a(iJ & 1048575, obj));
                            th = null;
                            break;
                        case 49:
                            c1822q1.h(C1637f2.a(iJ & 1048575, obj), C(iU), a10);
                            th = null;
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            Object objD = D(iU);
                            long j10 = j(iU) & 1048575;
                            Object objL = T2.l(j10, obj);
                            if (objL == null) {
                                objL = C1721k2.a().c();
                                T2.m(j10, obj, objL);
                            } else if (C1738l2.a(objL)) {
                                Object objC = C1721k2.a().c();
                                C1738l2.b(objC, objL);
                                T2.m(j10, obj, objC);
                                objL = objC;
                            }
                            c1822q1.p((C1721k2) objL, ((C1704j2) objD).e(), a10);
                            th = null;
                            break;
                        case 51:
                            c1822q1.q(1);
                            T2.m(iJ & 1048575, obj, Double.valueOf(abstractC1805p1.n()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 52:
                            c1822q1.q(5);
                            T2.m(iJ & 1048575, obj, Float.valueOf(abstractC1805p1.o()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 53:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Long.valueOf(abstractC1805p1.q()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 54:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Long.valueOf(abstractC1805p1.p()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 55:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Integer.valueOf(abstractC1805p1.r()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 56:
                            c1822q1.q(1);
                            T2.m(iJ & 1048575, obj, Long.valueOf(abstractC1805p1.s()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 57:
                            c1822q1.q(5);
                            T2.m(iJ & 1048575, obj, Integer.valueOf(abstractC1805p1.t()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 58:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Boolean.valueOf(abstractC1805p1.u()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 59:
                            K(iJ, c1822q1, obj);
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case AbstractActivityC2525f2.f24701q /* 60 */:
                            InterfaceC1806p2 interfaceC1806p4 = (InterfaceC1806p2) H(obj, iY, iU);
                            C2 c2C3 = C(iU);
                            c1822q1.q(2);
                            c1822q1.r(interfaceC1806p4, c2C3, a10);
                            I(obj, iY, iU, interfaceC1806p4);
                            th = null;
                            break;
                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                            T2.m(iJ & 1048575, obj, c1822q1.z());
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 62:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Integer.valueOf(abstractC1805p1.z()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 63:
                            c1822q1.q(0);
                            int iA2 = abstractC1805p1.A();
                            S1 s1E2 = E(iU);
                            if (s1E2 == null || s1E2.a(iA2)) {
                                T2.m(iJ & 1048575, obj, Integer.valueOf(iA2));
                                t(obj, iY, iU);
                            } else {
                                objJ = D2.c(obj, iY, iA2, objJ);
                            }
                            th = null;
                            break;
                        case 64:
                            c1822q1.q(5);
                            T2.m(iJ & 1048575, obj, Integer.valueOf(abstractC1805p1.B()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 65:
                            c1822q1.q(1);
                            T2.m(iJ & 1048575, obj, Long.valueOf(abstractC1805p1.C()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 66:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Integer.valueOf(abstractC1805p1.D()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 67:
                            c1822q1.q(0);
                            T2.m(iJ & 1048575, obj, Long.valueOf(abstractC1805p1.E()));
                            t(obj, iY, iU);
                            th = null;
                            break;
                        case 68:
                            InterfaceC1806p2 interfaceC1806p5 = (InterfaceC1806p2) H(obj, iY, iU);
                            C2 c2C4 = C(iU);
                            c1822q1.q(3);
                            c1822q1.s(interfaceC1806p5, c2C4, a10);
                            I(obj, iY, iU, interfaceC1806p5);
                            th = null;
                            break;
                        default:
                            if (objJ == null) {
                                try {
                                    objJ = N2.i(obj);
                                } catch (C1586c2 unused2) {
                                    if (objJ == null) {
                                        objJ = N2.i(obj);
                                    }
                                    if (!l9.h(0, c1822q1, objJ)) {
                                        while (i11 < i10) {
                                            objJ = J(iArr[i11], obj, objJ, obj);
                                            i11++;
                                        }
                                        if (objJ != null) {
                                            ((O1) obj).zzc = (M2) objJ;
                                        }
                                    }
                                }
                            }
                            if (!l9.h(0, c1822q1, objJ)) {
                                while (i11 < i10) {
                                    objJ = J(iArr[i11], obj, objJ, obj);
                                    i11++;
                                }
                            }
                            th = null;
                            break;
                    }
                } else if (iY == Integer.MAX_VALUE) {
                    while (i11 < i10) {
                        objJ = J(iArr[i11], obj, objJ, obj);
                        i11++;
                    }
                } else {
                    if ((!this.f18379f ? th : a10.b(iY, this.f18378e)) != null) {
                        throw th;
                    }
                    if (objJ == null) {
                        objJ = N2.i(obj);
                    }
                    if (!l9.h(0, c1822q1, objJ)) {
                        while (i11 < i10) {
                            objJ = J(iArr[i11], obj, objJ, obj);
                            i11++;
                        }
                    }
                }
            } catch (Throwable th2) {
                while (i11 < i10) {
                    objJ = J(iArr[i11], obj, objJ, obj);
                    i11++;
                }
                if (objJ != null) {
                    ((O1) obj).zzc = (M2) objJ;
                }
                throw th2;
            }
        }
        if (objJ != null) {
            ((O1) obj).zzc = (M2) objJ;
        }
    }

    public final int j(int i10) {
        return this.f18374a[i10 + 1];
    }

    public final boolean o(O1 o10, Object obj, int i10) {
        return q(i10, o10) == q(i10, obj);
    }

    public final boolean p(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return q(i10, obj);
        }
        return (i12 & i13) != 0;
    }

    public final boolean q(int i10, Object obj) {
        int i11 = this.f18374a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 != 1048575) {
            return ((1 << (i11 >>> 20)) & T2.b(j10, obj)) != 0;
        }
        int iJ = j(i10);
        long j11 = iJ & 1048575;
        switch ((iJ >>> 20) & C2606t1.f25309c) {
            case 0:
                return Double.doubleToRawLongBits(T2.f17707c.e(j11, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(T2.f17707c.c(j11, obj)) != 0;
            case 2:
                return T2.d(j11, obj) != 0;
            case 3:
                return T2.d(j11, obj) != 0;
            case 4:
                return T2.b(j11, obj) != 0;
            case 5:
                return T2.d(j11, obj) != 0;
            case 6:
                return T2.b(j11, obj) != 0;
            case 7:
                return T2.f17707c.a(j11, obj);
            case 8:
                Object objL = T2.l(j11, obj);
                if (objL instanceof String) {
                    return !((String) objL).isEmpty();
                }
                if (objL instanceof AbstractC1754m1) {
                    return !AbstractC1754m1.f18152b.equals(objL);
                }
                throw new IllegalArgumentException();
            case 9:
                return T2.l(j11, obj) != null;
            case 10:
                return !AbstractC1754m1.f18152b.equals(T2.l(j11, obj));
            case 11:
                return T2.b(j11, obj) != 0;
            case 12:
                return T2.b(j11, obj) != 0;
            case 13:
                return T2.b(j11, obj) != 0;
            case 14:
                return T2.d(j11, obj) != 0;
            case 15:
                return T2.b(j11, obj) != 0;
            case 16:
                return T2.d(j11, obj) != 0;
            case 17:
                return T2.l(j11, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void r(int i10, Object obj) {
        int i11 = this.f18374a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        T2.c((1 << (i11 >>> 20)) | T2.b(j10, obj), j10, obj);
    }

    public final boolean s(Object obj, int i10, int i11) {
        return T2.b((long) (this.f18374a[i11 + 2] & 1048575), obj) == i10;
    }

    public final void t(Object obj, int i10, int i11) {
        T2.c(i10, this.f18374a[i11 + 2] & 1048575, obj);
    }

    public final int u(int i10, int i11) {
        int[] iArr = this.f18374a;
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

    /* JADX WARN: Code duplicated, block: B:477:0x0e71 A[PHI: r4 r10 r11 r13 r14 r20 r25 r40 r45
      0x0e71: PHI (r4v50 int) = 
      (r4v23 int)
      (r4v24 int)
      (r4v25 int)
      (r4v26 int)
      (r4v27 int)
      (r4v28 int)
      (r4v30 int)
      (r4v32 int)
      (r4v37 int)
      (r4v42 int)
      (r4v46 int)
      (r4v51 int)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r10v78 com.google.android.gms.internal.measurement.d1) = 
      (r10v46 com.google.android.gms.internal.measurement.d1)
      (r10v47 com.google.android.gms.internal.measurement.d1)
      (r10v48 com.google.android.gms.internal.measurement.d1)
      (r10v49 com.google.android.gms.internal.measurement.d1)
      (r10v50 com.google.android.gms.internal.measurement.d1)
      (r10v51 com.google.android.gms.internal.measurement.d1)
      (r10v53 com.google.android.gms.internal.measurement.d1)
      (r10v55 com.google.android.gms.internal.measurement.d1)
      (r10v61 com.google.android.gms.internal.measurement.d1)
      (r10v68 com.google.android.gms.internal.measurement.d1)
      (r10v73 com.google.android.gms.internal.measurement.d1)
      (r10v79 com.google.android.gms.internal.measurement.d1)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r11v41 int) = 
      (r11v17 int)
      (r11v18 int)
      (r11v19 int)
      (r11v20 int)
      (r11v21 int)
      (r11v22 int)
      (r11v24 int)
      (r11v26 int)
      (r11v28 int)
      (r11v33 int)
      (r11v37 int)
      (r11v42 int)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r13v69 sun.misc.Unsafe) = 
      (r13v40 sun.misc.Unsafe)
      (r13v41 sun.misc.Unsafe)
      (r13v42 sun.misc.Unsafe)
      (r13v43 sun.misc.Unsafe)
      (r13v44 sun.misc.Unsafe)
      (r13v45 sun.misc.Unsafe)
      (r13v47 sun.misc.Unsafe)
      (r13v49 sun.misc.Unsafe)
      (r13v51 sun.misc.Unsafe)
      (r13v56 sun.misc.Unsafe)
      (r13v65 sun.misc.Unsafe)
      (r13v70 sun.misc.Unsafe)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r14v70 com.google.android.gms.internal.measurement.t2<T>) = 
      (r14v36 com.google.android.gms.internal.measurement.t2<T>)
      (r14v37 com.google.android.gms.internal.measurement.t2<T>)
      (r14v38 com.google.android.gms.internal.measurement.t2<T>)
      (r14v39 com.google.android.gms.internal.measurement.t2<T>)
      (r14v40 com.google.android.gms.internal.measurement.t2<T>)
      (r14v41 com.google.android.gms.internal.measurement.t2<T>)
      (r14v43 com.google.android.gms.internal.measurement.t2<T>)
      (r14v45 com.google.android.gms.internal.measurement.t2<T>)
      (r14v50 com.google.android.gms.internal.measurement.t2<T>)
      (r14v61 com.google.android.gms.internal.measurement.t2<T>)
      (r14v65 com.google.android.gms.internal.measurement.t2<T>)
      (r14v71 com.google.android.gms.internal.measurement.t2<T>)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r20v28 int) = 
      (r20v4 int)
      (r20v5 int)
      (r20v6 int)
      (r20v7 int)
      (r20v8 int)
      (r20v9 int)
      (r20v11 int)
      (r20v13 int)
      (r20v15 int)
      (r20v20 int)
      (r20v24 int)
      (r20v29 int)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r25v20 int) = 
      (r25v2 int)
      (r25v3 int)
      (r25v4 int)
      (r25v5 int)
      (r25v6 int)
      (r25v7 int)
      (r25v9 int)
      (r25v11 int)
      (r25v14 int)
      (r25v16 int)
      (r25v18 int)
      (r25v21 int)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r40v27 int) = 
      (r40v4 int)
      (r40v5 int)
      (r40v6 int)
      (r40v7 int)
      (r40v8 int)
      (r40v9 int)
      (r40v11 int)
      (r40v15 int)
      (r40v17 int)
      (r40v20 int)
      (r40v24 int)
      (r40v28 int)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]
      0x0e71: PHI (r45v27 java.lang.String) = 
      (r45v5 java.lang.String)
      (r45v6 java.lang.String)
      (r45v7 java.lang.String)
      (r45v8 java.lang.String)
      (r45v9 java.lang.String)
      (r45v10 java.lang.String)
      (r45v12 java.lang.String)
      (r45v14 java.lang.String)
      (r45v17 java.lang.String)
      (r45v20 java.lang.String)
      (r45v24 java.lang.String)
      (r45v28 java.lang.String)
     binds: [B:475:0x0e59, B:472:0x0e2f, B:469:0x0e09, B:466:0x0de5, B:463:0x0dc1, B:460:0x0d9c, B:452:0x0d6d, B:436:0x0d0d, B:431:0x0cc0, B:412:0x0c19, B:406:0x0bcb, B:401:0x0b78] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:493:0x0ec9  */
    /* JADX WARN: Code duplicated, block: B:542:0x09ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x0e74 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x09fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x0e85 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final int x(Object obj, byte[] bArr, int i10, int i11, int i12, C1602d1 c1602d1) {
        String str;
        Unsafe unsafe;
        Throwable th;
        C1873t2<T> c1873t2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iU;
        int iU2;
        int i18;
        int i19;
        int i20;
        int i21;
        C1602d1 c1602d2;
        int i22;
        int iO;
        int i23;
        int i24;
        int i25;
        C1602d1 c1602d3;
        int i26;
        int iA;
        int iD;
        int i27;
        C1602d1 c1602d4;
        Unsafe unsafe2;
        int i28;
        int i29;
        int i30;
        int iD2;
        C1873t2<T> c1873t3;
        String str2;
        int i31;
        int i32;
        int i33;
        int i34;
        C1602d1 c1602d5;
        int i35;
        int i36;
        String str3;
        Object obj2;
        int i37;
        Unsafe unsafe3;
        int i38;
        int i39;
        Unsafe unsafe4;
        int i40;
        int i41;
        int iM;
        int iC;
        boolean z10;
        int iL;
        int i42;
        Object obj3;
        int i43;
        int i44;
        Unsafe unsafe5;
        int i45;
        Throwable th2;
        boolean z11;
        int iC2;
        Unsafe unsafe6;
        C1873t2<T> c1873t4 = this;
        i11 = i11;
        i12 = i12;
        C1602d1 c1602d6 = c1602d1;
        int i46 = 3;
        l(obj);
        Unsafe unsafe7 = f18373m;
        int iK = i10;
        int i47 = -1;
        int i48 = 0;
        int i49 = 1048575;
        int i50 = 0;
        int i51 = 0;
        while (true) {
            if (iK < i11) {
                int iB = iK + 1;
                int i52 = bArr[iK];
                if (i52 < 0) {
                    iB = C1619e1.b(i52, iB, c1602d6, bArr);
                    i52 = c1602d6.f17950a;
                }
                int i53 = (i52 == true ? 1 : 0) >>> 3;
                int i54 = c1873t4.f18377d;
                int i55 = c1873t4.f18376c;
                if (i53 > i47) {
                    iU2 = (i53 < i55 || i53 > i54) ? -1 : c1873t4.u(i53, i48 / i46);
                    i18 = -1;
                    i17 = 0;
                } else {
                    if (i53 < i55 || i53 > i54) {
                        i17 = 0;
                        iU = -1;
                    } else {
                        i17 = 0;
                        iU = c1873t4.u(i53, 0);
                    }
                    iU2 = iU;
                    i18 = -1;
                }
                if (iU2 == i18) {
                    i19 = i46;
                    str = "Failed to parse the message.";
                    i20 = i17;
                    unsafe = unsafe7;
                    th = null;
                    c1873t2 = c1873t4;
                    i21 = i53;
                    c1602d2 = c1602d6;
                    i22 = iB;
                    i12 = i12;
                } else {
                    int i56 = (i52 == true ? 1 : 0) & 7;
                    int[] iArr = c1873t4.f18374a;
                    int i57 = iArr[iU2 + 1];
                    int i58 = (i57 >>> 20) & C2606t1.f25309c;
                    long j10 = i57 & 1048575;
                    int i59 = i52 == true ? 1 : 0;
                    String str4 = "Failed to parse the message.";
                    if (i58 <= 17) {
                        int i60 = iArr[iU2 + 2];
                        int i61 = 1 << (i60 >>> 20);
                        int i62 = i60 & 1048575;
                        int i63 = i49;
                        if (i62 != i63) {
                            if (i63 != 1048575) {
                                unsafe7.putInt(obj, i63, i50);
                            }
                            i50 = i62 == 1048575 ? 0 : unsafe7.getInt(obj, i62);
                            i49 = i62;
                        } else {
                            i49 = i63;
                        }
                        switch (i58) {
                            case 0:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 1) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    T2.k(obj, j10, Double.longBitsToDouble(C1619e1.f(iB, bArr)));
                                    i46 = 3;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iB + 8;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 1:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 5) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    iA = iB + 4;
                                    i50 |= i61;
                                    T2.i(obj, j10, Float.intBitsToFloat(C1619e1.e(iB, bArr)));
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 2:
                            case 3:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 0) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iD = C1619e1.d(bArr, iB, c1602d3);
                                    unsafe.putLong(obj, j10, c1602d3.f17951b);
                                    i46 = i25;
                                    iK = iD;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 4:
                            case 11:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 0) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iA = C1619e1.a(bArr, iB, c1602d3);
                                    unsafe.putInt(obj, j10, c1602d3.f17950a);
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 5:
                            case 14:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 1) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    iD = iB + 8;
                                    i50 |= i61;
                                    unsafe.putLong(obj, j10, C1619e1.f(iB, bArr));
                                    i46 = i25;
                                    iK = iD;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 6:
                            case 13:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 5) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    iA = iB + 4;
                                    i50 |= i61;
                                    unsafe.putInt(obj, j10, C1619e1.e(iB, bArr));
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 7:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 0) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iA = C1619e1.d(bArr, iB, c1602d3);
                                    T2.g(obj, j10, c1602d3.f17951b != 0);
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 8:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 2) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    if ((i57 & 536870912) != 0) {
                                        iA = C1619e1.g(bArr, iB, c1602d3);
                                    } else {
                                        iA = C1619e1.c(iB, bArr.length, c1602d3, bArr);
                                        int i64 = c1602d3.f17950a;
                                        if (i64 == 0) {
                                            c1602d3.f17952c = "";
                                        } else {
                                            c1602d3.f17952c = new String(bArr, iA, i64, StandardCharsets.UTF_8);
                                            iA += i64;
                                        }
                                    }
                                    unsafe.putObject(obj, j10, c1602d3.f17952c);
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 9:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 2) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    Object objF = c1873t4.F(i23, obj);
                                    i11 = i11;
                                    iA = C1619e1.j(objF, c1873t4.C(i23), bArr, iB, i11, c1602d1);
                                    c1873t4.G(i23, obj, objF);
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 10:
                                i24 = i53;
                                unsafe = unsafe7;
                                i26 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 2) {
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iA = C1619e1.h(bArr, iB, c1602d3);
                                    unsafe.putObject(obj, j10, c1602d3.f17952c);
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 12:
                                i24 = i53;
                                unsafe = unsafe7;
                                i27 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 0) {
                                    i26 = i27;
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    iA = C1619e1.a(bArr, iB, c1602d3);
                                    int i65 = c1602d3.f17950a;
                                    S1 s1E = c1873t4.E(i23);
                                    if ((i57 & Integer.MIN_VALUE) == 0 || s1E == null || s1E.a(i65)) {
                                        i26 = i27 == true ? 1 : 0;
                                        i50 |= i61;
                                        unsafe.putInt(obj, j10, i65);
                                    } else {
                                        M2 m2W = w(obj);
                                        Long lValueOf = Long.valueOf(i65);
                                        i26 = i27 == true ? 1 : 0;
                                        m2W.f(i26 == true ? 1 : 0, lValueOf);
                                    }
                                    i11 = i11;
                                    i46 = i25;
                                    c1602d6 = c1602d3;
                                    i47 = i24;
                                    iK = iA;
                                    i51 = i26;
                                    i48 = i23;
                                    unsafe7 = unsafe;
                                }
                                break;
                            case 15:
                                i24 = i53;
                                unsafe = unsafe7;
                                i27 = i59 == true ? 1 : 0;
                                i25 = 3;
                                i23 = iU2;
                                c1602d3 = c1602d6;
                                if (i56 != 0) {
                                    i26 = i27;
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iO = C1619e1.a(bArr, iB, c1602d3);
                                    int i66 = c1602d3.f17950a;
                                    unsafe.putInt(obj, j10, (-(i66 & 1)) ^ (i66 >>> 1));
                                    i12 = i12;
                                    i46 = 3;
                                    c1602d6 = c1602d3;
                                    i48 = i23;
                                    i47 = i24;
                                    i51 = i27 == true ? 1 : 0;
                                }
                                iK = iO;
                                unsafe7 = unsafe;
                                break;
                            case 16:
                                Unsafe unsafe8 = unsafe7;
                                i23 = iU2;
                                if (i56 != 0) {
                                    i24 = i53;
                                    c1602d3 = c1602d6;
                                    unsafe = unsafe8;
                                    i25 = 3;
                                    i26 = i59 == true ? 1 : 0;
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    iK = C1619e1.d(bArr, iB, c1602d6);
                                    long j11 = c1602d6.f17951b;
                                    unsafe = unsafe8;
                                    unsafe8.putLong(obj, j10, (j11 >>> 1) ^ (-(j11 & 1)));
                                    i11 = i11;
                                    i46 = 3;
                                    c1602d6 = c1602d6;
                                    i48 = i23;
                                    i47 = i53;
                                    i51 = i59 == true ? 1 : 0;
                                    unsafe7 = unsafe;
                                }
                                break;
                            default:
                                i46 = 3;
                                if (i56 != 3) {
                                    Unsafe unsafe9 = unsafe7;
                                    i23 = iU2;
                                    i24 = i53;
                                    i25 = 3;
                                    c1602d3 = c1602d6;
                                    unsafe = unsafe9;
                                    i26 = i59 == true ? 1 : 0;
                                    i22 = iB;
                                    i19 = i25;
                                    i52 = i26;
                                    c1602d2 = c1602d3;
                                    i20 = i23;
                                    i21 = i24;
                                    str = str4;
                                    th = null;
                                    c1873t2 = c1873t4;
                                    i12 = i12;
                                } else {
                                    i50 |= i61;
                                    Object objF2 = c1873t4.F(iU2, obj);
                                    int i67 = iB;
                                    int i68 = iU2;
                                    iK = C1619e1.k(objF2, c1873t4.C(iU2), bArr, i67, i11, (i53 << 3) | 4, c1602d1);
                                    c1873t4.G(i68, obj, objF2);
                                    i11 = i11;
                                    i47 = i53;
                                    i48 = i68;
                                    unsafe7 = unsafe7;
                                    i51 = i59 == true ? 1 : 0;
                                    i12 = i12;
                                }
                                break;
                        }
                    } else {
                        Unsafe unsafe10 = unsafe7;
                        int i69 = iU2;
                        C1602d1 c1602d7 = c1602d6;
                        int i70 = i50;
                        int i71 = i49;
                        if (i58 != 27) {
                            int i72 = i53;
                            c1602d4 = c1602d7;
                            i20 = i69;
                            Unsafe unsafe11 = unsafe10;
                            if (i58 <= 49) {
                                long j12 = i57;
                                Y1 y1I = (Y1) unsafe11.getObject(obj, j10);
                                if (!y1I.zza()) {
                                    y1I = androidx.camera.camera2.pipe.internal.j.i(y1I);
                                    unsafe11.putObject(obj, j10, y1I);
                                }
                                Y1 y10 = y1I;
                                switch (i58) {
                                    case 18:
                                    case 35:
                                        iB = iB;
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i72 = i72;
                                        th = null;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 1) {
                                                iM = iB + 8;
                                                C1957y1 c1957y1 = (C1957y1) y10;
                                                c1957y1.c(Double.longBitsToDouble(C1619e1.f(iB, bArr)));
                                                while (iM < i40) {
                                                    int iA2 = C1619e1.a(bArr, iM, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        c1957y1.c(Double.longBitsToDouble(C1619e1.f(iA2, bArr)));
                                                        iM = iA2 + 8;
                                                    } else {
                                                        iK = iM;
                                                    }
                                                }
                                                iK = iM;
                                            } else {
                                                iK = iB;
                                            }
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            C1957y1 c1957y2 = (C1957y1) y10;
                                            iC = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i73 = c1602d4.f17950a;
                                            int i74 = iC + i73;
                                            c1957y2.d((i73 / 8) + c1957y2.size());
                                            while (iC < i74) {
                                                c1957y2.c(Double.longBitsToDouble(C1619e1.f(iC, bArr)));
                                                iC += 8;
                                            }
                                            if (iC != i74) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iK = iC;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        }
                                        break;
                                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                                    case Build.API_LEVELS.API_36 /* 36 */:
                                        iB = iB;
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i72 = i72;
                                        th = null;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 5) {
                                                iC = iB + 4;
                                                G1 g10 = (G1) y10;
                                                g10.c(Float.intBitsToFloat(C1619e1.e(iB, bArr)));
                                                while (iC < i40) {
                                                    int iA3 = C1619e1.a(bArr, iC, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        g10.c(Float.intBitsToFloat(C1619e1.e(iA3, bArr)));
                                                        iC = iA3 + 4;
                                                    }
                                                }
                                            }
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            G1 g11 = (G1) y10;
                                            iC = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i75 = c1602d4.f17950a;
                                            int i76 = iC + i75;
                                            g11.d((i75 / 4) + g11.size());
                                            while (iC < i76) {
                                                g11.c(Float.intBitsToFloat(C1619e1.e(iC, bArr)));
                                                iC += 4;
                                            }
                                            if (iC != i76) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iK = iC;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        iB = iB;
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i72 = i72;
                                        th = null;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 0) {
                                                C1671h2 c1671h2 = (C1671h2) y10;
                                                iC = C1619e1.d(bArr, iB, c1602d4);
                                                c1671h2.e(c1602d4.f17951b);
                                                while (iC < i40) {
                                                    int iA4 = C1619e1.a(bArr, iC, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        iC = C1619e1.d(bArr, iA4, c1602d4);
                                                        c1671h2.e(c1602d4.f17951b);
                                                    }
                                                }
                                            }
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            C1671h2 c1671h3 = (C1671h2) y10;
                                            iC = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i77 = c1602d4.f17950a + iC;
                                            while (iC < i77) {
                                                iC = C1619e1.d(bArr, iC, c1602d4);
                                                c1671h3.e(c1602d4.f17951b);
                                            }
                                            if (iC != i77) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iK = iC;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_22 /* 22 */:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        z10 = true;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 == 2) {
                                            iM = C1619e1.m(bArr, iB, y10, c1602d4);
                                            iB = iB;
                                            i72 = i72;
                                            th = null;
                                            iK = iM;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else if (i56 != 0) {
                                            iB = iB;
                                            th = null;
                                            i72 = i72;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            th = null;
                                            iL = C1619e1.l(i41 == true ? 1 : 0, bArr, iB, i11, y10, c1602d1);
                                            i72 = i72;
                                            iK = iL;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        }
                                        break;
                                    case Build.API_LEVELS.API_23 /* 23 */:
                                    case 32:
                                    case RequestError.NETWORK_FAILURE /* 40 */:
                                    case 46:
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i42 = i72;
                                        z10 = true;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 1) {
                                                iL = iB + 8;
                                                C1671h2 c1671h4 = (C1671h2) y10;
                                                c1671h4.e(C1619e1.f(iB, bArr));
                                                while (iL < i40) {
                                                    int iA5 = C1619e1.a(bArr, iL, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        c1671h4.e(C1619e1.f(iA5, bArr));
                                                        iL = iA5 + 8;
                                                    }
                                                }
                                            }
                                            iB = iB;
                                            i72 = i42;
                                            th = null;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            C1671h2 c1671h5 = (C1671h2) y10;
                                            iL = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i78 = c1602d4.f17950a;
                                            int i79 = iL + i78;
                                            c1671h5.f((i78 / 8) + c1671h5.size());
                                            while (iL < i79) {
                                                c1671h5.e(C1619e1.f(iL, bArr));
                                                iL += 8;
                                            }
                                            if (iL != i79) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i72 = i42;
                                        th = null;
                                        iK = iL;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                    case 45:
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i42 = i72;
                                        z10 = true;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 5) {
                                                iL = iB + 4;
                                                P1 p10 = (P1) y10;
                                                p10.e(C1619e1.e(iB, bArr));
                                                while (iL < i40) {
                                                    int iA6 = C1619e1.a(bArr, iL, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        p10.e(C1619e1.e(iA6, bArr));
                                                        iL = iA6 + 4;
                                                    }
                                                }
                                            }
                                            iB = iB;
                                            i72 = i42;
                                            th = null;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            P1 p11 = (P1) y10;
                                            iL = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i80 = c1602d4.f17950a;
                                            int i81 = iL + i80;
                                            p11.f((i80 / 4) + p11.size());
                                            while (iL < i81) {
                                                p11.e(C1619e1.e(iL, bArr));
                                                iL += 4;
                                            }
                                            if (iL != i81) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i72 = i42;
                                        th = null;
                                        iK = iL;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i42 = i72;
                                        z10 = true;
                                        i40 = i11;
                                        i41 = i59 == true ? 1 : 0;
                                        if (i56 != 2) {
                                            if (i56 == 0) {
                                                C1636f1 c1636f1 = (C1636f1) y10;
                                                iL = C1619e1.d(bArr, iB, c1602d4);
                                                c1636f1.c(c1602d4.f17951b != 0);
                                                while (iL < i40) {
                                                    int iA7 = C1619e1.a(bArr, iL, c1602d4);
                                                    if (i41 == c1602d4.f17950a) {
                                                        iL = C1619e1.d(bArr, iA7, c1602d4);
                                                        c1636f1.c(c1602d4.f17951b != 0);
                                                    }
                                                }
                                            }
                                            iB = iB;
                                            i72 = i42;
                                            th = null;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            C1636f1 c1636f2 = (C1636f1) y10;
                                            iL = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i82 = c1602d4.f17950a + iL;
                                            while (iL < i82) {
                                                iL = C1619e1.d(bArr, iL, c1602d4);
                                                c1636f2.c(c1602d4.f17951b != 0);
                                            }
                                            if (iL != i82) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i72 = i42;
                                        th = null;
                                        iK = iL;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case 26:
                                        i41 = i59 == true ? 1 : 0;
                                        i20 = i20;
                                        unsafe4 = unsafe11;
                                        str4 = str4;
                                        i40 = i11;
                                        if (i56 != 2) {
                                            c1602d4 = c1602d1;
                                            i41 = i41 == true ? 1 : 0;
                                            iB = iB;
                                            i72 = i72;
                                            th = null;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else if ((j12 & 536870912) != 0) {
                                            c1602d4 = c1602d1;
                                            i41 = i41 == true ? 1 : 0;
                                            int iC3 = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i83 = c1602d4.f17950a;
                                            if (i83 == 0) {
                                                y10.add("");
                                            } else {
                                                int i84 = iC3 + i83;
                                                if (!V2.a(iC3, i84, bArr)) {
                                                    throw new C1603d2("Protocol message had invalid UTF-8.");
                                                }
                                                y10.add(new String(bArr, iC3, i83, StandardCharsets.UTF_8));
                                                iC3 = i84;
                                            }
                                            while (iC3 < i40) {
                                                int iA8 = C1619e1.a(bArr, iC3, c1602d4);
                                                if (i41 != c1602d4.f17950a) {
                                                    iK = iC3;
                                                    iB = iB;
                                                    i72 = i72;
                                                    th = null;
                                                    if (iK != iB) {
                                                        i40 = i40;
                                                        c1873t2 = c1873t4;
                                                        i21 = i72;
                                                        i22 = iK;
                                                        i52 = i41;
                                                        c1602d2 = c1602d4;
                                                        str = str4;
                                                        unsafe = unsafe4;
                                                        i19 = 3;
                                                    } else {
                                                        i40 = i40;
                                                        i47 = i72;
                                                        i51 = i41;
                                                        c1602d6 = c1602d4;
                                                        i11 = i40;
                                                        i48 = i20;
                                                        unsafe7 = unsafe4;
                                                    }
                                                    break;
                                                } else {
                                                    iC3 = C1619e1.c(iA8, bArr.length, c1602d4, bArr);
                                                    int i85 = c1602d4.f17950a;
                                                    if (i85 == 0) {
                                                        y10.add("");
                                                    } else {
                                                        int i86 = iC3 + i85;
                                                        if (!V2.a(iC3, i86, bArr)) {
                                                            throw new C1603d2("Protocol message had invalid UTF-8.");
                                                        }
                                                        y10.add(new String(bArr, iC3, i85, StandardCharsets.UTF_8));
                                                        iC3 = i86;
                                                    }
                                                }
                                            }
                                            iK = iC3;
                                            iB = iB;
                                            i72 = i72;
                                            th = null;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            c1602d4 = c1602d1;
                                            iK = C1619e1.c(iB, bArr.length, c1602d4, bArr);
                                            int i87 = c1602d4.f17950a;
                                            if (i87 == 0) {
                                                Object obj4 = "";
                                                y10.add(obj4);
                                                obj3 = obj4;
                                            } else {
                                                obj3 = "";
                                                y10.add(new String(bArr, iK, i87, StandardCharsets.UTF_8));
                                                iK += i87;
                                            }
                                            while (true) {
                                                if (iK < i40) {
                                                    int iA9 = C1619e1.a(bArr, iK, c1602d4);
                                                    i41 = i41;
                                                    if (i41 == c1602d4.f17950a) {
                                                        iK = C1619e1.c(iA9, bArr.length, c1602d4, bArr);
                                                        int i88 = c1602d4.f17950a;
                                                        if (i88 == 0) {
                                                            y10.add(obj3);
                                                        } else {
                                                            y10.add(new String(bArr, iK, i88, StandardCharsets.UTF_8));
                                                            iK += i88;
                                                        }
                                                    }
                                                } else {
                                                    i41 = i41;
                                                }
                                            }
                                            iB = iB;
                                            i72 = i72;
                                            th = null;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        }
                                        break;
                                    case 27:
                                        i43 = iB;
                                        i40 = i11;
                                        if (i56 == 2) {
                                            str4 = str4;
                                            iB = i43;
                                            i20 = i20;
                                            unsafe4 = unsafe11;
                                            iK = C1619e1.n(c1873t4.C(i20), i59 == true ? 1 : 0, bArr, iB, i11, y10, c1602d1);
                                            c1602d4 = c1602d1;
                                            i72 = i72;
                                            th = null;
                                            i41 = i59 == true ? 1 : 0;
                                        } else {
                                            i20 = i20;
                                            unsafe4 = unsafe11;
                                            str4 = str4;
                                            c1602d4 = c1602d1;
                                            i72 = i72;
                                            i41 = i59 == true ? 1 : 0;
                                            th = null;
                                            iB = i43;
                                            iK = iB;
                                        }
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case 28:
                                        i44 = i59 == true ? 1 : 0;
                                        i43 = iB;
                                        unsafe5 = unsafe11;
                                        i45 = i72;
                                        th2 = null;
                                        z11 = true;
                                        i40 = i11;
                                        if (i56 != 2) {
                                            i72 = i45;
                                            i20 = i20;
                                            unsafe4 = unsafe5;
                                            str4 = str4;
                                            th = null;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            iC2 = C1619e1.c(i43, bArr.length, c1602d4, bArr);
                                            int i89 = c1602d4.f17950a;
                                            if (i89 == 0) {
                                                y10.add(AbstractC1754m1.f18152b);
                                            } else {
                                                y10.add(AbstractC1754m1.i(iC2, i89, bArr));
                                                iC2 += i89;
                                            }
                                            while (iC2 < i40) {
                                                int iA10 = C1619e1.a(bArr, iC2, c1602d4);
                                                if (i44 != c1602d4.f17950a) {
                                                    i72 = i45;
                                                    i20 = i20;
                                                    unsafe4 = unsafe5;
                                                    str4 = str4;
                                                    i41 = i44;
                                                    iB = i43;
                                                    iK = iC2;
                                                    th = th2;
                                                    if (iK != iB) {
                                                        i40 = i40;
                                                        c1873t2 = c1873t4;
                                                        i21 = i72;
                                                        i22 = iK;
                                                        i52 = i41;
                                                        c1602d2 = c1602d4;
                                                        str = str4;
                                                        unsafe = unsafe4;
                                                        i19 = 3;
                                                    } else {
                                                        i40 = i40;
                                                        i47 = i72;
                                                        i51 = i41;
                                                        c1602d6 = c1602d4;
                                                        i11 = i40;
                                                        i48 = i20;
                                                        unsafe7 = unsafe4;
                                                    }
                                                    break;
                                                } else {
                                                    iC2 = C1619e1.c(iA10, bArr.length, c1602d4, bArr);
                                                    int i90 = c1602d4.f17950a;
                                                    if (i90 == 0) {
                                                        y10.add(AbstractC1754m1.f18152b);
                                                    } else {
                                                        y10.add(AbstractC1754m1.i(iC2, i90, bArr));
                                                        iC2 += i90;
                                                    }
                                                }
                                            }
                                            i72 = i45;
                                            i20 = i20;
                                            unsafe4 = unsafe5;
                                            str4 = str4;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iC2;
                                            th = th2;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i44 = i59 == true ? 1 : 0;
                                        i43 = iB;
                                        unsafe5 = unsafe11;
                                        z11 = true;
                                        i40 = i11;
                                        if (i56 == 2) {
                                            iC2 = C1619e1.m(bArr, i43, y10, c1602d4);
                                        } else if (i56 != 0) {
                                            unsafe4 = unsafe5;
                                            th = null;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            iC2 = C1619e1.l(i44 == true ? 1 : 0, bArr, i43, i11, y10, c1602d1);
                                        }
                                        i45 = i72;
                                        th2 = null;
                                        D2.b(obj, i45, y10, c1873t4.E(i20), null);
                                        i72 = i45;
                                        i20 = i20;
                                        unsafe4 = unsafe5;
                                        str4 = str4;
                                        i41 = i44;
                                        iB = i43;
                                        iK = iC2;
                                        th = th2;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    case Build.API_LEVELS.API_33 /* 33 */:
                                    case 47:
                                        i44 = i59 == true ? 1 : 0;
                                        i43 = iB;
                                        unsafe6 = unsafe11;
                                        i40 = i11;
                                        if (i56 != 2) {
                                            if (i56 == 0) {
                                                P1 p12 = (P1) y10;
                                                int iA11 = C1619e1.a(bArr, i43, c1602d4);
                                                int i91 = c1602d4.f17950a;
                                                p12.e((-(i91 & 1)) ^ (i91 >>> 1));
                                                while (iA11 < i40) {
                                                    int iA12 = C1619e1.a(bArr, iA11, c1602d4);
                                                    if (i44 != c1602d4.f17950a) {
                                                        i20 = i20;
                                                        unsafe4 = unsafe6;
                                                        str4 = str4;
                                                        i72 = i72;
                                                        i41 = i44 == true ? 1 : 0;
                                                        iB = i43;
                                                        iK = iA11;
                                                        th = null;
                                                        if (iK != iB) {
                                                            i40 = i40;
                                                            c1873t2 = c1873t4;
                                                            i21 = i72;
                                                            i22 = iK;
                                                            i52 = i41;
                                                            c1602d2 = c1602d4;
                                                            str = str4;
                                                            unsafe = unsafe4;
                                                            i19 = 3;
                                                        } else {
                                                            i40 = i40;
                                                            i47 = i72;
                                                            i51 = i41;
                                                            c1602d6 = c1602d4;
                                                            i11 = i40;
                                                            i48 = i20;
                                                            unsafe7 = unsafe4;
                                                        }
                                                    } else {
                                                        iA11 = C1619e1.a(bArr, iA12, c1602d4);
                                                        int i92 = c1602d4.f17950a;
                                                        p12.e((-(i92 & 1)) ^ (i92 >>> 1));
                                                    }
                                                    break;
                                                }
                                                i20 = i20;
                                                unsafe4 = unsafe6;
                                                str4 = str4;
                                                i72 = i72;
                                                i41 = i44 == true ? 1 : 0;
                                                iB = i43;
                                                iK = iA11;
                                                th = null;
                                                if (iK != iB) {
                                                    i40 = i40;
                                                    c1873t2 = c1873t4;
                                                    i21 = i72;
                                                    i22 = iK;
                                                    i52 = i41;
                                                    c1602d2 = c1602d4;
                                                    str = str4;
                                                    unsafe = unsafe4;
                                                    i19 = 3;
                                                } else {
                                                    i40 = i40;
                                                    i47 = i72;
                                                    i51 = i41;
                                                    c1602d6 = c1602d4;
                                                    i11 = i40;
                                                    i48 = i20;
                                                    unsafe7 = unsafe4;
                                                }
                                            }
                                            unsafe4 = unsafe6;
                                            th = null;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                            break;
                                        } else {
                                            P1 p13 = (P1) y10;
                                            iC = C1619e1.c(i43, bArr.length, c1602d4, bArr);
                                            int i93 = c1602d4.f17950a + iC;
                                            while (iC < i93) {
                                                iC = C1619e1.a(bArr, iC, c1602d4);
                                                int i94 = c1602d4.f17950a;
                                                p13.e((-(i94 & 1)) ^ (i94 >>> 1));
                                            }
                                            if (iC != i93) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i20 = i20;
                                            unsafe4 = unsafe6;
                                            str4 = str4;
                                            i72 = i72;
                                            th = null;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iC;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        }
                                        break;
                                    case Build.API_LEVELS.API_34 /* 34 */:
                                    case 48:
                                        i44 = i59 == true ? 1 : 0;
                                        int i95 = iB;
                                        unsafe6 = unsafe11;
                                        i40 = i11;
                                        if (i56 != 2) {
                                            i43 = i95;
                                            if (i56 == 0) {
                                                C1671h2 c1671h6 = (C1671h2) y10;
                                                iC = C1619e1.d(bArr, i43, c1602d4);
                                                long j13 = c1602d4.f17951b;
                                                c1671h6.e((-(j13 & 1)) ^ (j13 >>> 1));
                                                while (iC < i40) {
                                                    int iA13 = C1619e1.a(bArr, iC, c1602d4);
                                                    if (i44 == c1602d4.f17950a) {
                                                        iC = C1619e1.d(bArr, iA13, c1602d4);
                                                        long j14 = c1602d4.f17951b;
                                                        c1671h6.e((-(j14 & 1)) ^ (j14 >>> 1));
                                                    }
                                                }
                                            }
                                            unsafe4 = unsafe6;
                                            th = null;
                                            i41 = i44;
                                            iB = i43;
                                            iK = iB;
                                            if (iK != iB) {
                                                i40 = i40;
                                                c1873t2 = c1873t4;
                                                i21 = i72;
                                                i22 = iK;
                                                i52 = i41;
                                                c1602d2 = c1602d4;
                                                str = str4;
                                                unsafe = unsafe4;
                                                i19 = 3;
                                            } else {
                                                i40 = i40;
                                                i47 = i72;
                                                i51 = i41;
                                                c1602d6 = c1602d4;
                                                i11 = i40;
                                                i48 = i20;
                                                unsafe7 = unsafe4;
                                            }
                                        } else {
                                            C1671h2 c1671h7 = (C1671h2) y10;
                                            i43 = i95;
                                            iC = C1619e1.c(i43, bArr.length, c1602d4, bArr);
                                            int i96 = c1602d4.f17950a + iC;
                                            while (iC < i96) {
                                                iC = C1619e1.d(bArr, iC, c1602d4);
                                                long j15 = c1602d4.f17951b;
                                                c1671h7.e((j15 >>> 1) ^ (-(j15 & 1)));
                                            }
                                            if (iC != i96) {
                                                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i20 = i20;
                                        unsafe4 = unsafe6;
                                        str4 = str4;
                                        i72 = i72;
                                        th = null;
                                        i41 = i44;
                                        iB = i43;
                                        iK = iC;
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                    default:
                                        if (i56 == 3) {
                                            int i97 = ((i59 == true ? 1 : 0) & (-8)) | 4;
                                            C2 c2C = c1873t4.C(i20);
                                            int i98 = iB;
                                            int i99 = C1619e1.i(c2C, bArr, iB, i11, i97, c1602d1);
                                            y10.add(c1602d4.f17952c);
                                            int i100 = i11;
                                            while (i99 < i100) {
                                                int iA14 = C1619e1.a(bArr, i99, c1602d4);
                                                if (i59 == c1602d4.f17950a) {
                                                    i99 = C1619e1.i(c2C, bArr, iA14, i11, i97, c1602d1);
                                                    y10.add(c1602d4.f17952c);
                                                    i100 = i100;
                                                    unsafe11 = unsafe11;
                                                } else {
                                                    Unsafe unsafe12 = unsafe11;
                                                    i40 = i100;
                                                    iK = i99;
                                                    i20 = i20;
                                                    unsafe4 = unsafe12;
                                                    str4 = str4;
                                                    i72 = i72;
                                                    th = null;
                                                    i41 = i59 == true ? 1 : 0;
                                                    iB = i98;
                                                }
                                            }
                                            Unsafe unsafe13 = unsafe11;
                                            i40 = i100;
                                            iK = i99;
                                            i20 = i20;
                                            unsafe4 = unsafe13;
                                            str4 = str4;
                                            i72 = i72;
                                            th = null;
                                            i41 = i59 == true ? 1 : 0;
                                            iB = i98;
                                        } else {
                                            iB = iB;
                                            i20 = i20;
                                            unsafe4 = unsafe11;
                                            str4 = str4;
                                            i72 = i72;
                                            th = null;
                                            i40 = i11;
                                            i41 = i59 == true ? 1 : 0;
                                            iK = iB;
                                        }
                                        if (iK != iB) {
                                            i40 = i40;
                                            c1873t2 = c1873t4;
                                            i21 = i72;
                                            i22 = iK;
                                            i52 = i41;
                                            c1602d2 = c1602d4;
                                            str = str4;
                                            unsafe = unsafe4;
                                            i19 = 3;
                                        } else {
                                            i40 = i40;
                                            i47 = i72;
                                            i51 = i41;
                                            c1602d6 = c1602d4;
                                            i11 = i40;
                                            i48 = i20;
                                            unsafe7 = unsafe4;
                                        }
                                        break;
                                }
                            } else {
                                i20 = i20;
                                unsafe2 = unsafe11;
                                th = null;
                                i28 = i59 == true ? 1 : 0;
                                int i101 = iB;
                                if (i58 != 50) {
                                    long j16 = iArr[i20 + 2] & 1048575;
                                    switch (i58) {
                                        case 51:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 1) {
                                                iD2 = i30 + 8;
                                                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(C1619e1.f(i30, bArr))));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 52:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 5) {
                                                iD2 = i30 + 4;
                                                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(C1619e1.e(i30, bArr))));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 0) {
                                                iD2 = C1619e1.d(bArr, i30, c1602d2);
                                                unsafe.putObject(obj, j10, Long.valueOf(c1602d2.f17951b));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 0) {
                                                iD2 = C1619e1.a(bArr, i30, c1602d2);
                                                unsafe.putObject(obj, j10, Integer.valueOf(c1602d2.f17950a));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 1) {
                                                iD2 = i30 + 8;
                                                unsafe.putObject(obj, j10, Long.valueOf(C1619e1.f(i30, bArr)));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 5) {
                                                iD2 = i30 + 4;
                                                unsafe.putObject(obj, j10, Integer.valueOf(C1619e1.e(i30, bArr)));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 58:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            if (i56 == 0) {
                                                iD2 = C1619e1.d(bArr, i30, c1602d2);
                                                unsafe.putObject(obj, j10, Boolean.valueOf(c1602d2.f17951b != 0));
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iD2;
                                            } else {
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 59:
                                            c1873t2 = this;
                                            str = str4;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i19 = 3;
                                            i20 = i20;
                                            i21 = i72;
                                            if (i56 == 2) {
                                                int iC4 = C1619e1.c(i30, bArr.length, c1602d2, bArr);
                                                int i102 = c1602d2.f17950a;
                                                if (i102 == 0) {
                                                    unsafe.putObject(obj, j10, "");
                                                } else {
                                                    int i103 = iC4 + i102;
                                                    if ((i57 & 536870912) != 0 && !V2.a(iC4, i103, bArr)) {
                                                        throw new C1603d2("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe.putObject(obj, j10, new String(bArr, iC4, i102, StandardCharsets.UTF_8));
                                                    iC4 = i103;
                                                }
                                                unsafe.putInt(obj, j16, i21);
                                                iK = iC4;
                                            } else {
                                                i20 = i20;
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                            unsafe = unsafe2;
                                            i19 = 3;
                                            i20 = i20;
                                            i21 = i72;
                                            if (i56 == 2) {
                                                Object objH = H(obj, i21, i20);
                                                C2 c2C2 = C(i20);
                                                str = str4;
                                                i30 = i101;
                                                c1602d2 = c1602d4;
                                                i29 = i28 == true ? 1 : 0;
                                                c1873t2 = this;
                                                int iJ = C1619e1.j(objH, c2C2, bArr, i30, i11, c1602d1);
                                                c1873t2.I(obj, i21, i20, objH);
                                                iK = iJ;
                                                i20 = i20;
                                            } else {
                                                c1602d2 = c1602d4;
                                                i29 = i28 == true ? 1 : 0;
                                                str = str4;
                                                c1873t2 = this;
                                                i30 = i101;
                                                i20 = i20;
                                                iK = i30;
                                            }
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                            c1873t3 = this;
                                            str2 = str4;
                                            i31 = i101;
                                            unsafe = unsafe2;
                                            i19 = 3;
                                            i32 = i28 == true ? 1 : 0;
                                            i33 = i20;
                                            i21 = i72;
                                            if (i56 != 2) {
                                                c1602d2 = c1602d4;
                                                i20 = i33;
                                                i29 = i32 == true ? 1 : 0;
                                                str = str2;
                                                i30 = i31;
                                                c1873t2 = c1873t3;
                                                iK = i30;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            } else {
                                                int iH = C1619e1.h(bArr, i31, c1602d4);
                                                unsafe.putObject(obj, j10, c1602d4.f17952c);
                                                unsafe.putInt(obj, j16, i21);
                                                c1602d2 = c1602d4;
                                                iK = iH;
                                                i20 = i33;
                                                i29 = i32;
                                                str = str2;
                                                i30 = i31;
                                                c1873t2 = c1873t3;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            }
                                            break;
                                        case 63:
                                            c1873t3 = this;
                                            str2 = str4;
                                            i34 = i28 == true ? 1 : 0;
                                            c1602d5 = c1602d4;
                                            i31 = i101;
                                            unsafe = unsafe2;
                                            i19 = 3;
                                            i33 = i20;
                                            i21 = i72;
                                            if (i56 == 0) {
                                                iK = C1619e1.a(bArr, i31, c1602d5);
                                                int i104 = c1602d5.f17950a;
                                                S1 s1E2 = c1873t3.E(i33);
                                                if (s1E2 == null || s1E2.a(i104)) {
                                                    i32 = i34 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j10, Integer.valueOf(i104));
                                                    unsafe.putInt(obj, j16, i21);
                                                } else {
                                                    M2 m2W2 = w(obj);
                                                    Long lValueOf2 = Long.valueOf(i104);
                                                    i32 = i34 == true ? 1 : 0;
                                                    m2W2.f(i32 == true ? 1 : 0, lValueOf2);
                                                }
                                                c1602d2 = c1602d5;
                                                i20 = i33;
                                                i29 = i32;
                                                str = str2;
                                                i30 = i31;
                                                c1873t2 = c1873t3;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            }
                                            c1873t2 = c1873t3;
                                            c1602d2 = c1602d5;
                                            i20 = i33;
                                            str = str2;
                                            i29 = i34;
                                            i30 = i31;
                                            iK = i30;
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 66:
                                            c1873t3 = this;
                                            str2 = str4;
                                            i34 = i28 == true ? 1 : 0;
                                            c1602d5 = c1602d4;
                                            i31 = i101;
                                            unsafe = unsafe2;
                                            i19 = 3;
                                            i33 = i20;
                                            i21 = i72;
                                            if (i56 == 0) {
                                                iK = C1619e1.a(bArr, i31, c1602d5);
                                                int i105 = c1602d5.f17950a;
                                                unsafe.putObject(obj, j10, Integer.valueOf((i105 >>> 1) ^ (-(i105 & 1))));
                                                unsafe.putInt(obj, j16, i21);
                                                c1873t2 = c1873t3;
                                                c1602d2 = c1602d5;
                                                i20 = i33;
                                                str = str2;
                                                i29 = i34;
                                                i30 = i31;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            }
                                            c1873t2 = c1873t3;
                                            c1602d2 = c1602d5;
                                            i20 = i33;
                                            str = str2;
                                            i29 = i34;
                                            i30 = i31;
                                            iK = i30;
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                        case 67:
                                            c1873t3 = this;
                                            str2 = str4;
                                            i34 = i28 == true ? 1 : 0;
                                            c1602d5 = c1602d4;
                                            i31 = i101;
                                            i19 = 3;
                                            i33 = i20;
                                            i21 = i72;
                                            if (i56 != 0) {
                                                c1873t2 = c1873t3;
                                                c1602d2 = c1602d5;
                                                i20 = i33;
                                                str = str2;
                                                unsafe = unsafe2;
                                                i29 = i34;
                                                i30 = i31;
                                                iK = i30;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            } else {
                                                iK = C1619e1.d(bArr, i31, c1602d5);
                                                long j17 = c1602d5.f17951b;
                                                Long lValueOf3 = Long.valueOf((j17 >>> 1) ^ (-(j17 & 1)));
                                                unsafe = unsafe2;
                                                unsafe.putObject(obj, j10, lValueOf3);
                                                unsafe.putInt(obj, j16, i21);
                                                c1873t2 = c1873t3;
                                                c1602d2 = c1602d5;
                                                i20 = i33;
                                                str = str2;
                                                i29 = i34;
                                                i30 = i31;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i56 != 3) {
                                                i19 = 3;
                                                c1873t2 = this;
                                                str = str4;
                                                i20 = i20;
                                                i29 = i28 == true ? 1 : 0;
                                                c1602d2 = c1602d4;
                                                i30 = i101;
                                                unsafe = unsafe2;
                                                i21 = i72;
                                                iK = i30;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            } else {
                                                int i106 = ((i28 == true ? 1 : 0) & (-8)) | 4;
                                                i31 = i101;
                                                Object objH2 = H(obj, i72, i20);
                                                C2 c2C3 = C(i20);
                                                i19 = 3;
                                                i34 = i28 == true ? 1 : 0;
                                                iK = C1619e1.k(objH2, c2C3, bArr, i31, i11, i106, c1602d1);
                                                I(obj, i72, i20, objH2);
                                                i20 = i20;
                                                c1873t2 = this;
                                                c1602d2 = c1602d4;
                                                i21 = i72;
                                                str = str4;
                                                unsafe = unsafe2;
                                                i29 = i34;
                                                i30 = i31;
                                                if (iK != i30) {
                                                    i22 = iK;
                                                    i52 = i29;
                                                } else {
                                                    i11 = i11;
                                                    i12 = i12;
                                                    c1602d6 = c1602d2;
                                                    i47 = i21;
                                                    c1873t4 = c1873t2;
                                                    i46 = i19;
                                                    i51 = i29;
                                                    i48 = i20;
                                                    unsafe7 = unsafe;
                                                    i50 = i70;
                                                    i49 = i71;
                                                }
                                            }
                                            break;
                                        default:
                                            c1873t2 = this;
                                            str = str4;
                                            i20 = i20;
                                            i29 = i28 == true ? 1 : 0;
                                            c1602d2 = c1602d4;
                                            i30 = i101;
                                            unsafe = unsafe2;
                                            i21 = i72;
                                            i19 = 3;
                                            iK = i30;
                                            if (iK != i30) {
                                                i22 = iK;
                                                i52 = i29;
                                            } else {
                                                i11 = i11;
                                                i12 = i12;
                                                c1602d6 = c1602d2;
                                                i47 = i21;
                                                c1873t4 = c1873t2;
                                                i46 = i19;
                                                i51 = i29;
                                                i48 = i20;
                                                unsafe7 = unsafe;
                                                i50 = i70;
                                                i49 = i71;
                                            }
                                            break;
                                    }
                                } else if (i56 == 2) {
                                    int i107 = i20;
                                    Object objD = c1873t4.D(i107);
                                    Unsafe unsafe14 = unsafe2;
                                    Object object = unsafe14.getObject(obj, j10);
                                    if (C1738l2.a(object)) {
                                        C1721k2 c1721k2C = C1721k2.a().c();
                                        C1738l2.b(c1721k2C, object);
                                        unsafe14.putObject(obj, j10, c1721k2C);
                                        object = c1721k2C;
                                    }
                                    C1688i2 c1688i2E = ((C1704j2) objD).e();
                                    C1721k2 c1721k2 = (C1721k2) object;
                                    int iC5 = C1619e1.c(i101, i11, c1602d4, bArr);
                                    int i108 = iC5 + c1602d4.f17950a;
                                    c1688i2E.getClass();
                                    Object obj5 = c1688i2E.f18058c;
                                    Object obj6 = obj5;
                                    Object obj7 = "";
                                    while (iC5 < i108) {
                                        int i109 = i101;
                                        int iB2 = iC5 + 1;
                                        int i110 = bArr[iC5];
                                        if (i110 < 0) {
                                            iB2 = C1619e1.b(i110, iB2, c1602d4, bArr);
                                            i110 = c1602d4.f17950a;
                                        }
                                        int i111 = iB2;
                                        int i112 = i110 >>> 3;
                                        int i113 = i110 & 7;
                                        i107 = i107;
                                        if (i112 == 1) {
                                            obj2 = obj5;
                                            i37 = i108;
                                            unsafe3 = unsafe14;
                                            i38 = i72;
                                            i39 = i109;
                                            zzaig zzaigVar = c1688i2E.f18056a;
                                            if (i113 == zzaigVar.zzb()) {
                                                c1721k2 = c1721k2;
                                                iC5 = v(bArr, i111, i11, zzaigVar, null, c1602d1);
                                                obj7 = c1602d4.f17952c;
                                                i101 = i39;
                                                i108 = i37;
                                            }
                                            c1721k2 = c1721k2;
                                            obj5 = obj2;
                                            unsafe14 = unsafe3;
                                            i72 = i38;
                                        } else if (i112 != 2) {
                                            obj2 = obj5;
                                            i37 = i108;
                                            unsafe3 = unsafe14;
                                            i38 = i72;
                                            i39 = i109;
                                        } else {
                                            zzaig zzaigVar2 = c1688i2E.f18057b;
                                            if (i113 == zzaigVar2.zzb()) {
                                                iC5 = v(bArr, i111, i11, zzaigVar2, obj5.getClass(), c1602d1);
                                                obj6 = c1602d4.f17952c;
                                                i108 = i108;
                                                obj7 = obj7;
                                                c1721k2 = c1721k2;
                                                obj5 = obj5;
                                                unsafe14 = unsafe14;
                                                i101 = i109;
                                            } else {
                                                obj2 = obj5;
                                                i37 = i108;
                                                unsafe3 = unsafe14;
                                                i38 = i72;
                                                i39 = i109;
                                            }
                                        }
                                        iC5 = C1619e1.p(i110, bArr, i111, i11, c1602d4);
                                        i101 = i39;
                                        i108 = i37;
                                        obj7 = obj7;
                                        c1721k2 = c1721k2;
                                        obj5 = obj2;
                                        unsafe14 = unsafe3;
                                        i72 = i38;
                                    }
                                    int i114 = i101;
                                    C1721k2 c1721k3 = c1721k2;
                                    i20 = i107;
                                    Unsafe unsafe15 = unsafe14;
                                    int i115 = i72;
                                    Object obj8 = obj7;
                                    iK = i108;
                                    if (iC5 != iK) {
                                        throw new C1603d2(str4);
                                    }
                                    c1721k3.put(obj8, obj6);
                                    if (iK != i114) {
                                        c1873t4 = this;
                                        i51 = i28 == true ? 1 : 0;
                                        c1602d6 = c1602d4;
                                        i11 = i11;
                                        i48 = i20;
                                        unsafe7 = unsafe15;
                                        i47 = i115;
                                    } else {
                                        c1873t2 = this;
                                        i22 = iK;
                                        i52 = i28 == true ? 1 : 0;
                                        c1602d2 = c1602d4;
                                        str = str4;
                                        unsafe = unsafe15;
                                        i21 = i115;
                                        i19 = 3;
                                    }
                                } else {
                                    i35 = i101;
                                    i36 = i72;
                                    str3 = str4;
                                    c1873t2 = this;
                                    i22 = i35;
                                    str = str3;
                                    i52 = i28;
                                    c1602d2 = c1602d4;
                                    unsafe = unsafe2;
                                    i21 = i36;
                                    i19 = 3;
                                }
                            }
                            i46 = 3;
                            i50 = i70;
                            i49 = i71;
                        } else if (i56 == 2) {
                            Y1 y1U0 = (Y1) unsafe10.getObject(obj, j10);
                            if (!y1U0.zza()) {
                                int size = y1U0.size();
                                y1U0 = y1U0.U0(size == 0 ? 10 : size + size);
                                unsafe10.putObject(obj, j10, y1U0);
                            }
                            iK = C1619e1.n(c1873t4.C(i69), i59 == true ? 1 : 0, bArr, iB, i11, y1U0, c1602d1);
                            i51 = i59 == true ? 1 : 0;
                            i48 = i69;
                            unsafe7 = unsafe10;
                            c1602d6 = c1602d7;
                            i47 = i53;
                            i46 = 3;
                            i11 = i11;
                            i12 = i12;
                            i50 = i70;
                            i49 = i71;
                        } else {
                            i35 = iB;
                            unsafe2 = unsafe10;
                            i20 = i69;
                            i36 = i53;
                            str3 = str4;
                            th = null;
                            c1602d4 = c1602d7;
                            i28 = i59 == true ? 1 : 0;
                            c1873t2 = this;
                            i22 = i35;
                            str = str3;
                            i52 = i28;
                            c1602d2 = c1602d4;
                            unsafe = unsafe2;
                            i21 = i36;
                            i19 = 3;
                        }
                        i50 = i70;
                        i49 = i71;
                    }
                }
                if (i52 != i12 || i12 == 0) {
                    if (c1873t2.f18379f) {
                        A1 a10 = A1.f17265b;
                        int i116 = C1585c1.f17929a;
                        A1 a11 = A1.f17266c;
                        A1 a12 = c1602d2.f17953d;
                        if (a12 == a11) {
                            iO = C1619e1.o(i52 == true ? 1 : 0, bArr, i22, i11, w(obj), c1602d1);
                        } else {
                            if (a12.b(i21, c1873t2.f18378e) != null) {
                                throw th;
                            }
                            iO = C1619e1.o(i52 == true ? 1 : 0, bArr, i22, i11, w(obj), c1602d1);
                        }
                    } else {
                        iO = C1619e1.o(i52 == true ? 1 : 0, bArr, i22, i11, w(obj), c1602d1);
                    }
                    i12 = i12;
                    i51 = i52;
                    c1602d6 = c1602d2;
                    i47 = i21;
                    c1873t4 = c1873t2;
                    i46 = i19;
                    i48 = i20;
                    iK = iO;
                    unsafe7 = unsafe;
                } else {
                    i14 = i49;
                    i13 = i50;
                    i16 = 1048575;
                    int i117 = i52;
                    iK = i22;
                    i15 = i117 == true ? 1 : 0;
                }
            } else {
                str = "Failed to parse the message.";
                unsafe = unsafe7;
                th = null;
                c1873t2 = c1873t4;
                i12 = i12;
                i13 = i50;
                i14 = i49;
                i15 = i51;
                i16 = 1048575;
            }
        }
        if (i14 != i16) {
            unsafe.putInt(obj, i14, i13);
        }
        int i118 = c1873t2.f18382i;
        M2 m10 = th;
        while (i118 < c1873t2.f18383j) {
            M2 m11 = (M2) c1873t2.J(c1873t2.f18381h[i118], obj, m10, obj);
            i118++;
            m10 = m11;
        }
        if (m10 != 0) {
            ((O1) obj).zzc = m10;
        }
        if (i12 != 0) {
            String str5 = str;
            if (iK > i11 || i15 != i12) {
                throw new C1603d2(str5);
            }
        } else if (iK != i11) {
            throw new C1603d2(str);
        }
        return iK;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final O1 zza() {
        return ((O1) this.f18378e).n();
    }
}
