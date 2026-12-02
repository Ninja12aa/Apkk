package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;
import androidx.datastore.preferences.protobuf.E;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T implements c0 {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f5854n = new int[0];

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f5855o = p0.i();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f5856a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f5857b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5858c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5859d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0678a f5860e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5861f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f5862g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5863h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5864i;
    public final V j;

    /* renamed from: k, reason: collision with root package name */
    public final G f5865k;

    /* renamed from: l, reason: collision with root package name */
    public final i0 f5866l;

    /* renamed from: m, reason: collision with root package name */
    public final O f5867m;

    public T(int[] iArr, Object[] objArr, int i6, int i7, AbstractC0678a abstractC0678a, int[] iArr2, int i8, int i9, V v6, G g6, i0 i0Var, C0694q c0694q, O o6) {
        this.f5856a = iArr;
        this.f5857b = objArr;
        this.f5858c = i6;
        this.f5859d = i7;
        this.f5861f = abstractC0678a instanceof B;
        this.f5862g = iArr2;
        this.f5863h = i8;
        this.f5864i = i9;
        this.j = v6;
        this.f5865k = g6;
        this.f5866l = i0Var;
        this.f5860e = abstractC0678a;
        this.f5867m = o6;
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
            StringBuilder q6 = AbstractC0025m0.q("Field ", str, " for ");
            q6.append(cls.getName());
            q6.append(" not found. Known fields are ");
            q6.append(Arrays.toString(declaredFields));
            throw new RuntimeException(q6.toString());
        }
    }

    public static int K(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    public static void O(int i6, Object obj, K k6) {
        if (obj instanceof String) {
            ((C0691n) k6.f5844a).z(i6, (String) obj);
        } else {
            k6.a(i6, (C0684g) obj);
        }
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof B) {
            return ((B) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static T w(b0 b0Var, V v6, G g6, i0 i0Var, C0694q c0694q, O o6) {
        int i6;
        int charAt;
        int i7;
        int i8;
        int i9;
        int[] iArr;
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
        int[] iArr2;
        int i23;
        int objectFieldOffset;
        int i24;
        Class<?> cls;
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
        Object obj;
        Field F7;
        Object obj2;
        Field F8;
        int i35;
        char charAt11;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        String str = b0Var.f5881b;
        int length = str.length();
        int i39 = 55296;
        if (str.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i6 = i40 + 1;
                if (str.charAt(i40) < 55296) {
                    break;
                }
                i40 = i6;
            }
        } else {
            i6 = 1;
        }
        int i41 = i6 + 1;
        int charAt15 = str.charAt(i6);
        if (charAt15 >= 55296) {
            int i42 = charAt15 & 8191;
            int i43 = 13;
            while (true) {
                i38 = i41 + 1;
                charAt14 = str.charAt(i41);
                if (charAt14 < 55296) {
                    break;
                }
                i42 |= (charAt14 & 8191) << i43;
                i43 += 13;
                i41 = i38;
            }
            charAt15 = i42 | (charAt14 << i43);
            i41 = i38;
        }
        if (charAt15 == 0) {
            i8 = 0;
            i11 = 0;
            charAt = 0;
            i7 = 0;
            i10 = 0;
            i12 = 0;
            iArr = f5854n;
            i9 = 0;
        } else {
            int i44 = i41 + 1;
            int charAt16 = str.charAt(i41);
            if (charAt16 >= 55296) {
                int i45 = charAt16 & 8191;
                int i46 = 13;
                while (true) {
                    i20 = i44 + 1;
                    charAt9 = str.charAt(i44);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i45 |= (charAt9 & 8191) << i46;
                    i46 += 13;
                    i44 = i20;
                }
                charAt16 = i45 | (charAt9 << i46);
                i44 = i20;
            }
            int i47 = i44 + 1;
            int charAt17 = str.charAt(i44);
            if (charAt17 >= 55296) {
                int i48 = charAt17 & 8191;
                int i49 = 13;
                while (true) {
                    i19 = i47 + 1;
                    charAt8 = str.charAt(i47);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i48 |= (charAt8 & 8191) << i49;
                    i49 += 13;
                    i47 = i19;
                }
                charAt17 = i48 | (charAt8 << i49);
                i47 = i19;
            }
            int i50 = i47 + 1;
            int charAt18 = str.charAt(i47);
            if (charAt18 >= 55296) {
                int i51 = charAt18 & 8191;
                int i52 = 13;
                while (true) {
                    i18 = i50 + 1;
                    charAt7 = str.charAt(i50);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i51 |= (charAt7 & 8191) << i52;
                    i52 += 13;
                    i50 = i18;
                }
                charAt18 = i51 | (charAt7 << i52);
                i50 = i18;
            }
            int i53 = i50 + 1;
            int charAt19 = str.charAt(i50);
            if (charAt19 >= 55296) {
                int i54 = charAt19 & 8191;
                int i55 = 13;
                while (true) {
                    i17 = i53 + 1;
                    charAt6 = str.charAt(i53);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i54 |= (charAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i17;
                }
                charAt19 = i54 | (charAt6 << i55);
                i53 = i17;
            }
            int i56 = i53 + 1;
            charAt = str.charAt(i53);
            if (charAt >= 55296) {
                int i57 = charAt & 8191;
                int i58 = 13;
                while (true) {
                    i16 = i56 + 1;
                    charAt5 = str.charAt(i56);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i57 |= (charAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i16;
                }
                charAt = i57 | (charAt5 << i58);
                i56 = i16;
            }
            int i59 = i56 + 1;
            int charAt20 = str.charAt(i56);
            if (charAt20 >= 55296) {
                int i60 = charAt20 & 8191;
                int i61 = 13;
                while (true) {
                    i15 = i59 + 1;
                    charAt4 = str.charAt(i59);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i60 |= (charAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i15;
                }
                charAt20 = i60 | (charAt4 << i61);
                i59 = i15;
            }
            int i62 = i59 + 1;
            int charAt21 = str.charAt(i59);
            if (charAt21 >= 55296) {
                int i63 = charAt21 & 8191;
                int i64 = 13;
                while (true) {
                    i14 = i62 + 1;
                    charAt3 = str.charAt(i62);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i63 |= (charAt3 & 8191) << i64;
                    i64 += 13;
                    i62 = i14;
                }
                charAt21 = i63 | (charAt3 << i64);
                i62 = i14;
            }
            int i65 = i62 + 1;
            int charAt22 = str.charAt(i62);
            if (charAt22 >= 55296) {
                int i66 = charAt22 & 8191;
                int i67 = 13;
                while (true) {
                    i13 = i65 + 1;
                    charAt2 = str.charAt(i65);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i66 |= (charAt2 & 8191) << i67;
                    i67 += 13;
                    i65 = i13;
                }
                charAt22 = i66 | (charAt2 << i67);
                i65 = i13;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i68 = (charAt16 * 2) + charAt17;
            int i69 = charAt20;
            i7 = charAt18;
            i8 = i69;
            i9 = charAt16;
            i41 = i65;
            iArr = iArr3;
            i10 = charAt19;
            i11 = i68;
            i12 = charAt22;
        }
        Unsafe unsafe = f5855o;
        Object[] objArr = b0Var.f5882c;
        Class<?> cls2 = b0Var.f5880a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt * 2];
        int i70 = i12 + i8;
        int i71 = i70;
        int i72 = i12;
        int i73 = 0;
        int i74 = 0;
        while (i41 < length) {
            int i75 = i41 + 1;
            int charAt23 = str.charAt(i41);
            if (charAt23 >= i39) {
                int i76 = charAt23 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i37 = i77 + 1;
                    charAt13 = str.charAt(i77);
                    i21 = length;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i76 |= (charAt13 & 8191) << i78;
                    i78 += 13;
                    i77 = i37;
                    length = i21;
                }
                charAt23 = i76 | (charAt13 << i78);
                i22 = i37;
            } else {
                i21 = length;
                i22 = i75;
            }
            int i79 = i22 + 1;
            int charAt24 = str.charAt(i22);
            Object[] objArr3 = objArr;
            char c6 = 55296;
            if (charAt24 >= 55296) {
                int i80 = charAt24 & 8191;
                int i81 = 13;
                while (true) {
                    i36 = i79 + 1;
                    charAt12 = str.charAt(i79);
                    if (charAt12 < c6) {
                        break;
                    }
                    i80 |= (charAt12 & 8191) << i81;
                    i81 += 13;
                    i79 = i36;
                    c6 = 55296;
                }
                charAt24 = i80 | (charAt12 << i81);
                i79 = i36;
            }
            int i82 = charAt24 & 255;
            int i83 = charAt23;
            if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                iArr[i73] = i74;
                i73++;
            }
            int i84 = i9;
            if (i82 >= 51) {
                int i85 = i79 + 1;
                int charAt25 = str.charAt(i79);
                char c7 = 55296;
                if (charAt25 >= 55296) {
                    int i86 = charAt25 & 8191;
                    int i87 = 13;
                    while (true) {
                        i35 = i85 + 1;
                        charAt11 = str.charAt(i85);
                        if (charAt11 < c7) {
                            break;
                        }
                        i86 |= (charAt11 & 8191) << i87;
                        i87 += 13;
                        i85 = i35;
                        c7 = 55296;
                    }
                    charAt25 = i86 | (charAt11 << i87);
                    i85 = i35;
                }
                int i88 = i82 - 51;
                int i89 = i85;
                if (i88 != 9 && i88 != 17) {
                    if (i88 == 12 && (b0Var.a().equals(Y.PROTO2) || (charAt24 & RecognitionOptions.PDF417) != 0)) {
                        i34 = i11 + 1;
                        objArr2[((i74 / 3) * 2) + 1] = objArr3[i11];
                    }
                    int i90 = charAt25 * 2;
                    obj = objArr3[i90];
                    if (!(obj instanceof Field)) {
                        F7 = (Field) obj;
                    } else {
                        F7 = F(cls2, (String) obj);
                        objArr3[i90] = F7;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(F7);
                    int i91 = i90 + 1;
                    obj2 = objArr3[i91];
                    if (!(obj2 instanceof Field)) {
                        F8 = (Field) obj2;
                    } else {
                        F8 = F(cls2, (String) obj2);
                        objArr3[i91] = F8;
                    }
                    i24 = i11;
                    i26 = i89;
                    i27 = 0;
                    cls = cls2;
                    i28 = (int) unsafe.objectFieldOffset(F8);
                    i29 = objectFieldOffset2;
                    iArr2 = iArr4;
                } else {
                    i34 = i11 + 1;
                    objArr2[((i74 / 3) * 2) + 1] = objArr3[i11];
                }
                i11 = i34;
                int i902 = charAt25 * 2;
                obj = objArr3[i902];
                if (!(obj instanceof Field)) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(F7);
                int i912 = i902 + 1;
                obj2 = objArr3[i912];
                if (!(obj2 instanceof Field)) {
                }
                i24 = i11;
                i26 = i89;
                i27 = 0;
                cls = cls2;
                i28 = (int) unsafe.objectFieldOffset(F8);
                i29 = objectFieldOffset22;
                iArr2 = iArr4;
            } else {
                int i92 = i11 + 1;
                Field F9 = F(cls2, (String) objArr3[i11]);
                if (i82 == 9 || i82 == 17) {
                    iArr2 = iArr4;
                    objArr2[((i74 / 3) * 2) + 1] = F9.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        iArr2 = iArr4;
                        i30 = i11 + 2;
                        objArr2[((i74 / 3) * 2) + 1] = objArr3[i92];
                    } else if (i82 != 12 && i82 != 30 && i82 != 44) {
                        if (i82 == 50) {
                            int i93 = i72 + 1;
                            iArr[i72] = i74;
                            int i94 = (i74 / 3) * 2;
                            int i95 = i11 + 2;
                            objArr2[i94] = objArr3[i92];
                            if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                                i23 = i11 + 3;
                                objArr2[i94 + 1] = objArr3[i95];
                                iArr2 = iArr4;
                                i72 = i93;
                            } else {
                                i23 = i95;
                                i72 = i93;
                                iArr2 = iArr4;
                            }
                            objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                            if ((charAt24 & RecognitionOptions.AZTEC) == 0 && i82 <= 17) {
                                int i96 = i79 + 1;
                                int charAt26 = str.charAt(i79);
                                if (charAt26 >= 55296) {
                                    int i97 = charAt26 & 8191;
                                    int i98 = 13;
                                    while (true) {
                                        i26 = i96 + 1;
                                        charAt10 = str.charAt(i96);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i97 |= (charAt10 & 8191) << i98;
                                        i98 += 13;
                                        i96 = i26;
                                    }
                                    charAt26 = i97 | (charAt10 << i98);
                                } else {
                                    i26 = i96;
                                }
                                int i99 = (charAt26 / 32) + (i84 * 2);
                                Object obj3 = objArr3[i99];
                                if (obj3 instanceof Field) {
                                    F6 = (Field) obj3;
                                } else {
                                    F6 = F(cls2, (String) obj3);
                                    objArr3[i99] = F6;
                                }
                                i24 = i23;
                                cls = cls2;
                                i25 = (int) unsafe.objectFieldOffset(F6);
                                i27 = charAt26 % 32;
                            } else {
                                i24 = i23;
                                cls = cls2;
                                i25 = 1048575;
                                i26 = i79;
                                i27 = 0;
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                            i28 = i25;
                            i29 = objectFieldOffset;
                        } else {
                            iArr2 = iArr4;
                        }
                    } else {
                        iArr2 = iArr4;
                        if (b0Var.a() == Y.PROTO2 || (charAt24 & RecognitionOptions.PDF417) != 0) {
                            i30 = i11 + 2;
                            objArr2[((i74 / 3) * 2) + 1] = objArr3[i92];
                        }
                    }
                    i23 = i30;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                    if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                    }
                    i24 = i23;
                    cls = cls2;
                    i25 = 1048575;
                    i26 = i79;
                    i27 = 0;
                    if (i82 >= 18) {
                        iArr[i71] = objectFieldOffset;
                        i71++;
                    }
                    i28 = i25;
                    i29 = objectFieldOffset;
                }
                i23 = i92;
                objectFieldOffset = (int) unsafe.objectFieldOffset(F9);
                if ((charAt24 & RecognitionOptions.AZTEC) == 0) {
                }
                i24 = i23;
                cls = cls2;
                i25 = 1048575;
                i26 = i79;
                i27 = 0;
                if (i82 >= 18) {
                }
                i28 = i25;
                i29 = objectFieldOffset;
            }
            int i100 = i74 + 1;
            iArr2[i74] = i83;
            int i101 = i74 + 2;
            String str2 = str;
            if ((charAt24 & RecognitionOptions.UPC_A) != 0) {
                i31 = 536870912;
            } else {
                i31 = 0;
            }
            int i102 = i31;
            if ((charAt24 & RecognitionOptions.QR_CODE) != 0) {
                i32 = 268435456;
            } else {
                i32 = 0;
            }
            int i103 = i102 | i32;
            if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                i33 = Integer.MIN_VALUE;
            } else {
                i33 = 0;
            }
            iArr2[i100] = i103 | i33 | (i82 << 20) | i29;
            i74 += 3;
            iArr2[i101] = (i27 << 20) | i28;
            cls2 = cls;
            objArr = objArr3;
            i11 = i24;
            str = str2;
            length = i21;
            iArr4 = iArr2;
            i41 = i26;
            i9 = i84;
            i39 = 55296;
        }
        AbstractC0678a abstractC0678a = b0Var.f5880a;
        b0Var.a();
        return new T(iArr4, objArr2, i7, i10, abstractC0678a, iArr, i12, i70, v6, g6, i0Var, c0694q, o6);
    }

    public static long x(int i6) {
        return i6 & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) p0.f5955c.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) p0.f5955c.h(j, obj)).longValue();
    }

    public final int A(int i6) {
        if (i6 >= this.f5858c && i6 <= this.f5859d) {
            int[] iArr = this.f5856a;
            int length = (iArr.length / 3) - 1;
            int i7 = 0;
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
        }
        return -1;
    }

    public final void B(Object obj, long j, C0689l c0689l, c0 c0Var, C0693p c0693p) {
        int C6;
        this.f5865k.getClass();
        C a6 = G.a(j, obj);
        AbstractC0687j abstractC0687j = c0689l.f5937a;
        int i6 = c0689l.f5938b;
        if ((i6 & 7) != 3) {
            throw E.b();
        }
        do {
            B d6 = c0Var.d();
            c0689l.b(d6, c0Var, c0693p);
            c0Var.b(d6);
            ((a0) a6).add(d6);
            if (!abstractC0687j.g() && c0689l.f5940d == 0) {
                C6 = abstractC0687j.C();
            } else {
                return;
            }
        } while (C6 == i6);
        c0689l.f5940d = C6;
    }

    public final void C(Object obj, int i6, C0689l c0689l, c0 c0Var, C0693p c0693p) {
        int C6;
        this.f5865k.getClass();
        C a6 = G.a(i6 & 1048575, obj);
        AbstractC0687j abstractC0687j = c0689l.f5937a;
        int i7 = c0689l.f5938b;
        if ((i7 & 7) != 2) {
            throw E.b();
        }
        do {
            B d6 = c0Var.d();
            c0689l.c(d6, c0Var, c0693p);
            c0Var.b(d6);
            ((a0) a6).add(d6);
            if (!abstractC0687j.g() && c0689l.f5940d == 0) {
                C6 = abstractC0687j.C();
            } else {
                return;
            }
        } while (C6 == i7);
        c0689l.f5940d = C6;
    }

    public final void D(int i6, C0689l c0689l, Object obj) {
        if ((536870912 & i6) != 0) {
            c0689l.w(2);
            p0.o(i6 & 1048575, obj, c0689l.f5937a.B());
        } else if (this.f5861f) {
            c0689l.w(2);
            p0.o(i6 & 1048575, obj, c0689l.f5937a.A());
        } else {
            p0.o(i6 & 1048575, obj, c0689l.e());
        }
    }

    public final void E(int i6, C0689l c0689l, Object obj) {
        int i7 = 536870912 & i6;
        G g6 = this.f5865k;
        if (i7 != 0) {
            g6.getClass();
            c0689l.s(G.a(i6 & 1048575, obj), true);
        } else {
            g6.getClass();
            c0689l.s(G.a(i6 & 1048575, obj), false);
        }
    }

    public final void G(int i6, Object obj) {
        int i7 = this.f5856a[i6 + 2];
        long j = 1048575 & i7;
        if (j == 1048575) {
            return;
        }
        p0.m((1 << (i7 >>> 20)) | p0.f5955c.f(j, obj), j, obj);
    }

    public final void H(Object obj, int i6, int i7) {
        p0.m(i6, this.f5856a[i7 + 2] & 1048575, obj);
    }

    public final void I(Object obj, int i6, AbstractC0678a abstractC0678a) {
        f5855o.putObject(obj, L(i6) & 1048575, abstractC0678a);
        G(i6, obj);
    }

    public final void J(Object obj, int i6, int i7, AbstractC0678a abstractC0678a) {
        f5855o.putObject(obj, L(i7) & 1048575, abstractC0678a);
        H(obj, i6, i7);
    }

    public final int L(int i6) {
        return this.f5856a[i6 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0045. Please report as an issue. */
    public final void M(Object obj, K k6) {
        int i6;
        int i7;
        boolean z3;
        T t6 = this;
        int[] iArr = t6.f5856a;
        int length = iArr.length;
        Unsafe unsafe = f5855o;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int L3 = t6.L(i10);
            int i12 = iArr[i10];
            int K6 = K(L3);
            if (K6 <= 17) {
                int i13 = iArr[i10 + 2];
                int i14 = i13 & i8;
                if (i14 != i9) {
                    if (i14 == i8) {
                        i11 = 0;
                    } else {
                        i11 = unsafe.getInt(obj, i14);
                    }
                    i9 = i14;
                }
                i6 = L3;
                i7 = 1 << (i13 >>> 20);
            } else {
                i6 = L3;
                i7 = 0;
            }
            long j = i6 & i8;
            switch (K6) {
                case 0:
                    if (!t6.o(obj, i10, i9, i11, i7)) {
                        break;
                    } else {
                        double d6 = p0.f5955c.d(j, obj);
                        C0691n c0691n = (C0691n) k6.f5844a;
                        c0691n.getClass();
                        c0691n.u(Double.doubleToRawLongBits(d6), i12);
                        break;
                    }
                case 1:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        float e5 = p0.f5955c.e(j, obj);
                        C0691n c0691n2 = (C0691n) k6.f5844a;
                        c0691n2.getClass();
                        c0691n2.s(i12, Float.floatToRawIntBits(e5));
                    }
                    t6 = this;
                    break;
                case 2:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).E(unsafe.getLong(obj, j), i12);
                    }
                    t6 = this;
                    break;
                case 3:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).E(unsafe.getLong(obj, j), i12);
                    }
                    t6 = this;
                    break;
                case 4:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).w(i12, unsafe.getInt(obj, j));
                    }
                    t6 = this;
                    break;
                case 5:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).u(unsafe.getLong(obj, j), i12);
                    }
                    t6 = this;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).s(i12, unsafe.getInt(obj, j));
                    }
                    t6 = this;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).p(i12, p0.f5955c.c(j, obj));
                    }
                    t6 = this;
                    break;
                case 8:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        O(i12, unsafe.getObject(obj, j), k6);
                    }
                    t6 = this;
                    break;
                case 9:
                    if (!t6.o(obj, i10, i9, i11, i7)) {
                        break;
                    } else {
                        ((C0691n) k6.f5844a).y(i12, (AbstractC0678a) unsafe.getObject(obj, j), t6.m(i10));
                        break;
                    }
                case 10:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        k6.a(i12, (C0684g) unsafe.getObject(obj, j));
                    }
                    t6 = this;
                    break;
                case 11:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).C(i12, unsafe.getInt(obj, j));
                    }
                    t6 = this;
                    break;
                case 12:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).w(i12, unsafe.getInt(obj, j));
                    }
                    t6 = this;
                    break;
                case 13:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).s(i12, unsafe.getInt(obj, j));
                    }
                    t6 = this;
                    break;
                case 14:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        ((C0691n) k6.f5844a).u(unsafe.getLong(obj, j), i12);
                    }
                    t6 = this;
                    break;
                case 15:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        int i15 = unsafe.getInt(obj, j);
                        ((C0691n) k6.f5844a).C(i12, (i15 >> 31) ^ (i15 << 1));
                    }
                    t6 = this;
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    if (t6.o(obj, i10, i9, i11, i7)) {
                        long j6 = unsafe.getLong(obj, j);
                        ((C0691n) k6.f5844a).E((j6 >> 63) ^ (j6 << 1), i12);
                    }
                    t6 = this;
                    break;
                case 17:
                    if (!t6.o(obj, i10, i9, i11, i7)) {
                        break;
                    } else {
                        k6.b(i12, unsafe.getObject(obj, j), t6.m(i10));
                        break;
                    }
                case 18:
                    d0.o(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 19:
                    d0.s(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 20:
                    d0.v(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 21:
                    d0.D(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 22:
                    d0.u(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 23:
                    d0.r(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 24:
                    d0.q(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 25:
                    d0.m(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 26:
                    d0.B(iArr[i10], (List) unsafe.getObject(obj, j), k6);
                    break;
                case 27:
                    d0.w(iArr[i10], (List) unsafe.getObject(obj, j), k6, t6.m(i10));
                    break;
                case 28:
                    d0.n(iArr[i10], (List) unsafe.getObject(obj, j), k6);
                    break;
                case 29:
                    z3 = false;
                    d0.C(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 30:
                    z3 = false;
                    d0.p(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 31:
                    z3 = false;
                    d0.x(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case RecognitionOptions.EAN_13 /* 32 */:
                    z3 = false;
                    d0.y(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 33:
                    z3 = false;
                    d0.z(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 34:
                    z3 = false;
                    d0.A(iArr[i10], (List) unsafe.getObject(obj, j), k6, false);
                    break;
                case 35:
                    d0.o(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 36:
                    d0.s(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 37:
                    d0.v(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 38:
                    d0.D(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 39:
                    d0.u(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 40:
                    d0.r(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 41:
                    d0.q(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 42:
                    d0.m(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 43:
                    d0.C(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 44:
                    d0.p(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 45:
                    d0.x(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 46:
                    d0.y(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 47:
                    d0.z(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 48:
                    d0.A(iArr[i10], (List) unsafe.getObject(obj, j), k6, true);
                    break;
                case 49:
                    d0.t(iArr[i10], (List) unsafe.getObject(obj, j), k6, t6.m(i10));
                    break;
                case 50:
                    t6.N(k6, i12, unsafe.getObject(obj, j), i10);
                    break;
                case 51:
                    if (t6.q(obj, i12, i10)) {
                        double doubleValue = ((Double) p0.f5955c.h(j, obj)).doubleValue();
                        C0691n c0691n3 = (C0691n) k6.f5844a;
                        c0691n3.getClass();
                        c0691n3.u(Double.doubleToRawLongBits(doubleValue), i12);
                    }
                    break;
                case 52:
                    if (t6.q(obj, i12, i10)) {
                        float floatValue = ((Float) p0.f5955c.h(j, obj)).floatValue();
                        C0691n c0691n4 = (C0691n) k6.f5844a;
                        c0691n4.getClass();
                        c0691n4.s(i12, Float.floatToRawIntBits(floatValue));
                    }
                    break;
                case 53:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).E(z(j, obj), i12);
                    }
                    break;
                case 54:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).E(z(j, obj), i12);
                    }
                    break;
                case 55:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).w(i12, y(j, obj));
                    }
                    break;
                case 56:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).u(z(j, obj), i12);
                    }
                    break;
                case 57:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).s(i12, y(j, obj));
                    }
                    break;
                case 58:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).p(i12, ((Boolean) p0.f5955c.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (t6.q(obj, i12, i10)) {
                        O(i12, unsafe.getObject(obj, j), k6);
                    }
                    break;
                case 60:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).y(i12, (AbstractC0678a) unsafe.getObject(obj, j), t6.m(i10));
                    }
                    break;
                case 61:
                    if (t6.q(obj, i12, i10)) {
                        k6.a(i12, (C0684g) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).C(i12, y(j, obj));
                    }
                    break;
                case 63:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).w(i12, y(j, obj));
                    }
                    break;
                case RecognitionOptions.EAN_8 /* 64 */:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).s(i12, y(j, obj));
                    }
                    break;
                case 65:
                    if (t6.q(obj, i12, i10)) {
                        ((C0691n) k6.f5844a).u(z(j, obj), i12);
                    }
                    break;
                case 66:
                    if (t6.q(obj, i12, i10)) {
                        int y2 = y(j, obj);
                        ((C0691n) k6.f5844a).C(i12, (y2 >> 31) ^ (y2 << 1));
                    }
                    break;
                case 67:
                    if (t6.q(obj, i12, i10)) {
                        long z4 = z(j, obj);
                        ((C0691n) k6.f5844a).E((z4 << 1) ^ (z4 >> 63), i12);
                    }
                    break;
                case 68:
                    if (t6.q(obj, i12, i10)) {
                        k6.b(i12, unsafe.getObject(obj, j), t6.m(i10));
                    }
                    break;
            }
            i10 += 3;
            i8 = 1048575;
        }
        ((k0) t6.f5866l).getClass();
        ((B) obj).unknownFields.d(k6);
    }

    public final void N(K k6, int i6, Object obj, int i7) {
        if (obj != null) {
            Object obj2 = this.f5857b[(i7 / 3) * 2];
            this.f5867m.getClass();
            L l4 = ((M) obj2).f5848a;
            C0691n c0691n = (C0691n) k6.f5844a;
            c0691n.getClass();
            for (Map.Entry entry : ((N) obj).entrySet()) {
                c0691n.B(i6, 2);
                c0691n.D(M.a(l4, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                C0696t.b(c0691n, l4.f5845a, 1, key);
                C0696t.b(c0691n, l4.f5846b, 2, value);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (p(obj)) {
            obj2.getClass();
            int i6 = 0;
            while (true) {
                int[] iArr = this.f5856a;
                if (i6 < iArr.length) {
                    int L3 = L(i6);
                    long j = 1048575 & L3;
                    int i7 = iArr[i6];
                    switch (K(L3)) {
                        case 0:
                            if (n(i6, obj2)) {
                                o0 o0Var = p0.f5955c;
                                obj3 = obj;
                                o0Var.l(obj3, j, o0Var.d(j, obj2));
                                G(i6, obj3);
                                break;
                            }
                            break;
                        case 1:
                            if (n(i6, obj2)) {
                                o0 o0Var2 = p0.f5955c;
                                o0Var2.m(obj, j, o0Var2.e(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i6, obj2)) {
                                p0.n(obj, j, p0.f5955c.g(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i6, obj2)) {
                                p0.n(obj, j, p0.f5955c.g(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i6, obj2)) {
                                p0.n(obj, j, p0.f5955c.g(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (n(i6, obj2)) {
                                o0 o0Var3 = p0.f5955c;
                                o0Var3.j(obj, j, o0Var3.c(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i6, obj2)) {
                                p0.o(j, obj, p0.f5955c.h(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(obj, i6, obj2);
                            break;
                        case 10:
                            if (n(i6, obj2)) {
                                p0.o(j, obj, p0.f5955c.h(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i6, obj2)) {
                                p0.n(obj, j, p0.f5955c.g(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i6, obj2)) {
                                p0.m(p0.f5955c.f(j, obj2), j, obj);
                                G(i6, obj);
                                break;
                            }
                            break;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            if (n(i6, obj2)) {
                                p0.n(obj, j, p0.f5955c.g(j, obj2));
                                G(i6, obj);
                                break;
                            }
                            break;
                        case 17:
                            s(obj, i6, obj2);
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
                            this.f5865k.getClass();
                            o0 o0Var4 = p0.f5955c;
                            C c6 = (C) o0Var4.h(j, obj);
                            C c7 = (C) o0Var4.h(j, obj2);
                            a0 a0Var = (a0) c6;
                            int i8 = a0Var.f5878M;
                            int i9 = ((a0) c7).f5878M;
                            if (i8 > 0 && i9 > 0) {
                                if (!((AbstractC0679b) c6).f5879H) {
                                    c6 = a0Var.f(i9 + i8);
                                }
                                ((AbstractC0679b) c6).addAll(c7);
                            }
                            if (i8 > 0) {
                                c7 = c6;
                            }
                            p0.o(j, obj, c7);
                            break;
                        case 50:
                            Class cls = d0.f5890a;
                            o0 o0Var5 = p0.f5955c;
                            Object h6 = o0Var5.h(j, obj);
                            Object h7 = o0Var5.h(j, obj2);
                            this.f5867m.getClass();
                            p0.o(j, obj, O.a(h6, h7));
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
                            if (q(obj2, i7, i6)) {
                                p0.o(j, obj, p0.f5955c.h(j, obj2));
                                H(obj, i7, i6);
                                break;
                            }
                            break;
                        case 60:
                            t(obj, i6, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case RecognitionOptions.EAN_8 /* 64 */:
                        case 65:
                        case 66:
                        case 67:
                            if (q(obj2, i7, i6)) {
                                p0.o(j, obj, p0.f5955c.h(j, obj2));
                                H(obj, i7, i6);
                                break;
                            }
                            break;
                        case 68:
                            t(obj, i6, obj2);
                            break;
                    }
                    obj3 = obj;
                    i6 += 3;
                    obj = obj3;
                } else {
                    d0.k(this.f5866l, obj, obj2);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof B) {
                B b6 = (B) obj;
                b6.k(Integer.MAX_VALUE);
                b6.memoizedHashCode = 0;
                b6.h();
            }
            int[] iArr = this.f5856a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int L3 = L(i6);
                long j = 1048575 & L3;
                int K6 = K(L3);
                if (K6 != 9) {
                    if (K6 != 60 && K6 != 68) {
                        switch (K6) {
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
                                this.f5865k.getClass();
                                AbstractC0679b abstractC0679b = (AbstractC0679b) ((C) p0.f5955c.h(j, obj));
                                if (abstractC0679b.f5879H) {
                                    abstractC0679b.f5879H = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = f5855o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f5867m.getClass();
                                    ((N) object).f5850H = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(obj, iArr[i6], i6)) {
                        m(i6).b(f5855o.getObject(obj, j));
                    }
                }
                if (n(i6, obj)) {
                    m(i6).b(f5855o.getObject(obj, j));
                }
            }
            ((k0) this.f5866l).getClass();
            j0 j0Var = ((B) obj).unknownFields;
            if (j0Var.f5935e) {
                j0Var.f5935e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final boolean c(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i11 < this.f5863h) {
            int i12 = this.f5862g[i11];
            int[] iArr = this.f5856a;
            int i13 = iArr[i12];
            int L3 = L(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i9) {
                if (i15 != 1048575) {
                    i10 = f5855o.getInt(obj, i15);
                }
                i7 = i12;
                i8 = i10;
                i6 = i15;
            } else {
                int i17 = i10;
                i6 = i9;
                i7 = i12;
                i8 = i17;
            }
            if ((268435456 & L3) == 0 || o(obj, i7, i6, i8, i16)) {
                int K6 = K(L3);
                if (K6 != 9 && K6 != 17) {
                    if (K6 != 27) {
                        if (K6 != 60 && K6 != 68) {
                            if (K6 != 49) {
                                if (K6 != 50) {
                                    continue;
                                } else {
                                    Object h6 = p0.f5955c.h(L3 & 1048575, obj);
                                    this.f5867m.getClass();
                                    N n6 = (N) h6;
                                    if (n6.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((M) this.f5857b[(i7 / 3) * 2]).f5848a.f5846b.a() != y0.MESSAGE) {
                                            continue;
                                        } else {
                                            c0 c0Var = null;
                                            for (Object obj2 : n6.values()) {
                                                if (c0Var == null) {
                                                    c0Var = Z.f5873c.a(obj2.getClass());
                                                }
                                                if (!c0Var.c(obj2)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                i11++;
                                i9 = i6;
                                i10 = i8;
                            }
                        } else {
                            if (q(obj, i13, i7)) {
                                if (!m(i7).c(p0.f5955c.h(L3 & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i11++;
                            i9 = i6;
                            i10 = i8;
                        }
                    }
                    List list = (List) p0.f5955c.h(L3 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        c0 m6 = m(i7);
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            if (m6.c(list.get(i18))) {
                            }
                        }
                    }
                    i11++;
                    i9 = i6;
                    i10 = i8;
                } else {
                    if (o(obj, i7, i6, i8, i16)) {
                        if (!m(i7).c(p0.f5955c.h(L3 & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i11++;
                    i9 = i6;
                    i10 = i8;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final B d() {
        this.j.getClass();
        return ((B) this.f5860e).i();
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void e(Object obj, K k6) {
        k6.getClass();
        C0691n c0691n = (C0691n) k6.f5844a;
        if (z0.ASCENDING == z0.DESCENDING) {
            ((k0) this.f5866l).getClass();
            ((B) obj).unknownFields.d(k6);
            int[] iArr = this.f5856a;
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int L3 = L(length);
                int i6 = iArr[length];
                switch (K(L3)) {
                    case 0:
                        if (n(length, obj)) {
                            double d6 = p0.f5955c.d(L3 & 1048575, obj);
                            c0691n.getClass();
                            c0691n.u(Double.doubleToRawLongBits(d6), i6);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (n(length, obj)) {
                            float e5 = p0.f5955c.e(L3 & 1048575, obj);
                            c0691n.getClass();
                            c0691n.s(i6, Float.floatToRawIntBits(e5));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (n(length, obj)) {
                            c0691n.E(p0.f5955c.g(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (n(length, obj)) {
                            c0691n.E(p0.f5955c.g(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (n(length, obj)) {
                            c0691n.w(i6, p0.f5955c.f(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (n(length, obj)) {
                            c0691n.u(p0.f5955c.g(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (n(length, obj)) {
                            c0691n.s(i6, p0.f5955c.f(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (n(length, obj)) {
                            c0691n.p(i6, p0.f5955c.c(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (n(length, obj)) {
                            O(i6, p0.f5955c.h(L3 & 1048575, obj), k6);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (n(length, obj)) {
                            c0691n.y(i6, (AbstractC0678a) p0.f5955c.h(L3 & 1048575, obj), m(length));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (n(length, obj)) {
                            k6.a(i6, (C0684g) p0.f5955c.h(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (n(length, obj)) {
                            c0691n.C(i6, p0.f5955c.f(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (n(length, obj)) {
                            c0691n.w(i6, p0.f5955c.f(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (n(length, obj)) {
                            c0691n.s(i6, p0.f5955c.f(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (n(length, obj)) {
                            c0691n.u(p0.f5955c.g(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (n(length, obj)) {
                            int f2 = p0.f5955c.f(L3 & 1048575, obj);
                            c0691n.C(i6, (f2 >> 31) ^ (f2 << 1));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (n(length, obj)) {
                            long g6 = p0.f5955c.g(L3 & 1048575, obj);
                            c0691n.E((g6 >> 63) ^ (g6 << 1), i6);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (n(length, obj)) {
                            k6.b(i6, p0.f5955c.h(L3 & 1048575, obj), m(length));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        d0.o(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 19:
                        d0.s(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 20:
                        d0.v(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 21:
                        d0.D(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 22:
                        d0.u(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 23:
                        d0.r(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 24:
                        d0.q(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 25:
                        d0.m(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 26:
                        d0.B(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6);
                        break;
                    case 27:
                        d0.w(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, m(length));
                        break;
                    case 28:
                        d0.n(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6);
                        break;
                    case 29:
                        d0.C(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 30:
                        d0.p(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 31:
                        d0.x(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        d0.y(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 33:
                        d0.z(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 34:
                        d0.A(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, false);
                        break;
                    case 35:
                        d0.o(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 36:
                        d0.s(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 37:
                        d0.v(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 38:
                        d0.D(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 39:
                        d0.u(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 40:
                        d0.r(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 41:
                        d0.q(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 42:
                        d0.m(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 43:
                        d0.C(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 44:
                        d0.p(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 45:
                        d0.x(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 46:
                        d0.y(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 47:
                        d0.z(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 48:
                        d0.A(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, true);
                        break;
                    case 49:
                        d0.t(iArr[length], (List) p0.f5955c.h(L3 & 1048575, obj), k6, m(length));
                        break;
                    case 50:
                        N(k6, i6, p0.f5955c.h(L3 & 1048575, obj), length);
                        break;
                    case 51:
                        if (q(obj, i6, length)) {
                            double doubleValue = ((Double) p0.f5955c.h(L3 & 1048575, obj)).doubleValue();
                            c0691n.getClass();
                            c0691n.u(Double.doubleToRawLongBits(doubleValue), i6);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(obj, i6, length)) {
                            float floatValue = ((Float) p0.f5955c.h(L3 & 1048575, obj)).floatValue();
                            c0691n.getClass();
                            c0691n.s(i6, Float.floatToRawIntBits(floatValue));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(obj, i6, length)) {
                            c0691n.E(z(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(obj, i6, length)) {
                            c0691n.E(z(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(obj, i6, length)) {
                            c0691n.w(i6, y(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(obj, i6, length)) {
                            c0691n.u(z(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(obj, i6, length)) {
                            c0691n.s(i6, y(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(obj, i6, length)) {
                            c0691n.p(i6, ((Boolean) p0.f5955c.h(L3 & 1048575, obj)).booleanValue());
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(obj, i6, length)) {
                            O(i6, p0.f5955c.h(L3 & 1048575, obj), k6);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(obj, i6, length)) {
                            c0691n.y(i6, (AbstractC0678a) p0.f5955c.h(L3 & 1048575, obj), m(length));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(obj, i6, length)) {
                            k6.a(i6, (C0684g) p0.f5955c.h(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(obj, i6, length)) {
                            c0691n.C(i6, y(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(obj, i6, length)) {
                            c0691n.w(i6, y(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (q(obj, i6, length)) {
                            c0691n.s(i6, y(L3 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(obj, i6, length)) {
                            c0691n.u(z(L3 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(obj, i6, length)) {
                            int y2 = y(L3 & 1048575, obj);
                            c0691n.C(i6, (y2 >> 31) ^ (y2 << 1));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(obj, i6, length)) {
                            long z3 = z(L3 & 1048575, obj);
                            c0691n.E((z3 >> 63) ^ (z3 << 1), i6);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(obj, i6, length)) {
                            k6.b(i6, p0.f5955c.h(L3 & 1048575, obj), m(length));
                            break;
                        } else {
                            break;
                        }
                }
            }
            return;
        }
        M(obj, k6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(B b6) {
        int i6;
        int b7;
        int i7;
        int[] iArr = this.f5856a;
        int length = iArr.length;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int L3 = L(i9);
            int i10 = iArr[i9];
            long j = 1048575 & L3;
            int i11 = 1237;
            int i12 = 37;
            switch (K(L3)) {
                case 0:
                    i6 = i8 * 53;
                    b7 = D.b(Double.doubleToLongBits(p0.f5955c.d(j, b6)));
                    i8 = b7 + i6;
                    break;
                case 1:
                    i6 = i8 * 53;
                    b7 = Float.floatToIntBits(p0.f5955c.e(j, b6));
                    i8 = b7 + i6;
                    break;
                case 2:
                    i6 = i8 * 53;
                    b7 = D.b(p0.f5955c.g(j, b6));
                    i8 = b7 + i6;
                    break;
                case 3:
                    i6 = i8 * 53;
                    b7 = D.b(p0.f5955c.g(j, b6));
                    i8 = b7 + i6;
                    break;
                case 4:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case 5:
                    i6 = i8 * 53;
                    b7 = D.b(p0.f5955c.g(j, b6));
                    i8 = b7 + i6;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i7 = i8 * 53;
                    boolean c6 = p0.f5955c.c(j, b6);
                    Charset charset = D.f5836a;
                    break;
                case 8:
                    i6 = i8 * 53;
                    b7 = ((String) p0.f5955c.h(j, b6)).hashCode();
                    i8 = b7 + i6;
                    break;
                case 9:
                    Object h6 = p0.f5955c.h(j, b6);
                    if (h6 != null) {
                        i12 = h6.hashCode();
                    }
                    i8 = (i8 * 53) + i12;
                    break;
                case 10:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.h(j, b6).hashCode();
                    i8 = b7 + i6;
                    break;
                case 11:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case 12:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case 13:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case 14:
                    i6 = i8 * 53;
                    b7 = D.b(p0.f5955c.g(j, b6));
                    i8 = b7 + i6;
                    break;
                case 15:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.f(j, b6);
                    i8 = b7 + i6;
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    i6 = i8 * 53;
                    b7 = D.b(p0.f5955c.g(j, b6));
                    i8 = b7 + i6;
                    break;
                case 17:
                    Object h7 = p0.f5955c.h(j, b6);
                    if (h7 != null) {
                        i12 = h7.hashCode();
                    }
                    i8 = (i8 * 53) + i12;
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
                    i6 = i8 * 53;
                    b7 = p0.f5955c.h(j, b6).hashCode();
                    i8 = b7 + i6;
                    break;
                case 50:
                    i6 = i8 * 53;
                    b7 = p0.f5955c.h(j, b6).hashCode();
                    i8 = b7 + i6;
                    break;
                case 51:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(Double.doubleToLongBits(((Double) p0.f5955c.h(j, b6)).doubleValue()));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = Float.floatToIntBits(((Float) p0.f5955c.h(j, b6)).floatValue());
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(z(j, b6));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(z(j, b6));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(z(j, b6));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (q(b6, i10, i9)) {
                        i7 = i8 * 53;
                        boolean booleanValue = ((Boolean) p0.f5955c.h(j, b6)).booleanValue();
                        Charset charset2 = D.f5836a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = ((String) p0.f5955c.h(j, b6)).hashCode();
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = p0.f5955c.h(j, b6).hashCode();
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = p0.f5955c.h(j, b6).hashCode();
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case RecognitionOptions.EAN_8 /* 64 */:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(z(j, b6));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = y(j, b6);
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = D.b(z(j, b6));
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (q(b6, i10, i9)) {
                        i6 = i8 * 53;
                        b7 = p0.f5955c.h(j, b6).hashCode();
                        i8 = b7 + i6;
                        break;
                    } else {
                        break;
                    }
            }
        }
        ((k0) this.f5866l).getClass();
        return b6.unknownFields.hashCode() + (i8 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.d0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.d0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.d0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.d0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r7, r12) == r5.c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.e(r7, r12)) == java.lang.Float.floatToIntBits(r5.e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.d(r7, r12)) == java.lang.Double.doubleToLongBits(r5.d(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.d0.l(r9.h(r7, r12), r9.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(B b6, B b7) {
        int[] iArr = this.f5856a;
        int length = iArr.length;
        int i6 = 0;
        while (true) {
            boolean z3 = true;
            if (i6 < length) {
                int L3 = L(i6);
                long j = L3 & 1048575;
                switch (K(L3)) {
                    case 0:
                        if (j(b6, b7, i6)) {
                            o0 o0Var = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 1:
                        if (j(b6, b7, i6)) {
                            o0 o0Var2 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 2:
                        if (j(b6, b7, i6)) {
                            o0 o0Var3 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 3:
                        if (j(b6, b7, i6)) {
                            o0 o0Var4 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 4:
                        if (j(b6, b7, i6)) {
                            o0 o0Var5 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 5:
                        if (j(b6, b7, i6)) {
                            o0 o0Var6 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (j(b6, b7, i6)) {
                            o0 o0Var7 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (j(b6, b7, i6)) {
                            o0 o0Var8 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 8:
                        if (j(b6, b7, i6)) {
                            o0 o0Var9 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 9:
                        if (j(b6, b7, i6)) {
                            o0 o0Var10 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 10:
                        if (j(b6, b7, i6)) {
                            o0 o0Var11 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 11:
                        if (j(b6, b7, i6)) {
                            o0 o0Var12 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 12:
                        if (j(b6, b7, i6)) {
                            o0 o0Var13 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 13:
                        if (j(b6, b7, i6)) {
                            o0 o0Var14 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 14:
                        if (j(b6, b7, i6)) {
                            o0 o0Var15 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 15:
                        if (j(b6, b7, i6)) {
                            o0 o0Var16 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (j(b6, b7, i6)) {
                            o0 o0Var17 = p0.f5955c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 17:
                        if (j(b6, b7, i6)) {
                            o0 o0Var18 = p0.f5955c;
                            break;
                        }
                        z3 = false;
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
                        o0 o0Var19 = p0.f5955c;
                        z3 = d0.l(o0Var19.h(j, b6), o0Var19.h(j, b7));
                        break;
                    case 50:
                        o0 o0Var20 = p0.f5955c;
                        z3 = d0.l(o0Var20.h(j, b6), o0Var20.h(j, b7));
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
                        o0 o0Var21 = p0.f5955c;
                        if (o0Var21.f(j6, b6) == o0Var21.f(j6, b7)) {
                            break;
                        }
                        z3 = false;
                        break;
                }
                if (z3) {
                    i6 += 3;
                }
            } else {
                k0 k0Var = (k0) this.f5866l;
                k0Var.getClass();
                j0 j0Var = b6.unknownFields;
                k0Var.getClass();
                if (j0Var.equals(b7.unknownFields)) {
                    return true;
                }
            }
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
    @Override // androidx.datastore.preferences.protobuf.c0
    public final void h(java.lang.Object r19, androidx.datastore.preferences.protobuf.C0689l r20, androidx.datastore.preferences.protobuf.C0693p r21) {
        /*
            Method dump skipped, instructions count: 1882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.T.h(java.lang.Object, androidx.datastore.preferences.protobuf.l, androidx.datastore.preferences.protobuf.p):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x004c. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.c0
    public final int i(B b6) {
        int i6;
        int i7;
        int i8;
        int i9;
        int k6;
        int i10;
        int k7;
        int i11;
        int i12;
        int h6;
        int g6;
        int i13;
        int a6;
        int c6;
        int i14;
        int size;
        int i15;
        int i16;
        int i17;
        int i18;
        int size2;
        int i19;
        int j;
        int i20;
        int i21;
        int i22;
        int h7;
        int j6;
        T t6 = this;
        B b7 = b6;
        Unsafe unsafe = f5855o;
        int i23 = 1048575;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (true) {
            int[] iArr = t6.f5856a;
            if (i24 < iArr.length) {
                int L3 = t6.L(i24);
                int K6 = K(L3);
                int i27 = iArr[i24];
                int i28 = iArr[i24 + 2];
                int i29 = i28 & 1048575;
                if (K6 <= 17) {
                    if (i29 != i23) {
                        if (i29 == 1048575) {
                            i25 = 0;
                        } else {
                            i25 = unsafe.getInt(b7, i29);
                        }
                        i23 = i29;
                    }
                    i6 = 1 << (i28 >>> 20);
                } else {
                    i6 = 0;
                }
                long j7 = L3 & 1048575;
                if (K6 >= EnumC0699w.DOUBLE_LIST_PACKED.a()) {
                    EnumC0699w.SINT64_LIST_PACKED.a();
                }
                switch (K6) {
                    case 0:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i7 = C0691n.i(i27);
                            c6 = i7 + 8;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i8 = C0691n.i(i27);
                            i12 = i8 + 4;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case 2:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            long j8 = unsafe.getLong(b7, j7);
                            i9 = C0691n.i(i27);
                            k6 = C0691n.k(j8);
                            i26 += k6 + i9;
                        }
                        t6 = this;
                        break;
                    case 3:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            long j9 = unsafe.getLong(b7, j7);
                            i9 = C0691n.i(i27);
                            k6 = C0691n.k(j9);
                            i26 += k6 + i9;
                        }
                        t6 = this;
                        break;
                    case 4:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            int i30 = unsafe.getInt(b7, j7);
                            i10 = C0691n.i(i27);
                            k7 = C0691n.k(i30);
                            g6 = k7 + i10;
                            i26 += g6;
                        }
                        t6 = this;
                        break;
                    case 5:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i11 = C0691n.i(i27);
                            i12 = i11 + 8;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i8 = C0691n.i(i27);
                            i12 = i8 + 4;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i12 = C0691n.i(i27) + 1;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case 8:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            Object object = unsafe.getObject(b7, j7);
                            if (object instanceof C0684g) {
                                h6 = C0691n.g(i27, (C0684g) object);
                            } else {
                                h6 = C0691n.h((String) object) + C0691n.i(i27);
                            }
                            i26 = h6 + i26;
                        }
                        t6 = this;
                        break;
                    case 9:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            Object object2 = unsafe.getObject(b7, j7);
                            c0 m6 = t6.m(i24);
                            Class cls = d0.f5890a;
                            int i31 = C0691n.i(i27);
                            int a7 = ((AbstractC0678a) object2).a(m6);
                            i26 += C0691n.j(a7) + a7 + i31;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            g6 = C0691n.g(i27, (C0684g) unsafe.getObject(b7, j7));
                            i26 += g6;
                        }
                        t6 = this;
                        break;
                    case 11:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            int i32 = unsafe.getInt(b7, j7);
                            i10 = C0691n.i(i27);
                            k7 = C0691n.j(i32);
                            g6 = k7 + i10;
                            i26 += g6;
                        }
                        t6 = this;
                        break;
                    case 12:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            int i33 = unsafe.getInt(b7, j7);
                            i10 = C0691n.i(i27);
                            k7 = C0691n.k(i33);
                            g6 = k7 + i10;
                            i26 += g6;
                        }
                        t6 = this;
                        break;
                    case 13:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i8 = C0691n.i(i27);
                            i12 = i8 + 4;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case 14:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            i11 = C0691n.i(i27);
                            i12 = i11 + 8;
                            i26 += i12;
                        }
                        t6 = this;
                        b7 = b6;
                        break;
                    case 15:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            int i34 = unsafe.getInt(b7, j7);
                            i10 = C0691n.i(i27);
                            k7 = C0691n.j((i34 >> 31) ^ (i34 << 1));
                            g6 = k7 + i10;
                            i26 += g6;
                        }
                        t6 = this;
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            long j10 = unsafe.getLong(b7, j7);
                            i9 = C0691n.i(i27);
                            k6 = C0691n.k((j10 << 1) ^ (j10 >> 63));
                            i26 += k6 + i9;
                        }
                        t6 = this;
                        break;
                    case 17:
                        if (t6.o(b7, i24, i23, i25, i6)) {
                            AbstractC0678a abstractC0678a = (AbstractC0678a) unsafe.getObject(b7, j7);
                            c0 m7 = t6.m(i24);
                            i13 = C0691n.i(i27) * 2;
                            a6 = abstractC0678a.a(m7);
                            c6 = a6 + i13;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c6 = d0.c(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case 19:
                        c6 = d0.b(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(b7, j7);
                        Class cls2 = d0.f5890a;
                        if (list.size() != 0) {
                            i14 = (C0691n.i(i27) * list.size()) + d0.e(list);
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 21:
                        List list2 = (List) unsafe.getObject(b7, j7);
                        Class cls3 = d0.f5890a;
                        size = list2.size();
                        if (size != 0) {
                            i15 = d0.i(list2);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 22:
                        List list3 = (List) unsafe.getObject(b7, j7);
                        Class cls4 = d0.f5890a;
                        size = list3.size();
                        if (size != 0) {
                            i15 = d0.d(list3);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 23:
                        c6 = d0.c(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case 24:
                        c6 = d0.b(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case 25:
                        List list4 = (List) unsafe.getObject(b7, j7);
                        Class cls5 = d0.f5890a;
                        int size3 = list4.size();
                        if (size3 == 0) {
                            i17 = 0;
                        } else {
                            i17 = (C0691n.i(i27) + 1) * size3;
                        }
                        i26 += i17;
                        break;
                    case 26:
                        List list5 = (List) unsafe.getObject(b7, j7);
                        Class cls6 = d0.f5890a;
                        int size4 = list5.size();
                        if (size4 != 0) {
                            i14 = C0691n.i(i27) * size4;
                            for (int i35 = 0; i35 < size4; i35++) {
                                Object obj = list5.get(i35);
                                if (obj instanceof C0684g) {
                                    int size5 = ((C0684g) obj).size();
                                    i14 = C0691n.j(size5) + size5 + i14;
                                } else {
                                    i14 = C0691n.h((String) obj) + i14;
                                }
                            }
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 27:
                        List list6 = (List) unsafe.getObject(b7, j7);
                        c0 m8 = t6.m(i24);
                        Class cls7 = d0.f5890a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            i18 = C0691n.i(i27) * size6;
                            for (int i36 = 0; i36 < size6; i36++) {
                                int a8 = ((AbstractC0678a) list6.get(i36)).a(m8);
                                i18 += C0691n.j(a8) + a8;
                            }
                            i26 += i18;
                            break;
                        }
                        i18 = 0;
                        i26 += i18;
                    case 28:
                        List list7 = (List) unsafe.getObject(b7, j7);
                        Class cls8 = d0.f5890a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            i14 = C0691n.i(i27) * size7;
                            for (int i37 = 0; i37 < list7.size(); i37++) {
                                int size8 = ((C0684g) list7.get(i37)).size();
                                i14 += C0691n.j(size8) + size8;
                            }
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 29:
                        List list8 = (List) unsafe.getObject(b7, j7);
                        Class cls9 = d0.f5890a;
                        size = list8.size();
                        if (size != 0) {
                            i15 = d0.h(list8);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 30:
                        List list9 = (List) unsafe.getObject(b7, j7);
                        Class cls10 = d0.f5890a;
                        size = list9.size();
                        if (size != 0) {
                            i15 = d0.a(list9);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 31:
                        c6 = d0.b(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        c6 = d0.c(i27, (List) unsafe.getObject(b7, j7));
                        i26 += c6;
                        break;
                    case 33:
                        List list10 = (List) unsafe.getObject(b7, j7);
                        Class cls11 = d0.f5890a;
                        size = list10.size();
                        if (size != 0) {
                            i15 = d0.f(list10);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 34:
                        List list11 = (List) unsafe.getObject(b7, j7);
                        Class cls12 = d0.f5890a;
                        size = list11.size();
                        if (size != 0) {
                            i15 = d0.g(list11);
                            i16 = C0691n.i(i27);
                            i14 = (i16 * size) + i15;
                            i26 += i14;
                            break;
                        }
                        i14 = 0;
                        i26 += i14;
                    case 35:
                        List list12 = (List) unsafe.getObject(b7, j7);
                        Class cls13 = d0.f5890a;
                        size2 = list12.size() * 8;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        List list13 = (List) unsafe.getObject(b7, j7);
                        Class cls14 = d0.f5890a;
                        size2 = list13.size() * 4;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = d0.e((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = d0.i((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = d0.d((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        List list14 = (List) unsafe.getObject(b7, j7);
                        Class cls15 = d0.f5890a;
                        size2 = list14.size() * 8;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        List list15 = (List) unsafe.getObject(b7, j7);
                        Class cls16 = d0.f5890a;
                        size2 = list15.size() * 4;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list16 = (List) unsafe.getObject(b7, j7);
                        Class cls17 = d0.f5890a;
                        size2 = list16.size();
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = d0.h((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = d0.a((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        List list17 = (List) unsafe.getObject(b7, j7);
                        Class cls18 = d0.f5890a;
                        size2 = list17.size() * 4;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        List list18 = (List) unsafe.getObject(b7, j7);
                        Class cls19 = d0.f5890a;
                        size2 = list18.size() * 8;
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = d0.f((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = d0.g((List) unsafe.getObject(b7, j7));
                        if (size2 > 0) {
                            i19 = C0691n.i(i27);
                            j = C0691n.j(size2);
                            i20 = j + i19;
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list19 = (List) unsafe.getObject(b7, j7);
                        c0 m9 = t6.m(i24);
                        Class cls20 = d0.f5890a;
                        int size9 = list19.size();
                        if (size9 == 0) {
                            i21 = 0;
                        } else {
                            i21 = 0;
                            for (int i38 = 0; i38 < size9; i38++) {
                                i21 += ((AbstractC0678a) list19.get(i38)).a(m9) + (C0691n.i(i27) * 2);
                            }
                        }
                        i26 += i21;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(b7, j7);
                        Object obj2 = t6.f5857b[(i24 / 3) * 2];
                        t6.f5867m.getClass();
                        N n6 = (N) object3;
                        M m10 = (M) obj2;
                        if (!n6.isEmpty()) {
                            i18 = 0;
                            for (Map.Entry entry : n6.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                m10.getClass();
                                int i39 = C0691n.i(i27);
                                int a9 = M.a(m10.f5848a, key, value);
                                i18 += C0691n.j(a9) + a9 + i39;
                            }
                            i26 += i18;
                            break;
                        }
                        i18 = 0;
                        i26 += i18;
                    case 51:
                        if (t6.q(b7, i27, i24)) {
                            i7 = C0691n.i(i27);
                            c6 = i7 + 8;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (t6.q(b7, i27, i24)) {
                            i22 = C0691n.i(i27);
                            c6 = i22 + 4;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (t6.q(b7, i27, i24)) {
                            long z3 = z(j7, b7);
                            size2 = C0691n.i(i27);
                            i20 = C0691n.k(z3);
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (t6.q(b7, i27, i24)) {
                            long z4 = z(j7, b7);
                            size2 = C0691n.i(i27);
                            i20 = C0691n.k(z4);
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (t6.q(b7, i27, i24)) {
                            int y2 = y(j7, b7);
                            i13 = C0691n.i(i27);
                            a6 = C0691n.k(y2);
                            c6 = a6 + i13;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (t6.q(b7, i27, i24)) {
                            i7 = C0691n.i(i27);
                            c6 = i7 + 8;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (t6.q(b7, i27, i24)) {
                            i22 = C0691n.i(i27);
                            c6 = i22 + 4;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (t6.q(b7, i27, i24)) {
                            c6 = C0691n.i(i27) + 1;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (t6.q(b7, i27, i24)) {
                            Object object4 = unsafe.getObject(b7, j7);
                            if (object4 instanceof C0684g) {
                                h7 = C0691n.g(i27, (C0684g) object4);
                            } else {
                                h7 = C0691n.h((String) object4) + C0691n.i(i27);
                            }
                            i26 = h7 + i26;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (t6.q(b7, i27, i24)) {
                            Object object5 = unsafe.getObject(b7, j7);
                            c0 m11 = t6.m(i24);
                            Class cls21 = d0.f5890a;
                            int i40 = C0691n.i(i27);
                            int a10 = ((AbstractC0678a) object5).a(m11);
                            j6 = C0691n.j(a10) + a10 + i40;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (t6.q(b7, i27, i24)) {
                            c6 = C0691n.g(i27, (C0684g) unsafe.getObject(b7, j7));
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (t6.q(b7, i27, i24)) {
                            int y6 = y(j7, b7);
                            i13 = C0691n.i(i27);
                            a6 = C0691n.j(y6);
                            c6 = a6 + i13;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (t6.q(b7, i27, i24)) {
                            int y7 = y(j7, b7);
                            i13 = C0691n.i(i27);
                            a6 = C0691n.k(y7);
                            c6 = a6 + i13;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (t6.q(b7, i27, i24)) {
                            i22 = C0691n.i(i27);
                            c6 = i22 + 4;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (t6.q(b7, i27, i24)) {
                            i7 = C0691n.i(i27);
                            c6 = i7 + 8;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (t6.q(b7, i27, i24)) {
                            int y8 = y(j7, b7);
                            i13 = C0691n.i(i27);
                            a6 = C0691n.j((y8 >> 31) ^ (y8 << 1));
                            c6 = a6 + i13;
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (t6.q(b7, i27, i24)) {
                            long z6 = z(j7, b7);
                            size2 = C0691n.i(i27);
                            i20 = C0691n.k((z6 << 1) ^ (z6 >> 63));
                            j6 = i20 + size2;
                            i26 += j6;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (t6.q(b7, i27, i24)) {
                            c6 = ((AbstractC0678a) unsafe.getObject(b7, j7)).a(t6.m(i24)) + (C0691n.i(i27) * 2);
                            i26 += c6;
                            break;
                        } else {
                            break;
                        }
                }
                i24 += 3;
            } else {
                ((k0) t6.f5866l).getClass();
                return b7.unknownFields.b() + i26;
            }
        }
    }

    public final boolean j(B b6, B b7, int i6) {
        if (n(i6, b6) == n(i6, b7)) {
            return true;
        }
        return false;
    }

    public final void k(Object obj, int i6, Object obj2) {
        int i7 = this.f5856a[i6];
        if (p0.f5955c.h(L(i6) & 1048575, obj) == null) {
            return;
        }
        l(i6);
    }

    public final void l(int i6) {
        if (this.f5857b[((i6 / 3) * 2) + 1] == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public final c0 m(int i6) {
        int i7 = (i6 / 3) * 2;
        Object[] objArr = this.f5857b;
        c0 c0Var = (c0) objArr[i7];
        if (c0Var != null) {
            return c0Var;
        }
        c0 a6 = Z.f5873c.a((Class) objArr[i7 + 1]);
        objArr[i7] = a6;
        return a6;
    }

    public final boolean n(int i6, Object obj) {
        int i7 = this.f5856a[i6 + 2];
        long j = i7 & 1048575;
        if (j == 1048575) {
            int L3 = L(i6);
            long j6 = L3 & 1048575;
            switch (K(L3)) {
                case 0:
                    if (Double.doubleToRawLongBits(p0.f5955c.d(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(p0.f5955c.e(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (p0.f5955c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (p0.f5955c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (p0.f5955c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return p0.f5955c.c(j6, obj);
                case 8:
                    Object h6 = p0.f5955c.h(j6, obj);
                    if (h6 instanceof String) {
                        return !((String) h6).isEmpty();
                    }
                    if (h6 instanceof C0684g) {
                        return !C0684g.f5905M.equals(h6);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (p0.f5955c.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C0684g.f5905M.equals(p0.f5955c.h(j6, obj));
                case 11:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (p0.f5955c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (p0.f5955c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    if (p0.f5955c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (p0.f5955c.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & p0.f5955c.f(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean o(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return n(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q(Object obj, int i6, int i7) {
        if (p0.f5955c.f(this.f5856a[i7 + 2] & 1048575, obj) == i6) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        r0.j(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i6, Object obj2, C0693p c0693p, C0689l c0689l) {
        long L3 = L(i6) & 1048575;
        Object h6 = p0.f5955c.h(L3, obj);
        O o6 = this.f5867m;
        if (h6 == null) {
            o6.getClass();
            h6 = N.f5849L.b();
            p0.o(L3, obj, h6);
        } else {
            o6.getClass();
            if (!((N) h6).f5850H) {
                N b6 = N.f5849L.b();
                O.a(b6, h6);
                p0.o(L3, obj, b6);
                h6 = b6;
            }
        }
        o6.getClass();
        N n6 = (N) h6;
        L l4 = ((M) obj2).f5848a;
        c0689l.w(2);
        AbstractC0687j abstractC0687j = c0689l.f5937a;
        int l6 = abstractC0687j.l(abstractC0687j.D());
        Object obj3 = l4.f5847c;
        Object obj4 = "";
        Object obj5 = obj3;
        while (true) {
            try {
                int a6 = c0689l.a();
                if (a6 == Integer.MAX_VALUE || abstractC0687j.g()) {
                    break;
                }
                if (a6 != 1) {
                    if (a6 != 2) {
                        try {
                            if (!c0689l.x()) {
                                throw new IOException("Unable to parse map entry.");
                                break;
                            }
                        } catch (E.a unused) {
                            if (!c0689l.x()) {
                                throw new IOException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        obj5 = c0689l.i(l4.f5846b, obj3.getClass(), c0693p);
                    }
                } else {
                    obj4 = c0689l.i(l4.f5845a, null, null);
                }
            } catch (Throwable th) {
                abstractC0687j.j(l6);
                throw th;
            }
        }
    }

    public final void s(Object obj, int i6, Object obj2) {
        if (!n(i6, obj2)) {
            return;
        }
        long L3 = L(i6) & 1048575;
        Unsafe unsafe = f5855o;
        Object object = unsafe.getObject(obj2, L3);
        if (object != null) {
            c0 m6 = m(i6);
            if (!n(i6, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, L3, object);
                } else {
                    B d6 = m6.d();
                    m6.a(d6, object);
                    unsafe.putObject(obj, L3, d6);
                }
                G(i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, L3);
            if (!p(object2)) {
                B d7 = m6.d();
                m6.a(d7, object2);
                unsafe.putObject(obj, L3, d7);
                object2 = d7;
            }
            m6.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f5856a[i6] + " is present but null: " + obj2);
    }

    public final void t(Object obj, int i6, Object obj2) {
        int[] iArr = this.f5856a;
        int i7 = iArr[i6];
        if (!q(obj2, i7, i6)) {
            return;
        }
        long L3 = L(i6) & 1048575;
        Unsafe unsafe = f5855o;
        Object object = unsafe.getObject(obj2, L3);
        if (object != null) {
            c0 m6 = m(i6);
            if (!q(obj, i7, i6)) {
                if (!p(object)) {
                    unsafe.putObject(obj, L3, object);
                } else {
                    B d6 = m6.d();
                    m6.a(d6, object);
                    unsafe.putObject(obj, L3, d6);
                }
                H(obj, i7, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, L3);
            if (!p(object2)) {
                B d7 = m6.d();
                m6.a(d7, object2);
                unsafe.putObject(obj, L3, d7);
                object2 = d7;
            }
            m6.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2);
    }

    public final Object u(int i6, Object obj) {
        c0 m6 = m(i6);
        long L3 = L(i6) & 1048575;
        if (!n(i6, obj)) {
            return m6.d();
        }
        Object object = f5855o.getObject(obj, L3);
        if (p(object)) {
            return object;
        }
        B d6 = m6.d();
        if (object != null) {
            m6.a(d6, object);
        }
        return d6;
    }

    public final Object v(Object obj, int i6, int i7) {
        c0 m6 = m(i7);
        if (!q(obj, i6, i7)) {
            return m6.d();
        }
        Object object = f5855o.getObject(obj, L(i7) & 1048575);
        if (p(object)) {
            return object;
        }
        B d6 = m6.d();
        if (object != null) {
            m6.a(d6, object);
        }
        return d6;
    }
}
