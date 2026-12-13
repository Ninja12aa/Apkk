package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0376l;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class U implements d0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f10819o = new int[0];

    /* renamed from: p, reason: collision with root package name */
    public static final Unsafe f10820p = p0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f10821a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f10822b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10823c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10824d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0585a f10825e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10826f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f10827g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f10828h;

    /* renamed from: i, reason: collision with root package name */
    public final int f10829i;

    /* renamed from: j, reason: collision with root package name */
    public final int f10830j;

    /* renamed from: k, reason: collision with root package name */
    public final W f10831k;
    public final J l;
    public final h0 m;

    /* renamed from: n, reason: collision with root package name */
    public final O f10832n;

    public U(int[] iArr, Object[] objArr, int i9, int i10, AbstractC0585a abstractC0585a, boolean z8, int[] iArr2, int i11, int i12, W w9, J j9, h0 h0Var, C0601q c0601q, O o8) {
        this.f10821a = iArr;
        this.f10822b = objArr;
        this.f10823c = i9;
        this.f10824d = i10;
        this.f10826f = abstractC0585a instanceof AbstractC0607x;
        this.f10827g = z8;
        this.f10828h = iArr2;
        this.f10829i = i11;
        this.f10830j = i12;
        this.f10831k = w9;
        this.l = j9;
        this.m = h0Var;
        this.f10825e = abstractC0585a;
        this.f10832n = o8;
    }

    public static U B(c0 c0Var, W w9, J j9, h0 h0Var, C0601q c0601q, O o8) {
        if (c0Var instanceof c0) {
            return C(c0Var, w9, j9, h0Var, c0601q, o8);
        }
        c0Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static U C(c0 c0Var, W w9, J j9, h0 h0Var, C0601q c0601q, O o8) {
        int i9;
        int charAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        int i17;
        char charAt2;
        int i18;
        char charAt3;
        int i19;
        char charAt4;
        int i20;
        char charAt5;
        int i21;
        char charAt6;
        int i22;
        char charAt7;
        int i23;
        char charAt8;
        int i24;
        char charAt9;
        Object[] objArr;
        int i25;
        int i26;
        int[] iArr2;
        int objectFieldOffset;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        Field P;
        char charAt10;
        int i33;
        int i34;
        Object obj;
        Field P5;
        Object obj2;
        Field P8;
        int i35;
        char charAt11;
        int i36;
        int i37;
        char charAt12;
        int i38;
        int i39;
        char charAt13;
        Object[] objArr2;
        int i40;
        char charAt14;
        boolean z8 = ((c0Var.f10850d & 1) == 1 ? (char) 1 : (char) 2) == 2;
        String str = c0Var.f10848b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i9 = i41 + 1;
                if (str.charAt(i41) < 55296) {
                    break;
                }
                i41 = i9;
            }
        } else {
            i9 = 1;
        }
        int i42 = i9 + 1;
        int charAt15 = str.charAt(i9);
        if (charAt15 >= 55296) {
            int i43 = charAt15 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                charAt14 = str.charAt(i42);
                if (charAt14 < 55296) {
                    break;
                }
                i43 |= (charAt14 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            charAt15 = i43 | (charAt14 << i44);
            i42 = i40;
        }
        if (charAt15 == 0) {
            i16 = 0;
            i14 = 0;
            i15 = 0;
            charAt = 0;
            i11 = 0;
            iArr = f10819o;
            i12 = 0;
            i13 = 0;
        } else {
            int i45 = i42 + 1;
            int charAt16 = str.charAt(i42);
            if (charAt16 >= 55296) {
                int i46 = charAt16 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    charAt9 = str.charAt(i45);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i46 |= (charAt9 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                charAt16 = i46 | (charAt9 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int charAt17 = str.charAt(i45);
            if (charAt17 >= 55296) {
                int i49 = charAt17 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    charAt8 = str.charAt(i48);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i49 |= (charAt8 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                charAt17 = i49 | (charAt8 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int charAt18 = str.charAt(i48);
            if (charAt18 >= 55296) {
                int i52 = charAt18 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    charAt7 = str.charAt(i51);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i52 |= (charAt7 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                charAt18 = i52 | (charAt7 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int charAt19 = str.charAt(i51);
            if (charAt19 >= 55296) {
                int i55 = charAt19 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    charAt6 = str.charAt(i54);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i55 |= (charAt6 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                charAt19 = i55 | (charAt6 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            int charAt20 = str.charAt(i54);
            if (charAt20 >= 55296) {
                int i58 = charAt20 & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    charAt5 = str.charAt(i57);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i58 |= (charAt5 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                charAt20 = i58 | (charAt5 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            charAt = str.charAt(i57);
            if (charAt >= 55296) {
                int i61 = charAt & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    charAt4 = str.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i61 |= (charAt4 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                charAt = i61 | (charAt4 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int charAt21 = str.charAt(i60);
            if (charAt21 >= 55296) {
                int i64 = charAt21 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i18 = i65 + 1;
                    charAt3 = str.charAt(i65);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i64 |= (charAt3 & 8191) << i66;
                    i66 += 13;
                    i65 = i18;
                }
                charAt21 = i64 | (charAt3 << i66);
                i10 = i18;
            } else {
                i10 = i63;
            }
            int i67 = i10 + 1;
            int charAt22 = str.charAt(i10);
            if (charAt22 >= 55296) {
                int i68 = charAt22 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i17 = i69 + 1;
                    charAt2 = str.charAt(i69);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i68 |= (charAt2 & 8191) << i70;
                    i70 += 13;
                    i69 = i17;
                }
                charAt22 = i68 | (charAt2 << i70);
                i67 = i17;
            }
            int[] iArr3 = new int[charAt22 + charAt + charAt21];
            i11 = (charAt16 * 2) + charAt17;
            i12 = charAt18;
            i13 = charAt19;
            iArr = iArr3;
            i14 = charAt20;
            i15 = charAt22;
            i16 = charAt16;
            i42 = i67;
        }
        Unsafe unsafe = f10820p;
        Class<?> cls = c0Var.f10847a.getClass();
        int[] iArr4 = new int[i14 * 3];
        Object[] objArr3 = new Object[i14 * 2];
        int i71 = charAt + i15;
        int i72 = i15;
        int i73 = i71;
        int i74 = 0;
        int i75 = 0;
        while (i42 < length) {
            int i76 = i42 + 1;
            int charAt23 = str.charAt(i42);
            int i77 = i16;
            if (charAt23 >= 55296) {
                int i78 = charAt23 & 8191;
                int i79 = i76;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    charAt13 = str.charAt(i79);
                    objArr2 = objArr3;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i78 |= (charAt13 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                    objArr3 = objArr2;
                }
                charAt23 = i78 | (charAt13 << i80);
                i25 = i39;
                objArr = objArr2;
            } else {
                objArr = objArr3;
                i25 = i76;
            }
            int i81 = i25 + 1;
            int charAt24 = str.charAt(i25);
            if (charAt24 >= 55296) {
                int i82 = charAt24 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i37 = i83 + 1;
                    charAt12 = str.charAt(i83);
                    i38 = i82;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i82 = i38 | ((charAt12 & 8191) << i84);
                    i84 += 13;
                    i83 = i37;
                }
                charAt24 = i38 | (charAt12 << i84);
                i26 = i37;
            } else {
                i26 = i81;
            }
            int i85 = length;
            int i86 = charAt24 & 255;
            int i87 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            Object[] objArr4 = c0Var.f10849c;
            if (i86 >= 51) {
                int i88 = i26 + 1;
                int charAt25 = str.charAt(i26);
                if (charAt25 >= 55296) {
                    int i89 = charAt25 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i35 = i90 + 1;
                        charAt11 = str.charAt(i90);
                        i36 = i89;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i89 = i36 | ((charAt11 & 8191) << i91);
                        i91 += 13;
                        i90 = i35;
                    }
                    charAt25 = i36 | (charAt11 << i91);
                    i33 = i35;
                } else {
                    i33 = i88;
                }
                int i92 = charAt25;
                int i93 = i86 - 51;
                int i94 = i33;
                if (i93 == 9 || i93 == 17) {
                    i34 = i11 + 1;
                    objArr[((i75 / 3) * 2) + 1] = objArr4[i11];
                } else {
                    if (i93 == 12 && !z8) {
                        i34 = i11 + 1;
                        objArr[((i75 / 3) * 2) + 1] = objArr4[i11];
                    }
                    int i95 = i92 * 2;
                    obj = objArr4[i95];
                    if (obj instanceof Field) {
                        P5 = P(cls, (String) obj);
                        objArr4[i95] = P5;
                    } else {
                        P5 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(P5);
                    int i96 = i95 + 1;
                    obj2 = objArr4[i96];
                    if (obj2 instanceof Field) {
                        P8 = P(cls, (String) obj2);
                        objArr4[i96] = P8;
                    } else {
                        P8 = (Field) obj2;
                    }
                    i30 = (int) unsafe.objectFieldOffset(P8);
                    i32 = objectFieldOffset2;
                    i28 = i94;
                    i31 = 0;
                }
                i11 = i34;
                int i952 = i92 * 2;
                obj = objArr4[i952];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(P5);
                int i962 = i952 + 1;
                obj2 = objArr4[i962];
                if (obj2 instanceof Field) {
                }
                i30 = (int) unsafe.objectFieldOffset(P8);
                i32 = objectFieldOffset22;
                i28 = i94;
                i31 = 0;
            } else {
                iArr2 = iArr4;
                int i97 = i11 + 1;
                Field P9 = P(cls, (String) objArr4[i11]);
                if (i86 == 9 || i86 == 17) {
                    objArr[((i75 / 3) * 2) + 1] = P9.getType();
                } else {
                    if (i86 == 27 || i86 == 49) {
                        i11 += 2;
                        objArr[((i75 / 3) * 2) + 1] = objArr4[i97];
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        if (!z8) {
                            i11 += 2;
                            objArr[((i75 / 3) * 2) + 1] = objArr4[i97];
                        }
                    } else if (i86 == 50) {
                        int i98 = i72 + 1;
                        iArr[i72] = i75;
                        int i99 = (i75 / 3) * 2;
                        int i100 = i11 + 2;
                        objArr[i99] = objArr4[i97];
                        if ((charAt24 & 2048) != 0) {
                            objArr[i99 + 1] = objArr4[i100];
                            i11 += 3;
                        } else {
                            i11 = i100;
                        }
                        i72 = i98;
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(P9);
                    if ((charAt24 & 4096) == 4096 || i86 > 17) {
                        i27 = 1048575;
                        i28 = i26;
                        i29 = 0;
                    } else {
                        int i101 = i26 + 1;
                        int charAt26 = str.charAt(i26);
                        if (charAt26 >= 55296) {
                            int i102 = charAt26 & 8191;
                            int i103 = 13;
                            while (true) {
                                i28 = i101 + 1;
                                charAt10 = str.charAt(i101);
                                if (charAt10 < 55296) {
                                    break;
                                }
                                i102 |= (charAt10 & 8191) << i103;
                                i103 += 13;
                                i101 = i28;
                            }
                            charAt26 = i102 | (charAt10 << i103);
                        } else {
                            i28 = i101;
                        }
                        int i104 = (charAt26 / 32) + (i77 * 2);
                        Object obj3 = objArr4[i104];
                        if (obj3 instanceof Field) {
                            P = (Field) obj3;
                        } else {
                            P = P(cls, (String) obj3);
                            objArr4[i104] = P;
                        }
                        i27 = (int) unsafe.objectFieldOffset(P);
                        i29 = charAt26 % 32;
                    }
                    if (i86 >= 18 && i86 <= 49) {
                        iArr[i73] = objectFieldOffset;
                        i73++;
                    }
                    i30 = i27;
                    i31 = i29;
                    i32 = objectFieldOffset;
                }
                i11 = i97;
                objectFieldOffset = (int) unsafe.objectFieldOffset(P9);
                if ((charAt24 & 4096) == 4096) {
                }
                i27 = 1048575;
                i28 = i26;
                i29 = 0;
                if (i86 >= 18) {
                    iArr[i73] = objectFieldOffset;
                    i73++;
                }
                i30 = i27;
                i31 = i29;
                i32 = objectFieldOffset;
            }
            int i105 = i75 + 1;
            iArr2[i75] = i87;
            int i106 = i75 + 2;
            String str2 = str;
            iArr2[i105] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | (i86 << 20) | i32;
            i75 += 3;
            iArr2[i106] = (i31 << 20) | i30;
            length = i85;
            i16 = i77;
            objArr3 = objArr;
            str = str2;
            i42 = i28;
            iArr4 = iArr2;
        }
        return new U(iArr4, objArr3, i12, i13, c0Var.f10847a, z8, iArr, i15, i71, w9, j9, h0Var, c0601q, o8);
    }

    public static long D(int i9) {
        return i9 & 1048575;
    }

    public static int E(Object obj, long j9) {
        return ((Integer) p0.f10902c.i(obj, j9)).intValue();
    }

    public static long F(Object obj, long j9) {
        return ((Long) p0.f10902c.i(obj, j9)).longValue();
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
            StringBuilder l = h.e.l("Field ", str, " for ");
            l.append(cls.getName());
            l.append(" not found. Known fields are ");
            l.append(Arrays.toString(declaredFields));
            throw new RuntimeException(l.toString());
        }
    }

    public static int V(int i9) {
        return (i9 & 267386880) >>> 20;
    }

    public static void Y(int i9, Object obj, M m) {
        if (!(obj instanceof String)) {
            m.a(i9, (AbstractC0593i) obj);
            return;
        }
        String str = (String) obj;
        C0596l c0596l = (C0596l) m.f10813a;
        c0596l.h0(i9, 2);
        int i10 = c0596l.f10894f;
        try {
            int Y3 = C0596l.Y(str.length() * 3);
            int Y8 = C0596l.Y(str.length());
            byte[] bArr = c0596l.f10892d;
            int i11 = c0596l.f10893e;
            if (Y8 != Y3) {
                c0596l.i0(s0.b(str));
                int i12 = c0596l.f10894f;
                c0596l.f10894f = s0.f10915a.n(str, bArr, i12, i11 - i12);
                return;
            }
            int i13 = i10 + Y8;
            c0596l.f10894f = i13;
            int n2 = s0.f10915a.n(str, bArr, i13, i11 - i13);
            c0596l.f10894f = i10;
            c0596l.i0((n2 - i10) - Y8);
            c0596l.f10894f = n2;
        } catch (r0 e9) {
            c0596l.f10894f = i10;
            C0596l.f10889g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e9);
            byte[] bytes = str.getBytes(B.f10792a);
            try {
                c0596l.i0(bytes.length);
                c0596l.b0(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e10) {
                throw new C0597m(e10);
            }
        } catch (IndexOutOfBoundsException e11) {
            throw new C0597m(e11);
        }
    }

    public static void k(Object obj) {
        if (s(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0607x) {
            return ((AbstractC0607x) obj).n();
        }
        return true;
    }

    public static List u(AbstractC0607x abstractC0607x, long j9) {
        return (List) p0.f10902c.i(abstractC0607x, j9);
    }

    public final Object A(Object obj, int i9, int i10) {
        d0 o8 = o(i10);
        if (!t(obj, i9, i10)) {
            return o8.newInstance();
        }
        Object object = f10820p.getObject(obj, W(i10) & 1048575);
        if (s(object)) {
            return object;
        }
        Object newInstance = o8.newInstance();
        if (object != null) {
            o8.a(newInstance, object);
        }
        return newInstance;
    }

    public final void G(long j9, Object obj, int i9) {
        Unsafe unsafe = f10820p;
        Object n2 = n(i9);
        Object object = unsafe.getObject(obj, j9);
        this.f10832n.getClass();
        if (!((N) object).f10815a) {
            N c3 = N.f10814b.c();
            O.b(c3, object);
            unsafe.putObject(obj, j9, c3);
        }
        U4.e.n(n2);
        throw null;
    }

    public final int H(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j9, int i16, C0588d c0588d) {
        int i17;
        Unsafe unsafe = f10820p;
        long j10 = this.f10821a[i16 + 2] & 1048575;
        switch (i15) {
            case 51:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Double.valueOf(Double.longBitsToDouble(D3.c.q(bArr, i9))));
                int i18 = i9 + 8;
                unsafe.putInt(obj, j10, i12);
                return i18;
            case 52:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Float.valueOf(Float.intBitsToFloat(D3.c.p(bArr, i9))));
                int i19 = i9 + 4;
                unsafe.putInt(obj, j10, i12);
                return i19;
            case 53:
            case 54:
                if (i13 != 0) {
                    return i9;
                }
                int y8 = D3.c.y(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Long.valueOf(c0588d.f10852b));
                unsafe.putInt(obj, j10, i12);
                return y8;
            case 55:
            case 62:
                if (i13 != 0) {
                    return i9;
                }
                int w9 = D3.c.w(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Integer.valueOf(c0588d.f10851a));
                unsafe.putInt(obj, j10, i12);
                return w9;
            case 56:
            case 65:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Long.valueOf(D3.c.q(bArr, i9)));
                int i20 = i9 + 8;
                unsafe.putInt(obj, j10, i12);
                return i20;
            case 57:
            case 64:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j9, Integer.valueOf(D3.c.p(bArr, i9)));
                int i21 = i9 + 4;
                unsafe.putInt(obj, j10, i12);
                return i21;
            case 58:
                if (i13 != 0) {
                    return i9;
                }
                int y9 = D3.c.y(bArr, i9, c0588d);
                unsafe.putObject(obj, j9, Boolean.valueOf(c0588d.f10852b != 0));
                unsafe.putInt(obj, j10, i12);
                return y9;
            case 59:
                if (i13 != 2) {
                    return i9;
                }
                int w10 = D3.c.w(bArr, i9, c0588d);
                int i22 = c0588d.f10851a;
                if (i22 == 0) {
                    unsafe.putObject(obj, j9, StringUtils.EMPTY);
                } else {
                    if ((i14 & 536870912) != 0) {
                        if (!s0.f10915a.x(bArr, w10, w10 + i22)) {
                            throw D.b();
                        }
                    }
                    unsafe.putObject(obj, j9, new String(bArr, w10, i22, B.f10792a));
                    w10 += i22;
                }
                unsafe.putInt(obj, j10, i12);
                return w10;
            case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                i17 = i9;
                if (i13 == 2) {
                    Object A8 = A(obj, i12, i16);
                    int Q8 = D3.c.Q(A8, o(i16), bArr, i17, i10, c0588d);
                    U(obj, i12, i16, A8);
                    return Q8;
                }
                break;
            case 61:
                i17 = i9;
                if (i13 == 2) {
                    int o8 = D3.c.o(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, c0588d.f10853c);
                    unsafe.putInt(obj, j10, i12);
                    return o8;
                }
                break;
            case 63:
                i17 = i9;
                if (i13 == 0) {
                    int w11 = D3.c.w(bArr, i17, c0588d);
                    int i23 = c0588d.f10851a;
                    m(i16);
                    unsafe.putObject(obj, j9, Integer.valueOf(i23));
                    unsafe.putInt(obj, j10, i12);
                    return w11;
                }
                break;
            case 66:
                i17 = i9;
                if (i13 == 0) {
                    int w12 = D3.c.w(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, Integer.valueOf(E4.e.d(c0588d.f10851a)));
                    unsafe.putInt(obj, j10, i12);
                    return w12;
                }
                break;
            case 67:
                i17 = i9;
                if (i13 == 0) {
                    int y10 = D3.c.y(bArr, i17, c0588d);
                    unsafe.putObject(obj, j9, Long.valueOf(E4.e.e(c0588d.f10852b)));
                    unsafe.putInt(obj, j10, i12);
                    return y10;
                }
                break;
            case 68:
                if (i13 == 3) {
                    Object A9 = A(obj, i12, i16);
                    int I8 = ((U) o(i16)).I(A9, bArr, i9, i10, (i11 & (-8)) | 4, c0588d);
                    c0588d.f10853c = A9;
                    U(obj, i12, i16, A9);
                    return I8;
                }
            default:
                return i9;
        }
        return i17;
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
    
        r0 = r6.f10829i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0475, code lost:
    
        if (r0 >= r6.f10830j) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0477, code lost:
    
        r6.l(r6.f10828h[r0], r10, r32);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0483, code lost:
    
        if (r34 != 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0485, code lost:
    
        if (r5 != r4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x048c, code lost:
    
        throw com.google.crypto.tink.shaded.protobuf.D.f();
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
    
        throw com.google.crypto.tink.shaded.protobuf.D.f();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I(Object obj, byte[] bArr, int i9, int i10, int i11, C0588d c0588d) {
        U u6;
        Unsafe unsafe;
        Object obj2;
        Object obj3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        char c3;
        int i18;
        Unsafe unsafe2;
        Object obj4;
        int i19;
        byte[] bArr2;
        int i20;
        byte[] bArr3;
        C0588d c0588d2;
        Unsafe unsafe3;
        Object obj5;
        C0588d c0588d3;
        int i21;
        byte[] bArr4;
        int y8;
        byte[] bArr5;
        Object obj6;
        C0588d c0588d4;
        int o8;
        Object obj7;
        int i22;
        int i23;
        int i24;
        U u9 = this;
        Object obj8 = obj;
        byte[] bArr6 = bArr;
        int i25 = i10;
        C0588d c0588d5 = c0588d;
        k(obj8);
        Unsafe unsafe4 = f10820p;
        int i26 = i9;
        int i27 = -1;
        int i28 = 0;
        int i29 = 1048575;
        int i30 = 0;
        int i31 = 0;
        while (true) {
            int i32 = 1048575;
            while (true) {
                if (i26 < i25) {
                    int i33 = i26 + 1;
                    int i34 = bArr6[i26];
                    if (i34 < 0) {
                        i33 = D3.c.v(i34, bArr6, i33, c0588d5);
                        i34 = c0588d5.f10851a;
                    }
                    int i35 = i33;
                    i31 = i34;
                    i26 = i35;
                    obj3 = null;
                    i12 = i31 >>> 3;
                    int i36 = i31 & 7;
                    int i37 = u9.f10824d;
                    int i38 = u9.f10823c;
                    if (i12 > i27) {
                        i14 = (i12 < i38 || i12 > i37) ? -1 : u9.S(i12, i28 / 3);
                        i13 = 0;
                    } else if (i12 < i38 || i12 > i37) {
                        i13 = 0;
                        i14 = -1;
                    } else {
                        i13 = 0;
                        i14 = u9.S(i12, 0);
                    }
                    if (i14 == -1) {
                        i28 = i13;
                        i15 = i12;
                        u6 = u9;
                        unsafe = unsafe4;
                        obj2 = obj8;
                        i16 = i31;
                    } else {
                        int[] iArr = u9.f10821a;
                        int i39 = iArr[i14 + 1];
                        int i40 = i13;
                        int V4 = V(i39);
                        long j9 = i39 & i32;
                        if (V4 <= 17) {
                            int i41 = iArr[i14 + 2];
                            int i42 = 1 << (i41 >>> 20);
                            int i43 = i41 & i32;
                            if (i43 != i29) {
                                if (i29 != i32) {
                                    unsafe4.putInt(obj8, i29, i30);
                                }
                                i30 = unsafe4.getInt(obj8, i43);
                                i17 = i43;
                            } else {
                                i17 = i29;
                            }
                            int i44 = i30;
                            switch (V4) {
                                case 0:
                                    unsafe2 = unsafe4;
                                    C0588d c0588d6 = c0588d5;
                                    i19 = i26;
                                    c3 = 65535;
                                    i18 = i14;
                                    if (i36 != 1) {
                                        obj4 = obj8;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        p0.f10902c.m(obj8, j9, Double.longBitsToDouble(D3.c.q(bArr, i19)));
                                        i26 = i19 + 8;
                                        c0588d5 = c0588d6;
                                        i28 = i18;
                                        i25 = i10;
                                        bArr6 = bArr;
                                        i27 = i12;
                                        i29 = i17;
                                        i32 = 1048575;
                                        i30 = i44 | i42;
                                        obj8 = obj8;
                                        unsafe4 = unsafe2;
                                    }
                                case 1:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe4;
                                    C0588d c0588d7 = c0588d5;
                                    i19 = i26;
                                    c3 = 65535;
                                    i18 = i14;
                                    if (i36 != 5) {
                                        obj4 = obj8;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        p0.f10902c.n(obj8, j9, Float.intBitsToFloat(D3.c.p(bArr2, i19)));
                                        i26 = i19 + 4;
                                        i20 = i44 | i42;
                                        c0588d5 = c0588d7;
                                        i28 = i18;
                                        i25 = i10;
                                        bArr6 = bArr2;
                                        i27 = i12;
                                        i29 = i17;
                                        i32 = 1048575;
                                        i30 = i20;
                                        unsafe4 = unsafe2;
                                    }
                                case 2:
                                case 3:
                                    bArr2 = bArr;
                                    C0588d c0588d8 = c0588d5;
                                    i19 = i26;
                                    c3 = 65535;
                                    i18 = i14;
                                    if (i36 != 0) {
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        int y9 = D3.c.y(bArr2, i19, c0588d8);
                                        unsafe4.putLong(obj8, j9, c0588d8.f10852b);
                                        unsafe2 = unsafe4;
                                        i20 = i44 | i42;
                                        c0588d5 = c0588d8;
                                        i28 = i18;
                                        i25 = i10;
                                        i26 = y9;
                                        bArr6 = bArr2;
                                        i27 = i12;
                                        i29 = i17;
                                        i32 = 1048575;
                                        i30 = i20;
                                        unsafe4 = unsafe2;
                                    }
                                case 4:
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    bArr3 = bArr;
                                    c0588d2 = c0588d5;
                                    i19 = i26;
                                    c3 = 65535;
                                    i18 = i14;
                                    if (i36 == 0) {
                                        i26 = D3.c.w(bArr3, i19, c0588d2);
                                        unsafe4.putInt(obj8, j9, c0588d2.f10851a);
                                        break;
                                    }
                                    unsafe2 = unsafe4;
                                    obj4 = obj8;
                                    u6 = u9;
                                    i26 = i19;
                                    i16 = i31;
                                    i28 = i18;
                                    i29 = i17;
                                    i30 = i44;
                                    i15 = i12;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 5:
                                case 14:
                                    bArr3 = bArr;
                                    Unsafe unsafe5 = unsafe4;
                                    Object obj9 = obj8;
                                    C0588d c0588d9 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    if (i36 != 1) {
                                        i19 = i26;
                                        unsafe2 = unsafe5;
                                        obj4 = obj9;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        c0588d2 = c0588d9;
                                        unsafe4 = unsafe5;
                                        obj8 = obj9;
                                        unsafe4.putLong(obj8, j9, D3.c.q(bArr3, i26));
                                        i26 += 8;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    c0588d3 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 != 5) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i19 = i21;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        unsafe3.putInt(obj5, j9, D3.c.p(bArr, i21));
                                        i26 = i21 + 4;
                                        i25 = i10;
                                        bArr6 = bArr;
                                        i28 = i18;
                                        i27 = i12;
                                        i32 = 1048575;
                                        c0588d5 = c0588d3;
                                        i30 = i44 | i42;
                                        unsafe4 = unsafe3;
                                        obj8 = obj5;
                                        i29 = i17;
                                    }
                                case 7:
                                    bArr4 = bArr;
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    c0588d3 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 != 0) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i19 = i21;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        y8 = D3.c.y(bArr4, i21, c0588d3);
                                        p0.f10902c.k(obj5, j9, c0588d3.f10852b != 0 ? 1 : i40);
                                        byte[] bArr7 = bArr4;
                                        i30 = i44 | i42;
                                        bArr6 = bArr7;
                                        i25 = i10;
                                        i26 = y8;
                                        obj8 = obj5;
                                        i28 = i18;
                                        i27 = i12;
                                        i32 = 1048575;
                                        c0588d5 = c0588d3;
                                        unsafe4 = unsafe3;
                                        i29 = i17;
                                    }
                                case 8:
                                    bArr4 = bArr;
                                    unsafe3 = unsafe4;
                                    obj5 = obj8;
                                    c0588d3 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 != 2) {
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i19 = i21;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        y8 = (536870912 & i39) == 0 ? D3.c.s(bArr4, i21, c0588d3) : D3.c.t(bArr4, i21, c0588d3);
                                        unsafe3.putObject(obj5, j9, c0588d3.f10853c);
                                        byte[] bArr72 = bArr4;
                                        i30 = i44 | i42;
                                        bArr6 = bArr72;
                                        i25 = i10;
                                        i26 = y8;
                                        obj8 = obj5;
                                        i28 = i18;
                                        i27 = i12;
                                        i32 = 1048575;
                                        c0588d5 = c0588d3;
                                        unsafe4 = unsafe3;
                                        i29 = i17;
                                    }
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    obj5 = obj8;
                                    C0588d c0588d10 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 != 2) {
                                        unsafe3 = unsafe4;
                                        c0588d3 = c0588d10;
                                        obj4 = obj5;
                                        unsafe2 = unsafe3;
                                        i19 = i21;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        Unsafe unsafe6 = unsafe4;
                                        Object z8 = u9.z(i18, obj5);
                                        unsafe3 = unsafe6;
                                        y8 = D3.c.Q(z8, u9.o(i18), bArr, i21, i10, c0588d10);
                                        bArr4 = bArr;
                                        c0588d3 = c0588d10;
                                        u9.T(i18, obj5, z8);
                                        byte[] bArr722 = bArr4;
                                        i30 = i44 | i42;
                                        bArr6 = bArr722;
                                        i25 = i10;
                                        i26 = y8;
                                        obj8 = obj5;
                                        i28 = i18;
                                        i27 = i12;
                                        i32 = 1048575;
                                        c0588d5 = c0588d3;
                                        unsafe4 = unsafe3;
                                        i29 = i17;
                                    }
                                case 10:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    c0588d4 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 == 2) {
                                        o8 = D3.c.o(bArr5, i21, c0588d4);
                                        unsafe4.putObject(obj6, j9, c0588d4.f10853c);
                                        break;
                                    }
                                    Object obj10 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj10;
                                    i19 = i21;
                                    u6 = u9;
                                    i26 = i19;
                                    i16 = i31;
                                    i28 = i18;
                                    i29 = i17;
                                    i30 = i44;
                                    i15 = i12;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 12:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    c0588d4 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 == 0) {
                                        o8 = D3.c.w(bArr5, i21, c0588d4);
                                        int i45 = c0588d4.f10851a;
                                        u9.m(i18);
                                        unsafe4.putInt(obj6, j9, i45);
                                        break;
                                    }
                                    Object obj102 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj102;
                                    i19 = i21;
                                    u6 = u9;
                                    i26 = i19;
                                    i16 = i31;
                                    i28 = i18;
                                    i29 = i17;
                                    i30 = i44;
                                    i15 = i12;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 15:
                                    bArr5 = bArr;
                                    obj6 = obj8;
                                    c0588d4 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 == 0) {
                                        o8 = D3.c.w(bArr5, i21, c0588d4);
                                        unsafe4.putInt(obj6, j9, E4.e.d(c0588d4.f10851a));
                                        break;
                                    }
                                    Object obj1022 = obj6;
                                    unsafe2 = unsafe4;
                                    obj4 = obj1022;
                                    i19 = i21;
                                    u6 = u9;
                                    i26 = i19;
                                    i16 = i31;
                                    i28 = i18;
                                    i29 = i17;
                                    i30 = i44;
                                    i15 = i12;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                                case 16:
                                    C0588d c0588d11 = c0588d5;
                                    c3 = 65535;
                                    i18 = i14;
                                    i21 = i26;
                                    if (i36 != 0) {
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        i19 = i21;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        int y10 = D3.c.y(bArr, i21, c0588d11);
                                        unsafe4.putLong(obj8, j9, E4.e.e(c0588d11.f10852b));
                                        obj2 = obj8;
                                        i25 = i10;
                                        bArr6 = bArr;
                                        i26 = y10;
                                        i28 = i18;
                                        i27 = i12;
                                        i29 = i17;
                                        i32 = 1048575;
                                        c0588d5 = c0588d11;
                                        i30 = i44 | i42;
                                        obj8 = obj2;
                                    }
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    if (i36 != 3) {
                                        c3 = 65535;
                                        i18 = i14;
                                        unsafe2 = unsafe4;
                                        obj4 = obj8;
                                        i19 = i26;
                                        u6 = u9;
                                        i26 = i19;
                                        i16 = i31;
                                        i28 = i18;
                                        i29 = i17;
                                        i30 = i44;
                                        i15 = i12;
                                        unsafe = unsafe2;
                                        obj2 = obj4;
                                        break;
                                    } else {
                                        Object z9 = u9.z(i14, obj8);
                                        C0588d c0588d12 = c0588d5;
                                        int i46 = i14;
                                        int I8 = ((U) u9.o(i14)).I(z9, bArr, i26, i10, (i12 << 3) | 4, c0588d12);
                                        c0588d12.f10853c = z9;
                                        u9.T(i46, obj8, z9);
                                        i26 = I8;
                                        bArr6 = bArr;
                                        i28 = i46;
                                        i27 = i12;
                                        i29 = i17;
                                        i32 = 1048575;
                                        c0588d5 = c0588d12;
                                        i30 = i44 | i42;
                                        i25 = i10;
                                    }
                                default:
                                    unsafe2 = unsafe4;
                                    obj4 = obj8;
                                    i19 = i26;
                                    c3 = 65535;
                                    i18 = i14;
                                    u6 = u9;
                                    i26 = i19;
                                    i16 = i31;
                                    i28 = i18;
                                    i29 = i17;
                                    i30 = i44;
                                    i15 = i12;
                                    unsafe = unsafe2;
                                    obj2 = obj4;
                                    break;
                            }
                        } else {
                            Object obj11 = obj8;
                            Unsafe unsafe7 = unsafe4;
                            int i47 = i14;
                            if (V4 != 27) {
                                i16 = i31;
                                if (V4 <= 49) {
                                    int i48 = i29;
                                    int i49 = i30;
                                    i15 = i12;
                                    unsafe = unsafe7;
                                    int K8 = u9.K(obj, bArr, i26, i10, i16, i36, i47, i39, V4, j9, c0588d);
                                    i16 = i16;
                                    if (K8 != i26) {
                                        bArr6 = bArr;
                                        i25 = i10;
                                        c0588d5 = c0588d;
                                        i26 = K8;
                                        i28 = i47;
                                        i30 = i49;
                                        i27 = i15;
                                        i29 = i48;
                                        i32 = 1048575;
                                        i31 = i16;
                                        obj8 = obj;
                                        unsafe4 = unsafe;
                                    } else {
                                        obj2 = obj;
                                        i26 = K8;
                                        i28 = i47;
                                        i30 = i49;
                                        i29 = i48;
                                        u6 = u9;
                                    }
                                } else {
                                    obj7 = obj;
                                    i22 = i29;
                                    i23 = i30;
                                    i15 = i12;
                                    unsafe = unsafe7;
                                    i24 = i47;
                                    if (V4 == 50) {
                                        if (i36 == 2) {
                                            u9.G(j9, obj7, i24);
                                            throw null;
                                        }
                                        u6 = u9;
                                        obj2 = obj7;
                                        i26 = i26;
                                    } else {
                                        int H8 = u9.H(obj7, bArr, i26, i10, i16, i15, i36, i39, V4, j9, i24, c0588d);
                                        obj2 = obj7;
                                        i16 = i16;
                                        u6 = u9;
                                        if (H8 != i26) {
                                            bArr6 = bArr;
                                            i25 = i10;
                                            c0588d5 = c0588d;
                                            u9 = u6;
                                            i26 = H8;
                                            i28 = i24;
                                            unsafe4 = unsafe;
                                            i30 = i23;
                                            i27 = i15;
                                            i29 = i22;
                                            i32 = 1048575;
                                            i31 = i16;
                                            obj8 = obj2;
                                        } else {
                                            i26 = H8;
                                        }
                                    }
                                }
                            } else if (i36 == 2) {
                                A a2 = (A) unsafe7.getObject(obj11, j9);
                                if (!((AbstractC0586b) a2).f10841a) {
                                    int size = a2.size();
                                    a2 = a2.a(size == 0 ? 10 : size * 2);
                                    unsafe7.putObject(obj11, j9, a2);
                                }
                                bArr6 = bArr;
                                int r9 = D3.c.r(u9.o(i47), i31, bArr6, i26, i10, a2, c0588d);
                                i25 = i10;
                                i26 = r9;
                                unsafe4 = unsafe7;
                                i28 = i47;
                                i27 = i12;
                                i32 = 1048575;
                                c0588d5 = c0588d;
                                i31 = i31;
                                obj8 = obj;
                            } else {
                                i16 = i31;
                                obj7 = obj;
                                i22 = i29;
                                i23 = i30;
                                i15 = i12;
                                unsafe = unsafe7;
                                i24 = i47;
                                u6 = u9;
                                obj2 = obj7;
                                i26 = i26;
                            }
                            i28 = i24;
                            i30 = i23;
                            i29 = i22;
                        }
                    }
                    if (i16 != i11 || i11 == 0) {
                        AbstractC0607x abstractC0607x = (AbstractC0607x) obj2;
                        g0 g0Var = abstractC0607x.unknownFields;
                        if (g0Var == g0.f10861f) {
                            g0Var = g0.c();
                            abstractC0607x.unknownFields = g0Var;
                        }
                        int i50 = i16;
                        int u10 = D3.c.u(i50, bArr, i26, i10, g0Var, c0588d);
                        i25 = i10;
                        bArr6 = bArr;
                        c0588d5 = c0588d;
                        i31 = i50;
                        u9 = u6;
                        unsafe4 = unsafe;
                        i27 = i15;
                        i32 = 1048575;
                        i26 = u10;
                        obj8 = obj2;
                    } else {
                        i25 = i10;
                        i31 = i16;
                    }
                } else {
                    u6 = u9;
                    unsafe = unsafe4;
                    obj2 = obj8;
                    obj3 = null;
                }
            }
            i27 = i12;
            i29 = i17;
        }
    }

    public final void J(Object obj, byte[] bArr, int i9, int i10, C0588d c0588d) {
        int i11;
        int i12;
        Object obj2;
        int i13;
        Unsafe unsafe;
        int i14;
        int i15;
        int i16;
        int i17;
        char c3;
        Unsafe unsafe2;
        Object obj3;
        byte[] bArr2;
        int i18;
        byte[] bArr3;
        Object obj4;
        byte[] bArr4;
        Unsafe unsafe3;
        int i19;
        Object obj5;
        Object obj6;
        int i20;
        int i21;
        int i22;
        U u6 = this;
        Object obj7 = obj;
        byte[] bArr5 = bArr;
        int i23 = i10;
        C0588d c0588d2 = c0588d;
        k(obj7);
        Unsafe unsafe4 = f10820p;
        int i24 = i9;
        int i25 = -1;
        int i26 = 0;
        int i27 = 1048575;
        int i28 = 0;
        while (i24 < i23) {
            int i29 = i24 + 1;
            int i30 = bArr5[i24];
            if (i30 < 0) {
                i29 = D3.c.v(i30, bArr5, i29, c0588d2);
                i30 = c0588d2.f10851a;
            }
            int i31 = i30 >>> 3;
            int i32 = i30 & 7;
            int i33 = u6.f10824d;
            int i34 = u6.f10823c;
            if (i31 > i25) {
                i12 = (i31 < i34 || i31 > i33) ? -1 : u6.S(i31, i26 / 3);
                i11 = 0;
            } else if (i31 < i34 || i31 > i33) {
                i11 = 0;
                i12 = -1;
            } else {
                i11 = 0;
                i12 = u6.S(i31, 0);
            }
            int i35 = i12;
            if (i35 == -1) {
                int i36 = i29;
                obj2 = obj7;
                i13 = i36;
                unsafe = unsafe4;
                i14 = i30;
                i15 = i31;
                i16 = i11;
            } else {
                int[] iArr = u6.f10821a;
                int i37 = iArr[i35 + 1];
                int V4 = V(i37);
                int i38 = i30;
                long j9 = i37 & 1048575;
                if (V4 <= 17) {
                    int i39 = iArr[i35 + 2];
                    int i40 = 1 << (i39 >>> 20);
                    int i41 = i39 & 1048575;
                    if (i41 != i27) {
                        int i42 = 1048575;
                        i17 = i37;
                        if (i27 != 1048575) {
                            unsafe4.putInt(obj7, i27, i28);
                            i42 = 1048575;
                        }
                        if (i41 != i42) {
                            i28 = unsafe4.getInt(obj7, i41);
                        }
                        i27 = i41;
                    } else {
                        i17 = i37;
                    }
                    switch (V4) {
                        case 0:
                            unsafe2 = unsafe4;
                            bArr2 = bArr5;
                            c3 = 65535;
                            i18 = i29;
                            if (i32 != 1) {
                                obj3 = obj7;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                p0.f10902c.m(obj7, j9, Double.longBitsToDouble(D3.c.q(bArr2, i18)));
                                i24 = i18 + 8;
                                i28 |= i40;
                                obj7 = obj7;
                                bArr5 = bArr2;
                                i26 = i35;
                                i25 = i31;
                                unsafe4 = unsafe2;
                                i23 = i10;
                                break;
                            }
                        case 1:
                            unsafe2 = unsafe4;
                            bArr2 = bArr5;
                            c3 = 65535;
                            i18 = i29;
                            if (i32 != 5) {
                                obj3 = obj7;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                p0.f10902c.n(obj7, j9, Float.intBitsToFloat(D3.c.p(bArr2, i18)));
                                i24 = i18 + 4;
                                i28 |= i40;
                                bArr5 = bArr2;
                                i26 = i35;
                                i25 = i31;
                                unsafe4 = unsafe2;
                                i23 = i10;
                                break;
                            }
                        case 2:
                        case 3:
                            bArr3 = bArr5;
                            c3 = 65535;
                            i18 = i29;
                            if (i32 != 0) {
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                int y8 = D3.c.y(bArr3, i18, c0588d2);
                                unsafe4.putLong(obj7, j9, c0588d2.f10852b);
                                i28 |= i40;
                                i24 = y8;
                                bArr5 = bArr3;
                                i26 = i35;
                                i25 = i31;
                                i23 = i10;
                                break;
                            }
                        case 4:
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            bArr3 = bArr5;
                            c3 = 65535;
                            i18 = i29;
                            if (i32 != 0) {
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                int w9 = D3.c.w(bArr3, i18, c0588d2);
                                unsafe4.putInt(obj7, j9, c0588d2.f10851a);
                                i28 |= i40;
                                i24 = w9;
                                bArr5 = bArr3;
                                i26 = i35;
                                i25 = i31;
                                i23 = i10;
                                break;
                            }
                        case 5:
                        case 14:
                            Object obj8 = obj7;
                            bArr3 = bArr5;
                            c3 = 65535;
                            Unsafe unsafe5 = unsafe4;
                            int i43 = i29;
                            if (i32 != 1) {
                                i18 = i43;
                                unsafe2 = unsafe5;
                                obj3 = obj8;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                long q4 = D3.c.q(bArr3, i43);
                                unsafe4 = unsafe5;
                                obj7 = obj8;
                                unsafe4.putLong(obj7, j9, q4);
                                i24 = i43 + 8;
                                i28 |= i40;
                                bArr5 = bArr3;
                                i26 = i35;
                                i25 = i31;
                                i23 = i10;
                                break;
                            }
                        case 6:
                        case 13:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c3 = 65535;
                            unsafe3 = unsafe4;
                            i19 = i29;
                            if (i32 != 5) {
                                Unsafe unsafe6 = unsafe3;
                                i18 = i19;
                                obj3 = obj4;
                                unsafe2 = unsafe6;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                unsafe3.putInt(obj4, j9, D3.c.p(bArr4, i19));
                                i24 = i19 + 4;
                                i28 |= i40;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj4;
                                i23 = i10;
                                break;
                            }
                        case 7:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c3 = 65535;
                            unsafe3 = unsafe4;
                            i19 = i29;
                            if (i32 != 0) {
                                Unsafe unsafe62 = unsafe3;
                                i18 = i19;
                                obj3 = obj4;
                                unsafe2 = unsafe62;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                i24 = D3.c.y(bArr4, i19, c0588d2);
                                p0.f10902c.k(obj4, j9, c0588d2.f10852b != 0);
                                i28 |= i40;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj4;
                                i23 = i10;
                                break;
                            }
                        case 8:
                            obj4 = obj7;
                            bArr4 = bArr5;
                            c3 = 65535;
                            unsafe3 = unsafe4;
                            i19 = i29;
                            if (i32 != 2) {
                                Unsafe unsafe622 = unsafe3;
                                i18 = i19;
                                obj3 = obj4;
                                unsafe2 = unsafe622;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                i24 = (i17 & 536870912) == 0 ? D3.c.s(bArr4, i19, c0588d2) : D3.c.t(bArr4, i19, c0588d2);
                                unsafe3.putObject(obj4, j9, c0588d2.f10853c);
                                i28 |= i40;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj4;
                                i23 = i10;
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            obj4 = obj7;
                            c3 = 65535;
                            if (i32 != 2) {
                                Unsafe unsafe7 = unsafe4;
                                obj3 = obj4;
                                unsafe2 = unsafe7;
                                i18 = i29;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                Unsafe unsafe8 = unsafe4;
                                Object z8 = u6.z(i35, obj4);
                                byte[] bArr6 = bArr5;
                                unsafe3 = unsafe8;
                                int Q8 = D3.c.Q(z8, u6.o(i35), bArr6, i29, i23, c0588d2);
                                bArr4 = bArr6;
                                u6.T(i35, obj4, z8);
                                i28 |= i40;
                                i24 = Q8;
                                unsafe4 = unsafe3;
                                bArr5 = bArr4;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj4;
                                i23 = i10;
                                break;
                            }
                        case 10:
                            obj5 = obj7;
                            c3 = 65535;
                            if (i32 != 2) {
                                Object obj9 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj9;
                                i18 = i29;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                i24 = D3.c.o(bArr5, i29, c0588d2);
                                unsafe4.putObject(obj5, j9, c0588d2.f10853c);
                                i28 |= i40;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj5;
                                break;
                            }
                        case 12:
                            obj5 = obj7;
                            c3 = 65535;
                            if (i32 != 0) {
                                Object obj92 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj92;
                                i18 = i29;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                i24 = D3.c.w(bArr5, i29, c0588d2);
                                unsafe4.putInt(obj5, j9, c0588d2.f10851a);
                                i28 |= i40;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj5;
                                break;
                            }
                        case 15:
                            obj5 = obj7;
                            c3 = 65535;
                            if (i32 != 0) {
                                Object obj922 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj922;
                                i18 = i29;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                i24 = D3.c.w(bArr5, i29, c0588d2);
                                unsafe4.putInt(obj5, j9, E4.e.d(c0588d2.f10851a));
                                i28 |= i40;
                                i26 = i35;
                                i25 = i31;
                                obj7 = obj5;
                                break;
                            }
                        case 16:
                            if (i32 != 0) {
                                c3 = 65535;
                                unsafe2 = unsafe4;
                                obj3 = obj7;
                                i18 = i29;
                                i14 = i38;
                                obj2 = obj3;
                                i13 = i18;
                                unsafe = unsafe2;
                                i15 = i31;
                                i16 = i35;
                                break;
                            } else {
                                int y9 = D3.c.y(bArr5, i29, c0588d2);
                                unsafe4.putLong(obj7, j9, E4.e.e(c0588d2.f10852b));
                                i28 |= i40;
                                i26 = i35;
                                i25 = i31;
                                i24 = y9;
                                break;
                            }
                        default:
                            unsafe2 = unsafe4;
                            obj3 = obj7;
                            c3 = 65535;
                            i18 = i29;
                            i14 = i38;
                            obj2 = obj3;
                            i13 = i18;
                            unsafe = unsafe2;
                            i15 = i31;
                            i16 = i35;
                            break;
                    }
                } else {
                    Object obj10 = obj7;
                    Unsafe unsafe9 = unsafe4;
                    byte[] bArr7 = bArr5;
                    int i44 = i29;
                    if (V4 != 27) {
                        i14 = i38;
                        i20 = i44;
                        if (V4 <= 49) {
                            unsafe = unsafe9;
                            i15 = i31;
                            int i45 = i27;
                            int i46 = i28;
                            int K8 = u6.K(obj, bArr, i20, i10, i14, i32, i35, i37, V4, j9, c0588d);
                            i16 = i35;
                            if (K8 != i20) {
                                bArr5 = bArr;
                                i23 = i10;
                                c0588d2 = c0588d;
                                obj7 = obj;
                                i24 = K8;
                                i26 = i16;
                                i27 = i45;
                                i28 = i46;
                                i25 = i15;
                                unsafe4 = unsafe;
                            } else {
                                i13 = K8;
                                i27 = i45;
                                i28 = i46;
                                obj2 = obj;
                            }
                        } else {
                            unsafe = unsafe9;
                            i21 = i27;
                            i15 = i31;
                            obj6 = obj;
                            i16 = i35;
                            i22 = i28;
                            if (V4 != 50) {
                                int H8 = u6.H(obj6, bArr, i20, i10, i14, i15, i32, i37, V4, j9, i16, c0588d);
                                obj2 = obj6;
                                if (H8 != i20) {
                                    u6 = this;
                                    i23 = i10;
                                    c0588d2 = c0588d;
                                    obj7 = obj2;
                                    i24 = H8;
                                    i26 = i16;
                                    i27 = i21;
                                    i28 = i22;
                                    i25 = i15;
                                    unsafe4 = unsafe;
                                    bArr5 = bArr;
                                } else {
                                    i13 = H8;
                                    i27 = i21;
                                    i28 = i22;
                                }
                            } else if (i32 == 2) {
                                u6.G(j9, obj6, i16);
                                throw null;
                            }
                        }
                    } else if (i32 == 2) {
                        A a2 = (A) unsafe9.getObject(obj10, j9);
                        if (!((AbstractC0586b) a2).f10841a) {
                            int size = a2.size();
                            a2 = a2.a(size == 0 ? 10 : size * 2);
                            unsafe9.putObject(obj10, j9, a2);
                        }
                        int r9 = D3.c.r(u6.o(i35), i38, bArr7, i44, i10, a2, c0588d2);
                        obj7 = obj;
                        bArr5 = bArr;
                        c0588d2 = c0588d;
                        i24 = r9;
                        unsafe4 = unsafe9;
                        i26 = i35;
                        i25 = i31;
                        i23 = i10;
                    } else {
                        obj6 = obj;
                        i14 = i38;
                        unsafe = unsafe9;
                        i20 = i44;
                        i21 = i27;
                        i22 = i28;
                        i15 = i31;
                        i16 = i35;
                    }
                    i13 = i20;
                    obj2 = obj6;
                    i27 = i21;
                    i28 = i22;
                }
            }
            AbstractC0607x abstractC0607x = (AbstractC0607x) obj2;
            g0 g0Var = abstractC0607x.unknownFields;
            if (g0Var == g0.f10861f) {
                g0Var = g0.c();
                abstractC0607x.unknownFields = g0Var;
            }
            int u9 = D3.c.u(i14, bArr, i13, i10, g0Var, c0588d);
            bArr5 = bArr;
            c0588d2 = c0588d;
            i23 = i10;
            obj7 = obj2;
            i26 = i16;
            i25 = i15;
            unsafe4 = unsafe;
            i24 = u9;
            u6 = this;
        }
        Unsafe unsafe10 = unsafe4;
        Object obj11 = obj7;
        int i47 = i23;
        int i48 = i27;
        int i49 = i28;
        if (i48 != 1048575) {
            unsafe10.putInt(obj11, i48, i49);
        }
        if (i24 != i47) {
            throw D.f();
        }
    }

    public final int K(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, long j9, int i14, long j10, C0588d c0588d) {
        int i15;
        int i16;
        int i17;
        int i18;
        int x8;
        Unsafe unsafe = f10820p;
        A a2 = (A) unsafe.getObject(obj, j10);
        if (!((AbstractC0586b) a2).f10841a) {
            int size = a2.size();
            a2 = a2.a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j10, a2);
        }
        A a4 = a2;
        switch (i14) {
            case 18:
            case 35:
                int i19 = i9;
                if (i12 == 2) {
                    AbstractC0598n abstractC0598n = (AbstractC0598n) a4;
                    int w9 = D3.c.w(bArr, i19, c0588d);
                    int i20 = c0588d.f10851a + w9;
                    while (w9 < i20) {
                        abstractC0598n.k(Double.longBitsToDouble(D3.c.q(bArr, w9)));
                        w9 += 8;
                    }
                    if (w9 == i20) {
                        return w9;
                    }
                    throw D.g();
                }
                if (i12 != 1) {
                    return i19;
                }
                AbstractC0598n abstractC0598n2 = (AbstractC0598n) a4;
                abstractC0598n2.k(Double.longBitsToDouble(D3.c.q(bArr, i9)));
                while (true) {
                    i15 = i19 + 8;
                    if (i15 < i10) {
                        i19 = D3.c.w(bArr, i15, c0588d);
                        if (i11 == c0588d.f10851a) {
                            abstractC0598n2.k(Double.longBitsToDouble(D3.c.q(bArr, i19)));
                        }
                    }
                }
                return i15;
            case 19:
            case 36:
                int i21 = i9;
                if (i12 == 2) {
                    AbstractC0603t abstractC0603t = (AbstractC0603t) a4;
                    int w10 = D3.c.w(bArr, i21, c0588d);
                    int i22 = c0588d.f10851a + w10;
                    while (w10 < i22) {
                        abstractC0603t.k(Float.intBitsToFloat(D3.c.p(bArr, w10)));
                        w10 += 4;
                    }
                    if (w10 == i22) {
                        return w10;
                    }
                    throw D.g();
                }
                if (i12 != 5) {
                    return i21;
                }
                AbstractC0603t abstractC0603t2 = (AbstractC0603t) a4;
                abstractC0603t2.k(Float.intBitsToFloat(D3.c.p(bArr, i9)));
                while (true) {
                    i16 = i21 + 4;
                    if (i16 < i10) {
                        i21 = D3.c.w(bArr, i16, c0588d);
                        if (i11 == c0588d.f10851a) {
                            abstractC0603t2.k(Float.intBitsToFloat(D3.c.p(bArr, i21)));
                        }
                    }
                }
                return i16;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
            case 21:
            case 37:
            case 38:
                if (i12 == 2) {
                    K k2 = (K) a4;
                    int w11 = D3.c.w(bArr, i9, c0588d);
                    int i23 = c0588d.f10851a + w11;
                    while (w11 < i23) {
                        w11 = D3.c.y(bArr, w11, c0588d);
                        k2.k(c0588d.f10852b);
                    }
                    if (w11 == i23) {
                        return w11;
                    }
                    throw D.g();
                }
                if (i12 != 0) {
                    return i9;
                }
                K k8 = (K) a4;
                int y8 = D3.c.y(bArr, i9, c0588d);
                k8.k(c0588d.f10852b);
                while (y8 < i10) {
                    int w12 = D3.c.w(bArr, y8, c0588d);
                    if (i11 != c0588d.f10851a) {
                        return y8;
                    }
                    y8 = D3.c.y(bArr, w12, c0588d);
                    k8.k(c0588d.f10852b);
                }
                return y8;
            case 22:
            case 29:
            case 39:
            case 43:
                i17 = i9;
                if (i12 != 2) {
                    if (i12 == 0) {
                        return D3.c.x(i11, bArr, i17, i10, a4, c0588d);
                    }
                    return i17;
                }
                AbstractC0608y abstractC0608y = (AbstractC0608y) a4;
                int w13 = D3.c.w(bArr, i17, c0588d);
                int i24 = c0588d.f10851a + w13;
                while (w13 < i24) {
                    w13 = D3.c.w(bArr, w13, c0588d);
                    abstractC0608y.k(c0588d.f10851a);
                }
                if (w13 == i24) {
                    return w13;
                }
                throw D.g();
            case 23:
            case 32:
            case 40:
            case 46:
                i17 = i9;
                if (i12 == 2) {
                    K k9 = (K) a4;
                    int w14 = D3.c.w(bArr, i17, c0588d);
                    int i25 = c0588d.f10851a + w14;
                    while (w14 < i25) {
                        k9.k(D3.c.q(bArr, w14));
                        w14 += 8;
                    }
                    if (w14 == i25) {
                        return w14;
                    }
                    throw D.g();
                }
                if (i12 == 1) {
                    K k10 = (K) a4;
                    k10.k(D3.c.q(bArr, i9));
                    int i26 = i17 + 8;
                    while (i26 < i10) {
                        int w15 = D3.c.w(bArr, i26, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i26;
                        }
                        k10.k(D3.c.q(bArr, w15));
                        i26 = w15 + 8;
                    }
                    return i26;
                }
                return i17;
            case 24:
            case 31:
            case 41:
            case 45:
                i17 = i9;
                if (i12 == 2) {
                    AbstractC0608y abstractC0608y2 = (AbstractC0608y) a4;
                    int w16 = D3.c.w(bArr, i17, c0588d);
                    int i27 = c0588d.f10851a + w16;
                    while (w16 < i27) {
                        abstractC0608y2.k(D3.c.p(bArr, w16));
                        w16 += 4;
                    }
                    if (w16 == i27) {
                        return w16;
                    }
                    throw D.g();
                }
                if (i12 == 5) {
                    AbstractC0608y abstractC0608y3 = (AbstractC0608y) a4;
                    abstractC0608y3.k(D3.c.p(bArr, i9));
                    int i28 = i17 + 4;
                    while (i28 < i10) {
                        int w17 = D3.c.w(bArr, i28, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return i28;
                        }
                        abstractC0608y3.k(D3.c.p(bArr, w17));
                        i28 = w17 + 4;
                    }
                    return i28;
                }
                return i17;
            case 25:
            case 42:
                i17 = i9;
                if (i12 == 2) {
                    AbstractC0589e abstractC0589e = (AbstractC0589e) a4;
                    int w18 = D3.c.w(bArr, i17, c0588d);
                    int i29 = c0588d.f10851a + w18;
                    while (w18 < i29) {
                        w18 = D3.c.y(bArr, w18, c0588d);
                        abstractC0589e.k(c0588d.f10852b != 0);
                    }
                    if (w18 == i29) {
                        return w18;
                    }
                    throw D.g();
                }
                if (i12 == 0) {
                    AbstractC0589e abstractC0589e2 = (AbstractC0589e) a4;
                    int y9 = D3.c.y(bArr, i17, c0588d);
                    abstractC0589e2.k(c0588d.f10852b != 0);
                    while (y9 < i10) {
                        int w19 = D3.c.w(bArr, y9, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return y9;
                        }
                        y9 = D3.c.y(bArr, w19, c0588d);
                        abstractC0589e2.k(c0588d.f10852b != 0);
                    }
                    return y9;
                }
                return i17;
            case 26:
                i17 = i9;
                if (i12 == 2) {
                    if ((j9 & 536870912) == 0) {
                        int w20 = D3.c.w(bArr, i17, c0588d);
                        int i30 = c0588d.f10851a;
                        if (i30 < 0) {
                            throw D.e();
                        }
                        if (i30 == 0) {
                            a4.add(StringUtils.EMPTY);
                        } else {
                            a4.add(new String(bArr, w20, i30, B.f10792a));
                            w20 += i30;
                        }
                        while (w20 < i10) {
                            int w21 = D3.c.w(bArr, w20, c0588d);
                            if (i11 != c0588d.f10851a) {
                                return w20;
                            }
                            w20 = D3.c.w(bArr, w21, c0588d);
                            int i31 = c0588d.f10851a;
                            if (i31 < 0) {
                                throw D.e();
                            }
                            if (i31 == 0) {
                                a4.add(StringUtils.EMPTY);
                            } else {
                                a4.add(new String(bArr, w20, i31, B.f10792a));
                                w20 += i31;
                            }
                        }
                        return w20;
                    }
                    int w22 = D3.c.w(bArr, i17, c0588d);
                    int i32 = c0588d.f10851a;
                    if (i32 < 0) {
                        throw D.e();
                    }
                    if (i32 == 0) {
                        a4.add(StringUtils.EMPTY);
                    } else {
                        int i33 = w22 + i32;
                        if (!s0.f10915a.x(bArr, w22, i33)) {
                            throw D.b();
                        }
                        a4.add(new String(bArr, w22, i32, B.f10792a));
                        w22 = i33;
                    }
                    while (w22 < i10) {
                        int w23 = D3.c.w(bArr, w22, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return w22;
                        }
                        w22 = D3.c.w(bArr, w23, c0588d);
                        int i34 = c0588d.f10851a;
                        if (i34 < 0) {
                            throw D.e();
                        }
                        if (i34 == 0) {
                            a4.add(StringUtils.EMPTY);
                        } else {
                            int i35 = w22 + i34;
                            if (!s0.f10915a.x(bArr, w22, i35)) {
                                throw D.b();
                            }
                            a4.add(new String(bArr, w22, i34, B.f10792a));
                            w22 = i35;
                        }
                    }
                    return w22;
                }
                return i17;
            case 27:
                return i12 == 2 ? D3.c.r(o(i13), i11, bArr, i9, i10, a4, c0588d) : i9;
            case 28:
                if (i12 != 2) {
                    return i9;
                }
                int w24 = D3.c.w(bArr, i9, c0588d);
                int i36 = c0588d.f10851a;
                if (i36 < 0) {
                    throw D.e();
                }
                if (i36 > bArr.length - w24) {
                    throw D.g();
                }
                if (i36 == 0) {
                    a4.add(AbstractC0593i.f10868b);
                } else {
                    a4.add(AbstractC0593i.w(bArr, w24, i36));
                    w24 += i36;
                }
                while (w24 < i10) {
                    int w25 = D3.c.w(bArr, w24, c0588d);
                    if (i11 != c0588d.f10851a) {
                        return w24;
                    }
                    w24 = D3.c.w(bArr, w25, c0588d);
                    int i37 = c0588d.f10851a;
                    if (i37 < 0) {
                        throw D.e();
                    }
                    if (i37 > bArr.length - w24) {
                        throw D.g();
                    }
                    if (i37 == 0) {
                        a4.add(AbstractC0593i.f10868b);
                    } else {
                        a4.add(AbstractC0593i.w(bArr, w24, i37));
                        w24 += i37;
                    }
                }
                return w24;
            case 30:
            case 44:
                i18 = i9;
                if (i12 != 2) {
                    if (i12 == 0) {
                        x8 = D3.c.x(i11, bArr, i18, i10, a4, c0588d);
                    }
                    return i18;
                }
                AbstractC0608y abstractC0608y4 = (AbstractC0608y) a4;
                x8 = D3.c.w(bArr, i18, c0588d);
                int i38 = c0588d.f10851a + x8;
                while (x8 < i38) {
                    x8 = D3.c.w(bArr, x8, c0588d);
                    abstractC0608y4.k(c0588d.f10851a);
                }
                if (x8 != i38) {
                    throw D.g();
                }
                m(i13);
                Class cls = e0.f10854a;
                return x8;
            case 33:
            case 47:
                i18 = i9;
                if (i12 == 2) {
                    AbstractC0608y abstractC0608y5 = (AbstractC0608y) a4;
                    int w26 = D3.c.w(bArr, i18, c0588d);
                    int i39 = c0588d.f10851a + w26;
                    while (w26 < i39) {
                        w26 = D3.c.w(bArr, w26, c0588d);
                        abstractC0608y5.k(E4.e.d(c0588d.f10851a));
                    }
                    if (w26 == i39) {
                        return w26;
                    }
                    throw D.g();
                }
                if (i12 == 0) {
                    AbstractC0608y abstractC0608y6 = (AbstractC0608y) a4;
                    int w27 = D3.c.w(bArr, i18, c0588d);
                    abstractC0608y6.k(E4.e.d(c0588d.f10851a));
                    while (w27 < i10) {
                        int w28 = D3.c.w(bArr, w27, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return w27;
                        }
                        w27 = D3.c.w(bArr, w28, c0588d);
                        abstractC0608y6.k(E4.e.d(c0588d.f10851a));
                    }
                    return w27;
                }
                return i18;
            case 34:
            case 48:
                i18 = i9;
                if (i12 == 2) {
                    K k11 = (K) a4;
                    int w29 = D3.c.w(bArr, i18, c0588d);
                    int i40 = c0588d.f10851a + w29;
                    while (w29 < i40) {
                        w29 = D3.c.y(bArr, w29, c0588d);
                        k11.k(E4.e.e(c0588d.f10852b));
                    }
                    if (w29 == i40) {
                        return w29;
                    }
                    throw D.g();
                }
                if (i12 == 0) {
                    K k12 = (K) a4;
                    int y10 = D3.c.y(bArr, i18, c0588d);
                    k12.k(E4.e.e(c0588d.f10852b));
                    while (y10 < i10) {
                        int w30 = D3.c.w(bArr, y10, c0588d);
                        if (i11 != c0588d.f10851a) {
                            return y10;
                        }
                        y10 = D3.c.y(bArr, w30, c0588d);
                        k12.k(E4.e.e(c0588d.f10852b));
                    }
                    return y10;
                }
                return i18;
            case 49:
                if (i12 == 3) {
                    d0 o8 = o(i13);
                    int i41 = (i11 & (-8)) | 4;
                    Object newInstance = o8.newInstance();
                    U u6 = (U) o8;
                    int I8 = u6.I(newInstance, bArr, i9, i10, i41, c0588d);
                    U u9 = u6;
                    int i42 = i10;
                    int i43 = i41;
                    C0588d c0588d2 = c0588d;
                    c0588d2.f10853c = newInstance;
                    o8.b(newInstance);
                    c0588d2.f10853c = newInstance;
                    a4.add(newInstance);
                    while (I8 < i42) {
                        int w31 = D3.c.w(bArr, I8, c0588d2);
                        if (i11 != c0588d2.f10851a) {
                            return I8;
                        }
                        Object newInstance2 = o8.newInstance();
                        int i44 = i42;
                        C0588d c0588d3 = c0588d2;
                        int i45 = i43;
                        U u10 = u9;
                        I8 = u10.I(newInstance2, bArr, w31, i44, i45, c0588d3);
                        u9 = u10;
                        i42 = i44;
                        i43 = i45;
                        c0588d2 = c0588d3;
                        c0588d2.f10853c = newInstance2;
                        o8.b(newInstance2);
                        c0588d2.f10853c = newInstance2;
                        a4.add(newInstance2);
                    }
                    return I8;
                }
            default:
                return i9;
        }
    }

    public final void L(Object obj, long j9, C0376l c0376l, d0 d0Var, C0600p c0600p) {
        int C8;
        List c3 = this.l.c(obj, j9);
        int i9 = c0376l.f8983b;
        if ((i9 & 7) != 3) {
            throw D.c();
        }
        do {
            Object newInstance = d0Var.newInstance();
            c0376l.c(newInstance, d0Var, c0600p);
            d0Var.b(newInstance);
            c3.add(newInstance);
            E4.e eVar = (E4.e) c0376l.f8986e;
            if (eVar.g() || c0376l.f8985d != 0) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == i9);
        c0376l.f8985d = C8;
    }

    public final void M(Object obj, int i9, C0376l c0376l, d0 d0Var, C0600p c0600p) {
        int C8;
        List c3 = this.l.c(obj, i9 & 1048575);
        int i10 = c0376l.f8983b;
        if ((i10 & 7) != 2) {
            throw D.c();
        }
        do {
            Object newInstance = d0Var.newInstance();
            c0376l.e(newInstance, d0Var, c0600p);
            d0Var.b(newInstance);
            c3.add(newInstance);
            E4.e eVar = (E4.e) c0376l.f8986e;
            if (eVar.g() || c0376l.f8985d != 0) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == i10);
        c0376l.f8985d = C8;
    }

    public final void N(int i9, C0376l c0376l, Object obj) {
        if ((536870912 & i9) != 0) {
            c0376l.P(2);
            p0.p(obj, i9 & 1048575, ((E4.e) c0376l.f8986e).B());
        } else if (!this.f10826f) {
            p0.p(obj, i9 & 1048575, c0376l.i());
        } else {
            c0376l.P(2);
            p0.p(obj, i9 & 1048575, ((E4.e) c0376l.f8986e).A());
        }
    }

    public final void O(int i9, C0376l c0376l, Object obj) {
        boolean z8 = (536870912 & i9) != 0;
        J j9 = this.l;
        if (z8) {
            c0376l.J(j9.c(obj, i9 & 1048575), true);
        } else {
            c0376l.J(j9.c(obj, i9 & 1048575), false);
        }
    }

    public final void Q(int i9, Object obj) {
        int i10 = this.f10821a[i9 + 2];
        long j9 = 1048575 & i10;
        if (j9 == 1048575) {
            return;
        }
        p0.n(j9, obj, (1 << (i10 >>> 20)) | p0.f10902c.g(obj, j9));
    }

    public final void R(Object obj, int i9, int i10) {
        p0.n(this.f10821a[i10 + 2] & 1048575, obj, i9);
    }

    public final int S(int i9, int i10) {
        int[] iArr = this.f10821a;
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

    public final void T(int i9, Object obj, Object obj2) {
        f10820p.putObject(obj, W(i9) & 1048575, obj2);
        Q(i9, obj);
    }

    public final void U(Object obj, int i9, int i10, Object obj2) {
        f10820p.putObject(obj, W(i10) & 1048575, obj2);
        R(obj, i9, i10);
    }

    public final int W(int i9) {
        return this.f10821a[i9 + 1];
    }

    public final void X(Object obj, M m) {
        int i9;
        int i10;
        int[] iArr = this.f10821a;
        int length = iArr.length;
        Unsafe unsafe = f10820p;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int W7 = W(i13);
            int i14 = iArr[i13];
            int V4 = V(W7);
            if (V4 <= 17) {
                int i15 = iArr[i13 + 2];
                i9 = 1048575;
                int i16 = i15 & 1048575;
                if (i16 != i11) {
                    i12 = unsafe.getInt(obj, i16);
                    i11 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                i9 = 1048575;
                i10 = 0;
            }
            int i17 = i10;
            long j9 = W7 & i9;
            switch (V4) {
                case 0:
                    if ((i12 & i17) != 0) {
                        double e9 = p0.f10902c.e(obj, j9);
                        C0596l c0596l = (C0596l) m.f10813a;
                        c0596l.getClass();
                        c0596l.e0(i14, Double.doubleToRawLongBits(e9));
                        continue;
                    }
                case 1:
                    if ((i12 & i17) != 0) {
                        float f9 = p0.f10902c.f(obj, j9);
                        C0596l c0596l2 = (C0596l) m.f10813a;
                        c0596l2.getClass();
                        c0596l2.c0(i14, Float.floatToRawIntBits(f9));
                    } else {
                        continue;
                    }
                case 2:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).j0(i14, unsafe.getLong(obj, j9));
                    } else {
                        continue;
                    }
                case 3:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).j0(i14, unsafe.getLong(obj, j9));
                    } else {
                        continue;
                    }
                case 4:
                    if ((i12 & i17) != 0) {
                        int i18 = unsafe.getInt(obj, j9);
                        C0596l c0596l3 = (C0596l) m.f10813a;
                        c0596l3.h0(i14, 0);
                        c0596l3.g0(i18);
                    }
                    break;
                case 5:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).e0(i14, unsafe.getLong(obj, j9));
                        break;
                    }
                    break;
                case 6:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).c0(i14, unsafe.getInt(obj, j9));
                        break;
                    }
                    break;
                case 7:
                    if ((i12 & i17) != 0) {
                        boolean c3 = p0.f10902c.c(obj, j9);
                        C0596l c0596l4 = (C0596l) m.f10813a;
                        c0596l4.h0(i14, 0);
                        c0596l4.a0(c3 ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 8:
                    if ((i12 & i17) != 0) {
                        Y(i14, unsafe.getObject(obj, j9), m);
                        break;
                    }
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if ((i12 & i17) != 0) {
                        m.c(i14, unsafe.getObject(obj, j9), o(i13));
                        break;
                    }
                    break;
                case 10:
                    if ((i12 & i17) != 0) {
                        m.a(i14, (AbstractC0593i) unsafe.getObject(obj, j9));
                        break;
                    }
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if ((i12 & i17) != 0) {
                        int i19 = unsafe.getInt(obj, j9);
                        C0596l c0596l5 = (C0596l) m.f10813a;
                        c0596l5.h0(i14, 0);
                        c0596l5.i0(i19);
                        break;
                    }
                    break;
                case 12:
                    if ((i12 & i17) != 0) {
                        int i20 = unsafe.getInt(obj, j9);
                        C0596l c0596l6 = (C0596l) m.f10813a;
                        c0596l6.h0(i14, 0);
                        c0596l6.g0(i20);
                    }
                    break;
                case 13:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).c0(i14, unsafe.getInt(obj, j9));
                        break;
                    }
                    break;
                case 14:
                    if ((i12 & i17) != 0) {
                        ((C0596l) m.f10813a).e0(i14, unsafe.getLong(obj, j9));
                        break;
                    }
                    break;
                case 15:
                    if ((i12 & i17) != 0) {
                        int i21 = unsafe.getInt(obj, j9);
                        C0596l c0596l7 = (C0596l) m.f10813a;
                        c0596l7.h0(i14, 0);
                        c0596l7.i0((i21 >> 31) ^ (i21 << 1));
                        break;
                    }
                    break;
                case 16:
                    if ((i12 & i17) != 0) {
                        long j10 = unsafe.getLong(obj, j9);
                        ((C0596l) m.f10813a).j0(i14, (j10 << 1) ^ (j10 >> 63));
                        break;
                    }
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if ((i12 & i17) != 0) {
                        m.b(i14, unsafe.getObject(obj, j9), o(i13));
                        break;
                    }
                    break;
                case 18:
                    e0.B(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    break;
                case 19:
                    e0.F(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    e0.I(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 21:
                    e0.Q(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 22:
                    e0.H(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 23:
                    e0.E(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 24:
                    e0.D(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 25:
                    e0.z(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 26:
                    e0.O(iArr[i13], (List) unsafe.getObject(obj, j9), m);
                    break;
                case 27:
                    e0.J(iArr[i13], (List) unsafe.getObject(obj, j9), m, o(i13));
                    break;
                case 28:
                    e0.A(iArr[i13], (List) unsafe.getObject(obj, j9), m);
                    break;
                case 29:
                    e0.P(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    break;
                case 30:
                    e0.C(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 31:
                    e0.K(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 32:
                    e0.L(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 33:
                    e0.M(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 34:
                    e0.N(iArr[i13], (List) unsafe.getObject(obj, j9), m, false);
                    continue;
                case 35:
                    e0.B(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 36:
                    e0.F(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 37:
                    e0.I(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 38:
                    e0.Q(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 39:
                    e0.H(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 40:
                    e0.E(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 41:
                    e0.D(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 42:
                    e0.z(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 43:
                    e0.P(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 44:
                    e0.C(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 45:
                    e0.K(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 46:
                    e0.L(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 47:
                    e0.M(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 48:
                    e0.N(iArr[i13], (List) unsafe.getObject(obj, j9), m, true);
                    break;
                case 49:
                    e0.G(iArr[i13], (List) unsafe.getObject(obj, j9), m, o(i13));
                    break;
                case 50:
                    if (unsafe.getObject(obj, j9) != null) {
                        Object n2 = n(i13);
                        this.f10832n.getClass();
                        U4.e.n(n2);
                        throw null;
                    }
                    break;
                case 51:
                    if (t(obj, i14, i13)) {
                        double doubleValue = ((Double) p0.f10902c.i(obj, j9)).doubleValue();
                        C0596l c0596l8 = (C0596l) m.f10813a;
                        c0596l8.getClass();
                        c0596l8.e0(i14, Double.doubleToRawLongBits(doubleValue));
                        break;
                    }
                    break;
                case 52:
                    if (t(obj, i14, i13)) {
                        float floatValue = ((Float) p0.f10902c.i(obj, j9)).floatValue();
                        C0596l c0596l9 = (C0596l) m.f10813a;
                        c0596l9.getClass();
                        c0596l9.c0(i14, Float.floatToRawIntBits(floatValue));
                        break;
                    }
                    break;
                case 53:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).j0(i14, F(obj, j9));
                        break;
                    }
                    break;
                case 54:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).j0(i14, F(obj, j9));
                        break;
                    }
                    break;
                case 55:
                    if (t(obj, i14, i13)) {
                        int E8 = E(obj, j9);
                        C0596l c0596l10 = (C0596l) m.f10813a;
                        c0596l10.h0(i14, 0);
                        c0596l10.g0(E8);
                        break;
                    }
                    break;
                case 56:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).e0(i14, F(obj, j9));
                        break;
                    }
                    break;
                case 57:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).c0(i14, E(obj, j9));
                        break;
                    }
                    break;
                case 58:
                    if (t(obj, i14, i13)) {
                        boolean booleanValue = ((Boolean) p0.f10902c.i(obj, j9)).booleanValue();
                        C0596l c0596l11 = (C0596l) m.f10813a;
                        c0596l11.h0(i14, 0);
                        c0596l11.a0(booleanValue ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 59:
                    if (t(obj, i14, i13)) {
                        Y(i14, unsafe.getObject(obj, j9), m);
                        break;
                    }
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (t(obj, i14, i13)) {
                        m.c(i14, unsafe.getObject(obj, j9), o(i13));
                        break;
                    }
                    break;
                case 61:
                    if (t(obj, i14, i13)) {
                        m.a(i14, (AbstractC0593i) unsafe.getObject(obj, j9));
                        break;
                    }
                    break;
                case 62:
                    if (t(obj, i14, i13)) {
                        int E9 = E(obj, j9);
                        C0596l c0596l12 = (C0596l) m.f10813a;
                        c0596l12.h0(i14, 0);
                        c0596l12.i0(E9);
                        break;
                    }
                    break;
                case 63:
                    if (t(obj, i14, i13)) {
                        int E10 = E(obj, j9);
                        C0596l c0596l13 = (C0596l) m.f10813a;
                        c0596l13.h0(i14, 0);
                        c0596l13.g0(E10);
                    }
                    break;
                case 64:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).c0(i14, E(obj, j9));
                        break;
                    }
                    break;
                case 65:
                    if (t(obj, i14, i13)) {
                        ((C0596l) m.f10813a).e0(i14, F(obj, j9));
                        break;
                    }
                    break;
                case 66:
                    if (t(obj, i14, i13)) {
                        int E11 = E(obj, j9);
                        C0596l c0596l14 = (C0596l) m.f10813a;
                        c0596l14.h0(i14, 0);
                        c0596l14.i0((E11 >> 31) ^ (E11 << 1));
                        break;
                    }
                    break;
                case 67:
                    if (t(obj, i14, i13)) {
                        long F5 = F(obj, j9);
                        ((C0596l) m.f10813a).j0(i14, (F5 << 1) ^ (F5 >> 63));
                        break;
                    }
                    break;
                case 68:
                    if (t(obj, i14, i13)) {
                        m.b(i14, unsafe.getObject(obj, j9), o(i13));
                        break;
                    }
                    break;
            }
        }
        this.m.getClass();
        ((AbstractC0607x) obj).unknownFields.e(m);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        k(obj);
        obj2.getClass();
        int i9 = 0;
        while (true) {
            int[] iArr = this.f10821a;
            if (i9 >= iArr.length) {
                e0.x(this.m, obj, obj2);
                return;
            }
            int W7 = W(i9);
            long j9 = 1048575 & W7;
            int i10 = iArr[i9];
            switch (V(W7)) {
                case 0:
                    if (r(i9, obj2)) {
                        o0 o0Var = p0.f10902c;
                        obj3 = obj;
                        o0Var.m(obj3, j9, o0Var.e(obj2, j9));
                        Q(i9, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (r(i9, obj2)) {
                        o0 o0Var2 = p0.f10902c;
                        o0Var2.n(obj, j9, o0Var2.f(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (r(i9, obj2)) {
                        p0.o(obj, j9, p0.f10902c.h(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (r(i9, obj2)) {
                        p0.o(obj, j9, p0.f10902c.h(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (r(i9, obj2)) {
                        p0.o(obj, j9, p0.f10902c.h(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (r(i9, obj2)) {
                        o0 o0Var3 = p0.f10902c;
                        o0Var3.k(obj, j9, o0Var3.c(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (r(i9, obj2)) {
                        p0.p(obj, j9, p0.f10902c.i(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    x(i9, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (r(i9, obj2)) {
                        p0.p(obj, j9, p0.f10902c.i(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (r(i9, obj2)) {
                        p0.o(obj, j9, p0.f10902c.h(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (r(i9, obj2)) {
                        p0.n(j9, obj, p0.f10902c.g(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (r(i9, obj2)) {
                        p0.o(obj, j9, p0.f10902c.h(obj2, j9));
                        Q(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    x(i9, obj, obj2);
                    obj3 = obj;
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
                    this.l.b(obj, j9, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = e0.f10854a;
                    o0 o0Var4 = p0.f10902c;
                    Object i11 = o0Var4.i(obj, j9);
                    Object i12 = o0Var4.i(obj2, j9);
                    this.f10832n.getClass();
                    p0.p(obj, j9, O.b(i11, i12));
                    obj3 = obj;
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
                    if (t(obj2, i10, i9)) {
                        p0.p(obj, j9, p0.f10902c.i(obj2, j9));
                        R(obj, i10, i9);
                    }
                    obj3 = obj;
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    y(i9, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(obj2, i10, i9)) {
                        p0.p(obj, j9, p0.f10902c.i(obj2, j9));
                        R(obj, i10, i9);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    y(i9, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i9 += 3;
            obj = obj3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void b(Object obj) {
        if (s(obj)) {
            if (obj instanceof AbstractC0607x) {
                AbstractC0607x abstractC0607x = (AbstractC0607x) obj;
                abstractC0607x.u(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                abstractC0607x.memoizedHashCode = 0;
                abstractC0607x.o();
            }
            int length = this.f10821a.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int W7 = W(i9);
                long j9 = 1048575 & W7;
                int V4 = V(W7);
                if (V4 != 9) {
                    switch (V4) {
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
                            this.l.a(obj, j9);
                            break;
                        case 50:
                            Unsafe unsafe = f10820p;
                            Object object = unsafe.getObject(obj, j9);
                            if (object != null) {
                                this.f10832n.getClass();
                                ((N) object).f10815a = false;
                                unsafe.putObject(obj, j9, object);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                if (r(i9, obj)) {
                    o(i9).b(f10820p.getObject(obj, j9));
                }
            }
            this.m.getClass();
            ((AbstractC0607x) obj).unknownFields.f10866e = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ee, code lost:
    
        return false;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Object obj) {
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        loop0: while (true) {
            boolean z8 = true;
            if (i10 >= this.f10829i) {
                return true;
            }
            int i12 = this.f10828h[i10];
            int[] iArr = this.f10821a;
            int i13 = iArr[i12];
            int W7 = W(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i9) {
                if (i15 != 1048575) {
                    i11 = f10820p.getInt(obj, i15);
                }
                i9 = i15;
            }
            if ((268435456 & W7) != 0) {
                if (!(i9 == 1048575 ? r(i12, obj) : (i11 & i16) != 0)) {
                    break;
                }
            }
            int V4 = V(W7);
            if (V4 == 9 || V4 == 17) {
                if (i9 == 1048575) {
                    z8 = r(i12, obj);
                } else if ((i16 & i11) == 0) {
                    z8 = false;
                }
                if (z8) {
                    if (!o(i12).c(p0.f10902c.i(obj, W7 & 1048575))) {
                        break;
                    }
                } else {
                    continue;
                }
                i10++;
            } else {
                if (V4 != 27) {
                    if (V4 == 60 || V4 == 68) {
                        if (t(obj, i13, i12)) {
                            if (!o(i12).c(p0.f10902c.i(obj, W7 & 1048575))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else if (V4 != 49) {
                        if (V4 != 50) {
                            continue;
                        } else {
                            Object i17 = p0.f10902c.i(obj, W7 & 1048575);
                            this.f10832n.getClass();
                            if (!((N) i17).isEmpty()) {
                                U4.e.n(n(i12));
                                throw null;
                            }
                        }
                    }
                    i10++;
                }
                List list = (List) p0.f10902c.i(obj, W7 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    d0 o8 = o(i12);
                    for (int i18 = 0; i18 < list.size(); i18++) {
                        if (!o8.c(list.get(i18))) {
                            break loop0;
                        }
                    }
                }
                i10++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int d(AbstractC0607x abstractC0607x) {
        return this.f10827g ? q(abstractC0607x) : p(abstractC0607x);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void e(Object obj, byte[] bArr, int i9, int i10, C0588d c0588d) {
        if (this.f10827g) {
            J(obj, bArr, i9, i10, c0588d);
        } else {
            I(obj, bArr, i9, i10, 0, c0588d);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.e0.y(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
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
    
        if (com.google.crypto.tink.shaded.protobuf.e0.y(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.e0.y(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.e0.y(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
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
    
        if (com.google.crypto.tink.shaded.protobuf.e0.y(r9.i(r12, r7), r9.i(r13, r7)) != false) goto L105;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(AbstractC0607x abstractC0607x, AbstractC0607x abstractC0607x2) {
        int[] iArr = this.f10821a;
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            boolean z8 = true;
            if (i9 < length) {
                int W7 = W(i9);
                long j9 = W7 & 1048575;
                switch (V(W7)) {
                    case 0:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 1:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var2 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 2:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var3 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 3:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var4 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 4:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var5 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 5:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var6 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 6:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var7 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 7:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var8 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 8:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var9 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var10 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 10:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var11 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var12 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 12:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var13 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 13:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var14 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 14:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var15 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 15:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var16 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 16:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var17 = p0.f10902c;
                            break;
                        }
                        z8 = false;
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (j(abstractC0607x, abstractC0607x2, i9)) {
                            o0 o0Var18 = p0.f10902c;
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
                        o0 o0Var19 = p0.f10902c;
                        z8 = e0.y(o0Var19.i(abstractC0607x, j9), o0Var19.i(abstractC0607x2, j9));
                        break;
                    case 50:
                        o0 o0Var20 = p0.f10902c;
                        z8 = e0.y(o0Var20.i(abstractC0607x, j9), o0Var20.i(abstractC0607x2, j9));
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
                        o0 o0Var21 = p0.f10902c;
                        if (o0Var21.g(abstractC0607x, j10) == o0Var21.g(abstractC0607x2, j10)) {
                            break;
                        }
                        z8 = false;
                        break;
                }
                if (z8) {
                    i9 += 3;
                }
            } else {
                this.m.getClass();
                if (abstractC0607x.unknownFields.equals(abstractC0607x2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void g(Object obj, M m) {
        m.getClass();
        if (!this.f10827g) {
            X(obj, m);
            return;
        }
        int[] iArr = this.f10821a;
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int W7 = W(i9);
            int i10 = iArr[i9];
            int V4 = V(W7);
            C0596l c0596l = (C0596l) m.f10813a;
            switch (V4) {
                case 0:
                    if (r(i9, obj)) {
                        double e9 = p0.f10902c.e(obj, W7 & 1048575);
                        c0596l.getClass();
                        c0596l.e0(i10, Double.doubleToRawLongBits(e9));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (r(i9, obj)) {
                        float f9 = p0.f10902c.f(obj, W7 & 1048575);
                        c0596l.getClass();
                        c0596l.c0(i10, Float.floatToRawIntBits(f9));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (r(i9, obj)) {
                        c0596l.j0(i10, p0.f10902c.h(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (r(i9, obj)) {
                        c0596l.j0(i10, p0.f10902c.h(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (r(i9, obj)) {
                        int g2 = p0.f10902c.g(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.g0(g2);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (r(i9, obj)) {
                        c0596l.e0(i10, p0.f10902c.h(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (r(i9, obj)) {
                        c0596l.c0(i10, p0.f10902c.g(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (r(i9, obj)) {
                        boolean c3 = p0.f10902c.c(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.a0(c3 ? (byte) 1 : (byte) 0);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (r(i9, obj)) {
                        Y(i10, p0.f10902c.i(obj, W7 & 1048575), m);
                        break;
                    } else {
                        break;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (r(i9, obj)) {
                        m.c(i10, p0.f10902c.i(obj, W7 & 1048575), o(i9));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (r(i9, obj)) {
                        m.a(i10, (AbstractC0593i) p0.f10902c.i(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (r(i9, obj)) {
                        int g9 = p0.f10902c.g(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.i0(g9);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (r(i9, obj)) {
                        int g10 = p0.f10902c.g(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.g0(g10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (r(i9, obj)) {
                        c0596l.c0(i10, p0.f10902c.g(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (r(i9, obj)) {
                        c0596l.e0(i10, p0.f10902c.h(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (r(i9, obj)) {
                        int g11 = p0.f10902c.g(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.i0((g11 >> 31) ^ (g11 << 1));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (r(i9, obj)) {
                        long h9 = p0.f10902c.h(obj, W7 & 1048575);
                        c0596l.j0(i10, (h9 >> 63) ^ (h9 << 1));
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (r(i9, obj)) {
                        m.b(i10, p0.f10902c.i(obj, W7 & 1048575), o(i9));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    e0.B(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 19:
                    e0.F(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    e0.I(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 21:
                    e0.Q(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 22:
                    e0.H(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 23:
                    e0.E(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 24:
                    e0.D(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 25:
                    e0.z(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 26:
                    e0.O(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m);
                    break;
                case 27:
                    e0.J(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, o(i9));
                    break;
                case 28:
                    e0.A(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m);
                    break;
                case 29:
                    e0.P(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 30:
                    e0.C(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 31:
                    e0.K(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 32:
                    e0.L(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 33:
                    e0.M(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 34:
                    e0.N(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, false);
                    break;
                case 35:
                    e0.B(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 36:
                    e0.F(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 37:
                    e0.I(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 38:
                    e0.Q(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 39:
                    e0.H(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 40:
                    e0.E(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 41:
                    e0.D(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 42:
                    e0.z(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 43:
                    e0.P(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 44:
                    e0.C(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 45:
                    e0.K(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 46:
                    e0.L(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 47:
                    e0.M(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 48:
                    e0.N(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, true);
                    break;
                case 49:
                    e0.G(iArr[i9], (List) p0.f10902c.i(obj, W7 & 1048575), m, o(i9));
                    break;
                case 50:
                    if (p0.f10902c.i(obj, W7 & 1048575) != null) {
                        Object n2 = n(i9);
                        this.f10832n.getClass();
                        U4.e.n(n2);
                        throw null;
                    }
                    break;
                case 51:
                    if (t(obj, i10, i9)) {
                        double doubleValue = ((Double) p0.f10902c.i(obj, W7 & 1048575)).doubleValue();
                        c0596l.getClass();
                        c0596l.e0(i10, Double.doubleToRawLongBits(doubleValue));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (t(obj, i10, i9)) {
                        float floatValue = ((Float) p0.f10902c.i(obj, W7 & 1048575)).floatValue();
                        c0596l.getClass();
                        c0596l.c0(i10, Float.floatToRawIntBits(floatValue));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (t(obj, i10, i9)) {
                        c0596l.j0(i10, F(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (t(obj, i10, i9)) {
                        c0596l.j0(i10, F(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (t(obj, i10, i9)) {
                        int E8 = E(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.g0(E8);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (t(obj, i10, i9)) {
                        c0596l.e0(i10, F(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (t(obj, i10, i9)) {
                        c0596l.c0(i10, E(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (t(obj, i10, i9)) {
                        boolean booleanValue = ((Boolean) p0.f10902c.i(obj, W7 & 1048575)).booleanValue();
                        c0596l.h0(i10, 0);
                        c0596l.a0(booleanValue ? (byte) 1 : (byte) 0);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (t(obj, i10, i9)) {
                        Y(i10, p0.f10902c.i(obj, W7 & 1048575), m);
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (t(obj, i10, i9)) {
                        m.c(i10, p0.f10902c.i(obj, W7 & 1048575), o(i9));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (t(obj, i10, i9)) {
                        m.a(i10, (AbstractC0593i) p0.f10902c.i(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (t(obj, i10, i9)) {
                        int E9 = E(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.i0(E9);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (t(obj, i10, i9)) {
                        int E10 = E(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.g0(E10);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (t(obj, i10, i9)) {
                        c0596l.c0(i10, E(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (t(obj, i10, i9)) {
                        c0596l.e0(i10, F(obj, W7 & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (t(obj, i10, i9)) {
                        int E11 = E(obj, W7 & 1048575);
                        c0596l.h0(i10, 0);
                        c0596l.i0((E11 >> 31) ^ (E11 << 1));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (t(obj, i10, i9)) {
                        long F5 = F(obj, W7 & 1048575);
                        c0596l.j0(i10, (F5 >> 63) ^ (F5 << 1));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (t(obj, i10, i9)) {
                        m.b(i10, p0.f10902c.i(obj, W7 & 1048575), o(i9));
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.m.getClass();
        ((AbstractC0607x) obj).unknownFields.e(m);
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
    @Override // com.google.crypto.tink.shaded.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(AbstractC0607x abstractC0607x) {
        int i9;
        int b9;
        int i10;
        int[] iArr = this.f10821a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int W7 = W(i12);
            int i13 = iArr[i12];
            long j9 = 1048575 & W7;
            int i14 = 1237;
            int i15 = 37;
            switch (V(W7)) {
                case 0:
                    i9 = i11 * 53;
                    b9 = B.b(Double.doubleToLongBits(p0.f10902c.e(abstractC0607x, j9)));
                    i11 = b9 + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    b9 = Float.floatToIntBits(p0.f10902c.f(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    b9 = B.b(p0.f10902c.h(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    b9 = B.b(p0.f10902c.h(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case 4:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 5:
                    i9 = i11 * 53;
                    b9 = B.b(p0.f10902c.h(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case 6:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean c3 = p0.f10902c.c(abstractC0607x, j9);
                    Charset charset = B.f10792a;
                    break;
                case 8:
                    i9 = i11 * 53;
                    b9 = ((String) p0.f10902c.i(abstractC0607x, j9)).hashCode();
                    i11 = b9 + i9;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object i16 = p0.f10902c.i(abstractC0607x, j9);
                    if (i16 != null) {
                        i15 = i16.hashCode();
                    }
                    i11 = (i11 * 53) + i15;
                    break;
                case 10:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 12:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 13:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 14:
                    i9 = i11 * 53;
                    b9 = B.b(p0.f10902c.h(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case 15:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.g(abstractC0607x, j9);
                    i11 = b9 + i9;
                    break;
                case 16:
                    i9 = i11 * 53;
                    b9 = B.b(p0.f10902c.h(abstractC0607x, j9));
                    i11 = b9 + i9;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    Object i17 = p0.f10902c.i(abstractC0607x, j9);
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
                    b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case 51:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(Double.doubleToLongBits(((Double) p0.f10902c.i(abstractC0607x, j9)).doubleValue()));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = Float.floatToIntBits(((Float) p0.f10902c.i(abstractC0607x, j9)).floatValue());
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(F(abstractC0607x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(F(abstractC0607x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(F(abstractC0607x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (t(abstractC0607x, i13, i12)) {
                        i10 = i11 * 53;
                        boolean booleanValue = ((Boolean) p0.f10902c.i(abstractC0607x, j9)).booleanValue();
                        Charset charset2 = B.f10792a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = ((String) p0.f10902c.i(abstractC0607x, j9)).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(F(abstractC0607x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = E(abstractC0607x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = B.b(F(abstractC0607x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (t(abstractC0607x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = p0.f10902c.i(abstractC0607x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.m.getClass();
        return abstractC0607x.unknownFields.hashCode() + (i11 * 53);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void i(Object obj, C0376l c0376l, C0600p c0600p) {
        c0600p.getClass();
        k(obj);
        v(this.m, obj, c0376l, c0600p);
    }

    public final boolean j(AbstractC0607x abstractC0607x, AbstractC0607x abstractC0607x2, int i9) {
        return r(i9, abstractC0607x) == r(i9, abstractC0607x2);
    }

    public final void l(int i9, Object obj, Object obj2) {
        int i10 = this.f10821a[i9];
        if (p0.f10902c.i(obj, W(i9) & 1048575) == null) {
            return;
        }
        m(i9);
    }

    public final void m(int i9) {
        if (this.f10822b[((i9 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Object n(int i9) {
        return this.f10822b[(i9 / 3) * 2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final Object newInstance() {
        this.f10831k.getClass();
        return ((AbstractC0607x) this.f10825e).q();
    }

    public final d0 o(int i9) {
        int i10 = (i9 / 3) * 2;
        Object[] objArr = this.f10822b;
        d0 d0Var = (d0) objArr[i10];
        if (d0Var != null) {
            return d0Var;
        }
        d0 a2 = a0.f10838c.a((Class) objArr[i10 + 1]);
        objArr[i10] = a2;
        return a2;
    }

    public final int p(AbstractC0607x abstractC0607x) {
        int i9;
        int X6;
        int Z8;
        int X8;
        int V4;
        int T2;
        int X9;
        int W7;
        int Q8;
        int i10;
        Unsafe unsafe = f10820p;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f10821a;
            if (i13 >= iArr.length) {
                this.m.getClass();
                return abstractC0607x.unknownFields.b() + i14;
            }
            int W8 = W(i13);
            int i16 = iArr[i13];
            int V8 = V(W8);
            if (V8 <= 17) {
                int i17 = iArr[i13 + 2];
                int i18 = i17 & i11;
                i9 = 1 << (i17 >>> 20);
                if (i18 != i12) {
                    i15 = unsafe.getInt(abstractC0607x, i18);
                    i12 = i18;
                }
            } else {
                i9 = 0;
            }
            long j9 = W8 & i11;
            switch (V8) {
                case 0:
                    if ((i15 & i9) != 0) {
                        i14 = U4.e.p(i16, 8, i14);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i15 & i9) != 0) {
                        i14 = U4.e.p(i16, 4, i14);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i15 & i9) != 0) {
                        long j10 = unsafe.getLong(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z(j10);
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i15 & i9) != 0) {
                        long j11 = unsafe.getLong(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z(j11);
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i15 & i9) != 0) {
                        int i19 = unsafe.getInt(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.V(i19);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i15 & i9) != 0) {
                        T2 = C0596l.T(i16);
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i15 & i9) != 0) {
                        T2 = C0596l.S(i16);
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i15 & i9) != 0) {
                        i14 = U4.e.p(i16, 1, i14);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i15 & i9) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(abstractC0607x, j9);
                        if (object instanceof AbstractC0593i) {
                            Q8 = C0596l.Q(i16, (AbstractC0593i) object);
                            i14 = Q8 + i14;
                            break;
                        } else {
                            X9 = C0596l.X(i16);
                            W7 = C0596l.W((String) object);
                            Q8 = W7 + X9;
                            i14 = Q8 + i14;
                        }
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if ((i15 & i9) != 0) {
                        Object object2 = unsafe.getObject(abstractC0607x, j9);
                        d0 o8 = o(i13);
                        Class cls = e0.f10854a;
                        int X10 = C0596l.X(i16);
                        int b9 = ((AbstractC0585a) object2).b(o8);
                        i14 = U4.e.q(b9, b9, X10, i14);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i15 & i9) != 0) {
                        T2 = C0596l.Q(i16, (AbstractC0593i) unsafe.getObject(abstractC0607x, j9));
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if ((i15 & i9) != 0) {
                        int i20 = unsafe.getInt(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.Y(i20);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i15 & i9) != 0) {
                        int i21 = unsafe.getInt(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.V(i21);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i15 & i9) != 0) {
                        i14 = U4.e.p(i16, 4, i14);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i15 & i9) != 0) {
                        i14 = U4.e.p(i16, 8, i14);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i15 & i9) != 0) {
                        int i22 = unsafe.getInt(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.Y((i22 >> 31) ^ (i22 << 1));
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i15 & i9) != 0) {
                        long j12 = unsafe.getLong(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z((j12 >> 63) ^ (j12 << 1));
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if ((i15 & i9) != 0) {
                        T2 = C0596l.U(i16, (AbstractC0585a) unsafe.getObject(abstractC0607x, j9), o(i13));
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    T2 = e0.f(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 19:
                    T2 = e0.d(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    T2 = e0.j(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 21:
                    T2 = e0.t(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 22:
                    T2 = e0.h(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 23:
                    T2 = e0.f(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 24:
                    T2 = e0.d(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 25:
                    List list = (List) unsafe.getObject(abstractC0607x, j9);
                    Class cls2 = e0.f10854a;
                    int size = list.size();
                    i14 += size == 0 ? 0 : (C0596l.X(i16) + 1) * size;
                    break;
                case 26:
                    T2 = e0.q(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 27:
                    T2 = e0.l(i16, (List) unsafe.getObject(abstractC0607x, j9), o(i13));
                    i14 += T2;
                    break;
                case 28:
                    T2 = e0.a(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 29:
                    T2 = e0.r(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 30:
                    T2 = e0.b(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 31:
                    T2 = e0.d(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 32:
                    T2 = e0.f(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 33:
                    T2 = e0.m(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 34:
                    T2 = e0.o(i16, (List) unsafe.getObject(abstractC0607x, j9));
                    i14 += T2;
                    break;
                case 35:
                    int g2 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g2 > 0) {
                        i14 = U4.e.q(g2, C0596l.X(i16), g2, i14);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e9 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e9 > 0) {
                        i14 = U4.e.q(e9, C0596l.X(i16), e9, i14);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k2 = e0.k((List) unsafe.getObject(abstractC0607x, j9));
                    if (k2 > 0) {
                        i14 = U4.e.q(k2, C0596l.X(i16), k2, i14);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u6 = e0.u((List) unsafe.getObject(abstractC0607x, j9));
                    if (u6 > 0) {
                        i14 = U4.e.q(u6, C0596l.X(i16), u6, i14);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i23 = e0.i((List) unsafe.getObject(abstractC0607x, j9));
                    if (i23 > 0) {
                        i14 = U4.e.q(i23, C0596l.X(i16), i23, i14);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g9 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g9 > 0) {
                        i14 = U4.e.q(g9, C0596l.X(i16), g9, i14);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e10 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e10 > 0) {
                        i14 = U4.e.q(e10, C0596l.X(i16), e10, i14);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list2 = (List) unsafe.getObject(abstractC0607x, j9);
                    Class cls3 = e0.f10854a;
                    int size2 = list2.size();
                    if (size2 > 0) {
                        i14 = U4.e.q(size2, C0596l.X(i16), size2, i14);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s5 = e0.s((List) unsafe.getObject(abstractC0607x, j9));
                    if (s5 > 0) {
                        i14 = U4.e.q(s5, C0596l.X(i16), s5, i14);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c3 = e0.c((List) unsafe.getObject(abstractC0607x, j9));
                    if (c3 > 0) {
                        i14 = U4.e.q(c3, C0596l.X(i16), c3, i14);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e11 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e11 > 0) {
                        i14 = U4.e.q(e11, C0596l.X(i16), e11, i14);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g10 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g10 > 0) {
                        i14 = U4.e.q(g10, C0596l.X(i16), g10, i14);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n2 = e0.n((List) unsafe.getObject(abstractC0607x, j9));
                    if (n2 > 0) {
                        i14 = U4.e.q(n2, C0596l.X(i16), n2, i14);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p9 = e0.p((List) unsafe.getObject(abstractC0607x, j9));
                    if (p9 > 0) {
                        i14 = U4.e.q(p9, C0596l.X(i16), p9, i14);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list3 = (List) unsafe.getObject(abstractC0607x, j9);
                    d0 o9 = o(i13);
                    Class cls4 = e0.f10854a;
                    int size3 = list3.size();
                    if (size3 == 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        for (int i24 = 0; i24 < size3; i24++) {
                            i10 += C0596l.U(i16, (AbstractC0585a) list3.get(i24), o9);
                        }
                    }
                    i14 += i10;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC0607x, j9);
                    Object n5 = n(i13);
                    this.f10832n.getClass();
                    O.a(object3, n5);
                    break;
                case 51:
                    if (t(abstractC0607x, i16, i13)) {
                        i14 = U4.e.p(i16, 8, i14);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (t(abstractC0607x, i16, i13)) {
                        i14 = U4.e.p(i16, 4, i14);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (t(abstractC0607x, i16, i13)) {
                        long F5 = F(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z(F5);
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (t(abstractC0607x, i16, i13)) {
                        long F8 = F(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z(F8);
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (t(abstractC0607x, i16, i13)) {
                        int E8 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.V(E8);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (t(abstractC0607x, i16, i13)) {
                        T2 = C0596l.T(i16);
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (t(abstractC0607x, i16, i13)) {
                        T2 = C0596l.S(i16);
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (t(abstractC0607x, i16, i13)) {
                        i14 = U4.e.p(i16, 1, i14);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!t(abstractC0607x, i16, i13)) {
                        break;
                    } else {
                        Object object4 = unsafe.getObject(abstractC0607x, j9);
                        if (object4 instanceof AbstractC0593i) {
                            Q8 = C0596l.Q(i16, (AbstractC0593i) object4);
                            i14 = Q8 + i14;
                            break;
                        } else {
                            X9 = C0596l.X(i16);
                            W7 = C0596l.W((String) object4);
                            Q8 = W7 + X9;
                            i14 = Q8 + i14;
                        }
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (t(abstractC0607x, i16, i13)) {
                        Object object5 = unsafe.getObject(abstractC0607x, j9);
                        d0 o10 = o(i13);
                        Class cls5 = e0.f10854a;
                        int X11 = C0596l.X(i16);
                        int b10 = ((AbstractC0585a) object5).b(o10);
                        i14 = U4.e.q(b10, b10, X11, i14);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (t(abstractC0607x, i16, i13)) {
                        T2 = C0596l.Q(i16, (AbstractC0593i) unsafe.getObject(abstractC0607x, j9));
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (t(abstractC0607x, i16, i13)) {
                        int E9 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.Y(E9);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (t(abstractC0607x, i16, i13)) {
                        int E10 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.V(E10);
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (t(abstractC0607x, i16, i13)) {
                        i14 = U4.e.p(i16, 4, i14);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (t(abstractC0607x, i16, i13)) {
                        i14 = U4.e.p(i16, 8, i14);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (t(abstractC0607x, i16, i13)) {
                        int E11 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i16);
                        V4 = C0596l.Y((E11 >> 31) ^ (E11 << 1));
                        T2 = V4 + X8;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (t(abstractC0607x, i16, i13)) {
                        long F9 = F(abstractC0607x, j9);
                        X6 = C0596l.X(i16);
                        Z8 = C0596l.Z((F9 >> 63) ^ (F9 << 1));
                        T2 = Z8 + X6;
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (t(abstractC0607x, i16, i13)) {
                        T2 = C0596l.U(i16, (AbstractC0585a) unsafe.getObject(abstractC0607x, j9), o(i13));
                        i14 += T2;
                        break;
                    } else {
                        break;
                    }
            }
            i13 += 3;
            i11 = 1048575;
        }
    }

    public final int q(AbstractC0607x abstractC0607x) {
        int X6;
        int Z8;
        int X8;
        int V4;
        int T2;
        int X9;
        int W7;
        int Q8;
        int X10;
        int Z9;
        int i9;
        Unsafe unsafe = f10820p;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f10821a;
            if (i10 >= iArr.length) {
                this.m.getClass();
                return abstractC0607x.unknownFields.b() + i11;
            }
            int W8 = W(i10);
            int V8 = V(W8);
            int i12 = iArr[i10];
            long j9 = W8 & 1048575;
            if (V8 >= EnumC0602s.f10910b.f10914a && V8 <= EnumC0602s.f10911c.f10914a) {
                int i13 = iArr[i10 + 2];
            }
            switch (V8) {
                case 0:
                    if (r(i10, abstractC0607x)) {
                        i11 = U4.e.p(i12, 8, i11);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (r(i10, abstractC0607x)) {
                        i11 = U4.e.p(i12, 4, i11);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (r(i10, abstractC0607x)) {
                        long h9 = p0.f10902c.h(abstractC0607x, j9);
                        X6 = C0596l.X(i12);
                        Z8 = C0596l.Z(h9);
                        T2 = Z8 + X6;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (r(i10, abstractC0607x)) {
                        long h10 = p0.f10902c.h(abstractC0607x, j9);
                        X6 = C0596l.X(i12);
                        Z8 = C0596l.Z(h10);
                        T2 = Z8 + X6;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (r(i10, abstractC0607x)) {
                        int g2 = p0.f10902c.g(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.V(g2);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (r(i10, abstractC0607x)) {
                        T2 = C0596l.T(i12);
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (r(i10, abstractC0607x)) {
                        T2 = C0596l.S(i12);
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (r(i10, abstractC0607x)) {
                        i11 = U4.e.p(i12, 1, i11);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!r(i10, abstractC0607x)) {
                        break;
                    } else {
                        Object i14 = p0.f10902c.i(abstractC0607x, j9);
                        if (i14 instanceof AbstractC0593i) {
                            Q8 = C0596l.Q(i12, (AbstractC0593i) i14);
                            i11 = Q8 + i11;
                            break;
                        } else {
                            X9 = C0596l.X(i12);
                            W7 = C0596l.W((String) i14);
                            Q8 = W7 + X9;
                            i11 = Q8 + i11;
                        }
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (r(i10, abstractC0607x)) {
                        Object i15 = p0.f10902c.i(abstractC0607x, j9);
                        d0 o8 = o(i10);
                        Class cls = e0.f10854a;
                        int X11 = C0596l.X(i12);
                        int b9 = ((AbstractC0585a) i15).b(o8);
                        i11 = U4.e.q(b9, b9, X11, i11);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (r(i10, abstractC0607x)) {
                        T2 = C0596l.Q(i12, (AbstractC0593i) p0.f10902c.i(abstractC0607x, j9));
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (r(i10, abstractC0607x)) {
                        int g9 = p0.f10902c.g(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.Y(g9);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (r(i10, abstractC0607x)) {
                        int g10 = p0.f10902c.g(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.V(g10);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (r(i10, abstractC0607x)) {
                        i11 = U4.e.p(i12, 4, i11);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (r(i10, abstractC0607x)) {
                        i11 = U4.e.p(i12, 8, i11);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (r(i10, abstractC0607x)) {
                        int g11 = p0.f10902c.g(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.Y((g11 >> 31) ^ (g11 << 1));
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (r(i10, abstractC0607x)) {
                        long h11 = p0.f10902c.h(abstractC0607x, j9);
                        X10 = C0596l.X(i12);
                        Z9 = C0596l.Z((h11 >> 63) ^ (h11 << 1));
                        T2 = Z9 + X10;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (r(i10, abstractC0607x)) {
                        T2 = C0596l.U(i12, (AbstractC0585a) p0.f10902c.i(abstractC0607x, j9), o(i10));
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    T2 = e0.f(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 19:
                    T2 = e0.d(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    T2 = e0.j(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 21:
                    T2 = e0.t(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 22:
                    T2 = e0.h(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 23:
                    T2 = e0.f(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 24:
                    T2 = e0.d(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 25:
                    List u6 = u(abstractC0607x, j9);
                    Class cls2 = e0.f10854a;
                    int size = u6.size();
                    i11 += size == 0 ? 0 : (C0596l.X(i12) + 1) * size;
                    break;
                case 26:
                    T2 = e0.q(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 27:
                    T2 = e0.l(i12, u(abstractC0607x, j9), o(i10));
                    i11 += T2;
                    break;
                case 28:
                    T2 = e0.a(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 29:
                    T2 = e0.r(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 30:
                    T2 = e0.b(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 31:
                    T2 = e0.d(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 32:
                    T2 = e0.f(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 33:
                    T2 = e0.m(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 34:
                    T2 = e0.o(i12, u(abstractC0607x, j9));
                    i11 += T2;
                    break;
                case 35:
                    int g12 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g12 > 0) {
                        i11 = U4.e.q(g12, C0596l.X(i12), g12, i11);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e9 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e9 > 0) {
                        i11 = U4.e.q(e9, C0596l.X(i12), e9, i11);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k2 = e0.k((List) unsafe.getObject(abstractC0607x, j9));
                    if (k2 > 0) {
                        i11 = U4.e.q(k2, C0596l.X(i12), k2, i11);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u9 = e0.u((List) unsafe.getObject(abstractC0607x, j9));
                    if (u9 > 0) {
                        i11 = U4.e.q(u9, C0596l.X(i12), u9, i11);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i16 = e0.i((List) unsafe.getObject(abstractC0607x, j9));
                    if (i16 > 0) {
                        i11 = U4.e.q(i16, C0596l.X(i12), i16, i11);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g13 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g13 > 0) {
                        i11 = U4.e.q(g13, C0596l.X(i12), g13, i11);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e10 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e10 > 0) {
                        i11 = U4.e.q(e10, C0596l.X(i12), e10, i11);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list = (List) unsafe.getObject(abstractC0607x, j9);
                    Class cls3 = e0.f10854a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        i11 = U4.e.q(size2, C0596l.X(i12), size2, i11);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s5 = e0.s((List) unsafe.getObject(abstractC0607x, j9));
                    if (s5 > 0) {
                        i11 = U4.e.q(s5, C0596l.X(i12), s5, i11);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c3 = e0.c((List) unsafe.getObject(abstractC0607x, j9));
                    if (c3 > 0) {
                        i11 = U4.e.q(c3, C0596l.X(i12), c3, i11);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e11 = e0.e((List) unsafe.getObject(abstractC0607x, j9));
                    if (e11 > 0) {
                        i11 = U4.e.q(e11, C0596l.X(i12), e11, i11);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g14 = e0.g((List) unsafe.getObject(abstractC0607x, j9));
                    if (g14 > 0) {
                        i11 = U4.e.q(g14, C0596l.X(i12), g14, i11);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n2 = e0.n((List) unsafe.getObject(abstractC0607x, j9));
                    if (n2 > 0) {
                        i11 = U4.e.q(n2, C0596l.X(i12), n2, i11);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p9 = e0.p((List) unsafe.getObject(abstractC0607x, j9));
                    if (p9 > 0) {
                        i11 = U4.e.q(p9, C0596l.X(i12), p9, i11);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List u10 = u(abstractC0607x, j9);
                    d0 o9 = o(i10);
                    Class cls4 = e0.f10854a;
                    int size3 = u10.size();
                    if (size3 == 0) {
                        i9 = 0;
                    } else {
                        i9 = 0;
                        for (int i17 = 0; i17 < size3; i17++) {
                            i9 += C0596l.U(i12, (AbstractC0585a) u10.get(i17), o9);
                        }
                    }
                    i11 += i9;
                    break;
                case 50:
                    Object i18 = p0.f10902c.i(abstractC0607x, j9);
                    Object n5 = n(i10);
                    this.f10832n.getClass();
                    O.a(i18, n5);
                    break;
                case 51:
                    if (t(abstractC0607x, i12, i10)) {
                        i11 = U4.e.p(i12, 8, i11);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (t(abstractC0607x, i12, i10)) {
                        i11 = U4.e.p(i12, 4, i11);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (t(abstractC0607x, i12, i10)) {
                        long F5 = F(abstractC0607x, j9);
                        X6 = C0596l.X(i12);
                        Z8 = C0596l.Z(F5);
                        T2 = Z8 + X6;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (t(abstractC0607x, i12, i10)) {
                        long F8 = F(abstractC0607x, j9);
                        X6 = C0596l.X(i12);
                        Z8 = C0596l.Z(F8);
                        T2 = Z8 + X6;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (t(abstractC0607x, i12, i10)) {
                        int E8 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.V(E8);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (t(abstractC0607x, i12, i10)) {
                        T2 = C0596l.T(i12);
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (t(abstractC0607x, i12, i10)) {
                        T2 = C0596l.S(i12);
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (t(abstractC0607x, i12, i10)) {
                        i11 = U4.e.p(i12, 1, i11);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!t(abstractC0607x, i12, i10)) {
                        break;
                    } else {
                        Object i19 = p0.f10902c.i(abstractC0607x, j9);
                        if (i19 instanceof AbstractC0593i) {
                            Q8 = C0596l.Q(i12, (AbstractC0593i) i19);
                            i11 = Q8 + i11;
                            break;
                        } else {
                            X9 = C0596l.X(i12);
                            W7 = C0596l.W((String) i19);
                            Q8 = W7 + X9;
                            i11 = Q8 + i11;
                        }
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (t(abstractC0607x, i12, i10)) {
                        Object i20 = p0.f10902c.i(abstractC0607x, j9);
                        d0 o10 = o(i10);
                        Class cls5 = e0.f10854a;
                        int X12 = C0596l.X(i12);
                        int b10 = ((AbstractC0585a) i20).b(o10);
                        i11 = U4.e.q(b10, b10, X12, i11);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (t(abstractC0607x, i12, i10)) {
                        T2 = C0596l.Q(i12, (AbstractC0593i) p0.f10902c.i(abstractC0607x, j9));
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (t(abstractC0607x, i12, i10)) {
                        int E9 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.Y(E9);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (t(abstractC0607x, i12, i10)) {
                        int E10 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.V(E10);
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (t(abstractC0607x, i12, i10)) {
                        i11 = U4.e.p(i12, 4, i11);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (t(abstractC0607x, i12, i10)) {
                        i11 = U4.e.p(i12, 8, i11);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (t(abstractC0607x, i12, i10)) {
                        int E11 = E(abstractC0607x, j9);
                        X8 = C0596l.X(i12);
                        V4 = C0596l.Y((E11 >> 31) ^ (E11 << 1));
                        T2 = V4 + X8;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (t(abstractC0607x, i12, i10)) {
                        long F9 = F(abstractC0607x, j9);
                        X10 = C0596l.X(i12);
                        Z9 = C0596l.Z((F9 >> 63) ^ (F9 << 1));
                        T2 = Z9 + X10;
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (t(abstractC0607x, i12, i10)) {
                        T2 = C0596l.U(i12, (AbstractC0585a) p0.f10902c.i(abstractC0607x, j9), o(i10));
                        i11 += T2;
                        break;
                    } else {
                        break;
                    }
            }
            i10 += 3;
        }
    }

    public final boolean r(int i9, Object obj) {
        int i10 = this.f10821a[i9 + 2];
        long j9 = i10 & 1048575;
        if (j9 == 1048575) {
            int W7 = W(i9);
            long j10 = W7 & 1048575;
            switch (V(W7)) {
                case 0:
                    if (Double.doubleToRawLongBits(p0.f10902c.e(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(p0.f10902c.f(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (p0.f10902c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (p0.f10902c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (p0.f10902c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return p0.f10902c.c(obj, j10);
                case 8:
                    Object i11 = p0.f10902c.i(obj, j10);
                    if (i11 instanceof String) {
                        return !((String) i11).isEmpty();
                    }
                    if (i11 instanceof AbstractC0593i) {
                        return !AbstractC0593i.f10868b.equals(i11);
                    }
                    throw new IllegalArgumentException();
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (p0.f10902c.i(obj, j10) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC0593i.f10868b.equals(p0.f10902c.i(obj, j10));
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (p0.f10902c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (p0.f10902c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (p0.f10902c.h(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (p0.f10902c.i(obj, j10) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & p0.f10902c.g(obj, j9)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean t(Object obj, int i9, int i10) {
        return p0.f10902c.g(obj, (long) (this.f10821a[i10 + 2] & 1048575)) == i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x0064, code lost:
    
        if (r13 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        if (r13 != null) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x062c A[Catch: all -> 0x048b, TryCatch #5 {all -> 0x048b, blocks: (B:36:0x0627, B:38:0x062c, B:39:0x0631, B:158:0x047f, B:161:0x048e, B:162:0x04a7, B:163:0x04c0, B:164:0x04d9, B:165:0x04f5, B:166:0x050e, B:167:0x0523, B:168:0x053e, B:169:0x054b, B:170:0x0566, B:171:0x057f, B:172:0x0598, B:173:0x05b1, B:174:0x05ca, B:175:0x05e3, B:176:0x05fd, B:181:0x0617), top: B:35:0x0627 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0637 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0657 A[LOOP:3: B:54:0x0655->B:55:0x0657, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0661  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(h0 h0Var, Object obj, C0376l c0376l, C0600p c0600p) {
        U u6;
        int[] iArr;
        int i9;
        int i10;
        C0376l c0376l2;
        int V4;
        E4.e eVar;
        J j9;
        U u9 = this;
        h0 h0Var2 = h0Var;
        Object obj2 = obj;
        C0376l c0376l3 = c0376l;
        C0600p c0600p2 = c0600p;
        int[] iArr2 = u9.f10828h;
        int i11 = u9.f10830j;
        int i12 = u9.f10829i;
        g0 g0Var = null;
        while (true) {
            try {
                int a2 = c0376l3.a();
                int S8 = (a2 < u9.f10823c || a2 > u9.f10824d) ? -1 : u9.S(a2, 0);
                if (S8 >= 0) {
                    int W7 = u9.W(S8);
                    try {
                        V4 = V(W7);
                        eVar = (E4.e) c0376l3.f8986e;
                        j9 = u9.l;
                    } catch (C unused) {
                        u6 = u9;
                        iArr = iArr2;
                        i9 = i12;
                    }
                    switch (V4) {
                        case 0:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D8 = D(W7);
                            c0376l2.P(1);
                            Object obj3 = obj2;
                            try {
                                p0.f10902c.m(obj3, D8, eVar.p());
                                obj2 = obj3;
                                u6.Q(S8, obj2);
                            } catch (C unused2) {
                                obj2 = obj3;
                                try {
                                    h0Var.getClass();
                                    if (g0Var == null) {
                                    }
                                    if (!h0.b(g0Var, c0376l2)) {
                                    }
                                    h0Var2 = h0Var;
                                    u9 = u6;
                                    c0376l3 = c0376l2;
                                    iArr2 = iArr;
                                    i12 = i9;
                                    c0600p2 = c0600p;
                                } catch (Throwable th) {
                                    th = th;
                                    for (i10 = i9; i10 < i11; i10++) {
                                        u6.l(iArr[i10], obj2, g0Var);
                                    }
                                    if (g0Var != null) {
                                        h0Var.getClass();
                                        ((AbstractC0607x) obj2).unknownFields = g0Var;
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = obj3;
                                while (i10 < i11) {
                                }
                                if (g0Var != null) {
                                }
                                throw th;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case 1:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D9 = D(W7);
                            c0376l2.P(5);
                            p0.f10902c.n(obj2, D9, eVar.t());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 2:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D10 = D(W7);
                            c0376l2.P(0);
                            p0.o(obj2, D10, eVar.v());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 3:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D11 = D(W7);
                            c0376l2.P(0);
                            p0.o(obj2, D11, eVar.E());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 4:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D12 = D(W7);
                            c0376l2.P(0);
                            p0.n(D12, obj2, eVar.u());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 5:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D13 = D(W7);
                            c0376l2.P(1);
                            p0.o(obj2, D13, eVar.s());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 6:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D14 = D(W7);
                            c0376l2.P(5);
                            p0.n(D14, obj2, eVar.r());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 7:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D15 = D(W7);
                            c0376l2.P(0);
                            p0.f10902c.k(obj2, D15, eVar.m());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 8:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            u6.N(W7, c0376l2, obj2);
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C0600p c0600p3 = c0600p2;
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            AbstractC0585a abstractC0585a = (AbstractC0585a) u6.z(S8, obj2);
                            d0 o8 = u6.o(S8);
                            c0376l2.P(2);
                            c0376l2.e(abstractC0585a, o8, c0600p3);
                            u6.T(S8, obj2, abstractC0585a);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 10:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            p0.p(obj2, D(W7), c0376l2.i());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D16 = D(W7);
                            c0376l2.P(0);
                            p0.n(D16, obj2, eVar.D());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 12:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.P(0);
                            int q4 = eVar.q();
                            u6.m(S8);
                            p0.n(D(W7), obj2, q4);
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 13:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D17 = D(W7);
                            c0376l2.P(5);
                            p0.n(D17, obj2, eVar.w());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 14:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D18 = D(W7);
                            c0376l2.P(1);
                            p0.o(obj2, D18, eVar.x());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 15:
                            iArr = iArr2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D19 = D(W7);
                            c0376l2.P(0);
                            p0.n(D19, obj2, eVar.y());
                            u6.Q(S8, obj2);
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 16:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            long D20 = D(W7);
                            c0376l2.P(0);
                            iArr = iArr2;
                            try {
                                p0.o(obj2, D20, eVar.z());
                                u6.Q(S8, obj2);
                            } catch (C unused3) {
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            C0600p c0600p4 = c0600p2;
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            AbstractC0585a abstractC0585a2 = (AbstractC0585a) u6.z(S8, obj2);
                            d0 o9 = u6.o(S8);
                            c0376l2.P(3);
                            c0376l2.c(abstractC0585a2, o9, c0600p4);
                            u6.T(S8, obj2, abstractC0585a2);
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 18:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.m(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 19:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.v(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.z(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 21:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.N(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 22:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.x(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 23:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.t(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 24:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.r(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 25:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            c0376l2.g(j9.c(obj2, D(W7)));
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 26:
                            i9 = i12;
                            u6 = u9;
                            c0376l2 = c0376l3;
                            try {
                                u6.O(W7, c0376l2, obj2);
                                iArr = iArr2;
                            } catch (C unused4) {
                                iArr = iArr2;
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            } catch (Throwable th3) {
                                th = th3;
                                iArr = iArr2;
                                while (i10 < i11) {
                                }
                                if (g0Var != null) {
                                }
                                throw th;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case 27:
                            i9 = i12;
                            try {
                            } catch (C unused5) {
                                u6 = u9;
                                c0376l2 = c0376l3;
                                iArr = iArr2;
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            }
                            try {
                                u9.M(obj2, W7, c0376l3, u9.o(S8), c0600p);
                                c0376l2 = c0376l3;
                                u6 = u9;
                                iArr = iArr2;
                            } catch (C unused6) {
                                c0376l2 = c0376l3;
                                u6 = u9;
                                iArr = iArr2;
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case 28:
                            i9 = i12;
                            c0376l3.k(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 29:
                            i9 = i12;
                            c0376l3.L(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 30:
                            i9 = i12;
                            List c3 = j9.c(obj2, D(W7));
                            c0376l3.o(c3);
                            u9.m(S8);
                            e0.v(obj2, a2, c3, g0Var, h0Var2);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 31:
                            i9 = i12;
                            c0376l3.B(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 32:
                            i9 = i12;
                            c0376l3.D(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 33:
                            i9 = i12;
                            c0376l3.F(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 34:
                            i9 = i12;
                            c0376l3.H(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 35:
                            i9 = i12;
                            c0376l3.m(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 36:
                            i9 = i12;
                            c0376l3.v(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 37:
                            i9 = i12;
                            c0376l3.z(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 38:
                            i9 = i12;
                            c0376l3.N(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 39:
                            i9 = i12;
                            c0376l3.x(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 40:
                            i9 = i12;
                            c0376l3.t(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 41:
                            i9 = i12;
                            c0376l3.r(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 42:
                            i9 = i12;
                            c0376l3.g(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 43:
                            i9 = i12;
                            c0376l3.L(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 44:
                            i9 = i12;
                            List c9 = j9.c(obj2, D(W7));
                            c0376l3.o(c9);
                            u9.m(S8);
                            e0.v(obj2, a2, c9, g0Var, h0Var2);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 45:
                            i9 = i12;
                            c0376l3.B(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 46:
                            i9 = i12;
                            c0376l3.D(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 47:
                            i9 = i12;
                            c0376l3.F(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 48:
                            i9 = i12;
                            c0376l3.H(j9.c(obj2, D(W7)));
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 49:
                            i9 = i12;
                            try {
                                try {
                                    u9.L(obj2, D(W7), c0376l, u9.o(S8), c0600p);
                                    c0376l3 = c0376l;
                                    u6 = u9;
                                    c0376l2 = c0376l3;
                                    iArr = iArr2;
                                } catch (C unused7) {
                                    u6 = u9;
                                    c0376l2 = c0376l;
                                    iArr = iArr2;
                                    h0Var.getClass();
                                    if (g0Var == null) {
                                    }
                                    if (!h0.b(g0Var, c0376l2)) {
                                    }
                                    h0Var2 = h0Var;
                                    u9 = u6;
                                    c0376l3 = c0376l2;
                                    iArr2 = iArr;
                                    i12 = i9;
                                    c0600p2 = c0600p;
                                }
                            } catch (C unused8) {
                                c0376l2 = c0376l;
                                u6 = u9;
                                iArr = iArr2;
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case 50:
                            i9 = i12;
                            u9.w(S8, obj2, u9.n(S8));
                            throw null;
                            break;
                        case 51:
                            i9 = i12;
                            long D21 = D(W7);
                            c0376l3.P(1);
                            p0.p(obj2, D21, Double.valueOf(eVar.p()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 52:
                            i9 = i12;
                            long D22 = D(W7);
                            c0376l3.P(5);
                            p0.p(obj2, D22, Float.valueOf(eVar.t()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 53:
                            i9 = i12;
                            long D23 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D23, Long.valueOf(eVar.v()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 54:
                            i9 = i12;
                            long D24 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D24, Long.valueOf(eVar.E()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 55:
                            i9 = i12;
                            long D25 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D25, Integer.valueOf(eVar.u()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 56:
                            i9 = i12;
                            long D26 = D(W7);
                            c0376l3.P(1);
                            p0.p(obj2, D26, Long.valueOf(eVar.s()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 57:
                            i9 = i12;
                            long D27 = D(W7);
                            c0376l3.P(5);
                            p0.p(obj2, D27, Integer.valueOf(eVar.r()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 58:
                            i9 = i12;
                            long D28 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D28, Boolean.valueOf(eVar.m()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 59:
                            i9 = i12;
                            u9.N(W7, c0376l3, obj2);
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                            i9 = i12;
                            AbstractC0585a abstractC0585a3 = (AbstractC0585a) u9.A(obj2, a2, S8);
                            d0 o10 = u9.o(S8);
                            c0376l3.P(2);
                            c0376l3.e(abstractC0585a3, o10, c0600p2);
                            u9.U(obj2, a2, S8, abstractC0585a3);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 61:
                            i9 = i12;
                            p0.p(obj2, D(W7), c0376l3.i());
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 62:
                            i9 = i12;
                            long D29 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D29, Integer.valueOf(eVar.D()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 63:
                            i9 = i12;
                            c0376l3.P(0);
                            int q5 = eVar.q();
                            u9.m(S8);
                            p0.p(obj2, D(W7), Integer.valueOf(q5));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 64:
                            i9 = i12;
                            long D30 = D(W7);
                            c0376l3.P(5);
                            p0.p(obj2, D30, Integer.valueOf(eVar.w()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 65:
                            i9 = i12;
                            long D31 = D(W7);
                            c0376l3.P(1);
                            p0.p(obj2, D31, Long.valueOf(eVar.x()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 66:
                            i9 = i12;
                            long D32 = D(W7);
                            c0376l3.P(0);
                            p0.p(obj2, D32, Integer.valueOf(eVar.y()));
                            u9.R(obj2, a2, S8);
                            u6 = u9;
                            c0376l2 = c0376l3;
                            iArr = iArr2;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        case 67:
                            i9 = i12;
                            try {
                                try {
                                    long D33 = D(W7);
                                    c0376l3.P(0);
                                    p0.p(obj2, D33, Long.valueOf(eVar.z()));
                                    u9.R(obj2, a2, S8);
                                    u6 = u9;
                                    c0376l2 = c0376l3;
                                    iArr = iArr2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    u6 = u9;
                                    iArr = iArr2;
                                    while (i10 < i11) {
                                    }
                                    if (g0Var != null) {
                                    }
                                    throw th;
                                }
                            } catch (C unused9) {
                                u6 = u9;
                                c0376l2 = c0376l3;
                                iArr = iArr2;
                                h0Var.getClass();
                                if (g0Var == null) {
                                }
                                if (!h0.b(g0Var, c0376l2)) {
                                }
                                h0Var2 = h0Var;
                                u9 = u6;
                                c0376l3 = c0376l2;
                                iArr2 = iArr;
                                i12 = i9;
                                c0600p2 = c0600p;
                            }
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                            break;
                        case 68:
                            AbstractC0585a abstractC0585a4 = (AbstractC0585a) u9.A(obj2, a2, S8);
                            d0 o11 = u9.o(S8);
                            c0376l3.P(3);
                            c0376l3.c(abstractC0585a4, o11, c0600p2);
                            u9.U(obj2, a2, S8, abstractC0585a4);
                            u6 = u9;
                            iArr = iArr2;
                            i9 = i12;
                            c0376l2 = c0376l3;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                        default:
                            if (g0Var == null) {
                                try {
                                    h0Var2.getClass();
                                    g0Var = h0.a(obj2);
                                } catch (C unused10) {
                                    u6 = u9;
                                    iArr = iArr2;
                                    i9 = i12;
                                    c0376l2 = c0376l3;
                                    h0Var.getClass();
                                    if (g0Var == null) {
                                        g0Var = h0.a(obj2);
                                    }
                                    if (!h0.b(g0Var, c0376l2)) {
                                        for (int i13 = i9; i13 < i11; i13++) {
                                            u6.l(iArr[i13], obj2, g0Var);
                                        }
                                        if (g0Var != null) {
                                            ((AbstractC0607x) obj2).unknownFields = g0Var;
                                            return;
                                        }
                                        return;
                                    }
                                    h0Var2 = h0Var;
                                    u9 = u6;
                                    c0376l3 = c0376l2;
                                    iArr2 = iArr;
                                    i12 = i9;
                                    c0600p2 = c0600p;
                                }
                            }
                            h0Var2.getClass();
                            if (!h0.b(g0Var, c0376l3)) {
                                while (i12 < i11) {
                                    u9.l(iArr2[i12], obj2, g0Var);
                                    i12++;
                                }
                                break;
                            }
                            u6 = u9;
                            iArr = iArr2;
                            i9 = i12;
                            c0376l2 = c0376l3;
                            h0Var2 = h0Var;
                            u9 = u6;
                            c0376l3 = c0376l2;
                            iArr2 = iArr;
                            i12 = i9;
                            c0600p2 = c0600p;
                    }
                } else if (a2 == Integer.MAX_VALUE) {
                    while (i12 < i11) {
                        u9.l(iArr2[i12], obj2, g0Var);
                        i12++;
                    }
                    if (g0Var != null) {
                        h0Var2.getClass();
                    }
                } else {
                    h0Var2.getClass();
                    if (g0Var == null) {
                        g0Var = h0.a(obj2);
                    }
                    if (!h0.b(g0Var, c0376l3)) {
                        while (i12 < i11) {
                            u9.l(iArr2[i12], obj2, g0Var);
                            i12++;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                u6 = u9;
                iArr = iArr2;
                i9 = i12;
            }
        }
        ((AbstractC0607x) obj2).unknownFields = g0Var;
    }

    public final void w(int i9, Object obj, Object obj2) {
        long W7 = W(i9) & 1048575;
        Object i10 = p0.f10902c.i(obj, W7);
        O o8 = this.f10832n;
        if (i10 != null) {
            o8.getClass();
            if (!((N) i10).f10815a) {
                N c3 = N.f10814b.c();
                O.b(c3, i10);
                p0.p(obj, W7, c3);
                i10 = c3;
            }
        } else {
            o8.getClass();
            i10 = N.f10814b.c();
            p0.p(obj, W7, i10);
        }
        o8.getClass();
        U4.e.n(obj2);
        throw null;
    }

    public final void x(int i9, Object obj, Object obj2) {
        if (r(i9, obj2)) {
            long W7 = W(i9) & 1048575;
            Unsafe unsafe = f10820p;
            Object object = unsafe.getObject(obj2, W7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f10821a[i9] + " is present but null: " + obj2);
            }
            d0 o8 = o(i9);
            if (!r(i9, obj)) {
                if (s(object)) {
                    Object newInstance = o8.newInstance();
                    o8.a(newInstance, object);
                    unsafe.putObject(obj, W7, newInstance);
                } else {
                    unsafe.putObject(obj, W7, object);
                }
                Q(i9, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, W7);
            if (!s(object2)) {
                Object newInstance2 = o8.newInstance();
                o8.a(newInstance2, object2);
                unsafe.putObject(obj, W7, newInstance2);
                object2 = newInstance2;
            }
            o8.a(object2, object);
        }
    }

    public final void y(int i9, Object obj, Object obj2) {
        int[] iArr = this.f10821a;
        int i10 = iArr[i9];
        if (t(obj2, i10, i9)) {
            long W7 = W(i9) & 1048575;
            Unsafe unsafe = f10820p;
            Object object = unsafe.getObject(obj2, W7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i9] + " is present but null: " + obj2);
            }
            d0 o8 = o(i9);
            if (!t(obj, i10, i9)) {
                if (s(object)) {
                    Object newInstance = o8.newInstance();
                    o8.a(newInstance, object);
                    unsafe.putObject(obj, W7, newInstance);
                } else {
                    unsafe.putObject(obj, W7, object);
                }
                R(obj, i10, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, W7);
            if (!s(object2)) {
                Object newInstance2 = o8.newInstance();
                o8.a(newInstance2, object2);
                unsafe.putObject(obj, W7, newInstance2);
                object2 = newInstance2;
            }
            o8.a(object2, object);
        }
    }

    public final Object z(int i9, Object obj) {
        d0 o8 = o(i9);
        long W7 = W(i9) & 1048575;
        if (!r(i9, obj)) {
            return o8.newInstance();
        }
        Object object = f10820p.getObject(obj, W7);
        if (s(object)) {
            return object;
        }
        Object newInstance = o8.newInstance();
        if (object != null) {
            o8.a(newInstance, object);
        }
        return newInstance;
    }
}
