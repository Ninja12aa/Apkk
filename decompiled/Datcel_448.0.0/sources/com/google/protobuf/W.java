package com.google.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.crypto.tink.shaded.protobuf.C0588d;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class W implements InterfaceC0622e0 {
    public static final int[] m = new int[0];

    /* renamed from: n, reason: collision with root package name */
    public static final Unsafe f11318n = v0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f11319a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f11320b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11321c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11322d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0639w f11323e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f11324f;

    /* renamed from: g, reason: collision with root package name */
    public final int f11325g;

    /* renamed from: h, reason: collision with root package name */
    public final int f11326h;

    /* renamed from: i, reason: collision with root package name */
    public final Y f11327i;

    /* renamed from: j, reason: collision with root package name */
    public final L f11328j;

    /* renamed from: k, reason: collision with root package name */
    public final n0 f11329k;
    public final S l;

    public W(int[] iArr, Object[] objArr, int i9, int i10, AbstractC0639w abstractC0639w, int[] iArr2, int i11, int i12, Y y8, L l, n0 n0Var, C0632o c0632o, S s5) {
        this.f11319a = iArr;
        this.f11320b = objArr;
        this.f11321c = i9;
        this.f11322d = i10;
        this.f11324f = iArr2;
        this.f11325g = i11;
        this.f11326h = i12;
        this.f11327i = y8;
        this.f11328j = l;
        this.f11329k = n0Var;
        this.f11323e = abstractC0639w;
        this.l = s5;
    }

    public static Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder l = h.e.l("Field ", str, " for ");
            l.append(cls.getName());
            l.append(" not found. Known fields are ");
            l.append(Arrays.toString(declaredFields));
            throw new RuntimeException(l.toString());
        }
    }

    public static int H(int i9) {
        return (i9 & 267386880) >>> 20;
    }

    public static int j(byte[] bArr, int i9, int i10, z0 z0Var, Class cls, C0588d c0588d) {
        switch (z0Var.ordinal()) {
            case 0:
                c0588d.f10853c = Double.valueOf(Double.longBitsToDouble(j0.c(bArr, i9)));
                return i9 + 8;
            case 1:
                c0588d.f10853c = Float.valueOf(Float.intBitsToFloat(j0.b(bArr, i9)));
                return i9 + 4;
            case 2:
            case 3:
                int k2 = j0.k(bArr, i9, c0588d);
                c0588d.f10853c = Long.valueOf(c0588d.f10852b);
                return k2;
            case 4:
            case 12:
            case 13:
                int i11 = j0.i(bArr, i9, c0588d);
                c0588d.f10853c = Integer.valueOf(c0588d.f10851a);
                return i11;
            case 5:
            case 15:
                c0588d.f10853c = Long.valueOf(j0.c(bArr, i9));
                return i9 + 8;
            case 6:
            case 14:
                c0588d.f10853c = Integer.valueOf(j0.b(bArr, i9));
                return i9 + 4;
            case 7:
                int k8 = j0.k(bArr, i9, c0588d);
                c0588d.f10853c = Boolean.valueOf(c0588d.f10852b != 0);
                return k8;
            case 8:
                int i12 = j0.i(bArr, i9, c0588d);
                int i13 = c0588d.f10851a;
                if (i13 < 0) {
                    throw F.b();
                }
                if (i13 == 0) {
                    c0588d.f10853c = StringUtils.EMPTY;
                    return i12;
                }
                c0588d.f10853c = y0.f11412a.g(bArr, i12, i13);
                return i12 + i13;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                InterfaceC0622e0 a2 = C0618c0.f11338c.a(cls);
                AbstractC0639w newInstance = a2.newInstance();
                int s5 = j0.s(newInstance, a2, bArr, i9, i10, c0588d);
                a2.b(newInstance);
                c0588d.f10853c = newInstance;
                return s5;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return j0.a(bArr, i9, c0588d);
            case 16:
                int i14 = j0.i(bArr, i9, c0588d);
                c0588d.f10853c = Integer.valueOf(j0.l(c0588d.f10851a));
                return i14;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                int k9 = j0.k(bArr, i9, c0588d);
                c0588d.f10853c = Long.valueOf(j0.m(c0588d.f10852b));
                return k9;
        }
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0639w) {
            return ((AbstractC0639w) obj).h();
        }
        return true;
    }

    public static W u(C0620d0 c0620d0, Y y8, L l, n0 n0Var, C0632o c0632o, S s5) {
        if (c0620d0 instanceof C0620d0) {
            return v(c0620d0, y8, l, n0Var, c0632o, s5);
        }
        c0620d0.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W v(C0620d0 c0620d0, Y y8, L l, n0 n0Var, C0632o c0632o, S s5) {
        int i9;
        int charAt;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        int i15;
        int i16;
        char charAt2;
        int i17;
        char charAt3;
        int i18;
        char charAt4;
        int i19;
        char charAt5;
        int i20;
        char charAt6;
        int i21;
        char charAt7;
        int i22;
        char charAt8;
        int i23;
        char charAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr2;
        int i28;
        int objectFieldOffset;
        String str;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        Field C8;
        char charAt10;
        int i35;
        int i36;
        Object obj;
        Field C9;
        Object obj2;
        Field C10;
        int i37;
        char charAt11;
        int i38;
        int i39;
        char charAt12;
        int i40;
        char charAt13;
        int i41;
        char charAt14;
        String str2 = c0620d0.f11342b;
        int length = str2.length();
        char c3 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i9 = i42 + 1;
                if (str2.charAt(i42) < 55296) {
                    break;
                }
                i42 = i9;
            }
        } else {
            i9 = 1;
        }
        int i43 = i9 + 1;
        int charAt15 = str2.charAt(i9);
        if (charAt15 >= 55296) {
            int i44 = charAt15 & 8191;
            int i45 = 13;
            while (true) {
                i41 = i43 + 1;
                charAt14 = str2.charAt(i43);
                if (charAt14 < 55296) {
                    break;
                }
                i44 |= (charAt14 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            charAt15 = i44 | (charAt14 << i45);
            i43 = i41;
        }
        if (charAt15 == 0) {
            i11 = 0;
            i14 = 0;
            charAt = 0;
            i10 = 0;
            i13 = 0;
            i15 = 0;
            iArr = m;
            i12 = 0;
        } else {
            int i46 = i43 + 1;
            int charAt16 = str2.charAt(i43);
            if (charAt16 >= 55296) {
                int i47 = charAt16 & 8191;
                int i48 = 13;
                while (true) {
                    i23 = i46 + 1;
                    charAt9 = str2.charAt(i46);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i47 |= (charAt9 & 8191) << i48;
                    i48 += 13;
                    i46 = i23;
                }
                charAt16 = i47 | (charAt9 << i48);
                i46 = i23;
            }
            int i49 = i46 + 1;
            int charAt17 = str2.charAt(i46);
            if (charAt17 >= 55296) {
                int i50 = charAt17 & 8191;
                int i51 = 13;
                while (true) {
                    i22 = i49 + 1;
                    charAt8 = str2.charAt(i49);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i50 |= (charAt8 & 8191) << i51;
                    i51 += 13;
                    i49 = i22;
                }
                charAt17 = i50 | (charAt8 << i51);
                i49 = i22;
            }
            int i52 = i49 + 1;
            int charAt18 = str2.charAt(i49);
            if (charAt18 >= 55296) {
                int i53 = charAt18 & 8191;
                int i54 = 13;
                while (true) {
                    i21 = i52 + 1;
                    charAt7 = str2.charAt(i52);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i53 |= (charAt7 & 8191) << i54;
                    i54 += 13;
                    i52 = i21;
                }
                charAt18 = i53 | (charAt7 << i54);
                i52 = i21;
            }
            int i55 = i52 + 1;
            int charAt19 = str2.charAt(i52);
            if (charAt19 >= 55296) {
                int i56 = charAt19 & 8191;
                int i57 = 13;
                while (true) {
                    i20 = i55 + 1;
                    charAt6 = str2.charAt(i55);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i56 |= (charAt6 & 8191) << i57;
                    i57 += 13;
                    i55 = i20;
                }
                charAt19 = i56 | (charAt6 << i57);
                i55 = i20;
            }
            int i58 = i55 + 1;
            charAt = str2.charAt(i55);
            if (charAt >= 55296) {
                int i59 = charAt & 8191;
                int i60 = 13;
                while (true) {
                    i19 = i58 + 1;
                    charAt5 = str2.charAt(i58);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i59 |= (charAt5 & 8191) << i60;
                    i60 += 13;
                    i58 = i19;
                }
                charAt = i59 | (charAt5 << i60);
                i58 = i19;
            }
            int i61 = i58 + 1;
            int charAt20 = str2.charAt(i58);
            if (charAt20 >= 55296) {
                int i62 = charAt20 & 8191;
                int i63 = 13;
                while (true) {
                    i18 = i61 + 1;
                    charAt4 = str2.charAt(i61);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i62 |= (charAt4 & 8191) << i63;
                    i63 += 13;
                    i61 = i18;
                }
                charAt20 = i62 | (charAt4 << i63);
                i61 = i18;
            }
            int i64 = i61 + 1;
            int charAt21 = str2.charAt(i61);
            if (charAt21 >= 55296) {
                int i65 = charAt21 & 8191;
                int i66 = 13;
                while (true) {
                    i17 = i64 + 1;
                    charAt3 = str2.charAt(i64);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i65 |= (charAt3 & 8191) << i66;
                    i66 += 13;
                    i64 = i17;
                }
                charAt21 = i65 | (charAt3 << i66);
                i64 = i17;
            }
            int i67 = i64 + 1;
            int charAt22 = str2.charAt(i64);
            if (charAt22 >= 55296) {
                int i68 = charAt22 & 8191;
                int i69 = 13;
                while (true) {
                    i16 = i67 + 1;
                    charAt2 = str2.charAt(i67);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i68 |= (charAt2 & 8191) << i69;
                    i69 += 13;
                    i67 = i16;
                }
                charAt22 = i68 | (charAt2 << i69);
                i67 = i16;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i70 = (charAt16 * 2) + charAt17;
            int i71 = charAt20;
            i10 = charAt18;
            i11 = i71;
            i12 = charAt16;
            i43 = i67;
            iArr = iArr3;
            i13 = charAt19;
            i14 = i70;
            i15 = charAt22;
        }
        Unsafe unsafe = f11318n;
        Class<?> cls = c0620d0.f11341a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr = new Object[charAt * 2];
        int i72 = i15 + i11;
        int i73 = i72;
        int i74 = i15;
        int i75 = 0;
        int i76 = 0;
        while (i43 < length) {
            int i77 = i43 + 1;
            int charAt23 = str2.charAt(i43);
            if (charAt23 >= c3) {
                int i78 = charAt23 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i40 = i79 + 1;
                    charAt13 = str2.charAt(i79);
                    if (charAt13 < c3) {
                        break;
                    }
                    i78 |= (charAt13 & 8191) << i80;
                    i80 += 13;
                    i79 = i40;
                }
                charAt23 = i78 | (charAt13 << i80);
                i24 = i40;
            } else {
                i24 = i77;
            }
            int i81 = i24 + 1;
            int charAt24 = str2.charAt(i24);
            if (charAt24 >= c3) {
                int i82 = charAt24 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i39 = i83 + 1;
                    charAt12 = str2.charAt(i83);
                    i25 = length;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i82 |= (charAt12 & 8191) << i84;
                    i84 += 13;
                    i83 = i39;
                    length = i25;
                }
                charAt24 = i82 | (charAt12 << i84);
                i26 = i39;
            } else {
                i25 = length;
                i26 = i81;
            }
            int i85 = charAt24 & 255;
            int i86 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            Object[] objArr2 = c0620d0.f11343c;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int charAt25 = str2.charAt(i26);
                if (charAt25 >= 55296) {
                    int i88 = charAt25 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        charAt11 = str2.charAt(i89);
                        i38 = i88;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i88 = i38 | ((charAt11 & 8191) << i90);
                        i90 += 13;
                        i89 = i37;
                    }
                    charAt25 = i38 | (charAt11 << i90);
                    i35 = i37;
                } else {
                    i35 = i87;
                }
                int i91 = charAt25;
                int i92 = i85 - 51;
                int i93 = i35;
                if (i92 == 9 || i92 == 17) {
                    i36 = i14 + 1;
                    objArr[((i76 / 3) * 2) + 1] = objArr2[i14];
                } else {
                    if (i92 == 12 && (B.j.a(c0620d0.a(), 1) || (charAt24 & 2048) != 0)) {
                        i36 = i14 + 1;
                        objArr[((i76 / 3) * 2) + 1] = objArr2[i14];
                    }
                    int i94 = i91 * 2;
                    obj = objArr2[i94];
                    if (obj instanceof Field) {
                        C9 = C(cls, (String) obj);
                        objArr2[i94] = C9;
                    } else {
                        C9 = (Field) obj;
                    }
                    i27 = i12;
                    iArr2 = iArr4;
                    i34 = (int) unsafe.objectFieldOffset(C9);
                    int i95 = i94 + 1;
                    obj2 = objArr2[i95];
                    if (obj2 instanceof Field) {
                        C10 = C(cls, (String) obj2);
                        objArr2[i95] = C10;
                    } else {
                        C10 = (Field) obj2;
                    }
                    i32 = (int) unsafe.objectFieldOffset(C10);
                    i30 = i93;
                    str = str2;
                    i33 = 0;
                }
                i14 = i36;
                int i942 = i91 * 2;
                obj = objArr2[i942];
                if (obj instanceof Field) {
                }
                i27 = i12;
                iArr2 = iArr4;
                i34 = (int) unsafe.objectFieldOffset(C9);
                int i952 = i942 + 1;
                obj2 = objArr2[i952];
                if (obj2 instanceof Field) {
                }
                i32 = (int) unsafe.objectFieldOffset(C10);
                i30 = i93;
                str = str2;
                i33 = 0;
            } else {
                i27 = i12;
                iArr2 = iArr4;
                int i96 = i14 + 1;
                Field C11 = C(cls, (String) objArr2[i14]);
                if (i85 == 9 || i85 == 17) {
                    i28 = i96;
                    objArr[((i76 / 3) * 2) + 1] = C11.getType();
                } else {
                    if (i85 == 27 || i85 == 49) {
                        i14 += 2;
                        objArr[((i76 / 3) * 2) + 1] = objArr2[i96];
                    } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                        i28 = i96;
                        if (c0620d0.a() == 1 || (charAt24 & 2048) != 0) {
                            i14 += 2;
                            objArr[((i76 / 3) * 2) + 1] = objArr2[i28];
                        }
                    } else if (i85 == 50) {
                        int i97 = i74 + 1;
                        iArr[i74] = i76;
                        int i98 = (i76 / 3) * 2;
                        int i99 = i14 + 2;
                        objArr[i98] = objArr2[i96];
                        if ((charAt24 & 2048) != 0) {
                            objArr[i98 + 1] = objArr2[i99];
                            i14 += 3;
                            i74 = i97;
                        } else {
                            i74 = i97;
                            i14 = i99;
                        }
                    } else {
                        i28 = i96;
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(C11);
                    if ((charAt24 & 4096) != 0 || i85 > 17) {
                        str = str2;
                        i29 = 1048575;
                        i30 = i26;
                        i31 = 0;
                    } else {
                        int i100 = i26 + 1;
                        int charAt26 = str2.charAt(i26);
                        if (charAt26 >= 55296) {
                            int i101 = charAt26 & 8191;
                            int i102 = 13;
                            while (true) {
                                i30 = i100 + 1;
                                charAt10 = str2.charAt(i100);
                                if (charAt10 < 55296) {
                                    break;
                                }
                                i101 |= (charAt10 & 8191) << i102;
                                i102 += 13;
                                i100 = i30;
                            }
                            charAt26 = i101 | (charAt10 << i102);
                        } else {
                            i30 = i100;
                        }
                        int i103 = (charAt26 / 32) + (i27 * 2);
                        Object obj3 = objArr2[i103];
                        if (obj3 instanceof Field) {
                            C8 = (Field) obj3;
                        } else {
                            C8 = C(cls, (String) obj3);
                            objArr2[i103] = C8;
                        }
                        str = str2;
                        int i104 = charAt26;
                        i29 = (int) unsafe.objectFieldOffset(C8);
                        i31 = i104 % 32;
                    }
                    if (i85 >= 18 || i85 > 49) {
                        i32 = i29;
                        i33 = i31;
                        i34 = objectFieldOffset;
                    } else {
                        iArr[i73] = objectFieldOffset;
                        i32 = i29;
                        i33 = i31;
                        i34 = objectFieldOffset;
                        i73++;
                    }
                }
                i14 = i28;
                objectFieldOffset = (int) unsafe.objectFieldOffset(C11);
                if ((charAt24 & 4096) != 0) {
                }
                str = str2;
                i29 = 1048575;
                i30 = i26;
                i31 = 0;
                if (i85 >= 18) {
                }
                i32 = i29;
                i33 = i31;
                i34 = objectFieldOffset;
            }
            int i105 = i76 + 1;
            iArr2[i76] = i86;
            int i106 = i76 + 2;
            int i107 = i33;
            iArr2[i105] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | i34;
            i76 += 3;
            iArr2[i106] = (i107 << 20) | i32;
            str2 = str;
            length = i25;
            i43 = i30;
            i12 = i27;
            iArr4 = iArr2;
            c3 = 55296;
        }
        return new W(iArr4, objArr, i10, i13, c0620d0.f11341a, iArr, i15, i72, y8, l, n0Var, c0632o, s5);
    }

    public static int w(Object obj, long j9) {
        return ((Integer) v0.f11403c.i(obj, j9)).intValue();
    }

    public static long x(Object obj, long j9) {
        return ((Long) v0.f11403c.i(obj, j9)).longValue();
    }

    public final int A(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j9, int i16, C0588d c0588d) {
        int i17;
        Unsafe unsafe = f11318n;
        long j10 = this.f11319a[i16 + 2] & 1048575;
        switch (i15) {
            case 51:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Double.valueOf(Double.longBitsToDouble(j0.c(bArr, i9))));
                int i18 = i9 + 8;
                unsafe.putInt(obj, j10, i12);
                return i18;
            case 52:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Float.valueOf(Float.intBitsToFloat(j0.b(bArr, i9))));
                int i19 = i9 + 4;
                unsafe.putInt(obj, j10, i12);
                return i19;
            case 53:
            case 54:
                if (i13 != 0) {
                    return i9;
                }
                int k2 = j0.k(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Long.valueOf(c0588d.f10852b));
                unsafe.putInt(obj, j10, i12);
                return k2;
            case 55:
            case 62:
                if (i13 != 0) {
                    return i9;
                }
                int i20 = j0.i(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Integer.valueOf(c0588d.f10851a));
                unsafe.putInt(obj, j10, i12);
                return i20;
            case 56:
            case 65:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Long.valueOf(j0.c(bArr, i9)));
                int i21 = i9 + 8;
                unsafe.putInt(obj, j10, i12);
                return i21;
            case 57:
            case 64:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Integer.valueOf(j0.b(bArr, i9)));
                int i22 = i9 + 4;
                unsafe.putInt(obj, j10, i12);
                return i22;
            case 58:
                if (i13 != 0) {
                    return i9;
                }
                int k8 = j0.k(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Boolean.valueOf(c0588d.f10852b != 0));
                unsafe.putInt(obj, j10, i12);
                return k8;
            case 59:
                if (i13 != 2) {
                    return i9;
                }
                int i23 = j0.i(bArr, i9, c0588d);
                int i24 = c0588d.f10851a;
                if (i24 == 0) {
                    unsafe.putObject(obj, j9, StringUtils.EMPTY);
                } else {
                    if ((i14 & 536870912) != 0) {
                        if (!y0.f11412a.q(bArr, i23, i23 + i24)) {
                            throw F.a();
                        }
                    }
                    unsafe.putObject(obj, j9, new String(bArr, i23, i24, D.f11274a));
                    i23 += i24;
                }
                unsafe.putInt(obj, j10, i12);
                return i23;
            case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                i17 = i9;
                if (i13 == 2) {
                    Object t5 = t(obj, i12, i16);
                    int s5 = j0.s(t5, l(i16), bArr, i17, i10, c0588d);
                    G(obj, i12, i16, t5);
                    return s5;
                }
                break;
            case 61:
                i17 = i9;
                if (i13 == 2) {
                    int a2 = j0.a(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, c0588d.f10853c);
                    unsafe.putInt(obj, j10, i12);
                    return a2;
                }
                break;
            case 63:
                i17 = i9;
                if (i13 == 0) {
                    int i25 = j0.i(bArr, i17, c0588d);
                    int i26 = c0588d.f10851a;
                    k(i16);
                    unsafe.putObject(obj, j9, Integer.valueOf(i26));
                    unsafe.putInt(obj, j10, i12);
                    return i25;
                }
                break;
            case 66:
                i17 = i9;
                if (i13 == 0) {
                    int i27 = j0.i(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, Integer.valueOf(j0.l(c0588d.f10851a)));
                    unsafe.putInt(obj, j10, i12);
                    return i27;
                }
                break;
            case 67:
                i17 = i9;
                if (i13 == 0) {
                    int k9 = j0.k(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, Long.valueOf(j0.m(c0588d.f10852b)));
                    unsafe.putInt(obj, j10, i12);
                    return k9;
                }
                break;
            case 68:
                if (i13 == 3) {
                    Object t6 = t(obj, i12, i16);
                    int r9 = j0.r(t6, l(i16), bArr, i9, i10, (i11 & (-8)) | 4, c0588d);
                    G(obj, i12, i16, t6);
                    return r9;
                }
            default:
                return i9;
        }
        return i17;
    }

    public final int B(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, long j9, int i14, long j10, C0588d c0588d) {
        int i15;
        int i16;
        int i17;
        int i18;
        int j11;
        Unsafe unsafe = f11318n;
        C c3 = (C) unsafe.getObject(obj, j10);
        if (!((AbstractC0615b) c3).f11335a) {
            int size = c3.size();
            c3 = c3.a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j10, c3);
        }
        C c9 = c3;
        switch (i14) {
            case 18:
            case 35:
                int i19 = i9;
                if (i12 == 2) {
                    AbstractC0629l abstractC0629l = (AbstractC0629l) c9;
                    int i20 = j0.i(bArr, i19, c0588d);
                    int i21 = c0588d.f10851a + i20;
                    while (i20 < i21) {
                        abstractC0629l.k(Double.longBitsToDouble(j0.c(bArr, i20)));
                        i20 += 8;
                    }
                    if (i20 == i21) {
                        return i20;
                    }
                    throw F.d();
                }
                if (i12 != 1) {
                    return i19;
                }
                AbstractC0629l abstractC0629l2 = (AbstractC0629l) c9;
                abstractC0629l2.k(Double.longBitsToDouble(j0.c(bArr, i9)));
                while (true) {
                    i15 = i19 + 8;
                    if (i15 < i10) {
                        i19 = j0.i(bArr, i15, c0588d);
                        if (i11 == c0588d.f10851a) {
                            abstractC0629l2.k(Double.longBitsToDouble(j0.c(bArr, i19)));
                        }
                    }
                }
                return i15;
            case 19:
            case 36:
                int i22 = i9;
                if (i12 == 2) {
                    AbstractC0635s abstractC0635s = (AbstractC0635s) c9;
                    int i23 = j0.i(bArr, i22, c0588d);
                    int i24 = c0588d.f10851a + i23;
                    while (i23 < i24) {
                        abstractC0635s.k(Float.intBitsToFloat(j0.b(bArr, i23)));
                        i23 += 4;
                    }
                    if (i23 == i24) {
                        return i23;
                    }
                    throw F.d();
                }
                if (i12 != 5) {
                    return i22;
                }
                AbstractC0635s abstractC0635s2 = (AbstractC0635s) c9;
                abstractC0635s2.k(Float.intBitsToFloat(j0.b(bArr, i9)));
                while (true) {
                    i16 = i22 + 4;
                    if (i16 < i10) {
                        i22 = j0.i(bArr, i16, c0588d);
                        if (i11 == c0588d.f10851a) {
                            abstractC0635s2.k(Float.intBitsToFloat(j0.b(bArr, i22)));
                        }
                    }
                }
                return i16;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
            case 21:
            case 37:
            case 38:
                if (i12 == 2) {
                    M m2 = (M) c9;
                    int i25 = j0.i(bArr, i9, c0588d);
                    int i26 = c0588d.f10851a + i25;
                    while (i25 < i26) {
                        i25 = j0.k(bArr, i25, c0588d);
                        m2.k(c0588d.f10852b);
                    }
                    if (i25 == i26) {
                        return i25;
                    }
                    throw F.d();
                }
                if (i12 != 0) {
                    return i9;
                }
                M m8 = (M) c9;
                int k2 = j0.k(bArr, i9, c0588d);
                m8.k(c0588d.f10852b);
                while (k2 < i10) {
                    int i27 = j0.i(bArr, k2, c0588d);
                    if (i11 != c0588d.f10851a) {
                        return k2;
                    }
                    k2 = j0.k(bArr, i27, c0588d);
                    m8.k(c0588d.f10852b);
                }
                return k2;
            case 22:
            case 29:
            case 39:
            case 43:
                i17 = i9;
                if (i12 != 2) {
                    if (i12 == 0) {
                        return j0.j(i11, bArr, i17, i10, c9, c0588d);
                    }
                    return i17;
                }
                C0640x c0640x = (C0640x) c9;
                int i28 = j0.i(bArr, i17, c0588d);
                int i29 = c0588d.f10851a + i28;
                while (i28 < i29) {
                    i28 = j0.i(bArr, i28, c0588d);
                    c0640x.k(c0588d.f10851a);
                }
                if (i28 == i29) {
                    return i28;
                }
                throw F.d();
            case 23:
            case 32:
            case 40:
            case 46:
                i17 = i9;
                if (i12 == 2) {
                    M m9 = (M) c9;
                    int i30 = j0.i(bArr, i17, c0588d);
                    int i31 = c0588d.f10851a + i30;
                    while (i30 < i31) {
                        m9.k(j0.c(bArr, i30));
                        i30 += 8;
                    }
                    if (i30 == i31) {
                        return i30;
                    }
                    throw F.d();
                }
                if (i12 == 1) {
                    M m10 = (M) c9;
                    m10.k(j0.c(bArr, i9));
                    int i32 = i17 + 8;
                    while (i32 < i10) {
                        int i33 = j0.i(bArr, i32, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i32;
                        }
                        m10.k(j0.c(bArr, i33));
                        i32 = i33 + 8;
                    }
                    return i32;
                }
                return i17;
            case 24:
            case 31:
            case 41:
            case 45:
                i17 = i9;
                if (i12 == 2) {
                    C0640x c0640x2 = (C0640x) c9;
                    int i34 = j0.i(bArr, i17, c0588d);
                    int i35 = c0588d.f10851a + i34;
                    while (i34 < i35) {
                        c0640x2.k(j0.b(bArr, i34));
                        i34 += 4;
                    }
                    if (i34 == i35) {
                        return i34;
                    }
                    throw F.d();
                }
                if (i12 == 5) {
                    C0640x c0640x3 = (C0640x) c9;
                    c0640x3.k(j0.b(bArr, i9));
                    int i36 = i17 + 4;
                    while (i36 < i10) {
                        int i37 = j0.i(bArr, i36, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i36;
                        }
                        c0640x3.k(j0.b(bArr, i37));
                        i36 = i37 + 4;
                    }
                    return i36;
                }
                return i17;
            case 25:
            case 42:
                i17 = i9;
                if (i12 == 2) {
                    AbstractC0619d abstractC0619d = (AbstractC0619d) c9;
                    int i38 = j0.i(bArr, i17, c0588d);
                    int i39 = c0588d.f10851a + i38;
                    while (i38 < i39) {
                        i38 = j0.k(bArr, i38, c0588d);
                        abstractC0619d.k(c0588d.f10852b != 0);
                    }
                    if (i38 == i39) {
                        return i38;
                    }
                    throw F.d();
                }
                if (i12 == 0) {
                    AbstractC0619d abstractC0619d2 = (AbstractC0619d) c9;
                    int k8 = j0.k(bArr, i17, c0588d);
                    abstractC0619d2.k(c0588d.f10852b != 0);
                    while (k8 < i10) {
                        int i40 = j0.i(bArr, k8, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return k8;
                        }
                        k8 = j0.k(bArr, i40, c0588d);
                        abstractC0619d2.k(c0588d.f10852b != 0);
                    }
                    return k8;
                }
                return i17;
            case 26:
                i17 = i9;
                if (i12 == 2) {
                    if ((j9 & 536870912) == 0) {
                        int i41 = j0.i(bArr, i17, c0588d);
                        int i42 = c0588d.f10851a;
                        if (i42 < 0) {
                            throw F.b();
                        }
                        if (i42 == 0) {
                            c9.add(StringUtils.EMPTY);
                        } else {
                            c9.add(new String(bArr, i41, i42, D.f11274a));
                            i41 += i42;
                        }
                        while (i41 < i10) {
                            int i43 = j0.i(bArr, i41, c0588d);
                            if (i11 != c0588d.f10851a) {
                                return i41;
                            }
                            i41 = j0.i(bArr, i43, c0588d);
                            int i44 = c0588d.f10851a;
                            if (i44 < 0) {
                                throw F.b();
                            }
                            if (i44 == 0) {
                                c9.add(StringUtils.EMPTY);
                            } else {
                                c9.add(new String(bArr, i41, i44, D.f11274a));
                                i41 += i44;
                            }
                        }
                        return i41;
                    }
                    int i45 = j0.i(bArr, i17, c0588d);
                    int i46 = c0588d.f10851a;
                    if (i46 < 0) {
                        throw F.b();
                    }
                    if (i46 == 0) {
                        c9.add(StringUtils.EMPTY);
                    } else {
                        int i47 = i45 + i46;
                        if (!y0.f11412a.q(bArr, i45, i47)) {
                            throw F.a();
                        }
                        c9.add(new String(bArr, i45, i46, D.f11274a));
                        i45 = i47;
                    }
                    while (i45 < i10) {
                        int i48 = j0.i(bArr, i45, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i45;
                        }
                        i45 = j0.i(bArr, i48, c0588d);
                        int i49 = c0588d.f10851a;
                        if (i49 < 0) {
                            throw F.b();
                        }
                        if (i49 == 0) {
                            c9.add(StringUtils.EMPTY);
                        } else {
                            int i50 = i45 + i49;
                            if (!y0.f11412a.q(bArr, i45, i50)) {
                                throw F.a();
                            }
                            c9.add(new String(bArr, i45, i49, D.f11274a));
                            i45 = i50;
                        }
                    }
                    return i45;
                }
                return i17;
            case 27:
                return i12 == 2 ? j0.e(l(i13), i11, bArr, i9, i10, c9, c0588d) : i9;
            case 28:
                if (i12 != 2) {
                    return i9;
                }
                int i51 = j0.i(bArr, i9, c0588d);
                int i52 = c0588d.f10851a;
                if (i52 < 0) {
                    throw F.b();
                }
                if (i52 > bArr.length - i51) {
                    throw F.d();
                }
                if (i52 == 0) {
                    c9.add(AbstractC0626i.f11359b);
                } else {
                    c9.add(AbstractC0626i.w(bArr, i51, i52));
                    i51 += i52;
                }
                while (i51 < i10) {
                    int i53 = j0.i(bArr, i51, c0588d);
                    if (i11 != c0588d.f10851a) {
                        return i51;
                    }
                    i51 = j0.i(bArr, i53, c0588d);
                    int i54 = c0588d.f10851a;
                    if (i54 < 0) {
                        throw F.b();
                    }
                    if (i54 > bArr.length - i51) {
                        throw F.d();
                    }
                    if (i54 == 0) {
                        c9.add(AbstractC0626i.f11359b);
                    } else {
                        c9.add(AbstractC0626i.w(bArr, i51, i54));
                        i51 += i54;
                    }
                }
                return i51;
            case 30:
            case 44:
                i18 = i9;
                if (i12 != 2) {
                    if (i12 == 0) {
                        j11 = j0.j(i11, bArr, i18, i10, c9, c0588d);
                    }
                    return i18;
                }
                C0640x c0640x4 = (C0640x) c9;
                j11 = j0.i(bArr, i18, c0588d);
                int i55 = c0588d.f10851a + j11;
                while (j11 < i55) {
                    j11 = j0.i(bArr, j11, c0588d);
                    c0640x4.k(c0588d.f10851a);
                }
                if (j11 != i55) {
                    throw F.d();
                }
                k(i13);
                Class cls = f0.f11348a;
                return j11;
            case 33:
            case 47:
                i18 = i9;
                if (i12 == 2) {
                    C0640x c0640x5 = (C0640x) c9;
                    int i56 = j0.i(bArr, i18, c0588d);
                    int i57 = c0588d.f10851a + i56;
                    while (i56 < i57) {
                        i56 = j0.i(bArr, i56, c0588d);
                        c0640x5.k(j0.l(c0588d.f10851a));
                    }
                    if (i56 == i57) {
                        return i56;
                    }
                    throw F.d();
                }
                if (i12 == 0) {
                    C0640x c0640x6 = (C0640x) c9;
                    int i58 = j0.i(bArr, i18, c0588d);
                    c0640x6.k(j0.l(c0588d.f10851a));
                    while (i58 < i10) {
                        int i59 = j0.i(bArr, i58, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i58;
                        }
                        i58 = j0.i(bArr, i59, c0588d);
                        c0640x6.k(j0.l(c0588d.f10851a));
                    }
                    return i58;
                }
                return i18;
            case 34:
            case 48:
                i18 = i9;
                if (i12 == 2) {
                    M m11 = (M) c9;
                    int i60 = j0.i(bArr, i18, c0588d);
                    int i61 = c0588d.f10851a + i60;
                    while (i60 < i61) {
                        i60 = j0.k(bArr, i60, c0588d);
                        m11.k(j0.m(c0588d.f10852b));
                    }
                    if (i60 == i61) {
                        return i60;
                    }
                    throw F.d();
                }
                if (i12 == 0) {
                    M m12 = (M) c9;
                    int k9 = j0.k(bArr, i18, c0588d);
                    m12.k(j0.m(c0588d.f10852b));
                    while (k9 < i10) {
                        int i62 = j0.i(bArr, k9, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return k9;
                        }
                        k9 = j0.k(bArr, i62, c0588d);
                        m12.k(j0.m(c0588d.f10852b));
                    }
                    return k9;
                }
                return i18;
            case 49:
                if (i12 == 3) {
                    InterfaceC0622e0 l = l(i13);
                    int i63 = (i11 & (-8)) | 4;
                    int d4 = j0.d(l, bArr, i9, i10, i63, c0588d);
                    InterfaceC0622e0 interfaceC0622e0 = l;
                    byte[] bArr2 = bArr;
                    c9.add(c0588d.f10853c);
                    while (d4 < i10) {
                        int i64 = j0.i(bArr2, d4, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return d4;
                        }
                        byte[] bArr3 = bArr2;
                        InterfaceC0622e0 interfaceC0622e02 = interfaceC0622e0;
                        d4 = j0.d(interfaceC0622e02, bArr3, i64, i10, i63, c0588d);
                        c9.add(c0588d.f10853c);
                        interfaceC0622e0 = interfaceC0622e02;
                        bArr2 = bArr3;
                    }
                    return d4;
                }
            default:
                return i9;
        }
    }

    public final void D(int i9, Object obj) {
        int i10 = this.f11319a[i9 + 2];
        long j9 = 1048575 & i10;
        if (j9 == 1048575) {
            return;
        }
        v0.n(j9, obj, (1 << (i10 >>> 20)) | v0.f11403c.g(obj, j9));
    }

    public final int E(int i9, int i10) {
        int[] iArr = this.f11319a;
        int length = (iArr.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = iArr[i12];
            if (i9 == i13) {
                return i12;
            }
            if (i9 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    public final void F(int i9, Object obj, Object obj2) {
        f11318n.putObject(obj, I(i9) & 1048575, obj2);
        D(i9, obj);
    }

    public final void G(Object obj, int i9, int i10, Object obj2) {
        f11318n.putObject(obj, I(i10) & 1048575, obj2);
        v0.n(this.f11319a[i10 + 2] & 1048575, obj, i9);
    }

    public final int I(int i9) {
        return this.f11319a[i9 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(Object obj, O o8) {
        int i9;
        int[] iArr;
        char c3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z8;
        int B8;
        z0 z0Var;
        int B9;
        int a2;
        int A8;
        W w9 = this;
        int[] iArr2 = w9.f11319a;
        int length = iArr2.length;
        Unsafe unsafe = f11318n;
        int i16 = 1048575;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            int I8 = w9.I(i18);
            int i20 = iArr2[i18];
            int H8 = H(I8);
            int i21 = 1;
            if (H8 <= 17) {
                int i22 = iArr2[i18 + 2];
                int i23 = i22 & i16;
                if (i23 != i17) {
                    i19 = i23 == i16 ? 0 : unsafe.getInt(obj, i23);
                    i17 = i23;
                }
                i9 = 1 << (i22 >>> 20);
            } else {
                i9 = 0;
            }
            long j9 = I8 & i16;
            switch (H8) {
                case 0:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        double e9 = v0.f11403c.e(obj, j9);
                        C0627j c0627j = (C0627j) o8.f11311a;
                        c0627j.getClass();
                        c0627j.H(i20, Double.doubleToRawLongBits(e9));
                    }
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 1:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        float f9 = v0.f11403c.f(obj, j9);
                        C0627j c0627j2 = (C0627j) o8.f11311a;
                        c0627j2.getClass();
                        c0627j2.F(i20, Float.floatToRawIntBits(f9));
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 2:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).N(i20, unsafe.getLong(obj, j9));
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 3:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).N(i20, unsafe.getLong(obj, j9));
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 4:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        int i24 = unsafe.getInt(obj, j9);
                        C0627j c0627j3 = (C0627j) o8.f11311a;
                        c0627j3.L(i20, 0);
                        c0627j3.J(i24);
                        w9 = this;
                        i18 += 3;
                        iArr2 = iArr;
                        i16 = 1048575;
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 5:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).H(i20, unsafe.getLong(obj, j9));
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 6:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).F(i20, unsafe.getInt(obj, j9));
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 7:
                    iArr = iArr2;
                    c3 = 2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        boolean c9 = v0.f11403c.c(obj, j9);
                        C0627j c0627j4 = (C0627j) o8.f11311a;
                        c0627j4.L(i20, 0);
                        c0627j4.C(c9 ? (byte) 1 : (byte) 0);
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 8:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        Object object = unsafe.getObject(obj, j9);
                        if (object instanceof String) {
                            C0627j c0627j5 = (C0627j) o8.f11311a;
                            c3 = 2;
                            c0627j5.L(i20, 2);
                            c0627j5.K((String) object);
                        } else {
                            c3 = 2;
                            C0627j c0627j6 = (C0627j) o8.f11311a;
                            c0627j6.L(i20, 2);
                            c0627j6.E((AbstractC0626i) object);
                        }
                    } else {
                        c3 = 2;
                    }
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        o8.b(i20, unsafe.getObject(obj, j9), w9.l(i18));
                    }
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 10:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        AbstractC0626i abstractC0626i = (AbstractC0626i) unsafe.getObject(obj, j9);
                        C0627j c0627j7 = (C0627j) o8.f11311a;
                        c0627j7.L(i20, 2);
                        c0627j7.E(abstractC0626i);
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        int i25 = unsafe.getInt(obj, j9);
                        C0627j c0627j8 = (C0627j) o8.f11311a;
                        c0627j8.L(i20, 0);
                        c0627j8.M(i25);
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 12:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        int i26 = unsafe.getInt(obj, j9);
                        C0627j c0627j9 = (C0627j) o8.f11311a;
                        c0627j9.L(i20, 0);
                        c0627j9.J(i26);
                        c3 = 2;
                        w9 = this;
                        i18 += 3;
                        iArr2 = iArr;
                        i16 = 1048575;
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 13:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).F(i20, unsafe.getInt(obj, j9));
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 14:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        ((C0627j) o8.f11311a).H(i20, unsafe.getLong(obj, j9));
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 15:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        int i27 = unsafe.getInt(obj, j9);
                        C0627j c0627j10 = (C0627j) o8.f11311a;
                        c0627j10.L(i20, 0);
                        c0627j10.M((i27 >> 31) ^ (i27 << 1));
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 16:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        long j10 = unsafe.getLong(obj, j9);
                        ((C0627j) o8.f11311a).N(i20, (j10 << 1) ^ (j10 >> 63));
                    }
                    c3 = 2;
                    w9 = this;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    iArr = iArr2;
                    if (w9.n(obj, i18, i17, i19, i9)) {
                        o8.a(i20, unsafe.getObject(obj, j9), w9.l(i18));
                    }
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 18:
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    f0.m(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 19:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.q(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.s(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 21:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.y(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 22:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.r(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 23:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.p(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 24:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.o(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 25:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.l(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 26:
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    int i28 = iArr[i18];
                    List list = (List) unsafe.getObject(obj, j9);
                    Class cls = f0.f11348a;
                    if (list != null && !list.isEmpty()) {
                        o8.getClass();
                        boolean z9 = list instanceof I;
                        C0627j c0627j11 = (C0627j) o8.f11311a;
                        if (z9) {
                            I i29 = (I) list;
                            for (int i30 = 0; i30 < list.size(); i30++) {
                                Object c10 = i29.c(i30);
                                if (c10 instanceof String) {
                                    c0627j11.L(i28, 2);
                                    c0627j11.K((String) c10);
                                } else {
                                    c0627j11.L(i28, 2);
                                    c0627j11.E((AbstractC0626i) c10);
                                }
                            }
                        } else {
                            for (int i31 = 0; i31 < list.size(); i31++) {
                                String str = (String) list.get(i31);
                                c0627j11.L(i28, 2);
                                c0627j11.K(str);
                            }
                        }
                    }
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                    break;
                case 27:
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    int i32 = iArr[i18];
                    List list2 = (List) unsafe.getObject(obj, j9);
                    InterfaceC0622e0 l = w9.l(i18);
                    Class cls2 = f0.f11348a;
                    if (list2 != null && !list2.isEmpty()) {
                        o8.getClass();
                        for (int i33 = 0; i33 < list2.size(); i33++) {
                            o8.b(i32, list2.get(i33), l);
                        }
                    }
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                    break;
                case 28:
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    int i34 = iArr[i18];
                    List list3 = (List) unsafe.getObject(obj, j9);
                    Class cls3 = f0.f11348a;
                    if (list3 != null && !list3.isEmpty()) {
                        o8.getClass();
                        for (int i35 = 0; i35 < list3.size(); i35++) {
                            AbstractC0626i abstractC0626i2 = (AbstractC0626i) list3.get(i35);
                            C0627j c0627j12 = (C0627j) o8.f11311a;
                            c0627j12.L(i34, 2);
                            c0627j12.E(abstractC0626i2);
                        }
                    }
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                    break;
                case 29:
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    f0.x(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 30:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.n(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 31:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.t(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 32:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.u(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 33:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.v(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 34:
                    i12 = i17;
                    i13 = i19;
                    iArr = iArr2;
                    f0.w(iArr[i18], (List) unsafe.getObject(obj, j9), o8, false);
                    i17 = i12;
                    i19 = i13;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 35:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.m(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 36:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.q(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 37:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.s(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 38:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.y(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 39:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.r(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 40:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.p(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 41:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.o(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 42:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.l(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 43:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.x(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 44:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.n(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 45:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.t(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 46:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.u(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 47:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.v(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 48:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    z8 = true;
                    f0.w(iArr[i18], (List) unsafe.getObject(obj, j9), o8, true);
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 49:
                    i14 = i17;
                    i15 = i19;
                    iArr = iArr2;
                    int i36 = iArr[i18];
                    List list4 = (List) unsafe.getObject(obj, j9);
                    InterfaceC0622e0 l8 = w9.l(i18);
                    Class cls4 = f0.f11348a;
                    if (list4 != null && !list4.isEmpty()) {
                        o8.getClass();
                        for (int i37 = 0; i37 < list4.size(); i37++) {
                            o8.a(i36, list4.get(i37), l8);
                        }
                    }
                    z8 = true;
                    i17 = i14;
                    i19 = i15;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j9);
                    if (object2 != null) {
                        Object obj2 = w9.f11320b[(i18 / 3) * 2];
                        w9.l.getClass();
                        b5.m mVar = ((P) obj2).f11312a;
                        C0627j c0627j13 = (C0627j) o8.f11311a;
                        c0627j13.getClass();
                        Iterator it = ((Q) object2).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            c0627j13.L(i20, 2);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i38 = C0634q.f11386c;
                            int z10 = C0627j.z(i21);
                            int i39 = i17;
                            A0 a02 = D0.f11277d;
                            int i40 = i19;
                            z0 z0Var2 = (z0) mVar.f9451b;
                            if (z0Var2 == a02) {
                                z10 *= 2;
                            }
                            Iterator it2 = it;
                            int[] iArr3 = iArr2;
                            switch (z0Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    B8 = 8;
                                    int i41 = B8 + z10;
                                    int z11 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                        z11 *= 2;
                                    }
                                    switch (z0Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            B9 = 8;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2);
                                            C0634q.b(c0627j13, z0Var, 2, value2);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 1:
                                            ((Float) value).getClass();
                                            B9 = 4;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22 = entry.getKey();
                                            Object value22 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22);
                                            C0634q.b(c0627j13, z0Var, 2, value22);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 2:
                                            B9 = C0627j.B(((Long) value).longValue());
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key222 = entry.getKey();
                                            Object value222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key222);
                                            C0634q.b(c0627j13, z0Var, 2, value222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 3:
                                            B9 = C0627j.B(((Long) value).longValue());
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2222 = entry.getKey();
                                            Object value2222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2222);
                                            C0634q.b(c0627j13, z0Var, 2, value2222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 4:
                                            B9 = C0627j.x(((Integer) value).intValue());
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22222 = entry.getKey();
                                            Object value22222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22222);
                                            C0634q.b(c0627j13, z0Var, 2, value22222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 5:
                                            ((Long) value).getClass();
                                            B9 = 8;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key222222 = entry.getKey();
                                            Object value222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key222222);
                                            C0634q.b(c0627j13, z0Var, 2, value222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 6:
                                            ((Integer) value).getClass();
                                            B9 = 4;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2222222 = entry.getKey();
                                            Object value2222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2222222);
                                            C0634q.b(c0627j13, z0Var, 2, value2222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            B9 = i21;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22222222 = entry.getKey();
                                            Object value22222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22222222);
                                            C0634q.b(c0627j13, z0Var, 2, value22222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 8:
                                            B9 = value instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) value) : C0627j.y((String) value);
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key222222222 = entry.getKey();
                                            Object value222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                            B9 = ((AbstractC0639w) ((AbstractC0613a) value)).a(null);
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2222222222 = entry.getKey();
                                            Object value2222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value2222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 10:
                                            a2 = ((AbstractC0639w) ((AbstractC0613a) value)).a(null);
                                            A8 = C0627j.A(a2);
                                            B9 = a2 + A8;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22222222222 = entry.getKey();
                                            Object value22222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value22222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                            if (value instanceof AbstractC0626i) {
                                                B9 = C0627j.w((AbstractC0626i) value);
                                                c0627j13.M(B9 + z11 + i41);
                                                Object key222222222222 = entry.getKey();
                                                Object value222222222222 = entry.getValue();
                                                C0634q.b(c0627j13, z0Var2, i21, key222222222222);
                                                C0634q.b(c0627j13, z0Var, 2, value222222222222);
                                                i17 = i39;
                                                i19 = i40;
                                                it = it2;
                                                iArr2 = iArr3;
                                                i21 = 1;
                                            } else {
                                                a2 = ((byte[]) value).length;
                                                A8 = C0627j.A(a2);
                                                B9 = a2 + A8;
                                                c0627j13.M(B9 + z11 + i41);
                                                Object key2222222222222 = entry.getKey();
                                                Object value2222222222222 = entry.getValue();
                                                C0634q.b(c0627j13, z0Var2, i21, key2222222222222);
                                                C0634q.b(c0627j13, z0Var, 2, value2222222222222);
                                                i17 = i39;
                                                i19 = i40;
                                                it = it2;
                                                iArr2 = iArr3;
                                                i21 = 1;
                                            }
                                        case 12:
                                            B9 = C0627j.A(((Integer) value).intValue());
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22222222222222 = entry.getKey();
                                            Object value22222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value22222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 13:
                                            B9 = value instanceof InterfaceC0641y ? C0627j.x(((InterfaceC0641y) value).a()) : C0627j.x(((Integer) value).intValue());
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key222222222222222 = entry.getKey();
                                            Object value222222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key222222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value222222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 14:
                                            ((Integer) value).getClass();
                                            B9 = 4;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2222222222222222 = entry.getKey();
                                            Object value2222222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2222222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value2222222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 15:
                                            ((Long) value).getClass();
                                            B9 = 8;
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key22222222222222222 = entry.getKey();
                                            Object value22222222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key22222222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value22222222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            B9 = C0627j.A((intValue >> 31) ^ (intValue << 1));
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key222222222222222222 = entry.getKey();
                                            Object value222222222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key222222222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value222222222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                            long longValue = ((Long) value).longValue();
                                            B9 = C0627j.B((longValue << i21) ^ (longValue >> 63));
                                            c0627j13.M(B9 + z11 + i41);
                                            Object key2222222222222222222 = entry.getKey();
                                            Object value2222222222222222222 = entry.getValue();
                                            C0634q.b(c0627j13, z0Var2, i21, key2222222222222222222);
                                            C0634q.b(c0627j13, z0Var, 2, value2222222222222222222);
                                            i17 = i39;
                                            i19 = i40;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i21 = 1;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                case 1:
                                    ((Float) key).getClass();
                                    B8 = 4;
                                    int i412 = B8 + z10;
                                    int z112 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 2:
                                    B8 = C0627j.B(((Long) key).longValue());
                                    int i4122 = B8 + z10;
                                    int z1122 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 3:
                                    B8 = C0627j.B(((Long) key).longValue());
                                    int i41222 = B8 + z10;
                                    int z11222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 4:
                                    B8 = C0627j.x(((Integer) key).intValue());
                                    int i412222 = B8 + z10;
                                    int z112222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 5:
                                    ((Long) key).getClass();
                                    B8 = 8;
                                    int i4122222 = B8 + z10;
                                    int z1122222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 6:
                                    ((Integer) key).getClass();
                                    B8 = 4;
                                    int i41222222 = B8 + z10;
                                    int z11222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 7:
                                    ((Boolean) key).getClass();
                                    B8 = i21;
                                    int i412222222 = B8 + z10;
                                    int z112222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 8:
                                    B8 = key instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) key) : C0627j.y((String) key);
                                    int i4122222222 = B8 + z10;
                                    int z1122222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    B8 = ((AbstractC0639w) ((AbstractC0613a) key)).a(null);
                                    int i41222222222 = B8 + z10;
                                    int z11222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 10:
                                    int a4 = ((AbstractC0639w) ((AbstractC0613a) key)).a(null);
                                    B8 = C0627j.A(a4) + a4;
                                    int i412222222222 = B8 + z10;
                                    int z112222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    if (key instanceof AbstractC0626i) {
                                        B8 = C0627j.w((AbstractC0626i) key);
                                    } else {
                                        int length2 = ((byte[]) key).length;
                                        B8 = length2 + C0627j.A(length2);
                                    }
                                    int i4122222222222 = B8 + z10;
                                    int z1122222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 12:
                                    B8 = C0627j.A(((Integer) key).intValue());
                                    int i41222222222222 = B8 + z10;
                                    int z11222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 13:
                                    B8 = key instanceof InterfaceC0641y ? C0627j.x(((InterfaceC0641y) key).a()) : C0627j.x(((Integer) key).intValue());
                                    int i412222222222222 = B8 + z10;
                                    int z112222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    B8 = 4;
                                    int i4122222222222222 = B8 + z10;
                                    int z1122222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    B8 = 8;
                                    int i41222222222222222 = B8 + z10;
                                    int z11222222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    B8 = C0627j.A((intValue2 << 1) ^ (intValue2 >> 31));
                                    int i412222222222222222 = B8 + z10;
                                    int z112222222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    long longValue2 = ((Long) key).longValue();
                                    B8 = C0627j.B((longValue2 << i21) ^ (longValue2 >> 63));
                                    int i4122222222222222222 = B8 + z10;
                                    int z1122222222222222222 = C0627j.z(2);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i10 = i17;
                    i11 = i19;
                    iArr = iArr2;
                    i17 = i10;
                    i19 = i11;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 51:
                    if (w9.p(obj, i20, i18)) {
                        double doubleValue = ((Double) v0.f11403c.i(obj, j9)).doubleValue();
                        C0627j c0627j14 = (C0627j) o8.f11311a;
                        c0627j14.getClass();
                        c0627j14.H(i20, Double.doubleToRawLongBits(doubleValue));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 52:
                    if (w9.p(obj, i20, i18)) {
                        float floatValue = ((Float) v0.f11403c.i(obj, j9)).floatValue();
                        C0627j c0627j15 = (C0627j) o8.f11311a;
                        c0627j15.getClass();
                        c0627j15.F(i20, Float.floatToRawIntBits(floatValue));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 53:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).N(i20, x(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 54:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).N(i20, x(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 55:
                    if (w9.p(obj, i20, i18)) {
                        int w10 = w(obj, j9);
                        C0627j c0627j16 = (C0627j) o8.f11311a;
                        c0627j16.L(i20, 0);
                        c0627j16.J(w10);
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 56:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).H(i20, x(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 57:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).F(i20, w(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 58:
                    if (w9.p(obj, i20, i18)) {
                        boolean booleanValue = ((Boolean) v0.f11403c.i(obj, j9)).booleanValue();
                        C0627j c0627j17 = (C0627j) o8.f11311a;
                        c0627j17.L(i20, 0);
                        c0627j17.C(booleanValue ? (byte) 1 : (byte) 0);
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 59:
                    if (w9.p(obj, i20, i18)) {
                        Object object3 = unsafe.getObject(obj, j9);
                        if (object3 instanceof String) {
                            C0627j c0627j18 = (C0627j) o8.f11311a;
                            c0627j18.L(i20, 2);
                            c0627j18.K((String) object3);
                        } else {
                            C0627j c0627j19 = (C0627j) o8.f11311a;
                            c0627j19.L(i20, 2);
                            c0627j19.E((AbstractC0626i) object3);
                        }
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (w9.p(obj, i20, i18)) {
                        o8.b(i20, unsafe.getObject(obj, j9), w9.l(i18));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 61:
                    if (w9.p(obj, i20, i18)) {
                        AbstractC0626i abstractC0626i3 = (AbstractC0626i) unsafe.getObject(obj, j9);
                        C0627j c0627j20 = (C0627j) o8.f11311a;
                        c0627j20.L(i20, 2);
                        c0627j20.E(abstractC0626i3);
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 62:
                    if (w9.p(obj, i20, i18)) {
                        int w11 = w(obj, j9);
                        C0627j c0627j21 = (C0627j) o8.f11311a;
                        c0627j21.L(i20, 0);
                        c0627j21.M(w11);
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 63:
                    if (w9.p(obj, i20, i18)) {
                        int w12 = w(obj, j9);
                        C0627j c0627j22 = (C0627j) o8.f11311a;
                        c0627j22.L(i20, 0);
                        c0627j22.J(w12);
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 64:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).F(i20, w(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 65:
                    if (w9.p(obj, i20, i18)) {
                        ((C0627j) o8.f11311a).H(i20, x(obj, j9));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 66:
                    if (w9.p(obj, i20, i18)) {
                        int w13 = w(obj, j9);
                        C0627j c0627j23 = (C0627j) o8.f11311a;
                        c0627j23.L(i20, 0);
                        c0627j23.M((w13 >> 31) ^ (w13 << 1));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 67:
                    if (w9.p(obj, i20, i18)) {
                        long x8 = x(obj, j9);
                        ((C0627j) o8.f11311a).N(i20, (x8 << 1) ^ (x8 >> 63));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                case 68:
                    if (w9.p(obj, i20, i18)) {
                        o8.a(i20, unsafe.getObject(obj, j9), w9.l(i18));
                    }
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
                default:
                    iArr = iArr2;
                    c3 = 2;
                    i18 += 3;
                    iArr2 = iArr;
                    i16 = 1048575;
            }
        }
        w9.f11329k.getClass();
        ((AbstractC0639w) obj).unknownFields.e(o8);
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!o(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i9 = 0;
        while (true) {
            int[] iArr = this.f11319a;
            if (i9 >= iArr.length) {
                f0.j(this.f11329k, obj, obj2);
                return;
            }
            int I8 = I(i9);
            long j9 = I8 & 1048575;
            int i10 = iArr[i9];
            switch (H(I8)) {
                case 0:
                    obj3 = obj;
                    if (!m(i9, obj2)) {
                        break;
                    } else {
                        u0 u0Var = v0.f11403c;
                        u0Var.m(obj3, j9, u0Var.e(obj2, j9));
                        D(i9, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var2 = v0.f11403c;
                        u0Var2.n(obj3, j9, u0Var2.f(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var3 = v0.f11403c;
                        u0Var3.p(obj3, j9, u0Var3.h(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var4 = v0.f11403c;
                        u0Var4.p(obj3, j9, u0Var4.h(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var5 = v0.f11403c;
                        u0Var5.p(obj3, j9, u0Var5.h(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var6 = v0.f11403c;
                        u0Var6.k(obj3, j9, u0Var6.c(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.o(obj3, j9, v0.f11403c.i(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    obj3 = obj;
                    q(i9, obj3, obj2);
                    continue;
                case 10:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.o(obj3, j9, v0.f11403c.i(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        u0 u0Var7 = v0.f11403c;
                        u0Var7.p(obj3, j9, u0Var7.h(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (m(i9, obj2)) {
                        v0.n(j9, obj3, v0.f11403c.g(obj2, j9));
                        D(i9, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (m(i9, obj2)) {
                        u0 u0Var8 = v0.f11403c;
                        obj3 = obj;
                        u0Var8.p(obj3, j9, u0Var8.h(obj2, j9));
                        D(i9, obj3);
                        break;
                    }
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    q(i9, obj, obj2);
                    break;
                case 18:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                    this.f11328j.b(obj, j9, obj2);
                    break;
                case 50:
                    Class cls = f0.f11348a;
                    u0 u0Var9 = v0.f11403c;
                    Object i11 = u0Var9.i(obj, j9);
                    Object i12 = u0Var9.i(obj2, j9);
                    this.l.getClass();
                    v0.o(obj, j9, S.a(i11, i12));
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
                    if (p(obj2, i10, i9)) {
                        v0.o(obj, j9, v0.f11403c.i(obj2, j9));
                        v0.n(iArr[i9 + 2] & 1048575, obj, i10);
                        break;
                    }
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    r(i9, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (p(obj2, i10, i9)) {
                        v0.o(obj, j9, v0.f11403c.i(obj2, j9));
                        v0.n(iArr[i9 + 2] & 1048575, obj, i10);
                        break;
                    }
                    break;
                case 68:
                    r(i9, obj, obj2);
                    break;
            }
            obj3 = obj;
            i9 += 3;
            obj = obj3;
        }
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void b(Object obj) {
        if (o(obj)) {
            if (obj instanceof AbstractC0639w) {
                AbstractC0639w abstractC0639w = (AbstractC0639w) obj;
                abstractC0639w.l(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                abstractC0639w.memoizedHashCode = 0;
                abstractC0639w.i();
            }
            int[] iArr = this.f11319a;
            int length = iArr.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int I8 = I(i9);
                long j9 = 1048575 & I8;
                int H8 = H(I8);
                if (H8 != 9) {
                    if (H8 != 60 && H8 != 68) {
                        switch (H8) {
                            case 18:
                            case 19:
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                                this.f11328j.a(obj, j9);
                                break;
                            case 50:
                                Unsafe unsafe = f11318n;
                                Object object = unsafe.getObject(obj, j9);
                                if (object != null) {
                                    this.l.getClass();
                                    ((Q) object).f11314a = false;
                                    unsafe.putObject(obj, j9, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (p(obj, iArr[i9], i9)) {
                        l(i9).b(f11318n.getObject(obj, j9));
                    }
                }
                if (m(i9, obj)) {
                    l(i9).b(f11318n.getObject(obj, j9));
                }
            }
            this.f11329k.getClass();
            m0 m0Var = ((AbstractC0639w) obj).unknownFields;
            if (m0Var.f11379e) {
                m0Var.f11379e = false;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final boolean c(Object obj) {
        int i9;
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f11325g) {
            int i15 = this.f11324f[i14];
            int[] iArr = this.f11319a;
            int i16 = iArr[i15];
            int I8 = I(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f11318n.getInt(obj, i18);
                }
                i10 = i15;
                i11 = i13;
                i9 = i18;
            } else {
                int i20 = i13;
                i9 = i12;
                i10 = i15;
                i11 = i20;
            }
            if ((268435456 & I8) == 0 || n(obj, i10, i9, i11, i19)) {
                int H8 = H(I8);
                if (H8 == 9 || H8 == 17) {
                    if (n(obj, i10, i9, i11, i19)) {
                        if (!l(i10).c(v0.f11403c.i(obj, I8 & 1048575))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i9;
                    i13 = i11;
                } else {
                    if (H8 != 27) {
                        if (H8 == 60 || H8 == 68) {
                            if (p(obj, i16, i10)) {
                                if (!l(i10).c(v0.f11403c.i(obj, I8 & 1048575))) {
                                }
                            } else {
                                continue;
                            }
                            i14++;
                            i12 = i9;
                            i13 = i11;
                        } else if (H8 != 49) {
                            if (H8 != 50) {
                                continue;
                            } else {
                                Object i21 = v0.f11403c.i(obj, I8 & 1048575);
                                this.l.getClass();
                                Q q4 = (Q) i21;
                                if (q4.isEmpty()) {
                                    continue;
                                } else {
                                    if (((z0) ((P) this.f11320b[(i10 / 3) * 2]).f11312a.f9452c).f11279a != E0.MESSAGE) {
                                        continue;
                                    } else {
                                        InterfaceC0622e0 interfaceC0622e0 = null;
                                        for (Object obj2 : q4.values()) {
                                            if (interfaceC0622e0 == null) {
                                                interfaceC0622e0 = C0618c0.f11338c.a(obj2.getClass());
                                            }
                                            if (!interfaceC0622e0.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i14++;
                            i12 = i9;
                            i13 = i11;
                        }
                    }
                    List list = (List) v0.f11403c.i(obj, I8 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC0622e0 l = l(i10);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (l.c(list.get(i22))) {
                            }
                        }
                    }
                    i14++;
                    i12 = i9;
                    i13 = i11;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x031d A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC0622e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(AbstractC0639w abstractC0639w) {
        int i9;
        int i10;
        int z8;
        int z9;
        int z10;
        int B8;
        int z11;
        int x8;
        int z12;
        int z13;
        int v9;
        int i11;
        int c3;
        int i12;
        int i13;
        int z14;
        int size;
        int i14;
        int z15;
        int z16;
        int size2;
        int z17;
        int A8;
        int i15;
        int i16;
        int B9;
        int a2;
        int A9;
        z0 z0Var;
        int B10;
        int a4;
        int A10;
        int z18;
        int z19;
        int z20;
        int B11;
        int z21;
        int x9;
        int z22;
        int A11;
        W w9 = this;
        AbstractC0639w abstractC0639w2 = abstractC0639w;
        int i17 = 2;
        int i18 = 1;
        Unsafe unsafe = f11318n;
        int i19 = 1048575;
        int i20 = 1048575;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            int[] iArr = w9.f11319a;
            if (i21 >= iArr.length) {
                w9.f11329k.getClass();
                return abstractC0639w2.unknownFields.b() + i23;
            }
            int I8 = w9.I(i21);
            int H8 = H(I8);
            int i24 = iArr[i21];
            int i25 = iArr[i21 + 2];
            int i26 = i25 & i19;
            int i27 = i17;
            if (H8 <= 17) {
                if (i26 != i20) {
                    i22 = i26 == i19 ? 0 : unsafe.getInt(abstractC0639w2, i26);
                    i20 = i26;
                }
                i9 = i18 << (i25 >>> 20);
            } else {
                i9 = 0;
            }
            long j9 = I8 & i19;
            if (H8 >= r.f11390b.f11394a) {
                int i28 = r.f11391c.f11394a;
            }
            char c9 = '?';
            switch (H8) {
                case 0:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z8 = C0627j.z(i24) + 8;
                        i23 += z8;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    } else {
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                case 1:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z9 = C0627j.z(i24);
                        z13 = z9 + 4;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 2:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        long j10 = unsafe.getLong(abstractC0639w2, j9);
                        z10 = C0627j.z(i24);
                        B8 = C0627j.B(j10);
                        i23 += B8 + z10;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 3:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        long j11 = unsafe.getLong(abstractC0639w2, j9);
                        z10 = C0627j.z(i24);
                        B8 = C0627j.B(j11);
                        i23 += B8 + z10;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 4:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        int i29 = unsafe.getInt(abstractC0639w2, j9);
                        z11 = C0627j.z(i24);
                        x8 = C0627j.x(i29);
                        v9 = x8 + z11;
                        i23 += v9;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 5:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z12 = C0627j.z(i24);
                        z13 = z12 + 8;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 6:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z9 = C0627j.z(i24);
                        z13 = z9 + 4;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 7:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z13 = C0627j.z(i24) + 1;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 8:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        Object object = unsafe.getObject(abstractC0639w2, j9);
                        i23 = (object instanceof AbstractC0626i ? C0627j.v(i24, (AbstractC0626i) object) : C0627j.y((String) object) + C0627j.z(i24)) + i23;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        Object object2 = unsafe.getObject(abstractC0639w2, j9);
                        InterfaceC0622e0 l = w9.l(i21);
                        Class cls = f0.f11348a;
                        int z23 = C0627j.z(i24);
                        int a6 = ((AbstractC0613a) object2).a(l);
                        i23 += C0627j.A(a6) + a6 + z23;
                    }
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 10:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        v9 = C0627j.v(i24, (AbstractC0626i) unsafe.getObject(abstractC0639w2, j9));
                        i23 += v9;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        int i30 = unsafe.getInt(abstractC0639w2, j9);
                        z11 = C0627j.z(i24);
                        x8 = C0627j.A(i30);
                        v9 = x8 + z11;
                        i23 += v9;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 12:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        int i31 = unsafe.getInt(abstractC0639w2, j9);
                        z11 = C0627j.z(i24);
                        x8 = C0627j.x(i31);
                        v9 = x8 + z11;
                        i23 += v9;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 13:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z9 = C0627j.z(i24);
                        z13 = z9 + 4;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 14:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z12 = C0627j.z(i24);
                        z13 = z12 + 8;
                        i23 += z13;
                    }
                    w9 = this;
                    abstractC0639w2 = abstractC0639w;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 15:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        int i32 = unsafe.getInt(abstractC0639w2, j9);
                        z11 = C0627j.z(i24);
                        x8 = C0627j.A((i32 >> 31) ^ (i32 << 1));
                        v9 = x8 + z11;
                        i23 += v9;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 16:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        long j12 = unsafe.getLong(abstractC0639w2, j9);
                        z10 = C0627j.z(i24);
                        B8 = C0627j.B((j12 >> 63) ^ (j12 << i10));
                        i23 += B8 + z10;
                    }
                    w9 = this;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    i10 = i18;
                    if (w9.n(abstractC0639w2, i21, i20, i22, i9)) {
                        z8 = ((AbstractC0613a) unsafe.getObject(abstractC0639w2, j9)).a(w9.l(i21)) + (C0627j.z(i24) * 2);
                        i23 += z8;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    } else {
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                case 18:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.c(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 19:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.b(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls2 = f0.f11348a;
                    if (list.size() != 0) {
                        z14 = (C0627j.z(i24) * list.size()) + f0.e(list);
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 21:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list2 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls3 = f0.f11348a;
                    size = list2.size();
                    if (size != 0) {
                        i14 = f0.i(list2);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 22:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list3 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls4 = f0.f11348a;
                    size = list3.size();
                    if (size != 0) {
                        i14 = f0.d(list3);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 23:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.c(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 24:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.b(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 25:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list4 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls5 = f0.f11348a;
                    int size3 = list4.size();
                    i23 += size3 == 0 ? 0 : (C0627j.z(i24) + 1) * size3;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 26:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list5 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls6 = f0.f11348a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        z14 = C0627j.z(i24) * size4;
                        if (list5 instanceof I) {
                            I i33 = (I) list5;
                            for (int i34 = 0; i34 < size4; i34++) {
                                Object c10 = i33.c(i34);
                                z14 = (c10 instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) c10) : C0627j.y((String) c10)) + z14;
                            }
                        } else {
                            for (int i35 = 0; i35 < size4; i35++) {
                                Object obj = list5.get(i35);
                                z14 = (obj instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) obj) : C0627j.y((String) obj)) + z14;
                            }
                        }
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 27:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list6 = (List) unsafe.getObject(abstractC0639w2, j9);
                    InterfaceC0622e0 l8 = w9.l(i21);
                    Class cls7 = f0.f11348a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        z16 = 0;
                    } else {
                        z16 = C0627j.z(i24) * size5;
                        for (int i36 = 0; i36 < size5; i36++) {
                            int a9 = ((AbstractC0613a) list6.get(i36)).a(l8);
                            z16 += C0627j.A(a9) + a9;
                        }
                    }
                    i23 += z16;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 28:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list7 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls8 = f0.f11348a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        z14 = C0627j.z(i24) * size6;
                        for (int i37 = 0; i37 < list7.size(); i37++) {
                            z14 += C0627j.w((AbstractC0626i) list7.get(i37));
                        }
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 29:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list8 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls9 = f0.f11348a;
                    size = list8.size();
                    if (size != 0) {
                        i14 = f0.h(list8);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 30:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list9 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls10 = f0.f11348a;
                    size = list9.size();
                    if (size != 0) {
                        i14 = f0.a(list9);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 31:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.b(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 32:
                    i11 = i20;
                    i10 = i18;
                    c3 = f0.c(i24, (List) unsafe.getObject(abstractC0639w2, j9));
                    i23 += c3;
                    i20 = i11;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 33:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list10 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls11 = f0.f11348a;
                    size = list10.size();
                    if (size != 0) {
                        i14 = f0.f(list10);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 34:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list11 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls12 = f0.f11348a;
                    size = list11.size();
                    if (size != 0) {
                        i14 = f0.g(list11);
                        z15 = C0627j.z(i24);
                        z14 = (z15 * size) + i14;
                        i23 += z14;
                        i20 = i12;
                        i22 = i13;
                        i21 += 3;
                        i17 = i27;
                        i18 = i10;
                        i19 = 1048575;
                    }
                    z14 = 0;
                    i23 += z14;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 35:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list12 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls13 = f0.f11348a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 36:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list13 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls14 = f0.f11348a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 37:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.e((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 38:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.i((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 39:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.d((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 40:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list14 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls15 = f0.f11348a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 41:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list15 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls16 = f0.f11348a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 42:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list16 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls17 = f0.f11348a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 43:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.h((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 44:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.a((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 45:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list17 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls18 = f0.f11348a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 46:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list18 = (List) unsafe.getObject(abstractC0639w2, j9);
                    Class cls19 = f0.f11348a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 47:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.f((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 48:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    size2 = f0.g((List) unsafe.getObject(abstractC0639w2, j9));
                    if (size2 > 0) {
                        z17 = C0627j.z(i24);
                        A8 = C0627j.A(size2);
                        i23 += A8 + z17 + size2;
                    }
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 49:
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    List list19 = (List) unsafe.getObject(abstractC0639w2, j9);
                    InterfaceC0622e0 l9 = w9.l(i21);
                    Class cls20 = f0.f11348a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i15 = 0;
                    } else {
                        i15 = 0;
                        for (int i38 = 0; i38 < size7; i38++) {
                            i15 += ((AbstractC0613a) list19.get(i38)).a(l9) + (C0627j.z(i24) * 2);
                        }
                    }
                    i23 += i15;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 50:
                    Object object3 = unsafe.getObject(abstractC0639w2, j9);
                    Object obj2 = w9.f11320b[(i21 / 3) * 2];
                    w9.l.getClass();
                    Q q4 = (Q) object3;
                    P p9 = (P) obj2;
                    if (q4.isEmpty()) {
                        i16 = 0;
                    } else {
                        i16 = 0;
                        for (Map.Entry entry : q4.entrySet()) {
                            char c11 = c9;
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            p9.getClass();
                            int z24 = C0627j.z(i24);
                            int i39 = i18;
                            b5.m mVar = p9.f11312a;
                            int i40 = C0634q.f11386c;
                            int z25 = C0627j.z(i39);
                            A0 a02 = D0.f11277d;
                            z0 z0Var2 = (z0) mVar.f9451b;
                            if (z0Var2 == a02) {
                                z25 *= 2;
                            }
                            int i41 = i20;
                            int i42 = i22;
                            switch (z0Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    B9 = 8;
                                    int i43 = B9 + z25;
                                    int z26 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                        z26 *= 2;
                                    }
                                    switch (z0Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            B10 = 8;
                                            int i44 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44) + i44 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 1:
                                            ((Float) value).getClass();
                                            B10 = 4;
                                            int i442 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442) + i442 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 2:
                                            B10 = C0627j.B(((Long) value).longValue());
                                            int i4422 = B10 + z26 + i43;
                                            i16 += C0627j.A(i4422) + i4422 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 3:
                                            B10 = C0627j.B(((Long) value).longValue());
                                            int i44222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44222) + i44222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 4:
                                            B10 = C0627j.x(((Integer) value).intValue());
                                            int i442222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442222) + i442222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 5:
                                            ((Long) value).getClass();
                                            B10 = 8;
                                            int i4422222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i4422222) + i4422222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 6:
                                            ((Integer) value).getClass();
                                            B10 = 4;
                                            int i44222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44222222) + i44222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            B10 = i39;
                                            int i442222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442222222) + i442222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 8:
                                            B10 = value instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) value) : C0627j.y((String) value);
                                            int i4422222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i4422222222) + i4422222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                            B10 = ((AbstractC0639w) ((AbstractC0613a) value)).a(null);
                                            int i44222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44222222222) + i44222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 10:
                                            a4 = ((AbstractC0639w) ((AbstractC0613a) value)).a(null);
                                            A10 = C0627j.A(a4);
                                            B10 = a4 + A10;
                                            int i442222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442222222222) + i442222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                            if (value instanceof AbstractC0626i) {
                                                B10 = C0627j.w((AbstractC0626i) value);
                                                int i4422222222222 = B10 + z26 + i43;
                                                i16 += C0627j.A(i4422222222222) + i4422222222222 + z24;
                                                c9 = c11;
                                                i18 = i39;
                                                i20 = i41;
                                                i22 = i42;
                                            } else {
                                                a4 = ((byte[]) value).length;
                                                A10 = C0627j.A(a4);
                                                B10 = a4 + A10;
                                                int i44222222222222 = B10 + z26 + i43;
                                                i16 += C0627j.A(i44222222222222) + i44222222222222 + z24;
                                                c9 = c11;
                                                i18 = i39;
                                                i20 = i41;
                                                i22 = i42;
                                            }
                                        case 12:
                                            B10 = C0627j.A(((Integer) value).intValue());
                                            int i442222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442222222222222) + i442222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 13:
                                            B10 = value instanceof InterfaceC0641y ? C0627j.x(((InterfaceC0641y) value).a()) : C0627j.x(((Integer) value).intValue());
                                            int i4422222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i4422222222222222) + i4422222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 14:
                                            ((Integer) value).getClass();
                                            B10 = 4;
                                            int i44222222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44222222222222222) + i44222222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 15:
                                            ((Long) value).getClass();
                                            B10 = 8;
                                            int i442222222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i442222222222222222) + i442222222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            B10 = C0627j.A((intValue >> 31) ^ (intValue << 1));
                                            int i4422222222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i4422222222222222222) + i4422222222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                            long longValue = ((Long) value).longValue();
                                            B10 = C0627j.B((longValue >> c11) ^ (longValue << i39));
                                            int i44222222222222222222 = B10 + z26 + i43;
                                            i16 += C0627j.A(i44222222222222222222) + i44222222222222222222 + z24;
                                            c9 = c11;
                                            i18 = i39;
                                            i20 = i41;
                                            i22 = i42;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                case 1:
                                    ((Float) key).getClass();
                                    B9 = 4;
                                    int i432 = B9 + z25;
                                    int z262 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 2:
                                    B9 = C0627j.B(((Long) key).longValue());
                                    int i4322 = B9 + z25;
                                    int z2622 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 3:
                                    B9 = C0627j.B(((Long) key).longValue());
                                    int i43222 = B9 + z25;
                                    int z26222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 4:
                                    B9 = C0627j.x(((Integer) key).intValue());
                                    int i432222 = B9 + z25;
                                    int z262222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 5:
                                    ((Long) key).getClass();
                                    B9 = 8;
                                    int i4322222 = B9 + z25;
                                    int z2622222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 6:
                                    ((Integer) key).getClass();
                                    B9 = 4;
                                    int i43222222 = B9 + z25;
                                    int z26222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 7:
                                    ((Boolean) key).getClass();
                                    B9 = i39;
                                    int i432222222 = B9 + z25;
                                    int z262222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 8:
                                    B9 = key instanceof AbstractC0626i ? C0627j.w((AbstractC0626i) key) : C0627j.y((String) key);
                                    int i4322222222 = B9 + z25;
                                    int z2622222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    B9 = ((AbstractC0639w) ((AbstractC0613a) key)).a(null);
                                    int i43222222222 = B9 + z25;
                                    int z26222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 10:
                                    a2 = ((AbstractC0639w) ((AbstractC0613a) key)).a(null);
                                    A9 = C0627j.A(a2);
                                    B9 = a2 + A9;
                                    int i432222222222 = B9 + z25;
                                    int z262222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    if (key instanceof AbstractC0626i) {
                                        B9 = C0627j.w((AbstractC0626i) key);
                                        int i4322222222222 = B9 + z25;
                                        int z2622222222222 = C0627j.z(i27);
                                        z0Var = (z0) mVar.f9452c;
                                        if (z0Var == a02) {
                                        }
                                        switch (z0Var.ordinal()) {
                                        }
                                    } else {
                                        a2 = ((byte[]) key).length;
                                        A9 = C0627j.A(a2);
                                        B9 = a2 + A9;
                                        int i43222222222222 = B9 + z25;
                                        int z26222222222222 = C0627j.z(i27);
                                        z0Var = (z0) mVar.f9452c;
                                        if (z0Var == a02) {
                                        }
                                        switch (z0Var.ordinal()) {
                                        }
                                    }
                                case 12:
                                    B9 = C0627j.A(((Integer) key).intValue());
                                    int i432222222222222 = B9 + z25;
                                    int z262222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 13:
                                    B9 = key instanceof InterfaceC0641y ? C0627j.x(((InterfaceC0641y) key).a()) : C0627j.x(((Integer) key).intValue());
                                    int i4322222222222222 = B9 + z25;
                                    int z2622222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    B9 = 4;
                                    int i43222222222222222 = B9 + z25;
                                    int z26222222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    B9 = 8;
                                    int i432222222222222222 = B9 + z25;
                                    int z262222222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    B9 = C0627j.A((intValue2 >> 31) ^ (intValue2 << 1));
                                    int i4322222222222222222 = B9 + z25;
                                    int z2622222222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    long longValue2 = ((Long) key).longValue();
                                    B9 = C0627j.B((longValue2 << i39) ^ (longValue2 >> c11));
                                    int i43222222222222222222 = B9 + z25;
                                    int z26222222222222222222 = C0627j.z(i27);
                                    z0Var = (z0) mVar.f9452c;
                                    if (z0Var == a02) {
                                    }
                                    switch (z0Var.ordinal()) {
                                    }
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i12 = i20;
                    i13 = i22;
                    i10 = i18;
                    i23 += i16;
                    i20 = i12;
                    i22 = i13;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 51:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z18 = C0627j.z(i24);
                        z22 = z18 + 8;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 52:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z19 = C0627j.z(i24);
                        z22 = z19 + 4;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 53:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        long x10 = x(abstractC0639w2, j9);
                        z20 = C0627j.z(i24);
                        B11 = C0627j.B(x10);
                        z22 = B11 + z20;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 54:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        long x11 = x(abstractC0639w2, j9);
                        z20 = C0627j.z(i24);
                        B11 = C0627j.B(x11);
                        z22 = B11 + z20;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 55:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        int w10 = w(abstractC0639w2, j9);
                        z21 = C0627j.z(i24);
                        x9 = C0627j.x(w10);
                        z22 = x9 + z21;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 56:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z18 = C0627j.z(i24);
                        z22 = z18 + 8;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 57:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z19 = C0627j.z(i24);
                        z22 = z19 + 4;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 58:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z22 = C0627j.z(i24) + i18;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 59:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        Object object4 = unsafe.getObject(abstractC0639w2, j9);
                        i23 = (object4 instanceof AbstractC0626i ? C0627j.v(i24, (AbstractC0626i) object4) : C0627j.y((String) object4) + C0627j.z(i24)) + i23;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        Object object5 = unsafe.getObject(abstractC0639w2, j9);
                        InterfaceC0622e0 l10 = w9.l(i21);
                        Class cls21 = f0.f11348a;
                        int z27 = C0627j.z(i24);
                        int a10 = ((AbstractC0613a) object5).a(l10);
                        A11 = C0627j.A(a10) + a10 + z27;
                        i23 += A11;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 61:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z22 = C0627j.v(i24, (AbstractC0626i) unsafe.getObject(abstractC0639w2, j9));
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 62:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        int w11 = w(abstractC0639w2, j9);
                        z21 = C0627j.z(i24);
                        x9 = C0627j.A(w11);
                        z22 = x9 + z21;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 63:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        int w12 = w(abstractC0639w2, j9);
                        z21 = C0627j.z(i24);
                        x9 = C0627j.x(w12);
                        z22 = x9 + z21;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 64:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z19 = C0627j.z(i24);
                        z22 = z19 + 4;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 65:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        z18 = C0627j.z(i24);
                        z22 = z18 + 8;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 66:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        int w13 = w(abstractC0639w2, j9);
                        z21 = C0627j.z(i24);
                        x9 = C0627j.A((w13 >> 31) ^ (w13 << 1));
                        z22 = x9 + z21;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 67:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        long x12 = x(abstractC0639w2, j9);
                        A11 = C0627j.B((x12 >> 63) ^ (x12 << i18)) + C0627j.z(i24);
                        i23 += A11;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                case 68:
                    if (w9.p(abstractC0639w2, i24, i21)) {
                        AbstractC0613a abstractC0613a = (AbstractC0613a) unsafe.getObject(abstractC0639w2, j9);
                        InterfaceC0622e0 l11 = w9.l(i21);
                        z20 = C0627j.z(i24) * 2;
                        B11 = abstractC0613a.a(l11);
                        z22 = B11 + z20;
                        i23 += z22;
                    }
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
                default:
                    i10 = i18;
                    i21 += 3;
                    i17 = i27;
                    i18 = i10;
                    i19 = 1048575;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void e(Object obj, O o8) {
        o8.getClass();
        J(obj, o8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.protobuf.f0.k(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.protobuf.f0.k(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.protobuf.f0.k(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.protobuf.f0.k(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r12, r7) == r5.c(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.f(r12, r7)) == java.lang.Float.floatToIntBits(r5.f(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.e(r12, r7)) == java.lang.Double.doubleToLongBits(r5.e(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.protobuf.f0.k(r9.i(r12, r7), r9.i(r13, r7)) != false) goto L105;
     */
    @Override // com.google.protobuf.InterfaceC0622e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(AbstractC0639w abstractC0639w, AbstractC0639w abstractC0639w2) {
        int[] iArr = this.f11319a;
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            boolean z8 = true;
            if (i9 < length) {
                int I8 = I(i9);
                long j9 = I8 & 1048575;
                switch (H(I8)) {
                    case 0:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 1:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var2 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 2:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var3 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 3:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var4 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 4:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var5 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 5:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var6 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 6:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var7 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 7:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var8 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 8:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var9 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var10 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 10:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var11 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var12 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 12:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var13 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 13:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var14 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 14:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var15 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 15:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var16 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 16:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var17 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (i(abstractC0639w, abstractC0639w2, i9)) {
                            u0 u0Var18 = v0.f11403c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 18:
                    case 19:
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                        u0 u0Var19 = v0.f11403c;
                        z8 = f0.k(u0Var19.i(abstractC0639w, j9), u0Var19.i(abstractC0639w2, j9));
                        break;
                    case 50:
                        u0 u0Var20 = v0.f11403c;
                        z8 = f0.k(u0Var20.i(abstractC0639w, j9), u0Var20.i(abstractC0639w2, j9));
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
                    case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j10 = iArr[i9 + 2] & 1048575;
                        u0 u0Var21 = v0.f11403c;
                        if (u0Var21.g(abstractC0639w, j10) == u0Var21.g(abstractC0639w2, j10)) {
                            break;
                        }
                        z8 = false;
                        break;
                }
                if (z8) {
                    i9 += 3;
                }
            } else {
                this.f11329k.getClass();
                if (abstractC0639w.unknownFields.equals(abstractC0639w2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void g(Object obj, byte[] bArr, int i9, int i10, C0588d c0588d) {
        z(obj, bArr, i9, i10, 0, c0588d);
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
    @Override // com.google.protobuf.InterfaceC0622e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(AbstractC0639w abstractC0639w) {
        int i9;
        int a2;
        int i10;
        int[] iArr = this.f11319a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int I8 = I(i12);
            int i13 = iArr[i12];
            long j9 = 1048575 & I8;
            int i14 = 1237;
            int i15 = 37;
            switch (H(I8)) {
                case 0:
                    i9 = i11 * 53;
                    a2 = D.a(Double.doubleToLongBits(v0.f11403c.e(abstractC0639w, j9)));
                    i11 = a2 + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    a2 = Float.floatToIntBits(v0.f11403c.f(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    a2 = D.a(v0.f11403c.h(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    a2 = D.a(v0.f11403c.h(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case 4:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 5:
                    i9 = i11 * 53;
                    a2 = D.a(v0.f11403c.h(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case 6:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean c3 = v0.f11403c.c(abstractC0639w, j9);
                    Charset charset = D.f11274a;
                    break;
                case 8:
                    i9 = i11 * 53;
                    a2 = ((String) v0.f11403c.i(abstractC0639w, j9)).hashCode();
                    i11 = a2 + i9;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object i16 = v0.f11403c.i(abstractC0639w, j9);
                    if (i16 != null) {
                        i15 = i16.hashCode();
                    }
                    i11 = (i11 * 53) + i15;
                    break;
                case 10:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                    i11 = a2 + i9;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 12:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 13:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 14:
                    i9 = i11 * 53;
                    a2 = D.a(v0.f11403c.h(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case 15:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.g(abstractC0639w, j9);
                    i11 = a2 + i9;
                    break;
                case 16:
                    i9 = i11 * 53;
                    a2 = D.a(v0.f11403c.h(abstractC0639w, j9));
                    i11 = a2 + i9;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    Object i17 = v0.f11403c.i(abstractC0639w, j9);
                    if (i17 != null) {
                        i15 = i17.hashCode();
                    }
                    i11 = (i11 * 53) + i15;
                    break;
                case 18:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                    i9 = i11 * 53;
                    a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                    i11 = a2 + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                    i11 = a2 + i9;
                    break;
                case 51:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(Double.doubleToLongBits(((Double) v0.f11403c.i(abstractC0639w, j9)).doubleValue()));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = Float.floatToIntBits(((Float) v0.f11403c.i(abstractC0639w, j9)).floatValue());
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(x(abstractC0639w, j9));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(x(abstractC0639w, j9));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(x(abstractC0639w, j9));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (p(abstractC0639w, i13, i12)) {
                        i10 = i11 * 53;
                        boolean booleanValue = ((Boolean) v0.f11403c.i(abstractC0639w, j9)).booleanValue();
                        Charset charset2 = D.f11274a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = ((String) v0.f11403c.i(abstractC0639w, j9)).hashCode();
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(x(abstractC0639w, j9));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = w(abstractC0639w, j9);
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = D.a(x(abstractC0639w, j9));
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (p(abstractC0639w, i13, i12)) {
                        i9 = i11 * 53;
                        a2 = v0.f11403c.i(abstractC0639w, j9).hashCode();
                        i11 = a2 + i9;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.f11329k.getClass();
        return abstractC0639w.unknownFields.hashCode() + (i11 * 53);
    }

    public final boolean i(AbstractC0639w abstractC0639w, AbstractC0639w abstractC0639w2, int i9) {
        return m(i9, abstractC0639w) == m(i9, abstractC0639w2);
    }

    public final void k(int i9) {
        if (this.f11320b[((i9 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final InterfaceC0622e0 l(int i9) {
        int i10 = (i9 / 3) * 2;
        Object[] objArr = this.f11320b;
        InterfaceC0622e0 interfaceC0622e0 = (InterfaceC0622e0) objArr[i10];
        if (interfaceC0622e0 != null) {
            return interfaceC0622e0;
        }
        InterfaceC0622e0 a2 = C0618c0.f11338c.a((Class) objArr[i10 + 1]);
        objArr[i10] = a2;
        return a2;
    }

    public final boolean m(int i9, Object obj) {
        int i10 = this.f11319a[i9 + 2];
        long j9 = i10 & 1048575;
        if (j9 == 1048575) {
            int I8 = I(i9);
            long j10 = I8 & 1048575;
            switch (H(I8)) {
                case 0:
                    if (Double.doubleToRawLongBits(v0.f11403c.e(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(v0.f11403c.f(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (v0.f11403c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (v0.f11403c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (v0.f11403c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return v0.f11403c.c(obj, j10);
                case 8:
                    Object i11 = v0.f11403c.i(obj, j10);
                    if (i11 instanceof String) {
                        return !((String) i11).isEmpty();
                    }
                    if (i11 instanceof AbstractC0626i) {
                        return !AbstractC0626i.f11359b.equals(i11);
                    }
                    throw new IllegalArgumentException();
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (v0.f11403c.i(obj, j10) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC0626i.f11359b.equals(v0.f11403c.i(obj, j10));
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (v0.f11403c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (v0.f11403c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (v0.f11403c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (v0.f11403c.i(obj, j10) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & v0.f11403c.g(obj, j9)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean n(Object obj, int i9, int i10, int i11, int i12) {
        return i10 == 1048575 ? m(i9, obj) : (i11 & i12) != 0;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final AbstractC0639w newInstance() {
        this.f11327i.getClass();
        return this.f11323e.j();
    }

    public final boolean p(Object obj, int i9, int i10) {
        return v0.f11403c.g(obj, (long) (this.f11319a[i10 + 2] & 1048575)) == i9;
    }

    public final void q(int i9, Object obj, Object obj2) {
        if (m(i9, obj2)) {
            long I8 = I(i9) & 1048575;
            Unsafe unsafe = f11318n;
            Object object = unsafe.getObject(obj2, I8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f11319a[i9] + " is present but null: " + obj2);
            }
            InterfaceC0622e0 l = l(i9);
            if (!m(i9, obj)) {
                if (o(object)) {
                    AbstractC0639w newInstance = l.newInstance();
                    l.a(newInstance, object);
                    unsafe.putObject(obj, I8, newInstance);
                } else {
                    unsafe.putObject(obj, I8, object);
                }
                D(i9, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, I8);
            if (!o(object2)) {
                AbstractC0639w newInstance2 = l.newInstance();
                l.a(newInstance2, object2);
                unsafe.putObject(obj, I8, newInstance2);
                object2 = newInstance2;
            }
            l.a(object2, object);
        }
    }

    public final void r(int i9, Object obj, Object obj2) {
        int[] iArr = this.f11319a;
        int i10 = iArr[i9];
        if (p(obj2, i10, i9)) {
            long I8 = I(i9) & 1048575;
            Unsafe unsafe = f11318n;
            Object object = unsafe.getObject(obj2, I8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i9] + " is present but null: " + obj2);
            }
            InterfaceC0622e0 l = l(i9);
            if (!p(obj, i10, i9)) {
                if (o(object)) {
                    AbstractC0639w newInstance = l.newInstance();
                    l.a(newInstance, object);
                    unsafe.putObject(obj, I8, newInstance);
                } else {
                    unsafe.putObject(obj, I8, object);
                }
                v0.n(iArr[i9 + 2] & 1048575, obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, I8);
            if (!o(object2)) {
                AbstractC0639w newInstance2 = l.newInstance();
                l.a(newInstance2, object2);
                unsafe.putObject(obj, I8, newInstance2);
                object2 = newInstance2;
            }
            l.a(object2, object);
        }
    }

    public final Object s(int i9, Object obj) {
        InterfaceC0622e0 l = l(i9);
        long I8 = I(i9) & 1048575;
        if (!m(i9, obj)) {
            return l.newInstance();
        }
        Object object = f11318n.getObject(obj, I8);
        if (o(object)) {
            return object;
        }
        AbstractC0639w newInstance = l.newInstance();
        if (object != null) {
            l.a(newInstance, object);
        }
        return newInstance;
    }

    public final Object t(Object obj, int i9, int i10) {
        InterfaceC0622e0 l = l(i10);
        if (!p(obj, i9, i10)) {
            return l.newInstance();
        }
        Object object = f11318n.getObject(obj, I(i10) & 1048575);
        if (o(object)) {
            return object;
        }
        AbstractC0639w newInstance = l.newInstance();
        if (object != null) {
            l.a(newInstance, object);
        }
        return newInstance;
    }

    public final int y(Object obj, byte[] bArr, int i9, int i10, int i11, long j9, C0588d c0588d) {
        Unsafe unsafe = f11318n;
        Object obj2 = this.f11320b[(i11 / 3) * 2];
        Object object = unsafe.getObject(obj, j9);
        this.l.getClass();
        if (!((Q) object).f11314a) {
            Q c3 = Q.f11313b.c();
            S.a(c3, object);
            unsafe.putObject(obj, j9, c3);
            object = c3;
        }
        b5.m mVar = ((P) obj2).f11312a;
        Q q4 = (Q) object;
        int i12 = j0.i(bArr, i9, c0588d);
        int i13 = c0588d.f10851a;
        if (i13 < 0 || i13 > i10 - i12) {
            throw F.d();
        }
        int i14 = i12 + i13;
        Object obj3 = StringUtils.EMPTY;
        Object obj4 = obj3;
        while (i12 < i14) {
            int i15 = i12 + 1;
            int i16 = bArr[i12];
            if (i16 < 0) {
                i15 = j0.h(i16, bArr, i15, c0588d);
                i16 = c0588d.f10851a;
            }
            int i17 = i16 >>> 3;
            int i18 = i16 & 7;
            if (i17 != 1) {
                if (i17 == 2) {
                    z0 z0Var = (z0) mVar.f9452c;
                    if (i18 == z0Var.f11280b) {
                        i12 = j(bArr, i15, i10, z0Var, StringUtils.EMPTY.getClass(), c0588d);
                        obj4 = c0588d.f10853c;
                    }
                }
                i12 = j0.u(i16, bArr, i15, i10, c0588d);
            } else {
                z0 z0Var2 = (z0) mVar.f9451b;
                if (i18 == z0Var2.f11280b) {
                    i12 = j(bArr, i15, i10, z0Var2, null, c0588d);
                    obj3 = c0588d.f10853c;
                } else {
                    i12 = j0.u(i16, bArr, i15, i10, c0588d);
                }
            }
        }
        if (i12 != i14) {
            throw F.c();
        }
        q4.put(obj3, obj4);
        return i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:210:0x040f, code lost:
    
        r0 = r27;
        r2 = r28;
        r3 = r29;
        r4 = r31;
        r13 = r33;
        r7 = r5;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x041b, code lost:
    
        r1 = r15;
        r9 = r17;
        r6 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0134, code lost:
    
        r4 = r31;
        r5 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int z(Object obj, byte[] bArr, int i9, int i10, int i11, C0588d c0588d) {
        W w9;
        int i12;
        int[] iArr;
        Unsafe unsafe;
        Object obj2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int y8;
        Unsafe unsafe2;
        int i21;
        int i22;
        int i23;
        Unsafe unsafe3;
        Object obj3;
        byte[] bArr2;
        C0588d c0588d2;
        int i24;
        char c3;
        boolean z8;
        int i25;
        int a2;
        Unsafe unsafe4;
        int i26;
        byte[] bArr3;
        C0588d c0588d3;
        int k2;
        byte[] bArr4;
        Unsafe unsafe5;
        Object obj4;
        C0588d c0588d4;
        int i27;
        int i28;
        byte[] bArr5;
        int i29;
        int i30;
        W w10 = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i31 = i10;
        C0588d c0588d5 = c0588d;
        if (!o(obj5)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj5);
        }
        Unsafe unsafe6 = f11318n;
        int i32 = i9;
        int i33 = -1;
        int i34 = 0;
        int i35 = 1048575;
        int i36 = 0;
        int i37 = 0;
        while (true) {
            int i38 = 1048575;
            while (true) {
                int[] iArr2 = w10.f11319a;
                if (i32 < i31) {
                    int i39 = i32 + 1;
                    int i40 = bArr6[i32];
                    if (i40 < 0) {
                        i39 = j0.h(i40, bArr6, i39, c0588d5);
                        i40 = c0588d5.f10851a;
                    }
                    int i41 = i39;
                    i37 = i40;
                    i13 = i37 >>> 3;
                    int i42 = i37 & 7;
                    int i43 = w10.f11322d;
                    int i44 = w10.f11321c;
                    if (i13 > i33) {
                        i15 = (i13 < i44 || i13 > i43) ? -1 : w10.E(i13, i34 / 3);
                        i14 = 0;
                    } else if (i13 < i44 || i13 > i43) {
                        i14 = 0;
                        i15 = -1;
                    } else {
                        i14 = 0;
                        i15 = w10.E(i13, 0);
                    }
                    if (i15 == -1) {
                        i34 = i14;
                        i12 = i35;
                        i16 = i13;
                        iArr = iArr2;
                        w9 = w10;
                        unsafe = unsafe6;
                        obj2 = obj5;
                        i17 = i41;
                    } else {
                        int i45 = iArr2[i15 + 1];
                        int H8 = H(i45);
                        long j9 = i45 & i38;
                        if (H8 <= 17) {
                            int i46 = iArr2[i15 + 2];
                            i21 = 1 << (i46 >>> 20);
                            int i47 = i46 & i38;
                            if (i47 != i35) {
                                int i48 = i38;
                                i22 = i45;
                                if (i35 != i48) {
                                    unsafe6.putInt(obj5, i35, i36);
                                    i48 = 1048575;
                                }
                                i36 = i47 == i48 ? 0 : unsafe6.getInt(obj5, i47);
                                i12 = i47;
                            } else {
                                i22 = i45;
                                i12 = i35;
                            }
                            i23 = i36;
                            switch (H8) {
                                case 0:
                                    C0588d c0588d6 = c0588d5;
                                    i26 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 != 1) {
                                        unsafe4 = unsafe6;
                                        obj3 = obj5;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        unsafe2 = unsafe6;
                                        v0.f11403c.m(obj5, j9, Double.longBitsToDouble(j0.c(bArr, i26)));
                                        i32 = i26 + 8;
                                        c0588d5 = c0588d6;
                                        i34 = i25;
                                        i31 = i10;
                                        bArr6 = bArr;
                                        i33 = i13;
                                        i35 = i12;
                                        i38 = 1048575;
                                        i36 = i23 | i21;
                                        obj5 = obj5;
                                        unsafe6 = unsafe2;
                                    }
                                case 1:
                                    bArr3 = bArr;
                                    c0588d3 = c0588d5;
                                    i26 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 5) {
                                        v0.f11403c.n(obj5, j9, Float.intBitsToFloat(j0.b(bArr3, i26)));
                                        i32 = i26 + 4;
                                        break;
                                    }
                                    unsafe4 = unsafe6;
                                    obj3 = obj5;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case 2:
                                case 3:
                                    C0588d c0588d7 = c0588d5;
                                    i26 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 0) {
                                        k2 = j0.k(bArr, i26, c0588d7);
                                        unsafe6.putLong(obj5, j9, c0588d7.f10852b);
                                        i36 = i23 | i21;
                                        bArr6 = bArr;
                                        c0588d5 = c0588d7;
                                        i34 = i25;
                                        break;
                                    }
                                    unsafe4 = unsafe6;
                                    obj3 = obj5;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case 4:
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    bArr3 = bArr;
                                    c0588d3 = c0588d5;
                                    i26 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 0) {
                                        i32 = j0.i(bArr3, i26, c0588d3);
                                        unsafe6.putInt(obj5, j9, c0588d3.f10851a);
                                        break;
                                    }
                                    unsafe4 = unsafe6;
                                    obj3 = obj5;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case 5:
                                case 14:
                                    bArr3 = bArr;
                                    Unsafe unsafe7 = unsafe6;
                                    Object obj6 = obj5;
                                    C0588d c0588d8 = c0588d5;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 1) {
                                        c0588d3 = c0588d8;
                                        unsafe6 = unsafe7;
                                        obj5 = obj6;
                                        unsafe6.putLong(obj5, j9, j0.c(bArr3, i41));
                                        i32 = i41 + 8;
                                        break;
                                    } else {
                                        unsafe6 = unsafe7;
                                        i26 = i41;
                                        obj5 = obj6;
                                        unsafe4 = unsafe6;
                                        obj3 = obj5;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    bArr4 = bArr;
                                    unsafe5 = unsafe6;
                                    obj4 = obj5;
                                    c0588d4 = c0588d5;
                                    i27 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 5) {
                                        unsafe5.putInt(obj4, j9, j0.b(bArr4, i27));
                                        i32 = i27 + 4;
                                        i28 = i23 | i21;
                                        i31 = i10;
                                        bArr6 = bArr4;
                                        i33 = i13;
                                        i38 = 1048575;
                                        i36 = i28;
                                        obj5 = obj4;
                                        i34 = i25;
                                        c0588d5 = c0588d4;
                                        unsafe6 = unsafe5;
                                        i35 = i12;
                                    }
                                    obj3 = obj4;
                                    unsafe4 = unsafe5;
                                    i26 = i27;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case 7:
                                    bArr4 = bArr;
                                    unsafe5 = unsafe6;
                                    obj4 = obj5;
                                    c0588d4 = c0588d5;
                                    i27 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 0) {
                                        int k8 = j0.k(bArr4, i27, c0588d4);
                                        v0.f11403c.k(obj4, j9, c0588d4.f10852b != 0);
                                        i28 = i23 | i21;
                                        i32 = k8;
                                        i31 = i10;
                                        bArr6 = bArr4;
                                        i33 = i13;
                                        i38 = 1048575;
                                        i36 = i28;
                                        obj5 = obj4;
                                        i34 = i25;
                                        c0588d5 = c0588d4;
                                        unsafe6 = unsafe5;
                                        i35 = i12;
                                    }
                                    obj3 = obj4;
                                    unsafe4 = unsafe5;
                                    i26 = i27;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case 8:
                                    bArr5 = bArr;
                                    unsafe5 = unsafe6;
                                    obj4 = obj5;
                                    c0588d4 = c0588d5;
                                    i27 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 2) {
                                        if ((i22 & 536870912) != 0) {
                                            i29 = j0.i(bArr5, i27, c0588d4);
                                            i30 = c0588d4.f10851a;
                                            if (i30 < 0) {
                                                throw F.b();
                                            }
                                            if (i30 == 0) {
                                                c0588d4.f10853c = StringUtils.EMPTY;
                                                unsafe5.putObject(obj4, j9, c0588d4.f10853c);
                                                byte[] bArr7 = bArr5;
                                                i36 = i23 | i21;
                                                bArr6 = bArr7;
                                                i31 = i10;
                                                i32 = i29;
                                                obj5 = obj4;
                                                i33 = i13;
                                                i34 = i25;
                                                i38 = 1048575;
                                                c0588d5 = c0588d4;
                                                unsafe6 = unsafe5;
                                            } else {
                                                c0588d4.f10853c = y0.f11412a.g(bArr5, i29, i30);
                                                i29 += i30;
                                                unsafe5.putObject(obj4, j9, c0588d4.f10853c);
                                                byte[] bArr72 = bArr5;
                                                i36 = i23 | i21;
                                                bArr6 = bArr72;
                                                i31 = i10;
                                                i32 = i29;
                                                obj5 = obj4;
                                                i33 = i13;
                                                i34 = i25;
                                                i38 = 1048575;
                                                c0588d5 = c0588d4;
                                                unsafe6 = unsafe5;
                                            }
                                        } else {
                                            i29 = j0.i(bArr5, i27, c0588d4);
                                            i30 = c0588d4.f10851a;
                                            if (i30 < 0) {
                                                throw F.b();
                                            }
                                            if (i30 == 0) {
                                                c0588d4.f10853c = StringUtils.EMPTY;
                                                unsafe5.putObject(obj4, j9, c0588d4.f10853c);
                                                byte[] bArr722 = bArr5;
                                                i36 = i23 | i21;
                                                bArr6 = bArr722;
                                                i31 = i10;
                                                i32 = i29;
                                                obj5 = obj4;
                                                i33 = i13;
                                                i34 = i25;
                                                i38 = 1048575;
                                                c0588d5 = c0588d4;
                                                unsafe6 = unsafe5;
                                            } else {
                                                c0588d4.f10853c = new String(bArr5, i29, i30, D.f11274a);
                                                i29 += i30;
                                                unsafe5.putObject(obj4, j9, c0588d4.f10853c);
                                                byte[] bArr7222 = bArr5;
                                                i36 = i23 | i21;
                                                bArr6 = bArr7222;
                                                i31 = i10;
                                                i32 = i29;
                                                obj5 = obj4;
                                                i33 = i13;
                                                i34 = i25;
                                                i38 = 1048575;
                                                c0588d5 = c0588d4;
                                                unsafe6 = unsafe5;
                                            }
                                        }
                                        i35 = i12;
                                    }
                                    obj3 = obj4;
                                    unsafe4 = unsafe5;
                                    i26 = i27;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    Object obj7 = obj5;
                                    Unsafe unsafe8 = unsafe6;
                                    C0588d c0588d9 = c0588d5;
                                    i24 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 != 2) {
                                        obj3 = obj7;
                                        unsafe4 = unsafe8;
                                        i26 = i24;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        Object s5 = w10.s(i25, obj7);
                                        obj4 = obj7;
                                        unsafe5 = unsafe8;
                                        i29 = j0.s(s5, w10.l(i25), bArr, i24, i10, c0588d9);
                                        bArr5 = bArr;
                                        c0588d4 = c0588d9;
                                        w10.F(i25, obj4, s5);
                                        byte[] bArr72222 = bArr5;
                                        i36 = i23 | i21;
                                        bArr6 = bArr72222;
                                        i31 = i10;
                                        i32 = i29;
                                        obj5 = obj4;
                                        i33 = i13;
                                        i34 = i25;
                                        i38 = 1048575;
                                        c0588d5 = c0588d4;
                                        unsafe6 = unsafe5;
                                        i35 = i12;
                                    }
                                case 10:
                                    Object obj8 = obj5;
                                    unsafe3 = unsafe6;
                                    obj3 = obj8;
                                    bArr2 = bArr;
                                    c0588d2 = c0588d5;
                                    i24 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 != 2) {
                                        unsafe4 = unsafe3;
                                        i26 = i24;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        a2 = j0.a(bArr2, i24, c0588d2);
                                        unsafe3.putObject(obj3, j9, c0588d2.f10853c);
                                        Unsafe unsafe9 = unsafe3;
                                        obj5 = obj3;
                                        unsafe6 = unsafe9;
                                        i32 = a2;
                                        bArr6 = bArr2;
                                        i33 = i13;
                                        i34 = i25;
                                        i35 = i12;
                                        i38 = 1048575;
                                        c0588d5 = c0588d2;
                                        i36 = i23 | i21;
                                        i31 = i10;
                                    }
                                case 12:
                                    Object obj9 = obj5;
                                    unsafe3 = unsafe6;
                                    obj3 = obj9;
                                    bArr2 = bArr;
                                    c0588d2 = c0588d5;
                                    i24 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 != 0) {
                                        unsafe4 = unsafe3;
                                        i26 = i24;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        a2 = j0.i(bArr2, i24, c0588d2);
                                        int i49 = c0588d2.f10851a;
                                        w10.k(i25);
                                        unsafe3.putInt(obj3, j9, i49);
                                        Unsafe unsafe92 = unsafe3;
                                        obj5 = obj3;
                                        unsafe6 = unsafe92;
                                        i32 = a2;
                                        bArr6 = bArr2;
                                        i33 = i13;
                                        i34 = i25;
                                        i35 = i12;
                                        i38 = 1048575;
                                        c0588d5 = c0588d2;
                                        i36 = i23 | i21;
                                        i31 = i10;
                                    }
                                case 15:
                                    Object obj10 = obj5;
                                    unsafe3 = unsafe6;
                                    obj3 = obj10;
                                    bArr2 = bArr;
                                    c0588d2 = c0588d5;
                                    i24 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 != 0) {
                                        unsafe4 = unsafe3;
                                        i26 = i24;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        a2 = j0.i(bArr2, i24, c0588d2);
                                        unsafe3.putInt(obj3, j9, j0.l(c0588d2.f10851a));
                                        Unsafe unsafe922 = unsafe3;
                                        obj5 = obj3;
                                        unsafe6 = unsafe922;
                                        i32 = a2;
                                        bArr6 = bArr2;
                                        i33 = i13;
                                        i34 = i25;
                                        i35 = i12;
                                        i38 = 1048575;
                                        c0588d5 = c0588d2;
                                        i36 = i23 | i21;
                                        i31 = i10;
                                    }
                                case 16:
                                    bArr2 = bArr;
                                    c0588d2 = c0588d5;
                                    i24 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    if (i42 == 0) {
                                        k2 = j0.k(bArr2, i24, c0588d2);
                                        unsafe6.putLong(obj5, j9, j0.m(c0588d2.f10852b));
                                        obj5 = obj5;
                                        unsafe6 = unsafe6;
                                        i36 = i23 | i21;
                                        bArr6 = bArr2;
                                        i34 = i25;
                                        c0588d5 = c0588d2;
                                        break;
                                    } else {
                                        Object obj11 = obj5;
                                        unsafe3 = unsafe6;
                                        obj3 = obj11;
                                        unsafe4 = unsafe3;
                                        i26 = i24;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    }
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    if (i42 != 3) {
                                        c3 = 65535;
                                        z8 = false;
                                        i25 = i15;
                                        unsafe4 = unsafe6;
                                        obj3 = obj5;
                                        i26 = i41;
                                        w9 = w10;
                                        i17 = i26;
                                        i16 = i13;
                                        i34 = i25;
                                        i36 = i23;
                                        obj2 = obj3;
                                        iArr = iArr2;
                                        unsafe = unsafe4;
                                        break;
                                    } else {
                                        Object s9 = w10.s(i15, obj5);
                                        int i50 = i15;
                                        C0588d c0588d10 = c0588d5;
                                        int r9 = j0.r(s9, w10.l(i50), bArr, i41, i10, (i13 << 3) | 4, c0588d10);
                                        w10.F(i50, obj5, s9);
                                        i36 = i23 | i21;
                                        bArr6 = bArr;
                                        i34 = i50;
                                        c0588d5 = c0588d10;
                                        i32 = r9;
                                        i33 = i13;
                                        i35 = i12;
                                        i38 = 1048575;
                                        i31 = i10;
                                    }
                                default:
                                    unsafe4 = unsafe6;
                                    obj3 = obj5;
                                    i26 = i41;
                                    c3 = 65535;
                                    z8 = false;
                                    i25 = i15;
                                    w9 = w10;
                                    i17 = i26;
                                    i16 = i13;
                                    i34 = i25;
                                    i36 = i23;
                                    obj2 = obj3;
                                    iArr = iArr2;
                                    unsafe = unsafe4;
                                    break;
                            }
                        } else {
                            Object obj12 = obj5;
                            Unsafe unsafe10 = unsafe6;
                            C0588d c0588d11 = c0588d5;
                            int i51 = i15;
                            i16 = i13;
                            if (H8 == 27) {
                                if (i42 == 2) {
                                    C c9 = (C) unsafe10.getObject(obj12, j9);
                                    if (!((AbstractC0615b) c9).f11335a) {
                                        int size = c9.size();
                                        c9 = c9.a(size == 0 ? 10 : size * 2);
                                        unsafe10.putObject(obj12, j9, c9);
                                    }
                                    C c10 = c9;
                                    bArr6 = bArr;
                                    unsafe2 = unsafe10;
                                    int e9 = j0.e(w10.l(i51), i37, bArr6, i41, i10, c10, c0588d11);
                                    obj5 = obj;
                                    i31 = i10;
                                    i37 = i37;
                                    i34 = i51;
                                    i33 = i16;
                                    i38 = 1048575;
                                    c0588d5 = c0588d;
                                    i32 = e9;
                                    unsafe6 = unsafe2;
                                } else {
                                    i20 = i41;
                                    i37 = i37;
                                    i12 = i35;
                                    i19 = i51;
                                    i18 = i36;
                                    iArr = iArr2;
                                    unsafe = unsafe10;
                                }
                            } else if (H8 <= 49) {
                                i12 = i35;
                                i18 = i36;
                                iArr = iArr2;
                                unsafe = unsafe10;
                                y8 = w10.B(obj, bArr, i41, i10, i37, i42, i51, i45, H8, j9, c0588d);
                                i37 = i37;
                                i19 = i51;
                                if (y8 != i41) {
                                }
                                obj2 = obj;
                                i34 = i19;
                                i17 = y8;
                                i36 = i18;
                                w9 = this;
                            } else {
                                i12 = i35;
                                i37 = i37;
                                i18 = i36;
                                i19 = i51;
                                iArr = iArr2;
                                unsafe = unsafe10;
                                i20 = i41;
                                if (H8 != 50) {
                                    int A8 = A(obj, bArr, i20, i10, i37, i16, i42, i45, H8, j9, i19, c0588d);
                                    i37 = i37;
                                    obj2 = obj;
                                    w9 = this;
                                    if (A8 != i20) {
                                        i34 = i19;
                                        i32 = A8;
                                        bArr6 = bArr;
                                        i31 = i10;
                                        c0588d5 = c0588d;
                                        w10 = w9;
                                        obj5 = obj2;
                                    } else {
                                        i17 = A8;
                                        i36 = i18;
                                        i34 = i19;
                                    }
                                } else if (i42 == 2) {
                                    y8 = y(obj, bArr, i20, i10, i19, j9, c0588d);
                                    if (y8 != i20) {
                                    }
                                    obj2 = obj;
                                    i34 = i19;
                                    i17 = y8;
                                    i36 = i18;
                                    w9 = this;
                                }
                            }
                            w9 = this;
                            obj2 = obj;
                            i17 = i20;
                            i34 = i19;
                            i36 = i18;
                        }
                    }
                    if (i37 != i11 || i11 == 0) {
                        AbstractC0639w abstractC0639w = (AbstractC0639w) obj2;
                        m0 m0Var = abstractC0639w.unknownFields;
                        if (m0Var == m0.f11374f) {
                            m0Var = m0.c();
                            abstractC0639w.unknownFields = m0Var;
                        }
                        int i52 = i37;
                        int f9 = j0.f(i52, bArr, i17, i10, m0Var, c0588d);
                        i31 = i10;
                        bArr6 = bArr;
                        c0588d5 = c0588d;
                        i37 = i52;
                        w10 = w9;
                        unsafe6 = unsafe;
                        i33 = i16;
                        i38 = 1048575;
                        i32 = f9;
                        obj5 = obj2;
                        i35 = i12;
                    } else {
                        i31 = i10;
                        i32 = i17;
                    }
                } else {
                    w9 = w10;
                    i12 = i35;
                    iArr = iArr2;
                    unsafe = unsafe6;
                    obj2 = obj5;
                }
            }
            byte[] bArr8 = bArr3;
            i36 = i23 | i21;
            bArr6 = bArr8;
            int i53 = i25;
            c0588d5 = c0588d3;
            i34 = i53;
            i31 = i10;
            i33 = i13;
            i35 = i12;
        }
        int i54 = i12;
        if (i54 != 1048575) {
            unsafe.putInt(obj2, i54, i36);
        }
        for (int i55 = w9.f11325g; i55 < w9.f11326h; i55++) {
            int i56 = w9.f11324f[i55];
            int i57 = iArr[i56];
            if (v0.f11403c.i(obj2, w9.I(i56) & 1048575) != null) {
                w9.k(i56);
            }
        }
        if (i11 == 0) {
            if (i32 != i31) {
                throw F.c();
            }
        } else if (i32 > i31 || i37 != i11) {
            throw F.c();
        }
        return i32;
    }
}
