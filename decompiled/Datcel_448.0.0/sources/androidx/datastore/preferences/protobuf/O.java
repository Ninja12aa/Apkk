package androidx.datastore.preferences.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import e0.C0672i;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class O implements X {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f8891n = new int[0];

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f8892o = k0.i();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f8893a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f8894b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8895c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8896d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0387x f8897e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8898f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f8899g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8900h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8901i;

    /* renamed from: j, reason: collision with root package name */
    public final Q f8902j;

    /* renamed from: k, reason: collision with root package name */
    public final D f8903k;
    public final f0 l;
    public final K m;

    public O(int[] iArr, Object[] objArr, int i9, int i10, AbstractC0387x abstractC0387x, int[] iArr2, int i11, int i12, Q q4, D d4, f0 f0Var, C0381q c0381q, K k2) {
        this.f8893a = iArr;
        this.f8894b = objArr;
        this.f8895c = i9;
        this.f8896d = i10;
        this.f8898f = Objects.nonNull(abstractC0387x);
        this.f8899g = iArr2;
        this.f8900h = i11;
        this.f8901i = i12;
        this.f8902j = q4;
        this.f8903k = d4;
        this.l = f0Var;
        this.f8897e = abstractC0387x;
        this.m = k2;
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
            StringBuilder l = h.e.l("Field ", str, " for ");
            l.append(cls.getName());
            l.append(" not found. Known fields are ");
            l.append(Arrays.toString(declaredFields));
            throw new RuntimeException(l.toString());
        }
    }

    public static int K(int i9) {
        return (i9 & 267386880) >>> 20;
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0387x) {
            return ((AbstractC0387x) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static O w(W w9, Q q4, D d4, f0 f0Var, C0381q c0381q, K k2) {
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
        Field F5;
        char charAt10;
        int i35;
        int i36;
        Object obj;
        Field F8;
        Object obj2;
        Field F9;
        int i37;
        char charAt11;
        int i38;
        int i39;
        char charAt12;
        int i40;
        char charAt13;
        int i41;
        char charAt14;
        String str2 = w9.f8916b;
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
            iArr = f8891n;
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
        Unsafe unsafe = f8892o;
        Class<?> cls = w9.f8915a.getClass();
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
            Object[] objArr2 = w9.f8917c;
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
                    if (i92 == 12 && (B.j.a(w9.a(), 1) || (charAt24 & 2048) != 0)) {
                        i36 = i14 + 1;
                        objArr[((i76 / 3) * 2) + 1] = objArr2[i14];
                    }
                    int i94 = i91 * 2;
                    obj = objArr2[i94];
                    if (obj instanceof Field) {
                        F8 = F(cls, (String) obj);
                        objArr2[i94] = F8;
                    } else {
                        F8 = (Field) obj;
                    }
                    i27 = i12;
                    iArr2 = iArr4;
                    i34 = (int) unsafe.objectFieldOffset(F8);
                    int i95 = i94 + 1;
                    obj2 = objArr2[i95];
                    if (obj2 instanceof Field) {
                        F9 = F(cls, (String) obj2);
                        objArr2[i95] = F9;
                    } else {
                        F9 = (Field) obj2;
                    }
                    i32 = (int) unsafe.objectFieldOffset(F9);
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
                i34 = (int) unsafe.objectFieldOffset(F8);
                int i952 = i942 + 1;
                obj2 = objArr2[i952];
                if (obj2 instanceof Field) {
                }
                i32 = (int) unsafe.objectFieldOffset(F9);
                i30 = i93;
                str = str2;
                i33 = 0;
            } else {
                i27 = i12;
                iArr2 = iArr4;
                int i96 = i14 + 1;
                Field F10 = F(cls, (String) objArr2[i14]);
                if (i85 == 9 || i85 == 17) {
                    i28 = i96;
                    objArr[((i76 / 3) * 2) + 1] = F10.getType();
                } else {
                    if (i85 == 27 || i85 == 49) {
                        i14 += 2;
                        objArr[((i76 / 3) * 2) + 1] = objArr2[i96];
                    } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                        i28 = i96;
                        if (w9.a() == 1 || (charAt24 & 2048) != 0) {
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(F10);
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
                            F5 = (Field) obj3;
                        } else {
                            F5 = F(cls, (String) obj3);
                            objArr2[i103] = F5;
                        }
                        str = str2;
                        int i104 = charAt26;
                        i29 = (int) unsafe.objectFieldOffset(F5);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(F10);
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
        return new O(iArr4, objArr, i10, i13, w9.f8915a, iArr, i15, i72, q4, d4, f0Var, c0381q, k2);
    }

    public static long x(int i9) {
        return i9 & 1048575;
    }

    public static int y(Object obj, long j9) {
        return ((Integer) k0.f8977c.h(obj, j9)).intValue();
    }

    public static long z(Object obj, long j9) {
        return ((Long) k0.f8977c.h(obj, j9)).longValue();
    }

    public final int A(int i9) {
        if (i9 >= this.f8895c && i9 <= this.f8896d) {
            int[] iArr = this.f8893a;
            int length = (iArr.length / 3) - 1;
            int i10 = 0;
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
        }
        return -1;
    }

    public final void B(Object obj, long j9, C0376l c0376l, X x8, C0380p c0380p) {
        int C8;
        this.f8903k.getClass();
        InterfaceC0388y a2 = D.a(obj, j9);
        int i9 = c0376l.f8983b;
        if ((i9 & 7) != 3) {
            throw B.b();
        }
        do {
            AbstractC0387x newInstance = x8.newInstance();
            c0376l.b(newInstance, x8, c0380p);
            x8.b(newInstance);
            ((V) a2).add(newInstance);
            E4.e eVar = (E4.e) c0376l.f8986e;
            if (eVar.g() || c0376l.f8985d != 0) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == i9);
        c0376l.f8985d = C8;
    }

    public final void C(Object obj, int i9, C0376l c0376l, X x8, C0380p c0380p) {
        int C8;
        this.f8903k.getClass();
        InterfaceC0388y a2 = D.a(obj, i9 & 1048575);
        int i10 = c0376l.f8983b;
        if ((i10 & 7) != 2) {
            throw B.b();
        }
        do {
            AbstractC0387x newInstance = x8.newInstance();
            c0376l.d(newInstance, x8, c0380p);
            x8.b(newInstance);
            ((V) a2).add(newInstance);
            E4.e eVar = (E4.e) c0376l.f8986e;
            if (eVar.g() || c0376l.f8985d != 0) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == i10);
        c0376l.f8985d = C8;
    }

    public final void D(int i9, C0376l c0376l, Object obj) {
        if ((536870912 & i9) != 0) {
            c0376l.P(2);
            k0.o(obj, i9 & 1048575, ((E4.e) c0376l.f8986e).B());
        } else if (!this.f8898f) {
            k0.o(obj, i9 & 1048575, c0376l.h());
        } else {
            c0376l.P(2);
            k0.o(obj, i9 & 1048575, ((E4.e) c0376l.f8986e).A());
        }
    }

    public final void E(int i9, C0376l c0376l, Object obj) {
        boolean z8 = (536870912 & i9) != 0;
        D d4 = this.f8903k;
        if (z8) {
            d4.getClass();
            c0376l.I(D.a(obj, i9 & 1048575), true);
        } else {
            d4.getClass();
            c0376l.I(D.a(obj, i9 & 1048575), false);
        }
    }

    public final void G(int i9, Object obj) {
        int i10 = this.f8893a[i9 + 2];
        long j9 = 1048575 & i10;
        if (j9 == 1048575) {
            return;
        }
        k0.m(j9, obj, (1 << (i10 >>> 20)) | k0.f8977c.f(obj, j9));
    }

    public final void H(Object obj, int i9, int i10) {
        k0.m(this.f8893a[i10 + 2] & 1048575, obj, i9);
    }

    public final void I(Object obj, int i9, AbstractC0365a abstractC0365a) {
        f8892o.putObject(obj, L(i9) & 1048575, abstractC0365a);
        G(i9, obj);
    }

    public final void J(Object obj, int i9, int i10, AbstractC0365a abstractC0365a) {
        f8892o.putObject(obj, L(i10) & 1048575, abstractC0365a);
        H(obj, i9, i10);
    }

    public final int L(int i9) {
        return this.f8893a[i9 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M(Object obj, G g2) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        O o8 = this;
        int i15 = 2;
        int[] iArr = o8.f8893a;
        int length = iArr.length;
        Unsafe unsafe = f8892o;
        int i16 = 1048575;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            int L8 = o8.L(i18);
            int i20 = iArr[i18];
            int K8 = K(L8);
            if (K8 <= 17) {
                int i21 = iArr[i18 + 2];
                i9 = 1;
                int i22 = i21 & i16;
                if (i22 != i17) {
                    i19 = i22 == i16 ? 0 : unsafe.getInt(obj, i22);
                    i17 = i22;
                }
                i10 = L8;
                i11 = 1 << (i21 >>> 20);
            } else {
                i9 = 1;
                i10 = L8;
                i11 = 0;
            }
            int i23 = i15;
            long j9 = i10 & i16;
            switch (K8) {
                case 0:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        double d4 = k0.f8977c.d(obj, j9);
                        C0378n c0378n = (C0378n) g2.f8881a;
                        c0378n.getClass();
                        c0378n.X(i20, Double.doubleToRawLongBits(d4));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        float e9 = k0.f8977c.e(obj, j9);
                        C0378n c0378n2 = (C0378n) g2.f8881a;
                        c0378n2.getClass();
                        c0378n2.V(i20, Float.floatToRawIntBits(e9));
                    }
                    o8 = this;
                    break;
                case 2:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).h0(i20, unsafe.getLong(obj, j9));
                    }
                    o8 = this;
                    break;
                case 3:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).h0(i20, unsafe.getLong(obj, j9));
                    }
                    o8 = this;
                    break;
                case 4:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).Z(i20, unsafe.getInt(obj, j9));
                    }
                    o8 = this;
                    break;
                case 5:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).X(i20, unsafe.getLong(obj, j9));
                    }
                    o8 = this;
                    break;
                case 6:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).V(i20, unsafe.getInt(obj, j9));
                    }
                    o8 = this;
                    break;
                case 7:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).S(i20, k0.f8977c.c(obj, j9));
                    }
                    o8 = this;
                    break;
                case 8:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        Object object = unsafe.getObject(obj, j9);
                        if (object instanceof String) {
                            ((C0378n) g2.f8881a).c0(i20, (String) object);
                        } else {
                            ((C0378n) g2.f8881a).T(i20, (AbstractC0373i) object);
                        }
                    }
                    o8 = this;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).b0(i20, (AbstractC0365a) unsafe.getObject(obj, j9), o8.l(i18));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).T(i20, (AbstractC0373i) unsafe.getObject(obj, j9));
                    }
                    o8 = this;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).f0(i20, unsafe.getInt(obj, j9));
                    }
                    o8 = this;
                    break;
                case 12:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).Z(i20, unsafe.getInt(obj, j9));
                    }
                    o8 = this;
                    break;
                case 13:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).V(i20, unsafe.getInt(obj, j9));
                    }
                    o8 = this;
                    break;
                case 14:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        ((C0378n) g2.f8881a).X(i20, unsafe.getLong(obj, j9));
                    }
                    o8 = this;
                    break;
                case 15:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        int i24 = unsafe.getInt(obj, j9);
                        ((C0378n) g2.f8881a).f0(i20, (i24 >> 31) ^ (i24 << 1));
                        o8 = this;
                        break;
                    }
                    o8 = this;
                case 16:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        long j10 = unsafe.getLong(obj, j9);
                        ((C0378n) g2.f8881a).h0(i20, (j10 >> 63) ^ (j10 << 1));
                    }
                    o8 = this;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (o8.n(obj, i18, i17, i19, i11)) {
                        g2.a(i20, unsafe.getObject(obj, j9), o8.l(i18));
                    }
                    break;
                case 18:
                    i12 = i17;
                    Y.n(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 19:
                    i12 = i17;
                    Y.r(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    i12 = i17;
                    Y.t(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 21:
                    i12 = i17;
                    Y.z(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 22:
                    i12 = i17;
                    Y.s(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 23:
                    i12 = i17;
                    Y.q(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 24:
                    i12 = i17;
                    Y.p(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 25:
                    i12 = i17;
                    Y.m(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 26:
                    i13 = i17;
                    int i25 = iArr[i18];
                    List list = (List) unsafe.getObject(obj, j9);
                    Class cls = Y.f8919a;
                    if (list != null && !list.isEmpty()) {
                        g2.getClass();
                        for (int i26 = 0; i26 < list.size(); i26++) {
                            ((C0378n) g2.f8881a).c0(i25, (String) list.get(i26));
                        }
                    }
                    i17 = i13;
                    break;
                case 27:
                    i13 = i17;
                    int i27 = iArr[i18];
                    List list2 = (List) unsafe.getObject(obj, j9);
                    X l = o8.l(i18);
                    Class cls2 = Y.f8919a;
                    if (list2 != null && !list2.isEmpty()) {
                        g2.getClass();
                        for (int i28 = 0; i28 < list2.size(); i28++) {
                            ((C0378n) g2.f8881a).b0(i27, (AbstractC0365a) list2.get(i28), l);
                        }
                    }
                    i17 = i13;
                    break;
                case 28:
                    i13 = i17;
                    int i29 = iArr[i18];
                    List list3 = (List) unsafe.getObject(obj, j9);
                    Class cls3 = Y.f8919a;
                    if (list3 != null && !list3.isEmpty()) {
                        g2.getClass();
                        for (int i30 = 0; i30 < list3.size(); i30++) {
                            ((C0378n) g2.f8881a).T(i29, (AbstractC0373i) list3.get(i30));
                        }
                    }
                    i17 = i13;
                    break;
                case 29:
                    i12 = i17;
                    Y.y(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 30:
                    i12 = i17;
                    Y.o(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 31:
                    i12 = i17;
                    Y.u(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 32:
                    i12 = i17;
                    Y.v(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 33:
                    i12 = i17;
                    Y.w(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 34:
                    i12 = i17;
                    Y.x(iArr[i18], (List) unsafe.getObject(obj, j9), g2, false);
                    i17 = i12;
                    break;
                case 35:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.n(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 36:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.r(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 37:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.t(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 38:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.z(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 39:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.s(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 40:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.q(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 41:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.p(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 42:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.m(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 43:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.y(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 44:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.o(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 45:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.u(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 46:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.v(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 47:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.w(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 48:
                    i14 = i17;
                    z8 = i9 == true ? 1 : 0;
                    Y.x(iArr[i18], (List) unsafe.getObject(obj, j9), g2, z8);
                    i17 = i14;
                    break;
                case 49:
                    i14 = i17;
                    int i31 = iArr[i18];
                    List list4 = (List) unsafe.getObject(obj, j9);
                    X l8 = o8.l(i18);
                    Class cls4 = Y.f8919a;
                    if (list4 != null && !list4.isEmpty()) {
                        g2.getClass();
                        for (int i32 = 0; i32 < list4.size(); i32++) {
                            g2.a(i31, list4.get(i32), l8);
                        }
                    }
                    z8 = true;
                    i17 = i14;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j9);
                    if (object2 != null) {
                        Object obj2 = o8.f8894b[(i18 / 3) * i23];
                        o8.m.getClass();
                        H h9 = ((I) obj2).f8885a;
                        C0378n c0378n3 = (C0378n) g2.f8881a;
                        c0378n3.getClass();
                        for (Map.Entry entry : ((J) object2).entrySet()) {
                            c0378n3.e0(i20, i23);
                            c0378n3.g0(I.a(h9, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0382s.b(c0378n3, h9.f8882a, i9, key);
                            i23 = 2;
                            C0382s.b(c0378n3, h9.f8883b, 2, value);
                            i17 = i17;
                            i9 = 1;
                        }
                    }
                    i13 = i17;
                    i17 = i13;
                    break;
                case 51:
                    if (o8.p(obj, i20, i18)) {
                        double doubleValue = ((Double) k0.f8977c.h(obj, j9)).doubleValue();
                        C0378n c0378n4 = (C0378n) g2.f8881a;
                        c0378n4.getClass();
                        c0378n4.X(i20, Double.doubleToRawLongBits(doubleValue));
                    }
                    break;
                case 52:
                    if (o8.p(obj, i20, i18)) {
                        float floatValue = ((Float) k0.f8977c.h(obj, j9)).floatValue();
                        C0378n c0378n5 = (C0378n) g2.f8881a;
                        c0378n5.getClass();
                        c0378n5.V(i20, Float.floatToRawIntBits(floatValue));
                    }
                    break;
                case 53:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).h0(i20, z(obj, j9));
                    }
                    break;
                case 54:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).h0(i20, z(obj, j9));
                    }
                    break;
                case 55:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).Z(i20, y(obj, j9));
                    }
                    break;
                case 56:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).X(i20, z(obj, j9));
                    }
                    break;
                case 57:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).V(i20, y(obj, j9));
                    }
                    break;
                case 58:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).S(i20, ((Boolean) k0.f8977c.h(obj, j9)).booleanValue());
                    }
                    break;
                case 59:
                    if (o8.p(obj, i20, i18)) {
                        Object object3 = unsafe.getObject(obj, j9);
                        if (object3 instanceof String) {
                            ((C0378n) g2.f8881a).c0(i20, (String) object3);
                        } else {
                            ((C0378n) g2.f8881a).T(i20, (AbstractC0373i) object3);
                        }
                    }
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).b0(i20, (AbstractC0365a) unsafe.getObject(obj, j9), o8.l(i18));
                    }
                    break;
                case 61:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).T(i20, (AbstractC0373i) unsafe.getObject(obj, j9));
                    }
                    break;
                case 62:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).f0(i20, y(obj, j9));
                    }
                    break;
                case 63:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).Z(i20, y(obj, j9));
                    }
                    break;
                case 64:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).V(i20, y(obj, j9));
                    }
                    break;
                case 65:
                    if (o8.p(obj, i20, i18)) {
                        ((C0378n) g2.f8881a).X(i20, z(obj, j9));
                    }
                    break;
                case 66:
                    if (o8.p(obj, i20, i18)) {
                        int y8 = y(obj, j9);
                        ((C0378n) g2.f8881a).f0(i20, (y8 >> 31) ^ (y8 << 1));
                    }
                    break;
                case 67:
                    if (o8.p(obj, i20, i18)) {
                        long z9 = z(obj, j9);
                        ((C0378n) g2.f8881a).h0(i20, (z9 << (i9 == true ? 1L : 0L)) ^ (z9 >> 63));
                    }
                    break;
                case 68:
                    if (o8.p(obj, i20, i18)) {
                        g2.a(i20, unsafe.getObject(obj, j9), o8.l(i18));
                    }
                    break;
            }
            i18 += 3;
            i15 = i23;
            i16 = 1048575;
        }
        o8.l.getClass();
        ((AbstractC0387x) obj).unknownFields.d(g2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.X
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!o(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i9 = 0;
        while (true) {
            int[] iArr = this.f8893a;
            if (i9 >= iArr.length) {
                Y.k(this.l, obj, obj2);
                return;
            }
            int L8 = L(i9);
            long j9 = 1048575 & L8;
            int i10 = iArr[i9];
            switch (K(L8)) {
                case 0:
                    if (m(i9, obj2)) {
                        j0 j0Var = k0.f8977c;
                        obj3 = obj;
                        j0Var.l(obj3, j9, j0Var.d(obj2, j9));
                        G(i9, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m(i9, obj2)) {
                        j0 j0Var2 = k0.f8977c;
                        j0Var2.m(obj, j9, j0Var2.e(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m(i9, obj2)) {
                        k0.n(obj, j9, k0.f8977c.g(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m(i9, obj2)) {
                        k0.n(obj, j9, k0.f8977c.g(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m(i9, obj2)) {
                        k0.n(obj, j9, k0.f8977c.g(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m(i9, obj2)) {
                        j0 j0Var3 = k0.f8977c;
                        j0Var3.j(obj, j9, j0Var3.c(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m(i9, obj2)) {
                        k0.o(obj, j9, k0.f8977c.h(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    s(i9, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m(i9, obj2)) {
                        k0.o(obj, j9, k0.f8977c.h(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m(i9, obj2)) {
                        k0.n(obj, j9, k0.f8977c.g(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m(i9, obj2)) {
                        k0.m(j9, obj, k0.f8977c.f(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m(i9, obj2)) {
                        k0.n(obj, j9, k0.f8977c.g(obj2, j9));
                        G(i9, obj);
                    }
                    obj3 = obj;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    s(i9, obj, obj2);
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
                    this.f8903k.getClass();
                    j0 j0Var4 = k0.f8977c;
                    InterfaceC0388y interfaceC0388y = (InterfaceC0388y) j0Var4.h(obj, j9);
                    InterfaceC0388y interfaceC0388y2 = (InterfaceC0388y) j0Var4.h(obj2, j9);
                    V v9 = (V) interfaceC0388y;
                    int i11 = v9.f8914c;
                    int i12 = ((V) interfaceC0388y2).f8914c;
                    if (i11 > 0 && i12 > 0) {
                        if (!((AbstractC0366b) interfaceC0388y).f8931a) {
                            interfaceC0388y = v9.v(i12 + i11);
                        }
                        ((AbstractC0366b) interfaceC0388y).addAll(interfaceC0388y2);
                    }
                    if (i11 > 0) {
                        interfaceC0388y2 = interfaceC0388y;
                    }
                    k0.o(obj, j9, interfaceC0388y2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = Y.f8919a;
                    j0 j0Var5 = k0.f8977c;
                    Object h9 = j0Var5.h(obj, j9);
                    Object h10 = j0Var5.h(obj2, j9);
                    this.m.getClass();
                    k0.o(obj, j9, K.a(h9, h10));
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
                    if (p(obj2, i10, i9)) {
                        k0.o(obj, j9, k0.f8977c.h(obj2, j9));
                        H(obj, i10, i9);
                    }
                    obj3 = obj;
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    t(i9, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (p(obj2, i10, i9)) {
                        k0.o(obj, j9, k0.f8977c.h(obj2, j9));
                        H(obj, i10, i9);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i9, obj, obj2);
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

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object obj) {
        if (o(obj)) {
            if (obj instanceof AbstractC0387x) {
                AbstractC0387x abstractC0387x = (AbstractC0387x) obj;
                abstractC0387x.k(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                abstractC0387x.memoizedHashCode = 0;
                abstractC0387x.h();
            }
            int[] iArr = this.f8893a;
            int length = iArr.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int L8 = L(i9);
                long j9 = 1048575 & L8;
                int K8 = K(L8);
                if (K8 != 9) {
                    if (K8 != 60 && K8 != 68) {
                        switch (K8) {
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
                                this.f8903k.getClass();
                                AbstractC0366b abstractC0366b = (AbstractC0366b) ((InterfaceC0388y) k0.f8977c.h(obj, j9));
                                if (abstractC0366b.f8931a) {
                                    abstractC0366b.f8931a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = f8892o;
                                Object object = unsafe.getObject(obj, j9);
                                if (object != null) {
                                    this.m.getClass();
                                    ((J) object).f8887a = false;
                                    unsafe.putObject(obj, j9, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (p(obj, iArr[i9], i9)) {
                        l(i9).b(f8892o.getObject(obj, j9));
                    }
                }
                if (m(i9, obj)) {
                    l(i9).b(f8892o.getObject(obj, j9));
                }
            }
            this.l.getClass();
            e0 e0Var = ((AbstractC0387x) obj).unknownFields;
            if (e0Var.f8951e) {
                e0Var.f8951e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean c(Object obj) {
        int i9;
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f8900h) {
            int i15 = this.f8899g[i14];
            int[] iArr = this.f8893a;
            int i16 = iArr[i15];
            int L8 = L(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f8892o.getInt(obj, i18);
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
            if ((268435456 & L8) == 0 || n(obj, i10, i9, i11, i19)) {
                int K8 = K(L8);
                if (K8 == 9 || K8 == 17) {
                    if (n(obj, i10, i9, i11, i19)) {
                        if (!l(i10).c(k0.f8977c.h(obj, L8 & 1048575))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i9;
                    i13 = i11;
                } else {
                    if (K8 != 27) {
                        if (K8 == 60 || K8 == 68) {
                            if (p(obj, i16, i10)) {
                                if (!l(i10).c(k0.f8977c.h(obj, L8 & 1048575))) {
                                }
                            } else {
                                continue;
                            }
                            i14++;
                            i12 = i9;
                            i13 = i11;
                        } else if (K8 != 49) {
                            if (K8 != 50) {
                                continue;
                            } else {
                                Object h9 = k0.f8977c.h(obj, L8 & 1048575);
                                this.m.getClass();
                                J j9 = (J) h9;
                                if (j9.isEmpty()) {
                                    continue;
                                } else {
                                    if (((I) this.f8894b[(i10 / 3) * 2]).f8885a.f8883b.f9008a != t0.MESSAGE) {
                                        continue;
                                    } else {
                                        X x8 = null;
                                        for (Object obj2 : j9.values()) {
                                            if (x8 == null) {
                                                x8 = U.f8909c.a(obj2.getClass());
                                            }
                                            if (!x8.c(obj2)) {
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
                    List list = (List) k0.f8977c.h(obj, L8 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        X l = l(i10);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (l.c(list.get(i21))) {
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

    @Override // androidx.datastore.preferences.protobuf.X
    public final void d(Object obj, G g2) {
        g2.getClass();
        M(obj, g2);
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
    @Override // androidx.datastore.preferences.protobuf.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(AbstractC0387x abstractC0387x) {
        int i9;
        int b9;
        int i10;
        int[] iArr = this.f8893a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int L8 = L(i12);
            int i13 = iArr[i12];
            long j9 = 1048575 & L8;
            int i14 = 1237;
            int i15 = 37;
            switch (K(L8)) {
                case 0:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(Double.doubleToLongBits(k0.f8977c.d(abstractC0387x, j9)));
                    i11 = b9 + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    b9 = Float.floatToIntBits(k0.f8977c.e(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(k0.f8977c.g(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(k0.f8977c.g(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case 4:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 5:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(k0.f8977c.g(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case 6:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean c3 = k0.f8977c.c(abstractC0387x, j9);
                    Charset charset = AbstractC0389z.f9030a;
                    break;
                case 8:
                    i9 = i11 * 53;
                    b9 = ((String) k0.f8977c.h(abstractC0387x, j9)).hashCode();
                    i11 = b9 + i9;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object h9 = k0.f8977c.h(abstractC0387x, j9);
                    if (h9 != null) {
                        i15 = h9.hashCode();
                    }
                    i11 = (i11 * 53) + i15;
                    break;
                case 10:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 12:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 13:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 14:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(k0.f8977c.g(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case 15:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.f(abstractC0387x, j9);
                    i11 = b9 + i9;
                    break;
                case 16:
                    i9 = i11 * 53;
                    b9 = AbstractC0389z.b(k0.f8977c.g(abstractC0387x, j9));
                    i11 = b9 + i9;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    Object h10 = k0.f8977c.h(abstractC0387x, j9);
                    if (h10 != null) {
                        i15 = h10.hashCode();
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
                    b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                    i11 = b9 + i9;
                    break;
                case 51:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(Double.doubleToLongBits(((Double) k0.f8977c.h(abstractC0387x, j9)).doubleValue()));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = Float.floatToIntBits(((Float) k0.f8977c.h(abstractC0387x, j9)).floatValue());
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(z(abstractC0387x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(z(abstractC0387x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(z(abstractC0387x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (p(abstractC0387x, i13, i12)) {
                        i10 = i11 * 53;
                        boolean booleanValue = ((Boolean) k0.f8977c.h(abstractC0387x, j9)).booleanValue();
                        Charset charset2 = AbstractC0389z.f9030a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = ((String) k0.f8977c.h(abstractC0387x, j9)).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(z(abstractC0387x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = y(abstractC0387x, j9);
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = AbstractC0389z.b(z(abstractC0387x, j9));
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (p(abstractC0387x, i13, i12)) {
                        i9 = i11 * 53;
                        b9 = k0.f8977c.h(abstractC0387x, j9).hashCode();
                        i11 = b9 + i9;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return abstractC0387x.unknownFields.hashCode() + (i11 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.Y.l(r5.h(r12, r7), r5.h(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.Y.l(r5.h(r12, r7), r5.h(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.Y.l(r5.h(r12, r7), r5.h(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.Y.l(r5.h(r12, r7), r5.h(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r12, r7) == r5.c(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.f(r12, r7) == r5.f(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.e(r12, r7)) == java.lang.Float.floatToIntBits(r5.e(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.d(r12, r7)) == java.lang.Double.doubleToLongBits(r5.d(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.Y.l(r9.h(r12, r7), r9.h(r13, r7)) != false) goto L105;
     */
    @Override // androidx.datastore.preferences.protobuf.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(AbstractC0387x abstractC0387x, AbstractC0387x abstractC0387x2) {
        int[] iArr = this.f8893a;
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            boolean z8 = true;
            if (i9 < length) {
                int L8 = L(i9);
                long j9 = L8 & 1048575;
                switch (K(L8)) {
                    case 0:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 1:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var2 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 2:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var3 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 3:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var4 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 4:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var5 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 5:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var6 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 6:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var7 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 7:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var8 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 8:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var9 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var10 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 10:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var11 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var12 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 12:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var13 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 13:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var14 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 14:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var15 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 15:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var16 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 16:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var17 = k0.f8977c;
                            break;
                        }
                        z8 = false;
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (i(abstractC0387x, abstractC0387x2, i9)) {
                            j0 j0Var18 = k0.f8977c;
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
                        j0 j0Var19 = k0.f8977c;
                        z8 = Y.l(j0Var19.h(abstractC0387x, j9), j0Var19.h(abstractC0387x2, j9));
                        break;
                    case 50:
                        j0 j0Var20 = k0.f8977c;
                        z8 = Y.l(j0Var20.h(abstractC0387x, j9), j0Var20.h(abstractC0387x2, j9));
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
                        j0 j0Var21 = k0.f8977c;
                        if (j0Var21.f(abstractC0387x, j10) == j0Var21.f(abstractC0387x2, j10)) {
                            break;
                        }
                        z8 = false;
                        break;
                }
                if (z8) {
                    i9 += 3;
                }
            } else {
                this.l.getClass();
                if (abstractC0387x.unknownFields.equals(abstractC0387x2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void g(Object obj, C0376l c0376l, C0380p c0380p) {
        c0380p.getClass();
        if (o(obj)) {
            q(this.l, obj, c0376l, c0380p);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.X
    public final int h(AbstractC0387x abstractC0387x) {
        int i9;
        int i10;
        int L8;
        int L9;
        int L10;
        int N8;
        int L11;
        int N9;
        int L12;
        int L13;
        int J8;
        int L14;
        int size;
        int i11;
        int L15;
        int L16;
        int size2;
        int L17;
        int M8;
        int i12;
        int L18;
        int L19;
        int L20;
        int N10;
        int L21;
        int N11;
        int L22;
        int M9;
        O o8 = this;
        AbstractC0387x abstractC0387x2 = abstractC0387x;
        int i13 = 1;
        Unsafe unsafe = f8892o;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (true) {
            int[] iArr = o8.f8893a;
            if (i14 >= iArr.length) {
                o8.l.getClass();
                return abstractC0387x2.unknownFields.b() + i16;
            }
            int L23 = o8.L(i14);
            int K8 = K(L23);
            int i18 = iArr[i14];
            int i19 = iArr[i14 + 2];
            int i20 = i19 & 1048575;
            if (K8 <= 17) {
                if (i20 != i17) {
                    i15 = i20 == 1048575 ? 0 : unsafe.getInt(abstractC0387x2, i20);
                    i17 = i20;
                }
                i9 = i13 << (i19 >>> 20);
            } else {
                i9 = 0;
            }
            long j9 = L23 & 1048575;
            if (K8 >= EnumC0383t.f9010b.f9014a) {
                int i21 = EnumC0383t.f9011c.f9014a;
            }
            switch (K8) {
                case 0:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L8 = C0378n.L(i18) + 8;
                        i16 += L8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L9 = C0378n.L(i18);
                        L13 = L9 + 4;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 2:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        long j10 = unsafe.getLong(abstractC0387x2, j9);
                        L10 = C0378n.L(i18);
                        N8 = C0378n.N(j10);
                        i16 += N8 + L10;
                    }
                    o8 = this;
                    break;
                case 3:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        long j11 = unsafe.getLong(abstractC0387x2, j9);
                        L10 = C0378n.L(i18);
                        N8 = C0378n.N(j11);
                        i16 += N8 + L10;
                    }
                    o8 = this;
                    break;
                case 4:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        int i22 = unsafe.getInt(abstractC0387x2, j9);
                        L11 = C0378n.L(i18);
                        N9 = C0378n.N(i22);
                        J8 = N9 + L11;
                        i16 += J8;
                    }
                    o8 = this;
                    break;
                case 5:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L12 = C0378n.L(i18);
                        L13 = L12 + 8;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 6:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L9 = C0378n.L(i18);
                        L13 = L9 + 4;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 7:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L13 = C0378n.L(i18) + 1;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 8:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        Object object = unsafe.getObject(abstractC0387x2, j9);
                        i16 = (object instanceof AbstractC0373i ? C0378n.J(i18, (AbstractC0373i) object) : C0378n.K((String) object) + C0378n.L(i18)) + i16;
                    }
                    o8 = this;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        Object object2 = unsafe.getObject(abstractC0387x2, j9);
                        X l = o8.l(i14);
                        Class cls = Y.f8919a;
                        int L24 = C0378n.L(i18);
                        int a2 = ((AbstractC0365a) object2).a(l);
                        i16 += C0378n.M(a2) + a2 + L24;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        J8 = C0378n.J(i18, (AbstractC0373i) unsafe.getObject(abstractC0387x2, j9));
                        i16 += J8;
                    }
                    o8 = this;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        int i23 = unsafe.getInt(abstractC0387x2, j9);
                        L11 = C0378n.L(i18);
                        N9 = C0378n.M(i23);
                        J8 = N9 + L11;
                        i16 += J8;
                    }
                    o8 = this;
                    break;
                case 12:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        int i24 = unsafe.getInt(abstractC0387x2, j9);
                        L11 = C0378n.L(i18);
                        N9 = C0378n.N(i24);
                        J8 = N9 + L11;
                        i16 += J8;
                    }
                    o8 = this;
                    break;
                case 13:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L9 = C0378n.L(i18);
                        L13 = L9 + 4;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 14:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L12 = C0378n.L(i18);
                        L13 = L12 + 8;
                        i16 += L13;
                    }
                    o8 = this;
                    abstractC0387x2 = abstractC0387x;
                    break;
                case 15:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        int i25 = unsafe.getInt(abstractC0387x2, j9);
                        L11 = C0378n.L(i18);
                        N9 = C0378n.M((i25 >> 31) ^ (i25 << 1));
                        J8 = N9 + L11;
                        i16 += J8;
                    }
                    o8 = this;
                    break;
                case 16:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        long j12 = unsafe.getLong(abstractC0387x2, j9);
                        L10 = C0378n.L(i18);
                        N8 = C0378n.N((j12 >> 63) ^ (j12 << i10));
                        i16 += N8 + L10;
                    }
                    o8 = this;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    i10 = i13;
                    if (o8.n(abstractC0387x2, i14, i17, i15, i9)) {
                        L8 = ((AbstractC0365a) unsafe.getObject(abstractC0387x2, j9)).a(o8.l(i14)) + (C0378n.L(i18) * 2);
                        i16 += L8;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i10 = i13;
                    L8 = Y.c(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case 19:
                    i10 = i13;
                    L8 = Y.b(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    i10 = i13;
                    List list = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls2 = Y.f8919a;
                    if (list.size() != 0) {
                        L14 = (C0378n.L(i18) * list.size()) + Y.e(list);
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 21:
                    i10 = i13;
                    List list2 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls3 = Y.f8919a;
                    size = list2.size();
                    if (size != 0) {
                        i11 = Y.i(list2);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 22:
                    i10 = i13;
                    List list3 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls4 = Y.f8919a;
                    size = list3.size();
                    if (size != 0) {
                        i11 = Y.d(list3);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 23:
                    i10 = i13;
                    L8 = Y.c(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case 24:
                    i10 = i13;
                    L8 = Y.b(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case 25:
                    i10 = i13;
                    List list4 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls5 = Y.f8919a;
                    int size3 = list4.size();
                    i16 += size3 == 0 ? 0 : (C0378n.L(i18) + 1) * size3;
                    break;
                case 26:
                    i10 = i13;
                    List list5 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls6 = Y.f8919a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        L14 = C0378n.L(i18) * size4;
                        for (int i26 = 0; i26 < size4; i26++) {
                            Object obj = list5.get(i26);
                            if (obj instanceof AbstractC0373i) {
                                int size5 = ((AbstractC0373i) obj).size();
                                L14 = C0378n.M(size5) + size5 + L14;
                            } else {
                                L14 = C0378n.K((String) obj) + L14;
                            }
                        }
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 27:
                    i10 = i13;
                    List list6 = (List) unsafe.getObject(abstractC0387x2, j9);
                    X l8 = o8.l(i14);
                    Class cls7 = Y.f8919a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        L16 = 0;
                    } else {
                        L16 = C0378n.L(i18) * size6;
                        for (int i27 = 0; i27 < size6; i27++) {
                            int a4 = ((AbstractC0365a) list6.get(i27)).a(l8);
                            L16 += C0378n.M(a4) + a4;
                        }
                    }
                    i16 += L16;
                    break;
                case 28:
                    i10 = i13;
                    List list7 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls8 = Y.f8919a;
                    int size7 = list7.size();
                    if (size7 != 0) {
                        L14 = C0378n.L(i18) * size7;
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int size8 = ((AbstractC0373i) list7.get(i28)).size();
                            L14 += C0378n.M(size8) + size8;
                        }
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 29:
                    i10 = i13;
                    List list8 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls9 = Y.f8919a;
                    size = list8.size();
                    if (size != 0) {
                        i11 = Y.h(list8);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 30:
                    i10 = i13;
                    List list9 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls10 = Y.f8919a;
                    size = list9.size();
                    if (size != 0) {
                        i11 = Y.a(list9);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 31:
                    i10 = i13;
                    L8 = Y.b(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case 32:
                    i10 = i13;
                    L8 = Y.c(i18, (List) unsafe.getObject(abstractC0387x2, j9));
                    i16 += L8;
                    break;
                case 33:
                    i10 = i13;
                    List list10 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls11 = Y.f8919a;
                    size = list10.size();
                    if (size != 0) {
                        i11 = Y.f(list10);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 34:
                    i10 = i13;
                    List list11 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls12 = Y.f8919a;
                    size = list11.size();
                    if (size != 0) {
                        i11 = Y.g(list11);
                        L15 = C0378n.L(i18);
                        L14 = (L15 * size) + i11;
                        i16 += L14;
                        break;
                    }
                    L14 = 0;
                    i16 += L14;
                case 35:
                    i10 = i13;
                    List list12 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls13 = Y.f8919a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    i10 = i13;
                    List list13 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls14 = Y.f8919a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i10 = i13;
                    size2 = Y.e((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i10 = i13;
                    size2 = Y.i((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i10 = i13;
                    size2 = Y.d((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i10 = i13;
                    List list14 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls15 = Y.f8919a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i10 = i13;
                    List list15 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls16 = Y.f8919a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i10 = i13;
                    List list16 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls17 = Y.f8919a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i10 = i13;
                    size2 = Y.h((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i10 = i13;
                    size2 = Y.a((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i10 = i13;
                    List list17 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls18 = Y.f8919a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i10 = i13;
                    List list18 = (List) unsafe.getObject(abstractC0387x2, j9);
                    Class cls19 = Y.f8919a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i10 = i13;
                    size2 = Y.f((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i10 = i13;
                    size2 = Y.g((List) unsafe.getObject(abstractC0387x2, j9));
                    if (size2 > 0) {
                        L17 = C0378n.L(i18);
                        M8 = C0378n.M(size2);
                        i16 += M8 + L17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    i10 = i13;
                    List list19 = (List) unsafe.getObject(abstractC0387x2, j9);
                    X l9 = o8.l(i14);
                    Class cls20 = Y.f8919a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        i12 = 0;
                    } else {
                        i12 = 0;
                        for (int i29 = 0; i29 < size9; i29++) {
                            i12 += ((AbstractC0365a) list19.get(i29)).a(l9) + (C0378n.L(i18) * 2);
                        }
                    }
                    i16 += i12;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC0387x2, j9);
                    Object obj2 = o8.f8894b[(i14 / 3) * 2];
                    o8.m.getClass();
                    J j13 = (J) object3;
                    I i30 = (I) obj2;
                    if (j13.isEmpty()) {
                        L16 = 0;
                    } else {
                        L16 = 0;
                        for (Map.Entry entry : j13.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            i30.getClass();
                            int L25 = C0378n.L(i18);
                            int i31 = i13;
                            int a6 = I.a(i30.f8885a, key, value);
                            L16 += C0378n.M(a6) + a6 + L25;
                            i13 = i31;
                        }
                    }
                    i10 = i13;
                    i16 += L16;
                    break;
                case 51:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L18 = C0378n.L(i18);
                        L22 = L18 + 8;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 52:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L19 = C0378n.L(i18);
                        L22 = L19 + 4;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 53:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        long z8 = z(abstractC0387x2, j9);
                        L20 = C0378n.L(i18);
                        N10 = C0378n.N(z8);
                        M9 = N10 + L20;
                        i16 += M9;
                    }
                    i10 = i13;
                    break;
                case 54:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        long z9 = z(abstractC0387x2, j9);
                        L20 = C0378n.L(i18);
                        N10 = C0378n.N(z9);
                        M9 = N10 + L20;
                        i16 += M9;
                    }
                    i10 = i13;
                    break;
                case 55:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        int y8 = y(abstractC0387x2, j9);
                        L21 = C0378n.L(i18);
                        N11 = C0378n.N(y8);
                        L22 = N11 + L21;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 56:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L18 = C0378n.L(i18);
                        L22 = L18 + 8;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 57:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L19 = C0378n.L(i18);
                        L22 = L19 + 4;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 58:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L22 = C0378n.L(i18) + i13;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 59:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        Object object4 = unsafe.getObject(abstractC0387x2, j9);
                        i16 = (object4 instanceof AbstractC0373i ? C0378n.J(i18, (AbstractC0373i) object4) : C0378n.K((String) object4) + C0378n.L(i18)) + i16;
                    }
                    i10 = i13;
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        Object object5 = unsafe.getObject(abstractC0387x2, j9);
                        X l10 = o8.l(i14);
                        Class cls21 = Y.f8919a;
                        int L26 = C0378n.L(i18);
                        int a9 = ((AbstractC0365a) object5).a(l10);
                        M9 = C0378n.M(a9) + a9 + L26;
                        i16 += M9;
                    }
                    i10 = i13;
                    break;
                case 61:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L22 = C0378n.J(i18, (AbstractC0373i) unsafe.getObject(abstractC0387x2, j9));
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 62:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        int y9 = y(abstractC0387x2, j9);
                        L21 = C0378n.L(i18);
                        N11 = C0378n.M(y9);
                        L22 = N11 + L21;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 63:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        int y10 = y(abstractC0387x2, j9);
                        L21 = C0378n.L(i18);
                        N11 = C0378n.N(y10);
                        L22 = N11 + L21;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 64:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L19 = C0378n.L(i18);
                        L22 = L19 + 4;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 65:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L18 = C0378n.L(i18);
                        L22 = L18 + 8;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 66:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        int y11 = y(abstractC0387x2, j9);
                        L21 = C0378n.L(i18);
                        N11 = C0378n.M((y11 >> 31) ^ (y11 << 1));
                        L22 = N11 + L21;
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                case 67:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        long z10 = z(abstractC0387x2, j9);
                        L20 = C0378n.L(i18);
                        N10 = C0378n.N((z10 << i13) ^ (z10 >> 63));
                        M9 = N10 + L20;
                        i16 += M9;
                    }
                    i10 = i13;
                    break;
                case 68:
                    if (o8.p(abstractC0387x2, i18, i14)) {
                        L22 = ((AbstractC0365a) unsafe.getObject(abstractC0387x2, j9)).a(o8.l(i14)) + (C0378n.L(i18) * 2);
                        i16 += L22;
                    }
                    i10 = i13;
                    break;
                default:
                    i10 = i13;
                    break;
            }
            i14 += 3;
            i13 = i10;
        }
    }

    public final boolean i(AbstractC0387x abstractC0387x, AbstractC0387x abstractC0387x2, int i9) {
        return m(i9, abstractC0387x) == m(i9, abstractC0387x2);
    }

    public final void j(int i9, Object obj, Object obj2) {
        int i10 = this.f8893a[i9];
        if (k0.f8977c.h(obj, L(i9) & 1048575) == null) {
            return;
        }
        k(i9);
    }

    public final void k(int i9) {
        if (this.f8894b[((i9 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final X l(int i9) {
        int i10 = (i9 / 3) * 2;
        Object[] objArr = this.f8894b;
        X x8 = (X) objArr[i10];
        if (x8 != null) {
            return x8;
        }
        X a2 = U.f8909c.a((Class) objArr[i10 + 1]);
        objArr[i10] = a2;
        return a2;
    }

    public final boolean m(int i9, Object obj) {
        int i10 = this.f8893a[i9 + 2];
        long j9 = i10 & 1048575;
        if (j9 == 1048575) {
            int L8 = L(i9);
            long j10 = L8 & 1048575;
            switch (K(L8)) {
                case 0:
                    if (Double.doubleToRawLongBits(k0.f8977c.d(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(k0.f8977c.e(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (k0.f8977c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (k0.f8977c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (k0.f8977c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return k0.f8977c.c(obj, j10);
                case 8:
                    Object h9 = k0.f8977c.h(obj, j10);
                    if (h9 instanceof String) {
                        return !((String) h9).isEmpty();
                    }
                    if (h9 instanceof AbstractC0373i) {
                        return !AbstractC0373i.f8956b.equals(h9);
                    }
                    throw new IllegalArgumentException();
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (k0.f8977c.h(obj, j10) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC0373i.f8956b.equals(k0.f8977c.h(obj, j10));
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (k0.f8977c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (k0.f8977c.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (k0.f8977c.g(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (k0.f8977c.h(obj, j10) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & k0.f8977c.f(obj, j9)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean n(Object obj, int i9, int i10, int i11, int i12) {
        return i10 == 1048575 ? m(i9, obj) : (i11 & i12) != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC0387x newInstance() {
        this.f8902j.getClass();
        return this.f8897e.i();
    }

    public final boolean p(Object obj, int i9, int i10) {
        return k0.f8977c.f(obj, (long) (this.f8893a[i10 + 2] & 1048575)) == i9;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void q(androidx.datastore.preferences.protobuf.f0 r19, java.lang.Object r20, androidx.datastore.preferences.protobuf.C0376l r21, androidx.datastore.preferences.protobuf.C0380p r22) {
        /*
            Method dump skipped, instructions count: 1802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.O.q(androidx.datastore.preferences.protobuf.f0, java.lang.Object, androidx.datastore.preferences.protobuf.l, androidx.datastore.preferences.protobuf.p):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        r0.j(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i9, Object obj2, C0380p c0380p, C0376l c0376l) {
        long L8 = L(i9) & 1048575;
        Object h9 = k0.f8977c.h(obj, L8);
        K k2 = this.m;
        if (h9 == null) {
            k2.getClass();
            h9 = J.f8886b.b();
            k0.o(obj, L8, h9);
        } else {
            k2.getClass();
            if (!((J) h9).f8887a) {
                J b9 = J.f8886b.b();
                K.a(b9, h9);
                k0.o(obj, L8, b9);
                h9 = b9;
            }
        }
        k2.getClass();
        J j9 = (J) h9;
        H h10 = ((I) obj2).f8885a;
        c0376l.P(2);
        E4.e eVar = (E4.e) c0376l.f8986e;
        int l = eVar.l(eVar.D());
        Object obj3 = StringUtils.EMPTY;
        C0672i c0672i = h10.f8884c;
        Object obj4 = c0672i;
        while (true) {
            try {
                int a2 = c0376l.a();
                if (a2 == Integer.MAX_VALUE || eVar.g()) {
                    break;
                }
                if (a2 == 1) {
                    obj3 = c0376l.p(h10.f8882a, null, null);
                } else if (a2 != 2) {
                    try {
                        if (!c0376l.Q()) {
                            throw new B("Unable to parse map entry.");
                        }
                    } catch (A unused) {
                        if (!c0376l.Q()) {
                            throw new B("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = c0376l.p(h10.f8883b, c0672i.getClass(), c0380p);
                }
            } catch (Throwable th) {
                eVar.j(l);
                throw th;
            }
        }
    }

    public final void s(int i9, Object obj, Object obj2) {
        if (m(i9, obj2)) {
            long L8 = L(i9) & 1048575;
            Unsafe unsafe = f8892o;
            Object object = unsafe.getObject(obj2, L8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f8893a[i9] + " is present but null: " + obj2);
            }
            X l = l(i9);
            if (!m(i9, obj)) {
                if (o(object)) {
                    AbstractC0387x newInstance = l.newInstance();
                    l.a(newInstance, object);
                    unsafe.putObject(obj, L8, newInstance);
                } else {
                    unsafe.putObject(obj, L8, object);
                }
                G(i9, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, L8);
            if (!o(object2)) {
                AbstractC0387x newInstance2 = l.newInstance();
                l.a(newInstance2, object2);
                unsafe.putObject(obj, L8, newInstance2);
                object2 = newInstance2;
            }
            l.a(object2, object);
        }
    }

    public final void t(int i9, Object obj, Object obj2) {
        int[] iArr = this.f8893a;
        int i10 = iArr[i9];
        if (p(obj2, i10, i9)) {
            long L8 = L(i9) & 1048575;
            Unsafe unsafe = f8892o;
            Object object = unsafe.getObject(obj2, L8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i9] + " is present but null: " + obj2);
            }
            X l = l(i9);
            if (!p(obj, i10, i9)) {
                if (o(object)) {
                    AbstractC0387x newInstance = l.newInstance();
                    l.a(newInstance, object);
                    unsafe.putObject(obj, L8, newInstance);
                } else {
                    unsafe.putObject(obj, L8, object);
                }
                H(obj, i10, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, L8);
            if (!o(object2)) {
                AbstractC0387x newInstance2 = l.newInstance();
                l.a(newInstance2, object2);
                unsafe.putObject(obj, L8, newInstance2);
                object2 = newInstance2;
            }
            l.a(object2, object);
        }
    }

    public final Object u(int i9, Object obj) {
        X l = l(i9);
        long L8 = L(i9) & 1048575;
        if (!m(i9, obj)) {
            return l.newInstance();
        }
        Object object = f8892o.getObject(obj, L8);
        if (o(object)) {
            return object;
        }
        AbstractC0387x newInstance = l.newInstance();
        if (object != null) {
            l.a(newInstance, object);
        }
        return newInstance;
    }

    public final Object v(Object obj, int i9, int i10) {
        X l = l(i10);
        if (!p(obj, i9, i10)) {
            return l.newInstance();
        }
        Object object = f8892o.getObject(obj, L(i10) & 1048575);
        if (o(object)) {
            return object;
        }
        AbstractC0387x newInstance = l.newInstance();
        if (object != null) {
            l.a(newInstance, object);
        }
        return newInstance;
    }
}
