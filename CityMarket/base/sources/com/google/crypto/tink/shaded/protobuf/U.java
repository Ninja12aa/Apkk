package com.google.crypto.tink.shaded.protobuf;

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
public final class U<T> implements e0<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f21230q = new int[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Unsafe f21231r = o0.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f21232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f21233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f21236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f21240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W f21243l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final E f21244m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l0<?, ?> f21245n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r<?> f21246o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final L f21247p;

    /* JADX INFO: compiled from: MessageSchema.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21248a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f21248a = iArr;
            try {
                iArr[WireFormat$FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21248a[WireFormat$FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21248a[WireFormat$FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21248a[WireFormat$FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21248a[WireFormat$FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21248a[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21248a[WireFormat$FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21248a[WireFormat$FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21248a[WireFormat$FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21248a[WireFormat$FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21248a[WireFormat$FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21248a[WireFormat$FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21248a[WireFormat$FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21248a[WireFormat$FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21248a[WireFormat$FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21248a[WireFormat$FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21248a[WireFormat$FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private U(int[] iArr, Object[] objArr, int i10, int i11, Q q10, boolean z10, int[] iArr2, int i12, int i13, W w10, E e10, l0<?, ?> l0Var, r<?> rVar, L l9) {
        this.f21232a = iArr;
        this.f21233b = objArr;
        this.f21234c = i10;
        this.f21235d = i11;
        this.f21238g = q10 instanceof GeneratedMessageLite;
        this.f21237f = rVar != null && rVar.e(q10);
        this.f21239h = z10;
        this.f21240i = iArr2;
        this.f21241j = i12;
        this.f21242k = i13;
        this.f21243l = w10;
        this.f21244m = e10;
        this.f21245n = l0Var;
        this.f21246o = rVar;
        this.f21236e = q10;
        this.f21247p = l9;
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
    public static U C(O o10, W w10, E e10, l0 l0Var, r rVar, L l9) {
        int i10;
        int i11;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i12;
        int i13;
        int iId;
        int iJ;
        int iNumberOfTrailingZeros;
        int iJ2;
        int iJ3;
        int i14;
        int i15;
        int i16;
        Class<?> type;
        C2432z.c cVar;
        Object obj;
        boolean z10;
        char c10;
        int i17;
        if (o10 instanceof d0) {
            return D((d0) o10, w10, e10, l0Var, rVar, l9);
        }
        i0 i0Var = (i0) o10;
        C2427u[] c2427uArr = i0Var.f21316d;
        if (c2427uArr.length == 0) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = c2427uArr[0].f21382d;
            i11 = c2427uArr[c2427uArr.length - 1].f21382d;
        }
        int length = c2427uArr.length;
        int[] iArr4 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i18 = 0;
        int i19 = 0;
        for (C2427u c2427u : c2427uArr) {
            FieldType fieldType = c2427u.f21380b;
            if (fieldType == FieldType.MAP) {
                i18++;
            } else if (fieldType.id() >= 18 && c2427u.f21380b.id() <= 49) {
                i19++;
            }
        }
        int[] iArr5 = i18 > 0 ? new int[i18] : null;
        int[] iArr6 = i19 > 0 ? new int[i19] : null;
        int[] iArr7 = f21230q;
        int[] iArr8 = i0Var.f21315c;
        if (iArr8 == null) {
            iArr8 = iArr7;
        }
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 < c2427uArr.length) {
            C2427u c2427u2 = c2427uArr[i21];
            int i25 = c2427u2.f21382d;
            Field field = c2427u2.f21379a;
            C2427u[] c2427uArr2 = c2427uArr;
            FieldType fieldType2 = c2427u2.f21380b;
            int[] iArr9 = iArr7;
            Z z11 = c2427u2.f21387i;
            if (z11 != null) {
                iId = fieldType2.id() + 51;
                i13 = i11;
                o0.e eVar = o0.f21363c;
                i12 = i10;
                iArr2 = iArr5;
                iArr3 = iArr6;
                iJ2 = (int) eVar.j(z11.f21256b);
                iJ3 = (int) eVar.j(z11.f21255a);
            } else {
                iArr2 = iArr5;
                iArr3 = iArr6;
                i12 = i10;
                i13 = i11;
                o0.e eVar2 = o0.f21363c;
                int iJ4 = (int) eVar2.j(field);
                iId = fieldType2.id();
                if (fieldType2.isList() || fieldType2.isMap()) {
                    Field field2 = c2427u2.f21388j;
                    if (field2 == null) {
                        iJ2 = iJ4;
                        iJ3 = 0;
                    } else {
                        iJ = (int) eVar2.j(field2);
                        iNumberOfTrailingZeros = 0;
                    }
                } else {
                    Field field3 = c2427u2.f21383e;
                    iJ = field3 == null ? 1048575 : (int) eVar2.j(field3);
                    iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(c2427u2.f21384f);
                }
                iJ3 = iJ;
                iJ2 = iJ4;
                iArr4[i22] = c2427u2.f21382d;
                int i26 = i22 + 1;
                if (c2427u2.f21386h) {
                    i14 = 536870912;
                } else {
                    i14 = 0;
                }
                if (c2427u2.f21385g) {
                    i15 = 268435456;
                } else {
                    i15 = 0;
                }
                iArr4[i26] = i15 | i14 | (iId << 20) | iJ2;
                iArr4[i22 + 2] = (iNumberOfTrailingZeros << 20) | iJ3;
                i16 = C2427u.a.f21392a[fieldType2.ordinal()];
                if (i16 == 1 && i16 != 2) {
                    type = (i16 == 3 || i16 == 4) ? c2427u2.f21381c : null;
                } else if (field != null) {
                    type = field.getType();
                } else {
                    type = c2427u2.f21389k;
                }
                cVar = c2427u2.f21391m;
                obj = c2427u2.f21390l;
                if (obj != null) {
                    i17 = (i22 / 3) * 2;
                    objArr[i17] = obj;
                    if (type != null) {
                        objArr[i17 + 1] = type;
                    } else if (cVar != null) {
                        objArr[i17 + 1] = cVar;
                    }
                    z10 = true;
                } else if (type != null) {
                    z10 = true;
                    objArr[((i22 / 3) * 2) + 1] = type;
                } else {
                    z10 = true;
                    if (cVar != null) {
                        objArr[((i22 / 3) * 2) + 1] = cVar;
                    }
                }
                if (i20 < iArr8.length && iArr8[i20] == i25) {
                    iArr8[i20] = i22;
                    i20++;
                }
                if (fieldType2 == FieldType.MAP) {
                    iArr2[i23] = i22;
                    i23++;
                    c10 = 18;
                } else {
                    c10 = 18;
                    if (fieldType2.id() >= 18 && fieldType2.id() <= 49) {
                        iArr3[i24] = (int) o0.f21363c.j(field);
                        i24++;
                    }
                }
                i21++;
                i22 += 3;
                c2427uArr = c2427uArr2;
                iArr7 = iArr9;
                i11 = i13;
                i10 = i12;
                iArr5 = iArr2;
                iArr6 = iArr3;
                i0Var = i0Var;
            }
            iNumberOfTrailingZeros = 0;
            iArr4[i22] = c2427u2.f21382d;
            int i27 = i22 + 1;
            if (c2427u2.f21386h) {
                i14 = 536870912;
            } else {
                i14 = 0;
            }
            if (c2427u2.f21385g) {
                i15 = 268435456;
            } else {
                i15 = 0;
            }
            iArr4[i27] = i15 | i14 | (iId << 20) | iJ2;
            iArr4[i22 + 2] = (iNumberOfTrailingZeros << 20) | iJ3;
            i16 = C2427u.a.f21392a[fieldType2.ordinal()];
            if (i16 == 1) {
                if (field != null) {
                    type = field.getType();
                } else {
                    type = c2427u2.f21389k;
                }
            } else if (field != null) {
                type = field.getType();
            } else {
                type = c2427u2.f21389k;
            }
            cVar = c2427u2.f21391m;
            obj = c2427u2.f21390l;
            if (obj != null) {
                i17 = (i22 / 3) * 2;
                objArr[i17] = obj;
                if (type != null) {
                    objArr[i17 + 1] = type;
                } else if (cVar != null) {
                    objArr[i17 + 1] = cVar;
                }
                z10 = true;
            } else if (type != null) {
                z10 = true;
                objArr[((i22 / 3) * 2) + 1] = type;
            } else {
                z10 = true;
                if (cVar != null) {
                    objArr[((i22 / 3) * 2) + 1] = cVar;
                }
            }
            if (i20 < iArr8.length) {
                iArr8[i20] = i22;
                i20++;
            }
            if (fieldType2 == FieldType.MAP) {
                iArr2[i23] = i22;
                i23++;
                c10 = 18;
            } else {
                c10 = 18;
                if (fieldType2.id() >= 18) {
                    iArr3[i24] = (int) o0.f21363c.j(field);
                    i24++;
                }
            }
            i21++;
            i22 += 3;
            c2427uArr = c2427uArr2;
            iArr7 = iArr9;
            i11 = i13;
            i10 = i12;
            iArr5 = iArr2;
            iArr6 = iArr3;
            i0Var = i0Var;
        }
        i0 i0Var2 = i0Var;
        int[] iArr10 = iArr5;
        int[] iArr11 = iArr6;
        int[] iArr12 = iArr7;
        int i28 = i10;
        int i29 = i11;
        int[] iArr13 = iArr10 == null ? iArr12 : iArr10;
        int[] iArr14 = iArr11 == null ? iArr12 : iArr11;
        int length2 = iArr8.length + iArr13.length + iArr14.length;
        if (length2 > 0) {
            int[] iArr15 = new int[length2];
            System.arraycopy(iArr8, 0, iArr15, 0, iArr8.length);
            System.arraycopy(iArr13, 0, iArr15, iArr8.length, iArr13.length);
            System.arraycopy(iArr14, 0, iArr15, iArr8.length + iArr13.length, iArr14.length);
            iArr = iArr15;
        } else {
            iArr = iArr12;
        }
        return new U(iArr4, objArr, i28, i29, i0Var2.f21317e, true, iArr, iArr8.length, iArr8.length + iArr13.length, w10, e10, l0Var, rVar, l9);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0254  */
    /* JADX WARN: Code duplicated, block: B:123:0x0258  */
    /* JADX WARN: Code duplicated, block: B:126:0x0270  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    public static <T> U<T> D(d0 d0Var, W w10, E e10, l0<?, ?> l0Var, r<?> rVar, L l9) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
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
        int i28;
        int i29;
        Object[] objArr;
        int iObjectFieldOffset;
        int i30;
        int i31;
        int i32;
        int iObjectFieldOffset2;
        Field fieldP;
        int i33;
        char cCharAt9;
        int i34;
        int i35;
        int i36;
        Object obj;
        Field fieldP2;
        int i37;
        Object obj2;
        Field fieldP3;
        int i38;
        char cCharAt10;
        int i39;
        char cCharAt11;
        int i40;
        char cCharAt12;
        int i41;
        char cCharAt13;
        String strE = d0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i10 = i42 + 1;
                if (strE.charAt(i42) < 55296) {
                    break;
                }
                i42 = i10;
            }
        } else {
            i10 = 1;
        }
        int i43 = i10 + 1;
        int iCharAt3 = strE.charAt(i10);
        if (iCharAt3 >= 55296) {
            int i44 = iCharAt3 & 8191;
            int i45 = 13;
            while (true) {
                i41 = i43 + 1;
                cCharAt13 = strE.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            iCharAt3 = i44 | (cCharAt13 << i45);
            i43 = i41;
        }
        if (iCharAt3 == 0) {
            i15 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i14 = 0;
            i13 = 0;
            i12 = 0;
            iArr = f21230q;
            i11 = 0;
        } else {
            int i46 = i43 + 1;
            int iCharAt4 = strE.charAt(i43);
            if (iCharAt4 >= 55296) {
                int i47 = iCharAt4 & 8191;
                int i48 = 13;
                while (true) {
                    i23 = i46 + 1;
                    cCharAt8 = strE.charAt(i46);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i23;
                }
                iCharAt4 = i47 | (cCharAt8 << i48);
                i46 = i23;
            }
            int i49 = i46 + 1;
            int iCharAt5 = strE.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i22 = i49 + 1;
                    cCharAt7 = strE.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i22;
                }
                iCharAt5 = i50 | (cCharAt7 << i51);
                i49 = i22;
            }
            int i52 = i49 + 1;
            int iCharAt6 = strE.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i21 = i52 + 1;
                    cCharAt6 = strE.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i21;
                }
                iCharAt6 = i53 | (cCharAt6 << i54);
                i52 = i21;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strE.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i20 = i55 + 1;
                    cCharAt5 = strE.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i20;
                }
                iCharAt7 = i56 | (cCharAt5 << i57);
                i55 = i20;
            }
            int i58 = i55 + 1;
            iCharAt = strE.charAt(i55);
            if (iCharAt >= 55296) {
                int i59 = iCharAt & 8191;
                int i60 = 13;
                while (true) {
                    i19 = i58 + 1;
                    cCharAt4 = strE.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i19;
                }
                iCharAt = i59 | (cCharAt4 << i60);
                i58 = i19;
            }
            int i61 = i58 + 1;
            iCharAt2 = strE.charAt(i58);
            if (iCharAt2 >= 55296) {
                int i62 = iCharAt2 & 8191;
                int i63 = 13;
                while (true) {
                    i18 = i61 + 1;
                    cCharAt3 = strE.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i18;
                }
                iCharAt2 = i62 | (cCharAt3 << i63);
                i61 = i18;
            }
            int i64 = i61 + 1;
            int iCharAt8 = strE.charAt(i61);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i17 = i64 + 1;
                    cCharAt2 = strE.charAt(i64);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i17;
                }
                iCharAt8 = i65 | (cCharAt2 << i66);
                i64 = i17;
            }
            int i67 = i64 + 1;
            int iCharAt9 = strE.charAt(i64);
            if (iCharAt9 >= 55296) {
                int i68 = iCharAt9 & 8191;
                int i69 = 13;
                while (true) {
                    i16 = i67 + 1;
                    cCharAt = strE.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i16;
                }
                iCharAt9 = i68 | (cCharAt << i69);
                i67 = i16;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            int i70 = (iCharAt4 * 2) + iCharAt5;
            i11 = iCharAt4;
            i12 = iCharAt9;
            i43 = i67;
            i13 = iCharAt7;
            i14 = iCharAt6;
            i15 = i70;
            iArr = iArr2;
        }
        Unsafe unsafe = f21231r;
        Object[] objArrD = d0Var.d();
        Class<?> cls = d0Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i71 = i12 + iCharAt2;
        int i72 = i12;
        int i73 = i71;
        int i74 = 0;
        int i75 = 0;
        while (i43 < length) {
            int i76 = i43 + 1;
            int iCharAt10 = strE.charAt(i43);
            if (iCharAt10 >= c10) {
                int i77 = iCharAt10 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i40 = i78 + 1;
                    cCharAt12 = strE.charAt(i78);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i77 |= (cCharAt12 & 8191) << i79;
                    i79 += 13;
                    i78 = i40;
                }
                iCharAt10 = i77 | (cCharAt12 << i79);
                i24 = i40;
            } else {
                i24 = i76;
            }
            int i80 = i24 + 1;
            int iCharAt11 = strE.charAt(i24);
            if (iCharAt11 >= c10) {
                int i81 = iCharAt11 & 8191;
                int i82 = i80;
                int i83 = 13;
                while (true) {
                    i39 = i82 + 1;
                    cCharAt11 = strE.charAt(i82);
                    i25 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i81 |= (cCharAt11 & 8191) << i83;
                    i83 += 13;
                    i82 = i39;
                    length = i25;
                }
                iCharAt11 = i81 | (cCharAt11 << i83);
                i26 = i39;
            } else {
                i25 = length;
                i26 = i80;
            }
            int i84 = iCharAt11 & C2606t1.f25309c;
            int i85 = i13;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            if (i84 >= 51) {
                int i86 = i26 + 1;
                int iCharAt12 = strE.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i87 = iCharAt12 & 8191;
                    int i88 = 13;
                    while (true) {
                        i38 = i86 + 1;
                        cCharAt10 = strE.charAt(i86);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i87 |= (cCharAt10 & 8191) << i88;
                        i88 += 13;
                        i86 = i38;
                        c11 = 55296;
                    }
                    iCharAt12 = i87 | (cCharAt10 << i88);
                    i86 = i38;
                }
                int i89 = i84 - 51;
                int i90 = i86;
                if (i89 == 9 || i89 == 17) {
                    i35 = i15 + 1;
                    objArr2[((i75 / 3) * 2) + 1] = objArrD[i15];
                } else {
                    if (i89 == 12 && (d0Var.c().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i35 = i15 + 1;
                        objArr2[((i75 / 3) * 2) + 1] = objArrD[i15];
                    }
                    i36 = iCharAt12 * 2;
                    obj = objArrD[i36];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = P(cls, (String) obj);
                        objArrD[i36] = fieldP2;
                    }
                    int i91 = i14;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                    i37 = i36 + 1;
                    obj2 = objArrD[i37];
                    int i92 = i15;
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = P(cls, (String) obj2);
                        objArrD[i37] = fieldP3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                    i27 = i92;
                    i30 = i90;
                    i29 = iCharAt10;
                    i28 = i91;
                    objArr = objArrD;
                    i32 = iObjectFieldOffset3;
                    i31 = 0;
                }
                i15 = i35;
                i36 = iCharAt12 * 2;
                obj = objArrD[i36];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = P(cls, (String) obj);
                    objArrD[i36] = fieldP2;
                }
                int i93 = i14;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP2);
                i37 = i36 + 1;
                obj2 = objArrD[i37];
                int i94 = i15;
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = P(cls, (String) obj2);
                    objArrD[i37] = fieldP3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                i27 = i94;
                i30 = i90;
                i29 = iCharAt10;
                i28 = i93;
                objArr = objArrD;
                i32 = iObjectFieldOffset4;
                i31 = 0;
            } else {
                int i95 = i14;
                i27 = i15 + 1;
                Field fieldP4 = P(cls, (String) objArrD[i15]);
                i28 = i95;
                if (i84 == 9 || i84 == 17) {
                    i29 = iCharAt10;
                    objArr2[((i75 / 3) * 2) + 1] = fieldP4.getType();
                } else {
                    if (i84 == 27 || i84 == 49) {
                        i29 = iCharAt10;
                        i34 = i15 + 2;
                        objArr2[((i75 / 3) * 2) + 1] = objArrD[i27];
                    } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                        i29 = iCharAt10;
                        if (d0Var.c() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i34 = i15 + 2;
                            objArr2[((i75 / 3) * 2) + 1] = objArrD[i27];
                        }
                    } else if (i84 == 50) {
                        int i96 = i72 + 1;
                        iArr[i72] = i75;
                        int i97 = (i75 / 3) * 2;
                        int i98 = i15 + 2;
                        objArr2[i97] = objArrD[i27];
                        if ((iCharAt11 & 2048) != 0) {
                            i27 = i15 + 3;
                            objArr2[i97 + 1] = objArrD[i98];
                            i29 = iCharAt10;
                            i72 = i96;
                        } else {
                            i72 = i96;
                            i27 = i98;
                            i29 = iCharAt10;
                        }
                    } else {
                        i29 = iCharAt10;
                    }
                    i27 = i34;
                }
                objArr = objArrD;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldP4);
                if ((iCharAt11 & 4096) == 0 || i84 > 17) {
                    iObjectFieldOffset = 1048575;
                    i30 = i26;
                    i31 = 0;
                } else {
                    i30 = i26 + 1;
                    int iCharAt13 = strE.charAt(i26);
                    if (iCharAt13 >= 55296) {
                        int i99 = iCharAt13 & 8191;
                        int i100 = 13;
                        while (true) {
                            i33 = i30 + 1;
                            cCharAt9 = strE.charAt(i30);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i99 |= (cCharAt9 & 8191) << i100;
                            i100 += 13;
                            i30 = i33;
                        }
                        iCharAt13 = i99 | (cCharAt9 << i100);
                        i30 = i33;
                    }
                    int i101 = (iCharAt13 / 32) + (i11 * 2);
                    Object obj3 = objArr[i101];
                    if (obj3 instanceof Field) {
                        fieldP = (Field) obj3;
                    } else {
                        fieldP = P(cls, (String) obj3);
                        objArr[i101] = fieldP;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP);
                    i31 = iCharAt13 % 32;
                }
                if (i84 >= 18 && i84 <= 49) {
                    iArr[i73] = iObjectFieldOffset5;
                    i73++;
                }
                int i102 = iObjectFieldOffset;
                i32 = iObjectFieldOffset5;
                iObjectFieldOffset2 = i102;
            }
            int i103 = i75 + 1;
            iArr3[i75] = i29;
            int i104 = i75 + 2;
            String str = strE;
            Class<?> cls2 = cls;
            iArr3[i103] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i84 << 20) | i32;
            i75 += 3;
            iArr3[i104] = (i31 << 20) | iObjectFieldOffset2;
            objArrD = objArr;
            i15 = i27;
            i43 = i30;
            i13 = i85;
            i74 = i74;
            length = i25;
            strE = str;
            cls = cls2;
            i14 = i28;
            c10 = 55296;
        }
        return new U<>(iArr3, objArr2, i14, i13, d0Var.b(), false, iArr, i12, i71, w10, e10, l0Var, rVar, l9);
    }

    public static long E(int i10) {
        return i10 & 1048575;
    }

    public static int F(long j10, Object obj) {
        return ((Integer) o0.f21363c.i(j10, obj)).intValue();
    }

    public static long G(long j10, Object obj) {
        return ((Long) o0.f21363c.i(j10, obj)).longValue();
    }

    public static Field P(Class<?> cls, String str) {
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
            StringBuilder sbM = B.l.m("Field ", str, " for ", name, " not found. Known fields are ");
            sbM.append(string);
            throw new RuntimeException(sbM.toString(), e10);
        }
    }

    public static int V(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void Z(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            ((C2420m) writer).f21351a.N(i10, (String) obj);
        } else {
            ((C2420m) writer).c(i10, (AbstractC2416i) obj);
        }
    }

    public static void l(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int m(byte[] bArr, int i10, int i11, WireFormat$FieldType wireFormat$FieldType, Class cls, C2412e.b bVar) {
        switch (a.f21248a[wireFormat$FieldType.ordinal()]) {
            case 1:
                int I10 = C2412e.I(bArr, i10, bVar);
                bVar.f21274c = Boolean.valueOf(bVar.f21273b != 0);
                return I10;
            case 2:
                return C2412e.b(bArr, i10, bVar);
            case 3:
                bVar.f21274c = Double.valueOf(C2412e.d(i10, bArr));
                return i10 + 8;
            case 4:
            case 5:
                bVar.f21274c = Integer.valueOf(C2412e.g(i10, bArr));
                return i10 + 4;
            case 6:
            case 7:
                bVar.f21274c = Long.valueOf(C2412e.i(i10, bArr));
                return i10 + 8;
            case 8:
                bVar.f21274c = Float.valueOf(C2412e.k(i10, bArr));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int iG = C2412e.G(bArr, i10, bVar);
                bVar.f21274c = Integer.valueOf(bVar.f21272a);
                return iG;
            case 12:
            case 13:
                int I11 = C2412e.I(bArr, i10, bVar);
                bVar.f21274c = Long.valueOf(bVar.f21273b);
                return I11;
            case 14:
                return C2412e.n(b0.f21257c.a(cls), bArr, i10, i11, bVar);
            case 15:
                int iG2 = C2412e.G(bArr, i10, bVar);
                bVar.f21274c = Integer.valueOf(AbstractC2417j.b(bVar.f21272a));
                return iG2;
            case 16:
                int I12 = C2412e.I(bArr, i10, bVar);
                bVar.f21274c = Long.valueOf(AbstractC2417j.c(bVar.f21273b));
                return I12;
            case 17:
                return C2412e.D(bArr, i10, bVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    public static m0 r(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        m0 m0Var = generatedMessageLite.unknownFields;
        if (m0Var != m0.f21352f) {
            return m0Var;
        }
        m0 m0VarD = m0.d();
        generatedMessageLite.unknownFields = m0VarD;
        return m0VarD;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).x();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object A(int i10, Object obj) {
        e0 e0VarQ = q(i10);
        long jW = W(i10) & 1048575;
        if (!s(i10, obj)) {
            return e0VarQ.b();
        }
        Object object = f21231r.getObject(obj, jW);
        if (u(object)) {
            return object;
        }
        Object objB = e0VarQ.b();
        if (object != null) {
            e0VarQ.a(objB, object);
        }
        return objB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object B(T t10, int i10, int i11) {
        e0 e0VarQ = q(i11);
        if (!v(t10, i10, i11)) {
            return e0VarQ.b();
        }
        Object object = f21231r.getObject(t10, W(i11) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objB = e0VarQ.b();
        if (object != null) {
            e0VarQ.a(objB, object);
        }
        return objB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> int H(T t10, byte[] bArr, int i10, int i11, int i12, long j10, C2412e.b bVar) throws A {
        Unsafe unsafe = f21231r;
        Object objP = p(i12);
        Object object = unsafe.getObject(t10, j10);
        L l9 = this.f21247p;
        if (l9.g(object)) {
            K kD = l9.d();
            l9.a(kD, object);
            unsafe.putObject(t10, j10, kD);
            object = kD;
        }
        J.a<?, ?> aVarC = l9.c(objP);
        K kE = l9.e(object);
        int iG = C2412e.G(bArr, i10, bVar);
        int i13 = bVar.f21272a;
        if (i13 < 0 || i13 > i11 - iG) {
            throw A.g();
        }
        int i14 = iG + i13;
        K k10 = aVarC.f21218b;
        V v10 = aVarC.f21220d;
        Object obj = k10;
        Object obj2 = v10;
        while (iG < i14) {
            int iF = iG + 1;
            int i15 = bArr[iG];
            if (i15 < 0) {
                iF = C2412e.F(i15, bArr, iF, bVar);
                i15 = bVar.f21272a;
            }
            int i16 = i15 >>> 3;
            int i17 = i15 & 7;
            if (i16 != 1) {
                if (i16 == 2 && i17 == aVarC.f21219c.getWireType()) {
                    iG = m(bArr, iF, i11, aVarC.f21219c, v10.getClass(), bVar);
                    obj2 = bVar.f21274c;
                } else {
                    iG = C2412e.M(i15, bArr, iF, i11, bVar);
                }
            } else if (i17 == aVarC.f21217a.getWireType()) {
                iG = m(bArr, iF, i11, aVarC.f21217a, null, bVar);
                obj = bVar.f21274c;
            } else {
                iG = C2412e.M(i15, bArr, iF, i11, bVar);
            }
        }
        if (iG != i14) {
            throw A.f();
        }
        kE.put(obj, obj2);
        return i14;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0381 A[PHI: r0 r17 r25 r27
      0x0381: PHI (r0v41 int) = (r0v36 int), (r0v38 int), (r0v43 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x0381: PHI (r17v5 int) = (r17v3 int), (r17v3 int), (r17v6 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x0381: PHI (r25v5 int) = (r25v3 int), (r25v3 int), (r25v7 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x0381: PHI (r27v8 sun.misc.Unsafe) = (r27v6 sun.misc.Unsafe), (r27v6 sun.misc.Unsafe), (r27v9 sun.misc.Unsafe) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x039b A[PHI: r0 r17 r25 r27
      0x039b: PHI (r0v39 int) = (r0v36 int), (r0v38 int), (r0v43 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r17v4 int) = (r17v3 int), (r17v3 int), (r17v6 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r25v4 int) = (r25v3 int), (r25v3 int), (r25v7 int) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r27v7 sun.misc.Unsafe) = (r27v6 sun.misc.Unsafe), (r27v6 sun.misc.Unsafe), (r27v9 sun.misc.Unsafe) binds: [B:138:0x03e9, B:134:0x03c8, B:125:0x037f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0406  */
    /* JADX WARN: Code duplicated, block: B:149:0x0420  */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00b3. Please report as an issue. */
    public final int I(T t10, byte[] bArr, int i10, int i11, int i12, C2412e.b bVar) {
        Unsafe unsafe;
        int i13;
        U<T> u10;
        int i14;
        int i15;
        T t11;
        int i16;
        int iF;
        int i17;
        int iS;
        int iS2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        byte[] bArr2;
        int i29;
        int i30;
        byte[] bArr3;
        int i31;
        U<T> u11 = this;
        t10 = t10;
        bArr = bArr;
        i11 = i11;
        int i32 = i12;
        C2412e.b bVar2 = bVar;
        l(t10);
        Unsafe unsafe2 = f21231r;
        int iE = i10;
        int i33 = -1;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = 1048575;
        while (true) {
            if (iE < i11) {
                int i38 = iE + 1;
                byte b10 = bArr[iE];
                if (b10 < 0) {
                    iF = C2412e.F(b10, bArr, i38, bVar2);
                    i16 = bVar2.f21272a;
                } else {
                    i16 = b10;
                    iF = i38;
                }
                int i39 = i16 >>> 3;
                int i40 = i16 & 7;
                int i41 = u11.f21235d;
                int i42 = iF;
                int i43 = u11.f21234c;
                int i44 = i16;
                if (i39 > i33) {
                    iS2 = (i39 < i43 || i39 > i41) ? -1 : u11.S(i39, i34 / 3);
                    i18 = -1;
                    i17 = 0;
                } else {
                    if (i39 < i43 || i39 > i41) {
                        i17 = 0;
                        iS = -1;
                    } else {
                        i17 = 0;
                        iS = u11.S(i39, 0);
                    }
                    iS2 = iS;
                    i18 = -1;
                }
                if (iS2 == i18) {
                    i19 = i42;
                    i20 = i36;
                    i37 = i37;
                    i21 = i17;
                    i22 = i39;
                    unsafe = unsafe2;
                    i23 = i32;
                } else {
                    int[] iArr = u11.f21232a;
                    int i45 = iArr[iS2 + 1];
                    int iV = V(i45);
                    long j10 = i45 & 1048575;
                    if (iV <= 17) {
                        int i46 = iArr[iS2 + 2];
                        int i47 = 1 << (i46 >>> 20);
                        int i48 = i46 & 1048575;
                        if (i48 != i37) {
                            if (i37 != 1048575) {
                                unsafe2.putInt(t10, i37, i36);
                                i31 = 1048575;
                            } else {
                                i31 = 1048575;
                            }
                            i37 = i48;
                            i25 = i48 == i31 ? 0 : unsafe2.getInt(t10, i48);
                        } else {
                            i25 = i36;
                            i37 = i37;
                        }
                        switch (iV) {
                            case 0:
                                i26 = i42;
                                i27 = iS2;
                                i28 = i39;
                                bArr2 = bArr;
                                if (i40 == 1) {
                                    o0.o(t10, j10, C2412e.d(i26, bArr2));
                                    iE = i26 + 8;
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr2;
                                    i34 = i27;
                                    i35 = i44;
                                    i37 = i37;
                                    i32 = i12;
                                } else {
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23 || i23 == 0) {
                                        int i49 = i23;
                                        if (this.f21237f || bVar.f21275d == C2424q.a()) {
                                            iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                        } else {
                                            iE = C2412e.f(i15, bArr, i19, i11, t10, this.f21236e, this.f21245n, bVar);
                                        }
                                        i35 = i15;
                                        u11 = this;
                                        bVar2 = bVar;
                                        i33 = i22;
                                        i36 = i20;
                                        i37 = i37;
                                        i34 = i21;
                                        i32 = i49;
                                        unsafe2 = unsafe;
                                    } else {
                                        u10 = this;
                                        i13 = i23;
                                        i14 = i19;
                                        i36 = i20;
                                        i37 = i37;
                                    }
                                }
                                break;
                            case 1:
                                i26 = i42;
                                i27 = iS2;
                                i28 = i39;
                                bArr2 = bArr;
                                if (i40 == 5) {
                                    o0.p(t10, j10, C2412e.k(i26, bArr2));
                                    iE = i26 + 4;
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr2;
                                    i34 = i27;
                                    i35 = i44;
                                    i37 = i37;
                                    i32 = i12;
                                } else {
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i410 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i410;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 2:
                            case 3:
                                i26 = i42;
                                i27 = iS2;
                                i28 = i39;
                                bArr2 = bArr;
                                if (i40 == 0) {
                                    int I10 = C2412e.I(bArr2, i26, bVar2);
                                    unsafe2.putLong(t10, j10, bVar2.f21273b);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    iE = I10;
                                    bArr = bArr2;
                                    i34 = i27;
                                    i35 = i44;
                                    i37 = i37;
                                    i32 = i12;
                                } else {
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i411 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i411;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 4:
                            case 11:
                                i26 = i42;
                                i27 = iS2;
                                i28 = i39;
                                bArr2 = bArr;
                                if (i40 == 0) {
                                    iE = C2412e.G(bArr2, i26, bVar2);
                                    unsafe2.putInt(t10, j10, bVar2.f21272a);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr2;
                                    i34 = i27;
                                    i35 = i44;
                                    i37 = i37;
                                    i32 = i12;
                                } else {
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i412 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i412;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 5:
                            case 14:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr2 = bArr;
                                if (i40 == 1) {
                                    i44 = i30;
                                    i26 = i29;
                                    unsafe2.putLong(t10, j10, C2412e.i(i29, bArr2));
                                    iE = i26 + 8;
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr2;
                                    i34 = i27;
                                    i35 = i44;
                                    i37 = i37;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i413 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i413;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 6:
                            case 13:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 5) {
                                    unsafe2.putInt(t10, j10, C2412e.g(i29, bArr3));
                                    iE = i29 + 4;
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i414 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i414;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 7:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 0) {
                                    iE = C2412e.I(bArr3, i29, bVar2);
                                    o0.k(t10, j10, bVar2.f21273b != 0);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i415 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i415;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 8:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 2) {
                                    iE = (i45 & 536870912) != 0 ? C2412e.D(bArr3, i29, bVar2) : C2412e.A(bArr3, i29, bVar2);
                                    unsafe2.putObject(t10, j10, bVar2.f21274c);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i416 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i416;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 9:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 2) {
                                    Object objA = u11.A(i27, t10);
                                    iE = C2412e.L(objA, u11.q(i27), bArr, i29, i11, bVar);
                                    u11.T(i27, t10, objA);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i417 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i417;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 10:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 2) {
                                    iE = C2412e.b(bArr3, i29, bVar2);
                                    unsafe2.putObject(t10, j10, bVar2.f21274c);
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i418 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i418;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 12:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                if (i40 == 0) {
                                    int iG = C2412e.G(bArr, i29, bVar2);
                                    int i50 = bVar2.f21272a;
                                    C2432z.c cVarO = u11.o(i27);
                                    if ((i45 & Integer.MIN_VALUE) == 0 || cVarO == null || cVarO.a(i50)) {
                                        unsafe2.putInt(t10, j10, i50);
                                        i36 = i25 | i47;
                                        iE = iG;
                                        bArr = bArr;
                                        i34 = i27;
                                        i35 = i30;
                                        i33 = i28;
                                        i11 = i11;
                                        i32 = i12;
                                    } else {
                                        r(t10).e(i30, Long.valueOf(i50));
                                        iE = iG;
                                        i34 = i27;
                                        i36 = i25;
                                        i35 = i30;
                                        i37 = i37;
                                        i33 = i28;
                                        i11 = i11;
                                        i32 = i12;
                                        bArr = bArr;
                                    }
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i419 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i419;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 15:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 0) {
                                    iE = C2412e.G(bArr3, i29, bVar2);
                                    unsafe2.putInt(t10, j10, AbstractC2417j.b(bVar2.f21272a));
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i4110 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i4110;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 16:
                                i29 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i30 = i44;
                                bArr3 = bArr;
                                if (i40 == 0) {
                                    int I11 = C2412e.I(bArr3, i29, bVar2);
                                    unsafe2.putLong(t10, j10, AbstractC2417j.c(bVar2.f21273b));
                                    i36 = i25 | i47;
                                    i33 = i28;
                                    iE = I11;
                                    bArr = bArr3;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i44 = i30;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i4111 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i4111;
                                    unsafe2 = unsafe;
                                }
                                break;
                            case 17:
                                if (i40 == 3) {
                                    Object objA2 = u11.A(iS2, t10);
                                    i27 = iS2;
                                    i30 = i44;
                                    iE = C2412e.K(objA2, u11.q(iS2), bArr, i42, i11, (i39 << 3) | 4, bVar);
                                    u11.T(i27, t10, objA2);
                                    i36 = i25 | i47;
                                    bArr = bArr;
                                    i33 = i39;
                                    i34 = i27;
                                    i35 = i30;
                                    i11 = i11;
                                    i32 = i12;
                                } else {
                                    i29 = i42;
                                    i27 = iS2;
                                    i28 = i39;
                                    i26 = i29;
                                    i22 = i28;
                                    i23 = i12;
                                    unsafe = unsafe2;
                                    i21 = i27;
                                    i20 = i25;
                                    i19 = i26;
                                    i15 = i44;
                                    if (i15 == i23) {
                                    }
                                    int i4112 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i4112;
                                    unsafe2 = unsafe;
                                }
                                break;
                            default:
                                i26 = i42;
                                i27 = iS2;
                                i28 = i39;
                                i22 = i28;
                                i23 = i12;
                                unsafe = unsafe2;
                                i21 = i27;
                                i20 = i25;
                                i19 = i26;
                                i15 = i44;
                                if (i15 == i23) {
                                }
                                int i4113 = i23;
                                if (this.f21237f) {
                                    iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                } else {
                                    iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                }
                                i35 = i15;
                                u11 = this;
                                bVar2 = bVar;
                                i33 = i22;
                                i36 = i20;
                                i37 = i37;
                                i34 = i21;
                                i32 = i4113;
                                unsafe2 = unsafe;
                                break;
                        }
                    } else {
                        int i51 = iS2;
                        if (iV != 27) {
                            i20 = i36;
                            i37 = i37;
                            if (iV <= 49) {
                                i22 = i39;
                                unsafe = unsafe2;
                                i21 = i51;
                                iE = K(t10, bArr, i42, i11, i44, i39, i40, i51, i45, iV, j10, bVar);
                                if (iE != i42) {
                                    u11 = this;
                                    i32 = i12;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i35 = i44;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                } else {
                                    i19 = iE;
                                    i15 = i44;
                                    i23 = i12;
                                    if (i15 == i23) {
                                    }
                                    int i4114 = i23;
                                    if (this.f21237f) {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    } else {
                                        iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                    }
                                    i35 = i15;
                                    u11 = this;
                                    bVar2 = bVar;
                                    i33 = i22;
                                    i36 = i20;
                                    i37 = i37;
                                    i34 = i21;
                                    i32 = i4114;
                                }
                                unsafe2 = unsafe;
                            } else {
                                i22 = i39;
                                unsafe = unsafe2;
                                i21 = i51;
                                i24 = i42;
                                if (iV != 50) {
                                    iE = J(t10, bArr, i24, i11, i44, i22, i40, i45, iV, j10, i21, bVar);
                                    if (iE != i24) {
                                        u11 = this;
                                        i32 = i12;
                                        bVar2 = bVar;
                                        i33 = i22;
                                        i35 = i44;
                                        i36 = i20;
                                        i37 = i37;
                                        i34 = i21;
                                    } else {
                                        i19 = iE;
                                        i15 = i44;
                                        i23 = i12;
                                        if (i15 == i23) {
                                        }
                                        int i4115 = i23;
                                        if (this.f21237f) {
                                            iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                        } else {
                                            iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                        }
                                        i35 = i15;
                                        u11 = this;
                                        bVar2 = bVar;
                                        i33 = i22;
                                        i36 = i20;
                                        i37 = i37;
                                        i34 = i21;
                                        i32 = i4115;
                                    }
                                    unsafe2 = unsafe;
                                } else if (i40 == 2) {
                                    iE = H(t10, bArr, i24, i11, i21, j10, bVar);
                                    if (iE != i24) {
                                        u11 = this;
                                        i32 = i12;
                                        bVar2 = bVar;
                                        i33 = i22;
                                        i35 = i44;
                                        i36 = i20;
                                        i37 = i37;
                                        i34 = i21;
                                    } else {
                                        i19 = iE;
                                        i15 = i44;
                                        i23 = i12;
                                        if (i15 == i23) {
                                        }
                                        int i4116 = i23;
                                        if (this.f21237f) {
                                            iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                        } else {
                                            iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                                        }
                                        i35 = i15;
                                        u11 = this;
                                        bVar2 = bVar;
                                        i33 = i22;
                                        i36 = i20;
                                        i37 = i37;
                                        i34 = i21;
                                        i32 = i4116;
                                    }
                                    unsafe2 = unsafe;
                                }
                            }
                        } else if (i40 == 2) {
                            C2432z.d dVarM = (C2432z.d) unsafe2.getObject(t10, j10);
                            if (!dVarM.r()) {
                                int size = dVarM.size();
                                dVarM = dVarM.m(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t10, j10, dVarM);
                            }
                            i37 = i37;
                            iE = C2412e.o(u11.q(i51), i44, bArr, i42, i11, dVarM, bVar);
                            i33 = i39;
                            i11 = i11;
                            bArr = bArr;
                            i34 = i51;
                            i35 = i44;
                            i36 = i36;
                            i37 = i37;
                            i32 = i12;
                        } else {
                            i20 = i36;
                            i37 = i37;
                            i22 = i39;
                            unsafe = unsafe2;
                            i21 = i51;
                            i24 = i42;
                        }
                        i23 = i12;
                        i19 = i24;
                    }
                }
                i15 = i44;
                if (i15 == i23) {
                }
                int i4117 = i23;
                if (this.f21237f) {
                    iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                } else {
                    iE = C2412e.E(i15, bArr, i19, i11, r(t10), bVar);
                }
                i35 = i15;
                u11 = this;
                bVar2 = bVar;
                i33 = i22;
                i36 = i20;
                i37 = i37;
                i34 = i21;
                i32 = i4117;
                unsafe2 = unsafe;
            } else {
                unsafe = unsafe2;
                i13 = i32;
                u10 = u11;
                i14 = iE;
                i15 = i35;
            }
        }
        if (i37 != 1048575) {
            t11 = t10;
            unsafe.putInt(t11, i37, i36);
        } else {
            t11 = t10;
        }
        m0 m0Var = null;
        for (int i52 = u10.f21241j; i52 < u10.f21242k; i52++) {
            m0Var = (m0) n(t10, u10.f21240i[i52], m0Var, u10.f21245n, t10);
        }
        if (m0Var != null) {
            u10.f21245n.n(t11, m0Var);
        }
        if (i13 == 0) {
            if (i14 != i11) {
                throw A.f();
            }
        } else if (i14 > i11 || i15 != i13) {
            throw A.f();
        }
        return i14;
    }

    public final int J(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C2412e.b bVar) throws A {
        Unsafe unsafe = f21231r;
        long j11 = this.f21232a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Double.valueOf(C2412e.d(i10, bArr)));
                int i18 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Float.valueOf(C2412e.k(i10, bArr)));
                int i19 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int I10 = C2412e.I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(bVar.f21273b));
                unsafe.putInt(t10, j11, i13);
                return I10;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iG = C2412e.G(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(bVar.f21272a));
                unsafe.putInt(t10, j11, i13);
                return iG;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Long.valueOf(C2412e.i(i10, bArr)));
                int i20 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(C2412e.g(i10, bArr)));
                int i21 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int I11 = C2412e.I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Boolean.valueOf(bVar.f21273b != 0));
                unsafe.putInt(t10, j11, i13);
                return I11;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iG2 = C2412e.G(bArr, i10, bVar);
                int i22 = bVar.f21272a;
                if (i22 == 0) {
                    unsafe.putObject(t10, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !p0.e(iG2, iG2 + i22, bArr)) {
                        throw A.b();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, iG2, i22, C2432z.f21406a));
                    iG2 += i22;
                }
                unsafe.putInt(t10, j11, i13);
                return iG2;
            case AbstractActivityC2525f2.f24701q /* 60 */:
                if (i14 != 2) {
                    return i10;
                }
                Object objB = B(t10, i13, i17);
                int iL = C2412e.L(objB, q(i17), bArr, i10, i11, bVar);
                U(t10, i13, i17, objB);
                return iL;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                if (i14 != 2) {
                    return i10;
                }
                int iB = C2412e.b(bArr, i10, bVar);
                unsafe.putObject(t10, j10, bVar.f21274c);
                unsafe.putInt(t10, j11, i13);
                return iB;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iG3 = C2412e.G(bArr, i10, bVar);
                int i23 = bVar.f21272a;
                C2432z.c cVarO = o(i17);
                if (cVarO == null || cVarO.a(i23)) {
                    unsafe.putObject(t10, j10, Integer.valueOf(i23));
                    unsafe.putInt(t10, j11, i13);
                } else {
                    r(t10).e(i12, Long.valueOf(i23));
                }
                return iG3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iG4 = C2412e.G(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(AbstractC2417j.b(bVar.f21272a)));
                unsafe.putInt(t10, j11, i13);
                return iG4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int I12 = C2412e.I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(AbstractC2417j.c(bVar.f21273b)));
                unsafe.putInt(t10, j11, i13);
                return I12;
            case 68:
                if (i14 != 3) {
                    return i10;
                }
                Object objB2 = B(t10, i13, i17);
                int iK = C2412e.K(objB2, q(i17), bArr, i10, i11, (i12 & (-8)) | 4, bVar);
                U(t10, i13, i17, objB2);
                return iK;
            default:
                return i10;
        }
    }

    public final int K(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C2412e.b bVar) throws A {
        int iH;
        Unsafe unsafe = f21231r;
        C2432z.d dVarM = (C2432z.d) unsafe.getObject(t10, j11);
        if (!dVarM.r()) {
            dVarM = dVarM.m(dVarM.size() * 2);
            unsafe.putObject(t10, j11, dVarM);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return C2412e.q(bArr, i10, dVarM, bVar);
                }
                return i14 == 1 ? C2412e.e(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case Build.API_LEVELS.API_36 /* 36 */:
                if (i14 == 2) {
                    return C2412e.t(bArr, i10, dVarM, bVar);
                }
                return i14 == 5 ? C2412e.l(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return C2412e.x(bArr, i10, dVarM, bVar);
                }
                return i14 == 0 ? C2412e.J(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case Build.API_LEVELS.API_22 /* 22 */:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return C2412e.w(bArr, i10, dVarM, bVar);
                }
                return i14 == 0 ? C2412e.H(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case Build.API_LEVELS.API_23 /* 23 */:
            case 32:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 46:
                if (i14 == 2) {
                    return C2412e.s(bArr, i10, dVarM, bVar);
                }
                return i14 == 1 ? C2412e.j(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 24:
            case 31:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 45:
                if (i14 == 2) {
                    return C2412e.r(bArr, i10, dVarM, bVar);
                }
                return i14 == 5 ? C2412e.h(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return C2412e.p(bArr, i10, dVarM, bVar);
                }
                return i14 == 0 ? C2412e.a(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? C2412e.B(i12, bArr, i10, i11, dVarM, bVar) : C2412e.C(i12, bArr, i10, i11, dVarM, bVar);
                }
                return i10;
            case 27:
                return i14 == 2 ? C2412e.o(q(i15), i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 28:
                return i14 == 2 ? C2412e.c(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 30:
            case 44:
                if (i14 == 2) {
                    iH = C2412e.w(bArr, i10, dVarM, bVar);
                } else {
                    if (i14 != 0) {
                        return i10;
                    }
                    iH = C2412e.H(i12, bArr, i10, i11, dVarM, bVar);
                }
                f0.A(t10, i13, dVarM, o(i15), null, this.f21245n);
                return iH;
            case Build.API_LEVELS.API_33 /* 33 */:
            case 47:
                if (i14 == 2) {
                    return C2412e.u(bArr, i10, dVarM, bVar);
                }
                return i14 == 0 ? C2412e.y(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case Build.API_LEVELS.API_34 /* 34 */:
            case 48:
                if (i14 == 2) {
                    return C2412e.v(bArr, i10, dVarM, bVar);
                }
                return i14 == 0 ? C2412e.z(i12, bArr, i10, i11, dVarM, bVar) : i10;
            case 49:
                return i14 == 3 ? C2412e.m(q(i15), i12, bArr, i10, i11, dVarM, bVar) : i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(Object obj, long j10, C2418k c2418k, e0 e0Var, C2424q c2424q) throws A.a {
        int iX;
        C2432z.d dVarA = this.f21244m.a(j10, obj);
        int i10 = c2418k.f21340b;
        if ((i10 & 7) != 3) {
            throw A.c();
        }
        do {
            Object objB = e0Var.b();
            c2418k.c(objB, e0Var, c2424q);
            e0Var.c(objB);
            dVarA.add(objB);
            AbstractC2417j abstractC2417j = c2418k.f21339a;
            if (abstractC2417j.e() || c2418k.f21342d != 0) {
                return;
            } else {
                iX = abstractC2417j.x();
            }
        } while (iX == i10);
        c2418k.f21342d = iX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(Object obj, int i10, C2418k c2418k, e0 e0Var, C2424q c2424q) throws A {
        int iX;
        C2432z.d dVarA = this.f21244m.a(i10 & 1048575, obj);
        int i11 = c2418k.f21340b;
        if ((i11 & 7) != 2) {
            throw A.c();
        }
        do {
            Object objB = e0Var.b();
            c2418k.d(objB, e0Var, c2424q);
            e0Var.c(objB);
            dVarA.add(objB);
            AbstractC2417j abstractC2417j = c2418k.f21339a;
            if (abstractC2417j.e() || c2418k.f21342d != 0) {
                return;
            } else {
                iX = abstractC2417j.x();
            }
        } while (iX == i11);
        c2418k.f21342d = iX;
    }

    public final void N(int i10, C2418k c2418k, Object obj) throws A.a {
        if ((536870912 & i10) != 0) {
            c2418k.y(2);
            o0.s(i10 & 1048575, obj, c2418k.f21339a.w());
        } else if (!this.f21238g) {
            o0.s(i10 & 1048575, obj, c2418k.f());
        } else {
            c2418k.y(2);
            o0.s(i10 & 1048575, obj, c2418k.f21339a.v());
        }
    }

    public final void O(int i10, C2418k c2418k, Object obj) throws A.a {
        boolean z10 = (536870912 & i10) != 0;
        E e10 = this.f21244m;
        if (z10) {
            c2418k.u(e10.a(i10 & 1048575, obj), true);
        } else {
            c2418k.u(e10.a(i10 & 1048575, obj), false);
        }
    }

    public final void Q(int i10, Object obj) {
        int i11 = this.f21232a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        o0.q((1 << (i11 >>> 20)) | o0.f21363c.g(j10, obj), j10, obj);
    }

    public final void R(T t10, int i10, int i11) {
        o0.q(i10, this.f21232a[i11 + 2] & 1048575, t10);
    }

    public final int S(int i10, int i11) {
        int[] iArr = this.f21232a;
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

    public final void T(int i10, Object obj, Object obj2) {
        f21231r.putObject(obj, W(i10) & 1048575, obj2);
        Q(i10, obj);
    }

    public final void U(T t10, int i10, int i11, Object obj) {
        f21231r.putObject(t10, W(i11) & 1048575, obj);
        R(t10, i10, i11);
    }

    public final int W(int i10) {
        return this.f21232a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final void X(T t10, Writer writer) {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        boolean z11 = this.f21237f;
        r<?> rVar = this.f21246o;
        if (z11) {
            C2428v<T> c2428vC = rVar.c(t10);
            if (c2428vC.i()) {
                entry = null;
                it = null;
            } else {
                Iterator itL = c2428vC.l();
                entry = (Map.Entry) itL.next();
                it = itL;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.f21232a;
        int length = iArr.length;
        Unsafe unsafe = f21231r;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        while (i17 < length) {
            int iW = W(i17);
            int i18 = iArr[i17];
            int iV = V(iW);
            Map.Entry<?, ?> entry2 = entry;
            if (iV <= 17) {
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
            long j10 = iW & 1048575;
            switch (iV) {
                case 0:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).d(i18, o0.f21363c.e(j10, t10));
                    }
                    break;
                case 1:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).h(i18, o0.f21363c.f(j10, t10));
                    }
                    break;
                case 2:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).k(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 3:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).s(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 4:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).j(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 5:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).g(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 6:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).f(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 7:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).b(i18, o0.f21363c.c(j10, t10));
                    }
                    break;
                case 8:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        Z(i18, unsafe.getObject(t10, j10), writer);
                    }
                    break;
                case 9:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).l(i18, unsafe.getObject(t10, j10), q(i13));
                    }
                    break;
                case 10:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).c(i18, (AbstractC2416i) unsafe.getObject(t10, j10));
                    }
                    break;
                case 11:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).r(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 12:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).e(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 13:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).n(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 14:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).o(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 15:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).p(i18, unsafe.getInt(t10, j10));
                    }
                    break;
                case 16:
                    entry2 = entry2;
                    it = it;
                    iArr = iArr;
                    length = length;
                    i13 = i17;
                    if (t(t10, i13, i11, i10, i12)) {
                        ((C2420m) writer).q(i18, unsafe.getLong(t10, j10));
                    }
                    break;
                case 17:
                    iArr = iArr;
                    length = length;
                    entry2 = entry2;
                    it = it;
                    i13 = i17;
                    if (t(t10, i17, i11, i10, i12)) {
                        ((C2420m) writer).i(i18, unsafe.getObject(t10, j10), q(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    f0.G(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    z10 = false;
                    f0.K(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 20:
                    z10 = false;
                    f0.N(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 21:
                    z10 = false;
                    f0.V(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    z10 = false;
                    f0.M(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    z10 = false;
                    f0.J(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 24:
                    z10 = false;
                    f0.I(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 25:
                    z10 = false;
                    f0.E(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 26:
                    f0.T(iArr[i17], (List) unsafe.getObject(t10, j10), writer);
                    i13 = i17;
                    break;
                case 27:
                    f0.O(iArr[i17], (List) unsafe.getObject(t10, j10), writer, q(i17));
                    i13 = i17;
                    break;
                case 28:
                    f0.F(iArr[i17], (List) unsafe.getObject(t10, j10), writer);
                    i13 = i17;
                    break;
                case 29:
                    z10 = false;
                    f0.U(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 30:
                    z10 = false;
                    f0.H(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 31:
                    z10 = false;
                    f0.P(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 32:
                    z10 = false;
                    f0.Q(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    z10 = false;
                    f0.R(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    z10 = false;
                    f0.S(iArr[i17], (List) unsafe.getObject(t10, j10), writer, false);
                    i13 = i17;
                    break;
                case 35:
                    f0.G(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    f0.K(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 37:
                    f0.N(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 38:
                    f0.V(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 39:
                    f0.M(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    f0.J(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    f0.I(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 42:
                    f0.E(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 43:
                    f0.U(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 44:
                    f0.H(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 45:
                    f0.P(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 46:
                    f0.Q(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 47:
                    f0.R(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 48:
                    f0.S(iArr[i17], (List) unsafe.getObject(t10, j10), writer, true);
                    i13 = i17;
                    break;
                case 49:
                    f0.L(iArr[i17], (List) unsafe.getObject(t10, j10), writer, q(i17));
                    i13 = i17;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Y(writer, i18, unsafe.getObject(t10, j10), i17);
                    i13 = i17;
                    break;
                case 51:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).d(i18, ((Double) o0.f21363c.i(j10, t10)).doubleValue());
                    }
                    i13 = i17;
                    break;
                case 52:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).h(i18, ((Float) o0.f21363c.i(j10, t10)).floatValue());
                    }
                    i13 = i17;
                    break;
                case 53:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).k(i18, G(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 54:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).s(i18, G(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 55:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).j(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 56:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).g(i18, G(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 57:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).f(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 58:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).b(i18, ((Boolean) o0.f21363c.i(j10, t10)).booleanValue());
                    }
                    i13 = i17;
                    break;
                case 59:
                    if (v(t10, i18, i17)) {
                        Z(i18, unsafe.getObject(t10, j10), writer);
                    }
                    i13 = i17;
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).l(i18, unsafe.getObject(t10, j10), q(i17));
                    }
                    i13 = i17;
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).c(i18, (AbstractC2416i) unsafe.getObject(t10, j10));
                    }
                    i13 = i17;
                    break;
                case 62:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).r(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 63:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).e(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 64:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).n(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 65:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).o(i18, G(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 66:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).p(i18, F(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 67:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).q(i18, G(j10, t10));
                    }
                    i13 = i17;
                    break;
                case 68:
                    if (v(t10, i18, i17)) {
                        ((C2420m) writer).i(i18, unsafe.getObject(t10, j10), q(i17));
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
        l0<?, ?> l0Var = this.f21245n;
        l0Var.r(l0Var.g(t10), writer);
    }

    public final <K, V> void Y(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            Object objP = p(i11);
            L l9 = this.f21247p;
            J.a<?, ?> aVarC = l9.c(objP);
            K kH = l9.h(obj);
            AbstractC2419l abstractC2419l = ((C2420m) writer).f21351a;
            abstractC2419l.getClass();
            for (Map.Entry<K, V> entry : kH.entrySet()) {
                abstractC2419l.P(i10, 2);
                abstractC2419l.R(J.a(aVarC, entry.getKey(), entry.getValue()));
                J.b(abstractC2419l, aVarC, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void a(T t10, T t11) {
        l(t10);
        t11.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f21232a;
            if (i10 >= iArr.length) {
                Class<?> cls = f0.f21280a;
                l0<?, ?> l0Var = this.f21245n;
                l0Var.o(t10, l0Var.k(l0Var.g(t10), l0Var.g(t11)));
                if (this.f21237f) {
                    f0.B(this.f21246o, t10, t11);
                    return;
                }
                return;
            }
            int iW = W(i10);
            long j10 = 1048575 & iW;
            int i11 = iArr[i10];
            switch (V(iW)) {
                case 0:
                    if (s(i10, t11)) {
                        o0.o(t10, j10, o0.f21363c.e(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 1:
                    if (s(i10, t11)) {
                        o0.p(t10, j10, o0.f21363c.f(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 2:
                    if (s(i10, t11)) {
                        o0.r(t10, j10, o0.f21363c.h(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 3:
                    if (s(i10, t11)) {
                        o0.r(t10, j10, o0.f21363c.h(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 4:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 5:
                    if (s(i10, t11)) {
                        o0.r(t10, j10, o0.f21363c.h(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 6:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 7:
                    if (s(i10, t11)) {
                        o0.k(t10, j10, o0.f21363c.c(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 8:
                    if (s(i10, t11)) {
                        o0.s(j10, t10, o0.f21363c.i(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 9:
                    y(i10, t10, t11);
                    break;
                case 10:
                    if (s(i10, t11)) {
                        o0.s(j10, t10, o0.f21363c.i(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 11:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 12:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 13:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 14:
                    if (s(i10, t11)) {
                        o0.r(t10, j10, o0.f21363c.h(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 15:
                    if (s(i10, t11)) {
                        o0.q(o0.f21363c.g(j10, t11), j10, t10);
                        Q(i10, t10);
                    }
                    break;
                case 16:
                    if (s(i10, t11)) {
                        o0.r(t10, j10, o0.f21363c.h(j10, t11));
                        Q(i10, t10);
                    }
                    break;
                case 17:
                    y(i10, t10, t11);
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
                    this.f21244m.b(j10, t10, t11);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Class<?> cls2 = f0.f21280a;
                    o0.e eVar = o0.f21363c;
                    o0.s(j10, t10, this.f21247p.a(eVar.i(j10, t10), eVar.i(j10, t11)));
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
                    if (v(t11, i11, i10)) {
                        o0.s(j10, t10, o0.f21363c.i(j10, t11));
                        R(t10, i11, i10);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    z(i10, t10, t11);
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(t11, i11, i10)) {
                        o0.s(j10, t10, o0.f21363c.i(j10, t11));
                        R(t10, i11, i10);
                    }
                    break;
                case 68:
                    z(i10, t10, t11);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final T b() {
        return (T) this.f21243l.a(this.f21236e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void c(T t10) {
        if (u(t10)) {
            if (t10 instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
                generatedMessageLite.q();
                generatedMessageLite.p();
                generatedMessageLite.z();
            }
            int[] iArr = this.f21232a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iW = W(i10);
                long j10 = 1048575 & iW;
                int iV = V(iW);
                if (iV != 9) {
                    if (iV != 60 && iV != 68) {
                        switch (iV) {
                            case 17:
                                if (s(i10, t10)) {
                                    q(i10).c(f21231r.getObject(t10, j10));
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
                                this.f21244m.c(j10, t10);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f21231r;
                                Object object = unsafe.getObject(t10, j10);
                                if (object != null) {
                                    unsafe.putObject(t10, j10, this.f21247p.b(object));
                                }
                                break;
                        }
                    } else if (v(t10, iArr[i10], i10)) {
                        q(i10).c(f21231r.getObject(t10, j10));
                    }
                } else if (s(i10, t10)) {
                    q(i10).c(f21231r.getObject(t10, j10));
                }
            }
            this.f21245n.j(t10);
            if (this.f21237f) {
                this.f21246o.f(t10);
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
    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.crypto.tink.shaded.protobuf.e0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.google.crypto.tink.shaded.protobuf.e0] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.crypto.tink.shaded.protobuf.e0] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.google.crypto.tink.shaded.protobuf.e0] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean d(T t10) {
        int i10;
        int i11;
        List list;
        ?? Q10;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f21241j) {
            int i16 = this.f21240i[i15];
            int[] iArr = this.f21232a;
            int i17 = iArr[i16];
            int iW = W(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f21231r.getInt(t10, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                i10 = i13;
                i11 = i14;
            }
            if ((268435456 & iW) != 0 && !t(t10, i16, i10, i11, i20)) {
                return false;
            }
            int iV = V(iW);
            if (iV == 9 || iV == 17) {
                if (t(t10, i16, i10, i11, i20)) {
                    if (!q(i16).d(o0.f21363c.i(iW & 1048575, t10))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iV == 27) {
                list = (List) o0.f21363c.i(iW & 1048575, t10);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Q10 = q(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!Q10.d(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iV == 60 || iV == 68) {
                if (v(t10, i17, i16)) {
                    if (!q(i16).d(o0.f21363c.i(iW & 1048575, t10))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iV == 49) {
                list = (List) o0.f21363c.i(iW & 1048575, t10);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Q10 = q(i16);
                    while (i12 < list.size()) {
                        if (!Q10.d(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iV != 50) {
                continue;
            } else {
                Object objI = o0.f21363c.i(iW & 1048575, t10);
                L l9 = this.f21247p;
                K kH = l9.h(objI);
                if (!kH.isEmpty() && l9.c(p(i16)).f21219c.getJavaType() == WireFormat$JavaType.MESSAGE) {
                    ?? A10 = 0;
                    for (Object obj : kH.values()) {
                        if (A10 == 0) {
                            A10 = A10;
                            A10 = b0.f21257c.a(obj.getClass());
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
        return !this.f21237f || this.f21246o.c(t10).j();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int e(GeneratedMessageLite generatedMessageLite) {
        int i10;
        int iB;
        int i11;
        int[] iArr = this.f21232a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iW = W(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iW;
            int i15 = 1237;
            int iHashCode = 37;
            switch (V(iW)) {
                case 0:
                    i10 = i12 * 53;
                    iB = C2432z.b(Double.doubleToLongBits(o0.f21363c.e(j10, generatedMessageLite)));
                    i12 = iB + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iB = Float.floatToIntBits(o0.f21363c.f(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iB = C2432z.b(o0.f21363c.h(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iB = C2432z.b(o0.f21363c.h(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iB = C2432z.b(o0.f21363c.h(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zC = o0.f21363c.c(j10, generatedMessageLite);
                    Charset charset = C2432z.f21406a;
                    if (zC) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iB = ((String) o0.f21363c.i(j10, generatedMessageLite)).hashCode();
                    i12 = iB + i10;
                    break;
                case 9:
                    Object objI = o0.f21363c.i(j10, generatedMessageLite);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iB = C2432z.b(o0.f21363c.h(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iB = o0.f21363c.g(j10, generatedMessageLite);
                    i12 = iB + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iB = C2432z.b(o0.f21363c.h(j10, generatedMessageLite));
                    i12 = iB + i10;
                    break;
                case 17:
                    Object objI2 = o0.f21363c.i(j10, generatedMessageLite);
                    if (objI2 != null) {
                        iHashCode = objI2.hashCode();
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
                    iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i12 * 53;
                    iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                    i12 = iB + i10;
                    break;
                case 51:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(Double.doubleToLongBits(((Double) o0.f21363c.i(j10, generatedMessageLite)).doubleValue()));
                        i12 = iB + i10;
                    }
                    break;
                case 52:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = Float.floatToIntBits(((Float) o0.f21363c.i(j10, generatedMessageLite)).floatValue());
                        i12 = iB + i10;
                    }
                    break;
                case 53:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(G(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 54:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(G(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 55:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 56:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(G(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 57:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 58:
                    if (v(generatedMessageLite, i14, i13)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) o0.f21363c.i(j10, generatedMessageLite)).booleanValue();
                        Charset charset2 = C2432z.f21406a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = ((String) o0.f21363c.i(j10, generatedMessageLite)).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 62:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 63:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 64:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 65:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(G(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 66:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = F(j10, generatedMessageLite);
                        i12 = iB + i10;
                    }
                    break;
                case 67:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = C2432z.b(G(j10, generatedMessageLite));
                        i12 = iB + i10;
                    }
                    break;
                case 68:
                    if (v(generatedMessageLite, i14, i13)) {
                        i10 = i12 * 53;
                        iB = o0.f21363c.i(j10, generatedMessageLite).hashCode();
                        i12 = iB + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f21245n.g(generatedMessageLite).hashCode() + (i12 * 53);
        return this.f21237f ? (iHashCode2 * 53) + this.f21246o.c(generatedMessageLite).f21394a.hashCode() : iHashCode2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void f(T t10, byte[] bArr, int i10, int i11, C2412e.b bVar) {
        I(t10, bArr, i10, i11, 0, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005e  */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void g(T t10, Writer writer) {
        Iterator itEmptyIterator;
        Map.Entry<?, ?> entry;
        Map.Entry<?, ?> entry2;
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        if (Writer.FieldOrder.ASCENDING != Writer.FieldOrder.DESCENDING) {
            X(t10, writer);
            return;
        }
        l0<?, ?> l0Var = this.f21245n;
        l0Var.r(l0Var.g(t10), writer);
        boolean z10 = this.f21237f;
        r<?> rVar = this.f21246o;
        if (z10) {
            C2428v<T> c2428vC = rVar.c(t10);
            if (c2428vC.f21394a.isEmpty()) {
                itEmptyIterator = null;
                entry = null;
            } else {
                h0<T, Object> h0Var = c2428vC.f21394a;
                itEmptyIterator = h0Var.isEmpty() ? Collections.emptyIterator() : c2428vC.f21396c ? new B.b(new h0.b(h0Var, 0).iterator()) : new h0.b(h0Var, 0).iterator();
                entry = (Map.Entry) itEmptyIterator.next();
            }
        } else {
            itEmptyIterator = null;
            entry = null;
        }
        int[] iArr = this.f21232a;
        int length = iArr.length - 3;
        while (length >= 0) {
            int iW = W(length);
            int i10 = iArr[length];
            while (entry != null && rVar.a(entry) > i10) {
                rVar.j(writer, entry);
                entry = itEmptyIterator.hasNext() ? (Map.Entry) itEmptyIterator.next() : null;
            }
            switch (V(iW)) {
                case 0:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.d(i10, o0.f21363c.e(iW & 1048575, t10));
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 1:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.h(i10, o0.f21363c.f(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 2:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.k(i10, o0.f21363c.h(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 3:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.s(i10, o0.f21363c.h(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 4:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.j(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 5:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.g(i10, o0.f21363c.h(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 6:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.f(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 7:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.b(i10, o0.f21363c.c(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 8:
                    entry2 = entry;
                    if (s(length, t10)) {
                        Z(i10, o0.f21363c.i(iW & 1048575, t10), writer);
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 9:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.l(i10, o0.f21363c.i(iW & 1048575, t10), q(length));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 10:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.c(i10, (AbstractC2416i) o0.f21363c.i(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 11:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.r(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 12:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.e(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 13:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.n(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 14:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.o(i10, o0.f21363c.h(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 15:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.p(i10, o0.f21363c.g(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 16:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.q(i10, o0.f21363c.h(iW & 1048575, t10));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 17:
                    entry2 = entry;
                    if (s(length, t10)) {
                        c2420m.i(i10, o0.f21363c.i(iW & 1048575, t10), q(length));
                    } else {
                        continue;
                    }
                    length -= 3;
                    entry = entry2;
                    break;
                case 18:
                    entry2 = entry;
                    f0.G(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    entry2 = entry;
                    f0.K(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 20:
                    entry2 = entry;
                    f0.N(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 21:
                    entry2 = entry;
                    f0.V(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    entry2 = entry;
                    f0.M(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    entry2 = entry;
                    f0.J(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 24:
                    entry2 = entry;
                    f0.I(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 25:
                    entry2 = entry;
                    f0.E(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 26:
                    entry2 = entry;
                    f0.T(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 27:
                    entry2 = entry;
                    f0.O(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, q(length));
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 28:
                    entry2 = entry;
                    f0.F(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 29:
                    entry2 = entry;
                    f0.U(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 30:
                    entry2 = entry;
                    f0.H(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 31:
                    entry2 = entry;
                    f0.P(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 32:
                    entry2 = entry;
                    f0.Q(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    entry2 = entry;
                    f0.R(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    entry2 = entry;
                    f0.S(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, false);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 35:
                    entry2 = entry;
                    f0.G(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    entry2 = entry;
                    f0.K(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 37:
                    entry2 = entry;
                    f0.N(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 38:
                    entry2 = entry;
                    f0.V(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 39:
                    entry2 = entry;
                    f0.M(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    entry2 = entry;
                    f0.J(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    entry2 = entry;
                    f0.I(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 42:
                    entry2 = entry;
                    f0.E(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 43:
                    entry2 = entry;
                    f0.U(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 44:
                    entry2 = entry;
                    f0.H(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 45:
                    entry2 = entry;
                    f0.P(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 46:
                    entry2 = entry;
                    f0.Q(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 47:
                    entry2 = entry;
                    f0.R(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 48:
                    entry2 = entry;
                    f0.S(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, true);
                    continue;
                    length -= 3;
                    entry = entry2;
                    break;
                case 49:
                    f0.L(iArr[length], (List) o0.f21363c.i(iW & 1048575, t10), writer, q(length));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Y(writer, i10, o0.f21363c.i(iW & 1048575, t10), length);
                    break;
                case 51:
                    if (v(t10, i10, length)) {
                        c2420m.d(i10, ((Double) o0.f21363c.i(iW & 1048575, t10)).doubleValue());
                    }
                    break;
                case 52:
                    if (v(t10, i10, length)) {
                        c2420m.h(i10, ((Float) o0.f21363c.i(iW & 1048575, t10)).floatValue());
                    }
                    break;
                case 53:
                    if (v(t10, i10, length)) {
                        c2420m.k(i10, G(iW & 1048575, t10));
                    }
                    break;
                case 54:
                    if (v(t10, i10, length)) {
                        c2420m.s(i10, G(iW & 1048575, t10));
                    }
                    break;
                case 55:
                    if (v(t10, i10, length)) {
                        c2420m.j(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 56:
                    if (v(t10, i10, length)) {
                        c2420m.g(i10, G(iW & 1048575, t10));
                    }
                    break;
                case 57:
                    if (v(t10, i10, length)) {
                        c2420m.f(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 58:
                    if (v(t10, i10, length)) {
                        c2420m.b(i10, ((Boolean) o0.f21363c.i(iW & 1048575, t10)).booleanValue());
                    }
                    break;
                case 59:
                    if (v(t10, i10, length)) {
                        Z(i10, o0.f21363c.i(iW & 1048575, t10), writer);
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (v(t10, i10, length)) {
                        c2420m.l(i10, o0.f21363c.i(iW & 1048575, t10), q(length));
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (v(t10, i10, length)) {
                        c2420m.c(i10, (AbstractC2416i) o0.f21363c.i(iW & 1048575, t10));
                    }
                    break;
                case 62:
                    if (v(t10, i10, length)) {
                        c2420m.r(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 63:
                    if (v(t10, i10, length)) {
                        c2420m.e(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 64:
                    if (v(t10, i10, length)) {
                        c2420m.n(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 65:
                    if (v(t10, i10, length)) {
                        c2420m.o(i10, G(iW & 1048575, t10));
                    }
                    break;
                case 66:
                    if (v(t10, i10, length)) {
                        c2420m.p(i10, F(iW & 1048575, t10));
                    }
                    break;
                case 67:
                    if (v(t10, i10, length)) {
                        c2420m.q(i10, G(iW & 1048575, t10));
                    }
                    break;
                case 68:
                    if (v(t10, i10, length)) {
                        c2420m.i(i10, o0.f21363c.i(iW & 1048575, t10), q(length));
                    }
                    break;
            }
            entry2 = entry;
            length -= 3;
            entry = entry2;
        }
        while (entry != null) {
            rVar.j(writer, entry);
            entry = itEmptyIterator.hasNext() ? (Map.Entry) itEmptyIterator.next() : null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int h(AbstractC2408a abstractC2408a) {
        int i10;
        int i11;
        int i12;
        int iD;
        int iB;
        int i13;
        int iU;
        int iW;
        Unsafe unsafe = f21231r;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f21232a;
            if (i17 >= iArr.length) {
                l0<?, ?> l0Var = this.f21245n;
                int iH = l0Var.h(l0Var.g(abstractC2408a)) + i18;
                return this.f21237f ? iH + this.f21246o.c(abstractC2408a).h() : iH;
            }
            int iW2 = W(i17);
            int iV = V(iW2);
            int i19 = iArr[i17];
            int i20 = iArr[i17 + 2];
            int i21 = i20 & i14;
            if (iV <= 17) {
                if (i21 != i15) {
                    i16 = i21 == i14 ? 0 : unsafe.getInt(abstractC2408a, i21);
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
            long j10 = iW2 & i14;
            if (iV < FieldType.DOUBLE_LIST_PACKED.id() || iV > FieldType.SINT64_LIST_PACKED.id()) {
                i21 = 0;
            }
            boolean z10 = this.f21239h;
            switch (iV) {
                case 0:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.d(i19);
                        i18 += iD;
                    }
                    break;
                case 1:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.h(i19);
                        i18 += iD;
                    }
                    break;
                case 2:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.k(i19, unsafe.getLong(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 3:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.x(i19, unsafe.getLong(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 4:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.j(i19, unsafe.getInt(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 5:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.g(i19);
                        i18 += iD;
                    }
                    break;
                case 6:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.f(i19);
                        i18 += iD;
                    }
                    break;
                case 7:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.a(i19);
                        i18 += iD;
                    }
                    break;
                case 8:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        Object object = unsafe.getObject(abstractC2408a, j10);
                        iB = object instanceof AbstractC2416i ? AbstractC2419l.b(i19, (AbstractC2416i) object) : AbstractC2419l.s(i19, (String) object);
                        i18 = iB + i18;
                    }
                    break;
                case 9:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = f0.o(i19, unsafe.getObject(abstractC2408a, j10), q(i17));
                        i18 += iD;
                    }
                    break;
                case 10:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.b(i19, (AbstractC2416i) unsafe.getObject(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 11:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.v(i19, unsafe.getInt(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 12:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.e(i19, unsafe.getInt(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 13:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.m(i19);
                        i18 += iD;
                    }
                    break;
                case 14:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.n(i19);
                        i18 += iD;
                    }
                    break;
                case 15:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.o(i19, unsafe.getInt(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 16:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.q(i19, unsafe.getLong(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 17:
                    if (t(abstractC2408a, i17, i10, i11, i12)) {
                        iD = AbstractC2419l.i(i19, (Q) unsafe.getObject(abstractC2408a, j10), q(i17));
                        i18 += iD;
                    }
                    break;
                case 18:
                    iD = f0.h(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    iD = f0.f(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 20:
                    iD = f0.m(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 21:
                    iD = f0.x(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    iD = f0.k(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    iD = f0.h(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 24:
                    iD = f0.f(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 25:
                    iD = f0.a(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 26:
                    iD = f0.u(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 27:
                    iD = f0.p(i19, (List) unsafe.getObject(abstractC2408a, j10), q(i17));
                    i18 += iD;
                    break;
                case 28:
                    iD = f0.c(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 29:
                    iD = f0.v(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 30:
                    iD = f0.d(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 31:
                    iD = f0.f(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 32:
                    iD = f0.h(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    iD = f0.q(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    iD = f0.s(i19, (List) unsafe.getObject(abstractC2408a, j10));
                    i18 += iD;
                    break;
                case 35:
                    i13 = f0.i((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    i13 = f0.g((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 37:
                    i13 = f0.n((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 38:
                    i13 = f0.y((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 39:
                    i13 = f0.l((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    i13 = f0.i((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    i13 = f0.g((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 42:
                    i13 = f0.b((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 43:
                    i13 = f0.w((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 44:
                    i13 = f0.e((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 45:
                    i13 = f0.g((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 46:
                    i13 = f0.i((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 47:
                    i13 = f0.r((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 48:
                    i13 = f0.t((List) unsafe.getObject(abstractC2408a, j10));
                    if (i13 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC2408a, i21, i13);
                        }
                        iU = AbstractC2419l.u(i19);
                        iW = AbstractC2419l.w(i13);
                        i18 += iW + iU + i13;
                    }
                    break;
                case 49:
                    iD = f0.j(i19, (List) unsafe.getObject(abstractC2408a, j10), q(i17));
                    i18 += iD;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iD = this.f21247p.f(i19, unsafe.getObject(abstractC2408a, j10), p(i17));
                    i18 += iD;
                    break;
                case 51:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.d(i19);
                        i18 += iD;
                    }
                    break;
                case 52:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.h(i19);
                        i18 += iD;
                    }
                    break;
                case 53:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.k(i19, G(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 54:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.x(i19, G(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 55:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.j(i19, F(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 56:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.g(i19);
                        i18 += iD;
                    }
                    break;
                case 57:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.f(i19);
                        i18 += iD;
                    }
                    break;
                case 58:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.a(i19);
                        i18 += iD;
                    }
                    break;
                case 59:
                    if (v(abstractC2408a, i19, i17)) {
                        Object object2 = unsafe.getObject(abstractC2408a, j10);
                        iB = object2 instanceof AbstractC2416i ? AbstractC2419l.b(i19, (AbstractC2416i) object2) : AbstractC2419l.s(i19, (String) object2);
                        i18 = iB + i18;
                    }
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = f0.o(i19, unsafe.getObject(abstractC2408a, j10), q(i17));
                        i18 += iD;
                    }
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.b(i19, (AbstractC2416i) unsafe.getObject(abstractC2408a, j10));
                        i18 += iD;
                    }
                    break;
                case 62:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.v(i19, F(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 63:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.e(i19, F(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 64:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.m(i19);
                        i18 += iD;
                    }
                    break;
                case 65:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.n(i19);
                        i18 += iD;
                    }
                    break;
                case 66:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.o(i19, F(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 67:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.q(i19, G(j10, abstractC2408a));
                        i18 += iD;
                    }
                    break;
                case 68:
                    if (v(abstractC2408a, i19, i17)) {
                        iD = AbstractC2419l.i(i19, (Q) unsafe.getObject(abstractC2408a, j10), q(i17));
                        i18 += iD;
                    }
                    break;
            }
            i17 += 3;
            i15 = i10;
            i16 = i11;
            i14 = 1048575;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void i(Object obj, C2418k c2418k, C2424q c2424q) throws Throwable {
        c2424q.getClass();
        l(obj);
        w(this.f21245n, this.f21246o, obj, c2418k, c2424q);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean j(GeneratedMessageLite generatedMessageLite, Object obj) {
        int[] iArr = this.f21232a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zC = true;
            if (i10 >= length) {
                l0<?, ?> l0Var = this.f21245n;
                if (!l0Var.g(generatedMessageLite).equals(l0Var.g(obj))) {
                    return false;
                }
                if (!this.f21237f) {
                    return true;
                }
                r<?> rVar = this.f21246o;
                return rVar.c(generatedMessageLite).equals(rVar.c(obj));
            }
            int iW = W(i10);
            long j10 = iW & 1048575;
            switch (V(iW)) {
                case 0:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar = o0.f21363c;
                        if (Double.doubleToLongBits(eVar.e(j10, generatedMessageLite)) != Double.doubleToLongBits(eVar.e(j10, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 1:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar2 = o0.f21363c;
                        if (Float.floatToIntBits(eVar2.f(j10, generatedMessageLite)) != Float.floatToIntBits(eVar2.f(j10, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 2:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar3 = o0.f21363c;
                        if (eVar3.h(j10, generatedMessageLite) != eVar3.h(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 3:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar4 = o0.f21363c;
                        if (eVar4.h(j10, generatedMessageLite) != eVar4.h(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 4:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar5 = o0.f21363c;
                        if (eVar5.g(j10, generatedMessageLite) != eVar5.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 5:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar6 = o0.f21363c;
                        if (eVar6.h(j10, generatedMessageLite) != eVar6.h(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 6:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar7 = o0.f21363c;
                        if (eVar7.g(j10, generatedMessageLite) != eVar7.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 7:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar8 = o0.f21363c;
                        if (eVar8.c(j10, generatedMessageLite) != eVar8.c(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 8:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar9 = o0.f21363c;
                        if (!f0.C(eVar9.i(j10, generatedMessageLite), eVar9.i(j10, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 9:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar10 = o0.f21363c;
                        if (!f0.C(eVar10.i(j10, generatedMessageLite), eVar10.i(j10, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 10:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar11 = o0.f21363c;
                        if (!f0.C(eVar11.i(j10, generatedMessageLite), eVar11.i(j10, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 11:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar12 = o0.f21363c;
                        if (eVar12.g(j10, generatedMessageLite) != eVar12.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 12:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar13 = o0.f21363c;
                        if (eVar13.g(j10, generatedMessageLite) != eVar13.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 13:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar14 = o0.f21363c;
                        if (eVar14.g(j10, generatedMessageLite) != eVar14.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 14:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar15 = o0.f21363c;
                        if (eVar15.h(j10, generatedMessageLite) != eVar15.h(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 15:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar16 = o0.f21363c;
                        if (eVar16.g(j10, generatedMessageLite) != eVar16.g(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 16:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar17 = o0.f21363c;
                        if (eVar17.h(j10, generatedMessageLite) != eVar17.h(j10, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 17:
                    if (!k(generatedMessageLite, obj, i10)) {
                        zC = false;
                    } else {
                        o0.e eVar18 = o0.f21363c;
                        if (!f0.C(eVar18.i(j10, generatedMessageLite), eVar18.i(j10, obj))) {
                            zC = false;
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
                    o0.e eVar19 = o0.f21363c;
                    zC = f0.C(eVar19.i(j10, generatedMessageLite), eVar19.i(j10, obj));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    o0.e eVar20 = o0.f21363c;
                    zC = f0.C(eVar20.i(j10, generatedMessageLite), eVar20.i(j10, obj));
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
                    o0.e eVar21 = o0.f21363c;
                    if (eVar21.g(j11, generatedMessageLite) != eVar21.g(j11, obj) || !f0.C(eVar21.i(j10, generatedMessageLite), eVar21.i(j10, obj))) {
                        zC = false;
                    }
                    break;
            }
            if (!zC) {
                return false;
            }
            i10 += 3;
        }
    }

    public final boolean k(GeneratedMessageLite generatedMessageLite, Object obj, int i10) {
        return s(i10, generatedMessageLite) == s(i10, obj);
    }

    public final <UT, UB> UB n(Object obj, int i10, UB ub2, l0<UT, UB> l0Var, Object obj2) {
        C2432z.c cVarO;
        int i11 = this.f21232a[i10];
        Object objI = o0.f21363c.i(W(i10) & 1048575, obj);
        if (objI == null || (cVarO = o(i10)) == null) {
            return ub2;
        }
        L l9 = this.f21247p;
        K kE = l9.e(objI);
        J.a<?, ?> aVarC = l9.c(p(i10));
        Iterator it = kE.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!cVarO.a(((Integer) entry.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = (UB) l0Var.f(obj2);
                }
                AbstractC2416i.f fVar = new AbstractC2416i.f(J.a(aVarC, entry.getKey(), entry.getValue()), 0);
                AbstractC2419l.a aVar = fVar.f21310a;
                try {
                    J.b(aVar, aVarC, entry.getKey(), entry.getValue());
                    if (aVar.U() != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    l0Var.d(ub2, i11, new AbstractC2416i.h(fVar.f21311b));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    public final C2432z.c o(int i10) {
        return (C2432z.c) this.f21233b[((i10 / 3) * 2) + 1];
    }

    public final Object p(int i10) {
        return this.f21233b[(i10 / 3) * 2];
    }

    public final e0 q(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f21233b;
        e0 e0Var = (e0) objArr[i11];
        if (e0Var != null) {
            return e0Var;
        }
        e0<T> e0VarA = b0.f21257c.a((Class) objArr[i11 + 1]);
        objArr[i11] = e0VarA;
        return e0VarA;
    }

    public final boolean s(int i10, Object obj) {
        int i11 = this.f21232a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 != 1048575) {
            return ((1 << (i11 >>> 20)) & o0.f21363c.g(j10, obj)) != 0;
        }
        int iW = W(i10);
        long j11 = iW & 1048575;
        switch (V(iW)) {
            case 0:
                return Double.doubleToRawLongBits(o0.f21363c.e(j11, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(o0.f21363c.f(j11, obj)) != 0;
            case 2:
                return o0.f21363c.h(j11, obj) != 0;
            case 3:
                return o0.f21363c.h(j11, obj) != 0;
            case 4:
                return o0.f21363c.g(j11, obj) != 0;
            case 5:
                return o0.f21363c.h(j11, obj) != 0;
            case 6:
                return o0.f21363c.g(j11, obj) != 0;
            case 7:
                return o0.f21363c.c(j11, obj);
            case 8:
                Object objI = o0.f21363c.i(j11, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof AbstractC2416i) {
                    return !AbstractC2416i.f21305b.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return o0.f21363c.i(j11, obj) != null;
            case 10:
                return !AbstractC2416i.f21305b.equals(o0.f21363c.i(j11, obj));
            case 11:
                return o0.f21363c.g(j11, obj) != 0;
            case 12:
                return o0.f21363c.g(j11, obj) != 0;
            case 13:
                return o0.f21363c.g(j11, obj) != 0;
            case 14:
                return o0.f21363c.h(j11, obj) != 0;
            case 15:
                return o0.f21363c.g(j11, obj) != 0;
            case 16:
                return o0.f21363c.h(j11, obj) != 0;
            case 17:
                return o0.f21363c.i(j11, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean t(T t10, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return s(i10, t10);
        }
        return (i12 & i13) != 0;
    }

    public final boolean v(T t10, int i10, int i11) {
        return o0.f21363c.g((long) (this.f21232a[i11 + 2] & 1048575), t10) == i10;
    }

    /* JADX WARN: Code duplicated, block: B:223:0x0714 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:221:0x070f, B:223:0x0714, B:224:0x0719, B:195:0x058e, B:198:0x05a4, B:199:0x05ba, B:200:0x05d1, B:201:0x05e8, B:203:0x05f8, B:206:0x05ff, B:207:0x0605, B:208:0x0611, B:209:0x0627, B:210:0x063a, B:211:0x0653, B:212:0x065e, B:213:0x0674, B:214:0x068b, B:215:0x06a2, B:216:0x06b8, B:217:0x06ce, B:218:0x06e3, B:219:0x06f9), top: B:244:0x070f }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0723 A[LOOP:3: B:227:0x0721->B:228:0x0723, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x0736  */
    /* JADX WARN: Code duplicated, block: B:235:0x0747 A[LOOP:2: B:234:0x0745->B:235:0x0747, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x075a  */
    /* JADX WARN: Code duplicated, block: B:287:0x071f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[RETURN, SYNTHETIC] */
    public final void w(l0 l0Var, r rVar, Object obj, C2418k c2418k, C2424q c2424q) throws Throwable {
        int i10;
        int i11;
        int[] iArr;
        Object obj2;
        int i12;
        Object obj3;
        int i13;
        C2424q c2424q2;
        int i14;
        Object obj4;
        Object obj5;
        C2424q c2424q3;
        C2424q c2424q4;
        Object obj6;
        int i15;
        U u10 = this;
        l0 l0Var2 = l0Var;
        Object obj7 = obj;
        C2424q c2424q5 = c2424q;
        int[] iArr2 = u10.f21240i;
        int i16 = u10.f21242k;
        int i17 = u10.f21241j;
        Object objN = null;
        C2428v c2428v = null;
        while (true) {
            try {
                int iB = c2418k.b();
                int iS = (iB < u10.f21234c || iB > u10.f21235d) ? -1 : u10.S(iB, 0);
                if (iS < 0) {
                    if (iB == Integer.MAX_VALUE) {
                        for (int i18 = i17; i18 < i16; i18++) {
                            objN = n(obj, iArr2[i18], objN, l0Var, obj);
                        }
                        if (objN != null) {
                            l0Var2.n(obj7, objN);
                            return;
                        }
                        return;
                    }
                    try {
                        GeneratedMessageLite.e eVarB = !u10.f21237f ? null : rVar.b(c2424q5, u10.f21236e, iB);
                        if (eVarB != null) {
                            C2428v c2428vD = c2428v == null ? rVar.d(obj) : c2428v;
                            i13 = i16;
                            iArr = iArr2;
                            obj3 = obj7;
                            try {
                                objN = rVar.g(obj, c2418k, eVarB, c2424q, c2428vD, objN, l0Var);
                                c2428v = c2428vD;
                                i16 = i13;
                                obj7 = obj3;
                                iArr2 = iArr;
                                u10 = this;
                            } catch (Throwable th) {
                                th = th;
                                i11 = i13;
                                i10 = i17;
                                obj2 = obj3;
                                for (i12 = i10; i12 < i11; i12++) {
                                    objN = n(obj, iArr[i12], objN, l0Var, obj);
                                }
                                if (objN != null) {
                                    l0Var2.n(obj2, objN);
                                }
                                throw th;
                            }
                        } else {
                            i13 = i16;
                            iArr = iArr2;
                            obj3 = obj7;
                            try {
                                l0Var.getClass();
                                if (objN == null) {
                                    objN = l0Var2.f(obj3);
                                }
                                if (!l0Var2.l(0, c2418k, objN)) {
                                    int i19 = i17;
                                    while (i19 < i13) {
                                        objN = n(obj, iArr[i19], objN, l0Var, obj);
                                        i19++;
                                        i13 = i13;
                                    }
                                    if (objN != null) {
                                        l0Var2.n(obj3, objN);
                                        return;
                                    }
                                    return;
                                }
                                i16 = i13;
                                obj7 = obj3;
                                iArr2 = iArr;
                                u10 = this;
                            } catch (Throwable th2) {
                                th = th2;
                                i11 = i13;
                                i10 = i17;
                                obj2 = obj3;
                                while (i12 < i11) {
                                    objN = n(obj, iArr[i12], objN, l0Var, obj);
                                }
                                if (objN != null) {
                                    l0Var2.n(obj2, objN);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i11 = i16;
                        iArr = iArr2;
                        obj3 = obj7;
                    }
                    while (i12 < i11) {
                        objN = n(obj, iArr[i12], objN, l0Var, obj);
                    }
                    if (objN != null) {
                        l0Var2.n(obj2, objN);
                    }
                    throw th;
                }
                i11 = i16;
                iArr = iArr2;
                obj2 = obj7;
                try {
                    int iW = u10.W(iS);
                    try {
                        int iV = V(iW);
                        AbstractC2417j abstractC2417j = c2418k.f21339a;
                        E e10 = u10.f21244m;
                        switch (iV) {
                            case 0:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE = E(iW);
                                c2418k.y(1);
                                o0.o(obj2, jE, abstractC2417j.k());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 1:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE2 = E(iW);
                                c2418k.y(5);
                                o0.p(obj2, jE2, abstractC2417j.o());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 2:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE3 = E(iW);
                                c2418k.y(0);
                                o0.r(obj2, jE3, abstractC2417j.q());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 3:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE4 = E(iW);
                                c2418k.y(0);
                                o0.r(obj2, jE4, abstractC2417j.z());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 4:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE5 = E(iW);
                                c2418k.y(0);
                                o0.q(abstractC2417j.p(), jE5, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 5:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE6 = E(iW);
                                c2418k.y(1);
                                o0.r(obj2, jE6, abstractC2417j.n());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 6:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE7 = E(iW);
                                c2418k.y(5);
                                o0.q(abstractC2417j.m(), jE7, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 7:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE8 = E(iW);
                                c2418k.y(0);
                                o0.k(obj2, jE8, abstractC2417j.i());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 8:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                u10.N(iW, c2418k, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 9:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                Q q10 = (Q) u10.A(iS, obj2);
                                e0 e0VarQ = u10.q(iS);
                                c2418k.y(2);
                                c2418k.d(q10, e0VarQ, c2424q2);
                                u10.T(iS, obj2, q10);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 10:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                o0.s(E(iW), obj2, c2418k.f());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 11:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE9 = E(iW);
                                c2418k.y(0);
                                o0.q(abstractC2417j.y(), jE9, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 12:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.y(0);
                                int iL = abstractC2417j.l();
                                C2432z.c cVarO = u10.o(iS);
                                if (cVarO == null || cVarO.a(iL)) {
                                    o0.q(iL, E(iW), obj2);
                                    u10.Q(iS, obj2);
                                } else {
                                    objN = f0.D(obj2, iB, iL, objN, l0Var2);
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 13:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE10 = E(iW);
                                c2418k.y(5);
                                o0.q(abstractC2417j.r(), jE10, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 14:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE11 = E(iW);
                                c2418k.y(1);
                                o0.r(obj2, jE11, abstractC2417j.s());
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 15:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                long jE12 = E(iW);
                                c2418k.y(0);
                                o0.q(abstractC2417j.t(), jE12, obj2);
                                u10.Q(iS, obj2);
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 16:
                                i10 = i17;
                                c2424q2 = c2424q5;
                                try {
                                    long jE13 = E(iW);
                                    c2418k.y(0);
                                    o0.r(obj2, jE13, abstractC2417j.u());
                                    u10.Q(iS, obj2);
                                } catch (A.a unused) {
                                    try {
                                        l0Var.getClass();
                                        if (objN == null) {
                                            objN = l0Var2.f(obj2);
                                        }
                                        if (!l0Var2.l(0, c2418k, objN)) {
                                            for (i14 = i10; i14 < i11; i14++) {
                                                objN = n(obj, iArr[i14], objN, l0Var, obj);
                                            }
                                            if (objN != null) {
                                                l0Var2.n(obj2, objN);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 17:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                Q q11 = (Q) u10.A(iS, obj2);
                                e0 e0VarQ2 = u10.q(iS);
                                c2418k.y(3);
                                c2418k.c(q11, e0VarQ2, c2424q2);
                                u10.T(iS, obj2, q11);
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 18:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.h(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.m(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 20:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.o(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 21:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.w(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.n(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case Build.API_LEVELS.API_23 /* 23 */:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.l(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 24:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2418k.k(e10.a(E(iW), obj2));
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 25:
                                obj4 = objN;
                                i10 = i17;
                                c2424q2 = c2424q5;
                                try {
                                    c2418k.e(e10.a(E(iW), obj2));
                                    objN = obj4;
                                } catch (A.a unused2) {
                                    objN = obj4;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 26:
                                obj5 = objN;
                                i10 = i17;
                                c2424q3 = c2424q5;
                                u10.O(iW, c2418k, obj2);
                                objN = obj5;
                                c2424q2 = c2424q3;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 27:
                                obj5 = objN;
                                i10 = i17;
                                c2424q3 = c2424q5;
                                M(obj, iW, c2418k, u10.q(iS), c2424q);
                                objN = obj5;
                                c2424q2 = c2424q3;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 28:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.g(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 29:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.v(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 30:
                                Object obj8 = objN;
                                i10 = i17;
                                List<Integer> listA = e10.a(E(iW), obj2);
                                c2418k.i(listA);
                                c2424q4 = c2424q5;
                                objN = f0.A(obj, iB, listA, u10.o(iS), obj8, l0Var);
                                c2424q2 = c2424q4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 31:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.q(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 32:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.r(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case Build.API_LEVELS.API_33 /* 33 */:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.s(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case Build.API_LEVELS.API_34 /* 34 */:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.t(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 35:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.h(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case Build.API_LEVELS.API_36 /* 36 */:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.m(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 37:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.o(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 38:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.w(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 39:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.n(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case RequestError.NETWORK_FAILURE /* 40 */:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.l(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case RequestError.NO_DEV_KEY /* 41 */:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.k(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 42:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.e(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 43:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.v(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 44:
                                obj4 = objN;
                                i10 = i17;
                                List<Integer> listA2 = e10.a(E(iW), obj2);
                                c2418k.i(listA2);
                                c2424q4 = c2424q5;
                                try {
                                    objN = f0.A(obj, iB, listA2, u10.o(iS), obj4, l0Var);
                                    c2424q2 = c2424q4;
                                } catch (A.a unused3) {
                                    c2424q2 = c2424q4;
                                    objN = obj4;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 45:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.q(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 46:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.r(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 47:
                                obj4 = objN;
                                i10 = i17;
                                c2418k.s(e10.a(E(iW), obj2));
                                c2424q2 = c2424q5;
                                objN = obj4;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 48:
                                obj4 = objN;
                                i10 = i17;
                                try {
                                    c2418k.t(e10.a(E(iW), obj2));
                                    c2424q2 = c2424q5;
                                    objN = obj4;
                                } catch (A.a unused4) {
                                    c2424q2 = c2424q5;
                                    objN = obj4;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 49:
                                obj5 = objN;
                                i10 = i17;
                                c2424q3 = c2424q5;
                                try {
                                    long jE14 = E(iW);
                                    l0 l0Var3 = l0Var2;
                                    try {
                                        L(obj, jE14, c2418k, u10.q(iS), c2424q);
                                        l0Var2 = l0Var3;
                                        objN = obj5;
                                        c2424q2 = c2424q3;
                                    } catch (A.a unused5) {
                                        l0Var2 = l0Var3;
                                        objN = obj5;
                                        c2424q2 = c2424q3;
                                        l0Var.getClass();
                                        if (objN == null) {
                                            objN = l0Var2.f(obj2);
                                        }
                                        if (!l0Var2.l(0, c2418k, objN)) {
                                            while (i14 < i11) {
                                                objN = n(obj, iArr[i14], objN, l0Var, obj);
                                            }
                                            if (objN != null) {
                                                l0Var2.n(obj2, objN);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        l0Var2 = l0Var3;
                                        objN = obj5;
                                        while (i12 < i11) {
                                            objN = n(obj, iArr[i12], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                        }
                                        throw th;
                                    }
                                    c2424q5 = c2424q2;
                                    i16 = i11;
                                    obj7 = obj2;
                                    iArr2 = iArr;
                                    i17 = i10;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Object obj9 = objN;
                                int i20 = i17;
                                try {
                                    obj5 = obj9;
                                    i10 = i20;
                                    c2424q3 = c2424q5;
                                    try {
                                        try {
                                            x(obj, iS, u10.p(iS), c2424q, c2418k);
                                            objN = obj5;
                                            c2424q2 = c2424q3;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            objN = obj5;
                                            while (i12 < i11) {
                                                objN = n(obj, iArr[i12], objN, l0Var, obj);
                                            }
                                            if (objN != null) {
                                                l0Var2.n(obj2, objN);
                                            }
                                            throw th;
                                        }
                                    } catch (A.a unused6) {
                                        objN = obj5;
                                        c2424q2 = c2424q3;
                                        l0Var.getClass();
                                        if (objN == null) {
                                            objN = l0Var2.f(obj2);
                                        }
                                        if (!l0Var2.l(0, c2418k, objN)) {
                                            while (i14 < i11) {
                                                objN = n(obj, iArr[i14], objN, l0Var, obj);
                                            }
                                            if (objN != null) {
                                                l0Var2.n(obj2, objN);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } catch (A.a unused7) {
                                    obj4 = obj9;
                                    i10 = i20;
                                    c2424q2 = c2424q5;
                                    objN = obj4;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj5 = obj9;
                                    i10 = i20;
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 51:
                                obj6 = objN;
                                i15 = i17;
                                long jE15 = E(iW);
                                c2418k.y(1);
                                o0.s(jE15, obj2, Double.valueOf(abstractC2417j.k()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 52:
                                obj6 = objN;
                                i15 = i17;
                                long jE16 = E(iW);
                                c2418k.y(5);
                                o0.s(jE16, obj2, Float.valueOf(abstractC2417j.o()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 53:
                                obj6 = objN;
                                i15 = i17;
                                long jE17 = E(iW);
                                c2418k.y(0);
                                o0.s(jE17, obj2, Long.valueOf(abstractC2417j.q()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 54:
                                obj6 = objN;
                                i15 = i17;
                                long jE18 = E(iW);
                                c2418k.y(0);
                                o0.s(jE18, obj2, Long.valueOf(abstractC2417j.z()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 55:
                                obj6 = objN;
                                i15 = i17;
                                long jE19 = E(iW);
                                c2418k.y(0);
                                o0.s(jE19, obj2, Integer.valueOf(abstractC2417j.p()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 56:
                                obj6 = objN;
                                i15 = i17;
                                long jE20 = E(iW);
                                c2418k.y(1);
                                o0.s(jE20, obj2, Long.valueOf(abstractC2417j.n()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 57:
                                obj6 = objN;
                                i15 = i17;
                                long jE21 = E(iW);
                                c2418k.y(5);
                                o0.s(jE21, obj2, Integer.valueOf(abstractC2417j.m()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                objN = obj6;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 58:
                                obj6 = objN;
                                i15 = i17;
                                try {
                                    long jE22 = E(iW);
                                    c2418k.y(0);
                                    o0.s(jE22, obj2, Boolean.valueOf(abstractC2417j.i()));
                                    u10.R(obj2, iB, iS);
                                    c2424q2 = c2424q5;
                                    objN = obj6;
                                    i10 = i15;
                                } catch (A.a unused8) {
                                    c2424q2 = c2424q5;
                                    objN = obj6;
                                    i10 = i15;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    objN = obj6;
                                    i10 = i15;
                                    while (i12 < i11) {
                                        objN = n(obj, iArr[i12], objN, l0Var, obj);
                                    }
                                    if (objN != null) {
                                        l0Var2.n(obj2, objN);
                                    }
                                    throw th;
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 59:
                                i15 = i17;
                                u10.N(iW, c2418k, obj2);
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q5;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case AbstractActivityC2525f2.f24701q /* 60 */:
                                i15 = i17;
                                Q q12 = (Q) u10.B(obj2, iB, iS);
                                e0 e0VarQ3 = u10.q(iS);
                                try {
                                    c2418k.y(2);
                                    c2424q5 = c2424q;
                                    try {
                                        c2418k.d(q12, e0VarQ3, c2424q5);
                                        u10.U(obj2, iB, iS, q12);
                                        c2424q2 = c2424q5;
                                        i10 = i15;
                                    } catch (A.a unused9) {
                                        c2424q2 = c2424q5;
                                        i10 = i15;
                                        l0Var.getClass();
                                        if (objN == null) {
                                            objN = l0Var2.f(obj2);
                                        }
                                        if (!l0Var2.l(0, c2418k, objN)) {
                                            while (i14 < i11) {
                                                objN = n(obj, iArr[i14], objN, l0Var, obj);
                                            }
                                            if (objN != null) {
                                                l0Var2.n(obj2, objN);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } catch (A.a unused10) {
                                    c2424q5 = c2424q;
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                i15 = i17;
                                o0.s(E(iW), obj2, c2418k.f());
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 62:
                                i15 = i17;
                                long jE23 = E(iW);
                                c2418k.y(0);
                                o0.s(jE23, obj2, Integer.valueOf(abstractC2417j.y()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 63:
                                i15 = i17;
                                c2418k.y(0);
                                int iL2 = abstractC2417j.l();
                                C2432z.c cVarO2 = u10.o(iS);
                                if (cVarO2 == null || cVarO2.a(iL2)) {
                                    o0.s(E(iW), obj2, Integer.valueOf(iL2));
                                    u10.R(obj2, iB, iS);
                                } else {
                                    objN = f0.D(obj2, iB, iL2, objN, l0Var2);
                                }
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 64:
                                i15 = i17;
                                long jE24 = E(iW);
                                c2418k.y(5);
                                o0.s(jE24, obj2, Integer.valueOf(abstractC2417j.r()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 65:
                                i15 = i17;
                                long jE25 = E(iW);
                                c2418k.y(1);
                                o0.s(jE25, obj2, Long.valueOf(abstractC2417j.s()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 66:
                                i15 = i17;
                                long jE26 = E(iW);
                                c2418k.y(0);
                                o0.s(jE26, obj2, Integer.valueOf(abstractC2417j.t()));
                                u10.R(obj2, iB, iS);
                                c2424q2 = c2424q;
                                i10 = i15;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 67:
                                i15 = i17;
                                try {
                                    try {
                                        long jE27 = E(iW);
                                        c2418k.y(0);
                                        o0.s(jE27, obj2, Long.valueOf(abstractC2417j.u()));
                                        u10.R(obj2, iB, iS);
                                        c2424q2 = c2424q;
                                        i10 = i15;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        i10 = i15;
                                        while (i12 < i11) {
                                            objN = n(obj, iArr[i12], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                        }
                                        throw th;
                                    }
                                } catch (A.a unused11) {
                                    c2424q2 = c2424q;
                                    i10 = i15;
                                    l0Var.getClass();
                                    if (objN == null) {
                                        objN = l0Var2.f(obj2);
                                    }
                                    if (!l0Var2.l(0, c2418k, objN)) {
                                        while (i14 < i11) {
                                            objN = n(obj, iArr[i14], objN, l0Var, obj);
                                        }
                                        if (objN != null) {
                                            l0Var2.n(obj2, objN);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            case 68:
                                Q q13 = (Q) u10.B(obj2, iB, iS);
                                e0 e0VarQ4 = u10.q(iS);
                                c2418k.y(3);
                                c2418k.c(q13, e0VarQ4, c2424q5);
                                u10.U(obj2, iB, iS, q13);
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                            default:
                                if (objN == null) {
                                    objN = l0Var2.f(obj2);
                                }
                                if (!l0Var2.l(0, c2418k, objN)) {
                                    for (int i21 = i17; i21 < i11; i21++) {
                                        objN = n(obj, iArr[i21], objN, l0Var, obj);
                                    }
                                    if (objN != null) {
                                        l0Var2.n(obj2, objN);
                                        return;
                                    }
                                    return;
                                }
                                i10 = i17;
                                c2424q2 = c2424q5;
                                c2424q5 = c2424q2;
                                i16 = i11;
                                obj7 = obj2;
                                iArr2 = iArr;
                                i17 = i10;
                                break;
                        }
                    } catch (A.a unused12) {
                        i10 = i17;
                        c2424q2 = c2424q5;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i10 = i17;
                }
            } catch (Throwable th12) {
                th = th12;
                i10 = i17;
                i11 = i16;
                iArr = iArr2;
                obj2 = obj7;
            }
        }
    }

    public final void x(Object obj, int i10, Object obj2, C2424q c2424q, C2418k c2418k) throws A.a {
        long jW = W(i10) & 1048575;
        Object objI = o0.f21363c.i(jW, obj);
        L l9 = this.f21247p;
        if (objI == null) {
            objI = l9.d();
            o0.s(jW, obj, objI);
        } else if (l9.g(objI)) {
            K kD = l9.d();
            l9.a(kD, objI);
            o0.s(jW, obj, kD);
            objI = kD;
        }
        K kE = l9.e(objI);
        J.a<?, ?> aVarC = l9.c(obj2);
        c2418k.y(2);
        AbstractC2417j abstractC2417j = c2418k.f21339a;
        int iH = abstractC2417j.h(abstractC2417j.y());
        Object objJ = aVarC.f21218b;
        Object obj3 = aVarC.f21220d;
        Object objJ2 = obj3;
        while (true) {
            try {
                int iB = c2418k.b();
                if (iB == Integer.MAX_VALUE || abstractC2417j.e()) {
                    break;
                }
                if (iB == 1) {
                    objJ = c2418k.j(aVarC.f21217a, null, null);
                } else if (iB != 2) {
                    try {
                        if (!c2418k.z()) {
                            throw new A("Unable to parse map entry.");
                        }
                    } catch (A.a e10) {
                        if (!c2418k.z()) {
                            throw new A("Unable to parse map entry.", (IOException) e10);
                        }
                    }
                } else {
                    objJ2 = c2418k.j(aVarC.f21219c, obj3.getClass(), c2424q);
                }
            } catch (Throwable th) {
                abstractC2417j.g(iH);
                throw th;
            }
        }
        kE.put(objJ, objJ2);
        abstractC2417j.g(iH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(int i10, Object obj, Object obj2) {
        if (s(i10, obj2)) {
            long jW = W(i10) & 1048575;
            Unsafe unsafe = f21231r;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f21232a[i10] + " is present but null: " + String.valueOf(obj2));
            }
            e0 e0VarQ = q(i10);
            if (!s(i10, obj)) {
                if (u(object)) {
                    Object objB = e0VarQ.b();
                    e0VarQ.a(objB, object);
                    unsafe.putObject(obj, jW, objB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                Q(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!u(object2)) {
                Object objB2 = e0VarQ.b();
                e0VarQ.a(objB2, object2);
                unsafe.putObject(obj, jW, objB2);
                object2 = objB2;
            }
            e0VarQ.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(int i10, Object obj, Object obj2) {
        int[] iArr = this.f21232a;
        int i11 = iArr[i10];
        if (v(obj2, i11, i10)) {
            long jW = W(i10) & 1048575;
            Unsafe unsafe = f21231r;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + String.valueOf(obj2));
            }
            e0 e0VarQ = q(i10);
            if (!v(obj, i11, i10)) {
                if (u(object)) {
                    Object objB = e0VarQ.b();
                    e0VarQ.a(objB, object);
                    unsafe.putObject(obj, jW, objB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                R(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!u(object2)) {
                Object objB2 = e0VarQ.b();
                e0VarQ.a(objB2, object2);
                unsafe.putObject(obj, jW, objB2);
                object2 = objB2;
            }
            e0VarQ.a(object2, object);
        }
    }
}
