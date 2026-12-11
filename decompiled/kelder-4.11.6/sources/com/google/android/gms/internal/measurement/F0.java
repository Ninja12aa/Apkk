package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import androidx.datastore.preferences.protobuf.C0630m;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import io.flutter.Build;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class F0 implements N0 {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6813k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f6814l = Y0.k();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f6815a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f6816b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6817c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6818d;

    /* renamed from: e, reason: collision with root package name */
    public final M f6819e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6820f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f6821g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6822h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6823i;
    public final C0833g0 j;

    public F0(int[] iArr, Object[] objArr, int i5, int i6, M m6, int[] iArr2, int i7, int i8, C0833g0 c0833g0, C0833g0 c0833g02) {
        this.f6815a = iArr;
        this.f6816b = objArr;
        this.f6817c = i5;
        this.f6818d = i6;
        this.f6820f = m6 instanceof AbstractC0863j0;
        this.f6821g = iArr2;
        this.f6822h = i7;
        this.f6823i = i8;
        this.j = c0833g0;
        this.f6819e = m6;
    }

    public static int k(int i5) {
        return (i5 >>> 20) & Constants.MAX_HOST_LENGTH;
    }

    public static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0863j0) {
            return ((AbstractC0863j0) obj).g();
        }
        return true;
    }

    public static void m(Object obj) {
        if (!l(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int n(long j, Object obj) {
        return ((Integer) Y0.h(j, obj)).intValue();
    }

    public static long o(long j, Object obj) {
        return ((Long) Y0.h(j, obj)).longValue();
    }

    public static final int w(byte[] bArr, int i5, int i6, EnumC0784b1 enumC0784b1, Class cls, P p6) {
        EnumC0784b1 enumC0784b12 = EnumC0784b1.f7250U;
        switch (enumC0784b1.ordinal()) {
            case 0:
                int i7 = i5 + 8;
                p6.f7063c = Double.valueOf(Double.longBitsToDouble(AbstractC0926p5.m(bArr, i5)));
                return i7;
            case 1:
                int i8 = i5 + 4;
                p6.f7063c = Float.valueOf(Float.intBitsToFloat(AbstractC0926p5.k(bArr, i5)));
                return i8;
            case 2:
            case 3:
                int i9 = AbstractC0926p5.i(bArr, i5, p6);
                p6.f7063c = Long.valueOf(p6.f7062b);
                return i9;
            case 4:
            case 12:
            case 13:
                int b2 = AbstractC0926p5.b(bArr, i5, p6);
                p6.f7063c = Integer.valueOf(p6.f7061a);
                return b2;
            case 5:
            case 15:
                int i10 = i5 + 8;
                p6.f7063c = Long.valueOf(AbstractC0926p5.m(bArr, i5));
                return i10;
            case 6:
            case 14:
                int i11 = i5 + 4;
                p6.f7063c = Integer.valueOf(AbstractC0926p5.k(bArr, i5));
                return i11;
            case 7:
                int i12 = AbstractC0926p5.i(bArr, i5, p6);
                p6.f7063c = Boolean.valueOf(p6.f7062b != 0);
                return i12;
            case 8:
                return AbstractC0926p5.o(bArr, i5, p6);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                N0 a3 = K0.f7001c.a(cls);
                AbstractC0863j0 zza = a3.zza();
                int q2 = AbstractC0926p5.q(zza, a3, bArr, i5, i6, p6);
                a3.g(zza);
                p6.f7063c = zza;
                return q2;
            case 11:
                return AbstractC0926p5.p(bArr, i5, p6);
            case 16:
                int b4 = AbstractC0926p5.b(bArr, i5, p6);
                p6.f7063c = Integer.valueOf(X.k(p6.f7061a));
                return b4;
            case 17:
                int i13 = AbstractC0926p5.i(bArr, i5, p6);
                p6.f7063c = Long.valueOf(X.l(p6.f7062b));
                return i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.measurement.F0 y(com.google.android.gms.internal.measurement.M0 r34, com.google.android.gms.internal.measurement.C0833g0 r35, com.google.android.gms.internal.measurement.C0833g0 r36) {
        /*
            Method dump skipped, instructions count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F0.y(com.google.android.gms.internal.measurement.M0, com.google.android.gms.internal.measurement.g0, com.google.android.gms.internal.measurement.g0):com.google.android.gms.internal.measurement.F0");
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e6) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(AbstractC0020i.m(sb, " not found. Known fields are ", arrays), e6);
        }
    }

    public final void A(int i5, Object obj, Object obj2) {
        if (r(i5, obj2)) {
            int j = j(i5) & 1048575;
            Unsafe unsafe = f6814l;
            long j6 = j;
            Object object = unsafe.getObject(obj2, j6);
            if (object == null) {
                int i6 = this.f6815a[i5];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 38 + obj3.length());
                sb.append("Source subfield ");
                sb.append(i6);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            N0 C4 = C(i5);
            if (!r(i5, obj)) {
                if (l(object)) {
                    AbstractC0863j0 zza = C4.zza();
                    C4.b(zza, object);
                    unsafe.putObject(obj, j6, zza);
                } else {
                    unsafe.putObject(obj, j6, object);
                }
                s(i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!l(object2)) {
                AbstractC0863j0 zza2 = C4.zza();
                C4.b(zza2, object2);
                unsafe.putObject(obj, j6, zza2);
                object2 = zza2;
            }
            C4.b(object2, object);
        }
    }

    public final void B(int i5, Object obj, Object obj2) {
        int[] iArr = this.f6815a;
        int i6 = iArr[i5];
        if (t(obj2, i6, i5)) {
            int j = j(i5) & 1048575;
            Unsafe unsafe = f6814l;
            long j6 = j;
            Object object = unsafe.getObject(obj2, j6);
            if (object == null) {
                int i7 = iArr[i5];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 38 + obj3.length());
                sb.append("Source subfield ");
                sb.append(i7);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            N0 C4 = C(i5);
            if (!t(obj, i6, i5)) {
                if (l(object)) {
                    AbstractC0863j0 zza = C4.zza();
                    C4.b(zza, object);
                    unsafe.putObject(obj, j6, zza);
                } else {
                    unsafe.putObject(obj, j6, object);
                }
                u(obj, i6, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!l(object2)) {
                AbstractC0863j0 zza2 = C4.zza();
                C4.b(zza2, object2);
                unsafe.putObject(obj, j6, zza2);
                object2 = zza2;
            }
            C4.b(object2, object);
        }
    }

    public final N0 C(int i5) {
        int i6 = i5 / 3;
        int i7 = i6 + i6;
        Object[] objArr = this.f6816b;
        N0 n02 = (N0) objArr[i7];
        if (n02 != null) {
            return n02;
        }
        N0 a3 = K0.f7001c.a((Class) objArr[i7 + 1]);
        objArr[i7] = a3;
        return a3;
    }

    public final Object D(int i5) {
        int i6 = i5 / 3;
        return this.f6816b[i6 + i6];
    }

    public final InterfaceC0893m0 E(int i5) {
        int i6 = i5 / 3;
        return (InterfaceC0893m0) this.f6816b[i6 + i6 + 1];
    }

    public final Object F(int i5, Object obj) {
        N0 C4 = C(i5);
        int j = j(i5) & 1048575;
        if (!r(i5, obj)) {
            return C4.zza();
        }
        Object object = f6814l.getObject(obj, j);
        if (l(object)) {
            return object;
        }
        AbstractC0863j0 zza = C4.zza();
        if (object != null) {
            C4.b(zza, object);
        }
        return zza;
    }

    public final void G(int i5, Object obj, Object obj2) {
        f6814l.putObject(obj, j(i5) & 1048575, obj2);
        s(i5, obj);
    }

    public final Object H(Object obj, int i5, int i6) {
        N0 C4 = C(i6);
        if (!t(obj, i5, i6)) {
            return C4.zza();
        }
        Object object = f6814l.getObject(obj, j(i6) & 1048575);
        if (l(object)) {
            return object;
        }
        AbstractC0863j0 zza = C4.zza();
        if (object != null) {
            C4.b(zza, object);
        }
        return zza;
    }

    public final void I(Object obj, int i5, Object obj2, int i6) {
        f6814l.putObject(obj, j(i6) & 1048575, obj2);
        u(obj, i5, i6);
    }

    public final Object J(Object obj, int i5, Object obj2, C0833g0 c0833g0, Object obj3) {
        InterfaceC0893m0 E5;
        int i6 = this.f6815a[i5];
        Object h6 = Y0.h(j(i5) & 1048575, obj);
        if (h6 == null || (E5 = E(i5)) == null) {
            return obj2;
        }
        B.B0 b02 = ((C1010z0) D(i5)).f7688a;
        Iterator it = ((A0) h6).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!E5.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    c0833g0.getClass();
                    obj2 = C0833g0.f(obj3);
                }
                int b2 = C1010z0.b(b02, entry.getKey(), entry.getValue());
                T t3 = U.f7135T;
                byte[] bArr = new byte[b2];
                boolean z2 = AbstractC0773a0.f7233d;
                Y y6 = new Y(bArr, b2);
                try {
                    C1010z0.a(y6, b02, entry.getKey(), entry.getValue());
                    if (y6.L() > 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    if (y6.L() < 0) {
                        throw new IllegalStateException("Wrote more data than expected.");
                    }
                    T t6 = new T(bArr);
                    c0833g0.getClass();
                    ((T0) obj2).d((i6 << 3) | 2, t6);
                    it.remove();
                } catch (IOException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
        return obj2;
    }

    public final void K(int i5, C0630m c0630m, Object obj) {
        long j = i5 & 1048575;
        if ((536870912 & i5) != 0) {
            c0630m.m0(2);
            Y0.i(j, obj, ((X) c0630m.f5769e).y());
        } else if (!this.f6820f) {
            Y0.i(j, obj, c0630m.u0());
        } else {
            c0630m.m0(2);
            Y0.i(j, obj, ((X) c0630m.f5769e).x());
        }
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void a(Object obj, byte[] bArr, int i5, int i6, P p6) {
        x(obj, bArr, i5, i6, 0, p6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.N0
    public final void b(Object obj, Object obj2) {
        Object obj3;
        m(obj);
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f6815a;
            if (i5 >= iArr.length) {
                O0.b(obj, obj2);
                return;
            }
            int j = j(i5);
            int i6 = 1048575 & j;
            int k6 = k(j);
            int i7 = iArr[i5];
            long j6 = i6;
            switch (k6) {
                case 0:
                    if (r(i5, obj2)) {
                        X0 x02 = Y0.f7202c;
                        obj3 = obj;
                        x02.l(obj3, j6, x02.k(j6, obj2));
                        s(i5, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (r(i5, obj2)) {
                        X0 x03 = Y0.f7202c;
                        x03.j(obj, j6, x03.h(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (r(i5, obj2)) {
                        Y0.g(obj, j6, Y0.f(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (r(i5, obj2)) {
                        Y0.g(obj, j6, Y0.f(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (r(i5, obj2)) {
                        Y0.g(obj, j6, Y0.f(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (r(i5, obj2)) {
                        X0 x04 = Y0.f7202c;
                        x04.g(obj, j6, x04.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (r(i5, obj2)) {
                        Y0.i(j6, obj, Y0.h(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    A(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (r(i5, obj2)) {
                        Y0.i(j6, obj, Y0.h(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (r(i5, obj2)) {
                        Y0.g(obj, j6, Y0.f(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (r(i5, obj2)) {
                        Y0.e(obj, j6, Y0.d(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (r(i5, obj2)) {
                        Y0.g(obj, j6, Y0.f(j6, obj2));
                        s(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    A(i5, obj, obj2);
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
                    InterfaceC0956t0 interfaceC0956t0 = (InterfaceC0956t0) Y0.h(j6, obj);
                    InterfaceC0956t0 interfaceC0956t02 = (InterfaceC0956t0) Y0.h(j6, obj2);
                    int size = interfaceC0956t0.size();
                    int size2 = interfaceC0956t02.size();
                    if (size > 0 && size2 > 0) {
                        if (!((N) interfaceC0956t0).f7042S) {
                            interfaceC0956t0 = interfaceC0956t0.k(size2 + size);
                        }
                        interfaceC0956t0.addAll(interfaceC0956t02);
                    }
                    if (size > 0) {
                        interfaceC0956t02 = interfaceC0956t0;
                    }
                    Y0.i(j6, obj, interfaceC0956t02);
                    obj3 = obj;
                    break;
                case 50:
                    C0833g0 c0833g0 = O0.f7055a;
                    Y0.i(j6, obj, C0833g0.e(Y0.h(j6, obj), Y0.h(j6, obj2)));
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
                    if (t(obj2, i7, i5)) {
                        Y0.i(j6, obj, Y0.h(j6, obj2));
                        u(obj, i7, i5);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    B(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (t(obj2, i7, i5)) {
                        Y0.i(j6, obj, Y0.h(j6, obj2));
                        u(obj, i7, i5);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    B(i5, obj, obj2);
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

    @Override // com.google.android.gms.internal.measurement.N0
    public final int c(AbstractC0863j0 abstractC0863j0) {
        int i5;
        int p6;
        int q2;
        int i6;
        int p7;
        int size;
        int s6;
        int p8;
        int p9;
        int p10;
        int i7;
        int p11;
        int q6;
        F0 f02 = this;
        AbstractC0863j0 abstractC0863j02 = abstractC0863j0;
        Unsafe unsafe = f6814l;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = f02.f6815a;
            if (i10 >= iArr.length) {
                return abstractC0863j02.zzc.c() + i12;
            }
            int j = f02.j(i10);
            int k6 = k(j);
            int i13 = iArr[i10];
            int i14 = iArr[i10 + 2];
            int i15 = i14 & i8;
            if (k6 <= 17) {
                if (i15 != i9) {
                    i11 = i15 == i8 ? 0 : unsafe.getInt(abstractC0863j02, i15);
                    i9 = i15;
                }
                i5 = 1 << (i14 >>> 20);
            } else {
                i5 = 0;
            }
            int i16 = j & i8;
            if (k6 >= EnumC0813e0.f7303T.f7307S) {
                EnumC0813e0.f7304U.getClass();
            }
            long j6 = i16;
            switch (k6) {
                case 0:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 2:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        long j7 = unsafe.getLong(abstractC0863j02, j6);
                        p6 = AbstractC0773a0.p(i13 << 3);
                        q2 = AbstractC0773a0.q(j7);
                        i6 = q2 + p6;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        long j8 = unsafe.getLong(abstractC0863j02, j6);
                        p6 = AbstractC0773a0.p(i13 << 3);
                        q2 = AbstractC0773a0.q(j8);
                        i6 = q2 + p6;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        long j9 = unsafe.getInt(abstractC0863j02, j6);
                        p6 = AbstractC0773a0.p(i13 << 3);
                        q2 = AbstractC0773a0.q(j9);
                        i6 = q2 + p6;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 6:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 7:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 1, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 8:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        int i17 = i13 << 3;
                        Object object = unsafe.getObject(abstractC0863j02, j6);
                        if (object instanceof U) {
                            int p12 = AbstractC0773a0.p(i17);
                            int b2 = ((U) object).b();
                            i12 = android.support.v4.media.session.a.u(b2, b2, p12, i12);
                            break;
                        } else {
                            int p13 = AbstractC0773a0.p(i17);
                            int b4 = AbstractC0774a1.b((String) object);
                            i12 = android.support.v4.media.session.a.u(b4, b4, p13, i12);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        Object object2 = unsafe.getObject(abstractC0863j02, j6);
                        N0 C4 = f02.C(i10);
                        C0833g0 c0833g0 = O0.f7055a;
                        int p14 = AbstractC0773a0.p(i13 << 3);
                        int c6 = ((M) object2).c(C4);
                        i12 = android.support.v4.media.session.a.u(c6, c6, p14, i12);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        U u3 = (U) unsafe.getObject(abstractC0863j02, j6);
                        int p15 = AbstractC0773a0.p(i13 << 3);
                        int b6 = u3.b();
                        i12 = android.support.v4.media.session.a.u(b6, b6, p15, i12);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(unsafe.getInt(abstractC0863j02, j6), AbstractC0773a0.p(i13 << 3), i12);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        long j10 = unsafe.getInt(abstractC0863j02, j6);
                        p6 = AbstractC0773a0.p(i13 << 3);
                        q2 = AbstractC0773a0.q(j10);
                        i6 = q2 + p6;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 14:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                    }
                    abstractC0863j02 = abstractC0863j0;
                    break;
                case 15:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        int i18 = unsafe.getInt(abstractC0863j02, j6);
                        i12 = android.support.v4.media.session.a.e((i18 >> 31) ^ (i18 + i18), AbstractC0773a0.p(i13 << 3), i12);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        long j11 = unsafe.getLong(abstractC0863j02, j6);
                        p6 = AbstractC0773a0.p(i13 << 3);
                        q2 = AbstractC0773a0.q((j11 >> 63) ^ (j11 + j11));
                        i6 = q2 + p6;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (f02.q(abstractC0863j02, i10, i9, i11, i5)) {
                        M m6 = (M) unsafe.getObject(abstractC0863j02, j6);
                        N0 C5 = f02.C(i10);
                        C0833g0 c0833g02 = O0.f7055a;
                        int p16 = AbstractC0773a0.p(i13 << 3);
                        i6 = m6.c(C5) + p16 + p16;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case IWLAN_VALUE:
                    i6 = O0.z((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case LTE_CA_VALUE:
                    i6 = O0.y((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g03 = O0.f7055a;
                    if (list.size() != 0) {
                        p7 = (AbstractC0773a0.p(i13 << 3) * list.size()) + O0.r(list);
                        i12 += p7;
                        break;
                    }
                    p7 = 0;
                    i12 += p7;
                case Build.API_LEVELS.API_21 /* 21 */:
                    List list2 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g04 = O0.f7055a;
                    size = list2.size();
                    if (size != 0) {
                        s6 = O0.s(list2);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_22 /* 22 */:
                    List list3 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g05 = O0.f7055a;
                    size = list3.size();
                    if (size != 0) {
                        s6 = O0.v(list3);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i6 = O0.z((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case 24:
                    i6 = O0.y((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g06 = O0.f7055a;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        p7 = (AbstractC0773a0.p(i13 << 3) + 1) * size2;
                        i12 += p7;
                        break;
                    }
                    p7 = 0;
                    i12 += p7;
                case Build.API_LEVELS.API_26 /* 26 */:
                    List list5 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g07 = O0.f7055a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        p9 = AbstractC0773a0.p(i13 << 3) * size3;
                        for (int i19 = 0; i19 < size3; i19++) {
                            Object obj = list5.get(i19);
                            if (obj instanceof U) {
                                int b7 = ((U) obj).b();
                                p9 = android.support.v4.media.session.a.e(b7, b7, p9);
                            } else {
                                int b8 = AbstractC0774a1.b((String) obj);
                                p9 = android.support.v4.media.session.a.e(b8, b8, p9);
                            }
                        }
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_27 /* 27 */:
                    List list6 = (List) unsafe.getObject(abstractC0863j02, j6);
                    N0 C6 = f02.C(i10);
                    C0833g0 c0833g08 = O0.f7055a;
                    int size4 = list6.size();
                    if (size4 != 0) {
                        p10 = AbstractC0773a0.p(i13 << 3) * size4;
                        for (int i20 = 0; i20 < size4; i20++) {
                            int c7 = ((M) list6.get(i20)).c(C6);
                            p10 = android.support.v4.media.session.a.e(c7, c7, p10);
                        }
                        i12 += p10;
                        break;
                    }
                    p10 = 0;
                    i12 += p10;
                case Build.API_LEVELS.API_28 /* 28 */:
                    List list7 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g09 = O0.f7055a;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        p9 = AbstractC0773a0.p(i13 << 3) * size5;
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            int b9 = ((U) list7.get(i21)).b();
                            p9 = android.support.v4.media.session.a.e(b9, b9, p9);
                        }
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_29 /* 29 */:
                    List list8 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g010 = O0.f7055a;
                    size = list8.size();
                    if (size != 0) {
                        s6 = O0.w(list8);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_30 /* 30 */:
                    List list9 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g011 = O0.f7055a;
                    size = list9.size();
                    if (size != 0) {
                        s6 = O0.u(list9);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i6 = O0.y((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case 32:
                    i6 = O0.z((List) unsafe.getObject(abstractC0863j02, j6), i13);
                    i12 += i6;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    List list10 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g012 = O0.f7055a;
                    size = list10.size();
                    if (size != 0) {
                        s6 = O0.x(list10);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_34 /* 34 */:
                    List list11 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g013 = O0.f7055a;
                    size = list11.size();
                    if (size != 0) {
                        s6 = O0.t(list11);
                        p8 = AbstractC0773a0.p(i13 << 3);
                        p9 = (p8 * size) + s6;
                        i12 += p9;
                        break;
                    }
                    p9 = 0;
                    i12 += p9;
                case Build.API_LEVELS.API_35 /* 35 */:
                    List list12 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g014 = O0.f7055a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        i12 = android.support.v4.media.session.a.u(size6, AbstractC0773a0.p(i13 << 3), size6, i12);
                        break;
                    } else {
                        break;
                    }
                case Build.API_LEVELS.API_36 /* 36 */:
                    List list13 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g015 = O0.f7055a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        i12 = android.support.v4.media.session.a.u(size7, AbstractC0773a0.p(i13 << 3), size7, i12);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int r6 = O0.r((List) unsafe.getObject(abstractC0863j02, j6));
                    if (r6 > 0) {
                        i12 = android.support.v4.media.session.a.u(r6, AbstractC0773a0.p(i13 << 3), r6, i12);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int s7 = O0.s((List) unsafe.getObject(abstractC0863j02, j6));
                    if (s7 > 0) {
                        i12 = android.support.v4.media.session.a.u(s7, AbstractC0773a0.p(i13 << 3), s7, i12);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int v3 = O0.v((List) unsafe.getObject(abstractC0863j02, j6));
                    if (v3 > 0) {
                        i12 = android.support.v4.media.session.a.u(v3, AbstractC0773a0.p(i13 << 3), v3, i12);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g016 = O0.f7055a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        i12 = android.support.v4.media.session.a.u(size8, AbstractC0773a0.p(i13 << 3), size8, i12);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g017 = O0.f7055a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        i12 = android.support.v4.media.session.a.u(size9, AbstractC0773a0.p(i13 << 3), size9, i12);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g018 = O0.f7055a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        i12 = android.support.v4.media.session.a.u(size10, AbstractC0773a0.p(i13 << 3), size10, i12);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int w3 = O0.w((List) unsafe.getObject(abstractC0863j02, j6));
                    if (w3 > 0) {
                        i12 = android.support.v4.media.session.a.u(w3, AbstractC0773a0.p(i13 << 3), w3, i12);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int u5 = O0.u((List) unsafe.getObject(abstractC0863j02, j6));
                    if (u5 > 0) {
                        i12 = android.support.v4.media.session.a.u(u5, AbstractC0773a0.p(i13 << 3), u5, i12);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g019 = O0.f7055a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        i12 = android.support.v4.media.session.a.u(size11, AbstractC0773a0.p(i13 << 3), size11, i12);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC0863j02, j6);
                    C0833g0 c0833g020 = O0.f7055a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        i12 = android.support.v4.media.session.a.u(size12, AbstractC0773a0.p(i13 << 3), size12, i12);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int x6 = O0.x((List) unsafe.getObject(abstractC0863j02, j6));
                    if (x6 > 0) {
                        i12 = android.support.v4.media.session.a.u(x6, AbstractC0773a0.p(i13 << 3), x6, i12);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int t3 = O0.t((List) unsafe.getObject(abstractC0863j02, j6));
                    if (t3 > 0) {
                        i12 = android.support.v4.media.session.a.u(t3, AbstractC0773a0.p(i13 << 3), t3, i12);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC0863j02, j6);
                    N0 C7 = f02.C(i10);
                    C0833g0 c0833g021 = O0.f7055a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        i7 = 0;
                    } else {
                        i7 = 0;
                        for (int i22 = 0; i22 < size13; i22++) {
                            M m7 = (M) list19.get(i22);
                            int p17 = AbstractC0773a0.p(i13 << 3);
                            i7 += m7.c(C7) + p17 + p17;
                        }
                    }
                    i12 += i7;
                    break;
                case 50:
                    A0 a02 = (A0) unsafe.getObject(abstractC0863j02, j6);
                    C1010z0 c1010z0 = (C1010z0) f02.D(i10);
                    if (!a02.isEmpty()) {
                        p10 = 0;
                        for (Map.Entry entry : a02.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c1010z0.getClass();
                            int p18 = AbstractC0773a0.p(i13 << 3);
                            int b10 = C1010z0.b(c1010z0.f7688a, key, value);
                            p10 = android.support.v4.media.session.a.u(b10, b10, p18, p10);
                        }
                        i12 += p10;
                        break;
                    }
                    p10 = 0;
                    i12 += p10;
                case 51:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        long o6 = o(j6, abstractC0863j02);
                        p11 = AbstractC0773a0.p(i13 << 3);
                        q6 = AbstractC0773a0.q(o6);
                        i12 += q6 + p11;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        long o7 = o(j6, abstractC0863j02);
                        p11 = AbstractC0773a0.p(i13 << 3);
                        q6 = AbstractC0773a0.q(o7);
                        i12 += q6 + p11;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        long n4 = n(j6, abstractC0863j02);
                        p11 = AbstractC0773a0.p(i13 << 3);
                        q6 = AbstractC0773a0.q(n4);
                        i12 += q6 + p11;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 1, i12);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        int i23 = i13 << 3;
                        Object object3 = unsafe.getObject(abstractC0863j02, j6);
                        if (object3 instanceof U) {
                            int p19 = AbstractC0773a0.p(i23);
                            int b11 = ((U) object3).b();
                            i12 = android.support.v4.media.session.a.u(b11, b11, p19, i12);
                            break;
                        } else {
                            int p20 = AbstractC0773a0.p(i23);
                            int b12 = AbstractC0774a1.b((String) object3);
                            i12 = android.support.v4.media.session.a.u(b12, b12, p20, i12);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        Object object4 = unsafe.getObject(abstractC0863j02, j6);
                        N0 C8 = f02.C(i10);
                        C0833g0 c0833g022 = O0.f7055a;
                        int p21 = AbstractC0773a0.p(i13 << 3);
                        int c8 = ((M) object4).c(C8);
                        i12 = android.support.v4.media.session.a.u(c8, c8, p21, i12);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        U u6 = (U) unsafe.getObject(abstractC0863j02, j6);
                        int p22 = AbstractC0773a0.p(i13 << 3);
                        int b13 = u6.b();
                        i12 = android.support.v4.media.session.a.u(b13, b13, p22, i12);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(n(j6, abstractC0863j02), AbstractC0773a0.p(i13 << 3), i12);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        long n5 = n(j6, abstractC0863j02);
                        p11 = AbstractC0773a0.p(i13 << 3);
                        q6 = AbstractC0773a0.q(n5);
                        i12 += q6 + p11;
                        break;
                    } else {
                        break;
                    }
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        i12 = android.support.v4.media.session.a.e(i13 << 3, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        int n6 = n(j6, abstractC0863j02);
                        i12 = android.support.v4.media.session.a.e((n6 >> 31) ^ (n6 + n6), AbstractC0773a0.p(i13 << 3), i12);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        long o8 = o(j6, abstractC0863j02);
                        p11 = AbstractC0773a0.p(i13 << 3);
                        q6 = AbstractC0773a0.q((o8 >> 63) ^ (o8 + o8));
                        i12 += q6 + p11;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (f02.t(abstractC0863j02, i13, i10)) {
                        M m8 = (M) unsafe.getObject(abstractC0863j02, j6);
                        N0 C9 = f02.C(i10);
                        C0833g0 c0833g023 = O0.f7055a;
                        int p23 = AbstractC0773a0.p(i13 << 3);
                        i6 = m8.c(C9) + p23 + p23;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
            }
            i10 += 3;
            i8 = 1048575;
            f02 = this;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.N0
    public final void d(Object obj, P2 p22) {
        boolean z2;
        int[] iArr;
        int i5;
        boolean z6;
        F0 f02 = this;
        Unsafe unsafe = f6814l;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr2 = f02.f6815a;
            if (i8 >= iArr2.length) {
                ((AbstractC0863j0) obj).zzc.b(p22);
                return;
            }
            int j = f02.j(i8);
            int k6 = k(j);
            int i10 = iArr2[i8];
            if (k6 <= 17) {
                int i11 = iArr2[i8 + 2];
                z2 = true;
                int i12 = i11 & i6;
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                iArr = iArr2;
                i5 = 1 << (i11 >>> 20);
            } else {
                z2 = true;
                iArr = iArr2;
                i5 = 0;
            }
            long j6 = j & i6;
            switch (k6) {
                case 0:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, Double.doubleToRawLongBits(Y0.f7202c.k(j6, obj)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, Float.floatToRawIntBits(Y0.f7202c.h(j6, obj)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).v(i10, unsafe.getLong(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).v(i10, unsafe.getLong(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).s(i10, unsafe.getInt(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, unsafe.getLong(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, unsafe.getInt(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).x(i10, Y0.f7202c.d(j6, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        Object object = unsafe.getObject(obj, j6);
                        if (object instanceof String) {
                            ((AbstractC0773a0) p22.f7075T).y(i10, (String) object);
                            break;
                        } else {
                            ((AbstractC0773a0) p22.f7075T).z(i10, (U) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        p22.f(i10, unsafe.getObject(obj, j6), f02.C(i8));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).z(i10, (U) unsafe.getObject(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).t(i10, unsafe.getInt(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).s(i10, unsafe.getInt(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, unsafe.getInt(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, unsafe.getLong(obj, j6));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        int i13 = unsafe.getInt(obj, j6);
                        ((AbstractC0773a0) p22.f7075T).t(i10, (i13 >> 31) ^ (i13 + i13));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        long j7 = unsafe.getLong(obj, j6);
                        ((AbstractC0773a0) p22.f7075T).v(i10, (j7 + j7) ^ (j7 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (f02.q(obj, i8, i7, i9, i5)) {
                        Object object2 = unsafe.getObject(obj, j6);
                        N0 C4 = f02.C(i8);
                        p22.getClass();
                        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
                        abstractC0773a0.r(i10, 3);
                        C4.d((M) object2, p22);
                        abstractC0773a0.r(i10, 4);
                        break;
                    } else {
                        break;
                    }
                case IWLAN_VALUE:
                    O0.d(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case LTE_CA_VALUE:
                    O0.e(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case 20:
                    O0.f(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_21 /* 21 */:
                    O0.g(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    O0.k(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    O0.i(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case 24:
                    O0.n(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case 25:
                    O0.q(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    int i14 = iArr[i8];
                    List list = (List) unsafe.getObject(obj, j6);
                    C0833g0 c0833g0 = O0.f7055a;
                    if (list != null && !list.isEmpty()) {
                        p22.getClass();
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            ((AbstractC0773a0) p22.f7075T).y(i14, (String) list.get(i15));
                        }
                    }
                    break;
                case Build.API_LEVELS.API_27 /* 27 */:
                    int i16 = iArr[i8];
                    List list2 = (List) unsafe.getObject(obj, j6);
                    N0 C5 = f02.C(i8);
                    C0833g0 c0833g02 = O0.f7055a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            p22.f(i16, list2.get(i17), C5);
                        }
                    }
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    int i18 = iArr[i8];
                    List list3 = (List) unsafe.getObject(obj, j6);
                    C0833g0 c0833g03 = O0.f7055a;
                    if (list3 != null && !list3.isEmpty()) {
                        p22.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((AbstractC0773a0) p22.f7075T).z(i18, (U) list3.get(i19));
                        }
                    }
                    break;
                case Build.API_LEVELS.API_29 /* 29 */:
                    z6 = false;
                    O0.l(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_30 /* 30 */:
                    z6 = false;
                    O0.p(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_31 /* 31 */:
                    z6 = false;
                    O0.o(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case 32:
                    z6 = false;
                    O0.j(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    z6 = false;
                    O0.m(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    z6 = false;
                    O0.h(iArr[i8], (List) unsafe.getObject(obj, j6), p22, false);
                    break;
                case Build.API_LEVELS.API_35 /* 35 */:
                    O0.d(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    O0.e(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 37:
                    O0.f(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 38:
                    O0.g(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 39:
                    O0.k(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 40:
                    O0.i(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 41:
                    O0.n(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 42:
                    O0.q(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 43:
                    O0.l(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 44:
                    O0.p(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 45:
                    O0.o(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 46:
                    O0.j(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 47:
                    O0.m(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 48:
                    O0.h(iArr[i8], (List) unsafe.getObject(obj, j6), p22, z2);
                    break;
                case 49:
                    int i20 = iArr[i8];
                    List list4 = (List) unsafe.getObject(obj, j6);
                    N0 C6 = f02.C(i8);
                    C0833g0 c0833g04 = O0.f7055a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            Object obj2 = list4.get(i21);
                            p22.getClass();
                            AbstractC0773a0 abstractC0773a02 = (AbstractC0773a0) p22.f7075T;
                            abstractC0773a02.r(i20, 3);
                            C6.d((M) obj2, p22);
                            abstractC0773a02.r(i20, 4);
                        }
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j6);
                    if (object3 != null) {
                        B.B0 b02 = ((C1010z0) f02.D(i8)).f7688a;
                        p22.getClass();
                        for (Map.Entry entry : ((A0) object3).entrySet()) {
                            AbstractC0773a0 abstractC0773a03 = (AbstractC0773a0) p22.f7075T;
                            abstractC0773a03.r(i10, 2);
                            abstractC0773a03.F(C1010z0.b(b02, entry.getKey(), entry.getValue()));
                            C1010z0.a(abstractC0773a03, b02, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case 51:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, Double.doubleToRawLongBits(((Double) Y0.h(j6, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, Float.floatToRawIntBits(((Float) Y0.h(j6, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).v(i10, o(j6, obj));
                    }
                    break;
                case 54:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).v(i10, o(j6, obj));
                    }
                    break;
                case 55:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).s(i10, n(j6, obj));
                    }
                    break;
                case 56:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, o(j6, obj));
                    }
                    break;
                case 57:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, n(j6, obj));
                    }
                    break;
                case 58:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).x(i10, ((Boolean) Y0.h(j6, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (f02.t(obj, i10, i8)) {
                        Object object4 = unsafe.getObject(obj, j6);
                        if (object4 instanceof String) {
                            ((AbstractC0773a0) p22.f7075T).y(i10, (String) object4);
                        } else {
                            ((AbstractC0773a0) p22.f7075T).z(i10, (U) object4);
                        }
                    }
                    break;
                case 60:
                    if (f02.t(obj, i10, i8)) {
                        p22.f(i10, unsafe.getObject(obj, j6), f02.C(i8));
                    }
                    break;
                case 61:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).z(i10, (U) unsafe.getObject(obj, j6));
                    }
                    break;
                case 62:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).t(i10, n(j6, obj));
                    }
                    break;
                case 63:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).s(i10, n(j6, obj));
                    }
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).u(i10, n(j6, obj));
                    }
                    break;
                case 65:
                    if (f02.t(obj, i10, i8)) {
                        ((AbstractC0773a0) p22.f7075T).w(i10, o(j6, obj));
                    }
                    break;
                case 66:
                    if (f02.t(obj, i10, i8)) {
                        int n4 = n(j6, obj);
                        ((AbstractC0773a0) p22.f7075T).t(i10, (n4 >> 31) ^ (n4 + n4));
                    }
                    break;
                case 67:
                    if (f02.t(obj, i10, i8)) {
                        long o6 = o(j6, obj);
                        ((AbstractC0773a0) p22.f7075T).v(i10, (o6 >> 63) ^ (o6 + o6));
                    }
                    break;
                case 68:
                    if (f02.t(obj, i10, i8)) {
                        Object object5 = unsafe.getObject(obj, j6);
                        N0 C7 = f02.C(i8);
                        p22.getClass();
                        AbstractC0773a0 abstractC0773a04 = (AbstractC0773a0) p22.f7075T;
                        abstractC0773a04.r(i10, 3);
                        C7.d((M) object5, p22);
                        abstractC0773a04.r(i10, 4);
                    }
                    break;
            }
            i8 += 3;
            i6 = 1048575;
            f02 = this;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r2v2 java.lang.Object), method size: 2310
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.google.android.gms.internal.measurement.N0
    public final void e(java.lang.Object r22, androidx.datastore.preferences.protobuf.C0630m r23, com.google.android.gms.internal.measurement.C0783b0 r24) {
        /*
            Method dump skipped, instructions count: 2310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F0.e(java.lang.Object, androidx.datastore.preferences.protobuf.m, com.google.android.gms.internal.measurement.b0):void");
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final boolean f(Object obj) {
        int i5;
        int i6;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1048575;
        while (i7 < this.f6822h) {
            int i10 = this.f6821g[i7];
            int j = j(i10);
            int[] iArr = this.f6815a;
            int i11 = iArr[i10 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i9) {
                if (i12 != 1048575) {
                    i8 = f6814l.getInt(obj, i12);
                }
                i6 = i8;
                i5 = i12;
            } else {
                i5 = i9;
                i6 = i8;
            }
            Object obj2 = obj;
            if ((268435456 & j) == 0 || q(obj2, i10, i5, i6, i13)) {
                int k6 = k(j);
                if (k6 == 9 || k6 == 17) {
                    if (q(obj2, i10, i5, i6, i13) && !C(i10).f(Y0.h(j & 1048575, obj2))) {
                    }
                    i7++;
                    obj = obj2;
                    i9 = i5;
                    i8 = i6;
                } else {
                    if (k6 != 27) {
                        if (k6 == 60 || k6 == 68) {
                            if (t(obj2, iArr[i10], i10) && !C(i10).f(Y0.h(j & 1048575, obj2))) {
                            }
                            i7++;
                            obj = obj2;
                            i9 = i5;
                            i8 = i6;
                        } else if (k6 != 49) {
                            if (k6 != 50) {
                                continue;
                            } else {
                                A0 a02 = (A0) Y0.h(j & 1048575, obj2);
                                if (!a02.isEmpty() && ((EnumC0784b1) ((C1010z0) D(i10)).f7688a.f64U).f7254S == EnumC0794c1.f7273a0) {
                                    N0 n02 = null;
                                    for (Object obj3 : a02.values()) {
                                        if (n02 == null) {
                                            n02 = K0.f7001c.a(obj3.getClass());
                                        }
                                        if (!n02.f(obj3)) {
                                        }
                                    }
                                }
                            }
                            i7++;
                            obj = obj2;
                            i9 = i5;
                            i8 = i6;
                        }
                    }
                    List list = (List) Y0.h(j & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        N0 C4 = C(i10);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (C4.f(list.get(i14))) {
                            }
                        }
                    }
                    i7++;
                    obj = obj2;
                    i9 = i5;
                    i8 = i6;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void g(Object obj) {
        if (!l(obj)) {
            return;
        }
        if (obj instanceof AbstractC0863j0) {
            AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) obj;
            abstractC0863j0.l();
            abstractC0863j0.zza = 0;
            abstractC0863j0.h();
        }
        int i5 = 0;
        while (true) {
            int[] iArr = this.f6815a;
            if (i5 >= iArr.length) {
                this.j.getClass();
                T0 t02 = ((AbstractC0863j0) obj).zzc;
                if (t02.f7126e) {
                    t02.f7126e = false;
                    return;
                }
                return;
            }
            int j = j(i5);
            int i6 = 1048575 & j;
            int k6 = k(j);
            long j6 = i6;
            if (k6 != 9) {
                if (k6 != 60 && k6 != 68) {
                    switch (k6) {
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
                            N n4 = (N) ((InterfaceC0956t0) Y0.h(j6, obj));
                            if (!n4.f7042S) {
                                break;
                            } else {
                                n4.f7042S = false;
                                break;
                            }
                        case 50:
                            Unsafe unsafe = f6814l;
                            Object object = unsafe.getObject(obj, j6);
                            if (object == null) {
                                break;
                            } else {
                                ((A0) object).f6725S = false;
                                unsafe.putObject(obj, j6, object);
                                break;
                            }
                    }
                } else if (t(obj, iArr[i5], i5)) {
                    C(i5).g(f6814l.getObject(obj, j6));
                }
                i5 += 3;
            }
            if (r(i5, obj)) {
                C(i5).g(f6814l.getObject(obj, j6));
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x021d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.N0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(com.google.android.gms.internal.measurement.AbstractC0863j0 r10, com.google.android.gms.internal.measurement.AbstractC0863j0 r11) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F0.h(com.google.android.gms.internal.measurement.j0, com.google.android.gms.internal.measurement.j0):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final int i(AbstractC0863j0 abstractC0863j0) {
        int i5;
        long doubleToLongBits;
        int i6;
        int floatToIntBits;
        int i7;
        int i8;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f6815a.length; i10 += 3) {
            int j = j(i10);
            int k6 = k(j);
            if (k6 <= 50 || k6 >= 69) {
                long j6 = j & 1048575;
                int i11 = 37;
                switch (k6) {
                    case 0:
                        i5 = i9 * 53;
                        doubleToLongBits = Double.doubleToLongBits(Y0.f7202c.k(j6, abstractC0863j0));
                        byte[] bArr = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 1:
                        i6 = i9 * 53;
                        floatToIntBits = Float.floatToIntBits(Y0.f7202c.h(j6, abstractC0863j0));
                        i9 = i6 + floatToIntBits;
                        break;
                    case 2:
                        i5 = i9 * 53;
                        doubleToLongBits = Y0.f(j6, abstractC0863j0);
                        byte[] bArr2 = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 3:
                        i5 = i9 * 53;
                        doubleToLongBits = Y0.f(j6, abstractC0863j0);
                        byte[] bArr3 = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 4:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 5:
                        i5 = i9 * 53;
                        doubleToLongBits = Y0.f(j6, abstractC0863j0);
                        byte[] bArr4 = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 6:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 7:
                        i5 = i9 * 53;
                        boolean d4 = Y0.f7202c.d(j6, abstractC0863j0);
                        byte[] bArr5 = AbstractC0938r0.f7526a;
                        i7 = d4 ? 1231 : 1237;
                        i9 = i5 + i7;
                        break;
                    case 8:
                        i6 = i9 * 53;
                        floatToIntBits = ((String) Y0.h(j6, abstractC0863j0)).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    case 9:
                        i8 = i9 * 53;
                        Object h6 = Y0.h(j6, abstractC0863j0);
                        if (h6 != null) {
                            i11 = h6.hashCode();
                        }
                        i9 = i8 + i11;
                        break;
                    case 10:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.h(j6, abstractC0863j0).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    case 11:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 12:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 13:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 14:
                        i5 = i9 * 53;
                        doubleToLongBits = Y0.f(j6, abstractC0863j0);
                        byte[] bArr6 = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 15:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.d(j6, abstractC0863j0);
                        i9 = i6 + floatToIntBits;
                        break;
                    case 16:
                        i5 = i9 * 53;
                        doubleToLongBits = Y0.f(j6, abstractC0863j0);
                        byte[] bArr7 = AbstractC0938r0.f7526a;
                        i7 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i9 = i5 + i7;
                        break;
                    case 17:
                        i8 = i9 * 53;
                        Object h7 = Y0.h(j6, abstractC0863j0);
                        if (h7 != null) {
                            i11 = h7.hashCode();
                        }
                        i9 = i8 + i11;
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
                        i6 = i9 * 53;
                        floatToIntBits = Y0.h(j6, abstractC0863j0).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    case 50:
                        i6 = i9 * 53;
                        floatToIntBits = Y0.h(j6, abstractC0863j0).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                }
            }
        }
        int i12 = this.f6823i;
        while (true) {
            int[] iArr = this.f6821g;
            if (i12 >= iArr.length) {
                return abstractC0863j0.zzc.hashCode() + (i9 * 53);
            }
            if (!t(abstractC0863j0, 0, iArr[i12])) {
                i9 = Y0.h(j(r3) & 1048575, abstractC0863j0).hashCode() + (i9 * 53);
            }
            i12++;
        }
    }

    public final int j(int i5) {
        return this.f6815a[i5 + 1];
    }

    public final boolean p(AbstractC0863j0 abstractC0863j0, AbstractC0863j0 abstractC0863j02, int i5) {
        return r(i5, abstractC0863j0) == r(i5, abstractC0863j02);
    }

    public final boolean q(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? r(i5, obj) : (i7 & i8) != 0;
    }

    public final boolean r(int i5, Object obj) {
        int i6 = this.f6815a[i5 + 2];
        long j = i6 & 1048575;
        if (j == 1048575) {
            int j6 = j(i5);
            long j7 = j6 & 1048575;
            switch (k(j6)) {
                case 0:
                    if (Double.doubleToRawLongBits(Y0.f7202c.k(j7, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(Y0.f7202c.h(j7, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (Y0.f(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (Y0.f(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (Y0.f(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return Y0.f7202c.d(j7, obj);
                case 8:
                    Object h6 = Y0.h(j7, obj);
                    if (h6 instanceof String) {
                        if (((String) h6).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(h6 instanceof U)) {
                            throw new IllegalArgumentException();
                        }
                        if (U.f7135T.equals(h6)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (Y0.h(j7, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (U.f7135T.equals(Y0.h(j7, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (Y0.f(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (Y0.d(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (Y0.f(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (Y0.h(j7, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i6 >>> 20)) & Y0.d(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final void s(int i5, Object obj) {
        int i6 = this.f6815a[i5 + 2];
        long j = 1048575 & i6;
        if (j == 1048575) {
            return;
        }
        Y0.e(obj, j, (1 << (i6 >>> 20)) | Y0.d(j, obj));
    }

    public final boolean t(Object obj, int i5, int i6) {
        return Y0.d((long) (this.f6815a[i6 + 2] & 1048575), obj) == i5;
    }

    public final void u(Object obj, int i5, int i6) {
        Y0.e(obj, this.f6815a[i6 + 2] & 1048575, i5);
    }

    public final int v(int i5, int i6) {
        int[] iArr = this.f6815a;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int x(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.measurement.P r41) {
        /*
            Method dump skipped, instructions count: 3848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F0.x(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.P):int");
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final AbstractC0863j0 zza() {
        return ((AbstractC0863j0) this.f6819e).i();
    }
}
