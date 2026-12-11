package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import C0.C0058o;
import X2.AbstractC0215a4;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class R5 implements X5 {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f7760l = new int[0];

    /* renamed from: m, reason: collision with root package name */
    public static final Unsafe f7761m = AbstractC1089i6.h();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f7762a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f7763b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7764c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7765d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC1032b5 f7766e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7767f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f7768g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7769h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7770i;
    public final C1166s5 j;

    /* renamed from: k, reason: collision with root package name */
    public final C1166s5 f7771k;

    public R5(int[] iArr, Object[] objArr, int i5, int i6, AbstractC1032b5 abstractC1032b5, int[] iArr2, int i7, int i8, C1166s5 c1166s5, C1166s5 c1166s52) {
        this.f7762a = iArr;
        this.f7763b = objArr;
        this.f7764c = i5;
        this.f7765d = i6;
        boolean z2 = false;
        if (c1166s52 != null && (abstractC1032b5 instanceof AbstractC1187v5)) {
            z2 = true;
        }
        this.f7767f = z2;
        this.f7768g = iArr2;
        this.f7769h = i7;
        this.f7770i = i8;
        this.j = c1166s5;
        this.f7771k = c1166s52;
        this.f7766e = abstractC1032b5;
    }

    public static long B(long j, Object obj) {
        return ((Long) AbstractC1089i6.g(j, obj)).longValue();
    }

    public static Field G(Class cls, String str) {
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

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1208y5) {
            return ((AbstractC1208y5) obj).g();
        }
        return true;
    }

    public static final int t(byte[] bArr, int i5, int i6, EnumC1113l6 enumC1113l6, Class cls, C1064f5 c1064f5) {
        EnumC1113l6 enumC1113l62 = EnumC1113l6.f7905U;
        switch (enumC1113l6.ordinal()) {
            case 0:
                int i7 = i5 + 8;
                c1064f5.f7874c = Double.valueOf(Double.longBitsToDouble(X2.Y3.o(bArr, i5)));
                return i7;
            case 1:
                int i8 = i5 + 4;
                c1064f5.f7874c = Float.valueOf(Float.intBitsToFloat(X2.Y3.b(bArr, i5)));
                return i8;
            case 2:
            case 3:
                int k6 = X2.Y3.k(bArr, i5, c1064f5);
                c1064f5.f7874c = Long.valueOf(c1064f5.f7873b);
                return k6;
            case 4:
            case 12:
            case 13:
                int h6 = X2.Y3.h(bArr, i5, c1064f5);
                c1064f5.f7874c = Integer.valueOf(c1064f5.f7872a);
                return h6;
            case 5:
            case 15:
                int i9 = i5 + 8;
                c1064f5.f7874c = Long.valueOf(X2.Y3.o(bArr, i5));
                return i9;
            case 6:
            case 14:
                int i10 = i5 + 4;
                c1064f5.f7874c = Integer.valueOf(X2.Y3.b(bArr, i5));
                return i10;
            case 7:
                int k7 = X2.Y3.k(bArr, i5, c1064f5);
                c1064f5.f7874c = Boolean.valueOf(c1064f5.f7873b != 0);
                return k7;
            case 8:
                return X2.Y3.f(bArr, i5, c1064f5);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return X2.Y3.c(U5.f7778c.a(cls), bArr, i5, i6, c1064f5);
            case 11:
                return X2.Y3.a(bArr, i5, c1064f5);
            case 16:
                int h7 = X2.Y3.h(bArr, i5, c1064f5);
                c1064f5.f7874c = Integer.valueOf(AbstractC0215a4.a(c1064f5.f7872a));
                return h7;
            case 17:
                int k8 = X2.Y3.k(bArr, i5, c1064f5);
                c1064f5.f7874c = Long.valueOf(AbstractC0215a4.b(c1064f5.f7873b));
                return k8;
        }
    }

    public static C1049d6 v(Object obj) {
        AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) obj;
        C1049d6 c1049d6 = abstractC1208y5.zbc;
        if (c1049d6 != C1049d6.f7857f) {
            return c1049d6;
        }
        C1049d6 b2 = C1049d6.b();
        abstractC1208y5.zbc = b2;
        return b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5 w(com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5 r34, com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1166s5 r35, com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1166s5 r36) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5.w(com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.s5, com.google.android.gms.internal.mlkit_vision_text_bundled_common.s5):com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5");
    }

    public static int x(long j, Object obj) {
        return ((Integer) AbstractC1089i6.g(j, obj)).intValue();
    }

    public static int z(int i5) {
        return (i5 >>> 20) & Constants.MAX_HOST_LENGTH;
    }

    public final int A(int i5) {
        return this.f7762a[i5 + 1];
    }

    public final A5 C(int i5) {
        int i6 = i5 / 3;
        return (A5) this.f7763b[i6 + i6 + 1];
    }

    public final X5 D(int i5) {
        int i6 = i5 / 3;
        int i7 = i6 + i6;
        Object[] objArr = this.f7763b;
        X5 x52 = (X5) objArr[i7];
        if (x52 != null) {
            return x52;
        }
        X5 a3 = U5.f7778c.a((Class) objArr[i7 + 1]);
        objArr[i7] = a3;
        return a3;
    }

    public final Object E(int i5, Object obj) {
        X5 D5 = D(i5);
        int A6 = A(i5) & 1048575;
        if (!p(i5, obj)) {
            return D5.i();
        }
        Object object = f7761m.getObject(obj, A6);
        if (r(object)) {
            return object;
        }
        Object i6 = D5.i();
        if (object != null) {
            D5.e(i6, object);
        }
        return i6;
    }

    public final Object F(Object obj, int i5, int i6) {
        X5 D5 = D(i6);
        if (!s(obj, i5, i6)) {
            return D5.i();
        }
        Object object = f7761m.getObject(obj, A(i6) & 1048575);
        if (r(object)) {
            return object;
        }
        Object i7 = D5.i();
        if (object != null) {
            D5.e(i7, object);
        }
        return i7;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final boolean a(AbstractC1208y5 abstractC1208y5, AbstractC1208y5 abstractC1208y52) {
        boolean e6;
        int i5 = 0;
        while (true) {
            int[] iArr = this.f7762a;
            if (i5 < iArr.length) {
                int A6 = A(i5);
                long j = A6 & 1048575;
                switch (z(A6)) {
                    case 0:
                        if (!o(abstractC1208y5, abstractC1208y52, i5)) {
                            break;
                        } else {
                            AbstractC1081h6 abstractC1081h6 = AbstractC1089i6.f7888c;
                            if (Double.doubleToLongBits(abstractC1081h6.a(j, abstractC1208y5)) != Double.doubleToLongBits(abstractC1081h6.a(j, abstractC1208y52))) {
                                break;
                            } else {
                                continue;
                                i5 += 3;
                            }
                        }
                    case 1:
                        if (!o(abstractC1208y5, abstractC1208y52, i5)) {
                            break;
                        } else {
                            AbstractC1081h6 abstractC1081h62 = AbstractC1089i6.f7888c;
                            if (Float.floatToIntBits(abstractC1081h62.b(j, abstractC1208y5)) != Float.floatToIntBits(abstractC1081h62.b(j, abstractC1208y52))) {
                                break;
                            } else {
                                continue;
                                i5 += 3;
                            }
                        }
                    case 2:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.e(j, abstractC1208y5) == AbstractC1089i6.e(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 3:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.e(j, abstractC1208y5) == AbstractC1089i6.e(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 4:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 5:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.e(j, abstractC1208y5) == AbstractC1089i6.e(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 6:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 7:
                        if (!o(abstractC1208y5, abstractC1208y52, i5)) {
                            break;
                        } else {
                            AbstractC1081h6 abstractC1081h63 = AbstractC1089i6.f7888c;
                            if (abstractC1081h63.g(j, abstractC1208y5) != abstractC1081h63.g(j, abstractC1208y52)) {
                                break;
                            } else {
                                continue;
                                i5 += 3;
                            }
                        }
                    case 8:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52))) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 9:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52))) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 10:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52))) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 11:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 12:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 13:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 14:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.e(j, abstractC1208y5) == AbstractC1089i6.e(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 15:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.d(j, abstractC1208y5) == AbstractC1089i6.d(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 16:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && AbstractC1089i6.e(j, abstractC1208y5) == AbstractC1089i6.e(j, abstractC1208y52)) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case 17:
                        if (o(abstractC1208y5, abstractC1208y52, i5) && Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52))) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    case IWLAN_VALUE:
                    case LTE_CA_VALUE:
                    case 20:
                    case Build.API_LEVELS.API_21 /* 21 */:
                    case Build.API_LEVELS.API_22 /* 22 */:
                    case Build.API_LEVELS.API_23 /* 23 */:
                    case 24:
                    case 25:
                    case Build.API_LEVELS.API_26 /* 26 */:
                    case Build.API_LEVELS.API_27 /* 27 */:
                    case Build.API_LEVELS.API_28 /* 28 */:
                    case Build.API_LEVELS.API_29 /* 29 */:
                    case Build.API_LEVELS.API_30 /* 30 */:
                    case Build.API_LEVELS.API_31 /* 31 */:
                    case 32:
                    case Build.API_LEVELS.API_33 /* 33 */:
                    case Build.API_LEVELS.API_34 /* 34 */:
                    case Build.API_LEVELS.API_35 /* 35 */:
                    case Build.API_LEVELS.API_36 /* 36 */:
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
                        e6 = Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52));
                        break;
                    case 50:
                        e6 = Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52));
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
                    case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j6 = iArr[i5 + 2] & 1048575;
                        if (AbstractC1089i6.d(j6, abstractC1208y5) == AbstractC1089i6.d(j6, abstractC1208y52) && Y5.e(AbstractC1089i6.g(j, abstractC1208y5), AbstractC1089i6.g(j, abstractC1208y52))) {
                            continue;
                            i5 += 3;
                        }
                        break;
                    default:
                        i5 += 3;
                }
                if (e6) {
                    i5 += 3;
                }
            } else if (abstractC1208y5.zbc.equals(abstractC1208y52.zbc)) {
                if (this.f7767f) {
                    return ((AbstractC1187v5) abstractC1208y5).zbb.equals(((AbstractC1187v5) abstractC1208y52).zbb);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ea, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r1 = r6 + r1;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5 r11) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5.b(com.google.android.gms.internal.mlkit_vision_text_bundled_common.y5):int");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final boolean c(Object obj) {
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        loop0: while (true) {
            if (i9 < this.f7769h) {
                int i11 = this.f7768g[i9];
                int[] iArr = this.f7762a;
                int i12 = iArr[i11];
                int A6 = A(i11);
                int i13 = iArr[i11 + 2];
                int i14 = i13 & 1048575;
                int i15 = 1 << (i13 >>> 20);
                if (i14 != i10) {
                    if (i14 != 1048575) {
                        i8 = f7761m.getInt(obj, i14);
                    }
                    i6 = i11;
                    i7 = i8;
                    i5 = i14;
                } else {
                    int i16 = i8;
                    i5 = i10;
                    i6 = i11;
                    i7 = i16;
                }
                if ((268435456 & A6) != 0 && !q(obj, i6, i5, i7, i15)) {
                    break;
                }
                int z2 = z(A6);
                if (z2 == 9 || z2 == 17) {
                    if (q(obj, i6, i5, i7, i15) && !D(i6).c(AbstractC1089i6.g(A6 & 1048575, obj))) {
                        break;
                    }
                    i9++;
                    i10 = i5;
                    i8 = i7;
                } else {
                    if (z2 != 27) {
                        if (z2 == 60 || z2 == 68) {
                            if (s(obj, i12, i6) && !D(i6).c(AbstractC1089i6.g(A6 & 1048575, obj))) {
                                break;
                            }
                            i9++;
                            i10 = i5;
                            i8 = i7;
                        } else if (z2 != 49) {
                            if (z2 != 50) {
                                continue;
                            } else {
                                N5 n5 = (N5) AbstractC1089i6.g(A6 & 1048575, obj);
                                if (n5.isEmpty()) {
                                    continue;
                                } else {
                                    int i17 = i6 / 3;
                                    if (((EnumC1113l6) ((M5) this.f7763b[i17 + i17]).f7725a.f702U).f7910S == EnumC1121m6.f7928a0) {
                                        X5 x52 = null;
                                        for (Object obj2 : n5.values()) {
                                            if (x52 == null) {
                                                x52 = U5.f7778c.a(obj2.getClass());
                                            }
                                            if (!x52.c(obj2)) {
                                                break loop0;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i9++;
                            i10 = i5;
                            i8 = i7;
                        }
                    }
                    List list = (List) AbstractC1089i6.g(A6 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        X5 D5 = D(i6);
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            if (!D5.c(list.get(i18))) {
                                break loop0;
                            }
                        }
                    }
                    i9++;
                    i10 = i5;
                    i8 = i7;
                }
            } else if (!this.f7767f || ((AbstractC1187v5) obj).zbb.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void d(Object obj, byte[] bArr, int i5, int i6, C1064f5 c1064f5) {
        u(obj, bArr, i5, i6, 0, c1064f5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void e(Object obj, Object obj2) {
        Object obj3;
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f7762a;
            if (i5 >= iArr.length) {
                Object obj4 = obj;
                Y5.p(obj4, obj2);
                if (this.f7767f) {
                    Y5.o(obj4, obj2);
                    return;
                }
                return;
            }
            int A6 = A(i5);
            int i6 = A6 & 1048575;
            int z2 = z(A6);
            int i7 = iArr[i5];
            long j = i6;
            switch (z2) {
                case 0:
                    if (p(i5, obj2)) {
                        AbstractC1081h6 abstractC1081h6 = AbstractC1089i6.f7888c;
                        obj3 = obj;
                        abstractC1081h6.e(obj3, j, abstractC1081h6.a(j, obj2));
                        l(i5, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (p(i5, obj2)) {
                        AbstractC1081h6 abstractC1081h62 = AbstractC1089i6.f7888c;
                        abstractC1081h62.f(obj, j, abstractC1081h62.b(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.j(obj, j, AbstractC1089i6.e(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.j(obj, j, AbstractC1089i6.e(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.j(obj, j, AbstractC1089i6.e(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (p(i5, obj2)) {
                        AbstractC1081h6 abstractC1081h63 = AbstractC1089i6.f7888c;
                        abstractC1081h63.c(obj, j, abstractC1081h63.g(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.k(j, obj, AbstractC1089i6.g(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    j(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.k(j, obj, AbstractC1089i6.g(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.j(obj, j, AbstractC1089i6.e(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.i(obj, j, AbstractC1089i6.d(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (p(i5, obj2)) {
                        AbstractC1089i6.j(obj, j, AbstractC1089i6.e(j, obj2));
                        l(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    j(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case IWLAN_VALUE:
                case LTE_CA_VALUE:
                case 20:
                case Build.API_LEVELS.API_21 /* 21 */:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case Build.API_LEVELS.API_26 /* 26 */:
                case Build.API_LEVELS.API_27 /* 27 */:
                case Build.API_LEVELS.API_28 /* 28 */:
                case Build.API_LEVELS.API_29 /* 29 */:
                case Build.API_LEVELS.API_30 /* 30 */:
                case Build.API_LEVELS.API_31 /* 31 */:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_35 /* 35 */:
                case Build.API_LEVELS.API_36 /* 36 */:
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
                    E5 e52 = (E5) AbstractC1089i6.g(j, obj);
                    E5 e53 = (E5) AbstractC1089i6.g(j, obj2);
                    int size = e52.size();
                    int size2 = e53.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC1040c5) e52).f7848S) {
                            e52 = e52.g(size2 + size);
                        }
                        e52.addAll(e53);
                    }
                    if (size > 0) {
                        e53 = e52;
                    }
                    AbstractC1089i6.k(j, obj, e53);
                    obj3 = obj;
                    break;
                case 50:
                    C1166s5 c1166s5 = Y5.f7795a;
                    AbstractC1089i6.k(j, obj, C1166s5.c(AbstractC1089i6.g(j, obj), AbstractC1089i6.g(j, obj2)));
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
                    if (s(obj2, i7, i5)) {
                        AbstractC1089i6.k(j, obj, AbstractC1089i6.g(j, obj2));
                        AbstractC1089i6.i(obj, iArr[i5 + 2] & 1048575, i7);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    k(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (s(obj2, i7, i5)) {
                        AbstractC1089i6.k(j, obj, AbstractC1089i6.g(j, obj2));
                        AbstractC1089i6.i(obj, iArr[i5 + 2] & 1048575, i7);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    k(i5, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i5 += 3;
            obj = obj3;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final void f(Object obj) {
        if (!r(obj)) {
            return;
        }
        if (obj instanceof AbstractC1208y5) {
            AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) obj;
            abstractC1208y5.e();
            abstractC1208y5.zba = 0;
            abstractC1208y5.c();
        }
        int i5 = 0;
        while (true) {
            int[] iArr = this.f7762a;
            if (i5 >= iArr.length) {
                this.j.getClass();
                C1049d6 c1049d6 = ((AbstractC1208y5) obj).zbc;
                if (c1049d6.f7862e) {
                    c1049d6.f7862e = false;
                }
                if (this.f7767f) {
                    this.f7771k.getClass();
                    ((AbstractC1187v5) obj).zbb.d();
                    return;
                }
                return;
            }
            int A6 = A(i5);
            int i6 = 1048575 & A6;
            int z2 = z(A6);
            long j = i6;
            if (z2 != 9) {
                if (z2 != 60 && z2 != 68) {
                    switch (z2) {
                        case IWLAN_VALUE:
                        case LTE_CA_VALUE:
                        case 20:
                        case Build.API_LEVELS.API_21 /* 21 */:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                        case Build.API_LEVELS.API_26 /* 26 */:
                        case Build.API_LEVELS.API_27 /* 27 */:
                        case Build.API_LEVELS.API_28 /* 28 */:
                        case Build.API_LEVELS.API_29 /* 29 */:
                        case Build.API_LEVELS.API_30 /* 30 */:
                        case Build.API_LEVELS.API_31 /* 31 */:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case Build.API_LEVELS.API_35 /* 35 */:
                        case Build.API_LEVELS.API_36 /* 36 */:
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
                            AbstractC1040c5 abstractC1040c5 = (AbstractC1040c5) ((E5) AbstractC1089i6.g(j, obj));
                            if (!abstractC1040c5.f7848S) {
                                break;
                            } else {
                                abstractC1040c5.f7848S = false;
                                break;
                            }
                        case 50:
                            Unsafe unsafe = f7761m;
                            Object object = unsafe.getObject(obj, j);
                            if (object == null) {
                                break;
                            } else {
                                ((N5) object).f7727S = false;
                                unsafe.putObject(obj, j, object);
                                break;
                            }
                    }
                } else if (s(obj, iArr[i5], i5)) {
                    D(i5).f(f7761m.getObject(obj, j));
                }
                i5 += 3;
            }
            if (p(i5, obj)) {
                D(i5).f(f7761m.getObject(obj, j));
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final int g(AbstractC1208y5 abstractC1208y5) {
        int i5;
        char c6;
        int i6;
        int b2;
        int c7;
        int b4;
        int a3;
        int i7;
        int h6;
        int b6;
        int size;
        int n4;
        int b7;
        int b8;
        int b9;
        int i8;
        int b10;
        int c8;
        R5 r52 = this;
        AbstractC1208y5 abstractC1208y52 = abstractC1208y5;
        int i9 = 1;
        Unsafe unsafe = f7761m;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = r52.f7762a;
            if (i12 >= iArr.length) {
                int a6 = abstractC1208y52.zbc.a() + i14;
                if (r52.f7767f) {
                    C1025a6 c1025a6 = ((AbstractC1187v5) abstractC1208y52).zbb.f7936a;
                    if (c1025a6.f7798T > 0) {
                        C1033b6 c9 = c1025a6.c(0);
                        Object obj = c9.f7839T;
                        throw null;
                    }
                    Iterator it = c1025a6.a().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        entry.getValue();
                        throw null;
                    }
                }
                return a6;
            }
            int A6 = r52.A(i12);
            int z2 = z(A6);
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & i10;
            if (z2 <= 17) {
                if (i17 != i11) {
                    i13 = i17 == i10 ? 0 : unsafe.getInt(abstractC1208y52, i17);
                    i11 = i17;
                }
                i5 = i9 << (i16 >>> 20);
            } else {
                i5 = 0;
            }
            int i18 = A6 & i10;
            if (z2 >= EnumC1144p5.f7941T.f7945S) {
                EnumC1144p5.f7942U.getClass();
            }
            long j = i18;
            switch (z2) {
                case 0:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    break;
                case 2:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        long j6 = unsafe.getLong(abstractC1208y52, j);
                        b2 = C1104k5.b(i15 << 3);
                        c7 = C1104k5.c(j6);
                        i14 += c7 + b2;
                    }
                    r52 = this;
                    break;
                case 3:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        long j7 = unsafe.getLong(abstractC1208y52, j);
                        b2 = C1104k5.b(i15 << 3);
                        c7 = C1104k5.c(j7);
                        i14 += c7 + b2;
                    }
                    r52 = this;
                    break;
                case 4:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        long j8 = unsafe.getInt(abstractC1208y52, j);
                        b2 = C1104k5.b(i15 << 3);
                        c7 = C1104k5.c(j8);
                        i14 += c7 + b2;
                    }
                    r52 = this;
                    break;
                case 5:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    break;
                case 6:
                    c6 = 2;
                    i6 = 1;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    break;
                case 7:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i6 = 1;
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 1, i14);
                    } else {
                        i6 = 1;
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    break;
                case 8:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(abstractC1208y52, j);
                        if (object instanceof AbstractC1096j5) {
                            int b11 = C1104k5.b(i19);
                            int c10 = ((AbstractC1096j5) object).c();
                            i14 = android.support.v4.media.session.a.v(c10, c10, b11, i14);
                        } else {
                            b4 = C1104k5.b(i19);
                            a3 = C1104k5.a((String) object);
                            i14 += a3 + b4;
                        }
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 9:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        Object object2 = unsafe.getObject(abstractC1208y52, j);
                        X5 D5 = r52.D(i12);
                        C1166s5 c1166s5 = Y5.f7795a;
                        int b12 = C1104k5.b(i15 << 3);
                        int a7 = ((AbstractC1032b5) object2).a(D5);
                        i14 = android.support.v4.media.session.a.v(a7, a7, b12, i14);
                    }
                    i6 = 1;
                    break;
                case 10:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        AbstractC1096j5 abstractC1096j5 = (AbstractC1096j5) unsafe.getObject(abstractC1208y52, j);
                        int b13 = C1104k5.b(i15 << 3);
                        int c11 = abstractC1096j5.c();
                        i14 = android.support.v4.media.session.a.v(c11, c11, b13, i14);
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 11:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(unsafe.getInt(abstractC1208y52, j), C1104k5.b(i15 << 3), i14);
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 12:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        long j9 = unsafe.getInt(abstractC1208y52, j);
                        b4 = C1104k5.b(i15 << 3);
                        a3 = C1104k5.c(j9);
                        i14 += a3 + b4;
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 13:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    i6 = 1;
                    break;
                case 14:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                    }
                    r52 = this;
                    abstractC1208y52 = abstractC1208y5;
                    i6 = 1;
                    break;
                case 15:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        int i20 = unsafe.getInt(abstractC1208y52, j);
                        i14 = android.support.v4.media.session.a.t((i20 >> 31) ^ (i20 + i20), C1104k5.b(i15 << 3), i14);
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 16:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        long j10 = unsafe.getLong(abstractC1208y52, j);
                        b4 = C1104k5.b(i15 << 3);
                        a3 = C1104k5.c((j10 >> 63) ^ (j10 + j10));
                        i14 += a3 + b4;
                    }
                    i6 = 1;
                    r52 = this;
                    break;
                case 17:
                    c6 = 2;
                    if (r52.q(abstractC1208y52, i12, i11, i13, i5)) {
                        AbstractC1032b5 abstractC1032b5 = (AbstractC1032b5) unsafe.getObject(abstractC1208y52, j);
                        X5 D6 = r52.D(i12);
                        int b14 = C1104k5.b(i15 << 3);
                        i14 += abstractC1032b5.a(D6) + b14 + b14;
                    }
                    i6 = 1;
                    break;
                case IWLAN_VALUE:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.h((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case LTE_CA_VALUE:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.g((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 20:
                    i7 = i11;
                    c6 = 2;
                    List list = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s52 = Y5.f7795a;
                    if (list.size() != 0) {
                        b6 = (C1104k5.b(i15 << 3) * list.size()) + Y5.j(list);
                        i14 += b6;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b6 = 0;
                    i14 += b6;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_21 /* 21 */:
                    i7 = i11;
                    c6 = 2;
                    List list2 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s53 = Y5.f7795a;
                    size = list2.size();
                    if (size != 0) {
                        n4 = Y5.n(list2);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_22 /* 22 */:
                    i7 = i11;
                    c6 = 2;
                    List list3 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s54 = Y5.f7795a;
                    size = list3.size();
                    if (size != 0) {
                        n4 = Y5.i(list3);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.h((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 24:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.g((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 25:
                    i7 = i11;
                    c6 = 2;
                    List list4 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s55 = Y5.f7795a;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        b6 = (C1104k5.b(i15 << 3) + 1) * size2;
                        i14 += b6;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b6 = 0;
                    i14 += b6;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_26 /* 26 */:
                    i7 = i11;
                    c6 = 2;
                    List list5 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s56 = Y5.f7795a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        b8 = C1104k5.b(i15 << 3) * size3;
                        for (int i21 = 0; i21 < size3; i21++) {
                            Object obj2 = list5.get(i21);
                            if (obj2 instanceof AbstractC1096j5) {
                                int c12 = ((AbstractC1096j5) obj2).c();
                                b8 = android.support.v4.media.session.a.t(c12, c12, b8);
                            } else {
                                b8 = C1104k5.a((String) obj2) + b8;
                            }
                        }
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_27 /* 27 */:
                    i7 = i11;
                    c6 = 2;
                    List list6 = (List) unsafe.getObject(abstractC1208y52, j);
                    X5 D7 = r52.D(i12);
                    C1166s5 c1166s57 = Y5.f7795a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        b9 = 0;
                    } else {
                        b9 = C1104k5.b(i15 << 3) * size4;
                        for (int i22 = 0; i22 < size4; i22++) {
                            int a8 = ((AbstractC1032b5) list6.get(i22)).a(D7);
                            b9 = android.support.v4.media.session.a.t(a8, a8, b9);
                        }
                    }
                    i14 += b9;
                    i11 = i7;
                    i6 = 1;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    i7 = i11;
                    c6 = 2;
                    List list7 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s58 = Y5.f7795a;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        b8 = C1104k5.b(i15 << 3) * size5;
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int c13 = ((AbstractC1096j5) list7.get(i23)).c();
                            b8 = android.support.v4.media.session.a.t(c13, c13, b8);
                        }
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_29 /* 29 */:
                    i7 = i11;
                    c6 = 2;
                    List list8 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s59 = Y5.f7795a;
                    size = list8.size();
                    if (size != 0) {
                        n4 = Y5.m(list8);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_30 /* 30 */:
                    i7 = i11;
                    c6 = 2;
                    List list9 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s510 = Y5.f7795a;
                    size = list9.size();
                    if (size != 0) {
                        n4 = Y5.f(list9);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.g((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 32:
                    i7 = i11;
                    c6 = 2;
                    h6 = Y5.h((List) unsafe.getObject(abstractC1208y52, j), i15);
                    i14 += h6;
                    i11 = i7;
                    i6 = 1;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    i7 = i11;
                    c6 = 2;
                    List list10 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s511 = Y5.f7795a;
                    size = list10.size();
                    if (size != 0) {
                        n4 = Y5.k(list10);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_34 /* 34 */:
                    i7 = i11;
                    c6 = 2;
                    List list11 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s512 = Y5.f7795a;
                    size = list11.size();
                    if (size != 0) {
                        n4 = Y5.l(list11);
                        b7 = C1104k5.b(i15 << 3);
                        b8 = (b7 * size) + n4;
                        i14 += b8;
                        i11 = i7;
                        i6 = 1;
                        break;
                    }
                    b8 = 0;
                    i14 += b8;
                    i11 = i7;
                    i6 = 1;
                case Build.API_LEVELS.API_35 /* 35 */:
                    i7 = i11;
                    c6 = 2;
                    List list12 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s513 = Y5.f7795a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        i14 = android.support.v4.media.session.a.v(size6, C1104k5.b(i15 << 3), size6, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    i7 = i11;
                    c6 = 2;
                    List list13 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s514 = Y5.f7795a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        i14 = android.support.v4.media.session.a.v(size7, C1104k5.b(i15 << 3), size7, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 37:
                    i7 = i11;
                    c6 = 2;
                    int j11 = Y5.j((List) unsafe.getObject(abstractC1208y52, j));
                    if (j11 > 0) {
                        i14 = android.support.v4.media.session.a.v(j11, C1104k5.b(i15 << 3), j11, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 38:
                    i7 = i11;
                    c6 = 2;
                    int n5 = Y5.n((List) unsafe.getObject(abstractC1208y52, j));
                    if (n5 > 0) {
                        i14 = android.support.v4.media.session.a.v(n5, C1104k5.b(i15 << 3), n5, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 39:
                    i7 = i11;
                    c6 = 2;
                    int i24 = Y5.i((List) unsafe.getObject(abstractC1208y52, j));
                    if (i24 > 0) {
                        i14 = android.support.v4.media.session.a.v(i24, C1104k5.b(i15 << 3), i24, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 40:
                    i7 = i11;
                    c6 = 2;
                    List list14 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s515 = Y5.f7795a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        i14 = android.support.v4.media.session.a.v(size8, C1104k5.b(i15 << 3), size8, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 41:
                    i7 = i11;
                    c6 = 2;
                    List list15 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s516 = Y5.f7795a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        i14 = android.support.v4.media.session.a.v(size9, C1104k5.b(i15 << 3), size9, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 42:
                    i7 = i11;
                    c6 = 2;
                    List list16 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s517 = Y5.f7795a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        i14 = android.support.v4.media.session.a.v(size10, C1104k5.b(i15 << 3), size10, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 43:
                    i7 = i11;
                    c6 = 2;
                    int m6 = Y5.m((List) unsafe.getObject(abstractC1208y52, j));
                    if (m6 > 0) {
                        i14 = android.support.v4.media.session.a.v(m6, C1104k5.b(i15 << 3), m6, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 44:
                    i7 = i11;
                    c6 = 2;
                    int f6 = Y5.f((List) unsafe.getObject(abstractC1208y52, j));
                    if (f6 > 0) {
                        i14 = android.support.v4.media.session.a.v(f6, C1104k5.b(i15 << 3), f6, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 45:
                    i7 = i11;
                    c6 = 2;
                    List list17 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s518 = Y5.f7795a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        i14 = android.support.v4.media.session.a.v(size11, C1104k5.b(i15 << 3), size11, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 46:
                    i7 = i11;
                    c6 = 2;
                    List list18 = (List) unsafe.getObject(abstractC1208y52, j);
                    C1166s5 c1166s519 = Y5.f7795a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        i14 = android.support.v4.media.session.a.v(size12, C1104k5.b(i15 << 3), size12, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 47:
                    i7 = i11;
                    c6 = 2;
                    int k6 = Y5.k((List) unsafe.getObject(abstractC1208y52, j));
                    if (k6 > 0) {
                        i14 = android.support.v4.media.session.a.v(k6, C1104k5.b(i15 << 3), k6, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 48:
                    i7 = i11;
                    c6 = 2;
                    int l6 = Y5.l((List) unsafe.getObject(abstractC1208y52, j));
                    if (l6 > 0) {
                        i14 = android.support.v4.media.session.a.v(l6, C1104k5.b(i15 << 3), l6, i14);
                    }
                    i11 = i7;
                    i6 = 1;
                    break;
                case 49:
                    i7 = i11;
                    c6 = 2;
                    List list19 = (List) unsafe.getObject(abstractC1208y52, j);
                    X5 D8 = r52.D(i12);
                    C1166s5 c1166s520 = Y5.f7795a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        i8 = 0;
                    } else {
                        i8 = 0;
                        for (int i25 = 0; i25 < size13; i25++) {
                            AbstractC1032b5 abstractC1032b52 = (AbstractC1032b5) list19.get(i25);
                            int b15 = C1104k5.b(i15 << 3);
                            i8 += abstractC1032b52.a(D8) + b15 + b15;
                        }
                    }
                    i14 += i8;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC1208y52, j);
                    int i26 = i12 / 3;
                    N5 n52 = (N5) object3;
                    M5 m52 = (M5) r52.f7763b[i26 + i26];
                    if (n52.isEmpty()) {
                        b9 = 0;
                    } else {
                        b9 = 0;
                        for (Map.Entry entry2 : n52.entrySet()) {
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            m52.getClass();
                            int b16 = C1104k5.b(i15 << 3);
                            C0058o c0058o = m52.f7725a;
                            int i27 = i11;
                            int a9 = C1136o5.a((EnumC1113l6) c0058o.f702U, 2, value) + C1136o5.a((EnumC1113l6) c0058o.f700S, 1, key);
                            b9 = android.support.v4.media.session.a.v(a9, a9, b16, b9);
                            i11 = i27;
                        }
                    }
                    i7 = i11;
                    c6 = 2;
                    i14 += b9;
                    i11 = i7;
                    i6 = 1;
                    break;
                case 51:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 52:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 53:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        long B6 = B(j, abstractC1208y52);
                        b10 = C1104k5.b(i15 << 3);
                        c8 = C1104k5.c(B6);
                        i14 += c8 + b10;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 54:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        long B7 = B(j, abstractC1208y52);
                        b10 = C1104k5.b(i15 << 3);
                        c8 = C1104k5.c(B7);
                        i14 += c8 + b10;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 55:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        long x6 = x(j, abstractC1208y52);
                        b10 = C1104k5.b(i15 << 3);
                        c8 = C1104k5.c(x6);
                        i14 += c8 + b10;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 56:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 57:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 58:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 1, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 59:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        int i28 = i15 << 3;
                        Object object4 = unsafe.getObject(abstractC1208y52, j);
                        if (object4 instanceof AbstractC1096j5) {
                            int b17 = C1104k5.b(i28);
                            int c14 = ((AbstractC1096j5) object4).c();
                            i14 = android.support.v4.media.session.a.v(c14, c14, b17, i14);
                        } else {
                            b10 = C1104k5.b(i28);
                            c8 = C1104k5.a((String) object4);
                            i14 += c8 + b10;
                        }
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 60:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        Object object5 = unsafe.getObject(abstractC1208y52, j);
                        X5 D9 = r52.D(i12);
                        C1166s5 c1166s521 = Y5.f7795a;
                        int b18 = C1104k5.b(i15 << 3);
                        int a10 = ((AbstractC1032b5) object5).a(D9);
                        i14 = android.support.v4.media.session.a.v(a10, a10, b18, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 61:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        AbstractC1096j5 abstractC1096j52 = (AbstractC1096j5) unsafe.getObject(abstractC1208y52, j);
                        int b19 = C1104k5.b(i15 << 3);
                        int c15 = abstractC1096j52.c();
                        i14 = android.support.v4.media.session.a.v(c15, c15, b19, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 62:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(x(j, abstractC1208y52), C1104k5.b(i15 << 3), i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 63:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        long x7 = x(j, abstractC1208y52);
                        b10 = C1104k5.b(i15 << 3);
                        c8 = C1104k5.c(x7);
                        i14 += c8 + b10;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 4, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 65:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        i14 = android.support.v4.media.session.a.t(i15 << 3, 8, i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 66:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        int x8 = x(j, abstractC1208y52);
                        i14 = android.support.v4.media.session.a.t((x8 >> 31) ^ (x8 + x8), C1104k5.b(i15 << 3), i14);
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 67:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        long B8 = B(j, abstractC1208y52);
                        b10 = C1104k5.b(i15 << 3);
                        c8 = C1104k5.c((B8 >> 63) ^ (B8 + B8));
                        i14 += c8 + b10;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                case 68:
                    if (r52.s(abstractC1208y52, i15, i12)) {
                        AbstractC1032b5 abstractC1032b53 = (AbstractC1032b5) unsafe.getObject(abstractC1208y52, j);
                        X5 D10 = r52.D(i12);
                        int b20 = C1104k5.b(i15 << 3);
                        i14 += abstractC1032b53.a(D10) + b20 + b20;
                    }
                    c6 = 2;
                    i6 = 1;
                    break;
                default:
                    c6 = 2;
                    i6 = 1;
                    break;
            }
            i12 += 3;
            i9 = i6;
            i10 = 1048575;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0738 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.lang.Object r24, com.google.android.gms.internal.mlkit_vision_text_bundled_common.L5 r25) {
        /*
            Method dump skipped, instructions count: 2016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5.h(java.lang.Object, com.google.android.gms.internal.mlkit_vision_text_bundled_common.L5):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5
    public final Object i() {
        return (AbstractC1208y5) ((AbstractC1208y5) this.f7766e).i(4, null);
    }

    public final void j(int i5, Object obj, Object obj2) {
        if (p(i5, obj2)) {
            int A6 = A(i5) & 1048575;
            Unsafe unsafe = f7761m;
            long j = A6;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f7762a[i5] + " is present but null: " + obj2.toString());
            }
            X5 D5 = D(i5);
            if (!p(i5, obj)) {
                if (r(object)) {
                    Object i6 = D5.i();
                    D5.e(i6, object);
                    unsafe.putObject(obj, j, i6);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                l(i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object i7 = D5.i();
                D5.e(i7, object2);
                unsafe.putObject(obj, j, i7);
                object2 = i7;
            }
            D5.e(object2, object);
        }
    }

    public final void k(int i5, Object obj, Object obj2) {
        int[] iArr = this.f7762a;
        int i6 = iArr[i5];
        if (s(obj2, i6, i5)) {
            int A6 = A(i5) & 1048575;
            Unsafe unsafe = f7761m;
            long j = A6;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2.toString());
            }
            X5 D5 = D(i5);
            if (!s(obj, i6, i5)) {
                if (r(object)) {
                    Object i7 = D5.i();
                    D5.e(i7, object);
                    unsafe.putObject(obj, j, i7);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                AbstractC1089i6.i(obj, iArr[i5 + 2] & 1048575, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object i8 = D5.i();
                D5.e(i8, object2);
                unsafe.putObject(obj, j, i8);
                object2 = i8;
            }
            D5.e(object2, object);
        }
    }

    public final void l(int i5, Object obj) {
        int i6 = this.f7762a[i5 + 2];
        long j = 1048575 & i6;
        if (j == 1048575) {
            return;
        }
        AbstractC1089i6.i(obj, j, (1 << (i6 >>> 20)) | AbstractC1089i6.d(j, obj));
    }

    public final void m(int i5, Object obj, Object obj2) {
        f7761m.putObject(obj, A(i5) & 1048575, obj2);
        l(i5, obj);
    }

    public final void n(Object obj, int i5, Object obj2, int i6) {
        f7761m.putObject(obj, A(i6) & 1048575, obj2);
        AbstractC1089i6.i(obj, this.f7762a[i6 + 2] & 1048575, i5);
    }

    public final boolean o(AbstractC1208y5 abstractC1208y5, AbstractC1208y5 abstractC1208y52, int i5) {
        return p(i5, abstractC1208y5) == p(i5, abstractC1208y52);
    }

    public final boolean p(int i5, Object obj) {
        int i6 = this.f7762a[i5 + 2];
        long j = i6 & 1048575;
        if (j == 1048575) {
            int A6 = A(i5);
            long j6 = A6 & 1048575;
            switch (z(A6)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC1089i6.f7888c.a(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC1089i6.f7888c.b(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC1089i6.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC1089i6.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC1089i6.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC1089i6.f7888c.g(j6, obj);
                case 8:
                    Object g2 = AbstractC1089i6.g(j6, obj);
                    if (g2 instanceof String) {
                        if (((String) g2).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(g2 instanceof AbstractC1096j5)) {
                            throw new IllegalArgumentException();
                        }
                        if (AbstractC1096j5.f7893T.equals(g2)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (AbstractC1089i6.g(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC1096j5.f7893T.equals(AbstractC1089i6.g(j6, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC1089i6.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC1089i6.d(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC1089i6.e(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC1089i6.g(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i6 >>> 20)) & AbstractC1089i6.d(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean q(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? p(i5, obj) : (i7 & i8) != 0;
    }

    public final boolean s(Object obj, int i5, int i6) {
        return AbstractC1089i6.d((long) (this.f7762a[i6 + 2] & 1048575), obj) == i5;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int u(java.lang.Object r41, byte[] r42, int r43, int r44, int r45, com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1064f5 r46) {
        /*
            Method dump skipped, instructions count: 4418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5.u(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.f5):int");
    }

    public final int y(int i5, int i6) {
        int[] iArr = this.f7762a;
        int length = (iArr.length / 3) - 1;
        while (i6 <= length) {
            int i7 = (length + i6) >>> 1;
            int i8 = i7 * 3;
            int i9 = iArr[i8];
            if (i5 == i9) {
                return i8;
            }
            if (i5 < i9) {
                length = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
        }
        return -1;
    }
}
