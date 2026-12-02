package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import O2.AbstractC0340s6;
import androidx.datastore.preferences.protobuf.AbstractC0687j;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.crypto.tink.shaded.protobuf.G;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X implements h0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f6980o = new int[0];

    /* renamed from: p, reason: collision with root package name */
    public static final Unsafe f6981p = u0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f6982a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f6983b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6984c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6985d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0873a f6986e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6987f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6988g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f6989h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6990i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final Z f6991k;

    /* renamed from: l, reason: collision with root package name */
    public final M f6992l;

    /* renamed from: m, reason: collision with root package name */
    public final k0 f6993m;

    /* renamed from: n, reason: collision with root package name */
    public final S f6994n;

    public X(int[] iArr, Object[] objArr, int i6, int i7, AbstractC0873a abstractC0873a, boolean z3, int[] iArr2, int i8, int i9, Z z4, M m6, k0 k0Var, C0889q c0889q, S s6) {
        this.f6982a = iArr;
        this.f6983b = objArr;
        this.f6984c = i6;
        this.f6985d = i7;
        this.f6987f = abstractC0873a instanceof A;
        this.f6988g = z3;
        this.f6989h = iArr2;
        this.f6990i = i8;
        this.j = i9;
        this.f6991k = z4;
        this.f6992l = m6;
        this.f6993m = k0Var;
        this.f6986e = abstractC0873a;
        this.f6994n = s6;
    }

    public static X B(g0 g0Var, Z z3, M m6, k0 k0Var, C0889q c0889q, S s6) {
        if (g0Var instanceof g0) {
            return C(g0Var, z3, m6, k0Var, c0889q, s6);
        }
        g0Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X C(g0 g0Var, Z z3, M m6, k0 k0Var, C0889q c0889q, S s6) {
        d0 d0Var;
        boolean z4;
        int i6;
        int charAt;
        int charAt2;
        int charAt3;
        int charAt4;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        char charAt5;
        int i11;
        char charAt6;
        int i12;
        char charAt7;
        int i13;
        char charAt8;
        int i14;
        char charAt9;
        int i15;
        char charAt10;
        int i16;
        char charAt11;
        int i17;
        char charAt12;
        int i18;
        int i19;
        int i20;
        int objectFieldOffset;
        int i21;
        int i22;
        int i23;
        Field P6;
        char charAt13;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field P7;
        Object obj2;
        Field P8;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        int i30;
        char charAt16;
        int i31;
        char charAt17;
        if ((g0Var.f7016d & 1) == 1) {
            d0Var = d0.PROTO2;
        } else {
            d0Var = d0.PROTO3;
        }
        if (d0Var == d0.PROTO3) {
            z4 = true;
        } else {
            z4 = false;
        }
        String str = g0Var.f7014b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i6 = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i6;
            }
        } else {
            i6 = 1;
        }
        int i33 = i6 + 1;
        int charAt18 = str.charAt(i6);
        if (charAt18 >= 55296) {
            int i34 = charAt18 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                charAt17 = str.charAt(i33);
                if (charAt17 < 55296) {
                    break;
                }
                i34 |= (charAt17 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            charAt18 = i34 | (charAt17 << i35);
            i33 = i31;
        }
        if (charAt18 == 0) {
            i9 = 0;
            charAt = 0;
            charAt2 = 0;
            charAt3 = 0;
            i7 = 0;
            charAt4 = 0;
            iArr = f6980o;
            i8 = 0;
        } else {
            int i36 = i33 + 1;
            int charAt19 = str.charAt(i33);
            if (charAt19 >= 55296) {
                int i37 = charAt19 & 8191;
                int i38 = 13;
                while (true) {
                    i17 = i36 + 1;
                    charAt12 = str.charAt(i36);
                    if (charAt12 < 55296) {
                        break;
                    }
                    i37 |= (charAt12 & 8191) << i38;
                    i38 += 13;
                    i36 = i17;
                }
                charAt19 = i37 | (charAt12 << i38);
                i36 = i17;
            }
            int i39 = i36 + 1;
            int charAt20 = str.charAt(i36);
            if (charAt20 >= 55296) {
                int i40 = charAt20 & 8191;
                int i41 = 13;
                while (true) {
                    i16 = i39 + 1;
                    charAt11 = str.charAt(i39);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i40 |= (charAt11 & 8191) << i41;
                    i41 += 13;
                    i39 = i16;
                }
                charAt20 = i40 | (charAt11 << i41);
                i39 = i16;
            }
            int i42 = i39 + 1;
            charAt = str.charAt(i39);
            if (charAt >= 55296) {
                int i43 = charAt & 8191;
                int i44 = 13;
                while (true) {
                    i15 = i42 + 1;
                    charAt10 = str.charAt(i42);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i43 |= (charAt10 & 8191) << i44;
                    i44 += 13;
                    i42 = i15;
                }
                charAt = i43 | (charAt10 << i44);
                i42 = i15;
            }
            int i45 = i42 + 1;
            charAt2 = str.charAt(i42);
            if (charAt2 >= 55296) {
                int i46 = charAt2 & 8191;
                int i47 = 13;
                while (true) {
                    i14 = i45 + 1;
                    charAt9 = str.charAt(i45);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i46 |= (charAt9 & 8191) << i47;
                    i47 += 13;
                    i45 = i14;
                }
                charAt2 = i46 | (charAt9 << i47);
                i45 = i14;
            }
            int i48 = i45 + 1;
            int charAt21 = str.charAt(i45);
            if (charAt21 >= 55296) {
                int i49 = charAt21 & 8191;
                int i50 = 13;
                while (true) {
                    i13 = i48 + 1;
                    charAt8 = str.charAt(i48);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i49 |= (charAt8 & 8191) << i50;
                    i50 += 13;
                    i48 = i13;
                }
                charAt21 = i49 | (charAt8 << i50);
                i48 = i13;
            }
            int i51 = i48 + 1;
            charAt3 = str.charAt(i48);
            if (charAt3 >= 55296) {
                int i52 = charAt3 & 8191;
                int i53 = 13;
                while (true) {
                    i12 = i51 + 1;
                    charAt7 = str.charAt(i51);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i52 |= (charAt7 & 8191) << i53;
                    i53 += 13;
                    i51 = i12;
                }
                charAt3 = i52 | (charAt7 << i53);
                i51 = i12;
            }
            int i54 = i51 + 1;
            int charAt22 = str.charAt(i51);
            if (charAt22 >= 55296) {
                int i55 = charAt22 & 8191;
                int i56 = 13;
                while (true) {
                    i11 = i54 + 1;
                    charAt6 = str.charAt(i54);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i55 |= (charAt6 & 8191) << i56;
                    i56 += 13;
                    i54 = i11;
                }
                charAt22 = i55 | (charAt6 << i56);
                i54 = i11;
            }
            int i57 = i54 + 1;
            charAt4 = str.charAt(i54);
            if (charAt4 >= 55296) {
                int i58 = charAt4 & 8191;
                int i59 = i57;
                int i60 = 13;
                while (true) {
                    i10 = i59 + 1;
                    charAt5 = str.charAt(i59);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i58 |= (charAt5 & 8191) << i60;
                    i60 += 13;
                    i59 = i10;
                }
                charAt4 = i58 | (charAt5 << i60);
                i57 = i10;
            }
            int[] iArr2 = new int[charAt4 + charAt3 + charAt22];
            i7 = (charAt19 * 2) + charAt20;
            i8 = charAt21;
            iArr = iArr2;
            i9 = charAt19;
            i33 = i57;
        }
        Unsafe unsafe = f6981p;
        Object[] objArr = g0Var.f7015c;
        Class<?> cls = g0Var.f7013a.getClass();
        int i61 = i9;
        int[] iArr3 = new int[i8 * 3];
        Object[] objArr2 = new Object[i8 * 2];
        int i62 = charAt3 + charAt4;
        int i63 = i62;
        int i64 = charAt4;
        int i65 = 0;
        int i66 = 0;
        while (i33 < length) {
            int i67 = i33 + 1;
            int charAt23 = str.charAt(i33);
            int[] iArr4 = iArr3;
            if (charAt23 >= 55296) {
                int i68 = charAt23 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    charAt16 = str.charAt(i69);
                    i18 = length;
                    if (charAt16 < 55296) {
                        break;
                    }
                    i68 |= (charAt16 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                    length = i18;
                }
                charAt23 = i68 | (charAt16 << i70);
                i19 = i30;
            } else {
                i18 = length;
                i19 = i67;
            }
            int i71 = i19 + 1;
            int charAt24 = str.charAt(i19);
            if (charAt24 >= 55296) {
                int i72 = charAt24 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i28 = i73 + 1;
                    charAt15 = str.charAt(i73);
                    i29 = i72;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i72 = i29 | ((charAt15 & 8191) << i74);
                    i74 += 13;
                    i73 = i28;
                }
                charAt24 = i29 | (charAt15 << i74);
                i20 = i28;
            } else {
                i20 = i71;
            }
            int i75 = charAt23;
            int i76 = charAt24 & 255;
            Object[] objArr3 = objArr2;
            if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            Object[] objArr4 = objArr;
            if (i76 >= 51) {
                int i77 = i20 + 1;
                int charAt25 = str.charAt(i20);
                char c6 = 55296;
                if (charAt25 >= 55296) {
                    int i78 = charAt25 & 8191;
                    int i79 = 13;
                    while (true) {
                        i27 = i77 + 1;
                        charAt14 = str.charAt(i77);
                        if (charAt14 < c6) {
                            break;
                        }
                        i78 |= (charAt14 & 8191) << i79;
                        i79 += 13;
                        i77 = i27;
                        c6 = 55296;
                    }
                    charAt25 = i78 | (charAt14 << i79);
                    i77 = i27;
                }
                int i80 = i76 - 51;
                int i81 = charAt25;
                if (i80 != 9 && i80 != 17) {
                    if (i80 == 12 && !z4) {
                        i26 = i7 + 1;
                        objArr3[((i66 / 3) * 2) + 1] = objArr4[i7];
                    }
                    int i82 = i81 * 2;
                    obj = objArr4[i82];
                    if (!(obj instanceof Field)) {
                        P7 = (Field) obj;
                    } else {
                        P7 = P(cls, (String) obj);
                        objArr4[i82] = P7;
                    }
                    int i83 = i77;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(P7);
                    int i84 = i82 + 1;
                    obj2 = objArr4[i84];
                    if (!(obj2 instanceof Field)) {
                        P8 = (Field) obj2;
                    } else {
                        P8 = P(cls, (String) obj2);
                        objArr4[i84] = P8;
                    }
                    i22 = i83;
                    objectFieldOffset = objectFieldOffset2;
                    i21 = (int) unsafe.objectFieldOffset(P8);
                    i23 = 0;
                } else {
                    i26 = i7 + 1;
                    objArr3[((i66 / 3) * 2) + 1] = objArr4[i7];
                }
                i7 = i26;
                int i822 = i81 * 2;
                obj = objArr4[i822];
                if (!(obj instanceof Field)) {
                }
                int i832 = i77;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(P7);
                int i842 = i822 + 1;
                obj2 = objArr4[i842];
                if (!(obj2 instanceof Field)) {
                }
                i22 = i832;
                objectFieldOffset = objectFieldOffset22;
                i21 = (int) unsafe.objectFieldOffset(P8);
                i23 = 0;
            } else {
                int i85 = i7 + 1;
                Field P9 = P(cls, (String) objArr4[i7]);
                if (i76 != 9 && i76 != 17) {
                    if (i76 != 27 && i76 != 49) {
                        if (i76 != 12 && i76 != 30 && i76 != 44) {
                            if (i76 == 50) {
                                int i86 = i64 + 1;
                                iArr[i64] = i66;
                                int i87 = (i66 / 3) * 2;
                                int i88 = i7 + 2;
                                objArr3[i87] = objArr4[i85];
                                if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                                    objArr3[i87 + 1] = objArr4[i88];
                                    i7 += 3;
                                } else {
                                    i7 = i88;
                                }
                                i64 = i86;
                            }
                        } else if (!z4) {
                            i7 += 2;
                            objArr3[((i66 / 3) * 2) + 1] = objArr4[i85];
                        }
                    } else {
                        i7 += 2;
                        objArr3[((i66 / 3) * 2) + 1] = objArr4[i85];
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(P9);
                    if ((charAt24 & RecognitionOptions.AZTEC) != 4096 && i76 <= 17) {
                        int i89 = i20 + 1;
                        int charAt26 = str.charAt(i20);
                        if (charAt26 >= 55296) {
                            int i90 = charAt26 & 8191;
                            int i91 = 13;
                            while (true) {
                                i22 = i89 + 1;
                                charAt13 = str.charAt(i89);
                                if (charAt13 < 55296) {
                                    break;
                                }
                                i90 |= (charAt13 & 8191) << i91;
                                i91 += 13;
                                i89 = i22;
                            }
                            charAt26 = i90 | (charAt13 << i91);
                        } else {
                            i22 = i89;
                        }
                        int i92 = (charAt26 / 32) + (i61 * 2);
                        Object obj3 = objArr4[i92];
                        if (obj3 instanceof Field) {
                            P6 = (Field) obj3;
                        } else {
                            P6 = P(cls, (String) obj3);
                            objArr4[i92] = P6;
                        }
                        i21 = (int) unsafe.objectFieldOffset(P6);
                        i23 = charAt26 % 32;
                    } else {
                        i21 = 1048575;
                        i22 = i20;
                        i23 = 0;
                    }
                    if (i76 >= 18 && i76 <= 49) {
                        iArr[i63] = objectFieldOffset;
                        i63++;
                    }
                } else {
                    objArr3[((i66 / 3) * 2) + 1] = P9.getType();
                }
                i7 = i85;
                objectFieldOffset = (int) unsafe.objectFieldOffset(P9);
                if ((charAt24 & RecognitionOptions.AZTEC) != 4096) {
                }
                i21 = 1048575;
                i22 = i20;
                i23 = 0;
                if (i76 >= 18) {
                    iArr[i63] = objectFieldOffset;
                    i63++;
                }
            }
            int i93 = i66 + 1;
            iArr4[i66] = i75;
            int i94 = i66 + 2;
            String str2 = str;
            if ((charAt24 & RecognitionOptions.UPC_A) != 0) {
                i24 = 536870912;
            } else {
                i24 = 0;
            }
            if ((charAt24 & RecognitionOptions.QR_CODE) != 0) {
                i25 = 268435456;
            } else {
                i25 = 0;
            }
            iArr4[i93] = i24 | i25 | (i76 << 20) | objectFieldOffset;
            i66 += 3;
            iArr4[i94] = (i23 << 20) | i21;
            str = str2;
            iArr3 = iArr4;
            objArr2 = objArr3;
            length = i18;
            i33 = i22;
            objArr = objArr4;
        }
        return new X(iArr3, objArr2, charAt, charAt2, g0Var.f7013a, z4, iArr, charAt4, i62, z3, m6, k0Var, c0889q, s6);
    }

    public static long D(int i6) {
        return i6 & 1048575;
    }

    public static int E(long j, Object obj) {
        return ((Integer) u0.f7068c.i(j, obj)).intValue();
    }

    public static long F(long j, Object obj) {
        return ((Long) u0.f7068c.i(j, obj)).longValue();
    }

    public static Field P(Class cls, String str) {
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

    public static int V(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    public static void Y(int i6, Object obj, P p6) {
        if (obj instanceof String) {
            String str = (String) obj;
            C0884l c0884l = (C0884l) p6.f6974a;
            c0884l.r(i6, 2);
            int i7 = c0884l.f7046c;
            byte[] bArr = c0884l.f7045b;
            int i8 = c0884l.f7047d;
            try {
                int i9 = C0884l.i(str.length() * 3);
                int i10 = C0884l.i(str.length());
                if (i10 == i9) {
                    int i11 = i8 + i10;
                    c0884l.f7047d = i11;
                    int b6 = x0.f7078a.b(str, bArr, i11, i7 - i11);
                    c0884l.f7047d = i8;
                    c0884l.s((b6 - i8) - i10);
                    c0884l.f7047d = b6;
                    return;
                }
                c0884l.s(x0.b(str));
                int i12 = c0884l.f7047d;
                c0884l.f7047d = x0.f7078a.b(str, bArr, i12, i7 - i12);
                return;
            } catch (w0 e5) {
                c0884l.f7047d = i8;
                C0884l.f7042e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                byte[] bytes = str.getBytes(F.f6965a);
                try {
                    c0884l.s(bytes.length);
                    c0884l.l(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e6) {
                    throw new C0885m(e6);
                }
            } catch (IndexOutOfBoundsException e7) {
                throw new C0885m(e7);
            }
        }
        p6.b(i6, (AbstractC0880h) obj);
    }

    public static void l(Object obj) {
        if (t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof A) {
            return ((A) obj).n();
        }
        return true;
    }

    public static List v(A a6, long j) {
        return (List) u0.f7068c.i(j, a6);
    }

    public final Object A(Object obj, int i6, int i7) {
        h0 p6 = p(i7);
        if (!u(obj, i6, i7)) {
            return p6.d();
        }
        Object object = f6981p.getObject(obj, W(i7) & 1048575);
        if (t(object)) {
            return object;
        }
        Object d6 = p6.d();
        if (object != null) {
            p6.a(d6, object);
        }
        return d6;
    }

    public final void G(int i6, long j, Object obj) {
        Unsafe unsafe = f6981p;
        Object o6 = o(i6);
        Object object = unsafe.getObject(obj, j);
        this.f6994n.getClass();
        if (!((Q) object).f6976H) {
            Q c6 = Q.f6975L.c();
            S.b(c6, object);
            unsafe.putObject(obj, j, c6);
        }
        AbstractC0025m0.x(o6);
        throw null;
    }

    public final int H(Object obj, byte[] bArr, int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j, int i13, com.google.android.gms.internal.auth.D d6) {
        int i14;
        Unsafe unsafe = f6981p;
        long j6 = this.f6982a[i13 + 2] & 1048575;
        switch (i12) {
            case 51:
                if (i10 != 1) {
                    return i6;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(AbstractC0340s6.c(bArr, i6))));
                int i15 = i6 + 8;
                unsafe.putInt(obj, j6, i9);
                return i15;
            case 52:
                if (i10 != 5) {
                    return i6;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(AbstractC0340s6.b(bArr, i6))));
                int i16 = i6 + 4;
                unsafe.putInt(obj, j6, i9);
                return i16;
            case 53:
            case 54:
                if (i10 != 0) {
                    return i6;
                }
                int k6 = AbstractC0340s6.k(bArr, i6, d6);
                unsafe.putObject(obj, j, Long.valueOf(d6.f6555b));
                unsafe.putInt(obj, j6, i9);
                return k6;
            case 55:
            case 62:
                if (i10 != 0) {
                    return i6;
                }
                int i17 = AbstractC0340s6.i(bArr, i6, d6);
                unsafe.putObject(obj, j, Integer.valueOf(d6.f6554a));
                unsafe.putInt(obj, j6, i9);
                return i17;
            case 56:
            case 65:
                if (i10 != 1) {
                    return i6;
                }
                unsafe.putObject(obj, j, Long.valueOf(AbstractC0340s6.c(bArr, i6)));
                int i18 = i6 + 8;
                unsafe.putInt(obj, j6, i9);
                return i18;
            case 57:
            case RecognitionOptions.EAN_8 /* 64 */:
                if (i10 != 5) {
                    return i6;
                }
                unsafe.putObject(obj, j, Integer.valueOf(AbstractC0340s6.b(bArr, i6)));
                int i19 = i6 + 4;
                unsafe.putInt(obj, j6, i9);
                return i19;
            case 58:
                if (i10 != 0) {
                    return i6;
                }
                int k7 = AbstractC0340s6.k(bArr, i6, d6);
                unsafe.putObject(obj, j, Boolean.valueOf(d6.f6555b != 0));
                unsafe.putInt(obj, j6, i9);
                return k7;
            case 59:
                if (i10 != 2) {
                    return i6;
                }
                int i20 = AbstractC0340s6.i(bArr, i6, d6);
                int i21 = d6.f6554a;
                if (i21 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i11 & 536870912) != 0) {
                        if (!x0.f7078a.c(bArr, i20, i20 + i21)) {
                            throw G.b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, i20, i21, F.f6965a));
                    i20 += i21;
                }
                unsafe.putInt(obj, j6, i9);
                return i20;
            case 60:
                i14 = i6;
                if (i10 == 2) {
                    Object A6 = A(obj, i9, i13);
                    int l4 = AbstractC0340s6.l(A6, p(i13), bArr, i14, i7, d6);
                    U(obj, i9, A6, i13);
                    return l4;
                }
                break;
            case 61:
                i14 = i6;
                if (i10 == 2) {
                    int a6 = AbstractC0340s6.a(bArr, i14, d6);
                    unsafe.putObject(obj, j, d6.f6556c);
                    unsafe.putInt(obj, j6, i9);
                    return a6;
                }
                break;
            case 63:
                i14 = i6;
                if (i10 == 0) {
                    int i22 = AbstractC0340s6.i(bArr, i14, d6);
                    int i23 = d6.f6554a;
                    n(i13);
                    unsafe.putObject(obj, j, Integer.valueOf(i23));
                    unsafe.putInt(obj, j6, i9);
                    return i22;
                }
                break;
            case 66:
                i14 = i6;
                if (i10 == 0) {
                    int i24 = AbstractC0340s6.i(bArr, i14, d6);
                    unsafe.putObject(obj, j, Integer.valueOf(AbstractC0687j.d(d6.f6554a)));
                    unsafe.putInt(obj, j6, i9);
                    return i24;
                }
                break;
            case 67:
                i14 = i6;
                if (i10 == 0) {
                    int k8 = AbstractC0340s6.k(bArr, i14, d6);
                    unsafe.putObject(obj, j, Long.valueOf(AbstractC0687j.e(d6.f6555b)));
                    unsafe.putInt(obj, j6, i9);
                    return k8;
                }
                break;
            case 68:
                if (i10 == 3) {
                    Object A7 = A(obj, i9, i13);
                    int I4 = ((X) p(i13)).I(A7, bArr, i6, i7, (i8 & (-8)) | 4, d6);
                    d6.f6556c = A7;
                    U(obj, i9, A7, i13);
                    return I4;
                }
            default:
                return i6;
        }
        return i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0142, code lost:
    
        r4 = r9;
        r9 = r25 | r23;
        r3 = r7;
        r7 = r13;
        r13 = r4;
        r4 = r33;
        r5 = r2;
        r2 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x025a, code lost:
    
        r4 = r9;
        r9 = r25 | r23;
        r3 = r4;
        r4 = r13;
        r13 = r7;
        r7 = r4;
        r4 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x046b, code lost:
    
        if (r8 == 1048575) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x046d, code lost:
    
        r15.putInt(r10, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0471, code lost:
    
        r0 = r6.f6990i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0475, code lost:
    
        if (r0 >= r6.j) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0477, code lost:
    
        r6.m(r10, r6.f6989h[r0], r32);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0483, code lost:
    
        if (r34 != 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0485, code lost:
    
        if (r5 != r4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x048c, code lost:
    
        throw com.google.crypto.tink.shaded.protobuf.G.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0491, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x048d, code lost:
    
        if (r5 > r4) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x048f, code lost:
    
        if (r12 != r34) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0496, code lost:
    
        throw com.google.crypto.tink.shaded.protobuf.G.f();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:98:0x00a1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I(Object obj, byte[] bArr, int i6, int i7, int i8, com.google.android.gms.internal.auth.D d6) {
        X x6;
        Unsafe unsafe;
        Object obj2;
        Object obj3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char c6;
        int i15;
        Unsafe unsafe2;
        Object obj4;
        int i16;
        byte[] bArr2;
        int i17;
        byte[] bArr3;
        com.google.android.gms.internal.auth.D d7;
        Unsafe unsafe3;
        Object obj5;
        com.google.android.gms.internal.auth.D d8;
        int i18;
        byte[] bArr4;
        int k6;
        boolean z3;
        byte[] bArr5;
        Object obj6;
        com.google.android.gms.internal.auth.D d9;
        int a6;
        Object obj7;
        int i19;
        int i20;
        int i21;
        int i22;
        X x7 = this;
        Object obj8 = obj;
        byte[] bArr6 = bArr;
        int i23 = i7;
        com.google.android.gms.internal.auth.D d10 = d6;
        l(obj8);
        Unsafe unsafe4 = f6981p;
        int i24 = i6;
        int i25 = -1;
        int i26 = 0;
        int i27 = 1048575;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            int i30 = 1048575;
            while (true) {
                if (i24 < i23) {
                    int i31 = i24 + 1;
                    int i32 = bArr6[i24];
                    if (i32 < 0) {
                        i31 = AbstractC0340s6.h(i32, bArr6, i31, d10);
                        i32 = d10.f6554a;
                    }
                    int i33 = i31;
                    i29 = i32;
                    i24 = i33;
                    obj3 = null;
                    i9 = i29 >>> 3;
                    int i34 = i29 & 7;
                    int i35 = x7.f6985d;
                    int i36 = x7.f6984c;
                    if (i9 > i25) {
                        int i37 = i26 / 3;
                        if (i9 >= i36 && i9 <= i35) {
                            i11 = x7.S(i9, i37);
                        } else {
                            i11 = -1;
                        }
                        i10 = 0;
                    } else if (i9 >= i36 && i9 <= i35) {
                        i10 = 0;
                        i11 = x7.S(i9, 0);
                    } else {
                        i10 = 0;
                        i11 = -1;
                    }
                    if (i11 == -1) {
                        i26 = i10;
                        i12 = i9;
                        x6 = x7;
                        unsafe = unsafe4;
                        obj2 = obj8;
                        i13 = i29;
                    } else {
                        int[] iArr = x7.f6982a;
                        int i38 = iArr[i11 + 1];
                        int i39 = i10;
                        int V5 = V(i38);
                        long j = i38 & i30;
                        if (V5 <= 17) {
                            int i40 = iArr[i11 + 2];
                            int i41 = 1 << (i40 >>> 20);
                            int i42 = i40 & i30;
                            if (i42 != i27) {
                                if (i27 != i30) {
                                    unsafe4.putInt(obj8, i27, i28);
                                }
                                i28 = unsafe4.getInt(obj8, i42);
                                i14 = i42;
                            } else {
                                i14 = i27;
                            }
                            int i43 = i28;
                            switch (V5) {
                                case 0:
                                    unsafe2 = unsafe4;
                                    com.google.android.gms.internal.auth.D d11 = d10;
                                    i16 = i24;
                                    c6 = 65535;
                                    i15 = i11;
                                    if (i34 != 1) {
                                        obj4 = obj8;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        u0.f7068c.m(obj8, j, Double.longBitsToDouble(AbstractC0340s6.c(bArr, i16)));
                                        i24 = i16 + 8;
                                        d10 = d11;
                                        i26 = i15;
                                        i23 = i7;
                                        bArr6 = bArr;
                                        i25 = i9;
                                        i27 = i14;
                                        i30 = 1048575;
                                        i28 = i43 | i41;
                                        obj8 = obj8;
                                        unsafe4 = unsafe2;
                                    }
                                case 1:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe4;
                                    com.google.android.gms.internal.auth.D d12 = d10;
                                    i16 = i24;
                                    c6 = 65535;
                                    i15 = i11;
                                    if (i34 != 5) {
                                        obj4 = obj8;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        u0.f7068c.n(obj8, j, Float.intBitsToFloat(AbstractC0340s6.b(bArr2, i16)));
                                        i24 = i16 + 4;
                                        i17 = i43 | i41;
                                        d10 = d12;
                                        i26 = i15;
                                        i23 = i7;
                                        bArr6 = bArr2;
                                        i25 = i9;
                                        i27 = i14;
                                        i30 = 1048575;
                                        i28 = i17;
                                        unsafe4 = unsafe2;
                                    }
                                case 2:
                                case 3:
                                    bArr2 = bArr;
                                    com.google.android.gms.internal.auth.D d13 = d10;
                                    i16 = i24;
                                    c6 = 65535;
                                    i15 = i11;
                                    if (i34 != 0) {
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        int k7 = AbstractC0340s6.k(bArr2, i16, d13);
                                        unsafe4.putLong(obj8, j, d13.f6555b);
                                        unsafe2 = unsafe4;
                                        i17 = i43 | i41;
                                        d10 = d13;
                                        i26 = i15;
                                        i23 = i7;
                                        i24 = k7;
                                        bArr6 = bArr2;
                                        i25 = i9;
                                        i27 = i14;
                                        i30 = 1048575;
                                        i28 = i17;
                                        unsafe4 = unsafe2;
                                    }
                                case 4:
                                case 11:
                                    bArr3 = bArr;
                                    d7 = d10;
                                    i16 = i24;
                                    c6 = 65535;
                                    i15 = i11;
                                    if (i34 == 0) {
                                        i24 = AbstractC0340s6.i(bArr3, i16, d7);
                                        unsafe4.putInt(obj8, j, d7.f6554a);
                                        break;
                                    }
                                    unsafe2 = unsafe4;
                                    obj4 = obj8;
                                    x6 = x7;
                                    i24 = i16;
                                    i13 = i29;
                                    i26 = i15;
                                    i27 = i14;
                                    i28 = i43;
                                    i12 = i9;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 5:
                                case 14:
                                    bArr3 = bArr;
                                    Unsafe unsafe5 = unsafe4;
                                    Object obj9 = obj8;
                                    com.google.android.gms.internal.auth.D d14 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    if (i34 == 1) {
                                        d7 = d14;
                                        unsafe4 = unsafe5;
                                        obj8 = obj9;
                                        unsafe4.putLong(obj8, j, AbstractC0340s6.c(bArr3, i24));
                                        i24 += 8;
                                        break;
                                    } else {
                                        i16 = i24;
                                        unsafe2 = unsafe5;
                                        obj4 = obj9;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    }
                                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                case 13:
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    d8 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 != 5) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i16 = i18;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        unsafe3.putInt(obj5, j, AbstractC0340s6.b(bArr, i18));
                                        i24 = i18 + 4;
                                        i23 = i7;
                                        bArr6 = bArr;
                                        i26 = i15;
                                        i25 = i9;
                                        i30 = 1048575;
                                        d10 = d8;
                                        i28 = i43 | i41;
                                        unsafe4 = unsafe3;
                                        obj8 = obj5;
                                        i27 = i14;
                                    }
                                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    bArr4 = bArr;
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    d8 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 != 0) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i16 = i18;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        k6 = AbstractC0340s6.k(bArr4, i18, d8);
                                        if (d8.f6555b != 0) {
                                            z3 = 1;
                                        } else {
                                            z3 = i39;
                                        }
                                        u0.f7068c.k(obj5, j, z3);
                                        byte[] bArr7 = bArr4;
                                        i28 = i43 | i41;
                                        bArr6 = bArr7;
                                        i23 = i7;
                                        i24 = k6;
                                        obj8 = obj5;
                                        i26 = i15;
                                        i25 = i9;
                                        i30 = 1048575;
                                        d10 = d8;
                                        unsafe4 = unsafe3;
                                        i27 = i14;
                                    }
                                case 8:
                                    bArr4 = bArr;
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    d8 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 != 2) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i16 = i18;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        if ((536870912 & i38) == 0) {
                                            k6 = AbstractC0340s6.e(bArr4, i18, d8);
                                        } else {
                                            k6 = AbstractC0340s6.f(bArr4, i18, d8);
                                        }
                                        unsafe3.putObject(obj5, j, d8.f6556c);
                                        byte[] bArr72 = bArr4;
                                        i28 = i43 | i41;
                                        bArr6 = bArr72;
                                        i23 = i7;
                                        i24 = k6;
                                        obj8 = obj5;
                                        i26 = i15;
                                        i25 = i9;
                                        i30 = 1048575;
                                        d10 = d8;
                                        unsafe4 = unsafe3;
                                        i27 = i14;
                                    }
                                case 9:
                                    obj5 = obj8;
                                    com.google.android.gms.internal.auth.D d15 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 == 2) {
                                        Unsafe unsafe6 = unsafe4;
                                        Object z4 = x7.z(i15, obj5);
                                        unsafe3 = unsafe6;
                                        k6 = AbstractC0340s6.l(z4, x7.p(i15), bArr, i18, i7, d15);
                                        bArr4 = bArr;
                                        d8 = d15;
                                        x7.T(obj5, i15, z4);
                                        byte[] bArr722 = bArr4;
                                        i28 = i43 | i41;
                                        bArr6 = bArr722;
                                        i23 = i7;
                                        i24 = k6;
                                        obj8 = obj5;
                                        i26 = i15;
                                        i25 = i9;
                                        i30 = 1048575;
                                        d10 = d8;
                                        unsafe4 = unsafe3;
                                        i27 = i14;
                                    } else {
                                        unsafe3 = unsafe4;
                                        d8 = d15;
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i16 = i18;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    }
                                case 10:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    d9 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 == 2) {
                                        a6 = AbstractC0340s6.a(bArr5, i18, d9);
                                        unsafe4.putObject(obj6, j, d9.f6556c);
                                        break;
                                    }
                                    Object obj10 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj10;
                                    i16 = i18;
                                    x6 = x7;
                                    i24 = i16;
                                    i13 = i29;
                                    i26 = i15;
                                    i27 = i14;
                                    i28 = i43;
                                    i12 = i9;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 12:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    d9 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 == 0) {
                                        a6 = AbstractC0340s6.i(bArr5, i18, d9);
                                        int i44 = d9.f6554a;
                                        x7.n(i15);
                                        unsafe4.putInt(obj6, j, i44);
                                        break;
                                    }
                                    Object obj102 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj102;
                                    i16 = i18;
                                    x6 = x7;
                                    i24 = i16;
                                    i13 = i29;
                                    i26 = i15;
                                    i27 = i14;
                                    i28 = i43;
                                    i12 = i9;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 15:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    d9 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 == 0) {
                                        a6 = AbstractC0340s6.i(bArr5, i18, d9);
                                        unsafe4.putInt(obj6, j, AbstractC0687j.d(d9.f6554a));
                                        break;
                                    }
                                    Object obj1022 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj1022;
                                    i16 = i18;
                                    x6 = x7;
                                    i24 = i16;
                                    i13 = i29;
                                    i26 = i15;
                                    i27 = i14;
                                    i28 = i43;
                                    i12 = i9;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case RecognitionOptions.DATA_MATRIX /* 16 */:
                                    com.google.android.gms.internal.auth.D d16 = d10;
                                    c6 = 65535;
                                    i15 = i11;
                                    i18 = i24;
                                    if (i34 == 0) {
                                        int k8 = AbstractC0340s6.k(bArr, i18, d16);
                                        unsafe4.putLong(obj8, j, AbstractC0687j.e(d16.f6555b));
                                        obj2 = obj8;
                                        i23 = i7;
                                        bArr6 = bArr;
                                        i24 = k8;
                                        i26 = i15;
                                        i25 = i9;
                                        i27 = i14;
                                        i30 = 1048575;
                                        d10 = d16;
                                        i28 = i43 | i41;
                                        obj8 = obj2;
                                    } else {
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        i16 = i18;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    }
                                case 17:
                                    if (i34 == 3) {
                                        Object z6 = x7.z(i11, obj8);
                                        com.google.android.gms.internal.auth.D d17 = d10;
                                        int i45 = i11;
                                        int I4 = ((X) x7.p(i11)).I(z6, bArr, i24, i7, (i9 << 3) | 4, d17);
                                        d17.f6556c = z6;
                                        x7.T(obj8, i45, z6);
                                        i24 = I4;
                                        bArr6 = bArr;
                                        i26 = i45;
                                        i25 = i9;
                                        i27 = i14;
                                        i30 = 1048575;
                                        d10 = d17;
                                        i28 = i43 | i41;
                                        i23 = i7;
                                    } else {
                                        c6 = 65535;
                                        i15 = i11;
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        i16 = i24;
                                        x6 = x7;
                                        i24 = i16;
                                        i13 = i29;
                                        i26 = i15;
                                        i27 = i14;
                                        i28 = i43;
                                        i12 = i9;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    }
                                default:
                                    unsafe2 = unsafe4;
                                    obj4 = obj8;
                                    i16 = i24;
                                    c6 = 65535;
                                    i15 = i11;
                                    x6 = x7;
                                    i24 = i16;
                                    i13 = i29;
                                    i26 = i15;
                                    i27 = i14;
                                    i28 = i43;
                                    i12 = i9;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                            }
                        } else {
                            Object obj11 = obj8;
                            Unsafe unsafe7 = unsafe4;
                            int i46 = i11;
                            if (V5 == 27) {
                                if (i34 == 2) {
                                    E e5 = (E) unsafe7.getObject(obj11, j);
                                    if (!((AbstractC0874b) e5).f7000H) {
                                        int size = e5.size();
                                        if (size == 0) {
                                            i22 = 10;
                                        } else {
                                            i22 = size * 2;
                                        }
                                        e5 = e5.o(i22);
                                        unsafe7.putObject(obj11, j, e5);
                                    }
                                    bArr6 = bArr;
                                    int d18 = AbstractC0340s6.d(x7.p(i46), i29, bArr6, i24, i7, e5, d6);
                                    i23 = i7;
                                    i24 = d18;
                                    unsafe4 = unsafe7;
                                    i26 = i46;
                                    i25 = i9;
                                    i30 = 1048575;
                                    d10 = d6;
                                    i29 = i29;
                                    obj8 = obj;
                                } else {
                                    i13 = i29;
                                    obj7 = obj;
                                    i19 = i27;
                                    i20 = i28;
                                    i12 = i9;
                                    unsafe = unsafe7;
                                    i21 = i46;
                                    x6 = x7;
                                    obj2 = obj7;
                                    i24 = i24;
                                }
                            } else {
                                i13 = i29;
                                if (V5 <= 49) {
                                    int i47 = i27;
                                    int i48 = i28;
                                    i12 = i9;
                                    unsafe = unsafe7;
                                    int K6 = x7.K(obj, bArr, i24, i7, i13, i34, i46, i38, V5, j, d6);
                                    i13 = i13;
                                    if (K6 != i24) {
                                        bArr6 = bArr;
                                        i23 = i7;
                                        d10 = d6;
                                        i24 = K6;
                                        i26 = i46;
                                        i28 = i48;
                                        i25 = i12;
                                        i27 = i47;
                                        i30 = 1048575;
                                        i29 = i13;
                                        obj8 = obj;
                                        unsafe4 = unsafe;
                                    } else {
                                        obj2 = obj;
                                        i24 = K6;
                                        i26 = i46;
                                        i28 = i48;
                                        i27 = i47;
                                        x6 = x7;
                                    }
                                } else {
                                    obj7 = obj;
                                    i19 = i27;
                                    i20 = i28;
                                    i12 = i9;
                                    unsafe = unsafe7;
                                    i21 = i46;
                                    if (V5 == 50) {
                                        if (i34 == 2) {
                                            x7.G(i21, j, obj7);
                                            throw null;
                                        }
                                        x6 = x7;
                                        obj2 = obj7;
                                        i24 = i24;
                                    } else {
                                        int H6 = x7.H(obj7, bArr, i24, i7, i13, i12, i34, i38, V5, j, i21, d6);
                                        obj2 = obj7;
                                        i13 = i13;
                                        x6 = x7;
                                        if (H6 != i24) {
                                            bArr6 = bArr;
                                            i23 = i7;
                                            d10 = d6;
                                            x7 = x6;
                                            i24 = H6;
                                            i26 = i21;
                                            unsafe4 = unsafe;
                                            i28 = i20;
                                            i25 = i12;
                                            i27 = i19;
                                            i30 = 1048575;
                                            i29 = i13;
                                            obj8 = obj2;
                                        } else {
                                            i24 = H6;
                                        }
                                    }
                                }
                            }
                            i26 = i21;
                            i28 = i20;
                            i27 = i19;
                        }
                    }
                    if (i13 == i8 && i8 != 0) {
                        i23 = i7;
                        i29 = i13;
                    } else {
                        A a7 = (A) obj2;
                        l0 l0Var = a7.unknownFields;
                        if (l0Var == l0.f7048f) {
                            l0Var = l0.c();
                            a7.unknownFields = l0Var;
                        }
                        int i49 = i13;
                        int g6 = AbstractC0340s6.g(i49, bArr, i24, i7, l0Var, d6);
                        d10 = d6;
                        i23 = i7;
                        i29 = i49;
                        x7 = x6;
                        unsafe4 = unsafe;
                        i25 = i12;
                        i30 = 1048575;
                        bArr6 = bArr;
                        i24 = g6;
                        obj8 = obj2;
                    }
                } else {
                    x6 = x7;
                    unsafe = unsafe4;
                    obj2 = obj8;
                    obj3 = null;
                }
            }
            i25 = i9;
            i27 = i14;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:83:0x009b. Please report as an issue. */
    public final void J(Object obj, byte[] bArr, int i6, int i7, com.google.android.gms.internal.auth.D d6) {
        int i8;
        int i9;
        Object obj2;
        int i10;
        Unsafe unsafe;
        int i11;
        int i12;
        int i13;
        int i14;
        char c6;
        Unsafe unsafe2;
        Object obj3;
        byte[] bArr2;
        int i15;
        byte[] bArr3;
        Object obj4;
        byte[] bArr4;
        Unsafe unsafe3;
        int i16;
        boolean z3;
        int f2;
        Object obj5;
        Object obj6;
        int i17;
        int i18;
        int i19;
        int i20;
        X x6 = this;
        Object obj7 = obj;
        byte[] bArr5 = bArr;
        int i21 = i7;
        com.google.android.gms.internal.auth.D d7 = d6;
        l(obj7);
        Unsafe unsafe4 = f6981p;
        int i22 = i6;
        int i23 = -1;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (i22 < i21) {
            int i27 = i22 + 1;
            int i28 = bArr5[i22];
            if (i28 < 0) {
                i27 = AbstractC0340s6.h(i28, bArr5, i27, d7);
                i28 = d7.f6554a;
            }
            int i29 = i28 >>> 3;
            int i30 = i28 & 7;
            int i31 = x6.f6985d;
            int i32 = x6.f6984c;
            if (i29 > i23) {
                int i33 = i24 / 3;
                if (i29 >= i32 && i29 <= i31) {
                    i9 = x6.S(i29, i33);
                } else {
                    i9 = -1;
                }
                i8 = 0;
            } else if (i29 >= i32 && i29 <= i31) {
                i8 = 0;
                i9 = x6.S(i29, 0);
            } else {
                i8 = 0;
                i9 = -1;
            }
            int i34 = i9;
            if (i34 == -1) {
                int i35 = i27;
                obj2 = obj7;
                i10 = i35;
                unsafe = unsafe4;
                i11 = i28;
                i12 = i29;
                i13 = i8;
            } else {
                int[] iArr = x6.f6982a;
                int i36 = iArr[i34 + 1];
                int V5 = V(i36);
                int i37 = i28;
                long j = i36 & 1048575;
                if (V5 <= 17) {
                    int i38 = iArr[i34 + 2];
                    int i39 = 1 << (i38 >>> 20);
                    int i40 = i38 & 1048575;
                    if (i40 != i25) {
                        int i41 = 1048575;
                        i14 = i36;
                        if (i25 != 1048575) {
                            unsafe4.putInt(obj7, i25, i26);
                            i41 = 1048575;
                        }
                        if (i40 != i41) {
                            i26 = unsafe4.getInt(obj7, i40);
                        }
                        i25 = i40;
                    } else {
                        i14 = i36;
                    }
                    switch (V5) {
                        case 0:
                            unsafe2 = unsafe4;
                            bArr2 = bArr5;
                            c6 = 65535;
                            i15 = i27;
                            if (i30 != 1) {
                                obj3 = obj7;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                u0.f7068c.m(obj7, j, Double.longBitsToDouble(AbstractC0340s6.c(bArr2, i15)));
                                i22 = i15 + 8;
                                i26 |= i39;
                                bArr5 = bArr2;
                                i24 = i34;
                                i23 = i29;
                                unsafe4 = unsafe2;
                                i21 = i7;
                                break;
                            }
                        case 1:
                            unsafe2 = unsafe4;
                            bArr2 = bArr5;
                            c6 = 65535;
                            i15 = i27;
                            if (i30 != 5) {
                                obj3 = obj7;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                u0.f7068c.n(obj7, j, Float.intBitsToFloat(AbstractC0340s6.b(bArr2, i15)));
                                i22 = i15 + 4;
                                i26 |= i39;
                                bArr5 = bArr2;
                                i24 = i34;
                                i23 = i29;
                                unsafe4 = unsafe2;
                                i21 = i7;
                                break;
                            }
                        case 2:
                        case 3:
                            bArr3 = bArr5;
                            c6 = 65535;
                            i15 = i27;
                            if (i30 != 0) {
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                int k6 = AbstractC0340s6.k(bArr3, i15, d7);
                                unsafe4.putLong(obj7, j, d7.f6555b);
                                i26 |= i39;
                                i22 = k6;
                                bArr5 = bArr3;
                                i24 = i34;
                                i23 = i29;
                                i21 = i7;
                                break;
                            }
                        case 4:
                        case 11:
                            bArr3 = bArr5;
                            c6 = 65535;
                            i15 = i27;
                            if (i30 == 0) {
                                int i42 = AbstractC0340s6.i(bArr3, i15, d7);
                                unsafe4.putInt(obj7, j, d7.f6554a);
                                i26 |= i39;
                                i22 = i42;
                                bArr5 = bArr3;
                                i24 = i34;
                                i23 = i29;
                                i21 = i7;
                                break;
                            } else {
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        case 5:
                        case 14:
                            Object obj8 = obj7;
                            bArr3 = bArr5;
                            c6 = 65535;
                            Unsafe unsafe5 = unsafe4;
                            int i43 = i27;
                            if (i30 == 1) {
                                long c7 = AbstractC0340s6.c(bArr3, i43);
                                unsafe4 = unsafe5;
                                obj7 = obj8;
                                unsafe4.putLong(obj7, j, c7);
                                i22 = i43 + 8;
                                i26 |= i39;
                                bArr5 = bArr3;
                                i24 = i34;
                                i23 = i29;
                                i21 = i7;
                                break;
                            } else {
                                i15 = i43;
                                unsafe2 = unsafe5;
                                obj3 = obj8;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        case 13:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c6 = 65535;
                            unsafe3 = unsafe4;
                            i16 = i27;
                            if (i30 != 5) {
                                Unsafe unsafe6 = unsafe3;
                                i15 = i16;
                                obj3 = obj4;
                                unsafe2 = unsafe6;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                unsafe3.putInt(obj4, j, AbstractC0340s6.b(bArr4, i16));
                                i22 = i16 + 4;
                                i26 |= i39;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj4;
                                i21 = i7;
                                break;
                            }
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c6 = 65535;
                            unsafe3 = unsafe4;
                            i16 = i27;
                            if (i30 != 0) {
                                Unsafe unsafe62 = unsafe3;
                                i15 = i16;
                                obj3 = obj4;
                                unsafe2 = unsafe62;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                i22 = AbstractC0340s6.k(bArr4, i16, d7);
                                if (d7.f6555b != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                u0.f7068c.k(obj4, j, z3);
                                i26 |= i39;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj4;
                                i21 = i7;
                                break;
                            }
                        case 8:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c6 = 65535;
                            unsafe3 = unsafe4;
                            i16 = i27;
                            if (i30 == 2) {
                                if ((i14 & 536870912) == 0) {
                                    f2 = AbstractC0340s6.e(bArr4, i16, d7);
                                } else {
                                    f2 = AbstractC0340s6.f(bArr4, i16, d7);
                                }
                                i22 = f2;
                                unsafe3.putObject(obj4, j, d7.f6556c);
                                i26 |= i39;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj4;
                                i21 = i7;
                                break;
                            } else {
                                Unsafe unsafe622 = unsafe3;
                                i15 = i16;
                                obj3 = obj4;
                                unsafe2 = unsafe622;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        case 9:
                            obj4 = obj7;
                            c6 = 65535;
                            if (i30 == 2) {
                                Unsafe unsafe7 = unsafe4;
                                Object z4 = x6.z(i34, obj4);
                                byte[] bArr6 = bArr5;
                                unsafe3 = unsafe7;
                                int l4 = AbstractC0340s6.l(z4, x6.p(i34), bArr6, i27, i21, d7);
                                bArr4 = bArr6;
                                x6.T(obj4, i34, z4);
                                i26 |= i39;
                                i22 = l4;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj4;
                                i21 = i7;
                                break;
                            } else {
                                Unsafe unsafe8 = unsafe4;
                                obj3 = obj4;
                                unsafe2 = unsafe8;
                                i15 = i27;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        case 10:
                            obj5 = obj7;
                            c6 = 65535;
                            if (i30 != 2) {
                                Object obj9 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj9;
                                i15 = i27;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                i22 = AbstractC0340s6.a(bArr5, i27, d7);
                                unsafe4.putObject(obj5, j, d7.f6556c);
                                i26 |= i39;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj5;
                                break;
                            }
                        case 12:
                            obj5 = obj7;
                            c6 = 65535;
                            if (i30 != 0) {
                                Object obj92 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj92;
                                i15 = i27;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            } else {
                                i22 = AbstractC0340s6.i(bArr5, i27, d7);
                                unsafe4.putInt(obj5, j, d7.f6554a);
                                i26 |= i39;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj5;
                                break;
                            }
                        case 15:
                            obj5 = obj7;
                            c6 = 65535;
                            if (i30 == 0) {
                                i22 = AbstractC0340s6.i(bArr5, i27, d7);
                                unsafe4.putInt(obj5, j, AbstractC0687j.d(d7.f6554a));
                                i26 |= i39;
                                i24 = i34;
                                i23 = i29;
                                obj7 = obj5;
                                break;
                            } else {
                                Object obj922 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj922;
                                i15 = i27;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            if (i30 == 0) {
                                int k7 = AbstractC0340s6.k(bArr5, i27, d7);
                                unsafe4.putLong(obj7, j, AbstractC0687j.e(d7.f6555b));
                                i26 |= i39;
                                i24 = i34;
                                i23 = i29;
                                i22 = k7;
                                break;
                            } else {
                                c6 = 65535;
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i15 = i27;
                                i11 = i37;
                                obj2 = obj3;
                                i10 = i15;
                                unsafe = unsafe2;
                                i12 = i29;
                                i13 = i34;
                                break;
                            }
                        default:
                            unsafe2 = unsafe4;
                            obj3 = obj7;
                            c6 = 65535;
                            i15 = i27;
                            i11 = i37;
                            obj2 = obj3;
                            i10 = i15;
                            unsafe = unsafe2;
                            i12 = i29;
                            i13 = i34;
                            break;
                    }
                } else {
                    Object obj10 = obj7;
                    Unsafe unsafe9 = unsafe4;
                    byte[] bArr7 = bArr5;
                    int i44 = i27;
                    if (V5 == 27) {
                        if (i30 == 2) {
                            E e5 = (E) unsafe9.getObject(obj10, j);
                            if (!((AbstractC0874b) e5).f7000H) {
                                int size = e5.size();
                                if (size == 0) {
                                    i20 = 10;
                                } else {
                                    i20 = size * 2;
                                }
                                e5 = e5.o(i20);
                                unsafe9.putObject(obj10, j, e5);
                            }
                            int d8 = AbstractC0340s6.d(x6.p(i34), i37, bArr7, i44, i7, e5, d7);
                            obj7 = obj;
                            bArr5 = bArr;
                            d7 = d6;
                            i22 = d8;
                            unsafe4 = unsafe9;
                            i24 = i34;
                            i23 = i29;
                            i21 = i7;
                        } else {
                            obj6 = obj;
                            i11 = i37;
                            unsafe = unsafe9;
                            i17 = i44;
                            i18 = i25;
                            i19 = i26;
                            i12 = i29;
                            i13 = i34;
                        }
                    } else {
                        i11 = i37;
                        i17 = i44;
                        if (V5 <= 49) {
                            unsafe = unsafe9;
                            i12 = i29;
                            int i45 = i25;
                            int i46 = i26;
                            int K6 = x6.K(obj, bArr, i17, i7, i11, i30, i34, i36, V5, j, d6);
                            i13 = i34;
                            if (K6 != i17) {
                                bArr5 = bArr;
                                i21 = i7;
                                d7 = d6;
                                obj7 = obj;
                                i22 = K6;
                                i24 = i13;
                                i25 = i45;
                                i26 = i46;
                                i23 = i12;
                                unsafe4 = unsafe;
                            } else {
                                i10 = K6;
                                i25 = i45;
                                i26 = i46;
                                obj2 = obj;
                            }
                        } else {
                            unsafe = unsafe9;
                            i18 = i25;
                            i12 = i29;
                            obj6 = obj;
                            i13 = i34;
                            i19 = i26;
                            if (V5 == 50) {
                                if (i30 == 2) {
                                    x6.G(i13, j, obj6);
                                    throw null;
                                }
                            } else {
                                int H6 = x6.H(obj6, bArr, i17, i7, i11, i12, i30, i36, V5, j, i13, d6);
                                obj2 = obj6;
                                if (H6 != i17) {
                                    x6 = this;
                                    i21 = i7;
                                    d7 = d6;
                                    obj7 = obj2;
                                    i22 = H6;
                                    i24 = i13;
                                    i25 = i18;
                                    i26 = i19;
                                    i23 = i12;
                                    unsafe4 = unsafe;
                                    bArr5 = bArr;
                                } else {
                                    i10 = H6;
                                    i25 = i18;
                                    i26 = i19;
                                }
                            }
                        }
                    }
                    i10 = i17;
                    obj2 = obj6;
                    i25 = i18;
                    i26 = i19;
                }
            }
            A a6 = (A) obj2;
            l0 l0Var = a6.unknownFields;
            if (l0Var == l0.f7048f) {
                l0Var = l0.c();
                a6.unknownFields = l0Var;
            }
            int g6 = AbstractC0340s6.g(i11, bArr, i10, i7, l0Var, d6);
            bArr5 = bArr;
            d7 = d6;
            i21 = i7;
            obj7 = obj2;
            i24 = i13;
            i23 = i12;
            unsafe4 = unsafe;
            i22 = g6;
            x6 = this;
        }
        Unsafe unsafe10 = unsafe4;
        Object obj11 = obj7;
        int i47 = i21;
        int i48 = i25;
        int i49 = i26;
        if (i48 != 1048575) {
            unsafe10.putInt(obj11, i48, i49);
        }
        if (i22 == i47) {
        } else {
            throw G.f();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002e. Please report as an issue. */
    public final int K(Object obj, byte[] bArr, int i6, int i7, int i8, int i9, int i10, long j, int i11, long j6, com.google.android.gms.internal.auth.D d6) {
        int i12;
        int i13;
        int i14;
        int i15;
        int j7;
        Unsafe unsafe = f6981p;
        E e5 = (E) unsafe.getObject(obj, j6);
        if (!((AbstractC0874b) e5).f7000H) {
            int size = e5.size();
            e5 = e5.o(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j6, e5);
        }
        E e6 = e5;
        switch (i11) {
            case 18:
            case 35:
                int i16 = i6;
                if (i9 == 2) {
                    AbstractC0886n abstractC0886n = (AbstractC0886n) e6;
                    int i17 = AbstractC0340s6.i(bArr, i16, d6);
                    int i18 = d6.f6554a + i17;
                    while (i17 < i18) {
                        abstractC0886n.e(Double.longBitsToDouble(AbstractC0340s6.c(bArr, i17)));
                        i17 += 8;
                    }
                    if (i17 == i18) {
                        return i17;
                    }
                    throw G.g();
                }
                if (i9 != 1) {
                    return i16;
                }
                AbstractC0886n abstractC0886n2 = (AbstractC0886n) e6;
                abstractC0886n2.e(Double.longBitsToDouble(AbstractC0340s6.c(bArr, i6)));
                while (true) {
                    i12 = i16 + 8;
                    if (i12 < i7) {
                        i16 = AbstractC0340s6.i(bArr, i12, d6);
                        if (i8 == d6.f6554a) {
                            abstractC0886n2.e(Double.longBitsToDouble(AbstractC0340s6.c(bArr, i16)));
                        }
                    }
                }
                return i12;
            case 19:
            case 36:
                int i19 = i6;
                if (i9 == 2) {
                    AbstractC0893v abstractC0893v = (AbstractC0893v) e6;
                    int i20 = AbstractC0340s6.i(bArr, i19, d6);
                    int i21 = d6.f6554a + i20;
                    while (i20 < i21) {
                        abstractC0893v.e(Float.intBitsToFloat(AbstractC0340s6.b(bArr, i20)));
                        i20 += 4;
                    }
                    if (i20 == i21) {
                        return i20;
                    }
                    throw G.g();
                }
                if (i9 != 5) {
                    return i19;
                }
                AbstractC0893v abstractC0893v2 = (AbstractC0893v) e6;
                abstractC0893v2.e(Float.intBitsToFloat(AbstractC0340s6.b(bArr, i6)));
                while (true) {
                    i13 = i19 + 4;
                    if (i13 < i7) {
                        i19 = AbstractC0340s6.i(bArr, i13, d6);
                        if (i8 == d6.f6554a) {
                            abstractC0893v2.e(Float.intBitsToFloat(AbstractC0340s6.b(bArr, i19)));
                        }
                    }
                }
                return i13;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i9 == 2) {
                    N n6 = (N) e6;
                    int i22 = AbstractC0340s6.i(bArr, i6, d6);
                    int i23 = d6.f6554a + i22;
                    while (i22 < i23) {
                        i22 = AbstractC0340s6.k(bArr, i22, d6);
                        n6.e(d6.f6555b);
                    }
                    if (i22 == i23) {
                        return i22;
                    }
                    throw G.g();
                }
                if (i9 != 0) {
                    return i6;
                }
                N n7 = (N) e6;
                int k6 = AbstractC0340s6.k(bArr, i6, d6);
                n7.e(d6.f6555b);
                while (k6 < i7) {
                    int i24 = AbstractC0340s6.i(bArr, k6, d6);
                    if (i8 != d6.f6554a) {
                        return k6;
                    }
                    k6 = AbstractC0340s6.k(bArr, i24, d6);
                    n7.e(d6.f6555b);
                }
                return k6;
            case 22:
            case 29:
            case 39:
            case 43:
                i14 = i6;
                if (i9 != 2) {
                    if (i9 == 0) {
                        return AbstractC0340s6.j(i8, bArr, i14, i7, e6, d6);
                    }
                    return i14;
                }
                B b6 = (B) e6;
                int i25 = AbstractC0340s6.i(bArr, i14, d6);
                int i26 = d6.f6554a + i25;
                while (i25 < i26) {
                    i25 = AbstractC0340s6.i(bArr, i25, d6);
                    b6.e(d6.f6554a);
                }
                if (i25 == i26) {
                    return i25;
                }
                throw G.g();
            case 23:
            case RecognitionOptions.EAN_13 /* 32 */:
            case 40:
            case 46:
                i14 = i6;
                if (i9 == 2) {
                    N n8 = (N) e6;
                    int i27 = AbstractC0340s6.i(bArr, i14, d6);
                    int i28 = d6.f6554a + i27;
                    while (i27 < i28) {
                        n8.e(AbstractC0340s6.c(bArr, i27));
                        i27 += 8;
                    }
                    if (i27 == i28) {
                        return i27;
                    }
                    throw G.g();
                }
                if (i9 == 1) {
                    N n9 = (N) e6;
                    n9.e(AbstractC0340s6.c(bArr, i6));
                    int i29 = i14 + 8;
                    while (i29 < i7) {
                        int i30 = AbstractC0340s6.i(bArr, i29, d6);
                        if (i8 != d6.f6554a) {
                            return i29;
                        }
                        n9.e(AbstractC0340s6.c(bArr, i30));
                        i29 = i30 + 8;
                    }
                    return i29;
                }
                return i14;
            case 24:
            case 31:
            case 41:
            case 45:
                i14 = i6;
                if (i9 == 2) {
                    B b7 = (B) e6;
                    int i31 = AbstractC0340s6.i(bArr, i14, d6);
                    int i32 = d6.f6554a + i31;
                    while (i31 < i32) {
                        b7.e(AbstractC0340s6.b(bArr, i31));
                        i31 += 4;
                    }
                    if (i31 == i32) {
                        return i31;
                    }
                    throw G.g();
                }
                if (i9 == 5) {
                    B b8 = (B) e6;
                    b8.e(AbstractC0340s6.b(bArr, i6));
                    int i33 = i14 + 4;
                    while (i33 < i7) {
                        int i34 = AbstractC0340s6.i(bArr, i33, d6);
                        if (i8 != d6.f6554a) {
                            return i33;
                        }
                        b8.e(AbstractC0340s6.b(bArr, i34));
                        i33 = i34 + 4;
                    }
                    return i33;
                }
                return i14;
            case 25:
            case 42:
                i14 = i6;
                if (i9 == 2) {
                    AbstractC0876d abstractC0876d = (AbstractC0876d) e6;
                    int i35 = AbstractC0340s6.i(bArr, i14, d6);
                    int i36 = d6.f6554a + i35;
                    while (i35 < i36) {
                        i35 = AbstractC0340s6.k(bArr, i35, d6);
                        abstractC0876d.e(d6.f6555b != 0);
                    }
                    if (i35 == i36) {
                        return i35;
                    }
                    throw G.g();
                }
                if (i9 == 0) {
                    AbstractC0876d abstractC0876d2 = (AbstractC0876d) e6;
                    int k7 = AbstractC0340s6.k(bArr, i14, d6);
                    abstractC0876d2.e(d6.f6555b != 0);
                    while (k7 < i7) {
                        int i37 = AbstractC0340s6.i(bArr, k7, d6);
                        if (i8 != d6.f6554a) {
                            return k7;
                        }
                        k7 = AbstractC0340s6.k(bArr, i37, d6);
                        abstractC0876d2.e(d6.f6555b != 0);
                    }
                    return k7;
                }
                return i14;
            case 26:
                i14 = i6;
                if (i9 == 2) {
                    if ((j & 536870912) == 0) {
                        int i38 = AbstractC0340s6.i(bArr, i14, d6);
                        int i39 = d6.f6554a;
                        if (i39 < 0) {
                            throw G.e();
                        }
                        if (i39 == 0) {
                            e6.add("");
                        } else {
                            e6.add(new String(bArr, i38, i39, F.f6965a));
                            i38 += i39;
                        }
                        while (i38 < i7) {
                            int i40 = AbstractC0340s6.i(bArr, i38, d6);
                            if (i8 != d6.f6554a) {
                                return i38;
                            }
                            i38 = AbstractC0340s6.i(bArr, i40, d6);
                            int i41 = d6.f6554a;
                            if (i41 < 0) {
                                throw G.e();
                            }
                            if (i41 == 0) {
                                e6.add("");
                            } else {
                                e6.add(new String(bArr, i38, i41, F.f6965a));
                                i38 += i41;
                            }
                        }
                        return i38;
                    }
                    int i42 = AbstractC0340s6.i(bArr, i14, d6);
                    int i43 = d6.f6554a;
                    if (i43 < 0) {
                        throw G.e();
                    }
                    if (i43 == 0) {
                        e6.add("");
                    } else {
                        int i44 = i42 + i43;
                        if (x0.f7078a.c(bArr, i42, i44)) {
                            e6.add(new String(bArr, i42, i43, F.f6965a));
                            i42 = i44;
                        } else {
                            throw G.b();
                        }
                    }
                    while (i42 < i7) {
                        int i45 = AbstractC0340s6.i(bArr, i42, d6);
                        if (i8 != d6.f6554a) {
                            return i42;
                        }
                        i42 = AbstractC0340s6.i(bArr, i45, d6);
                        int i46 = d6.f6554a;
                        if (i46 < 0) {
                            throw G.e();
                        }
                        if (i46 == 0) {
                            e6.add("");
                        } else {
                            int i47 = i42 + i46;
                            if (x0.f7078a.c(bArr, i42, i47)) {
                                e6.add(new String(bArr, i42, i46, F.f6965a));
                                i42 = i47;
                            } else {
                                throw G.b();
                            }
                        }
                    }
                    return i42;
                }
                return i14;
            case 27:
                return i9 == 2 ? AbstractC0340s6.d(p(i10), i8, bArr, i6, i7, e6, d6) : i6;
            case 28:
                if (i9 != 2) {
                    return i6;
                }
                int i48 = AbstractC0340s6.i(bArr, i6, d6);
                int i49 = d6.f6554a;
                if (i49 >= 0) {
                    if (i49 > bArr.length - i48) {
                        throw G.g();
                    }
                    if (i49 == 0) {
                        e6.add(AbstractC0880h.f7017L);
                    } else {
                        e6.add(AbstractC0880h.f(bArr, i48, i49));
                        i48 += i49;
                    }
                    while (i48 < i7) {
                        int i50 = AbstractC0340s6.i(bArr, i48, d6);
                        if (i8 != d6.f6554a) {
                            return i48;
                        }
                        i48 = AbstractC0340s6.i(bArr, i50, d6);
                        int i51 = d6.f6554a;
                        if (i51 >= 0) {
                            if (i51 > bArr.length - i48) {
                                throw G.g();
                            }
                            if (i51 == 0) {
                                e6.add(AbstractC0880h.f7017L);
                            } else {
                                e6.add(AbstractC0880h.f(bArr, i48, i51));
                                i48 += i51;
                            }
                        } else {
                            throw G.e();
                        }
                    }
                    return i48;
                }
                throw G.e();
            case 30:
            case 44:
                i15 = i6;
                if (i9 != 2) {
                    if (i9 == 0) {
                        j7 = AbstractC0340s6.j(i8, bArr, i15, i7, e6, d6);
                    }
                    return i15;
                }
                B b9 = (B) e6;
                j7 = AbstractC0340s6.i(bArr, i15, d6);
                int i52 = d6.f6554a + j7;
                while (j7 < i52) {
                    j7 = AbstractC0340s6.i(bArr, j7, d6);
                    b9.e(d6.f6554a);
                }
                if (j7 != i52) {
                    throw G.g();
                }
                n(i10);
                Class cls = i0.f7027a;
                return j7;
            case 33:
            case 47:
                i15 = i6;
                if (i9 == 2) {
                    B b10 = (B) e6;
                    int i53 = AbstractC0340s6.i(bArr, i15, d6);
                    int i54 = d6.f6554a + i53;
                    while (i53 < i54) {
                        i53 = AbstractC0340s6.i(bArr, i53, d6);
                        b10.e(AbstractC0687j.d(d6.f6554a));
                    }
                    if (i53 == i54) {
                        return i53;
                    }
                    throw G.g();
                }
                if (i9 == 0) {
                    B b11 = (B) e6;
                    int i55 = AbstractC0340s6.i(bArr, i15, d6);
                    b11.e(AbstractC0687j.d(d6.f6554a));
                    while (i55 < i7) {
                        int i56 = AbstractC0340s6.i(bArr, i55, d6);
                        if (i8 != d6.f6554a) {
                            return i55;
                        }
                        i55 = AbstractC0340s6.i(bArr, i56, d6);
                        b11.e(AbstractC0687j.d(d6.f6554a));
                    }
                    return i55;
                }
                return i15;
            case 34:
            case 48:
                i15 = i6;
                if (i9 == 2) {
                    N n10 = (N) e6;
                    int i57 = AbstractC0340s6.i(bArr, i15, d6);
                    int i58 = d6.f6554a + i57;
                    while (i57 < i58) {
                        i57 = AbstractC0340s6.k(bArr, i57, d6);
                        n10.e(AbstractC0687j.e(d6.f6555b));
                    }
                    if (i57 == i58) {
                        return i57;
                    }
                    throw G.g();
                }
                if (i9 == 0) {
                    N n11 = (N) e6;
                    int k8 = AbstractC0340s6.k(bArr, i15, d6);
                    n11.e(AbstractC0687j.e(d6.f6555b));
                    while (k8 < i7) {
                        int i59 = AbstractC0340s6.i(bArr, k8, d6);
                        if (i8 != d6.f6554a) {
                            return k8;
                        }
                        k8 = AbstractC0340s6.k(bArr, i59, d6);
                        n11.e(AbstractC0687j.e(d6.f6555b));
                    }
                    return k8;
                }
                return i15;
            case 49:
                if (i9 == 3) {
                    h0 p6 = p(i10);
                    int i60 = (i8 & (-8)) | 4;
                    Object d7 = p6.d();
                    X x6 = (X) p6;
                    int I4 = x6.I(d7, bArr, i6, i7, i60, d6);
                    d6.f6556c = d7;
                    p6.b(d7);
                    d6.f6556c = d7;
                    e6.add(d7);
                    while (I4 < i7) {
                        int i61 = AbstractC0340s6.i(bArr, I4, d6);
                        if (i8 != d6.f6554a) {
                            return I4;
                        }
                        Object d8 = p6.d();
                        I4 = x6.I(d8, bArr, i61, i7, i60, d6);
                        d6.f6556c = d8;
                        p6.b(d8);
                        d6.f6556c = d8;
                        e6.add(d8);
                    }
                    return I4;
                }
            default:
                return i6;
        }
    }

    public final void L(Object obj, long j, C0883k c0883k, h0 h0Var, C0888p c0888p) {
        int C6;
        List c6 = this.f6992l.c(j, obj);
        AbstractC0687j abstractC0687j = c0883k.f7038a;
        int i6 = c0883k.f7039b;
        if ((i6 & 7) != 3) {
            throw G.c();
        }
        do {
            Object d6 = h0Var.d();
            c0883k.b(d6, h0Var, c0888p);
            h0Var.b(d6);
            c6.add(d6);
            if (!abstractC0687j.g() && c0883k.f7041d == 0) {
                C6 = abstractC0687j.C();
            } else {
                return;
            }
        } while (C6 == i6);
        c0883k.f7041d = C6;
    }

    public final void M(Object obj, int i6, C0883k c0883k, h0 h0Var, C0888p c0888p) {
        int C6;
        List c6 = this.f6992l.c(i6 & 1048575, obj);
        AbstractC0687j abstractC0687j = c0883k.f7038a;
        int i7 = c0883k.f7039b;
        if ((i7 & 7) != 2) {
            throw G.c();
        }
        do {
            Object d6 = h0Var.d();
            c0883k.c(d6, h0Var, c0888p);
            h0Var.b(d6);
            c6.add(d6);
            if (!abstractC0687j.g() && c0883k.f7041d == 0) {
                C6 = abstractC0687j.C();
            } else {
                return;
            }
        } while (C6 == i7);
        c0883k.f7041d = C6;
    }

    public final void N(Object obj, int i6, C0883k c0883k) {
        if ((536870912 & i6) != 0) {
            c0883k.v(2);
            u0.p(i6 & 1048575, obj, c0883k.f7038a.B());
        } else if (this.f6987f) {
            c0883k.v(2);
            u0.p(i6 & 1048575, obj, c0883k.f7038a.A());
        } else {
            u0.p(i6 & 1048575, obj, c0883k.e());
        }
    }

    public final void O(Object obj, int i6, C0883k c0883k) {
        int i7 = 536870912 & i6;
        M m6 = this.f6992l;
        if (i7 != 0) {
            c0883k.r(m6.c(i6 & 1048575, obj), true);
        } else {
            c0883k.r(m6.c(i6 & 1048575, obj), false);
        }
    }

    public final void Q(int i6, Object obj) {
        int i7 = this.f6982a[i6 + 2];
        long j = 1048575 & i7;
        if (j == 1048575) {
            return;
        }
        u0.n((1 << (i7 >>> 20)) | u0.f7068c.g(j, obj), j, obj);
    }

    public final void R(Object obj, int i6, int i7) {
        u0.n(i6, this.f6982a[i7 + 2] & 1048575, obj);
    }

    public final int S(int i6, int i7) {
        int[] iArr = this.f6982a;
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

    public final void T(Object obj, int i6, Object obj2) {
        f6981p.putObject(obj, W(i6) & 1048575, obj2);
        Q(i6, obj);
    }

    public final void U(Object obj, int i6, Object obj2, int i7) {
        f6981p.putObject(obj, W(i7) & 1048575, obj2);
        R(obj, i6, i7);
    }

    public final int W(int i6) {
        return this.f6982a[i6 + 1];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0040. Please report as an issue. */
    public final void X(Object obj, P p6) {
        int i6;
        int i7;
        int i8;
        int[] iArr = this.f6982a;
        int length = iArr.length;
        Unsafe unsafe = f6981p;
        int i9 = 1048575;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 = i8 + 3) {
            int W6 = W(i11);
            int i12 = iArr[i11];
            int V5 = V(W6);
            if (V5 <= 17) {
                int i13 = iArr[i11 + 2];
                i6 = 1048575;
                int i14 = i13 & 1048575;
                if (i14 != i9) {
                    i10 = unsafe.getInt(obj, i14);
                    i9 = i14;
                }
                i7 = 1 << (i13 >>> 20);
            } else {
                i6 = 1048575;
                i7 = 0;
            }
            int i15 = i11;
            long j = W6 & i6;
            switch (V5) {
                case 0:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.c(i12, u0.f7068c.e(j, obj));
                    }
                case 1:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.g(u0.f7068c.f(j, obj), i12);
                    }
                case 2:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.j(unsafe.getLong(obj, j), i12);
                    }
                case 3:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.q(unsafe.getLong(obj, j), i12);
                    }
                case 4:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.i(i12, unsafe.getInt(obj, j));
                    }
                case 5:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.f(unsafe.getLong(obj, j), i12);
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.e(i12, unsafe.getInt(obj, j));
                    }
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.a(i12, u0.f7068c.c(j, obj));
                    }
                case 8:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        Y(i12, unsafe.getObject(obj, j), p6);
                    }
                case 9:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.k(i12, unsafe.getObject(obj, j), p(i8));
                    }
                case 10:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.b(i12, (AbstractC0880h) unsafe.getObject(obj, j));
                    }
                case 11:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.p(i12, unsafe.getInt(obj, j));
                    }
                case 12:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.d(i12, unsafe.getInt(obj, j));
                    }
                case 13:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.l(i12, unsafe.getInt(obj, j));
                    }
                case 14:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.m(unsafe.getLong(obj, j), i12);
                    }
                case 15:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.n(i12, unsafe.getInt(obj, j));
                    }
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.o(unsafe.getLong(obj, j), i12);
                    }
                case 17:
                    i8 = i15;
                    if ((i7 & i10) != 0) {
                        p6.h(i12, unsafe.getObject(obj, j), p(i8));
                    }
                case 18:
                    i8 = i15;
                    i0.A(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 19:
                    i8 = i15;
                    i0.E(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 20:
                    i8 = i15;
                    i0.H(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 21:
                    i8 = i15;
                    i0.P(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 22:
                    i8 = i15;
                    i0.G(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 23:
                    i8 = i15;
                    i0.D(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 24:
                    i8 = i15;
                    i0.C(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 25:
                    i8 = i15;
                    i0.y(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 26:
                    i8 = i15;
                    i0.N(iArr[i8], (List) unsafe.getObject(obj, j), p6);
                case 27:
                    i8 = i15;
                    i0.I(iArr[i8], (List) unsafe.getObject(obj, j), p6, p(i8));
                case 28:
                    i8 = i15;
                    i0.z(iArr[i8], (List) unsafe.getObject(obj, j), p6);
                case 29:
                    i8 = i15;
                    i0.O(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 30:
                    i8 = i15;
                    i0.B(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 31:
                    i8 = i15;
                    i0.J(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case RecognitionOptions.EAN_13 /* 32 */:
                    i8 = i15;
                    i0.K(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 33:
                    i8 = i15;
                    i0.L(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 34:
                    i8 = i15;
                    i0.M(iArr[i8], (List) unsafe.getObject(obj, j), p6, false);
                case 35:
                    i8 = i15;
                    i0.A(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 36:
                    i8 = i15;
                    i0.E(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 37:
                    i8 = i15;
                    i0.H(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 38:
                    i8 = i15;
                    i0.P(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 39:
                    i8 = i15;
                    i0.G(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 40:
                    i8 = i15;
                    i0.D(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 41:
                    i8 = i15;
                    i0.C(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 42:
                    i8 = i15;
                    i0.y(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 43:
                    i8 = i15;
                    i0.O(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 44:
                    i8 = i15;
                    i0.B(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 45:
                    i8 = i15;
                    i0.J(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 46:
                    i8 = i15;
                    i0.K(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 47:
                    i8 = i15;
                    i0.L(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 48:
                    i8 = i15;
                    i0.M(iArr[i8], (List) unsafe.getObject(obj, j), p6, true);
                case 49:
                    i8 = i15;
                    i0.F(iArr[i8], (List) unsafe.getObject(obj, j), p6, p(i8));
                case 50:
                    i8 = i15;
                    if (unsafe.getObject(obj, j) != null) {
                        Object o6 = o(i8);
                        this.f6994n.getClass();
                        AbstractC0025m0.x(o6);
                        throw null;
                    }
                case 51:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.c(i12, ((Double) u0.f7068c.i(j, obj)).doubleValue());
                    }
                case 52:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.g(((Float) u0.f7068c.i(j, obj)).floatValue(), i12);
                    }
                case 53:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.j(F(j, obj), i12);
                    }
                case 54:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.q(F(j, obj), i12);
                    }
                case 55:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.i(i12, E(j, obj));
                    }
                case 56:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.f(F(j, obj), i12);
                    }
                case 57:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.e(i12, E(j, obj));
                    }
                case 58:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.a(i12, ((Boolean) u0.f7068c.i(j, obj)).booleanValue());
                    }
                case 59:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        Y(i12, unsafe.getObject(obj, j), p6);
                    }
                case 60:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.k(i12, unsafe.getObject(obj, j), p(i8));
                    }
                case 61:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.b(i12, (AbstractC0880h) unsafe.getObject(obj, j));
                    }
                case 62:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.p(i12, E(j, obj));
                    }
                case 63:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.d(i12, E(j, obj));
                    }
                case RecognitionOptions.EAN_8 /* 64 */:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.l(i12, E(j, obj));
                    }
                case 65:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.m(F(j, obj), i12);
                    }
                case 66:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.n(i12, E(j, obj));
                    }
                case 67:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.o(F(j, obj), i12);
                    }
                case 68:
                    i8 = i15;
                    if (u(obj, i12, i8)) {
                        p6.h(i12, unsafe.getObject(obj, j), p(i8));
                    }
                default:
                    i8 = i15;
            }
        }
        ((m0) this.f6993m).getClass();
        ((A) obj).unknownFields.e(p6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i6 = 0;
        while (true) {
            int[] iArr = this.f6982a;
            if (i6 < iArr.length) {
                int W6 = W(i6);
                long j = 1048575 & W6;
                int i7 = iArr[i6];
                switch (V(W6)) {
                    case 0:
                        if (s(i6, obj2)) {
                            t0 t0Var = u0.f7068c;
                            obj3 = obj;
                            t0Var.m(obj3, j, t0Var.e(j, obj2));
                            Q(i6, obj3);
                            break;
                        }
                        break;
                    case 1:
                        if (s(i6, obj2)) {
                            t0 t0Var2 = u0.f7068c;
                            t0Var2.n(obj, j, t0Var2.f(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 2:
                        if (s(i6, obj2)) {
                            u0.o(obj, j, u0.f7068c.h(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 3:
                        if (s(i6, obj2)) {
                            u0.o(obj, j, u0.f7068c.h(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 4:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 5:
                        if (s(i6, obj2)) {
                            u0.o(obj, j, u0.f7068c.h(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (s(i6, obj2)) {
                            t0 t0Var3 = u0.f7068c;
                            t0Var3.k(obj, j, t0Var3.c(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 8:
                        if (s(i6, obj2)) {
                            u0.p(j, obj, u0.f7068c.i(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 9:
                        x(obj, i6, obj2);
                        break;
                    case 10:
                        if (s(i6, obj2)) {
                            u0.p(j, obj, u0.f7068c.i(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 11:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 12:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 13:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 14:
                        if (s(i6, obj2)) {
                            u0.o(obj, j, u0.f7068c.h(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 15:
                        if (s(i6, obj2)) {
                            u0.n(u0.f7068c.g(j, obj2), j, obj);
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (s(i6, obj2)) {
                            u0.o(obj, j, u0.f7068c.h(j, obj2));
                            Q(i6, obj);
                            break;
                        }
                        break;
                    case 17:
                        x(obj, i6, obj2);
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
                        this.f6992l.b(j, obj, obj2);
                        break;
                    case 50:
                        Class cls = i0.f7027a;
                        t0 t0Var4 = u0.f7068c;
                        Object i8 = t0Var4.i(j, obj);
                        Object i9 = t0Var4.i(j, obj2);
                        this.f6994n.getClass();
                        u0.p(j, obj, S.b(i8, i9));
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
                        if (u(obj2, i7, i6)) {
                            u0.p(j, obj, u0.f7068c.i(j, obj2));
                            R(obj, i7, i6);
                            break;
                        }
                        break;
                    case 60:
                        y(obj, i6, obj2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case RecognitionOptions.EAN_8 /* 64 */:
                    case 65:
                    case 66:
                    case 67:
                        if (u(obj2, i7, i6)) {
                            u0.p(j, obj, u0.f7068c.i(j, obj2));
                            R(obj, i7, i6);
                            break;
                        }
                        break;
                    case 68:
                        y(obj, i6, obj2);
                        break;
                }
                obj3 = obj;
                i6 += 3;
                obj = obj3;
            } else {
                i0.w(this.f6993m, obj, obj2);
                return;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void b(Object obj) {
        if (!t(obj)) {
            return;
        }
        if (obj instanceof A) {
            A a6 = (A) obj;
            a6.u(Integer.MAX_VALUE);
            a6.memoizedHashCode = 0;
            a6.o();
        }
        int length = this.f6982a.length;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int W6 = W(i6);
            long j = 1048575 & W6;
            int V5 = V(W6);
            if (V5 != 9) {
                switch (V5) {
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
                        this.f6992l.a(j, obj);
                        break;
                    case 50:
                        Unsafe unsafe = f6981p;
                        Object object = unsafe.getObject(obj, j);
                        if (object != null) {
                            this.f6994n.getClass();
                            ((Q) object).f6976H = false;
                            unsafe.putObject(obj, j, object);
                            break;
                        } else {
                            break;
                        }
                }
            }
            if (s(i6, obj)) {
                p(i6).b(f6981p.getObject(obj, j));
            }
        }
        ((m0) this.f6993m).getClass();
        ((A) obj).unknownFields.f7053e = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ee, code lost:
    
        return false;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Object obj) {
        boolean z3;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        loop0: while (true) {
            boolean z4 = true;
            if (i7 >= this.f6990i) {
                return true;
            }
            int i9 = this.f6989h[i7];
            int[] iArr = this.f6982a;
            int i10 = iArr[i9];
            int W6 = W(i9);
            int i11 = iArr[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i6) {
                if (i12 != 1048575) {
                    i8 = f6981p.getInt(obj, i12);
                }
                i6 = i12;
            }
            if ((268435456 & W6) != 0) {
                if (i6 == 1048575) {
                    z3 = s(i9, obj);
                } else if ((i8 & i13) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    break;
                }
            }
            int V5 = V(W6);
            if (V5 != 9 && V5 != 17) {
                if (V5 != 27) {
                    if (V5 != 60 && V5 != 68) {
                        if (V5 != 49) {
                            if (V5 != 50) {
                                continue;
                            } else {
                                Object i14 = u0.f7068c.i(W6 & 1048575, obj);
                                this.f6994n.getClass();
                                if (!((Q) i14).isEmpty()) {
                                    AbstractC0025m0.x(o(i9));
                                    throw null;
                                }
                            }
                        }
                    } else if (u(obj, i10, i9)) {
                        if (!p(i9).c(u0.f7068c.i(W6 & 1048575, obj))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i7++;
                }
                List list = (List) u0.f7068c.i(W6 & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    h0 p6 = p(i9);
                    for (int i15 = 0; i15 < list.size(); i15++) {
                        if (!p6.c(list.get(i15))) {
                            break loop0;
                        }
                    }
                }
                i7++;
            } else {
                if (i6 == 1048575) {
                    z4 = s(i9, obj);
                } else if ((i13 & i8) == 0) {
                    z4 = false;
                }
                if (z4) {
                    if (!p(i9).c(u0.f7068c.i(W6 & 1048575, obj))) {
                        break;
                    }
                } else {
                    continue;
                }
                i7++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final Object d() {
        this.f6991k.getClass();
        return ((A) this.f6986e).q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final int e(A a6) {
        if (this.f6988g) {
            return r(a6);
        }
        return q(a6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x006c, code lost:
    
        if (r13 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        if (r13 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0044, code lost:
    
        ((com.google.crypto.tink.shaded.protobuf.A) r2).unknownFields = r13;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x007f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:41:0x05d2 A[Catch: all -> 0x0430, TryCatch #1 {all -> 0x0430, blocks: (B:39:0x05cd, B:41:0x05d2, B:42:0x05d7, B:134:0x0424, B:137:0x0433, B:138:0x044c, B:139:0x0466, B:140:0x0480, B:141:0x049c, B:142:0x04b5, B:143:0x04c9, B:144:0x04e3, B:145:0x04ef, B:146:0x050a, B:147:0x0524, B:148:0x053e, B:149:0x0557, B:150:0x0570, B:151:0x0589, B:152:0x05a4, B:157:0x05bf), top: B:38:0x05cd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x05dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05fa A[LOOP:3: B:57:0x05f8->B:58:0x05fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0604  */
    @Override // com.google.crypto.tink.shaded.protobuf.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, C0883k c0883k, C0888p c0888p) {
        X x6;
        int i6;
        int i7;
        int i8;
        C0883k c0883k2;
        int V5;
        M m6;
        X x7 = this;
        Object obj2 = obj;
        C0883k c0883k3 = c0883k;
        C0888p c0888p2 = c0888p;
        c0888p2.getClass();
        l(obj2);
        k0 k0Var = x7.f6993m;
        int[] iArr = x7.f6989h;
        int i9 = x7.j;
        int i10 = x7.f6990i;
        l0 l0Var = null;
        while (true) {
            try {
                int a6 = c0883k3.a();
                if (a6 >= x7.f6984c && a6 <= x7.f6985d) {
                    i8 = x7.S(a6, 0);
                } else {
                    i8 = -1;
                }
                int i11 = i8;
                if (i11 < 0) {
                    if (a6 == Integer.MAX_VALUE) {
                        while (i10 < i9) {
                            x7.m(obj2, iArr[i10], l0Var);
                            i10++;
                        }
                        if (l0Var != null) {
                            ((m0) k0Var).getClass();
                        }
                    } else {
                        k0Var.getClass();
                        if (l0Var == null) {
                            l0Var = k0Var.a(obj2);
                        }
                        if (!k0Var.b(l0Var, c0883k3)) {
                            while (i10 < i9) {
                                x7.m(obj2, iArr[i10], l0Var);
                                i10++;
                            }
                        }
                    }
                } else {
                    int W6 = x7.W(i11);
                    try {
                        V5 = V(W6);
                        m6 = x7.f6992l;
                    } catch (G.a unused) {
                        x6 = x7;
                        c0883k2 = c0883k3;
                        i6 = i10;
                    }
                    switch (V5) {
                        case 0:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D4 = D(W6);
                            c0883k2.v(1);
                            Object obj3 = obj2;
                            try {
                                u0.f7068c.m(obj3, D4, c0883k2.f7038a.p());
                                obj2 = obj3;
                                x6.Q(i11, obj2);
                            } catch (G.a unused2) {
                                obj2 = obj3;
                                try {
                                    k0Var.getClass();
                                    if (l0Var == null) {
                                    }
                                    if (!k0Var.b(l0Var, c0883k2)) {
                                    }
                                    x7 = x6;
                                    c0883k3 = c0883k2;
                                    i10 = i6;
                                    c0888p2 = c0888p;
                                } catch (Throwable th) {
                                    th = th;
                                    for (i7 = i6; i7 < i9; i7++) {
                                        x6.m(obj2, iArr[i7], l0Var);
                                    }
                                    if (l0Var != null) {
                                        ((m0) k0Var).getClass();
                                        ((A) obj2).unknownFields = l0Var;
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = obj3;
                                while (i7 < i9) {
                                }
                                if (l0Var != null) {
                                }
                                throw th;
                            }
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                            break;
                        case 1:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D5 = D(W6);
                            c0883k2.v(5);
                            u0.f7068c.n(obj2, D5, c0883k2.f7038a.t());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 2:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D6 = D(W6);
                            c0883k2.v(0);
                            u0.o(obj2, D6, c0883k2.f7038a.v());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 3:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D7 = D(W6);
                            c0883k2.v(0);
                            u0.o(obj2, D7, c0883k2.f7038a.E());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 4:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D8 = D(W6);
                            c0883k2.v(0);
                            u0.n(c0883k2.f7038a.u(), D8, obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 5:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D9 = D(W6);
                            c0883k2.v(1);
                            u0.o(obj2, D9, c0883k2.f7038a.s());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D10 = D(W6);
                            c0883k2.v(5);
                            u0.n(c0883k2.f7038a.r(), D10, obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D11 = D(W6);
                            c0883k2.v(0);
                            u0.f7068c.k(obj2, D11, c0883k2.f7038a.m());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 8:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            x6.N(obj2, W6, c0883k2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 9:
                            c0883k2 = c0883k3;
                            C0888p c0888p3 = c0888p2;
                            i6 = i10;
                            x6 = x7;
                            AbstractC0873a abstractC0873a = (AbstractC0873a) x6.z(i11, obj2);
                            h0 p6 = x6.p(i11);
                            c0883k2.v(2);
                            c0883k2.c(abstractC0873a, p6, c0888p3);
                            x6.T(obj2, i11, abstractC0873a);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 10:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            u0.p(D(W6), obj2, c0883k2.e());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 11:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D12 = D(W6);
                            c0883k2.v(0);
                            u0.n(c0883k2.f7038a.D(), D12, obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 12:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            c0883k2.v(0);
                            int q6 = c0883k2.f7038a.q();
                            x6.n(i11);
                            u0.n(q6, D(W6), obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 13:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D13 = D(W6);
                            c0883k2.v(5);
                            u0.n(c0883k2.f7038a.w(), D13, obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 14:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D14 = D(W6);
                            c0883k2.v(1);
                            u0.o(obj2, D14, c0883k2.f7038a.x());
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 15:
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x6 = x7;
                            long D15 = D(W6);
                            c0883k2.v(0);
                            u0.n(c0883k2.f7038a.y(), D15, obj2);
                            x6.Q(i11, obj2);
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            long D16 = D(W6);
                            c0883k2.v(0);
                            i6 = i10;
                            try {
                                u0.o(obj2, D16, c0883k2.f7038a.z());
                                x6.Q(i11, obj2);
                            } catch (G.a unused3) {
                                k0Var.getClass();
                                if (l0Var == null) {
                                }
                                if (!k0Var.b(l0Var, c0883k2)) {
                                }
                                x7 = x6;
                                c0883k3 = c0883k2;
                                i10 = i6;
                                c0888p2 = c0888p;
                            }
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                            break;
                        case 17:
                            c0883k2 = c0883k3;
                            C0888p c0888p4 = c0888p2;
                            x6 = x7;
                            AbstractC0873a abstractC0873a2 = (AbstractC0873a) x6.z(i11, obj2);
                            h0 p7 = x6.p(i11);
                            c0883k2.v(3);
                            c0883k2.b(abstractC0873a2, p7, c0888p4);
                            x6.T(obj2, i11, abstractC0873a2);
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 18:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.g(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 19:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.k(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 20:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.m(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 21:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.t(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 22:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.l(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 23:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.j(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 24:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.i(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 25:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            c0883k2.d(m6.c(D(W6), obj2));
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 26:
                            c0883k2 = c0883k3;
                            x6 = x7;
                            try {
                                x6.O(obj2, W6, c0883k2);
                                i6 = i10;
                            } catch (G.a unused4) {
                                i6 = i10;
                                k0Var.getClass();
                                if (l0Var == null) {
                                }
                                if (!k0Var.b(l0Var, c0883k2)) {
                                }
                                x7 = x6;
                                c0883k3 = c0883k2;
                                i10 = i6;
                                c0888p2 = c0888p;
                            } catch (Throwable th3) {
                                th = th3;
                                i6 = i10;
                                while (i7 < i9) {
                                }
                                if (l0Var != null) {
                                }
                                throw th;
                            }
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                            break;
                        case 27:
                            try {
                            } catch (G.a unused5) {
                                x6 = x7;
                                c0883k2 = c0883k3;
                                i6 = i10;
                                k0Var.getClass();
                                if (l0Var == null) {
                                }
                                if (!k0Var.b(l0Var, c0883k2)) {
                                }
                                x7 = x6;
                                c0883k3 = c0883k2;
                                i10 = i6;
                                c0888p2 = c0888p;
                            }
                            try {
                                x7.M(obj2, W6, c0883k3, x7.p(i11), c0888p);
                                c0883k2 = c0883k3;
                                x6 = x7;
                                i6 = i10;
                            } catch (G.a unused6) {
                                c0883k2 = c0883k3;
                                x6 = x7;
                                i6 = i10;
                                k0Var.getClass();
                                if (l0Var == null) {
                                }
                                if (!k0Var.b(l0Var, c0883k2)) {
                                }
                                x7 = x6;
                                c0883k3 = c0883k2;
                                i10 = i6;
                                c0888p2 = c0888p;
                            }
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                            break;
                        case 28:
                            c0883k3.f(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 29:
                            c0883k3.s(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 30:
                            c0883k3.h(m6.c(W6 & 1048575, obj2));
                            x7.n(i11);
                            Class cls = i0.f7027a;
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 31:
                            c0883k3.n(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case RecognitionOptions.EAN_13 /* 32 */:
                            c0883k3.o(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 33:
                            c0883k3.p(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 34:
                            c0883k3.q(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 35:
                            c0883k3.g(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 36:
                            c0883k3.k(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 37:
                            c0883k3.m(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 38:
                            c0883k3.t(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 39:
                            c0883k3.l(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 40:
                            c0883k3.j(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 41:
                            c0883k3.i(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 42:
                            c0883k3.d(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 43:
                            c0883k3.s(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 44:
                            c0883k3.h(m6.c(W6 & 1048575, obj2));
                            x7.n(i11);
                            Class cls2 = i0.f7027a;
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 45:
                            c0883k3.n(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 46:
                            c0883k3.o(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 47:
                            c0883k3.p(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 48:
                            c0883k3.q(m6.c(W6 & 1048575, obj2));
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 49:
                            C0883k c0883k4 = c0883k3;
                            try {
                                x7.L(obj2, W6 & 1048575, c0883k4, x7.p(i11), c0888p);
                                c0883k3 = c0883k4;
                                x6 = x7;
                                c0883k2 = c0883k3;
                                i6 = i10;
                            } catch (G.a unused7) {
                                x6 = x7;
                                c0883k2 = c0883k4;
                                i6 = i10;
                                k0Var.getClass();
                                if (l0Var == null) {
                                    l0Var = k0Var.a(obj2);
                                }
                                if (!k0Var.b(l0Var, c0883k2)) {
                                    for (int i12 = i6; i12 < i9; i12++) {
                                        x6.m(obj2, iArr[i12], l0Var);
                                    }
                                    if (l0Var != null) {
                                        ((A) obj2).unknownFields = l0Var;
                                        return;
                                    }
                                    return;
                                }
                                x7 = x6;
                                c0883k3 = c0883k2;
                                i10 = i6;
                                c0888p2 = c0888p;
                            }
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 50:
                            x7.w(obj2, i11, x7.o(i11));
                            throw null;
                            break;
                        case 51:
                            c0883k3.v(1);
                            u0.p(W6 & 1048575, obj2, Double.valueOf(c0883k3.f7038a.p()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 52:
                            c0883k3.v(5);
                            u0.p(W6 & 1048575, obj2, Float.valueOf(c0883k3.f7038a.t()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 53:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Long.valueOf(c0883k3.f7038a.v()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 54:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Long.valueOf(c0883k3.f7038a.E()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 55:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(c0883k3.f7038a.u()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 56:
                            c0883k3.v(1);
                            u0.p(W6 & 1048575, obj2, Long.valueOf(c0883k3.f7038a.s()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 57:
                            c0883k3.v(5);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(c0883k3.f7038a.r()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 58:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Boolean.valueOf(c0883k3.f7038a.m()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 59:
                            x7.N(obj2, W6, c0883k3);
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 60:
                            AbstractC0873a abstractC0873a3 = (AbstractC0873a) x7.A(obj2, a6, i11);
                            h0 p8 = x7.p(i11);
                            c0883k3.v(2);
                            c0883k3.c(abstractC0873a3, p8, c0888p2);
                            x7.U(obj2, a6, abstractC0873a3, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 61:
                            u0.p(W6 & 1048575, obj2, c0883k3.e());
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 62:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(c0883k3.f7038a.D()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 63:
                            c0883k3.v(0);
                            int q7 = c0883k3.f7038a.q();
                            x7.n(i11);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(q7));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case RecognitionOptions.EAN_8 /* 64 */:
                            c0883k3.v(5);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(c0883k3.f7038a.w()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 65:
                            c0883k3.v(1);
                            u0.p(W6 & 1048575, obj2, Long.valueOf(c0883k3.f7038a.x()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 66:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Integer.valueOf(c0883k3.f7038a.y()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 67:
                            c0883k3.v(0);
                            u0.p(W6 & 1048575, obj2, Long.valueOf(c0883k3.f7038a.z()));
                            x7.R(obj2, a6, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        case 68:
                            AbstractC0873a abstractC0873a4 = (AbstractC0873a) x7.A(obj2, a6, i11);
                            h0 p9 = x7.p(i11);
                            c0883k3.v(3);
                            c0883k3.b(abstractC0873a4, p9, c0888p2);
                            x7.U(obj2, a6, abstractC0873a4, i11);
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                        default:
                            if (l0Var == null) {
                                try {
                                    l0Var = k0Var.a(obj2);
                                } catch (G.a unused8) {
                                    x6 = x7;
                                    c0883k2 = c0883k3;
                                    i6 = i10;
                                    k0Var.getClass();
                                    if (l0Var == null) {
                                    }
                                    if (!k0Var.b(l0Var, c0883k2)) {
                                    }
                                    x7 = x6;
                                    c0883k3 = c0883k2;
                                    i10 = i6;
                                    c0888p2 = c0888p;
                                }
                            }
                            if (!k0Var.b(l0Var, c0883k3)) {
                                while (i10 < i9) {
                                    x7.m(obj2, iArr[i10], l0Var);
                                    i10++;
                                }
                                break;
                            }
                            x6 = x7;
                            c0883k2 = c0883k3;
                            i6 = i10;
                            x7 = x6;
                            c0883k3 = c0883k2;
                            i10 = i6;
                            c0888p2 = c0888p;
                            break;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                x6 = x7;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.i0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.i0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.i0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.i0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r7, r12) == r5.c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.f(r7, r12)) == java.lang.Float.floatToIntBits(r5.f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.e(r7, r12)) == java.lang.Double.doubleToLongBits(r5.e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.i0.x(r9.i(r7, r12), r9.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    @Override // com.google.crypto.tink.shaded.protobuf.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(A a6, A a7) {
        int[] iArr = this.f6982a;
        int length = iArr.length;
        int i6 = 0;
        while (true) {
            boolean z3 = true;
            if (i6 < length) {
                int W6 = W(i6);
                long j = W6 & 1048575;
                switch (V(W6)) {
                    case 0:
                        if (k(a6, a7, i6)) {
                            t0 t0Var = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 1:
                        if (k(a6, a7, i6)) {
                            t0 t0Var2 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 2:
                        if (k(a6, a7, i6)) {
                            t0 t0Var3 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 3:
                        if (k(a6, a7, i6)) {
                            t0 t0Var4 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 4:
                        if (k(a6, a7, i6)) {
                            t0 t0Var5 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 5:
                        if (k(a6, a7, i6)) {
                            t0 t0Var6 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (k(a6, a7, i6)) {
                            t0 t0Var7 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (k(a6, a7, i6)) {
                            t0 t0Var8 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 8:
                        if (k(a6, a7, i6)) {
                            t0 t0Var9 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 9:
                        if (k(a6, a7, i6)) {
                            t0 t0Var10 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 10:
                        if (k(a6, a7, i6)) {
                            t0 t0Var11 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 11:
                        if (k(a6, a7, i6)) {
                            t0 t0Var12 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 12:
                        if (k(a6, a7, i6)) {
                            t0 t0Var13 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 13:
                        if (k(a6, a7, i6)) {
                            t0 t0Var14 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 14:
                        if (k(a6, a7, i6)) {
                            t0 t0Var15 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 15:
                        if (k(a6, a7, i6)) {
                            t0 t0Var16 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (k(a6, a7, i6)) {
                            t0 t0Var17 = u0.f7068c;
                            break;
                        }
                        z3 = false;
                        break;
                    case 17:
                        if (k(a6, a7, i6)) {
                            t0 t0Var18 = u0.f7068c;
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
                        t0 t0Var19 = u0.f7068c;
                        z3 = i0.x(t0Var19.i(j, a6), t0Var19.i(j, a7));
                        break;
                    case 50:
                        t0 t0Var20 = u0.f7068c;
                        z3 = i0.x(t0Var20.i(j, a6), t0Var20.i(j, a7));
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
                        t0 t0Var21 = u0.f7068c;
                        if (t0Var21.g(j6, a6) == t0Var21.g(j6, a7)) {
                            break;
                        }
                        z3 = false;
                        break;
                }
                if (z3) {
                    i6 += 3;
                }
            } else {
                m0 m0Var = (m0) this.f6993m;
                m0Var.getClass();
                l0 l0Var = a6.unknownFields;
                m0Var.getClass();
                if (l0Var.equals(a7.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void h(Object obj, P p6) {
        p6.getClass();
        y0 y0Var = y0.ASCENDING;
        y0 y0Var2 = y0.DESCENDING;
        S s6 = this.f6994n;
        int[] iArr = this.f6982a;
        k0 k0Var = this.f6993m;
        if (y0Var == y0Var2) {
            ((m0) k0Var).getClass();
            ((A) obj).unknownFields.e(p6);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int W6 = W(length);
                int i6 = iArr[length];
                switch (V(W6)) {
                    case 0:
                        if (s(length, obj)) {
                            p6.c(i6, u0.f7068c.e(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (s(length, obj)) {
                            p6.g(u0.f7068c.f(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (s(length, obj)) {
                            p6.j(u0.f7068c.h(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (s(length, obj)) {
                            p6.q(u0.f7068c.h(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (s(length, obj)) {
                            p6.i(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (s(length, obj)) {
                            p6.f(u0.f7068c.h(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (s(length, obj)) {
                            p6.e(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (s(length, obj)) {
                            p6.a(i6, u0.f7068c.c(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (s(length, obj)) {
                            Y(i6, u0.f7068c.i(W6 & 1048575, obj), p6);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (s(length, obj)) {
                            p6.k(i6, u0.f7068c.i(W6 & 1048575, obj), p(length));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (s(length, obj)) {
                            p6.b(i6, (AbstractC0880h) u0.f7068c.i(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (s(length, obj)) {
                            p6.p(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (s(length, obj)) {
                            p6.d(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (s(length, obj)) {
                            p6.l(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (s(length, obj)) {
                            p6.m(u0.f7068c.h(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (s(length, obj)) {
                            p6.n(i6, u0.f7068c.g(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (s(length, obj)) {
                            p6.o(u0.f7068c.h(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (s(length, obj)) {
                            p6.h(i6, u0.f7068c.i(W6 & 1048575, obj), p(length));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        i0.A(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 19:
                        i0.E(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 20:
                        i0.H(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 21:
                        i0.P(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 22:
                        i0.G(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 23:
                        i0.D(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 24:
                        i0.C(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 25:
                        i0.y(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 26:
                        i0.N(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6);
                        break;
                    case 27:
                        i0.I(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, p(length));
                        break;
                    case 28:
                        i0.z(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6);
                        break;
                    case 29:
                        i0.O(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 30:
                        i0.B(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 31:
                        i0.J(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        i0.K(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 33:
                        i0.L(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 34:
                        i0.M(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, false);
                        break;
                    case 35:
                        i0.A(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 36:
                        i0.E(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 37:
                        i0.H(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 38:
                        i0.P(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 39:
                        i0.G(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 40:
                        i0.D(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 41:
                        i0.C(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 42:
                        i0.y(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 43:
                        i0.O(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 44:
                        i0.B(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 45:
                        i0.J(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 46:
                        i0.K(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 47:
                        i0.L(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 48:
                        i0.M(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, true);
                        break;
                    case 49:
                        i0.F(iArr[length], (List) u0.f7068c.i(W6 & 1048575, obj), p6, p(length));
                        break;
                    case 50:
                        if (u0.f7068c.i(W6 & 1048575, obj) != null) {
                            Object o6 = o(length);
                            s6.getClass();
                            AbstractC0025m0.x(o6);
                            throw null;
                        }
                        break;
                    case 51:
                        if (u(obj, i6, length)) {
                            p6.c(i6, ((Double) u0.f7068c.i(W6 & 1048575, obj)).doubleValue());
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (u(obj, i6, length)) {
                            p6.g(((Float) u0.f7068c.i(W6 & 1048575, obj)).floatValue(), i6);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (u(obj, i6, length)) {
                            p6.j(F(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (u(obj, i6, length)) {
                            p6.q(F(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (u(obj, i6, length)) {
                            p6.i(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (u(obj, i6, length)) {
                            p6.f(F(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (u(obj, i6, length)) {
                            p6.e(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (u(obj, i6, length)) {
                            p6.a(i6, ((Boolean) u0.f7068c.i(W6 & 1048575, obj)).booleanValue());
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (u(obj, i6, length)) {
                            Y(i6, u0.f7068c.i(W6 & 1048575, obj), p6);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (u(obj, i6, length)) {
                            p6.k(i6, u0.f7068c.i(W6 & 1048575, obj), p(length));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (u(obj, i6, length)) {
                            p6.b(i6, (AbstractC0880h) u0.f7068c.i(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (u(obj, i6, length)) {
                            p6.p(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (u(obj, i6, length)) {
                            p6.d(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (u(obj, i6, length)) {
                            p6.l(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (u(obj, i6, length)) {
                            p6.m(F(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (u(obj, i6, length)) {
                            p6.n(i6, E(W6 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (u(obj, i6, length)) {
                            p6.o(F(W6 & 1048575, obj), i6);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (u(obj, i6, length)) {
                            p6.h(i6, u0.f7068c.i(W6 & 1048575, obj), p(length));
                            break;
                        } else {
                            break;
                        }
                }
            }
            return;
        }
        if (this.f6988g) {
            int length2 = iArr.length;
            for (int i7 = 0; i7 < length2; i7 += 3) {
                int W7 = W(i7);
                int i8 = iArr[i7];
                switch (V(W7)) {
                    case 0:
                        if (s(i7, obj)) {
                            p6.c(i8, u0.f7068c.e(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (s(i7, obj)) {
                            p6.g(u0.f7068c.f(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (s(i7, obj)) {
                            p6.j(u0.f7068c.h(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (s(i7, obj)) {
                            p6.q(u0.f7068c.h(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (s(i7, obj)) {
                            p6.i(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (s(i7, obj)) {
                            p6.f(u0.f7068c.h(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (s(i7, obj)) {
                            p6.e(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (s(i7, obj)) {
                            p6.a(i8, u0.f7068c.c(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (s(i7, obj)) {
                            Y(i8, u0.f7068c.i(W7 & 1048575, obj), p6);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (s(i7, obj)) {
                            p6.k(i8, u0.f7068c.i(W7 & 1048575, obj), p(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (s(i7, obj)) {
                            p6.b(i8, (AbstractC0880h) u0.f7068c.i(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (s(i7, obj)) {
                            p6.p(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (s(i7, obj)) {
                            p6.d(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (s(i7, obj)) {
                            p6.l(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (s(i7, obj)) {
                            p6.m(u0.f7068c.h(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (s(i7, obj)) {
                            p6.n(i8, u0.f7068c.g(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (s(i7, obj)) {
                            p6.o(u0.f7068c.h(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (s(i7, obj)) {
                            p6.h(i8, u0.f7068c.i(W7 & 1048575, obj), p(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        i0.A(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 19:
                        i0.E(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 20:
                        i0.H(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 21:
                        i0.P(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 22:
                        i0.G(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 23:
                        i0.D(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 24:
                        i0.C(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 25:
                        i0.y(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 26:
                        i0.N(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6);
                        break;
                    case 27:
                        i0.I(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, p(i7));
                        break;
                    case 28:
                        i0.z(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6);
                        break;
                    case 29:
                        i0.O(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 30:
                        i0.B(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 31:
                        i0.J(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        i0.K(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 33:
                        i0.L(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 34:
                        i0.M(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, false);
                        break;
                    case 35:
                        i0.A(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 36:
                        i0.E(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 37:
                        i0.H(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 38:
                        i0.P(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 39:
                        i0.G(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 40:
                        i0.D(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 41:
                        i0.C(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 42:
                        i0.y(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 43:
                        i0.O(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 44:
                        i0.B(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 45:
                        i0.J(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 46:
                        i0.K(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 47:
                        i0.L(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 48:
                        i0.M(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, true);
                        break;
                    case 49:
                        i0.F(iArr[i7], (List) u0.f7068c.i(W7 & 1048575, obj), p6, p(i7));
                        break;
                    case 50:
                        if (u0.f7068c.i(W7 & 1048575, obj) != null) {
                            Object o7 = o(i7);
                            s6.getClass();
                            AbstractC0025m0.x(o7);
                            throw null;
                        }
                        break;
                    case 51:
                        if (u(obj, i8, i7)) {
                            p6.c(i8, ((Double) u0.f7068c.i(W7 & 1048575, obj)).doubleValue());
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (u(obj, i8, i7)) {
                            p6.g(((Float) u0.f7068c.i(W7 & 1048575, obj)).floatValue(), i8);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (u(obj, i8, i7)) {
                            p6.j(F(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (u(obj, i8, i7)) {
                            p6.q(F(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (u(obj, i8, i7)) {
                            p6.i(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (u(obj, i8, i7)) {
                            p6.f(F(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (u(obj, i8, i7)) {
                            p6.e(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (u(obj, i8, i7)) {
                            p6.a(i8, ((Boolean) u0.f7068c.i(W7 & 1048575, obj)).booleanValue());
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (u(obj, i8, i7)) {
                            Y(i8, u0.f7068c.i(W7 & 1048575, obj), p6);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (u(obj, i8, i7)) {
                            p6.k(i8, u0.f7068c.i(W7 & 1048575, obj), p(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (u(obj, i8, i7)) {
                            p6.b(i8, (AbstractC0880h) u0.f7068c.i(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (u(obj, i8, i7)) {
                            p6.p(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (u(obj, i8, i7)) {
                            p6.d(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (u(obj, i8, i7)) {
                            p6.l(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (u(obj, i8, i7)) {
                            p6.m(F(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (u(obj, i8, i7)) {
                            p6.n(i8, E(W7 & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (u(obj, i8, i7)) {
                            p6.o(F(W7 & 1048575, obj), i8);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (u(obj, i8, i7)) {
                            p6.h(i8, u0.f7068c.i(W7 & 1048575, obj), p(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            ((m0) k0Var).getClass();
            ((A) obj).unknownFields.e(p6);
            return;
        }
        X(obj, p6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void i(Object obj, byte[] bArr, int i6, int i7, com.google.android.gms.internal.auth.D d6) {
        if (this.f6988g) {
            J(obj, bArr, i6, i7, d6);
        } else {
            I(obj, bArr, i6, i7, 0, d6);
        }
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
    @Override // com.google.crypto.tink.shaded.protobuf.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(A a6) {
        int i6;
        int b6;
        int i7;
        int[] iArr = this.f6982a;
        int length = iArr.length;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int W6 = W(i9);
            int i10 = iArr[i9];
            long j = 1048575 & W6;
            int i11 = 1237;
            int i12 = 37;
            switch (V(W6)) {
                case 0:
                    i6 = i8 * 53;
                    b6 = F.b(Double.doubleToLongBits(u0.f7068c.e(j, a6)));
                    i8 = b6 + i6;
                    break;
                case 1:
                    i6 = i8 * 53;
                    b6 = Float.floatToIntBits(u0.f7068c.f(j, a6));
                    i8 = b6 + i6;
                    break;
                case 2:
                    i6 = i8 * 53;
                    b6 = F.b(u0.f7068c.h(j, a6));
                    i8 = b6 + i6;
                    break;
                case 3:
                    i6 = i8 * 53;
                    b6 = F.b(u0.f7068c.h(j, a6));
                    i8 = b6 + i6;
                    break;
                case 4:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case 5:
                    i6 = i8 * 53;
                    b6 = F.b(u0.f7068c.h(j, a6));
                    i8 = b6 + i6;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i7 = i8 * 53;
                    boolean c6 = u0.f7068c.c(j, a6);
                    Charset charset = F.f6965a;
                    break;
                case 8:
                    i6 = i8 * 53;
                    b6 = ((String) u0.f7068c.i(j, a6)).hashCode();
                    i8 = b6 + i6;
                    break;
                case 9:
                    Object i13 = u0.f7068c.i(j, a6);
                    if (i13 != null) {
                        i12 = i13.hashCode();
                    }
                    i8 = (i8 * 53) + i12;
                    break;
                case 10:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.i(j, a6).hashCode();
                    i8 = b6 + i6;
                    break;
                case 11:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case 12:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case 13:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case 14:
                    i6 = i8 * 53;
                    b6 = F.b(u0.f7068c.h(j, a6));
                    i8 = b6 + i6;
                    break;
                case 15:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.g(j, a6);
                    i8 = b6 + i6;
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    i6 = i8 * 53;
                    b6 = F.b(u0.f7068c.h(j, a6));
                    i8 = b6 + i6;
                    break;
                case 17:
                    Object i14 = u0.f7068c.i(j, a6);
                    if (i14 != null) {
                        i12 = i14.hashCode();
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
                    b6 = u0.f7068c.i(j, a6).hashCode();
                    i8 = b6 + i6;
                    break;
                case 50:
                    i6 = i8 * 53;
                    b6 = u0.f7068c.i(j, a6).hashCode();
                    i8 = b6 + i6;
                    break;
                case 51:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(Double.doubleToLongBits(((Double) u0.f7068c.i(j, a6)).doubleValue()));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = Float.floatToIntBits(((Float) u0.f7068c.i(j, a6)).floatValue());
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(F(j, a6));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(F(j, a6));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(F(j, a6));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (u(a6, i10, i9)) {
                        i7 = i8 * 53;
                        boolean booleanValue = ((Boolean) u0.f7068c.i(j, a6)).booleanValue();
                        Charset charset2 = F.f6965a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = ((String) u0.f7068c.i(j, a6)).hashCode();
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = u0.f7068c.i(j, a6).hashCode();
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = u0.f7068c.i(j, a6).hashCode();
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case RecognitionOptions.EAN_8 /* 64 */:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(F(j, a6));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = E(j, a6);
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = F.b(F(j, a6));
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (u(a6, i10, i9)) {
                        i6 = i8 * 53;
                        b6 = u0.f7068c.i(j, a6).hashCode();
                        i8 = b6 + i6;
                        break;
                    } else {
                        break;
                    }
            }
        }
        ((m0) this.f6993m).getClass();
        return a6.unknownFields.hashCode() + (i8 * 53);
    }

    public final boolean k(A a6, A a7, int i6) {
        if (s(i6, a6) == s(i6, a7)) {
            return true;
        }
        return false;
    }

    public final void m(Object obj, int i6, Object obj2) {
        int i7 = this.f6982a[i6];
        if (u0.f7068c.i(W(i6) & 1048575, obj) == null) {
            return;
        }
        n(i6);
    }

    public final void n(int i6) {
        if (this.f6983b[((i6 / 3) * 2) + 1] == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public final Object o(int i6) {
        return this.f6983b[(i6 / 3) * 2];
    }

    public final h0 p(int i6) {
        int i7 = (i6 / 3) * 2;
        Object[] objArr = this.f6983b;
        h0 h0Var = (h0) objArr[i7];
        if (h0Var != null) {
            return h0Var;
        }
        h0 a6 = e0.f7004c.a((Class) objArr[i7 + 1]);
        objArr[i7] = a6;
        return a6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003c. Please report as an issue. */
    public final int q(A a6) {
        int i6;
        int h6;
        int j;
        int h7;
        int f2;
        int d6;
        int h8;
        int g6;
        int B6;
        int h9;
        int i7;
        Unsafe unsafe = f6981p;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f6982a;
            if (i10 < iArr.length) {
                int W6 = W(i10);
                int i13 = iArr[i10];
                int V5 = V(W6);
                if (V5 <= 17) {
                    int i14 = iArr[i10 + 2];
                    int i15 = i14 & i8;
                    i6 = 1 << (i14 >>> 20);
                    if (i15 != i9) {
                        i12 = unsafe.getInt(a6, i15);
                        i9 = i15;
                    }
                } else {
                    i6 = 0;
                }
                long j6 = W6 & i8;
                switch (V5) {
                    case 0:
                        if ((i12 & i6) != 0) {
                            i11 = AbstractC0025m0.A(i13, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if ((i12 & i6) != 0) {
                            i11 = AbstractC0025m0.A(i13, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if ((i6 & i12) != 0) {
                            long j7 = unsafe.getLong(a6, j6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j(j7);
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if ((i6 & i12) != 0) {
                            long j8 = unsafe.getLong(a6, j6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j(j8);
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if ((i6 & i12) != 0) {
                            int i16 = unsafe.getInt(a6, j6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.f(i16);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if ((i12 & i6) != 0) {
                            d6 = C0884l.d(i13);
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if ((i12 & i6) != 0) {
                            d6 = C0884l.c(i13);
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if ((i12 & i6) != 0) {
                            i11 = AbstractC0025m0.A(i13, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if ((i6 & i12) == 0) {
                            break;
                        } else {
                            Object object = unsafe.getObject(a6, j6);
                            if (object instanceof AbstractC0880h) {
                                int h10 = C0884l.h(i13);
                                int size = ((AbstractC0880h) object).size();
                                B6 = AbstractC0025m0.B(size, size, h10, i11);
                                i11 = B6;
                                break;
                            } else {
                                h8 = C0884l.h(i13);
                                g6 = C0884l.g((String) object);
                                B6 = g6 + h8 + i11;
                                i11 = B6;
                            }
                        }
                    case 9:
                        if ((i6 & i12) != 0) {
                            Object object2 = unsafe.getObject(a6, j6);
                            h0 p6 = p(i10);
                            Class cls = i0.f7027a;
                            int h11 = C0884l.h(i13);
                            int b6 = ((AbstractC0873a) object2).b(p6);
                            i11 = AbstractC0025m0.B(b6, b6, h11, i11);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if ((i6 & i12) != 0) {
                            d6 = C0884l.a(i13, (AbstractC0880h) unsafe.getObject(a6, j6));
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if ((i6 & i12) != 0) {
                            int i17 = unsafe.getInt(a6, j6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.i(i17);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if ((i6 & i12) != 0) {
                            int i18 = unsafe.getInt(a6, j6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.f(i18);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if ((i12 & i6) != 0) {
                            i11 = AbstractC0025m0.A(i13, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if ((i12 & i6) != 0) {
                            i11 = AbstractC0025m0.A(i13, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if ((i6 & i12) != 0) {
                            int i19 = unsafe.getInt(a6, j6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.i((i19 >> 31) ^ (i19 << 1));
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if ((i6 & i12) != 0) {
                            long j9 = unsafe.getLong(a6, j6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j((j9 >> 63) ^ (j9 << 1));
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if ((i6 & i12) != 0) {
                            d6 = C0884l.e(i13, (AbstractC0873a) unsafe.getObject(a6, j6), p(i10));
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        d6 = i0.f(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 19:
                        d6 = i0.d(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 20:
                        d6 = i0.j(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 21:
                        d6 = i0.t(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 22:
                        d6 = i0.h(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 23:
                        d6 = i0.f(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 24:
                        d6 = i0.d(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 25:
                        List list = (List) unsafe.getObject(a6, j6);
                        Class cls2 = i0.f7027a;
                        int size2 = list.size();
                        if (size2 == 0) {
                            h9 = 0;
                        } else {
                            h9 = (C0884l.h(i13) + 1) * size2;
                        }
                        i11 += h9;
                        break;
                    case 26:
                        d6 = i0.q(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 27:
                        d6 = i0.l(i13, (List) unsafe.getObject(a6, j6), p(i10));
                        i11 += d6;
                        break;
                    case 28:
                        d6 = i0.a(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 29:
                        d6 = i0.r(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 30:
                        d6 = i0.b(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 31:
                        d6 = i0.d(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        d6 = i0.f(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 33:
                        d6 = i0.m(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 34:
                        d6 = i0.o(i13, (List) unsafe.getObject(a6, j6));
                        i11 += d6;
                        break;
                    case 35:
                        int g7 = i0.g((List) unsafe.getObject(a6, j6));
                        if (g7 > 0) {
                            i11 = AbstractC0025m0.B(g7, C0884l.h(i13), g7, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int e5 = i0.e((List) unsafe.getObject(a6, j6));
                        if (e5 > 0) {
                            i11 = AbstractC0025m0.B(e5, C0884l.h(i13), e5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int k6 = i0.k((List) unsafe.getObject(a6, j6));
                        if (k6 > 0) {
                            i11 = AbstractC0025m0.B(k6, C0884l.h(i13), k6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int u6 = i0.u((List) unsafe.getObject(a6, j6));
                        if (u6 > 0) {
                            i11 = AbstractC0025m0.B(u6, C0884l.h(i13), u6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int i20 = i0.i((List) unsafe.getObject(a6, j6));
                        if (i20 > 0) {
                            i11 = AbstractC0025m0.B(i20, C0884l.h(i13), i20, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int g8 = i0.g((List) unsafe.getObject(a6, j6));
                        if (g8 > 0) {
                            i11 = AbstractC0025m0.B(g8, C0884l.h(i13), g8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int e6 = i0.e((List) unsafe.getObject(a6, j6));
                        if (e6 > 0) {
                            i11 = AbstractC0025m0.B(e6, C0884l.h(i13), e6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list2 = (List) unsafe.getObject(a6, j6);
                        Class cls3 = i0.f7027a;
                        int size3 = list2.size();
                        if (size3 > 0) {
                            i11 = AbstractC0025m0.B(size3, C0884l.h(i13), size3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int s6 = i0.s((List) unsafe.getObject(a6, j6));
                        if (s6 > 0) {
                            i11 = AbstractC0025m0.B(s6, C0884l.h(i13), s6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int c6 = i0.c((List) unsafe.getObject(a6, j6));
                        if (c6 > 0) {
                            i11 = AbstractC0025m0.B(c6, C0884l.h(i13), c6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int e7 = i0.e((List) unsafe.getObject(a6, j6));
                        if (e7 > 0) {
                            i11 = AbstractC0025m0.B(e7, C0884l.h(i13), e7, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int g9 = i0.g((List) unsafe.getObject(a6, j6));
                        if (g9 > 0) {
                            i11 = AbstractC0025m0.B(g9, C0884l.h(i13), g9, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int n6 = i0.n((List) unsafe.getObject(a6, j6));
                        if (n6 > 0) {
                            i11 = AbstractC0025m0.B(n6, C0884l.h(i13), n6, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p7 = i0.p((List) unsafe.getObject(a6, j6));
                        if (p7 > 0) {
                            i11 = AbstractC0025m0.B(p7, C0884l.h(i13), p7, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list3 = (List) unsafe.getObject(a6, j6);
                        h0 p8 = p(i10);
                        Class cls4 = i0.f7027a;
                        int size4 = list3.size();
                        if (size4 == 0) {
                            i7 = 0;
                        } else {
                            i7 = 0;
                            for (int i21 = 0; i21 < size4; i21++) {
                                i7 += C0884l.e(i13, (AbstractC0873a) list3.get(i21), p8);
                            }
                        }
                        i11 += i7;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(a6, j6);
                        Object o6 = o(i10);
                        this.f6994n.getClass();
                        S.a(object3, o6);
                        break;
                    case 51:
                        if (u(a6, i13, i10)) {
                            i11 = AbstractC0025m0.A(i13, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (u(a6, i13, i10)) {
                            i11 = AbstractC0025m0.A(i13, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (u(a6, i13, i10)) {
                            long F6 = F(j6, a6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j(F6);
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (u(a6, i13, i10)) {
                            long F7 = F(j6, a6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j(F7);
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (u(a6, i13, i10)) {
                            int E6 = E(j6, a6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.f(E6);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (u(a6, i13, i10)) {
                            d6 = C0884l.d(i13);
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (u(a6, i13, i10)) {
                            d6 = C0884l.c(i13);
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (u(a6, i13, i10)) {
                            i11 = AbstractC0025m0.A(i13, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (!u(a6, i13, i10)) {
                            break;
                        } else {
                            Object object4 = unsafe.getObject(a6, j6);
                            if (object4 instanceof AbstractC0880h) {
                                int h12 = C0884l.h(i13);
                                int size5 = ((AbstractC0880h) object4).size();
                                B6 = AbstractC0025m0.B(size5, size5, h12, i11);
                                i11 = B6;
                                break;
                            } else {
                                h8 = C0884l.h(i13);
                                g6 = C0884l.g((String) object4);
                                B6 = g6 + h8 + i11;
                                i11 = B6;
                            }
                        }
                    case 60:
                        if (u(a6, i13, i10)) {
                            Object object5 = unsafe.getObject(a6, j6);
                            h0 p9 = p(i10);
                            Class cls5 = i0.f7027a;
                            int h13 = C0884l.h(i13);
                            int b7 = ((AbstractC0873a) object5).b(p9);
                            i11 = AbstractC0025m0.B(b7, b7, h13, i11);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (u(a6, i13, i10)) {
                            d6 = C0884l.a(i13, (AbstractC0880h) unsafe.getObject(a6, j6));
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (u(a6, i13, i10)) {
                            int E7 = E(j6, a6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.i(E7);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (u(a6, i13, i10)) {
                            int E8 = E(j6, a6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.f(E8);
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (u(a6, i13, i10)) {
                            i11 = AbstractC0025m0.A(i13, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (u(a6, i13, i10)) {
                            i11 = AbstractC0025m0.A(i13, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (u(a6, i13, i10)) {
                            int E9 = E(j6, a6);
                            h7 = C0884l.h(i13);
                            f2 = C0884l.i((E9 >> 31) ^ (E9 << 1));
                            d6 = f2 + h7;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (u(a6, i13, i10)) {
                            long F8 = F(j6, a6);
                            h6 = C0884l.h(i13);
                            j = C0884l.j((F8 >> 63) ^ (F8 << 1));
                            d6 = j + h6;
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (u(a6, i13, i10)) {
                            d6 = C0884l.e(i13, (AbstractC0873a) unsafe.getObject(a6, j6), p(i10));
                            i11 += d6;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i8 = 1048575;
            } else {
                ((m0) this.f6993m).getClass();
                return a6.unknownFields.b() + i11;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    public final int r(A a6) {
        int h6;
        int j;
        int h7;
        int f2;
        int d6;
        int h8;
        int g6;
        int h9;
        int j6;
        int h10;
        int i6;
        Unsafe unsafe = f6981p;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f6982a;
            if (i7 < iArr.length) {
                int W6 = W(i7);
                int V5 = V(W6);
                int i9 = iArr[i7];
                long j7 = W6 & 1048575;
                if (V5 >= EnumC0892u.DOUBLE_LIST_PACKED.a() && V5 <= EnumC0892u.SINT64_LIST_PACKED.a()) {
                    int i10 = iArr[i7 + 2];
                }
                switch (V5) {
                    case 0:
                        if (s(i7, a6)) {
                            i8 = AbstractC0025m0.A(i9, 8, i8);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (s(i7, a6)) {
                            i8 = AbstractC0025m0.A(i9, 4, i8);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (s(i7, a6)) {
                            long h11 = u0.f7068c.h(j7, a6);
                            h6 = C0884l.h(i9);
                            j = C0884l.j(h11);
                            d6 = j + h6;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (s(i7, a6)) {
                            long h12 = u0.f7068c.h(j7, a6);
                            h6 = C0884l.h(i9);
                            j = C0884l.j(h12);
                            d6 = j + h6;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (s(i7, a6)) {
                            int g7 = u0.f7068c.g(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.f(g7);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (s(i7, a6)) {
                            d6 = C0884l.d(i9);
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (s(i7, a6)) {
                            d6 = C0884l.c(i9);
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (s(i7, a6)) {
                            i8 = AbstractC0025m0.A(i9, 1, i8);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (s(i7, a6)) {
                            Object i11 = u0.f7068c.i(j7, a6);
                            if (i11 instanceof AbstractC0880h) {
                                int h13 = C0884l.h(i9);
                                int size = ((AbstractC0880h) i11).size();
                                i8 = AbstractC0025m0.B(size, size, h13, i8);
                                break;
                            } else {
                                h8 = C0884l.h(i9);
                                g6 = C0884l.g((String) i11);
                                i8 = g6 + h8 + i8;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (s(i7, a6)) {
                            Object i12 = u0.f7068c.i(j7, a6);
                            h0 p6 = p(i7);
                            Class cls = i0.f7027a;
                            int h14 = C0884l.h(i9);
                            int b6 = ((AbstractC0873a) i12).b(p6);
                            i8 = AbstractC0025m0.B(b6, b6, h14, i8);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (s(i7, a6)) {
                            d6 = C0884l.a(i9, (AbstractC0880h) u0.f7068c.i(j7, a6));
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (s(i7, a6)) {
                            int g8 = u0.f7068c.g(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.i(g8);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (s(i7, a6)) {
                            int g9 = u0.f7068c.g(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.f(g9);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (s(i7, a6)) {
                            i8 = AbstractC0025m0.A(i9, 4, i8);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (s(i7, a6)) {
                            i8 = AbstractC0025m0.A(i9, 8, i8);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (s(i7, a6)) {
                            int g10 = u0.f7068c.g(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.i((g10 >> 31) ^ (g10 << 1));
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        if (s(i7, a6)) {
                            long h15 = u0.f7068c.h(j7, a6);
                            h9 = C0884l.h(i9);
                            j6 = C0884l.j((h15 >> 63) ^ (h15 << 1));
                            d6 = j6 + h9;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (s(i7, a6)) {
                            d6 = C0884l.e(i9, (AbstractC0873a) u0.f7068c.i(j7, a6), p(i7));
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        d6 = i0.f(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 19:
                        d6 = i0.d(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 20:
                        d6 = i0.j(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 21:
                        d6 = i0.t(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 22:
                        d6 = i0.h(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 23:
                        d6 = i0.f(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 24:
                        d6 = i0.d(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 25:
                        List v6 = v(a6, j7);
                        Class cls2 = i0.f7027a;
                        int size2 = v6.size();
                        if (size2 == 0) {
                            h10 = 0;
                        } else {
                            h10 = (C0884l.h(i9) + 1) * size2;
                        }
                        i8 += h10;
                        break;
                    case 26:
                        d6 = i0.q(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 27:
                        d6 = i0.l(i9, v(a6, j7), p(i7));
                        i8 += d6;
                        break;
                    case 28:
                        d6 = i0.a(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 29:
                        d6 = i0.r(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 30:
                        d6 = i0.b(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 31:
                        d6 = i0.d(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case RecognitionOptions.EAN_13 /* 32 */:
                        d6 = i0.f(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 33:
                        d6 = i0.m(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 34:
                        d6 = i0.o(i9, v(a6, j7));
                        i8 += d6;
                        break;
                    case 35:
                        int g11 = i0.g((List) unsafe.getObject(a6, j7));
                        if (g11 > 0) {
                            i8 = AbstractC0025m0.B(g11, C0884l.h(i9), g11, i8);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int e5 = i0.e((List) unsafe.getObject(a6, j7));
                        if (e5 > 0) {
                            i8 = AbstractC0025m0.B(e5, C0884l.h(i9), e5, i8);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int k6 = i0.k((List) unsafe.getObject(a6, j7));
                        if (k6 > 0) {
                            i8 = AbstractC0025m0.B(k6, C0884l.h(i9), k6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int u6 = i0.u((List) unsafe.getObject(a6, j7));
                        if (u6 > 0) {
                            i8 = AbstractC0025m0.B(u6, C0884l.h(i9), u6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int i13 = i0.i((List) unsafe.getObject(a6, j7));
                        if (i13 > 0) {
                            i8 = AbstractC0025m0.B(i13, C0884l.h(i9), i13, i8);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int g12 = i0.g((List) unsafe.getObject(a6, j7));
                        if (g12 > 0) {
                            i8 = AbstractC0025m0.B(g12, C0884l.h(i9), g12, i8);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int e6 = i0.e((List) unsafe.getObject(a6, j7));
                        if (e6 > 0) {
                            i8 = AbstractC0025m0.B(e6, C0884l.h(i9), e6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list = (List) unsafe.getObject(a6, j7);
                        Class cls3 = i0.f7027a;
                        int size3 = list.size();
                        if (size3 > 0) {
                            i8 = AbstractC0025m0.B(size3, C0884l.h(i9), size3, i8);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int s6 = i0.s((List) unsafe.getObject(a6, j7));
                        if (s6 > 0) {
                            i8 = AbstractC0025m0.B(s6, C0884l.h(i9), s6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int c6 = i0.c((List) unsafe.getObject(a6, j7));
                        if (c6 > 0) {
                            i8 = AbstractC0025m0.B(c6, C0884l.h(i9), c6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int e7 = i0.e((List) unsafe.getObject(a6, j7));
                        if (e7 > 0) {
                            i8 = AbstractC0025m0.B(e7, C0884l.h(i9), e7, i8);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int g13 = i0.g((List) unsafe.getObject(a6, j7));
                        if (g13 > 0) {
                            i8 = AbstractC0025m0.B(g13, C0884l.h(i9), g13, i8);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int n6 = i0.n((List) unsafe.getObject(a6, j7));
                        if (n6 > 0) {
                            i8 = AbstractC0025m0.B(n6, C0884l.h(i9), n6, i8);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p7 = i0.p((List) unsafe.getObject(a6, j7));
                        if (p7 > 0) {
                            i8 = AbstractC0025m0.B(p7, C0884l.h(i9), p7, i8);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List v7 = v(a6, j7);
                        h0 p8 = p(i7);
                        Class cls4 = i0.f7027a;
                        int size4 = v7.size();
                        if (size4 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i14 = 0; i14 < size4; i14++) {
                                i6 += C0884l.e(i9, (AbstractC0873a) v7.get(i14), p8);
                            }
                        }
                        i8 += i6;
                        break;
                    case 50:
                        Object i15 = u0.f7068c.i(j7, a6);
                        Object o6 = o(i7);
                        this.f6994n.getClass();
                        S.a(i15, o6);
                        break;
                    case 51:
                        if (u(a6, i9, i7)) {
                            i8 = AbstractC0025m0.A(i9, 8, i8);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (u(a6, i9, i7)) {
                            i8 = AbstractC0025m0.A(i9, 4, i8);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (u(a6, i9, i7)) {
                            long F6 = F(j7, a6);
                            h6 = C0884l.h(i9);
                            j = C0884l.j(F6);
                            d6 = j + h6;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (u(a6, i9, i7)) {
                            long F7 = F(j7, a6);
                            h6 = C0884l.h(i9);
                            j = C0884l.j(F7);
                            d6 = j + h6;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (u(a6, i9, i7)) {
                            int E6 = E(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.f(E6);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (u(a6, i9, i7)) {
                            d6 = C0884l.d(i9);
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (u(a6, i9, i7)) {
                            d6 = C0884l.c(i9);
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (u(a6, i9, i7)) {
                            i8 = AbstractC0025m0.A(i9, 1, i8);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (u(a6, i9, i7)) {
                            Object i16 = u0.f7068c.i(j7, a6);
                            if (i16 instanceof AbstractC0880h) {
                                int h16 = C0884l.h(i9);
                                int size5 = ((AbstractC0880h) i16).size();
                                i8 = AbstractC0025m0.B(size5, size5, h16, i8);
                                break;
                            } else {
                                h8 = C0884l.h(i9);
                                g6 = C0884l.g((String) i16);
                                i8 = g6 + h8 + i8;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (u(a6, i9, i7)) {
                            Object i17 = u0.f7068c.i(j7, a6);
                            h0 p9 = p(i7);
                            Class cls5 = i0.f7027a;
                            int h17 = C0884l.h(i9);
                            int b7 = ((AbstractC0873a) i17).b(p9);
                            i8 = AbstractC0025m0.B(b7, b7, h17, i8);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (u(a6, i9, i7)) {
                            d6 = C0884l.a(i9, (AbstractC0880h) u0.f7068c.i(j7, a6));
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (u(a6, i9, i7)) {
                            int E7 = E(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.i(E7);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (u(a6, i9, i7)) {
                            int E8 = E(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.f(E8);
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case RecognitionOptions.EAN_8 /* 64 */:
                        if (u(a6, i9, i7)) {
                            i8 = AbstractC0025m0.A(i9, 4, i8);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (u(a6, i9, i7)) {
                            i8 = AbstractC0025m0.A(i9, 8, i8);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (u(a6, i9, i7)) {
                            int E9 = E(j7, a6);
                            h7 = C0884l.h(i9);
                            f2 = C0884l.i((E9 >> 31) ^ (E9 << 1));
                            d6 = f2 + h7;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (u(a6, i9, i7)) {
                            long F8 = F(j7, a6);
                            h9 = C0884l.h(i9);
                            j6 = C0884l.j((F8 >> 63) ^ (F8 << 1));
                            d6 = j6 + h9;
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (u(a6, i9, i7)) {
                            d6 = C0884l.e(i9, (AbstractC0873a) u0.f7068c.i(j7, a6), p(i7));
                            i8 += d6;
                            break;
                        } else {
                            break;
                        }
                }
                i7 += 3;
            } else {
                ((m0) this.f6993m).getClass();
                return a6.unknownFields.b() + i8;
            }
        }
    }

    public final boolean s(int i6, Object obj) {
        int i7 = this.f6982a[i6 + 2];
        long j = i7 & 1048575;
        if (j == 1048575) {
            int W6 = W(i6);
            long j6 = W6 & 1048575;
            switch (V(W6)) {
                case 0:
                    if (Double.doubleToRawLongBits(u0.f7068c.e(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(u0.f7068c.f(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (u0.f7068c.h(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (u0.f7068c.h(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (u0.f7068c.h(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return u0.f7068c.c(j6, obj);
                case 8:
                    Object i8 = u0.f7068c.i(j6, obj);
                    if (i8 instanceof String) {
                        return !((String) i8).isEmpty();
                    }
                    if (i8 instanceof AbstractC0880h) {
                        return !AbstractC0880h.f7017L.equals(i8);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (u0.f7068c.i(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC0880h.f7017L.equals(u0.f7068c.i(j6, obj));
                case 11:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (u0.f7068c.h(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (u0.f7068c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    if (u0.f7068c.h(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (u0.f7068c.i(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & u0.f7068c.g(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean u(Object obj, int i6, int i7) {
        if (u0.f7068c.g(this.f6982a[i7 + 2] & 1048575, obj) == i6) {
            return true;
        }
        return false;
    }

    public final void w(Object obj, int i6, Object obj2) {
        long W6 = W(i6) & 1048575;
        Object i7 = u0.f7068c.i(W6, obj);
        S s6 = this.f6994n;
        if (i7 != null) {
            s6.getClass();
            if (!((Q) i7).f6976H) {
                Q c6 = Q.f6975L.c();
                S.b(c6, i7);
                u0.p(W6, obj, c6);
                i7 = c6;
            }
        } else {
            s6.getClass();
            i7 = Q.f6975L.c();
            u0.p(W6, obj, i7);
        }
        s6.getClass();
        AbstractC0025m0.x(obj2);
        throw null;
    }

    public final void x(Object obj, int i6, Object obj2) {
        if (!s(i6, obj2)) {
            return;
        }
        long W6 = W(i6) & 1048575;
        Unsafe unsafe = f6981p;
        Object object = unsafe.getObject(obj2, W6);
        if (object != null) {
            h0 p6 = p(i6);
            if (!s(i6, obj)) {
                if (!t(object)) {
                    unsafe.putObject(obj, W6, object);
                } else {
                    Object d6 = p6.d();
                    p6.a(d6, object);
                    unsafe.putObject(obj, W6, d6);
                }
                Q(i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, W6);
            if (!t(object2)) {
                Object d7 = p6.d();
                p6.a(d7, object2);
                unsafe.putObject(obj, W6, d7);
                object2 = d7;
            }
            p6.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f6982a[i6] + " is present but null: " + obj2);
    }

    public final void y(Object obj, int i6, Object obj2) {
        int[] iArr = this.f6982a;
        int i7 = iArr[i6];
        if (!u(obj2, i7, i6)) {
            return;
        }
        long W6 = W(i6) & 1048575;
        Unsafe unsafe = f6981p;
        Object object = unsafe.getObject(obj2, W6);
        if (object != null) {
            h0 p6 = p(i6);
            if (!u(obj, i7, i6)) {
                if (!t(object)) {
                    unsafe.putObject(obj, W6, object);
                } else {
                    Object d6 = p6.d();
                    p6.a(d6, object);
                    unsafe.putObject(obj, W6, d6);
                }
                R(obj, i7, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, W6);
            if (!t(object2)) {
                Object d7 = p6.d();
                p6.a(d7, object2);
                unsafe.putObject(obj, W6, d7);
                object2 = d7;
            }
            p6.a(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2);
    }

    public final Object z(int i6, Object obj) {
        h0 p6 = p(i6);
        long W6 = W(i6) & 1048575;
        if (!s(i6, obj)) {
            return p6.d();
        }
        Object object = f6981p.getObject(obj, W6);
        if (t(object)) {
            return object;
        }
        Object d6 = p6.d();
        if (object != null) {
            p6.a(d6, object);
        }
        return d6;
    }
}
