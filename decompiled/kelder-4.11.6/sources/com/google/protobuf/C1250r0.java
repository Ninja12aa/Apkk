package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Build;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1250r0 implements A0 {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f8395n = new int[0];

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f8396o = R0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f8397a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f8398b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8399c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8400d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1245o0 f8401e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8402f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f8403g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8404h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8405i;
    public final C1254t0 j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC1223d0 f8406k;

    /* renamed from: l, reason: collision with root package name */
    public final J0 f8407l;

    /* renamed from: m, reason: collision with root package name */
    public final C1237k0 f8408m;

    public C1250r0(int[] iArr, Object[] objArr, int i5, int i6, InterfaceC1245o0 interfaceC1245o0, int[] iArr2, int i7, int i8, C1254t0 c1254t0, AbstractC1223d0 abstractC1223d0, J0 j02, C1261x c1261x, C1237k0 c1237k0) {
        this.f8397a = iArr;
        this.f8398b = objArr;
        this.f8399c = i5;
        this.f8400d = i6;
        this.f8402f = interfaceC1245o0 instanceof I;
        this.f8403g = iArr2;
        this.f8404h = i7;
        this.f8405i = i8;
        this.j = c1254t0;
        this.f8406k = abstractC1223d0;
        this.f8407l = j02;
        this.f8401e = interfaceC1245o0;
        this.f8408m = c1237k0;
    }

    public static C1250r0 C(C1266z0 c1266z0, C1254t0 c1254t0, AbstractC1223d0 abstractC1223d0, J0 j02, C1261x c1261x, C1237k0 c1237k0) {
        if (c1266z0 instanceof C1266z0) {
            return D(c1266z0, c1254t0, abstractC1223d0, j02, c1261x, c1237k0);
        }
        c1266z0.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.protobuf.C1250r0 D(com.google.protobuf.C1266z0 r34, com.google.protobuf.C1254t0 r35, com.google.protobuf.AbstractC1223d0 r36, com.google.protobuf.J0 r37, com.google.protobuf.C1261x r38, com.google.protobuf.C1237k0 r39) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1250r0.D(com.google.protobuf.z0, com.google.protobuf.t0, com.google.protobuf.d0, com.google.protobuf.J0, com.google.protobuf.x, com.google.protobuf.k0):com.google.protobuf.r0");
    }

    public static long E(int i5) {
        return i5 & 1048575;
    }

    public static int F(long j, Object obj) {
        return ((Integer) R0.f8292c.k(j, obj)).intValue();
    }

    public static long G(long j, Object obj) {
        return ((Long) R0.f8292c.k(j, obj)).longValue();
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
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int V(int i5) {
        return (i5 & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (u(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static int m(byte[] bArr, int i5, int i6, Z0 z02, Class cls, com.google.android.gms.internal.measurement.P p6) {
        switch (z02.ordinal()) {
            case 0:
                p6.f7063c = Double.valueOf(Double.longBitsToDouble(F0.f(bArr, i5)));
                return i5 + 8;
            case 1:
                p6.f7063c = Float.valueOf(Float.intBitsToFloat(F0.e(bArr, i5)));
                return i5 + 4;
            case 2:
            case 3:
                int p7 = F0.p(bArr, i5, p6);
                p6.f7063c = Long.valueOf(p6.f7062b);
                return p7;
            case 4:
            case 12:
            case 13:
                int n4 = F0.n(bArr, i5, p6);
                p6.f7063c = Integer.valueOf(p6.f7061a);
                return n4;
            case 5:
            case 15:
                p6.f7063c = Long.valueOf(F0.f(bArr, i5));
                return i5 + 8;
            case 6:
            case 14:
                p6.f7063c = Integer.valueOf(F0.e(bArr, i5));
                return i5 + 4;
            case 7:
                int p8 = F0.p(bArr, i5, p6);
                p6.f7063c = Boolean.valueOf(p6.f7062b != 0);
                return p8;
            case 8:
                int n5 = F0.n(bArr, i5, p6);
                int i7 = p6.f7061a;
                if (i7 < 0) {
                    throw X.e();
                }
                if (i7 == 0) {
                    p6.f7063c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                    return n5;
                }
                p6.f7063c = U0.f8299a.j(bArr, n5, i7);
                return n5 + i7;
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                A0 a3 = C1262x0.f8423c.a(cls);
                Object d4 = a3.d();
                int v3 = F0.v(d4, a3, bArr, i5, i6, p6);
                a3.b(d4);
                p6.f7063c = d4;
                return v3;
            case 11:
                return F0.d(bArr, i5, p6);
            case 16:
                int n6 = F0.n(bArr, i5, p6);
                p6.f7063c = Integer.valueOf(AbstractC1244o.b(p6.f7061a));
                return n6;
            case 17:
                int p9 = F0.p(bArr, i5, p6);
                p6.f7063c = Long.valueOf(AbstractC1244o.c(p6.f7062b));
                return p9;
        }
    }

    public static I0 r(Object obj) {
        I i5 = (I) obj;
        I0 i02 = i5.unknownFields;
        if (i02 != I0.f8276f) {
            return i02;
        }
        I0 i03 = new I0();
        i5.unknownFields = i03;
        return i03;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof I) {
            return ((I) obj).isMutable();
        }
        return true;
    }

    public final Object A(int i5, Object obj) {
        A0 q2 = q(i5);
        long W5 = W(i5) & 1048575;
        if (!s(i5, obj)) {
            return q2.d();
        }
        Object object = f8396o.getObject(obj, W5);
        if (u(object)) {
            return object;
        }
        Object d4 = q2.d();
        if (object != null) {
            q2.a(d4, object);
        }
        return d4;
    }

    public final Object B(Object obj, int i5, int i6) {
        A0 q2 = q(i6);
        if (!v(obj, i5, i6)) {
            return q2.d();
        }
        Object object = f8396o.getObject(obj, W(i6) & 1048575);
        if (u(object)) {
            return object;
        }
        Object d4 = q2.d();
        if (object != null) {
            q2.a(d4, object);
        }
        return d4;
    }

    public final int H(Object obj, byte[] bArr, int i5, int i6, int i7, long j, com.google.android.gms.internal.measurement.P p6) {
        int m6;
        Unsafe unsafe = f8396o;
        Object p7 = p(i7);
        Object object = unsafe.getObject(obj, j);
        this.f8408m.getClass();
        if (!((C1235j0) object).f8358S) {
            C1235j0 f6 = C1235j0.f8357T.f();
            C1237k0.a(f6, object);
            unsafe.putObject(obj, j, f6);
            object = f6;
        }
        C1231h0 c1231h0 = ((C1233i0) p7).f8354a;
        C1235j0 c1235j0 = (C1235j0) object;
        int n4 = F0.n(bArr, i5, p6);
        int i8 = p6.f7061a;
        if (i8 < 0 || i8 > i6 - n4) {
            throw X.g();
        }
        int i9 = n4 + i8;
        Object obj2 = c1231h0.f8353c;
        Object obj3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        Object obj4 = obj2;
        while (n4 < i9) {
            int i10 = n4 + 1;
            int i11 = bArr[n4];
            if (i11 < 0) {
                i10 = F0.m(i11, bArr, i10, p6);
                i11 = p6.f7061a;
            }
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    Z0 z02 = c1231h0.f8352b;
                    if (i13 == z02.f8321T) {
                        m6 = m(bArr, i10, i6, z02, obj2.getClass(), p6);
                        obj4 = p6.f7063c;
                        n4 = m6;
                    }
                }
                n4 = F0.x(i11, bArr, i10, i6, p6);
            } else {
                V0 v02 = c1231h0.f8351a;
                if (i13 == v02.f8321T) {
                    m6 = m(bArr, i10, i6, v02, null, p6);
                    obj3 = p6.f7063c;
                    n4 = m6;
                } else {
                    n4 = F0.x(i11, bArr, i10, i6, p6);
                }
            }
        }
        if (n4 != i9) {
            throw X.f();
        }
        c1235j0.put(obj3, obj4);
        return i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int I(Object obj, byte[] bArr, int i5, int i6, int i7, com.google.android.gms.internal.measurement.P p6) {
        C1250r0 c1250r0;
        int i8;
        Unsafe unsafe;
        Object obj2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe2;
        com.google.android.gms.internal.measurement.P p7;
        Object obj3;
        byte[] bArr2;
        int i18;
        int i19;
        Unsafe unsafe3;
        int i20;
        Unsafe unsafe4;
        int i21;
        com.google.android.gms.internal.measurement.P p8;
        byte[] bArr3;
        Unsafe unsafe5;
        com.google.android.gms.internal.measurement.P p9;
        byte[] bArr4;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        C1250r0 c1250r02 = this;
        Object obj4 = obj;
        byte[] bArr5 = bArr;
        int i27 = i6;
        com.google.android.gms.internal.measurement.P p10 = p6;
        l(obj4);
        Unsafe unsafe6 = f8396o;
        int i28 = i5;
        int i29 = -1;
        int i30 = 0;
        int i31 = 0;
        int i32 = 1048575;
        int i33 = 0;
        while (true) {
            if (i28 < i27) {
                int i34 = i28 + 1;
                int i35 = bArr5[i28];
                if (i35 < 0) {
                    i34 = F0.m(i35, bArr5, i34, p10);
                    i35 = p10.f7061a;
                }
                int i36 = i34;
                int i37 = i35;
                int i38 = i37 >>> 3;
                int i39 = i37 & 7;
                int i40 = c1250r02.f8400d;
                int i41 = c1250r02.f8399c;
                if (i38 > i29) {
                    i11 = (i38 < i41 || i38 > i40) ? -1 : c1250r02.S(i38, i30 / 3);
                    i10 = 0;
                } else if (i38 < i41 || i38 > i40) {
                    i10 = 0;
                    i11 = -1;
                } else {
                    i10 = 0;
                    i11 = c1250r02.S(i38, 0);
                }
                int i42 = i11;
                if (i42 == -1) {
                    c1250r0 = c1250r02;
                    i12 = i36;
                    unsafe = unsafe6;
                    i13 = i38;
                    i42 = i10;
                    i14 = i37;
                    obj2 = obj4;
                } else {
                    int[] iArr = c1250r02.f8397a;
                    int i43 = iArr[i42 + 1];
                    int i44 = i10;
                    int V5 = V(i43);
                    long j = i43 & 1048575;
                    if (V5 <= 17) {
                        int i45 = iArr[i42 + 2];
                        int i46 = 1 << (i45 >>> 20);
                        int i47 = i45 & 1048575;
                        if (i47 != i32) {
                            if (i32 != 1048575) {
                                unsafe6.putInt(obj4, i32, i33);
                            }
                            i32 = i47;
                            i33 = i47 == 1048575 ? i44 : unsafe6.getInt(obj4, i47);
                        }
                        switch (V5) {
                            case 0:
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                unsafe5 = unsafe6;
                                com.google.android.gms.internal.measurement.P p11 = p10;
                                if (i39 != 1) {
                                    unsafe3 = unsafe5;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    R0.f8292c.o(obj, j, Double.longBitsToDouble(F0.f(bArr, i17)));
                                    obj4 = obj;
                                    i28 = i17 + 8;
                                    i33 |= i46;
                                    i29 = i15;
                                    i27 = i6;
                                    bArr5 = bArr;
                                    p10 = p11;
                                    i30 = i42;
                                    unsafe6 = unsafe5;
                                    i31 = i16;
                                }
                            case 1:
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                unsafe5 = unsafe6;
                                p9 = p10;
                                bArr4 = bArr;
                                if (i39 != 5) {
                                    unsafe3 = unsafe5;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    R0.f8292c.p(obj4, j, Float.intBitsToFloat(F0.e(bArr4, i17)));
                                    i28 = i17 + 4;
                                    i33 |= i46;
                                    i27 = i6;
                                    bArr5 = bArr4;
                                    p10 = p9;
                                    i31 = i16;
                                    i30 = i42;
                                    unsafe6 = unsafe5;
                                    i29 = i15;
                                }
                            case 2:
                            case 3:
                                unsafe2 = unsafe6;
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                p9 = p10;
                                bArr4 = bArr;
                                if (i39 != 0) {
                                    unsafe3 = unsafe2;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    int p12 = F0.p(bArr4, i17, p9);
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, j, p9.f7062b);
                                    unsafe5 = unsafe2;
                                    obj4 = obj5;
                                    i33 |= i46;
                                    i27 = i6;
                                    i28 = p12;
                                    bArr5 = bArr4;
                                    p10 = p9;
                                    i31 = i16;
                                    i30 = i42;
                                    unsafe6 = unsafe5;
                                    i29 = i15;
                                }
                            case 4:
                            case 11:
                                unsafe2 = unsafe6;
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                com.google.android.gms.internal.measurement.P p13 = p10;
                                if (i39 != 0) {
                                    unsafe3 = unsafe2;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    int n4 = F0.n(bArr, i17, p13);
                                    unsafe2.putInt(obj4, j, p13.f7061a);
                                    i33 |= i46;
                                    unsafe6 = unsafe2;
                                    bArr5 = bArr;
                                    p10 = p13;
                                    i27 = i6;
                                    i28 = n4;
                                    i31 = i16;
                                    i30 = i42;
                                    i29 = i15;
                                }
                            case 5:
                            case 14:
                                com.google.android.gms.internal.measurement.P p14 = p10;
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                Object obj6 = obj4;
                                if (i39 != 1) {
                                    obj4 = obj6;
                                    unsafe2 = unsafe6;
                                    unsafe3 = unsafe2;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    Unsafe unsafe7 = unsafe6;
                                    unsafe7.putLong(obj6, j, F0.f(bArr, i17));
                                    obj4 = obj6;
                                    i28 = i17 + 8;
                                    i33 |= i46;
                                    unsafe6 = unsafe7;
                                    bArr5 = bArr;
                                    p10 = p14;
                                    i29 = i15;
                                    i27 = i6;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 6:
                            case 13:
                                p7 = p10;
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i39 != 5) {
                                    obj4 = obj3;
                                    unsafe3 = unsafe6;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    unsafe6.putInt(obj3, j, F0.e(bArr2, i17));
                                    i18 = i17 + 4;
                                    i33 |= i46;
                                    int i48 = i18;
                                    bArr5 = bArr2;
                                    obj4 = obj3;
                                    p10 = p7;
                                    i28 = i48;
                                    i29 = i15;
                                    i27 = i6;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 7:
                                p7 = p10;
                                i15 = i38;
                                i16 = i37;
                                i19 = i36;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i39 != 0) {
                                    obj4 = obj3;
                                    i17 = i19;
                                    unsafe3 = unsafe6;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    i18 = F0.p(bArr2, i19, p7);
                                    R0.f8292c.m(obj3, j, p7.f7062b != 0 ? 1 : i44);
                                    i33 |= i46;
                                    int i482 = i18;
                                    bArr5 = bArr2;
                                    obj4 = obj3;
                                    p10 = p7;
                                    i28 = i482;
                                    i29 = i15;
                                    i27 = i6;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 8:
                                p7 = p10;
                                i15 = i38;
                                i16 = i37;
                                i19 = i36;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i39 != 2) {
                                    obj4 = obj3;
                                    i17 = i19;
                                    unsafe3 = unsafe6;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    if ((i43 & 536870912) != 0) {
                                        i18 = F0.n(bArr2, i19, p7);
                                        i20 = p7.f7061a;
                                        if (i20 < 0) {
                                            throw X.e();
                                        }
                                        if (i20 == 0) {
                                            p7.f7063c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                            unsafe6.putObject(obj3, j, p7.f7063c);
                                            i33 |= i46;
                                            int i4822 = i18;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            p10 = p7;
                                            i28 = i4822;
                                        } else {
                                            p7.f7063c = U0.f8299a.j(bArr2, i18, i20);
                                            i18 += i20;
                                            unsafe6.putObject(obj3, j, p7.f7063c);
                                            i33 |= i46;
                                            int i48222 = i18;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            p10 = p7;
                                            i28 = i48222;
                                        }
                                    } else {
                                        i18 = F0.n(bArr2, i19, p7);
                                        i20 = p7.f7061a;
                                        if (i20 < 0) {
                                            throw X.e();
                                        }
                                        if (i20 == 0) {
                                            p7.f7063c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                            unsafe6.putObject(obj3, j, p7.f7063c);
                                            i33 |= i46;
                                            int i482222 = i18;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            p10 = p7;
                                            i28 = i482222;
                                        } else {
                                            p7.f7063c = new String(bArr2, i18, i20, V.f8300a);
                                            i18 += i20;
                                            unsafe6.putObject(obj3, j, p7.f7063c);
                                            i33 |= i46;
                                            int i4822222 = i18;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            p10 = p7;
                                            i28 = i4822222;
                                        }
                                    }
                                    i29 = i15;
                                    i27 = i6;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 9:
                                Unsafe unsafe8 = unsafe6;
                                i16 = i37;
                                com.google.android.gms.internal.measurement.P p15 = p10;
                                if (i39 != 2) {
                                    p7 = p15;
                                    obj4 = obj4;
                                    unsafe3 = unsafe8;
                                    i15 = i38;
                                    i17 = i36;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    Object obj7 = obj4;
                                    Object A6 = c1250r02.A(i42, obj7);
                                    unsafe6 = unsafe8;
                                    int v3 = F0.v(A6, c1250r02.q(i42), bArr, i36, i6, p15);
                                    c1250r02.T(i42, obj7, A6);
                                    i33 |= i46;
                                    bArr5 = bArr;
                                    obj4 = obj7;
                                    p10 = p15;
                                    i28 = v3;
                                    i27 = i6;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 10:
                                unsafe4 = unsafe6;
                                i16 = i37;
                                i21 = i36;
                                p8 = p10;
                                bArr3 = bArr;
                                if (i39 != 2) {
                                    unsafe3 = unsafe4;
                                    i15 = i38;
                                    i17 = i21;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    i28 = F0.d(bArr3, i21, p8);
                                    unsafe4.putObject(obj4, j, p8.f7063c);
                                    i33 |= i46;
                                    com.google.android.gms.internal.measurement.P p16 = p8;
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr3;
                                    p10 = p16;
                                    i27 = i6;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 12:
                                unsafe4 = unsafe6;
                                i16 = i37;
                                i21 = i36;
                                com.google.android.gms.internal.measurement.P p17 = p10;
                                if (i39 != 0) {
                                    unsafe3 = unsafe4;
                                    i15 = i38;
                                    i17 = i21;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    int n5 = F0.n(bArr, i21, p17);
                                    int i49 = p17.f7061a;
                                    O o6 = c1250r02.o(i42);
                                    if ((i43 & Integer.MIN_VALUE) == 0 || o6 == null || o6.isInRange(i49)) {
                                        unsafe4.putInt(obj4, j, i49);
                                        i33 |= i46;
                                    } else {
                                        r(obj4).f(i16, Long.valueOf(i49));
                                    }
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr;
                                    p10 = p17;
                                    i28 = n5;
                                    i27 = i6;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 15:
                                unsafe4 = unsafe6;
                                i16 = i37;
                                i21 = i36;
                                p8 = p10;
                                bArr3 = bArr;
                                if (i39 != 0) {
                                    unsafe3 = unsafe4;
                                    i15 = i38;
                                    i17 = i21;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    i28 = F0.n(bArr3, i21, p8);
                                    unsafe4.putInt(obj4, j, AbstractC1244o.b(p8.f7061a));
                                    i33 |= i46;
                                    com.google.android.gms.internal.measurement.P p162 = p8;
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr3;
                                    p10 = p162;
                                    i27 = i6;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 16:
                                com.google.android.gms.internal.measurement.P p18 = p10;
                                i16 = i37;
                                i21 = i36;
                                if (i39 != 0) {
                                    unsafe4 = unsafe6;
                                    unsafe3 = unsafe4;
                                    i15 = i38;
                                    i17 = i21;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    int p19 = F0.p(bArr, i21, p18);
                                    long c6 = AbstractC1244o.c(p18.f7062b);
                                    Object obj8 = obj4;
                                    Unsafe unsafe9 = unsafe6;
                                    unsafe9.putLong(obj8, j, c6);
                                    obj4 = obj8;
                                    i33 |= i46;
                                    unsafe6 = unsafe9;
                                    bArr5 = bArr;
                                    p10 = p18;
                                    i27 = i6;
                                    i28 = p19;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            case 17:
                                if (i39 != 3) {
                                    i16 = i37;
                                    unsafe3 = unsafe6;
                                    i15 = i38;
                                    i17 = i36;
                                    i13 = i15;
                                    c1250r0 = c1250r02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i12 = i17;
                                    i14 = i16;
                                    break;
                                } else {
                                    Object A7 = c1250r02.A(i42, obj4);
                                    i16 = i37;
                                    i28 = F0.u(A7, c1250r02.q(i42), bArr, i36, i6, (i38 << 3) | 4, p10);
                                    c1250r02.T(i42, obj4, A7);
                                    i33 |= i46;
                                    p10 = p10;
                                    bArr5 = bArr;
                                    i27 = i6;
                                    i29 = i38;
                                    i31 = i16;
                                    i30 = i42;
                                }
                            default:
                                unsafe3 = unsafe6;
                                i15 = i38;
                                i16 = i37;
                                i17 = i36;
                                i13 = i15;
                                c1250r0 = c1250r02;
                                obj2 = obj4;
                                unsafe = unsafe3;
                                i12 = i17;
                                i14 = i16;
                                break;
                        }
                    } else {
                        Unsafe unsafe10 = unsafe6;
                        i15 = i38;
                        com.google.android.gms.internal.measurement.P p20 = p10;
                        if (V5 != 27) {
                            if (V5 <= 49) {
                                unsafe = unsafe10;
                                i22 = i32;
                                i23 = i33;
                                int K5 = c1250r02.K(obj, bArr, i36, i6, i37, i15, i39, i42, i43, V5, j, p6);
                                i24 = i37;
                                i42 = i42;
                                if (K5 != i36) {
                                    c1250r02 = this;
                                    obj4 = obj;
                                    bArr5 = bArr;
                                    i27 = i6;
                                    p10 = p6;
                                    i28 = K5;
                                    i29 = i15;
                                } else {
                                    c1250r0 = this;
                                    i12 = K5;
                                    i13 = i15;
                                    i14 = i24;
                                    i32 = i22;
                                    i33 = i23;
                                    obj2 = obj;
                                }
                            } else {
                                unsafe = unsafe10;
                                i25 = i36;
                                i22 = i32;
                                i23 = i33;
                                i26 = i15;
                                i24 = i37;
                                if (V5 != 50) {
                                    i13 = i26;
                                    i14 = i24;
                                    int J5 = J(obj, bArr, i25, i6, i14, i13, i39, i43, V5, j, i42, p6);
                                    c1250r0 = this;
                                    obj2 = obj;
                                    if (J5 != i25) {
                                        bArr5 = bArr;
                                        i27 = i6;
                                        i28 = J5;
                                        c1250r02 = c1250r0;
                                        obj4 = obj2;
                                        i32 = i22;
                                        i33 = i23;
                                        unsafe6 = unsafe;
                                        p10 = p6;
                                        i31 = i14;
                                        i29 = i13;
                                        i30 = i42;
                                    } else {
                                        i12 = J5;
                                        i32 = i22;
                                        i33 = i23;
                                    }
                                } else if (i39 == 2) {
                                    int H5 = H(obj, bArr, i25, i6, i42, j, p6);
                                    if (H5 != i25) {
                                        c1250r02 = this;
                                        obj4 = obj;
                                        bArr5 = bArr;
                                        i27 = i6;
                                        p10 = p6;
                                        i28 = H5;
                                        i29 = i26;
                                    } else {
                                        c1250r0 = this;
                                        obj2 = obj;
                                        i12 = H5;
                                        i13 = i26;
                                        i14 = i24;
                                        i32 = i22;
                                        i33 = i23;
                                    }
                                }
                            }
                            i31 = i24;
                            i30 = i42;
                            i32 = i22;
                            i33 = i23;
                            unsafe6 = unsafe;
                        } else if (i39 == 2) {
                            U u3 = (U) unsafe10.getObject(obj4, j);
                            if (!((AbstractC1222d) u3).f8334S) {
                                int size = u3.size();
                                u3 = u3.d(size == 0 ? 10 : size * 2);
                                unsafe10.putObject(obj4, j, u3);
                            }
                            unsafe6 = unsafe10;
                            bArr5 = bArr;
                            i27 = i6;
                            p10 = p6;
                            i28 = F0.h(c1250r02.q(i42), i37, bArr, i36, i6, u3, p20);
                            i31 = i37;
                            i30 = i42;
                            obj4 = obj;
                            i29 = i15;
                        } else {
                            unsafe = unsafe10;
                            i25 = i36;
                            i23 = i33;
                            i24 = i37;
                            i26 = i15;
                            i22 = i32;
                        }
                        c1250r0 = this;
                        obj2 = obj;
                        i12 = i25;
                        i13 = i26;
                        i14 = i24;
                        i32 = i22;
                        i33 = i23;
                    }
                }
                if (i14 != i7 || i7 == 0) {
                    int i50 = i14;
                    i28 = F0.i(i50, bArr, i12, i6, r(obj2), p6);
                    i31 = i50;
                    i29 = i13;
                    c1250r02 = c1250r0;
                    obj4 = obj2;
                    i27 = i6;
                    i30 = i42;
                    unsafe6 = unsafe;
                    bArr5 = bArr;
                    p10 = p6;
                } else {
                    i8 = i6;
                    i9 = i12;
                    i31 = i14;
                }
            } else {
                c1250r0 = c1250r02;
                i8 = i27;
                unsafe = unsafe6;
                obj2 = obj4;
                i9 = i28;
            }
        }
        if (i32 != 1048575) {
            unsafe.putInt(obj2, i32, i33);
        }
        I0 i02 = null;
        int i51 = c1250r0.f8404h;
        while (i51 < c1250r0.f8405i) {
            i02 = (I0) c1250r0.n(obj2, c1250r0.f8403g[i51], i02, c1250r0.f8407l, obj);
            i51++;
            obj2 = obj;
        }
        C1250r0 c1250r03 = c1250r0;
        if (i02 != null) {
            c1250r03.f8407l.getClass();
            ((I) obj).unknownFields = i02;
        }
        if (i7 == 0) {
            if (i9 != i8) {
                throw X.f();
            }
        } else if (i9 > i8 || i31 != i7) {
            throw X.f();
        }
        return i9;
    }

    public final int J(Object obj, byte[] bArr, int i5, int i6, int i7, int i8, int i9, int i10, int i11, long j, int i12, com.google.android.gms.internal.measurement.P p6) {
        Unsafe unsafe = f8396o;
        long j6 = this.f8397a[i12 + 2] & 1048575;
        switch (i11) {
            case 51:
                if (i9 != 1) {
                    return i5;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(F0.f(bArr, i5))));
                int i13 = i5 + 8;
                unsafe.putInt(obj, j6, i8);
                return i13;
            case 52:
                if (i9 != 5) {
                    return i5;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(F0.e(bArr, i5))));
                int i14 = i5 + 4;
                unsafe.putInt(obj, j6, i8);
                return i14;
            case 53:
            case 54:
                if (i9 != 0) {
                    return i5;
                }
                int p7 = F0.p(bArr, i5, p6);
                unsafe.putObject(obj, j, Long.valueOf(p6.f7062b));
                unsafe.putInt(obj, j6, i8);
                return p7;
            case 55:
            case 62:
                if (i9 != 0) {
                    return i5;
                }
                int n4 = F0.n(bArr, i5, p6);
                unsafe.putObject(obj, j, Integer.valueOf(p6.f7061a));
                unsafe.putInt(obj, j6, i8);
                return n4;
            case 56:
            case 65:
                if (i9 != 1) {
                    return i5;
                }
                unsafe.putObject(obj, j, Long.valueOf(F0.f(bArr, i5)));
                int i15 = i5 + 8;
                unsafe.putInt(obj, j6, i8);
                return i15;
            case 57:
            case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                if (i9 != 5) {
                    return i5;
                }
                unsafe.putObject(obj, j, Integer.valueOf(F0.e(bArr, i5)));
                int i16 = i5 + 4;
                unsafe.putInt(obj, j6, i8);
                return i16;
            case 58:
                if (i9 != 0) {
                    return i5;
                }
                int p8 = F0.p(bArr, i5, p6);
                unsafe.putObject(obj, j, Boolean.valueOf(p6.f7062b != 0));
                unsafe.putInt(obj, j6, i8);
                return p8;
            case 59:
                if (i9 != 2) {
                    return i5;
                }
                int n5 = F0.n(bArr, i5, p6);
                int i17 = p6.f7061a;
                if (i17 == 0) {
                    unsafe.putObject(obj, j, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                } else {
                    if ((i10 & 536870912) != 0) {
                        if (!U0.f8299a.t(bArr, n5, n5 + i17)) {
                            throw X.b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, n5, i17, V.f8300a));
                    n5 += i17;
                }
                unsafe.putInt(obj, j6, i8);
                return n5;
            case 60:
                if (i9 != 2) {
                    return i5;
                }
                Object B6 = B(obj, i8, i12);
                int v3 = F0.v(B6, q(i12), bArr, i5, i6, p6);
                U(obj, i8, B6, i12);
                return v3;
            case 61:
                if (i9 != 2) {
                    return i5;
                }
                int d4 = F0.d(bArr, i5, p6);
                unsafe.putObject(obj, j, p6.f7063c);
                unsafe.putInt(obj, j6, i8);
                return d4;
            case 63:
                if (i9 != 0) {
                    return i5;
                }
                int n6 = F0.n(bArr, i5, p6);
                int i18 = p6.f7061a;
                O o6 = o(i12);
                if (o6 != null && !o6.isInRange(i18)) {
                    r(obj).f(i7, Long.valueOf(i18));
                    return n6;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i18));
                unsafe.putInt(obj, j6, i8);
                return n6;
            case 66:
                if (i9 != 0) {
                    return i5;
                }
                int n7 = F0.n(bArr, i5, p6);
                unsafe.putObject(obj, j, Integer.valueOf(AbstractC1244o.b(p6.f7061a)));
                unsafe.putInt(obj, j6, i8);
                return n7;
            case 67:
                if (i9 != 0) {
                    return i5;
                }
                int p9 = F0.p(bArr, i5, p6);
                unsafe.putObject(obj, j, Long.valueOf(AbstractC1244o.c(p6.f7062b)));
                unsafe.putInt(obj, j6, i8);
                return p9;
            case 68:
                if (i9 == 3) {
                    Object B7 = B(obj, i8, i12);
                    int u3 = F0.u(B7, q(i12), bArr, i5, i6, (i7 & (-8)) | 4, p6);
                    U(obj, i8, B7, i12);
                    return u3;
                }
                break;
        }
        return i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int K(Object obj, byte[] bArr, int i5, int i6, int i7, int i8, int i9, int i10, long j, int i11, long j6, com.google.android.gms.internal.measurement.P p6) {
        int o6;
        Unsafe unsafe = f8396o;
        U u3 = (U) unsafe.getObject(obj, j6);
        if (!((AbstractC1222d) u3).f8334S) {
            int size = u3.size();
            u3 = u3.d(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j6, u3);
        }
        U u5 = u3;
        switch (i11) {
            case IWLAN_VALUE:
            case Build.API_LEVELS.API_35 /* 35 */:
                if (i9 == 2) {
                    C1253t c1253t = (C1253t) u5;
                    int n4 = F0.n(bArr, i5, p6);
                    int i12 = p6.f7061a + n4;
                    while (n4 < i12) {
                        c1253t.b(Double.longBitsToDouble(F0.f(bArr, n4)));
                        n4 += 8;
                    }
                    if (n4 == i12) {
                        return n4;
                    }
                    throw X.g();
                }
                if (i9 == 1) {
                    C1253t c1253t2 = (C1253t) u5;
                    c1253t2.b(Double.longBitsToDouble(F0.f(bArr, i5)));
                    int i13 = i5 + 8;
                    while (i13 < i6) {
                        int n5 = F0.n(bArr, i13, p6);
                        if (i7 != p6.f7061a) {
                            return i13;
                        }
                        c1253t2.b(Double.longBitsToDouble(F0.f(bArr, n5)));
                        i13 = n5 + 8;
                    }
                    return i13;
                }
                return i5;
            case LTE_CA_VALUE:
            case Build.API_LEVELS.API_36 /* 36 */:
                if (i9 == 2) {
                    B b2 = (B) u5;
                    int n6 = F0.n(bArr, i5, p6);
                    int i14 = p6.f7061a + n6;
                    while (n6 < i14) {
                        b2.b(Float.intBitsToFloat(F0.e(bArr, n6)));
                        n6 += 4;
                    }
                    if (n6 == i14) {
                        return n6;
                    }
                    throw X.g();
                }
                if (i9 == 5) {
                    B b4 = (B) u5;
                    b4.b(Float.intBitsToFloat(F0.e(bArr, i5)));
                    int i15 = i5 + 4;
                    while (i15 < i6) {
                        int n7 = F0.n(bArr, i15, p6);
                        if (i7 != p6.f7061a) {
                            return i15;
                        }
                        b4.b(Float.intBitsToFloat(F0.e(bArr, n7)));
                        i15 = n7 + 4;
                    }
                    return i15;
                }
                return i5;
            case 20:
            case Build.API_LEVELS.API_21 /* 21 */:
            case 37:
            case 38:
                if (i9 == 2) {
                    C1225e0 c1225e0 = (C1225e0) u5;
                    int n8 = F0.n(bArr, i5, p6);
                    int i16 = p6.f7061a + n8;
                    while (n8 < i16) {
                        n8 = F0.p(bArr, n8, p6);
                        c1225e0.b(p6.f7062b);
                    }
                    if (n8 == i16) {
                        return n8;
                    }
                    throw X.g();
                }
                if (i9 == 0) {
                    C1225e0 c1225e02 = (C1225e0) u5;
                    int p7 = F0.p(bArr, i5, p6);
                    c1225e02.b(p6.f7062b);
                    while (p7 < i6) {
                        int n9 = F0.n(bArr, p7, p6);
                        if (i7 != p6.f7061a) {
                            return p7;
                        }
                        p7 = F0.p(bArr, n9, p6);
                        c1225e02.b(p6.f7062b);
                    }
                    return p7;
                }
                return i5;
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_29 /* 29 */:
            case 39:
            case 43:
                if (i9 != 2) {
                    if (i9 == 0) {
                        return F0.o(i7, bArr, i5, i6, u5, p6);
                    }
                    return i5;
                }
                J j7 = (J) u5;
                int n10 = F0.n(bArr, i5, p6);
                int i17 = p6.f7061a + n10;
                while (n10 < i17) {
                    n10 = F0.n(bArr, n10, p6);
                    j7.b(p6.f7061a);
                }
                if (n10 == i17) {
                    return n10;
                }
                throw X.g();
            case Build.API_LEVELS.API_23 /* 23 */:
            case 32:
            case 40:
            case 46:
                if (i9 == 2) {
                    C1225e0 c1225e03 = (C1225e0) u5;
                    int n11 = F0.n(bArr, i5, p6);
                    int i18 = p6.f7061a + n11;
                    while (n11 < i18) {
                        c1225e03.b(F0.f(bArr, n11));
                        n11 += 8;
                    }
                    if (n11 == i18) {
                        return n11;
                    }
                    throw X.g();
                }
                if (i9 == 1) {
                    C1225e0 c1225e04 = (C1225e0) u5;
                    c1225e04.b(F0.f(bArr, i5));
                    int i19 = i5 + 8;
                    while (i19 < i6) {
                        int n12 = F0.n(bArr, i19, p6);
                        if (i7 != p6.f7061a) {
                            return i19;
                        }
                        c1225e04.b(F0.f(bArr, n12));
                        i19 = n12 + 8;
                    }
                    return i19;
                }
                return i5;
            case 24:
            case Build.API_LEVELS.API_31 /* 31 */:
            case 41:
            case 45:
                if (i9 == 2) {
                    J j8 = (J) u5;
                    int n13 = F0.n(bArr, i5, p6);
                    int i20 = p6.f7061a + n13;
                    while (n13 < i20) {
                        j8.b(F0.e(bArr, n13));
                        n13 += 4;
                    }
                    if (n13 == i20) {
                        return n13;
                    }
                    throw X.g();
                }
                if (i9 == 5) {
                    J j9 = (J) u5;
                    j9.b(F0.e(bArr, i5));
                    int i21 = i5 + 4;
                    while (i21 < i6) {
                        int n14 = F0.n(bArr, i21, p6);
                        if (i7 != p6.f7061a) {
                            return i21;
                        }
                        j9.b(F0.e(bArr, n14));
                        i21 = n14 + 4;
                    }
                    return i21;
                }
                return i5;
            case 25:
            case 42:
                if (i9 == 2) {
                    C1226f c1226f = (C1226f) u5;
                    int n15 = F0.n(bArr, i5, p6);
                    int i22 = p6.f7061a + n15;
                    while (n15 < i22) {
                        n15 = F0.p(bArr, n15, p6);
                        c1226f.b(p6.f7062b != 0);
                    }
                    if (n15 == i22) {
                        return n15;
                    }
                    throw X.g();
                }
                if (i9 == 0) {
                    C1226f c1226f2 = (C1226f) u5;
                    int p8 = F0.p(bArr, i5, p6);
                    c1226f2.b(p6.f7062b != 0);
                    while (p8 < i6) {
                        int n16 = F0.n(bArr, p8, p6);
                        if (i7 != p6.f7061a) {
                            return p8;
                        }
                        p8 = F0.p(bArr, n16, p6);
                        c1226f2.b(p6.f7062b != 0);
                    }
                    return p8;
                }
                return i5;
            case Build.API_LEVELS.API_26 /* 26 */:
                if (i9 == 2) {
                    if ((j & 536870912) == 0) {
                        int n17 = F0.n(bArr, i5, p6);
                        int i23 = p6.f7061a;
                        if (i23 < 0) {
                            throw X.e();
                        }
                        if (i23 == 0) {
                            u5.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                        } else {
                            u5.add(new String(bArr, n17, i23, V.f8300a));
                            n17 += i23;
                        }
                        while (n17 < i6) {
                            int n18 = F0.n(bArr, n17, p6);
                            if (i7 != p6.f7061a) {
                                return n17;
                            }
                            n17 = F0.n(bArr, n18, p6);
                            int i24 = p6.f7061a;
                            if (i24 < 0) {
                                throw X.e();
                            }
                            if (i24 == 0) {
                                u5.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                            } else {
                                u5.add(new String(bArr, n17, i24, V.f8300a));
                                n17 += i24;
                            }
                        }
                        return n17;
                    }
                    int n19 = F0.n(bArr, i5, p6);
                    int i25 = p6.f7061a;
                    if (i25 < 0) {
                        throw X.e();
                    }
                    if (i25 == 0) {
                        u5.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                    } else {
                        int i26 = n19 + i25;
                        if (!U0.f8299a.t(bArr, n19, i26)) {
                            throw X.b();
                        }
                        u5.add(new String(bArr, n19, i25, V.f8300a));
                        n19 = i26;
                    }
                    while (n19 < i6) {
                        int n20 = F0.n(bArr, n19, p6);
                        if (i7 != p6.f7061a) {
                            return n19;
                        }
                        n19 = F0.n(bArr, n20, p6);
                        int i27 = p6.f7061a;
                        if (i27 < 0) {
                            throw X.e();
                        }
                        if (i27 == 0) {
                            u5.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                        } else {
                            int i28 = n19 + i27;
                            if (!U0.f8299a.t(bArr, n19, i28)) {
                                throw X.b();
                            }
                            u5.add(new String(bArr, n19, i27, V.f8300a));
                            n19 = i28;
                        }
                    }
                    return n19;
                }
                return i5;
            case Build.API_LEVELS.API_27 /* 27 */:
                if (i9 == 2) {
                    return F0.h(q(i10), i7, bArr, i5, i6, u5, p6);
                }
                return i5;
            case Build.API_LEVELS.API_28 /* 28 */:
                if (i9 == 2) {
                    int n21 = F0.n(bArr, i5, p6);
                    int i29 = p6.f7061a;
                    if (i29 < 0) {
                        throw X.e();
                    }
                    if (i29 > bArr.length - n21) {
                        throw X.g();
                    }
                    if (i29 == 0) {
                        u5.add(AbstractC1236k.f8359T);
                    } else {
                        u5.add(AbstractC1236k.c(bArr, n21, i29));
                        n21 += i29;
                    }
                    while (n21 < i6) {
                        int n22 = F0.n(bArr, n21, p6);
                        if (i7 != p6.f7061a) {
                            return n21;
                        }
                        n21 = F0.n(bArr, n22, p6);
                        int i30 = p6.f7061a;
                        if (i30 < 0) {
                            throw X.e();
                        }
                        if (i30 > bArr.length - n21) {
                            throw X.g();
                        }
                        if (i30 == 0) {
                            u5.add(AbstractC1236k.f8359T);
                        } else {
                            u5.add(AbstractC1236k.c(bArr, n21, i30));
                            n21 += i30;
                        }
                    }
                    return n21;
                }
                return i5;
            case Build.API_LEVELS.API_30 /* 30 */:
            case 44:
                if (i9 != 2) {
                    if (i9 == 0) {
                        o6 = F0.o(i7, bArr, i5, i6, u5, p6);
                    }
                    return i5;
                }
                J j10 = (J) u5;
                o6 = F0.n(bArr, i5, p6);
                int i31 = p6.f7061a + o6;
                while (o6 < i31) {
                    o6 = F0.n(bArr, o6, p6);
                    j10.b(p6.f7061a);
                }
                if (o6 != i31) {
                    throw X.g();
                }
                B0.j(obj, i8, u5, o(i10), null, this.f8407l);
                return o6;
            case Build.API_LEVELS.API_33 /* 33 */:
            case 47:
                if (i9 == 2) {
                    J j11 = (J) u5;
                    int n23 = F0.n(bArr, i5, p6);
                    int i32 = p6.f7061a + n23;
                    while (n23 < i32) {
                        n23 = F0.n(bArr, n23, p6);
                        j11.b(AbstractC1244o.b(p6.f7061a));
                    }
                    if (n23 == i32) {
                        return n23;
                    }
                    throw X.g();
                }
                if (i9 == 0) {
                    J j12 = (J) u5;
                    int n24 = F0.n(bArr, i5, p6);
                    j12.b(AbstractC1244o.b(p6.f7061a));
                    while (n24 < i6) {
                        int n25 = F0.n(bArr, n24, p6);
                        if (i7 != p6.f7061a) {
                            return n24;
                        }
                        n24 = F0.n(bArr, n25, p6);
                        j12.b(AbstractC1244o.b(p6.f7061a));
                    }
                    return n24;
                }
                return i5;
            case Build.API_LEVELS.API_34 /* 34 */:
            case 48:
                if (i9 == 2) {
                    C1225e0 c1225e05 = (C1225e0) u5;
                    int n26 = F0.n(bArr, i5, p6);
                    int i33 = p6.f7061a + n26;
                    while (n26 < i33) {
                        n26 = F0.p(bArr, n26, p6);
                        c1225e05.b(AbstractC1244o.c(p6.f7062b));
                    }
                    if (n26 == i33) {
                        return n26;
                    }
                    throw X.g();
                }
                if (i9 == 0) {
                    C1225e0 c1225e06 = (C1225e0) u5;
                    int p9 = F0.p(bArr, i5, p6);
                    c1225e06.b(AbstractC1244o.c(p6.f7062b));
                    while (p9 < i6) {
                        int n27 = F0.n(bArr, p9, p6);
                        if (i7 != p6.f7061a) {
                            return p9;
                        }
                        p9 = F0.p(bArr, n27, p6);
                        c1225e06.b(AbstractC1244o.c(p6.f7062b));
                    }
                    return p9;
                }
                return i5;
            case 49:
                if (i9 == 3) {
                    A0 q2 = q(i10);
                    int i34 = (i7 & (-8)) | 4;
                    int g2 = F0.g(q2, bArr, i5, i6, i34, p6);
                    A0 a02 = q2;
                    u5.add(p6.f7063c);
                    while (g2 < i6) {
                        int n28 = F0.n(bArr, g2, p6);
                        if (i7 != p6.f7061a) {
                            return g2;
                        }
                        A0 a03 = a02;
                        g2 = F0.g(a03, bArr, n28, i6, i34, p6);
                        u5.add(p6.f7063c);
                        a02 = a03;
                    }
                    return g2;
                }
                return i5;
            default:
                return i5;
        }
    }

    public final void L(Object obj, long j, C0630m c0630m, A0 a02, C1259w c1259w) {
        int z2;
        List c6 = this.f8406k.c(j, obj);
        int i5 = c0630m.f5766b;
        if ((i5 & 7) != 3) {
            throw X.c();
        }
        do {
            Object d4 = a02.d();
            c0630m.e(d4, a02, c1259w);
            a02.b(d4);
            c6.add(d4);
            AbstractC1244o abstractC1244o = (AbstractC1244o) c0630m.f5769e;
            if (abstractC1244o.e() || c0630m.f5768d != 0) {
                return;
            } else {
                z2 = abstractC1244o.z();
            }
        } while (z2 == i5);
        c0630m.f5768d = z2;
    }

    public final void M(Object obj, int i5, C0630m c0630m, A0 a02, C1259w c1259w) {
        int z2;
        List c6 = this.f8406k.c(i5 & 1048575, obj);
        int i6 = c0630m.f5766b;
        if ((i6 & 7) != 2) {
            throw X.c();
        }
        do {
            Object d4 = a02.d();
            c0630m.g(d4, a02, c1259w);
            a02.b(d4);
            c6.add(d4);
            AbstractC1244o abstractC1244o = (AbstractC1244o) c0630m.f5769e;
            if (abstractC1244o.e() || c0630m.f5768d != 0) {
                return;
            } else {
                z2 = abstractC1244o.z();
            }
        } while (z2 == i6);
        c0630m.f5768d = z2;
    }

    public final void N(int i5, C0630m c0630m, Object obj) {
        if ((536870912 & i5) != 0) {
            c0630m.S(2);
            R0.p(i5 & 1048575, obj, ((AbstractC1244o) c0630m.f5769e).y());
        } else if (!this.f8402f) {
            R0.p(i5 & 1048575, obj, c0630m.k());
        } else {
            c0630m.S(2);
            R0.p(i5 & 1048575, obj, ((AbstractC1244o) c0630m.f5769e).x());
        }
    }

    public final void O(int i5, C0630m c0630m, Object obj) {
        boolean z2 = (536870912 & i5) != 0;
        AbstractC1223d0 abstractC1223d0 = this.f8406k;
        if (z2) {
            c0630m.M(abstractC1223d0.c(i5 & 1048575, obj), true);
        } else {
            c0630m.M(abstractC1223d0.c(i5 & 1048575, obj), false);
        }
    }

    public final void Q(int i5, Object obj) {
        int i6 = this.f8397a[i5 + 2];
        long j = 1048575 & i6;
        if (j == 1048575) {
            return;
        }
        R0.n(obj, j, (1 << (i6 >>> 20)) | R0.f8292c.i(j, obj));
    }

    public final void R(Object obj, int i5, int i6) {
        R0.n(obj, this.f8397a[i6 + 2] & 1048575, i5);
    }

    public final int S(int i5, int i6) {
        int[] iArr = this.f8397a;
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

    public final void T(int i5, Object obj, Object obj2) {
        f8396o.putObject(obj, W(i5) & 1048575, obj2);
        Q(i5, obj);
    }

    public final void U(Object obj, int i5, Object obj2, int i6) {
        f8396o.putObject(obj, W(i6) & 1048575, obj2);
        R(obj, i5, i6);
    }

    public final int W(int i5) {
        return this.f8397a[i5 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void X(Object obj, C1229g0 c1229g0) {
        int i5;
        int i6;
        int i7;
        char c6;
        int i8;
        int i9;
        int i10;
        boolean z2;
        C1250r0 c1250r0 = this;
        int[] iArr = c1250r0.f8397a;
        int length = iArr.length;
        Unsafe unsafe = f8396o;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int W5 = c1250r0.W(i13);
            int i15 = iArr[i13];
            int V5 = V(W5);
            if (V5 <= 17) {
                int i16 = iArr[i13 + 2];
                i5 = 1;
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i6 = W5;
                i7 = 1 << (i16 >>> 20);
            } else {
                i5 = 1;
                i6 = W5;
                i7 = 0;
            }
            long j = i6 & i11;
            switch (V5) {
                case 0:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        double g2 = R0.f8292c.g(j, obj);
                        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
                        abstractC1251s.getClass();
                        abstractC1251s.O(i15, Double.doubleToRawLongBits(g2));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        float h6 = R0.f8292c.h(j, obj);
                        AbstractC1251s abstractC1251s2 = (AbstractC1251s) c1229g0.f8348a;
                        abstractC1251s2.getClass();
                        abstractC1251s2.M(i15, Float.floatToRawIntBits(h6));
                    }
                    c1250r0 = this;
                    break;
                case 2:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, unsafe.getLong(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 3:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, unsafe.getLong(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 4:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).Q(i15, unsafe.getInt(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 5:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).O(i15, unsafe.getLong(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 6:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).M(i15, unsafe.getInt(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 7:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).I(i15, R0.f8292c.d(j, obj));
                    }
                    c1250r0 = this;
                    break;
                case 8:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((AbstractC1251s) c1229g0.f8348a).U(i15, (String) object);
                        } else {
                            ((AbstractC1251s) c1229g0.f8348a).K(i15, (AbstractC1236k) object);
                        }
                    }
                    c1250r0 = this;
                    break;
                case 9:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).S(i15, (InterfaceC1245o0) unsafe.getObject(obj, j), c1250r0.q(i13));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).K(i15, (AbstractC1236k) unsafe.getObject(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 11:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).X(i15, unsafe.getInt(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 12:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).Q(i15, unsafe.getInt(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 13:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).M(i15, unsafe.getInt(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 14:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        ((AbstractC1251s) c1229g0.f8348a).O(i15, unsafe.getLong(obj, j));
                    }
                    c1250r0 = this;
                    break;
                case 15:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        int i18 = unsafe.getInt(obj, j);
                        ((AbstractC1251s) c1229g0.f8348a).X(i15, (i18 >> 31) ^ (i18 << 1));
                        c1250r0 = this;
                        break;
                    }
                    c1250r0 = this;
                case 16:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        long j6 = unsafe.getLong(obj, j);
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, (j6 >> 63) ^ (j6 << 1));
                    }
                    c1250r0 = this;
                    break;
                case 17:
                    c6 = 2;
                    if (c1250r0.t(obj, i13, i12, i14, i7)) {
                        c1229g0.a(i15, unsafe.getObject(obj, j), c1250r0.q(i13));
                    }
                    break;
                case IWLAN_VALUE:
                    i8 = i12;
                    c6 = 2;
                    B0.o(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case LTE_CA_VALUE:
                    i8 = i12;
                    c6 = 2;
                    B0.s(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case 20:
                    i8 = i12;
                    c6 = 2;
                    B0.u(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_21 /* 21 */:
                    i8 = i12;
                    c6 = 2;
                    B0.A(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    i8 = i12;
                    c6 = 2;
                    B0.t(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i8 = i12;
                    c6 = 2;
                    B0.r(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case 24:
                    i8 = i12;
                    c6 = 2;
                    B0.q(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case 25:
                    i8 = i12;
                    c6 = 2;
                    B0.n(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    i9 = i12;
                    c6 = 2;
                    int i19 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = B0.f8247a;
                    if (list != null && !list.isEmpty()) {
                        c1229g0.getClass();
                        boolean z6 = list instanceof InterfaceC1217a0;
                        AbstractC1251s abstractC1251s3 = (AbstractC1251s) c1229g0.f8348a;
                        if (z6) {
                            InterfaceC1217a0 interfaceC1217a0 = (InterfaceC1217a0) list;
                            for (int i20 = 0; i20 < list.size(); i20++) {
                                Object m6 = interfaceC1217a0.m(i20);
                                if (m6 instanceof String) {
                                    abstractC1251s3.U(i19, (String) m6);
                                } else {
                                    abstractC1251s3.K(i19, (AbstractC1236k) m6);
                                }
                            }
                        } else {
                            for (int i21 = 0; i21 < list.size(); i21++) {
                                abstractC1251s3.U(i19, (String) list.get(i21));
                            }
                        }
                    }
                    i12 = i9;
                    break;
                case Build.API_LEVELS.API_27 /* 27 */:
                    i9 = i12;
                    c6 = 2;
                    int i22 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j);
                    A0 q2 = c1250r0.q(i13);
                    Class cls2 = B0.f8247a;
                    if (list2 != null && !list2.isEmpty()) {
                        c1229g0.getClass();
                        for (int i23 = 0; i23 < list2.size(); i23++) {
                            ((AbstractC1251s) c1229g0.f8348a).S(i22, (InterfaceC1245o0) list2.get(i23), q2);
                        }
                    }
                    i12 = i9;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    i9 = i12;
                    c6 = 2;
                    int i24 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = B0.f8247a;
                    if (list3 != null && !list3.isEmpty()) {
                        c1229g0.getClass();
                        for (int i25 = 0; i25 < list3.size(); i25++) {
                            ((AbstractC1251s) c1229g0.f8348a).K(i24, (AbstractC1236k) list3.get(i25));
                        }
                    }
                    i12 = i9;
                    break;
                case Build.API_LEVELS.API_29 /* 29 */:
                    i8 = i12;
                    c6 = 2;
                    B0.z(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_30 /* 30 */:
                    i8 = i12;
                    c6 = 2;
                    B0.p(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i8 = i12;
                    c6 = 2;
                    B0.v(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case 32:
                    i8 = i12;
                    c6 = 2;
                    B0.w(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    i8 = i12;
                    c6 = 2;
                    B0.x(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    i8 = i12;
                    c6 = 2;
                    B0.y(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, false);
                    i12 = i8;
                    break;
                case Build.API_LEVELS.API_35 /* 35 */:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.o(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.s(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 37:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.u(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 38:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.A(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 39:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.t(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 40:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.r(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 41:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.q(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 42:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.n(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 43:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.z(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 44:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.p(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 45:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.v(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 46:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.w(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 47:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.x(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 48:
                    i10 = i12;
                    z2 = i5 == true ? 1 : 0;
                    c6 = 2;
                    B0.y(iArr[i13], (List) unsafe.getObject(obj, j), c1229g0, z2);
                    i12 = i10;
                    break;
                case 49:
                    i10 = i12;
                    c6 = 2;
                    int i26 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j);
                    A0 q6 = c1250r0.q(i13);
                    Class cls4 = B0.f8247a;
                    if (list4 != null && !list4.isEmpty()) {
                        c1229g0.getClass();
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            c1229g0.a(i26, list4.get(i27), q6);
                        }
                    }
                    z2 = true;
                    i12 = i10;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object p6 = c1250r0.p(i13);
                        c1250r0.f8408m.getClass();
                        C1231h0 c1231h0 = ((C1233i0) p6).f8354a;
                        AbstractC1251s abstractC1251s4 = (AbstractC1251s) c1229g0.f8348a;
                        abstractC1251s4.getClass();
                        for (Map.Entry entry : ((C1235j0) object2).entrySet()) {
                            abstractC1251s4.W(i15, 2);
                            abstractC1251s4.Y(C1233i0.a(c1231h0, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C1265z.e(abstractC1251s4, c1231h0.f8351a, i5, key);
                            C1265z.e(abstractC1251s4, c1231h0.f8352b, 2, value);
                            i12 = i12;
                            i5 = 1;
                        }
                    }
                    i9 = i12;
                    c6 = 2;
                    i12 = i9;
                    break;
                case 51:
                    if (c1250r0.v(obj, i15, i13)) {
                        double doubleValue = ((Double) R0.f8292c.k(j, obj)).doubleValue();
                        AbstractC1251s abstractC1251s5 = (AbstractC1251s) c1229g0.f8348a;
                        abstractC1251s5.getClass();
                        abstractC1251s5.O(i15, Double.doubleToRawLongBits(doubleValue));
                    }
                    c6 = 2;
                    break;
                case 52:
                    if (c1250r0.v(obj, i15, i13)) {
                        float floatValue = ((Float) R0.f8292c.k(j, obj)).floatValue();
                        AbstractC1251s abstractC1251s6 = (AbstractC1251s) c1229g0.f8348a;
                        abstractC1251s6.getClass();
                        abstractC1251s6.M(i15, Float.floatToRawIntBits(floatValue));
                    }
                    c6 = 2;
                    break;
                case 53:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, G(j, obj));
                    }
                    c6 = 2;
                    break;
                case 54:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, G(j, obj));
                    }
                    c6 = 2;
                    break;
                case 55:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).Q(i15, F(j, obj));
                    }
                    c6 = 2;
                    break;
                case 56:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).O(i15, G(j, obj));
                    }
                    c6 = 2;
                    break;
                case 57:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).M(i15, F(j, obj));
                    }
                    c6 = 2;
                    break;
                case 58:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).I(i15, ((Boolean) R0.f8292c.k(j, obj)).booleanValue());
                    }
                    c6 = 2;
                    break;
                case 59:
                    if (c1250r0.v(obj, i15, i13)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((AbstractC1251s) c1229g0.f8348a).U(i15, (String) object3);
                        } else {
                            ((AbstractC1251s) c1229g0.f8348a).K(i15, (AbstractC1236k) object3);
                        }
                    }
                    c6 = 2;
                    break;
                case 60:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).S(i15, (InterfaceC1245o0) unsafe.getObject(obj, j), c1250r0.q(i13));
                    }
                    c6 = 2;
                    break;
                case 61:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).K(i15, (AbstractC1236k) unsafe.getObject(obj, j));
                    }
                    c6 = 2;
                    break;
                case 62:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).X(i15, F(j, obj));
                    }
                    c6 = 2;
                    break;
                case 63:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).Q(i15, F(j, obj));
                    }
                    c6 = 2;
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).M(i15, F(j, obj));
                    }
                    c6 = 2;
                    break;
                case 65:
                    if (c1250r0.v(obj, i15, i13)) {
                        ((AbstractC1251s) c1229g0.f8348a).O(i15, G(j, obj));
                    }
                    c6 = 2;
                    break;
                case 66:
                    if (c1250r0.v(obj, i15, i13)) {
                        int F5 = F(j, obj);
                        ((AbstractC1251s) c1229g0.f8348a).X(i15, (F5 >> 31) ^ (F5 << 1));
                    }
                    c6 = 2;
                    break;
                case 67:
                    if (c1250r0.v(obj, i15, i13)) {
                        long G5 = G(j, obj);
                        ((AbstractC1251s) c1229g0.f8348a).Z(i15, (G5 << (i5 == true ? 1L : 0L)) ^ (G5 >> 63));
                    }
                    c6 = 2;
                    break;
                case 68:
                    if (c1250r0.v(obj, i15, i13)) {
                        c1229g0.a(i15, unsafe.getObject(obj, j), c1250r0.q(i13));
                    }
                    c6 = 2;
                    break;
                default:
                    c6 = 2;
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        c1250r0.f8407l.getClass();
        ((I) obj).unknownFields.g(c1229g0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.A0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f8397a;
            if (i5 >= iArr.length) {
                B0.k(this.f8407l, obj, obj2);
                return;
            }
            int W5 = W(i5);
            long j = 1048575 & W5;
            int i6 = iArr[i5];
            switch (V(W5)) {
                case 0:
                    if (s(i5, obj2)) {
                        Q0 q0 = R0.f8292c;
                        obj3 = obj;
                        q0.o(obj3, j, q0.g(j, obj2));
                        Q(i5, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (s(i5, obj2)) {
                        Q0 q02 = R0.f8292c;
                        q02.p(obj, j, q02.h(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i5, obj2)) {
                        R0.o(obj, j, R0.f8292c.j(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i5, obj2)) {
                        R0.o(obj, j, R0.f8292c.j(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i5, obj2)) {
                        R0.o(obj, j, R0.f8292c.j(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i5, obj2)) {
                        Q0 q03 = R0.f8292c;
                        q03.m(obj, j, q03.d(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i5, obj2)) {
                        R0.p(j, obj, R0.f8292c.k(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    y(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i5, obj2)) {
                        R0.p(j, obj, R0.f8292c.k(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i5, obj2)) {
                        R0.o(obj, j, R0.f8292c.j(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i5, obj2)) {
                        R0.n(obj, j, R0.f8292c.i(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i5, obj2)) {
                        R0.o(obj, j, R0.f8292c.j(j, obj2));
                        Q(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    y(i5, obj, obj2);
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
                    this.f8406k.b(j, obj, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = B0.f8247a;
                    Q0 q04 = R0.f8292c;
                    Object k6 = q04.k(j, obj);
                    Object k7 = q04.k(j, obj2);
                    this.f8408m.getClass();
                    R0.p(j, obj, C1237k0.a(k6, k7));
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
                    if (v(obj2, i6, i5)) {
                        R0.p(j, obj, R0.f8292c.k(j, obj2));
                        R(obj, i6, i5);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    z(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (v(obj2, i6, i5)) {
                        R0.p(j, obj, R0.f8292c.k(j, obj2));
                        R(obj, i6, i5);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    z(i5, obj, obj2);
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

    @Override // com.google.protobuf.A0
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof I) {
                I i5 = (I) obj;
                i5.clearMemoizedSerializedSize();
                i5.clearMemoizedHashCode();
                i5.markImmutable();
            }
            int[] iArr = this.f8397a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int W5 = W(i6);
                long j = 1048575 & W5;
                int V5 = V(W5);
                if (V5 != 9) {
                    if (V5 != 60 && V5 != 68) {
                        switch (V5) {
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
                                this.f8406k.a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f8396o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f8408m.getClass();
                                    ((C1235j0) object).f8358S = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (v(obj, iArr[i6], i6)) {
                        q(i6).b(f8396o.getObject(obj, j));
                    }
                }
                if (s(i6, obj)) {
                    q(i6).b(f8396o.getObject(obj, j));
                }
            }
            this.f8407l.getClass();
            I0 i02 = ((I) obj).unknownFields;
            if (i02.f8281e) {
                i02.f8281e = false;
            }
        }
    }

    @Override // com.google.protobuf.A0
    public final boolean c(Object obj) {
        int i5;
        int i6;
        int i7;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < this.f8404h) {
            int i11 = this.f8403g[i10];
            int[] iArr = this.f8397a;
            int i12 = iArr[i11];
            int W5 = W(i11);
            int i13 = iArr[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i8) {
                if (i14 != 1048575) {
                    i9 = f8396o.getInt(obj, i14);
                }
                i6 = i11;
                i7 = i9;
                i5 = i14;
            } else {
                int i16 = i9;
                i5 = i8;
                i6 = i11;
                i7 = i16;
            }
            if ((268435456 & W5) == 0 || t(obj, i6, i5, i7, i15)) {
                int V5 = V(W5);
                if (V5 == 9 || V5 == 17) {
                    if (t(obj, i6, i5, i7, i15)) {
                        if (!q(i6).c(R0.f8292c.k(W5 & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i10++;
                    i8 = i5;
                    i9 = i7;
                } else {
                    if (V5 != 27) {
                        if (V5 == 60 || V5 == 68) {
                            if (v(obj, i12, i6)) {
                                if (!q(i6).c(R0.f8292c.k(W5 & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i10++;
                            i8 = i5;
                            i9 = i7;
                        } else if (V5 != 49) {
                            if (V5 != 50) {
                                continue;
                            } else {
                                Object k6 = R0.f8292c.k(W5 & 1048575, obj);
                                this.f8408m.getClass();
                                C1235j0 c1235j0 = (C1235j0) k6;
                                if (!c1235j0.isEmpty() && ((C1233i0) p(i6)).f8354a.f8352b.f8320S == a1.MESSAGE) {
                                    A0 a02 = null;
                                    for (Object obj2 : c1235j0.values()) {
                                        if (a02 == null) {
                                            a02 = C1262x0.f8423c.a(obj2.getClass());
                                        }
                                        if (!a02.c(obj2)) {
                                        }
                                    }
                                }
                            }
                            i10++;
                            i8 = i5;
                            i9 = i7;
                        }
                    }
                    List list = (List) R0.f8292c.k(W5 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        A0 q2 = q(i6);
                        for (int i17 = 0; i17 < list.size(); i17++) {
                            if (q2.c(list.get(i17))) {
                            }
                        }
                    }
                    i10++;
                    i8 = i5;
                    i9 = i7;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.A0
    public final Object d() {
        this.j.getClass();
        return ((I) this.f8401e).newMutableInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.A0
    public final int e(I i5) {
        int i6;
        int i7;
        int D5;
        int D6;
        int D7;
        int F5;
        int D8;
        int B6;
        int D9;
        int D10;
        int z2;
        int D11;
        int size;
        int i8;
        int D12;
        int D13;
        int size2;
        int D14;
        int E5;
        int i9;
        int D15;
        int D16;
        int D17;
        int F6;
        int D18;
        int B7;
        int D19;
        int E6;
        C1250r0 c1250r0 = this;
        I i10 = i5;
        int i11 = 1;
        Unsafe unsafe = f8396o;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = c1250r0.f8397a;
            if (i12 >= iArr.length) {
                c1250r0.f8407l.getClass();
                return i10.unknownFields.c() + i14;
            }
            int W5 = c1250r0.W(i12);
            int V5 = V(W5);
            int i16 = iArr[i12];
            int i17 = iArr[i12 + 2];
            int i18 = i17 & 1048575;
            if (V5 <= 17) {
                if (i18 != i15) {
                    i13 = i18 == 1048575 ? 0 : unsafe.getInt(i10, i18);
                    i15 = i18;
                }
                i6 = i11 << (i17 >>> 20);
            } else {
                i6 = 0;
            }
            long j = W5 & 1048575;
            if (V5 >= A.f8239T.f8243S) {
                int i19 = A.f8240U.f8243S;
            }
            switch (V5) {
                case 0:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D5 = AbstractC1251s.D(i16) + 8;
                        i14 += D5;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D6 = AbstractC1251s.D(i16);
                        D10 = D6 + 4;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 2:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        long j6 = unsafe.getLong(i10, j);
                        D7 = AbstractC1251s.D(i16);
                        F5 = AbstractC1251s.F(j6);
                        i14 += F5 + D7;
                    }
                    c1250r0 = this;
                    break;
                case 3:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        long j7 = unsafe.getLong(i10, j);
                        D7 = AbstractC1251s.D(i16);
                        F5 = AbstractC1251s.F(j7);
                        i14 += F5 + D7;
                    }
                    c1250r0 = this;
                    break;
                case 4:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        int i20 = unsafe.getInt(i10, j);
                        D8 = AbstractC1251s.D(i16);
                        B6 = AbstractC1251s.B(i20);
                        z2 = B6 + D8;
                        i14 += z2;
                    }
                    c1250r0 = this;
                    break;
                case 5:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D9 = AbstractC1251s.D(i16);
                        D10 = D9 + 8;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 6:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D6 = AbstractC1251s.D(i16);
                        D10 = D6 + 4;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 7:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D10 = AbstractC1251s.D(i16) + 1;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 8:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        Object object = unsafe.getObject(i10, j);
                        i14 = (object instanceof AbstractC1236k ? AbstractC1251s.z(i16, (AbstractC1236k) object) : AbstractC1251s.C((String) object) + AbstractC1251s.D(i16)) + i14;
                    }
                    c1250r0 = this;
                    break;
                case 9:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        Object object2 = unsafe.getObject(i10, j);
                        A0 q2 = c1250r0.q(i12);
                        Class cls = B0.f8247a;
                        int D20 = AbstractC1251s.D(i16);
                        int serializedSize = ((AbstractC1220c) ((InterfaceC1245o0) object2)).getSerializedSize(q2);
                        i14 += AbstractC1251s.E(serializedSize) + serializedSize + D20;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        z2 = AbstractC1251s.z(i16, (AbstractC1236k) unsafe.getObject(i10, j));
                        i14 += z2;
                    }
                    c1250r0 = this;
                    break;
                case 11:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        int i21 = unsafe.getInt(i10, j);
                        D8 = AbstractC1251s.D(i16);
                        B6 = AbstractC1251s.E(i21);
                        z2 = B6 + D8;
                        i14 += z2;
                    }
                    c1250r0 = this;
                    break;
                case 12:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        int i22 = unsafe.getInt(i10, j);
                        D8 = AbstractC1251s.D(i16);
                        B6 = AbstractC1251s.B(i22);
                        z2 = B6 + D8;
                        i14 += z2;
                    }
                    c1250r0 = this;
                    break;
                case 13:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D6 = AbstractC1251s.D(i16);
                        D10 = D6 + 4;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 14:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D9 = AbstractC1251s.D(i16);
                        D10 = D9 + 8;
                        i14 += D10;
                    }
                    c1250r0 = this;
                    i10 = i5;
                    break;
                case 15:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        int i23 = unsafe.getInt(i10, j);
                        D8 = AbstractC1251s.D(i16);
                        B6 = AbstractC1251s.E((i23 >> 31) ^ (i23 << 1));
                        z2 = B6 + D8;
                        i14 += z2;
                    }
                    c1250r0 = this;
                    break;
                case 16:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        long j8 = unsafe.getLong(i10, j);
                        D7 = AbstractC1251s.D(i16);
                        F5 = AbstractC1251s.F((j8 >> 63) ^ (j8 << i7));
                        i14 += F5 + D7;
                    }
                    c1250r0 = this;
                    break;
                case 17:
                    i7 = i11;
                    if (c1250r0.t(i10, i12, i15, i13, i6)) {
                        D5 = ((AbstractC1220c) ((InterfaceC1245o0) unsafe.getObject(i10, j))).getSerializedSize(c1250r0.q(i12)) + (AbstractC1251s.D(i16) * 2);
                        i14 += D5;
                        break;
                    } else {
                        break;
                    }
                case IWLAN_VALUE:
                    i7 = i11;
                    D5 = B0.c((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case LTE_CA_VALUE:
                    i7 = i11;
                    D5 = B0.b((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case 20:
                    i7 = i11;
                    List list = (List) unsafe.getObject(i10, j);
                    Class cls2 = B0.f8247a;
                    if (list.size() != 0) {
                        D11 = (AbstractC1251s.D(i16) * list.size()) + B0.e(list);
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_21 /* 21 */:
                    i7 = i11;
                    List list2 = (List) unsafe.getObject(i10, j);
                    Class cls3 = B0.f8247a;
                    size = list2.size();
                    if (size != 0) {
                        i8 = B0.i(list2);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_22 /* 22 */:
                    i7 = i11;
                    List list3 = (List) unsafe.getObject(i10, j);
                    Class cls4 = B0.f8247a;
                    size = list3.size();
                    if (size != 0) {
                        i8 = B0.d(list3);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i7 = i11;
                    D5 = B0.c((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case 24:
                    i7 = i11;
                    D5 = B0.b((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case 25:
                    i7 = i11;
                    List list4 = (List) unsafe.getObject(i10, j);
                    Class cls5 = B0.f8247a;
                    int size3 = list4.size();
                    i14 += size3 == 0 ? 0 : (AbstractC1251s.D(i16) + 1) * size3;
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    i7 = i11;
                    List list5 = (List) unsafe.getObject(i10, j);
                    Class cls6 = B0.f8247a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        D11 = AbstractC1251s.D(i16) * size4;
                        if (list5 instanceof InterfaceC1217a0) {
                            InterfaceC1217a0 interfaceC1217a0 = (InterfaceC1217a0) list5;
                            for (int i24 = 0; i24 < size4; i24++) {
                                Object m6 = interfaceC1217a0.m(i24);
                                D11 = (m6 instanceof AbstractC1236k ? AbstractC1251s.A((AbstractC1236k) m6) : AbstractC1251s.C((String) m6)) + D11;
                            }
                        } else {
                            for (int i25 = 0; i25 < size4; i25++) {
                                Object obj = list5.get(i25);
                                D11 = (obj instanceof AbstractC1236k ? AbstractC1251s.A((AbstractC1236k) obj) : AbstractC1251s.C((String) obj)) + D11;
                            }
                        }
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_27 /* 27 */:
                    i7 = i11;
                    List list6 = (List) unsafe.getObject(i10, j);
                    A0 q6 = c1250r0.q(i12);
                    Class cls7 = B0.f8247a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        D13 = 0;
                    } else {
                        D13 = AbstractC1251s.D(i16) * size5;
                        for (int i26 = 0; i26 < size5; i26++) {
                            int serializedSize2 = ((AbstractC1220c) ((InterfaceC1245o0) list6.get(i26))).getSerializedSize(q6);
                            D13 += AbstractC1251s.E(serializedSize2) + serializedSize2;
                        }
                    }
                    i14 += D13;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    i7 = i11;
                    List list7 = (List) unsafe.getObject(i10, j);
                    Class cls8 = B0.f8247a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        D11 = AbstractC1251s.D(i16) * size6;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            D11 += AbstractC1251s.A((AbstractC1236k) list7.get(i27));
                        }
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_29 /* 29 */:
                    i7 = i11;
                    List list8 = (List) unsafe.getObject(i10, j);
                    Class cls9 = B0.f8247a;
                    size = list8.size();
                    if (size != 0) {
                        i8 = B0.h(list8);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_30 /* 30 */:
                    i7 = i11;
                    List list9 = (List) unsafe.getObject(i10, j);
                    Class cls10 = B0.f8247a;
                    size = list9.size();
                    if (size != 0) {
                        i8 = B0.a(list9);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i7 = i11;
                    D5 = B0.b((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case 32:
                    i7 = i11;
                    D5 = B0.c((List) unsafe.getObject(i10, j), i16);
                    i14 += D5;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    i7 = i11;
                    List list10 = (List) unsafe.getObject(i10, j);
                    Class cls11 = B0.f8247a;
                    size = list10.size();
                    if (size != 0) {
                        i8 = B0.f(list10);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_34 /* 34 */:
                    i7 = i11;
                    List list11 = (List) unsafe.getObject(i10, j);
                    Class cls12 = B0.f8247a;
                    size = list11.size();
                    if (size != 0) {
                        i8 = B0.g(list11);
                        D12 = AbstractC1251s.D(i16);
                        D11 = (D12 * size) + i8;
                        i14 += D11;
                        break;
                    }
                    D11 = 0;
                    i14 += D11;
                case Build.API_LEVELS.API_35 /* 35 */:
                    i7 = i11;
                    List list12 = (List) unsafe.getObject(i10, j);
                    Class cls13 = B0.f8247a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case Build.API_LEVELS.API_36 /* 36 */:
                    i7 = i11;
                    List list13 = (List) unsafe.getObject(i10, j);
                    Class cls14 = B0.f8247a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i7 = i11;
                    size2 = B0.e((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i7 = i11;
                    size2 = B0.i((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i7 = i11;
                    size2 = B0.d((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i7 = i11;
                    List list14 = (List) unsafe.getObject(i10, j);
                    Class cls15 = B0.f8247a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i7 = i11;
                    List list15 = (List) unsafe.getObject(i10, j);
                    Class cls16 = B0.f8247a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i7 = i11;
                    List list16 = (List) unsafe.getObject(i10, j);
                    Class cls17 = B0.f8247a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i7 = i11;
                    size2 = B0.h((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i7 = i11;
                    size2 = B0.a((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i7 = i11;
                    List list17 = (List) unsafe.getObject(i10, j);
                    Class cls18 = B0.f8247a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i7 = i11;
                    List list18 = (List) unsafe.getObject(i10, j);
                    Class cls19 = B0.f8247a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i7 = i11;
                    size2 = B0.f((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i7 = i11;
                    size2 = B0.g((List) unsafe.getObject(i10, j));
                    if (size2 > 0) {
                        D14 = AbstractC1251s.D(i16);
                        E5 = AbstractC1251s.E(size2);
                        i14 += E5 + D14 + size2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    i7 = i11;
                    List list19 = (List) unsafe.getObject(i10, j);
                    A0 q7 = c1250r0.q(i12);
                    Class cls20 = B0.f8247a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i9 = 0;
                    } else {
                        i9 = 0;
                        for (int i28 = 0; i28 < size7; i28++) {
                            i9 += ((AbstractC1220c) ((InterfaceC1245o0) list19.get(i28))).getSerializedSize(q7) + (AbstractC1251s.D(i16) * 2);
                        }
                    }
                    i14 += i9;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(i10, j);
                    Object p6 = c1250r0.p(i12);
                    c1250r0.f8408m.getClass();
                    C1235j0 c1235j0 = (C1235j0) object3;
                    C1233i0 c1233i0 = (C1233i0) p6;
                    if (c1235j0.isEmpty()) {
                        D13 = 0;
                    } else {
                        D13 = 0;
                        for (Map.Entry entry : c1235j0.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c1233i0.getClass();
                            int D21 = AbstractC1251s.D(i16);
                            int i29 = i11;
                            int a3 = C1233i0.a(c1233i0.f8354a, key, value);
                            D13 += AbstractC1251s.E(a3) + a3 + D21;
                            i11 = i29;
                        }
                    }
                    i7 = i11;
                    i14 += D13;
                    break;
                case 51:
                    if (c1250r0.v(i10, i16, i12)) {
                        D15 = AbstractC1251s.D(i16);
                        D19 = D15 + 8;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 52:
                    if (c1250r0.v(i10, i16, i12)) {
                        D16 = AbstractC1251s.D(i16);
                        D19 = D16 + 4;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 53:
                    if (c1250r0.v(i10, i16, i12)) {
                        long G5 = G(j, i10);
                        D17 = AbstractC1251s.D(i16);
                        F6 = AbstractC1251s.F(G5);
                        E6 = F6 + D17;
                        i14 += E6;
                    }
                    i7 = i11;
                    break;
                case 54:
                    if (c1250r0.v(i10, i16, i12)) {
                        long G6 = G(j, i10);
                        D17 = AbstractC1251s.D(i16);
                        F6 = AbstractC1251s.F(G6);
                        E6 = F6 + D17;
                        i14 += E6;
                    }
                    i7 = i11;
                    break;
                case 55:
                    if (c1250r0.v(i10, i16, i12)) {
                        int F7 = F(j, i10);
                        D18 = AbstractC1251s.D(i16);
                        B7 = AbstractC1251s.B(F7);
                        D19 = B7 + D18;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 56:
                    if (c1250r0.v(i10, i16, i12)) {
                        D15 = AbstractC1251s.D(i16);
                        D19 = D15 + 8;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 57:
                    if (c1250r0.v(i10, i16, i12)) {
                        D16 = AbstractC1251s.D(i16);
                        D19 = D16 + 4;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 58:
                    if (c1250r0.v(i10, i16, i12)) {
                        D19 = AbstractC1251s.D(i16) + i11;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 59:
                    if (c1250r0.v(i10, i16, i12)) {
                        Object object4 = unsafe.getObject(i10, j);
                        i14 = (object4 instanceof AbstractC1236k ? AbstractC1251s.z(i16, (AbstractC1236k) object4) : AbstractC1251s.C((String) object4) + AbstractC1251s.D(i16)) + i14;
                    }
                    i7 = i11;
                    break;
                case 60:
                    if (c1250r0.v(i10, i16, i12)) {
                        Object object5 = unsafe.getObject(i10, j);
                        A0 q8 = c1250r0.q(i12);
                        Class cls21 = B0.f8247a;
                        int D22 = AbstractC1251s.D(i16);
                        int serializedSize3 = ((AbstractC1220c) ((InterfaceC1245o0) object5)).getSerializedSize(q8);
                        E6 = AbstractC1251s.E(serializedSize3) + serializedSize3 + D22;
                        i14 += E6;
                    }
                    i7 = i11;
                    break;
                case 61:
                    if (c1250r0.v(i10, i16, i12)) {
                        D19 = AbstractC1251s.z(i16, (AbstractC1236k) unsafe.getObject(i10, j));
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 62:
                    if (c1250r0.v(i10, i16, i12)) {
                        int F8 = F(j, i10);
                        D18 = AbstractC1251s.D(i16);
                        B7 = AbstractC1251s.E(F8);
                        D19 = B7 + D18;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 63:
                    if (c1250r0.v(i10, i16, i12)) {
                        int F9 = F(j, i10);
                        D18 = AbstractC1251s.D(i16);
                        B7 = AbstractC1251s.B(F9);
                        D19 = B7 + D18;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (c1250r0.v(i10, i16, i12)) {
                        D16 = AbstractC1251s.D(i16);
                        D19 = D16 + 4;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 65:
                    if (c1250r0.v(i10, i16, i12)) {
                        D15 = AbstractC1251s.D(i16);
                        D19 = D15 + 8;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 66:
                    if (c1250r0.v(i10, i16, i12)) {
                        int F10 = F(j, i10);
                        D18 = AbstractC1251s.D(i16);
                        B7 = AbstractC1251s.E((F10 >> 31) ^ (F10 << 1));
                        D19 = B7 + D18;
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                case 67:
                    if (c1250r0.v(i10, i16, i12)) {
                        long G7 = G(j, i10);
                        D17 = AbstractC1251s.D(i16);
                        F6 = AbstractC1251s.F((G7 << i11) ^ (G7 >> 63));
                        E6 = F6 + D17;
                        i14 += E6;
                    }
                    i7 = i11;
                    break;
                case 68:
                    if (c1250r0.v(i10, i16, i12)) {
                        D19 = ((AbstractC1220c) ((InterfaceC1245o0) unsafe.getObject(i10, j))).getSerializedSize(c1250r0.q(i12)) + (AbstractC1251s.D(i16) * 2);
                        i14 += D19;
                    }
                    i7 = i11;
                    break;
                default:
                    i7 = i11;
                    break;
            }
            i12 += 3;
            i11 = i7;
        }
    }

    @Override // com.google.protobuf.A0
    public final void f(Object obj, C1229g0 c1229g0) {
        c1229g0.getClass();
        X(obj, c1229g0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.protobuf.B0.l(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.protobuf.B0.l(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.protobuf.B0.l(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.protobuf.B0.l(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.d(r7, r12) == r5.d(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.h(r7, r12)) == java.lang.Float.floatToIntBits(r5.h(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.g(r7, r12)) == java.lang.Double.doubleToLongBits(r5.g(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.protobuf.B0.l(r9.k(r7, r12), r9.k(r7, r13)) != false) goto L105;
     */
    @Override // com.google.protobuf.A0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(com.google.protobuf.I r12, com.google.protobuf.I r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1250r0.g(com.google.protobuf.I, com.google.protobuf.I):boolean");
    }

    @Override // com.google.protobuf.A0
    public final void h(Object obj, byte[] bArr, int i5, int i6, com.google.android.gms.internal.measurement.P p6) {
        I(obj, bArr, i5, i6, 0, p6);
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
    @Override // com.google.protobuf.A0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(com.google.protobuf.I r12) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1250r0.i(com.google.protobuf.I):int");
    }

    @Override // com.google.protobuf.A0
    public final void j(Object obj, C0630m c0630m, C1259w c1259w) {
        c1259w.getClass();
        l(obj);
        w(this.f8407l, obj, c0630m, c1259w);
    }

    public final boolean k(I i5, I i6, int i7) {
        return s(i7, i5) == s(i7, i6);
    }

    public final Object n(Object obj, int i5, Object obj2, J0 j02, Object obj3) {
        O o6;
        int i6 = this.f8397a[i5];
        Object k6 = R0.f8292c.k(W(i5) & 1048575, obj);
        if (k6 == null || (o6 = o(i5)) == null) {
            return obj2;
        }
        this.f8408m.getClass();
        C1231h0 c1231h0 = ((C1233i0) p(i5)).f8354a;
        Iterator it = ((C1235j0) k6).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!o6.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    j02.getClass();
                    obj2 = J0.a(obj3);
                }
                int a3 = C1233i0.a(c1231h0, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[a3];
                Logger logger = AbstractC1251s.f8409d;
                C1246p c1246p = new C1246p(bArr, a3);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    C1265z.e(c1246p, c1231h0.f8351a, 1, key);
                    C1265z.e(c1246p, c1231h0.f8352b, 2, value);
                    if (c1246p.b0() != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    C1234j c1234j = new C1234j(bArr);
                    j02.getClass();
                    ((I0) obj2).f((i6 << 3) | 2, c1234j);
                    it.remove();
                } catch (IOException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
        return obj2;
    }

    public final O o(int i5) {
        return (O) this.f8398b[((i5 / 3) * 2) + 1];
    }

    public final Object p(int i5) {
        return this.f8398b[(i5 / 3) * 2];
    }

    public final A0 q(int i5) {
        int i6 = (i5 / 3) * 2;
        Object[] objArr = this.f8398b;
        A0 a02 = (A0) objArr[i6];
        if (a02 != null) {
            return a02;
        }
        A0 a3 = C1262x0.f8423c.a((Class) objArr[i6 + 1]);
        objArr[i6] = a3;
        return a3;
    }

    public final boolean s(int i5, Object obj) {
        int i6 = this.f8397a[i5 + 2];
        long j = i6 & 1048575;
        if (j == 1048575) {
            int W5 = W(i5);
            long j6 = W5 & 1048575;
            switch (V(W5)) {
                case 0:
                    if (Double.doubleToRawLongBits(R0.f8292c.g(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(R0.f8292c.h(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (R0.f8292c.j(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (R0.f8292c.j(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (R0.f8292c.j(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return R0.f8292c.d(j6, obj);
                case 8:
                    Object k6 = R0.f8292c.k(j6, obj);
                    if (k6 instanceof String) {
                        return !((String) k6).isEmpty();
                    }
                    if (k6 instanceof AbstractC1236k) {
                        return !AbstractC1236k.f8359T.equals(k6);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (R0.f8292c.k(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC1236k.f8359T.equals(R0.f8292c.k(j6, obj));
                case 11:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (R0.f8292c.j(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (R0.f8292c.i(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (R0.f8292c.j(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (R0.f8292c.k(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i6 >>> 20)) & R0.f8292c.i(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean t(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? s(i5, obj) : (i7 & i8) != 0;
    }

    public final boolean v(Object obj, int i5, int i6) {
        return R0.f8292c.i((long) (this.f8397a[i6 + 2] & 1048575), obj) == i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0885 A[Catch: all -> 0x068e, TryCatch #23 {all -> 0x068e, blocks: (B:45:0x0880, B:47:0x0885, B:48:0x088a, B:226:0x0682, B:231:0x0691, B:232:0x06b3, B:234:0x06d0, B:237:0x06d7, B:238:0x06dd, B:239:0x06e9, B:240:0x070b, B:241:0x0727, B:242:0x0748, B:243:0x075c, B:244:0x0780, B:245:0x07a2, B:246:0x07c3, B:247:0x07e5, B:248:0x0807, B:249:0x0829, B:250:0x084d, B:255:0x086f), top: B:44:0x0880 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0891 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x08b9 A[LOOP:3: B:62:0x08b7->B:63:0x08b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x08cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(com.google.protobuf.J0 r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C0630m r22, com.google.protobuf.C1259w r23) {
        /*
            Method dump skipped, instructions count: 2406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1250r0.w(com.google.protobuf.J0, java.lang.Object, androidx.datastore.preferences.protobuf.m, com.google.protobuf.w):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        r0.h(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.C1259w r12, androidx.datastore.preferences.protobuf.C0630m r13) {
        /*
            r8 = this;
            int r10 = r8.W(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.Q0 r10 = com.google.protobuf.R0.f8292c
            java.lang.Object r10 = r10.k(r0, r9)
            com.google.protobuf.k0 r2 = r8.f8408m
            if (r10 != 0) goto L20
            r2.getClass()
            com.google.protobuf.j0 r10 = com.google.protobuf.C1235j0.f8357T
            com.google.protobuf.j0 r10 = r10.f()
            com.google.protobuf.R0.p(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            com.google.protobuf.j0 r3 = (com.google.protobuf.C1235j0) r3
            boolean r3 = r3.f8358S
            if (r3 != 0) goto L37
            com.google.protobuf.j0 r3 = com.google.protobuf.C1235j0.f8357T
            com.google.protobuf.j0 r3 = r3.f()
            com.google.protobuf.C1237k0.a(r3, r10)
            com.google.protobuf.R0.p(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            com.google.protobuf.j0 r10 = (com.google.protobuf.C1235j0) r10
            com.google.protobuf.i0 r11 = (com.google.protobuf.C1233i0) r11
            com.google.protobuf.h0 r9 = r11.f8354a
            r11 = 2
            r13.S(r11)
            java.lang.Object r0 = r13.f5769e
            com.google.protobuf.o r0 = (com.google.protobuf.AbstractC1244o) r0
            int r1 = r0.A()
            int r1 = r0.i(r1)
            java.lang.Object r2 = r9.f8353c
            java.lang.String r3 = ""
            r4 = r2
        L55:
            int r5 = r13.b()     // Catch: java.lang.Throwable -> L79
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9b
            boolean r6 = r0.e()     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L65
            goto L9b
        L65:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L7b
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            if (r5 == 0) goto L73
            goto L55
        L73:
            com.google.protobuf.X r5 = new com.google.protobuf.X     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            throw r5     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
        L79:
            r9 = move-exception
            goto La2
        L7b:
            com.google.protobuf.Z0 r5 = r9.f8352b     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            java.lang.Object r4 = r13.s(r5, r6, r12)     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            goto L55
        L86:
            com.google.protobuf.V0 r5 = r9.f8351a     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            r6 = 0
            java.lang.Object r3 = r13.s(r5, r6, r6)     // Catch: java.lang.Throwable -> L79 com.google.protobuf.W -> L8e
            goto L55
        L8e:
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L95
            goto L55
        L95:
            com.google.protobuf.X r9 = new com.google.protobuf.X     // Catch: java.lang.Throwable -> L79
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L79
            throw r9     // Catch: java.lang.Throwable -> L79
        L9b:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L79
            r0.h(r1)
            return
        La2:
            r0.h(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1250r0.x(java.lang.Object, int, java.lang.Object, com.google.protobuf.w, androidx.datastore.preferences.protobuf.m):void");
    }

    public final void y(int i5, Object obj, Object obj2) {
        if (s(i5, obj2)) {
            long W5 = W(i5) & 1048575;
            Unsafe unsafe = f8396o;
            Object object = unsafe.getObject(obj2, W5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f8397a[i5] + " is present but null: " + obj2);
            }
            A0 q2 = q(i5);
            if (!s(i5, obj)) {
                if (u(object)) {
                    Object d4 = q2.d();
                    q2.a(d4, object);
                    unsafe.putObject(obj, W5, d4);
                } else {
                    unsafe.putObject(obj, W5, object);
                }
                Q(i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, W5);
            if (!u(object2)) {
                Object d6 = q2.d();
                q2.a(d6, object2);
                unsafe.putObject(obj, W5, d6);
                object2 = d6;
            }
            q2.a(object2, object);
        }
    }

    public final void z(int i5, Object obj, Object obj2) {
        int[] iArr = this.f8397a;
        int i6 = iArr[i5];
        if (v(obj2, i6, i5)) {
            long W5 = W(i5) & 1048575;
            Unsafe unsafe = f8396o;
            Object object = unsafe.getObject(obj2, W5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2);
            }
            A0 q2 = q(i5);
            if (!v(obj, i6, i5)) {
                if (u(object)) {
                    Object d4 = q2.d();
                    q2.a(d4, object);
                    unsafe.putObject(obj, W5, d4);
                } else {
                    unsafe.putObject(obj, W5, object);
                }
                R(obj, i6, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, W5);
            if (!u(object2)) {
                Object d6 = q2.d();
                q2.a(d6, object2);
                unsafe.putObject(obj, W5, d6);
                object2 = d6;
            }
            q2.a(object2, object);
        }
    }
}
