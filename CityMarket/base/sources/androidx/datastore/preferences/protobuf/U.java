package androidx.datastore.preferences.protobuf;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.Build;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes.dex */
public final class U<T> implements f0<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f14669q = new int[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Unsafe f14670r = p0.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f14671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f14672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f14675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f14679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W f14682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final E f14683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m0<?, ?> f14684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r<?> f14685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final L f14686p;

    private U(int[] iArr, Object[] objArr, int i10, int i11, Q q10, ProtoSyntax protoSyntax, boolean z10, int[] iArr2, int i12, int i13, W w10, E e10, m0<?, ?> m0Var, r<?> rVar, L l9) {
        this.f14671a = iArr;
        this.f14672b = objArr;
        this.f14673c = i10;
        this.f14674d = i11;
        this.f14677g = q10 instanceof GeneratedMessageLite;
        this.f14676f = rVar != null && rVar.e(q10);
        this.f14678h = z10;
        this.f14679i = iArr2;
        this.f14680j = i12;
        this.f14681k = i13;
        this.f14682l = w10;
        this.f14683m = e10;
        this.f14684n = m0Var;
        this.f14685o = rVar;
        this.f14675e = q10;
        this.f14686p = l9;
    }

    public static long A(int i10) {
        return i10 & 1048575;
    }

    public static int B(long j10, Object obj) {
        return ((Integer) p0.f14797c.h(j10, obj)).intValue();
    }

    public static long C(long j10, Object obj) {
        return ((Long) p0.f14797c.h(j10, obj)).longValue();
    }

    public static Field I(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbQ = C1443e.q("Field ", str, " for ");
            sbQ.append(cls.getName());
            sbQ.append(" not found. Known fields are ");
            sbQ.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbQ.toString());
        }
    }

    public static int N(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void R(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            ((C1451m) writer).f14785a.Q(i10, (String) obj);
        } else {
            ((C1451m) writer).c(i10, (AbstractC1447i) obj);
        }
    }

    public static boolean q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).r();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x010f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0157  */
    /* JADX WARN: Code duplicated, block: B:81:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x015e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x016b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    public static U y(O o10, W w10, E e10, m0 m0Var, r rVar, L l9) {
        int i10;
        int i11;
        int[] iArr;
        int[] iArr2;
        int i12;
        int i13;
        int iId;
        int i14;
        int iNumberOfTrailingZeros;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Class<?> type;
        C1463z.c cVar;
        Object obj;
        boolean z10;
        char c10;
        int i20;
        if (o10 instanceof e0) {
            return z((e0) o10, w10, e10, m0Var, rVar, l9);
        }
        j0 j0Var = (j0) o10;
        C1458u[] c1458uArr = j0Var.f14766d;
        if (c1458uArr.length == 0) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = c1458uArr[0].f14815d;
            i11 = c1458uArr[c1458uArr.length - 1].f14815d;
        }
        int length = c1458uArr.length;
        int[] iArr3 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i21 = 0;
        int i22 = 0;
        for (C1458u c1458u : c1458uArr) {
            FieldType fieldType = c1458u.f14813b;
            if (fieldType == FieldType.MAP) {
                i21++;
            } else if (fieldType.id() >= 18 && c1458u.f14813b.id() <= 49) {
                i22++;
            }
        }
        int[] iArr4 = i21 > 0 ? new int[i21] : null;
        int[] iArr5 = i22 > 0 ? new int[i22] : null;
        int[] iArr6 = f14669q;
        int[] iArr7 = j0Var.f14765c;
        if (iArr7 == null) {
            iArr7 = iArr6;
        }
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i24 < c1458uArr.length) {
            C1458u c1458u2 = c1458uArr[i24];
            int i28 = c1458u2.f14815d;
            Field field = c1458u2.f14812a;
            C1458u[] c1458uArr2 = c1458uArr;
            FieldType fieldType2 = c1458u2.f14813b;
            int[] iArr8 = iArr6;
            Z z11 = c1458u2.f14820i;
            if (z11 != null) {
                iId = fieldType2.id() + 51;
                i13 = i11;
                p0.e eVar = p0.f14797c;
                i12 = i10;
                iArr = iArr4;
                iArr2 = iArr5;
                i15 = (int) eVar.i(z11.f14694b);
                i16 = (int) eVar.i(z11.f14693a);
            } else {
                iArr = iArr4;
                iArr2 = iArr5;
                i12 = i10;
                i13 = i11;
                p0.e eVar2 = p0.f14797c;
                int i29 = (int) eVar2.i(field);
                iId = fieldType2.id();
                if (fieldType2.isList() || fieldType2.isMap()) {
                    Field field2 = c1458u2.f14821j;
                    if (field2 == null) {
                        i15 = i29;
                        i16 = 0;
                    } else {
                        i14 = (int) eVar2.i(field2);
                        iNumberOfTrailingZeros = 0;
                    }
                } else {
                    Field field3 = c1458u2.f14816e;
                    i14 = field3 == null ? 1048575 : (int) eVar2.i(field3);
                    iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(c1458u2.f14817f);
                }
                i16 = i14;
                i15 = i29;
                iArr3[i25] = c1458u2.f14815d;
                int i30 = i25 + 1;
                if (c1458u2.f14819h) {
                    i17 = 536870912;
                } else {
                    i17 = 0;
                }
                if (c1458u2.f14818g) {
                    i18 = 268435456;
                } else {
                    i18 = 0;
                }
                iArr3[i30] = i18 | i17 | (iId << 20) | i15;
                iArr3[i25 + 2] = (iNumberOfTrailingZeros << 20) | i16;
                i19 = C1458u.a.f14825a[fieldType2.ordinal()];
                if (i19 == 1 && i19 != 2) {
                    type = (i19 == 3 || i19 == 4) ? c1458u2.f14814c : null;
                } else if (field != null) {
                    type = field.getType();
                } else {
                    type = c1458u2.f14822k;
                }
                cVar = c1458u2.f14824m;
                obj = c1458u2.f14823l;
                if (obj != null) {
                    i20 = (i25 / 3) * 2;
                    objArr[i20] = obj;
                    if (type != null) {
                        objArr[i20 + 1] = type;
                    } else if (cVar != null) {
                        objArr[i20 + 1] = cVar;
                    }
                    z10 = true;
                } else if (type != null) {
                    z10 = true;
                    objArr[((i25 / 3) * 2) + 1] = type;
                } else {
                    z10 = true;
                    if (cVar != null) {
                        objArr[((i25 / 3) * 2) + 1] = cVar;
                    }
                }
                if (i23 < iArr7.length && iArr7[i23] == i28) {
                    iArr7[i23] = i25;
                    i23++;
                }
                if (fieldType2 == FieldType.MAP) {
                    iArr[i26] = i25;
                    i26++;
                    c10 = 18;
                } else {
                    c10 = 18;
                    if (fieldType2.id() >= 18 && fieldType2.id() <= 49) {
                        iArr2[i27] = (int) p0.f14797c.i(field);
                        i27++;
                    }
                }
                i24++;
                i25 += 3;
                c1458uArr = c1458uArr2;
                iArr6 = iArr8;
                i11 = i13;
                i10 = i12;
                iArr4 = iArr;
                iArr5 = iArr2;
                j0Var = j0Var;
            }
            iNumberOfTrailingZeros = 0;
            iArr3[i25] = c1458u2.f14815d;
            int i31 = i25 + 1;
            if (c1458u2.f14819h) {
                i17 = 536870912;
            } else {
                i17 = 0;
            }
            if (c1458u2.f14818g) {
                i18 = 268435456;
            } else {
                i18 = 0;
            }
            iArr3[i31] = i18 | i17 | (iId << 20) | i15;
            iArr3[i25 + 2] = (iNumberOfTrailingZeros << 20) | i16;
            i19 = C1458u.a.f14825a[fieldType2.ordinal()];
            if (i19 == 1) {
                if (field != null) {
                    type = field.getType();
                } else {
                    type = c1458u2.f14822k;
                }
            } else if (field != null) {
                type = field.getType();
            } else {
                type = c1458u2.f14822k;
            }
            cVar = c1458u2.f14824m;
            obj = c1458u2.f14823l;
            if (obj != null) {
                i20 = (i25 / 3) * 2;
                objArr[i20] = obj;
                if (type != null) {
                    objArr[i20 + 1] = type;
                } else if (cVar != null) {
                    objArr[i20 + 1] = cVar;
                }
                z10 = true;
            } else if (type != null) {
                z10 = true;
                objArr[((i25 / 3) * 2) + 1] = type;
            } else {
                z10 = true;
                if (cVar != null) {
                    objArr[((i25 / 3) * 2) + 1] = cVar;
                }
            }
            if (i23 < iArr7.length) {
                iArr7[i23] = i25;
                i23++;
            }
            if (fieldType2 == FieldType.MAP) {
                iArr[i26] = i25;
                i26++;
                c10 = 18;
            } else {
                c10 = 18;
                if (fieldType2.id() >= 18) {
                    iArr2[i27] = (int) p0.f14797c.i(field);
                    i27++;
                }
            }
            i24++;
            i25 += 3;
            c1458uArr = c1458uArr2;
            iArr6 = iArr8;
            i11 = i13;
            i10 = i12;
            iArr4 = iArr;
            iArr5 = iArr2;
            j0Var = j0Var;
        }
        j0 j0Var2 = j0Var;
        int[] iArr9 = iArr4;
        int[] iArr10 = iArr5;
        int[] iArr11 = iArr6;
        int i32 = i10;
        int i33 = i11;
        int[] iArr12 = iArr9 == null ? iArr11 : iArr9;
        int[] iArr13 = iArr10 == null ? iArr11 : iArr10;
        int[] iArr14 = new int[iArr7.length + iArr12.length + iArr13.length];
        System.arraycopy(iArr7, 0, iArr14, 0, iArr7.length);
        System.arraycopy(iArr12, 0, iArr14, iArr7.length, iArr12.length);
        System.arraycopy(iArr13, 0, iArr14, iArr7.length + iArr12.length, iArr13.length);
        return new U(iArr3, objArr, i32, i33, j0Var2.f14767e, j0Var2.f14763a, true, iArr14, iArr7.length, iArr7.length + iArr12.length, w10, e10, m0Var, rVar, l9);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0256  */
    /* JADX WARN: Code duplicated, block: B:124:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    public static <T> U<T> z(e0 e0Var, W w10, E e10, m0<?, ?> m0Var, r<?> rVar, L l9) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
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
        char cCharAt8;
        int i24;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int i28;
        int i29;
        int iObjectFieldOffset2;
        Field fieldI;
        int i30;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldI2;
        int i35;
        Object obj2;
        Field fieldI3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strE = e0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strE.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt3 = strE.charAt(i10);
        if (iCharAt3 >= 55296) {
            int i42 = iCharAt3 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strE.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt3 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i14 = 0;
            i15 = 0;
            i11 = 0;
            i13 = 0;
            iArr = f14669q;
            i12 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt4 = strE.charAt(i41);
            if (iCharAt4 >= 55296) {
                int i45 = iCharAt4 & 8191;
                int i46 = 13;
                while (true) {
                    i23 = i44 + 1;
                    cCharAt8 = strE.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i23;
                }
                iCharAt4 = i45 | (cCharAt8 << i46);
                i44 = i23;
            }
            int i47 = i44 + 1;
            int iCharAt5 = strE.charAt(i44);
            if (iCharAt5 >= 55296) {
                int i48 = iCharAt5 & 8191;
                int i49 = 13;
                while (true) {
                    i22 = i47 + 1;
                    cCharAt7 = strE.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i22;
                }
                iCharAt5 = i48 | (cCharAt7 << i49);
                i47 = i22;
            }
            int i50 = i47 + 1;
            int iCharAt6 = strE.charAt(i47);
            if (iCharAt6 >= 55296) {
                int i51 = iCharAt6 & 8191;
                int i52 = 13;
                while (true) {
                    i21 = i50 + 1;
                    cCharAt6 = strE.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i21;
                }
                iCharAt6 = i51 | (cCharAt6 << i52);
                i50 = i21;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strE.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i20 = i53 + 1;
                    cCharAt5 = strE.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i20;
                }
                iCharAt7 = i54 | (cCharAt5 << i55);
                i53 = i20;
            }
            int i56 = i53 + 1;
            iCharAt = strE.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i19 = i56 + 1;
                    cCharAt4 = strE.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i19;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i19;
            }
            int i59 = i56 + 1;
            iCharAt2 = strE.charAt(i56);
            if (iCharAt2 >= 55296) {
                int i60 = iCharAt2 & 8191;
                int i61 = 13;
                while (true) {
                    i18 = i59 + 1;
                    cCharAt3 = strE.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i18;
                }
                iCharAt2 = i60 | (cCharAt3 << i61);
                i59 = i18;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strE.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i17 = i62 + 1;
                    cCharAt2 = strE.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i17;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i17;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strE.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i16 = i65 + 1;
                    cCharAt = strE.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i16;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i16;
            }
            i11 = (iCharAt4 * 2) + iCharAt5;
            i12 = iCharAt4;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i13 = iCharAt9;
            i41 = i65;
            i14 = iCharAt6;
            i15 = iCharAt7;
        }
        Unsafe unsafe = f14670r;
        Object[] objArrD = e0Var.d();
        Class<?> cls = e0Var.b().getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i68 = i13 + iCharAt2;
        int i69 = i13;
        int i70 = i68;
        int i71 = 0;
        int i72 = 0;
        while (i41 < length) {
            int i73 = i41 + 1;
            int iCharAt10 = strE.charAt(i41);
            if (iCharAt10 >= c10) {
                int i74 = iCharAt10 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i38 = i75 + 1;
                    cCharAt12 = strE.charAt(i75);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i74 |= (cCharAt12 & 8191) << i76;
                    i76 += 13;
                    i75 = i38;
                }
                iCharAt10 = i74 | (cCharAt12 << i76);
                i24 = i38;
            } else {
                i24 = i73;
            }
            int i77 = i24 + 1;
            int iCharAt11 = strE.charAt(i24);
            if (iCharAt11 >= c10) {
                int i78 = iCharAt11 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i37 = i79 + 1;
                    cCharAt11 = strE.charAt(i79);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i78 |= (cCharAt11 & 8191) << i80;
                    i80 += 13;
                    i79 = i37;
                }
                iCharAt11 = i78 | (cCharAt11 << i80);
                i25 = i37;
            } else {
                i25 = i77;
            }
            int i81 = iCharAt11 & C2606t1.f25309c;
            int i82 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            if (i81 >= 51) {
                int i83 = i25 + 1;
                int iCharAt12 = strE.charAt(i25);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i84 = 13;
                    int i85 = iCharAt12 & 8191;
                    int i86 = i83;
                    while (true) {
                        i36 = i86 + 1;
                        cCharAt10 = strE.charAt(i86);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i84;
                        i84 += 13;
                        i86 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i84);
                    i32 = i36;
                } else {
                    i32 = i83;
                }
                int i87 = i32;
                int i88 = i81 - 51;
                if (i88 == 9 || i88 == 17) {
                    i33 = i11 + 1;
                    objArr[((i72 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i88 == 12 && (e0Var.c().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i72 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrD[i34];
                    if (obj instanceof Field) {
                        fieldI2 = (Field) obj;
                    } else {
                        fieldI2 = I(cls, (String) obj);
                        objArrD[i34] = fieldI2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldI2);
                    i35 = i34 + 1;
                    obj2 = objArrD[i35];
                    if (obj2 instanceof Field) {
                        fieldI3 = (Field) obj2;
                    } else {
                        fieldI3 = I(cls, (String) obj2);
                        objArrD[i35] = fieldI3;
                    }
                    i27 = i15;
                    i26 = i11;
                    i28 = i87;
                    strE = strE;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI3);
                    i29 = 0;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrD[i34];
                if (obj instanceof Field) {
                    fieldI2 = (Field) obj;
                } else {
                    fieldI2 = I(cls, (String) obj);
                    objArrD[i34] = fieldI2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldI2);
                i35 = i34 + 1;
                obj2 = objArrD[i35];
                if (obj2 instanceof Field) {
                    fieldI3 = (Field) obj2;
                } else {
                    fieldI3 = I(cls, (String) obj2);
                    objArrD[i35] = fieldI3;
                }
                i27 = i15;
                i26 = i11;
                i28 = i87;
                strE = strE;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI3);
                i29 = 0;
            } else {
                i26 = i11 + 1;
                Field fieldI4 = I(cls, (String) objArrD[i11]);
                if (i81 == 9 || i81 == 17) {
                    i27 = i15;
                    objArr[((i72 / 3) * 2) + 1] = fieldI4.getType();
                } else {
                    if (i81 == 27 || i81 == 49) {
                        i27 = i15;
                        i31 = i11 + 2;
                        objArr[((i72 / 3) * 2) + 1] = objArrD[i26];
                    } else if (i81 == 12 || i81 == 30 || i81 == 44) {
                        i27 = i15;
                        if (e0Var.c() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i31 = i11 + 2;
                            objArr[((i72 / 3) * 2) + 1] = objArrD[i26];
                        }
                    } else {
                        if (i81 == 50) {
                            int i89 = i69 + 1;
                            iArr[i69] = i72;
                            int i90 = (i72 / 3) * 2;
                            int i91 = i11 + 2;
                            objArr[i90] = objArrD[i26];
                            if ((iCharAt11 & 2048) != 0) {
                                i26 = i11 + 3;
                                objArr[i90 + 1] = objArrD[i91];
                                i69 = i89;
                            } else {
                                i69 = i89;
                                i26 = i91;
                            }
                        }
                        i27 = i15;
                    }
                    i26 = i31;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldI4);
                if ((iCharAt11 & 4096) == 0 || i81 > 17) {
                    iObjectFieldOffset = 1048575;
                    i28 = i25;
                    i29 = 0;
                } else {
                    i28 = i25 + 1;
                    int iCharAt13 = strE.charAt(i25);
                    if (iCharAt13 >= 55296) {
                        int i92 = iCharAt13 & 8191;
                        int i93 = 13;
                        while (true) {
                            i30 = i28 + 1;
                            cCharAt9 = strE.charAt(i28);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i92 |= (cCharAt9 & 8191) << i93;
                            i93 += 13;
                            i28 = i30;
                        }
                        iCharAt13 = i92 | (cCharAt9 << i93);
                        i28 = i30;
                    }
                    int i94 = (iCharAt13 / 32) + (i12 * 2);
                    Object obj3 = objArrD[i94];
                    if (obj3 instanceof Field) {
                        fieldI = (Field) obj3;
                    } else {
                        fieldI = I(cls, (String) obj3);
                        objArrD[i94] = fieldI;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI);
                    i29 = iCharAt13 % 32;
                }
                if (i81 >= 18 && i81 <= 49) {
                    iArr[i70] = iObjectFieldOffset3;
                    i70++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i95 = i72 + 1;
            iArr2[i72] = iCharAt10;
            int i96 = i72 + 2;
            int i97 = i12;
            iArr2[i95] = iObjectFieldOffset2 | (i81 << 20) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0);
            i72 += 3;
            iArr2[i96] = iObjectFieldOffset | (i29 << 20);
            i41 = i28;
            strE = strE;
            i11 = i26;
            length = i82;
            i12 = i97;
            i15 = i27;
            i71 = i71;
            i14 = i14;
            c10 = 55296;
        }
        return new U<>(iArr2, objArr, i14, i15, e0Var.b(), e0Var.c(), false, iArr, i13, i68, w10, e10, m0Var, rVar, l9);
    }

    public final int D(int i10) {
        if (i10 < this.f14673c || i10 > this.f14674d) {
            return -1;
        }
        int[] iArr = this.f14671a;
        int length = (iArr.length / 3) - 1;
        int i11 = 0;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(Object obj, long j10, C1449k c1449k, f0 f0Var, C1455q c1455q) throws A.a {
        int iV;
        C1463z.d dVarA = this.f14683m.a(j10, obj);
        int i10 = c1449k.f14769b;
        if ((i10 & 7) != 3) {
            throw A.b();
        }
        do {
            Object objB = f0Var.b();
            c1449k.c(objB, f0Var, c1455q);
            f0Var.c(objB);
            dVarA.add(objB);
            AbstractC1448j abstractC1448j = c1449k.f14768a;
            if (abstractC1448j.c() || c1449k.f14771d != 0) {
                return;
            } else {
                iV = abstractC1448j.v();
            }
        } while (iV == i10);
        c1449k.f14771d = iV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(Object obj, int i10, C1449k c1449k, f0 f0Var, C1455q c1455q) throws A {
        int iV;
        C1463z.d dVarA = this.f14683m.a(i10 & 1048575, obj);
        int i11 = c1449k.f14769b;
        if ((i11 & 7) != 2) {
            throw A.b();
        }
        do {
            Object objB = f0Var.b();
            c1449k.d(objB, f0Var, c1455q);
            f0Var.c(objB);
            dVarA.add(objB);
            AbstractC1448j abstractC1448j = c1449k.f14768a;
            if (abstractC1448j.c() || c1449k.f14771d != 0) {
                return;
            } else {
                iV = abstractC1448j.v();
            }
        } while (iV == i11);
        c1449k.f14771d = iV;
    }

    public final void G(int i10, C1449k c1449k, Object obj) throws A.a {
        if ((536870912 & i10) != 0) {
            c1449k.y(2);
            p0.o(i10 & 1048575, obj, c1449k.f14768a.u());
        } else if (!this.f14677g) {
            p0.o(i10 & 1048575, obj, c1449k.f());
        } else {
            c1449k.y(2);
            p0.o(i10 & 1048575, obj, c1449k.f14768a.t());
        }
    }

    public final void H(int i10, C1449k c1449k, Object obj) throws A.a {
        boolean z10 = (536870912 & i10) != 0;
        E e10 = this.f14683m;
        if (z10) {
            c1449k.u(e10.a(i10 & 1048575, obj), true);
        } else {
            c1449k.u(e10.a(i10 & 1048575, obj), false);
        }
    }

    public final void J(int i10, Object obj) {
        int i11 = this.f14671a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        p0.m((1 << (i11 >>> 20)) | p0.f14797c.f(j10, obj), j10, obj);
    }

    public final void K(T t10, int i10, int i11) {
        p0.m(i10, this.f14671a[i11 + 2] & 1048575, t10);
    }

    public final void L(Object obj, int i10, Q q10) {
        f14670r.putObject(obj, O(i10) & 1048575, q10);
        J(i10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(Object obj, int i10, int i11, Q q10) {
        f14670r.putObject(obj, O(i11) & 1048575, q10);
        K(obj, i10, i11);
    }

    public final int O(int i10) {
        return this.f14671a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final void P(T t10, Writer writer) {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        boolean z11 = this.f14676f;
        r<?> rVar = this.f14685o;
        if (z11) {
            C1459v<T> c1459vC = rVar.c(t10);
            if (c1459vC.h()) {
                entry = null;
                it = null;
            } else {
                Iterator itK = c1459vC.k();
                entry = (Map.Entry) itK.next();
                it = itK;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.f14671a;
        int length = iArr.length;
        Unsafe unsafe = f14670r;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        while (i17 < length) {
            int iO = O(i17);
            int i18 = iArr[i17];
            int iN = N(iO);
            Map.Entry<?, ?> entry2 = entry;
            if (iN <= 17) {
                int i19 = iArr[i17 + 2];
                int i20 = i16;
                int i21 = i19 & 1048575;
                if (i21 != i15) {
                    i14 = i21 == 1048575 ? 0 : unsafe.getInt(t10, i21);
                    i15 = i21;
                } else {
                    i14 = i20;
                }
                int i22 = 1 << (i19 >>> 20);
                i11 = i15;
                i10 = i14;
                i12 = i22;
            } else {
                i10 = i16;
                i11 = i15;
                i12 = 0;
            }
            while (entry2 != null && rVar.a(entry2) <= i18) {
                rVar.j(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j10 = iO & 1048575;
            switch (iN) {
                case 0:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).d(i18, p0.f14797c.d(j10, t10));
                    }
                    break;
                case 1:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).h(i18, p0.f14797c.e(j10, t10));
                    }
                    break;
                case 2:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).k(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 3:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).s(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 4:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).j(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 5:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).g(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 6:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).f(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 7:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).b(i18, p0.f14797c.c(j10, t10));
                    }
                    break;
                case 8:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        R(i18, unsafe.getObject(t10, j10), writer);
                    }
                    break;
                case 9:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).l(i18, unsafe.getObject(t10, j10), n(i13));
                    }
                    break;
                case 10:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).c(i18, (AbstractC1447i) unsafe.getObject(t10, j10));
                    }
                    break;
                case 11:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).r(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 12:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).e(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 13:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).n(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 14:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).o(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 15:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).p(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 16:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (p(t10, i13, i11, i10, i12)) {
                        ((C1451m) writer).q(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 17:
                    iArr = iArr;
                    length = length;
                    entry2 = entry2;
                    it = it;
                    i13 = i17;
                    if (p(t10, i17, i11, i10, i12)) {
                        ((C1451m) writer).i(i18, unsafe.getObject(t10, j10), n(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    g0.F(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    z10 = false;
                    g0.J(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 20:
                    z10 = false;
                    g0.M(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 21:
                    z10 = false;
                    g0.U(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    z10 = false;
                    g0.L(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    z10 = false;
                    g0.I(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 24:
                    z10 = false;
                    g0.H(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 25:
                    z10 = false;
                    g0.D(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 26:
                    g0.S(iArr[i17], (List) unsafe.getObject(t10, j10), writer);
                    i13 = i17;
                    break;
                case 27:
                    g0.N(iArr[i17], (List) unsafe.getObject(t10, j10), writer, n(i17));
                    i13 = i17;
                    break;
                case 28:
                    g0.E(iArr[i17], (List) unsafe.getObject(t10, j10), writer);
                    i13 = i17;
                    break;
                case 29:
                    z10 = false;
                    g0.T(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 30:
                    z10 = false;
                    g0.G(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 31:
                    z10 = false;
                    g0.O(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 32:
                    z10 = false;
                    g0.P(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    z10 = false;
                    g0.Q(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    z10 = false;
                    g0.R(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 35:
                    g0.F(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    g0.J(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 37:
                    g0.M(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 38:
                    g0.U(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 39:
                    g0.L(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    g0.I(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    g0.H(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 42:
                    g0.D(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 43:
                    g0.T(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 44:
                    g0.G(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 45:
                    g0.O(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 46:
                    g0.P(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 47:
                    g0.Q(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 48:
                    g0.R(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 49:
                    g0.K(iArr[i17], (List) unsafe.getObject(t10, j10), writer, n(i17));
                    i13 = i17;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Q(writer, i18, unsafe.getObject(t10, j10), i17);
                    i13 = i17;
                    break;
                case 51:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).d(i18, ((Double) p0.f14797c.h(j10, t10)).doubleValue());
                    }
                    i13 = i17;
                    break;
                case 52:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).h(i18, ((Float) p0.f14797c.h(j10, t10)).floatValue());
                    }
                    i13 = i17;
                    break;
                case 53:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).k(i18, C(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 54:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).s(i18, C(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 55:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).j(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 56:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).g(i18, C(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 57:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).f(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 58:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).b(i18, ((Boolean) p0.f14797c.h(j10, t10)).booleanValue());
                    }
                    i13 = i17;
                    break;
                case 59:
                    if (r(t10, i18, i17)) {
                        R(i18, unsafe.getObject(t10, j10), writer);
                    }
                    i13 = i17;
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).l(i18, unsafe.getObject(t10, j10), n(i17));
                    }
                    i13 = i17;
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).c(i18, (AbstractC1447i) unsafe.getObject(t10, j10));
                    }
                    i13 = i17;
                    break;
                case 62:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).r(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 63:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).e(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 64:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).n(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 65:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).o(i18, C(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 66:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).p(i18, B(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 67:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).q(i18, C(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 68:
                    if (r(t10, i18, i17)) {
                        ((C1451m) writer).i(i18, unsafe.getObject(t10, j10), n(i17));
                    }
                    i13 = i17;
                    break;
                default:
                    i13 = i17;
                    break;
            }
            i17 = i13 + 3;
            i15 = i11;
            iArr = iArr;
            length = length;
            i16 = i10;
            entry = entry2;
            it = it;
        }
        Iterator it2 = it;
        while (entry != null) {
            rVar.j(writer, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        m0<?, ?> m0Var = this.f14684n;
        m0Var.r(m0Var.g(t10), writer);
    }

    public final <K, V> void Q(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            Object objM = m(i11);
            L l9 = this.f14686p;
            J.a<?, ?> aVarC = l9.c(objM);
            K kH = l9.h(obj);
            AbstractC1450l abstractC1450l = ((C1451m) writer).f14785a;
            abstractC1450l.getClass();
            for (Map.Entry<K, V> entry : kH.entrySet()) {
                abstractC1450l.S(i10, 2);
                abstractC1450l.U(J.a(aVarC, entry.getKey(), entry.getValue()));
                J.c(abstractC1450l, aVarC, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T t10, T t11) {
        if (!q(t10)) {
            throw new IllegalArgumentException("Mutating immutable message: " + t10);
        }
        t11.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f14671a;
            if (i10 >= iArr.length) {
                Class<?> cls = g0.f14711a;
                m0<?, ?> m0Var = this.f14684n;
                m0Var.o(t10, m0Var.k(m0Var.g(t10), m0Var.g(t11)));
                if (this.f14676f) {
                    g0.A(this.f14685o, t10, t11);
                    return;
                }
                return;
            }
            int iO = O(i10);
            long j10 = 1048575 & iO;
            int i11 = iArr[i10];
            switch (N(iO)) {
                case 0:
                    if (o(i10, t11)) {
                        p0.e eVar = p0.f14797c;
                        eVar.l(t10, j10, eVar.d(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 1:
                    if (o(i10, t11)) {
                        p0.e eVar2 = p0.f14797c;
                        eVar2.m(t10, j10, eVar2.e(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 2:
                    if (o(i10, t11)) {
                        p0.n(t10, j10, p0.f14797c.g(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 3:
                    if (o(i10, t11)) {
                        p0.n(t10, j10, p0.f14797c.g(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 4:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 5:
                    if (o(i10, t11)) {
                        p0.n(t10, j10, p0.f14797c.g(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 6:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 7:
                    if (o(i10, t11)) {
                        p0.e eVar3 = p0.f14797c;
                        eVar3.j(t10, j10, eVar3.c(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 8:
                    if (o(i10, t11)) {
                        p0.o(j10, t10, p0.f14797c.h(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 9:
                    u(i10, t10, t11);
                    break;
                case 10:
                    if (o(i10, t11)) {
                        p0.o(j10, t10, p0.f14797c.h(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 11:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 12:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 13:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 14:
                    if (o(i10, t11)) {
                        p0.n(t10, j10, p0.f14797c.g(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 15:
                    if (o(i10, t11)) {
                        p0.m(p0.f14797c.f(j10, t11), j10, t10);
                        J(i10, t10);
                    }
                    break;
                case 16:
                    if (o(i10, t11)) {
                        p0.n(t10, j10, p0.f14797c.g(j10, t11));
                        J(i10, t10);
                    }
                    break;
                case 17:
                    u(i10, t10, t11);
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
                    this.f14683m.b(j10, t10, t11);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Class<?> cls2 = g0.f14711a;
                    p0.e eVar4 = p0.f14797c;
                    p0.o(j10, t10, this.f14686p.a(eVar4.h(j10, t10), eVar4.h(j10, t11)));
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
                    if (r(t11, i11, i10)) {
                        p0.o(j10, t10, p0.f14797c.h(j10, t11));
                        K(t10, i11, i10);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    v(i10, t10, t11);
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(t11, i11, i10)) {
                        p0.o(j10, t10, p0.f14797c.h(j10, t11));
                        K(t10, i11, i10);
                    }
                    break;
                case 68:
                    v(i10, t10, t11);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T b() {
        return (T) this.f14682l.a(this.f14675e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final void c(T t10) {
        if (q(t10)) {
            if (t10 instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
                generatedMessageLite.m();
                generatedMessageLite.l();
                generatedMessageLite.s();
            }
            int[] iArr = this.f14671a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iO = O(i10);
                long j10 = 1048575 & iO;
                int iN = N(iO);
                if (iN != 9) {
                    if (iN != 60 && iN != 68) {
                        switch (iN) {
                            case 17:
                                if (o(i10, t10)) {
                                    n(i10).c(f14670r.getObject(t10, j10));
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
                                this.f14683m.c(j10, t10);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f14670r;
                                Object object = unsafe.getObject(t10, j10);
                                if (object != null) {
                                    unsafe.putObject(t10, j10, this.f14686p.b(object));
                                }
                                break;
                        }
                    } else if (r(t10, iArr[i10], i10)) {
                        n(i10).c(f14670r.getObject(t10, j10));
                    }
                } else if (o(i10, t10)) {
                    n(i10).c(f14670r.getObject(t10, j10));
                }
            }
            this.f14684n.j(t10);
            if (this.f14676f) {
                this.f14685o.f(t10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0102 A[LOOP:2: B:55:0x00f1->B:60:0x0102, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t10) {
        int i10;
        int i11;
        List list;
        ?? N10;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f14680j) {
            int i16 = this.f14679i[i15];
            int[] iArr = this.f14671a;
            int i17 = iArr[i16];
            int iO = O(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f14670r.getInt(t10, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                i10 = i13;
                i11 = i14;
            }
            if ((268435456 & iO) != 0 && !p(t10, i16, i10, i11, i20)) {
                return false;
            }
            int iN = N(iO);
            if (iN == 9 || iN == 17) {
                if (p(t10, i16, i10, i11, i20)) {
                    if (!n(i16).d(p0.f14797c.h(iO & 1048575, t10))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iN == 27) {
                list = (List) p0.f14797c.h(iO & 1048575, t10);
                if (list.isEmpty()) {
                    continue;
                } else {
                    N10 = n(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!N10.d(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iN == 60 || iN == 68) {
                if (r(t10, i17, i16)) {
                    if (!n(i16).d(p0.f14797c.h(iO & 1048575, t10))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iN == 49) {
                list = (List) p0.f14797c.h(iO & 1048575, t10);
                if (list.isEmpty()) {
                    continue;
                } else {
                    N10 = n(i16);
                    while (i12 < list.size()) {
                        if (!N10.d(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iN != 50) {
                continue;
            } else {
                Object objH = p0.f14797c.h(iO & 1048575, t10);
                L l9 = this.f14686p;
                K kH = l9.h(objH);
                if (!kH.isEmpty() && l9.c(m(i16)).f14659c.getJavaType() == WireFormat$JavaType.MESSAGE) {
                    ?? A10 = 0;
                    for (Object obj : kH.values()) {
                        if (A10 == 0) {
                            A10 = A10;
                            A10 = c0.f14696c.a(obj.getClass());
                        }
                        A10 = A10;
                        if (!A10.d(obj)) {
                            return false;
                        }
                    }
                }
            }
            i15++;
            i13 = i10;
            i14 = i11;
        }
        return !this.f14676f || this.f14685o.c(t10).i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(AbstractC1439a abstractC1439a) {
        int i10;
        int i11;
        int i12;
        int iE;
        int iC;
        int i13;
        int iV;
        int iX;
        Unsafe unsafe = f14670r;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f14671a;
            if (i17 >= iArr.length) {
                m0<?, ?> m0Var = this.f14684n;
                int iH = m0Var.h(m0Var.g(abstractC1439a)) + i18;
                return this.f14676f ? iH + this.f14685o.c(abstractC1439a).g() : iH;
            }
            int iO = O(i17);
            int iN = N(iO);
            int i19 = iArr[i17];
            int i20 = iArr[i17 + 2];
            int i21 = i20 & i14;
            if (iN <= 17) {
                if (i21 != i15) {
                    i16 = i21 == i14 ? 0 : unsafe.getInt(abstractC1439a, i21);
                    i15 = i21;
                }
                i10 = i15;
                i11 = i16;
                i12 = 1 << (i20 >>> 20);
            } else {
                i10 = i15;
                i11 = i16;
                i12 = 0;
            }
            long j10 = iO & i14;
            if (iN < FieldType.DOUBLE_LIST_PACKED.id() || iN > FieldType.SINT64_LIST_PACKED.id()) {
                i21 = 0;
            }
            boolean z10 = this.f14678h;
            switch (iN) {
                case 0:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.e(i19);
                        i18 += iE;
                    }
                    break;
                case 1:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.i(i19);
                        i18 += iE;
                    }
                    break;
                case 2:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.l(i19, unsafe.getLong(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 3:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.y(i19, unsafe.getLong(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 4:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.k(i19, unsafe.getInt(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 5:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.h(i19);
                        i18 += iE;
                    }
                    break;
                case 6:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.g(i19);
                        i18 += iE;
                    }
                    break;
                case 7:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.b(i19);
                        i18 += iE;
                    }
                    break;
                case 8:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        Object object = unsafe.getObject(abstractC1439a, j10);
                        iC = object instanceof AbstractC1447i ? AbstractC1450l.c(i19, (AbstractC1447i) object) : AbstractC1450l.t(i19, (String) object);
                        i18 = iC + i18;
                    }
                    break;
                case 9:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = g0.o(i19, unsafe.getObject(abstractC1439a, j10), n(i17));
                        i18 += iE;
                    }
                    break;
                case 10:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.c(i19, (AbstractC1447i) unsafe.getObject(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 11:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.w(i19, unsafe.getInt(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 12:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.f(i19, unsafe.getInt(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 13:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.n(i19);
                        i18 += iE;
                    }
                    break;
                case 14:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.o(i19);
                        i18 += iE;
                    }
                    break;
                case 15:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.p(i19, unsafe.getInt(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 16:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.r(i19, unsafe.getLong(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 17:
                    if (p(abstractC1439a, i17, i10, i11, i12)) {
                        iE = AbstractC1450l.j(i19, (Q) unsafe.getObject(abstractC1439a, j10), n(i17));
                        i18 += iE;
                    }
                    break;
                case 18:
                    iE = g0.h(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    iE = g0.f(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 20:
                    iE = g0.m(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 21:
                    iE = g0.x(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    iE = g0.k(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    iE = g0.h(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 24:
                    iE = g0.f(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 25:
                    iE = g0.a(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 26:
                    iE = g0.u(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 27:
                    iE = g0.p(i19, (List) unsafe.getObject(abstractC1439a, j10), n(i17));
                    i18 += iE;
                    break;
                case 28:
                    iE = g0.c(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 29:
                    iE = g0.v(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 30:
                    iE = g0.d(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 31:
                    iE = g0.f(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 32:
                    iE = g0.h(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    iE = g0.q(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    iE = g0.s(i19, (List) unsafe.getObject(abstractC1439a, j10));
                    i18 += iE;
                    break;
                case 35:
                    i13 = g0.i((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    i13 = g0.g((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 37:
                    i13 = g0.n((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 38:
                    i13 = g0.y((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 39:
                    i13 = g0.l((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    i13 = g0.i((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    i13 = g0.g((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 42:
                    i13 = g0.b((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 43:
                    i13 = g0.w((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 44:
                    i13 = g0.e((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 45:
                    i13 = g0.g((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 46:
                    i13 = g0.i((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 47:
                    i13 = g0.r((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 48:
                    i13 = g0.t((List) unsafe.getObject(abstractC1439a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC1439a, i21, i13);
                        }
                        iV = AbstractC1450l.v(i19);
                        iX = AbstractC1450l.x(i13);
                        i18 += iX + iV + i13;
                    }
                    break;
                case 49:
                    iE = g0.j(i19, (List) unsafe.getObject(abstractC1439a, j10), n(i17));
                    i18 += iE;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iE = this.f14686p.f(i19, unsafe.getObject(abstractC1439a, j10), m(i17));
                    i18 += iE;
                    break;
                case 51:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.e(i19);
                        i18 += iE;
                    }
                    break;
                case 52:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.i(i19);
                        i18 += iE;
                    }
                    break;
                case 53:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.l(i19, C(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 54:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.y(i19, C(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 55:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.k(i19, B(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 56:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.h(i19);
                        i18 += iE;
                    }
                    break;
                case 57:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.g(i19);
                        i18 += iE;
                    }
                    break;
                case 58:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.b(i19);
                        i18 += iE;
                    }
                    break;
                case 59:
                    if (r(abstractC1439a, i19, i17)) {
                        Object object2 = unsafe.getObject(abstractC1439a, j10);
                        iC = object2 instanceof AbstractC1447i ? AbstractC1450l.c(i19, (AbstractC1447i) object2) : AbstractC1450l.t(i19, (String) object2);
                        i18 = iC + i18;
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = g0.o(i19, unsafe.getObject(abstractC1439a, j10), n(i17));
                        i18 += iE;
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.c(i19, (AbstractC1447i) unsafe.getObject(abstractC1439a, j10));
                        i18 += iE;
                    }
                    break;
                case 62:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.w(i19, B(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 63:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.f(i19, B(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 64:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.n(i19);
                        i18 += iE;
                    }
                    break;
                case 65:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.o(i19);
                        i18 += iE;
                    }
                    break;
                case 66:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.p(i19, B(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 67:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.r(i19, C(j10, abstractC1439a));
                        i18 += iE;
                    }
                    break;
                case 68:
                    if (r(abstractC1439a, i19, i17)) {
                        iE = AbstractC1450l.j(i19, (Q) unsafe.getObject(abstractC1439a, j10), n(i17));
                        i18 += iE;
                    }
                    break;
            }
            i17 += 3;
            i15 = i10;
            i16 = i11;
            i14 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final int f(GeneratedMessageLite generatedMessageLite) {
        int i10;
        int iB;
        int i11;
        int[] iArr = this.f14671a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iO = O(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iO;
            int i15 = 1237;
            int iHashCode = 37;
            switch (N(iO)) {
                case 0:
                    i10 = i12 * 53;
                    iB = C1463z.b(Double.doubleToLongBits(p0.f14797c.d(j10, generatedMessageLite)));
                    i12 = iB + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iB = Float.floatToIntBits(p0.f14797c.e(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iB = C1463z.b(p0.f14797c.g(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iB = C1463z.b(p0.f14797c.g(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iB = C1463z.b(p0.f14797c.g(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zC = p0.f14797c.c(j10, generatedMessageLite);
                    Charset charset = C1463z.f14837a;
                    if (zC) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iB = ((String) p0.f14797c.h(j10, generatedMessageLite)).hashCode();
                    i12 = iB + i10;
                    break;
                case 9:
                    Object objH = p0.f14797c.h(j10, generatedMessageLite);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iB = C1463z.b(p0.f14797c.g(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iB = p0.f14797c.f(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iB = C1463z.b(p0.f14797c.g(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 17:
                    Object objH2 = p0.f14797c.h(j10, generatedMessageLite);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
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
                    i10 = i12 * 53;
                    iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i12 * 53;
                    iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case 51:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(Double.doubleToLongBits(((Double) p0.f14797c.h(j10, generatedMessageLite)).doubleValue()));
                        i12 = iB + i10;
                    }
                    break;
                case 52:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = Float.floatToIntBits(((Float) p0.f14797c.h(j10, generatedMessageLite)).floatValue());
                        i12 = iB + i10;
                    }
                    break;
                case 53:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(C(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 54:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(C(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 55:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 56:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(C(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 57:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 58:
                    if (r(generatedMessageLite, i14, i13)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) p0.f14797c.h(j10, generatedMessageLite)).booleanValue();
                        Charset charset2 = C1463z.f14837a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = ((String) p0.f14797c.h(j10, generatedMessageLite)).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 62:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 63:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 64:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 65:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(C(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 66:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = B(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 67:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C1463z.b(C(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 68:
                    if (r(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = p0.f14797c.h(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f14684n.g(generatedMessageLite).hashCode() + (i12 * 53);
        return this.f14676f ? (iHashCode2 * 53) + this.f14685o.c(generatedMessageLite).f14827a.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final void g(T t10, Writer writer) {
        Iterator it;
        Map.Entry<?, ?> entry;
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        if (Writer.FieldOrder.ASCENDING != Writer.FieldOrder.DESCENDING) {
            P(t10, writer);
            return;
        }
        m0<?, ?> m0Var = this.f14684n;
        m0Var.r(m0Var.g(t10), writer);
        boolean z10 = this.f14676f;
        r<?> rVar = this.f14685o;
        if (z10) {
            C1459v<T> c1459vC = rVar.c(t10);
            if (c1459vC.f14827a.isEmpty()) {
                it = null;
                entry = null;
            } else {
                i0<T, Object> i0Var = c1459vC.f14827a;
                if (i0Var.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c1459vC.f14829c) {
                    if (i0Var.f14731f == null) {
                        i0Var.f14731f = new i0.b(i0Var, null);
                    }
                    it = new B.c(i0Var.f14731f.iterator());
                } else {
                    if (i0Var.f14731f == null) {
                        i0Var.f14731f = new i0.b(i0Var, null);
                    }
                    it = i0Var.f14731f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int[] iArr = this.f14671a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iO = O(length);
            int i10 = iArr[length];
            while (entry != null && rVar.a(entry) > i10) {
                rVar.j(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (N(iO)) {
                case 0:
                    if (o(length, t10)) {
                        c1451m.d(i10, p0.f14797c.d(iO & 1048575, t10));
                    }
                    break;
                case 1:
                    if (o(length, t10)) {
                        c1451m.h(i10, p0.f14797c.e(iO & 1048575, t10));
                    }
                    break;
                case 2:
                    if (o(length, t10)) {
                        c1451m.k(i10, p0.f14797c.g(iO & 1048575, t10));
                    }
                    break;
                case 3:
                    if (o(length, t10)) {
                        c1451m.s(i10, p0.f14797c.g(iO & 1048575, t10));
                    }
                    break;
                case 4:
                    if (o(length, t10)) {
                        c1451m.j(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 5:
                    if (o(length, t10)) {
                        c1451m.g(i10, p0.f14797c.g(iO & 1048575, t10));
                    }
                    break;
                case 6:
                    if (o(length, t10)) {
                        c1451m.f(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 7:
                    if (o(length, t10)) {
                        c1451m.b(i10, p0.f14797c.c(iO & 1048575, t10));
                    }
                    break;
                case 8:
                    if (o(length, t10)) {
                        R(i10, p0.f14797c.h(iO & 1048575, t10), writer);
                    }
                    break;
                case 9:
                    if (o(length, t10)) {
                        c1451m.l(i10, p0.f14797c.h(iO & 1048575, t10), n(length));
                    }
                    break;
                case 10:
                    if (o(length, t10)) {
                        c1451m.c(i10, (AbstractC1447i) p0.f14797c.h(iO & 1048575, t10));
                    }
                    break;
                case 11:
                    if (o(length, t10)) {
                        c1451m.r(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 12:
                    if (o(length, t10)) {
                        c1451m.e(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 13:
                    if (o(length, t10)) {
                        c1451m.n(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 14:
                    if (o(length, t10)) {
                        c1451m.o(i10, p0.f14797c.g(iO & 1048575, t10));
                    }
                    break;
                case 15:
                    if (o(length, t10)) {
                        c1451m.p(i10, p0.f14797c.f(iO & 1048575, t10));
                    }
                    break;
                case 16:
                    if (o(length, t10)) {
                        c1451m.q(i10, p0.f14797c.g(iO & 1048575, t10));
                    }
                    break;
                case 17:
                    if (o(length, t10)) {
                        c1451m.i(i10, p0.f14797c.h(iO & 1048575, t10), n(length));
                    }
                    break;
                case 18:
                    g0.F(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    g0.J(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 20:
                    g0.M(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 21:
                    g0.U(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    g0.L(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    g0.I(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 24:
                    g0.H(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 25:
                    g0.D(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 26:
                    g0.S(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer);
                    break;
                case 27:
                    g0.N(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, n(length));
                    break;
                case 28:
                    g0.E(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer);
                    break;
                case 29:
                    g0.T(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 30:
                    g0.G(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 31:
                    g0.O(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 32:
                    g0.P(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    g0.Q(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    g0.R(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, false);
                    break;
                case 35:
                    g0.F(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    g0.J(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 37:
                    g0.M(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 38:
                    g0.U(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 39:
                    g0.L(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    g0.I(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    g0.H(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 42:
                    g0.D(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 43:
                    g0.T(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 44:
                    g0.G(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 45:
                    g0.O(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 46:
                    g0.P(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 47:
                    g0.Q(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 48:
                    g0.R(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, true);
                    break;
                case 49:
                    g0.K(iArr[length], (List) p0.f14797c.h(iO & 1048575, t10), writer, n(length));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Q(writer, i10, p0.f14797c.h(iO & 1048575, t10), length);
                    break;
                case 51:
                    if (r(t10, i10, length)) {
                        c1451m.d(i10, ((Double) p0.f14797c.h(iO & 1048575, t10)).doubleValue());
                    }
                    break;
                case 52:
                    if (r(t10, i10, length)) {
                        c1451m.h(i10, ((Float) p0.f14797c.h(iO & 1048575, t10)).floatValue());
                    }
                    break;
                case 53:
                    if (r(t10, i10, length)) {
                        c1451m.k(i10, C(iO & 1048575, t10));
                    }
                    break;
                case 54:
                    if (r(t10, i10, length)) {
                        c1451m.s(i10, C(iO & 1048575, t10));
                    }
                    break;
                case 55:
                    if (r(t10, i10, length)) {
                        c1451m.j(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 56:
                    if (r(t10, i10, length)) {
                        c1451m.g(i10, C(iO & 1048575, t10));
                    }
                    break;
                case 57:
                    if (r(t10, i10, length)) {
                        c1451m.f(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 58:
                    if (r(t10, i10, length)) {
                        c1451m.b(i10, ((Boolean) p0.f14797c.h(iO & 1048575, t10)).booleanValue());
                    }
                    break;
                case 59:
                    if (r(t10, i10, length)) {
                        R(i10, p0.f14797c.h(iO & 1048575, t10), writer);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (r(t10, i10, length)) {
                        c1451m.l(i10, p0.f14797c.h(iO & 1048575, t10), n(length));
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (r(t10, i10, length)) {
                        c1451m.c(i10, (AbstractC1447i) p0.f14797c.h(iO & 1048575, t10));
                    }
                    break;
                case 62:
                    if (r(t10, i10, length)) {
                        c1451m.r(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 63:
                    if (r(t10, i10, length)) {
                        c1451m.e(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 64:
                    if (r(t10, i10, length)) {
                        c1451m.n(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 65:
                    if (r(t10, i10, length)) {
                        c1451m.o(i10, C(iO & 1048575, t10));
                    }
                    break;
                case 66:
                    if (r(t10, i10, length)) {
                        c1451m.p(i10, B(iO & 1048575, t10));
                    }
                    break;
                case 67:
                    if (r(t10, i10, length)) {
                        c1451m.q(i10, C(iO & 1048575, t10));
                    }
                    break;
                case 68:
                    if (r(t10, i10, length)) {
                        c1451m.i(i10, p0.f14797c.h(iO & 1048575, t10), n(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            rVar.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean h(GeneratedMessageLite generatedMessageLite, Object obj) {
        int[] iArr = this.f14671a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zB = true;
            if (i10 >= length) {
                m0<?, ?> m0Var = this.f14684n;
                if (!m0Var.g(generatedMessageLite).equals(m0Var.g(obj))) {
                    return false;
                }
                if (!this.f14676f) {
                    return true;
                }
                r<?> rVar = this.f14685o;
                return rVar.c(generatedMessageLite).equals(rVar.c(obj));
            }
            int iO = O(i10);
            long j10 = iO & 1048575;
            switch (N(iO)) {
                case 0:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar = p0.f14797c;
                        if (Double.doubleToLongBits(eVar.d(j10, generatedMessageLite)) != Double.doubleToLongBits(eVar.d(j10, obj))) {
                            zB = false;
                        }
                    }
                    break;
                case 1:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar2 = p0.f14797c;
                        if (Float.floatToIntBits(eVar2.e(j10, generatedMessageLite)) != Float.floatToIntBits(eVar2.e(j10, obj))) {
                            zB = false;
                        }
                    }
                    break;
                case 2:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar3 = p0.f14797c;
                        if (eVar3.g(j10, generatedMessageLite) != eVar3.g(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 3:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar4 = p0.f14797c;
                        if (eVar4.g(j10, generatedMessageLite) != eVar4.g(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 4:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar5 = p0.f14797c;
                        if (eVar5.f(j10, generatedMessageLite) != eVar5.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 5:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar6 = p0.f14797c;
                        if (eVar6.g(j10, generatedMessageLite) != eVar6.g(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 6:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar7 = p0.f14797c;
                        if (eVar7.f(j10, generatedMessageLite) != eVar7.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 7:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar8 = p0.f14797c;
                        if (eVar8.c(j10, generatedMessageLite) != eVar8.c(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 8:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar9 = p0.f14797c;
                        if (!g0.B(eVar9.h(j10, generatedMessageLite), eVar9.h(j10, obj))) {
                            zB = false;
                        }
                    }
                    break;
                case 9:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar10 = p0.f14797c;
                        if (!g0.B(eVar10.h(j10, generatedMessageLite), eVar10.h(j10, obj))) {
                            zB = false;
                        }
                    }
                    break;
                case 10:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar11 = p0.f14797c;
                        if (!g0.B(eVar11.h(j10, generatedMessageLite), eVar11.h(j10, obj))) {
                            zB = false;
                        }
                    }
                    break;
                case 11:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar12 = p0.f14797c;
                        if (eVar12.f(j10, generatedMessageLite) != eVar12.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 12:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar13 = p0.f14797c;
                        if (eVar13.f(j10, generatedMessageLite) != eVar13.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 13:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar14 = p0.f14797c;
                        if (eVar14.f(j10, generatedMessageLite) != eVar14.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 14:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar15 = p0.f14797c;
                        if (eVar15.g(j10, generatedMessageLite) != eVar15.g(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 15:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar16 = p0.f14797c;
                        if (eVar16.f(j10, generatedMessageLite) != eVar16.f(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 16:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar17 = p0.f14797c;
                        if (eVar17.g(j10, generatedMessageLite) != eVar17.g(j10, obj)) {
                            zB = false;
                        }
                    }
                    break;
                case 17:
                    if (!j(generatedMessageLite, obj, i10)) {
                        zB = false;
                    } else {
                        p0.e eVar18 = p0.f14797c;
                        if (!g0.B(eVar18.h(j10, generatedMessageLite), eVar18.h(j10, obj))) {
                            zB = false;
                        }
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
                    p0.e eVar19 = p0.f14797c;
                    zB = g0.B(eVar19.h(j10, generatedMessageLite), eVar19.h(j10, obj));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    p0.e eVar20 = p0.f14797c;
                    zB = g0.B(eVar20.h(j10, generatedMessageLite), eVar20.h(j10, obj));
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
                    p0.e eVar21 = p0.f14797c;
                    if (eVar21.f(j11, generatedMessageLite) != eVar21.f(j11, obj) || !g0.B(eVar21.h(j10, generatedMessageLite), eVar21.h(j10, obj))) {
                        zB = false;
                    }
                    break;
            }
            if (!zB) {
                return false;
            }
            i10 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void i(Object obj, C1449k c1449k, C1455q c1455q) throws Throwable {
        c1455q.getClass();
        if (q(obj)) {
            s(this.f14684n, this.f14685o, obj, c1449k, c1455q);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    public final boolean j(GeneratedMessageLite generatedMessageLite, Object obj, int i10) {
        return o(i10, generatedMessageLite) == o(i10, obj);
    }

    public final <UT, UB> UB k(Object obj, int i10, UB ub2, m0<UT, UB> m0Var, Object obj2) {
        C1463z.c cVarL;
        int i11 = this.f14671a[i10];
        Object objH = p0.f14797c.h(O(i10) & 1048575, obj);
        if (objH == null || (cVarL = l(i10)) == null) {
            return ub2;
        }
        L l9 = this.f14686p;
        K kE = l9.e(objH);
        J.a<?, ?> aVarC = l9.c(m(i10));
        Iterator it = kE.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!cVarL.a(((Integer) entry.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = (UB) m0Var.f(obj2);
                }
                AbstractC1447i.f fVar = new AbstractC1447i.f(J.a(aVarC, entry.getKey(), entry.getValue()), null);
                AbstractC1450l.c cVar = fVar.f14722a;
                try {
                    J.c(cVar, aVarC, entry.getKey(), entry.getValue());
                    if (cVar.f14781e - cVar.f14782f != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    m0Var.d(ub2, i11, new AbstractC1447i.h(fVar.f14723b));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    public final C1463z.c l(int i10) {
        return (C1463z.c) this.f14672b[((i10 / 3) * 2) + 1];
    }

    public final Object m(int i10) {
        return this.f14672b[(i10 / 3) * 2];
    }

    public final f0 n(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f14672b;
        f0 f0Var = (f0) objArr[i11];
        if (f0Var != null) {
            return f0Var;
        }
        f0<T> f0VarA = c0.f14696c.a((Class) objArr[i11 + 1]);
        objArr[i11] = f0VarA;
        return f0VarA;
    }

    public final boolean o(int i10, Object obj) {
        int i11 = this.f14671a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 != 1048575) {
            return ((1 << (i11 >>> 20)) & p0.f14797c.f(j10, obj)) != 0;
        }
        int iO = O(i10);
        long j11 = iO & 1048575;
        switch (N(iO)) {
            case 0:
                return Double.doubleToRawLongBits(p0.f14797c.d(j11, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(p0.f14797c.e(j11, obj)) != 0;
            case 2:
                return p0.f14797c.g(j11, obj) != 0;
            case 3:
                return p0.f14797c.g(j11, obj) != 0;
            case 4:
                return p0.f14797c.f(j11, obj) != 0;
            case 5:
                return p0.f14797c.g(j11, obj) != 0;
            case 6:
                return p0.f14797c.f(j11, obj) != 0;
            case 7:
                return p0.f14797c.c(j11, obj);
            case 8:
                Object objH = p0.f14797c.h(j11, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof AbstractC1447i) {
                    return !AbstractC1447i.f14717b.equals(objH);
                }
                throw new IllegalArgumentException();
            case 9:
                return p0.f14797c.h(j11, obj) != null;
            case 10:
                return !AbstractC1447i.f14717b.equals(p0.f14797c.h(j11, obj));
            case 11:
                return p0.f14797c.f(j11, obj) != 0;
            case 12:
                return p0.f14797c.f(j11, obj) != 0;
            case 13:
                return p0.f14797c.f(j11, obj) != 0;
            case 14:
                return p0.f14797c.g(j11, obj) != 0;
            case 15:
                return p0.f14797c.f(j11, obj) != 0;
            case 16:
                return p0.f14797c.g(j11, obj) != 0;
            case 17:
                return p0.f14797c.h(j11, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean p(T t10, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return o(i10, t10);
        }
        return (i12 & i13) != 0;
    }

    public final boolean r(T t10, int i10, int i11) {
        return p0.f14797c.f((long) (this.f14671a[i11 + 2] & 1048575), t10) == i10;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x07a5 A[Catch: all -> 0x07ac, TryCatch #6 {all -> 0x07ac, blocks: (B:195:0x07a0, B:197:0x07a5, B:201:0x07af), top: B:234:0x07a0 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x07bb A[LOOP:2: B:204:0x07b9->B:205:0x07bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:218:0x07f2 A[LOOP:3: B:217:0x07f0->B:218:0x07f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x0805  */
    /* JADX WARN: Code duplicated, block: B:261:0x07b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:? A[RETURN, SYNTHETIC] */
    public final void s(m0 m0Var, r rVar, Object obj, C1449k c1449k, C1455q c1455q) throws Throwable {
        int i10;
        int[] iArr;
        Object obj2;
        int i11;
        int i12;
        Object obj3;
        int i13;
        C1459v c1459vD;
        C1455q c1455q2;
        int i14;
        int i15;
        Object obj4;
        C1455q c1455q3;
        m0 m0Var2;
        U u10 = this;
        m0 m0Var3 = m0Var;
        Object obj5 = obj;
        C1455q c1455q4 = c1455q;
        int[] iArr2 = u10.f14679i;
        int i16 = u10.f14681k;
        int i17 = u10.f14680j;
        Object objK = null;
        C1459v c1459v = null;
        while (true) {
            try {
                int iB = c1449k.b();
                try {
                    int iD = u10.D(iB);
                    if (iD >= 0) {
                        int i18 = i16;
                        iArr = iArr2;
                        obj2 = obj5;
                        try {
                            int iO = u10.O(iD);
                            try {
                                int iN = N(iO);
                                AbstractC1448j abstractC1448j = c1449k.f14768a;
                                E e10 = u10.f14683m;
                                switch (iN) {
                                    case 0:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA = A(iO);
                                        c1449k.y(1);
                                        p0.f14797c.l(obj, jA, abstractC1448j.i());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 1:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA2 = A(iO);
                                        c1449k.y(5);
                                        p0.f14797c.m(obj2, jA2, abstractC1448j.m());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 2:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA3 = A(iO);
                                        c1449k.y(0);
                                        p0.n(obj2, jA3, abstractC1448j.o());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 3:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA4 = A(iO);
                                        c1449k.y(0);
                                        p0.n(obj2, jA4, abstractC1448j.x());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 4:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA5 = A(iO);
                                        c1449k.y(0);
                                        p0.m(abstractC1448j.n(), jA5, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 5:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA6 = A(iO);
                                        c1449k.y(1);
                                        p0.n(obj2, jA6, abstractC1448j.l());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 6:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA7 = A(iO);
                                        c1449k.y(5);
                                        p0.m(abstractC1448j.k(), jA7, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 7:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA8 = A(iO);
                                        c1449k.y(0);
                                        p0.f14797c.j(obj2, jA8, abstractC1448j.g());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 8:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        u10.G(iO, c1449k, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 9:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        Q q10 = (Q) u10.w(iD, obj2);
                                        f0 f0VarN = u10.n(iD);
                                        c1449k.y(2);
                                        c1449k.d(q10, f0VarN, c1455q2);
                                        u10.L(obj2, iD, q10);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 10:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        p0.o(A(iO), obj2, c1449k.f());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 11:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA9 = A(iO);
                                        c1449k.y(0);
                                        p0.m(abstractC1448j.w(), jA9, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 12:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.y(0);
                                        int iJ = abstractC1448j.j();
                                        C1463z.c cVarL = u10.l(iD);
                                        if (cVarL == null || cVarL.a(iJ)) {
                                            p0.m(iJ, A(iO), obj2);
                                            u10.J(iD, obj2);
                                            objK = obj4;
                                        } else {
                                            objK = g0.C(obj2, iB, iJ, obj4, m0Var3);
                                        }
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 13:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA10 = A(iO);
                                        c1449k.y(5);
                                        p0.m(abstractC1448j.p(), jA10, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 14:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA11 = A(iO);
                                        c1449k.y(1);
                                        p0.n(obj2, jA11, abstractC1448j.q());
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 15:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        long jA12 = A(iO);
                                        c1449k.y(0);
                                        p0.m(abstractC1448j.r(), jA12, obj2);
                                        u10.J(iD, obj2);
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 16:
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        try {
                                            long jA13 = A(iO);
                                            c1449k.y(0);
                                            p0.n(obj2, jA13, abstractC1448j.s());
                                            u10.J(iD, obj2);
                                            objK = obj4;
                                        } catch (A.a unused) {
                                            objK = obj4;
                                            try {
                                                m0Var.getClass();
                                                if (objK == null) {
                                                    objK = m0Var3.f(obj2);
                                                }
                                                if (!m0Var3.l(0, c1449k, objK)) {
                                                    i14 = i18;
                                                    for (i15 = i17; i15 < i14; i15++) {
                                                        objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                    }
                                                    if (objK != null) {
                                                        m0Var3.n(obj2, objK);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i10 = i18;
                                                for (i11 = i17; i11 < i10; i11++) {
                                                    objK = k(obj, iArr[i11], objK, m0Var, obj);
                                                }
                                                if (objK != null) {
                                                    m0Var3.n(obj2, objK);
                                                }
                                                throw th;
                                            }
                                        }
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 17:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        Q q11 = (Q) u10.w(iD, obj2);
                                        f0 f0VarN2 = u10.n(iD);
                                        c1449k.y(3);
                                        c1449k.c(q11, f0VarN2, c1455q3);
                                        u10.L(obj2, iD, q11);
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 18:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.h(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.m(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 20:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.o(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 21:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.w(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case Build.API_LEVELS.API_22 /* 22 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.n(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case Build.API_LEVELS.API_23 /* 23 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.l(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 24:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.k(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 25:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.e(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 26:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        u10.H(iO, c1449k, obj2);
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 27:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        F(obj, iO, c1449k, u10.n(iD), c1455q);
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 28:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.g(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 29:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.v(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 30:
                                        List<Integer> listA = e10.a(A(iO), obj2);
                                        c1449k.i(listA);
                                        objK = g0.z(obj, iB, listA, u10.l(iD), objK, m0Var);
                                        c1455q2 = c1455q4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 31:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.q(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 32:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.r(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case Build.API_LEVELS.API_33 /* 33 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.s(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case Build.API_LEVELS.API_34 /* 34 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.t(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 35:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.h(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case Build.API_LEVELS.API_36 /* 36 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.m(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 37:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.o(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 38:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.w(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 39:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.n(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case RequestError.NETWORK_FAILURE /* 40 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.l(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.k(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 42:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.e(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 43:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.v(e10.a(A(iO), obj2));
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 44:
                                        Object obj6 = objK;
                                        List<Integer> listA2 = e10.a(A(iO), obj2);
                                        c1449k.i(listA2);
                                        objK = g0.z(obj, iB, listA2, u10.l(iD), obj6, m0Var);
                                        c1455q2 = c1455q4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 45:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        m0Var2 = m0Var3;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.q(e10.a(A(iO), obj2));
                                        m0Var3 = m0Var2;
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 46:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        m0Var2 = m0Var3;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.r(e10.a(A(iO), obj2));
                                        m0Var3 = m0Var2;
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 47:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        m0Var2 = m0Var3;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.s(e10.a(A(iO), obj2));
                                        m0Var3 = m0Var2;
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 48:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        m0Var2 = m0Var3;
                                        i18 = i18;
                                        obj4 = objK;
                                        c1449k.t(e10.a(A(iO), obj2));
                                        m0Var3 = m0Var2;
                                        c1455q2 = c1455q3;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 49:
                                        i17 = i17;
                                        c1455q3 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        try {
                                            long jA14 = A(iO);
                                            f0 f0VarN3 = u10.n(iD);
                                            m0Var2 = m0Var3;
                                            try {
                                                E(obj, jA14, c1449k, f0VarN3, c1455q);
                                                m0Var3 = m0Var2;
                                                c1455q2 = c1455q3;
                                                objK = obj4;
                                            } catch (A.a unused2) {
                                                m0Var3 = m0Var2;
                                                objK = obj4;
                                                c1455q2 = c1455q3;
                                                m0Var.getClass();
                                                if (objK == null) {
                                                    objK = m0Var3.f(obj2);
                                                }
                                                if (!m0Var3.l(0, c1449k, objK)) {
                                                    i14 = i18;
                                                    while (i15 < i14) {
                                                        objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                    }
                                                    if (objK != null) {
                                                        m0Var3.n(obj2, objK);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                m0Var3 = m0Var2;
                                                objK = obj4;
                                                i10 = i18;
                                                while (i11 < i10) {
                                                    objK = k(obj, iArr[i11], objK, m0Var, obj);
                                                }
                                                if (objK != null) {
                                                    m0Var3.n(obj2, objK);
                                                }
                                                throw th;
                                            }
                                            c1455q4 = c1455q2;
                                            obj5 = obj2;
                                            iArr2 = iArr;
                                            i17 = i17;
                                            i16 = i18;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        break;
                                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                        i18 = i18;
                                        try {
                                            obj4 = objK;
                                            i17 = i17;
                                            c1455q3 = c1455q4;
                                            try {
                                                try {
                                                    t(obj, iD, u10.m(iD), c1455q, c1449k);
                                                    c1455q2 = c1455q3;
                                                    objK = obj4;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    objK = obj4;
                                                    i10 = i18;
                                                    while (i11 < i10) {
                                                        objK = k(obj, iArr[i11], objK, m0Var, obj);
                                                    }
                                                    if (objK != null) {
                                                        m0Var3.n(obj2, objK);
                                                    }
                                                    throw th;
                                                }
                                            } catch (A.a unused3) {
                                                objK = obj4;
                                                c1455q2 = c1455q3;
                                                m0Var.getClass();
                                                if (objK == null) {
                                                    objK = m0Var3.f(obj2);
                                                }
                                                if (!m0Var3.l(0, c1449k, objK)) {
                                                    i14 = i18;
                                                    while (i15 < i14) {
                                                        objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                    }
                                                    if (objK != null) {
                                                        m0Var3.n(obj2, objK);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                        } catch (A.a unused4) {
                                            i17 = i17;
                                            c1455q2 = c1455q4;
                                            m0Var.getClass();
                                            if (objK == null) {
                                                objK = m0Var3.f(obj2);
                                            }
                                            if (!m0Var3.l(0, c1449k, objK)) {
                                                i14 = i18;
                                                while (i15 < i14) {
                                                    objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                }
                                                if (objK != null) {
                                                    m0Var3.n(obj2, objK);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i17 = i17;
                                            i10 = i18;
                                            while (i11 < i10) {
                                                objK = k(obj, iArr[i11], objK, m0Var, obj);
                                            }
                                            if (objK != null) {
                                                m0Var3.n(obj2, objK);
                                            }
                                            throw th;
                                        }
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 51:
                                        i18 = i18;
                                        long jA15 = A(iO);
                                        c1449k.y(1);
                                        p0.o(jA15, obj2, Double.valueOf(abstractC1448j.i()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 52:
                                        i18 = i18;
                                        long jA16 = A(iO);
                                        c1449k.y(5);
                                        p0.o(jA16, obj2, Float.valueOf(abstractC1448j.m()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 53:
                                        i18 = i18;
                                        long jA17 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA17, obj2, Long.valueOf(abstractC1448j.o()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 54:
                                        i18 = i18;
                                        long jA18 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA18, obj2, Long.valueOf(abstractC1448j.x()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 55:
                                        i18 = i18;
                                        long jA19 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA19, obj2, Integer.valueOf(abstractC1448j.n()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 56:
                                        i18 = i18;
                                        long jA20 = A(iO);
                                        c1449k.y(1);
                                        p0.o(jA20, obj2, Long.valueOf(abstractC1448j.l()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 57:
                                        i18 = i18;
                                        long jA21 = A(iO);
                                        c1449k.y(5);
                                        p0.o(jA21, obj2, Integer.valueOf(abstractC1448j.k()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 58:
                                        i18 = i18;
                                        long jA22 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA22, obj2, Boolean.valueOf(abstractC1448j.g()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 59:
                                        i18 = i18;
                                        u10.G(iO, c1449k, obj2);
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case AbstractActivityC2525f2.f24701q /* 60 */:
                                        i18 = i18;
                                        Q q12 = (Q) u10.x(obj2, iB, iD);
                                        f0 f0VarN4 = u10.n(iD);
                                        c1449k.y(2);
                                        c1449k.d(q12, f0VarN4, c1455q4);
                                        u10.M(obj2, iB, iD, q12);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                        i18 = i18;
                                        p0.o(A(iO), obj2, c1449k.f());
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 62:
                                        i18 = i18;
                                        long jA23 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA23, obj2, Integer.valueOf(abstractC1448j.w()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 63:
                                        i18 = i18;
                                        c1449k.y(0);
                                        int iJ2 = abstractC1448j.j();
                                        C1463z.c cVarL2 = u10.l(iD);
                                        if (cVarL2 == null || cVarL2.a(iJ2)) {
                                            p0.o(A(iO), obj2, Integer.valueOf(iJ2));
                                            u10.K(obj2, iB, iD);
                                            obj4 = objK;
                                            i17 = i17;
                                            c1455q2 = c1455q4;
                                            objK = obj4;
                                        } else {
                                            objK = g0.C(obj2, iB, iJ2, objK, m0Var3);
                                            i17 = i17;
                                            c1455q2 = c1455q4;
                                        }
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 64:
                                        i18 = i18;
                                        long jA24 = A(iO);
                                        c1449k.y(5);
                                        p0.o(jA24, obj2, Integer.valueOf(abstractC1448j.p()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 65:
                                        i18 = i18;
                                        long jA25 = A(iO);
                                        c1449k.y(1);
                                        p0.o(jA25, obj2, Long.valueOf(abstractC1448j.q()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 66:
                                        i18 = i18;
                                        long jA26 = A(iO);
                                        c1449k.y(0);
                                        p0.o(jA26, obj2, Integer.valueOf(abstractC1448j.r()));
                                        u10.K(obj2, iB, iD);
                                        obj4 = objK;
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 67:
                                        i18 = i18;
                                        try {
                                            long jA27 = A(iO);
                                            c1449k.y(0);
                                            p0.o(jA27, obj2, Long.valueOf(abstractC1448j.s()));
                                            u10.K(obj2, iB, iD);
                                            obj4 = objK;
                                            i17 = i17;
                                            c1455q2 = c1455q4;
                                            objK = obj4;
                                        } catch (A.a unused5) {
                                            i17 = i17;
                                            c1455q2 = c1455q4;
                                            m0Var.getClass();
                                            if (objK == null) {
                                                objK = m0Var3.f(obj2);
                                            }
                                            if (!m0Var3.l(0, c1449k, objK)) {
                                                i14 = i18;
                                                while (i15 < i14) {
                                                    objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                }
                                                if (objK != null) {
                                                    m0Var3.n(obj2, objK);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i17 = i17;
                                            i10 = i18;
                                            while (i11 < i10) {
                                                objK = k(obj, iArr[i11], objK, m0Var, obj);
                                            }
                                            if (objK != null) {
                                                m0Var3.n(obj2, objK);
                                            }
                                            throw th;
                                        }
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    case 68:
                                        Q q13 = (Q) u10.x(obj2, iB, iD);
                                        f0 f0VarN5 = u10.n(iD);
                                        c1449k.y(3);
                                        c1449k.c(q13, f0VarN5, c1455q4);
                                        u10.M(obj2, iB, iD, q13);
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        obj4 = objK;
                                        objK = obj4;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                    default:
                                        if (objK == null) {
                                            try {
                                                objK = m0Var3.f(obj2);
                                            } catch (A.a unused6) {
                                                i17 = i17;
                                                c1455q2 = c1455q4;
                                                i18 = i18;
                                                m0Var.getClass();
                                                if (objK == null) {
                                                    objK = m0Var3.f(obj2);
                                                }
                                                if (!m0Var3.l(0, c1449k, objK)) {
                                                    i14 = i18;
                                                    while (i15 < i14) {
                                                        objK = k(obj, iArr[i15], objK, m0Var, obj);
                                                    }
                                                    if (objK != null) {
                                                        m0Var3.n(obj2, objK);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                i17 = i17;
                                                i10 = i18;
                                                while (i11 < i10) {
                                                    objK = k(obj, iArr[i11], objK, m0Var, obj);
                                                }
                                                if (objK != null) {
                                                    m0Var3.n(obj2, objK);
                                                }
                                                throw th;
                                            }
                                        }
                                        if (!m0Var3.l(0, c1449k, objK)) {
                                            for (int i19 = i17; i19 < i18; i19++) {
                                                objK = k(obj, iArr[i19], objK, m0Var, obj);
                                            }
                                            if (objK != null) {
                                                m0Var3.n(obj2, objK);
                                                return;
                                            }
                                            return;
                                        }
                                        i17 = i17;
                                        c1455q2 = c1455q4;
                                        i18 = i18;
                                        c1455q4 = c1455q2;
                                        obj5 = obj2;
                                        iArr2 = iArr;
                                        i17 = i17;
                                        i16 = i18;
                                        break;
                                        break;
                                }
                            } catch (A.a unused7) {
                                i17 = i17;
                                c1455q2 = c1455q4;
                                i18 = i18;
                            } catch (Throwable th8) {
                                th = th8;
                                i17 = i17;
                                i18 = i18;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i17 = i17;
                            i10 = i18;
                        }
                    } else {
                        if (iB == Integer.MAX_VALUE) {
                            for (int i20 = i17; i20 < i16; i20++) {
                                objK = k(obj, iArr2[i20], objK, m0Var, obj);
                            }
                            if (objK != null) {
                                m0Var3.n(obj5, objK);
                                return;
                            }
                            return;
                        }
                        try {
                            GeneratedMessageLite.e eVarB = !u10.f14676f ? null : rVar.b(c1455q4, u10.f14675e, iB);
                            if (eVarB != null) {
                                if (c1459v == null) {
                                    try {
                                        c1459vD = rVar.d(obj);
                                    } catch (Throwable th10) {
                                        th = th10;
                                        i17 = i17;
                                        i10 = i16;
                                        iArr = iArr2;
                                        obj2 = obj5;
                                        while (i11 < i10) {
                                            objK = k(obj, iArr[i11], objK, m0Var, obj);
                                        }
                                        if (objK != null) {
                                            m0Var3.n(obj2, objK);
                                        }
                                        throw th;
                                    }
                                } else {
                                    c1459vD = c1459v;
                                }
                                i13 = i16;
                                iArr = iArr2;
                                obj3 = obj5;
                                try {
                                    objK = rVar.g(obj, c1449k, eVarB, c1455q, c1459vD, objK, m0Var);
                                    c1459v = c1459vD;
                                } catch (Throwable th11) {
                                    th = th11;
                                    i10 = i13;
                                    obj2 = obj3;
                                    while (i11 < i10) {
                                        objK = k(obj, iArr[i11], objK, m0Var, obj);
                                    }
                                    if (objK != null) {
                                        m0Var3.n(obj2, objK);
                                    }
                                    throw th;
                                }
                            } else {
                                i13 = i16;
                                iArr = iArr2;
                                obj3 = obj5;
                                try {
                                    m0Var.getClass();
                                    if (objK == null) {
                                        objK = m0Var3.f(obj3);
                                    }
                                    if (!m0Var3.l(0, c1449k, objK)) {
                                        int i21 = i17;
                                        while (i21 < i13) {
                                            objK = k(obj, iArr[i21], objK, m0Var, obj);
                                            i21++;
                                            i13 = i13;
                                        }
                                        if (objK != null) {
                                            m0Var3.n(obj3, objK);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    i12 = i13;
                                    obj2 = obj3;
                                    i10 = i12;
                                    while (i11 < i10) {
                                        objK = k(obj, iArr[i11], objK, m0Var, obj);
                                    }
                                    if (objK != null) {
                                        m0Var3.n(obj2, objK);
                                    }
                                    throw th;
                                }
                            }
                            i16 = i13;
                            obj5 = obj3;
                            iArr2 = iArr;
                            u10 = this;
                        } catch (Throwable th13) {
                            th = th13;
                            i12 = i16;
                            iArr = iArr2;
                            obj3 = obj5;
                        }
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
            } catch (Throwable th15) {
                th = th15;
                i17 = i17;
                i10 = i16;
                iArr = iArr2;
                obj2 = obj5;
                objK = objK;
            }
        }
    }

    public final void t(Object obj, int i10, Object obj2, C1455q c1455q, C1449k c1449k) throws A.a {
        long jO = O(i10) & 1048575;
        Object objH = p0.f14797c.h(jO, obj);
        L l9 = this.f14686p;
        if (objH == null) {
            objH = l9.d();
            p0.o(jO, obj, objH);
        } else if (l9.g(objH)) {
            K kD = l9.d();
            l9.a(kD, objH);
            p0.o(jO, obj, kD);
            objH = kD;
        }
        K kE = l9.e(objH);
        J.a<?, ?> aVarC = l9.c(obj2);
        c1449k.y(2);
        AbstractC1448j abstractC1448j = c1449k.f14768a;
        int iF = abstractC1448j.f(abstractC1448j.w());
        Object objJ = aVarC.f14658b;
        Object obj3 = aVarC.f14660d;
        Object objJ2 = obj3;
        while (true) {
            try {
                int iB = c1449k.b();
                if (iB == Integer.MAX_VALUE || abstractC1448j.c()) {
                    break;
                }
                if (iB == 1) {
                    objJ = c1449k.j(aVarC.f14657a, null, null);
                } else if (iB != 2) {
                    try {
                        if (!c1449k.z()) {
                            throw new A("Unable to parse map entry.");
                        }
                    } catch (A.a unused) {
                        if (!c1449k.z()) {
                            throw new A("Unable to parse map entry.");
                        }
                    }
                } else {
                    objJ2 = c1449k.j(aVarC.f14659c, obj3.getClass(), c1455q);
                }
            } catch (Throwable th) {
                abstractC1448j.e(iF);
                throw th;
            }
        }
        kE.put(objJ, objJ2);
        abstractC1448j.e(iF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(int i10, Object obj, Object obj2) {
        if (o(i10, obj2)) {
            long jO = O(i10) & 1048575;
            Unsafe unsafe = f14670r;
            Object object = unsafe.getObject(obj2, jO);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f14671a[i10] + " is present but null: " + obj2);
            }
            f0 f0VarN = n(i10);
            if (!o(i10, obj)) {
                if (q(object)) {
                    Object objB = f0VarN.b();
                    f0VarN.a(objB, object);
                    unsafe.putObject(obj, jO, objB);
                } else {
                    unsafe.putObject(obj, jO, object);
                }
                J(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jO);
            if (!q(object2)) {
                Object objB2 = f0VarN.b();
                f0VarN.a(objB2, object2);
                unsafe.putObject(obj, jO, objB2);
                object2 = objB2;
            }
            f0VarN.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(int i10, Object obj, Object obj2) {
        int[] iArr = this.f14671a;
        int i11 = iArr[i10];
        if (r(obj2, i11, i10)) {
            long jO = O(i10) & 1048575;
            Unsafe unsafe = f14670r;
            Object object = unsafe.getObject(obj2, jO);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            f0 f0VarN = n(i10);
            if (!r(obj, i11, i10)) {
                if (q(object)) {
                    Object objB = f0VarN.b();
                    f0VarN.a(objB, object);
                    unsafe.putObject(obj, jO, objB);
                } else {
                    unsafe.putObject(obj, jO, object);
                }
                K(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jO);
            if (!q(object2)) {
                Object objB2 = f0VarN.b();
                f0VarN.a(objB2, object2);
                unsafe.putObject(obj, jO, objB2);
                object2 = objB2;
            }
            f0VarN.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object w(int i10, Object obj) {
        f0 f0VarN = n(i10);
        long jO = O(i10) & 1048575;
        if (!o(i10, obj)) {
            return f0VarN.b();
        }
        Object object = f14670r.getObject(obj, jO);
        if (q(object)) {
            return object;
        }
        Object objB = f0VarN.b();
        if (object != null) {
            f0VarN.a(objB, object);
        }
        return objB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object x(T t10, int i10, int i11) {
        f0 f0VarN = n(i11);
        if (!r(t10, i10, i11)) {
            return f0VarN.b();
        }
        Object object = f14670r.getObject(t10, O(i11) & 1048575);
        if (q(object)) {
            return object;
        }
        Object objB = f0VarN.b();
        if (object != null) {
            f0VarN.a(objB, object);
        }
        return objB;
    }
}
