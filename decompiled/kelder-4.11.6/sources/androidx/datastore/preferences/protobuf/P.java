package androidx.datastore.preferences.protobuf;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class P implements Y {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f5672n = new int[0];

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f5673o = l0.i();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f5674a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f5675b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5676c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5677d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0641y f5678e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5679f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f5680g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5681h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5682i;
    public final S j;

    /* renamed from: k, reason: collision with root package name */
    public final E f5683k;

    /* renamed from: l, reason: collision with root package name */
    public final g0 f5684l;

    /* renamed from: m, reason: collision with root package name */
    public final L f5685m;

    public P(int[] iArr, Object[] objArr, int i5, int i6, AbstractC0641y abstractC0641y, int[] iArr2, int i7, int i8, S s6, E e6, g0 g0Var, r rVar, L l6) {
        this.f5674a = iArr;
        this.f5675b = objArr;
        this.f5676c = i5;
        this.f5677d = i6;
        this.f5679f = Objects.nonNull(abstractC0641y);
        this.f5680g = iArr2;
        this.f5681h = i7;
        this.f5682i = i8;
        this.j = s6;
        this.f5683k = e6;
        this.f5684l = g0Var;
        this.f5678e = abstractC0641y;
        this.f5685m = l6;
    }

    public static long A(long j, Object obj) {
        return ((Long) l0.f5760c.h(j, obj)).longValue();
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

    public static int L(int i5) {
        return (i5 & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0641y) {
            return ((AbstractC0641y) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.P x(androidx.datastore.preferences.protobuf.X r34, androidx.datastore.preferences.protobuf.S r35, androidx.datastore.preferences.protobuf.E r36, androidx.datastore.preferences.protobuf.g0 r37, androidx.datastore.preferences.protobuf.r r38, androidx.datastore.preferences.protobuf.L r39) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.x(androidx.datastore.preferences.protobuf.X, androidx.datastore.preferences.protobuf.S, androidx.datastore.preferences.protobuf.E, androidx.datastore.preferences.protobuf.g0, androidx.datastore.preferences.protobuf.r, androidx.datastore.preferences.protobuf.L):androidx.datastore.preferences.protobuf.P");
    }

    public static long y(int i5) {
        return i5 & 1048575;
    }

    public static int z(long j, Object obj) {
        return ((Integer) l0.f5760c.h(j, obj)).intValue();
    }

    public final int B(int i5) {
        if (i5 >= this.f5676c && i5 <= this.f5677d) {
            int[] iArr = this.f5674a;
            int length = (iArr.length / 3) - 1;
            int i6 = 0;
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
        }
        return -1;
    }

    public final void C(Object obj, long j, C0630m c0630m, Y y6, C0634q c0634q) {
        int u3;
        this.f5683k.getClass();
        InterfaceC0642z a3 = E.a(j, obj);
        int i5 = c0630m.f5766b;
        if ((i5 & 7) != 3) {
            throw C.b();
        }
        do {
            AbstractC0641y d4 = y6.d();
            c0630m.d(d4, y6, c0634q);
            y6.b(d4);
            ((W) a3).add(d4);
            AbstractC0629l abstractC0629l = (AbstractC0629l) c0630m.f5769e;
            if (abstractC0629l.c() || c0630m.f5768d != 0) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == i5);
        c0630m.f5768d = u3;
    }

    public final void D(Object obj, int i5, C0630m c0630m, Y y6, C0634q c0634q) {
        int u3;
        this.f5683k.getClass();
        InterfaceC0642z a3 = E.a(i5 & 1048575, obj);
        int i6 = c0630m.f5766b;
        if ((i6 & 7) != 2) {
            throw C.b();
        }
        do {
            AbstractC0641y d4 = y6.d();
            c0630m.f(d4, y6, c0634q);
            y6.b(d4);
            ((W) a3).add(d4);
            AbstractC0629l abstractC0629l = (AbstractC0629l) c0630m.f5769e;
            if (abstractC0629l.c() || c0630m.f5768d != 0) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == i6);
        c0630m.f5768d = u3;
    }

    public final void E(int i5, C0630m c0630m, Object obj) {
        if ((536870912 & i5) != 0) {
            c0630m.S(2);
            l0.o(i5 & 1048575, obj, ((AbstractC0629l) c0630m.f5769e).t());
        } else if (!this.f5679f) {
            l0.o(i5 & 1048575, obj, c0630m.j());
        } else {
            c0630m.S(2);
            l0.o(i5 & 1048575, obj, ((AbstractC0629l) c0630m.f5769e).s());
        }
    }

    public final void F(int i5, C0630m c0630m, Object obj) {
        boolean z2 = (536870912 & i5) != 0;
        E e6 = this.f5683k;
        if (z2) {
            e6.getClass();
            c0630m.L(E.a(i5 & 1048575, obj), true);
        } else {
            e6.getClass();
            c0630m.L(E.a(i5 & 1048575, obj), false);
        }
    }

    public final void H(int i5, Object obj) {
        int i6 = this.f5674a[i5 + 2];
        long j = 1048575 & i6;
        if (j == 1048575) {
            return;
        }
        l0.m(obj, j, (1 << (i6 >>> 20)) | l0.f5760c.f(j, obj));
    }

    public final void I(Object obj, int i5, int i6) {
        l0.m(obj, this.f5674a[i6 + 2] & 1048575, i5);
    }

    public final void J(Object obj, int i5, AbstractC0618a abstractC0618a) {
        f5673o.putObject(obj, M(i5) & 1048575, abstractC0618a);
        H(i5, obj);
    }

    public final void K(Object obj, int i5, int i6, AbstractC0618a abstractC0618a) {
        f5673o.putObject(obj, M(i6) & 1048575, abstractC0618a);
        I(obj, i5, i6);
    }

    public final int M(int i5) {
        return this.f5674a[i5 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N(Object obj, H h6) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        P p6 = this;
        int i11 = 2;
        int[] iArr = p6.f5674a;
        int length = iArr.length;
        Unsafe unsafe = f5673o;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int M5 = p6.M(i14);
            int i16 = iArr[i14];
            int L5 = L(M5);
            if (L5 <= 17) {
                int i17 = iArr[i14 + 2];
                i5 = 1;
                int i18 = i17 & i12;
                if (i18 != i13) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj, i18);
                    i13 = i18;
                }
                i6 = M5;
                i7 = 1 << (i17 >>> 20);
            } else {
                i5 = 1;
                i6 = M5;
                i7 = 0;
            }
            int i19 = i11;
            long j = i6 & i12;
            switch (L5) {
                case 0:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        double d4 = l0.f5760c.d(j, obj);
                        C0632o c0632o = (C0632o) h6.f5662a;
                        c0632o.getClass();
                        c0632o.u(i16, Double.doubleToRawLongBits(d4));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        float e6 = l0.f5760c.e(j, obj);
                        C0632o c0632o2 = (C0632o) h6.f5662a;
                        c0632o2.getClass();
                        c0632o2.s(i16, Float.floatToRawIntBits(e6));
                    }
                    p6 = this;
                    break;
                case 2:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).E(i16, unsafe.getLong(obj, j));
                    }
                    p6 = this;
                    break;
                case 3:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).E(i16, unsafe.getLong(obj, j));
                    }
                    p6 = this;
                    break;
                case 4:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).w(i16, unsafe.getInt(obj, j));
                    }
                    p6 = this;
                    break;
                case 5:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).u(i16, unsafe.getLong(obj, j));
                    }
                    p6 = this;
                    break;
                case 6:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).s(i16, unsafe.getInt(obj, j));
                    }
                    p6 = this;
                    break;
                case 7:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).p(i16, l0.f5760c.c(j, obj));
                    }
                    p6 = this;
                    break;
                case 8:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((C0632o) h6.f5662a).z(i16, (String) object);
                        } else {
                            ((C0632o) h6.f5662a).q(i16, (AbstractC0626i) object);
                        }
                    }
                    p6 = this;
                    break;
                case 9:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).y(i16, (AbstractC0618a) unsafe.getObject(obj, j), p6.m(i14));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).q(i16, (AbstractC0626i) unsafe.getObject(obj, j));
                    }
                    p6 = this;
                    break;
                case 11:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).C(i16, unsafe.getInt(obj, j));
                    }
                    p6 = this;
                    break;
                case 12:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).w(i16, unsafe.getInt(obj, j));
                    }
                    p6 = this;
                    break;
                case 13:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).s(i16, unsafe.getInt(obj, j));
                    }
                    p6 = this;
                    break;
                case 14:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        ((C0632o) h6.f5662a).u(i16, unsafe.getLong(obj, j));
                    }
                    p6 = this;
                    break;
                case 15:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        int i20 = unsafe.getInt(obj, j);
                        ((C0632o) h6.f5662a).C(i16, (i20 >> 31) ^ (i20 << 1));
                        p6 = this;
                        break;
                    }
                    p6 = this;
                case 16:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        long j6 = unsafe.getLong(obj, j);
                        ((C0632o) h6.f5662a).E(i16, (j6 >> 63) ^ (j6 << 1));
                    }
                    p6 = this;
                    break;
                case 17:
                    if (p6.o(obj, i14, i13, i15, i7)) {
                        h6.a(i16, unsafe.getObject(obj, j), p6.m(i14));
                    }
                    break;
                case IWLAN_VALUE:
                    i8 = i13;
                    Z.n(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case LTE_CA_VALUE:
                    i8 = i13;
                    Z.r(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case 20:
                    i8 = i13;
                    Z.t(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_21 /* 21 */:
                    i8 = i13;
                    Z.z(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    i8 = i13;
                    Z.s(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i8 = i13;
                    Z.q(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case 24:
                    i8 = i13;
                    Z.p(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case 25:
                    i8 = i13;
                    Z.m(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    i9 = i13;
                    int i21 = iArr[i14];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = Z.f5701a;
                    if (list != null && !list.isEmpty()) {
                        h6.getClass();
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            ((C0632o) h6.f5662a).z(i21, (String) list.get(i22));
                        }
                    }
                    i13 = i9;
                    break;
                case Build.API_LEVELS.API_27 /* 27 */:
                    i9 = i13;
                    int i23 = iArr[i14];
                    List list2 = (List) unsafe.getObject(obj, j);
                    Y m6 = p6.m(i14);
                    Class cls2 = Z.f5701a;
                    if (list2 != null && !list2.isEmpty()) {
                        h6.getClass();
                        for (int i24 = 0; i24 < list2.size(); i24++) {
                            ((C0632o) h6.f5662a).y(i23, (AbstractC0618a) list2.get(i24), m6);
                        }
                    }
                    i13 = i9;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    i9 = i13;
                    int i25 = iArr[i14];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = Z.f5701a;
                    if (list3 != null && !list3.isEmpty()) {
                        h6.getClass();
                        for (int i26 = 0; i26 < list3.size(); i26++) {
                            ((C0632o) h6.f5662a).q(i25, (AbstractC0626i) list3.get(i26));
                        }
                    }
                    i13 = i9;
                    break;
                case Build.API_LEVELS.API_29 /* 29 */:
                    i8 = i13;
                    Z.y(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_30 /* 30 */:
                    i8 = i13;
                    Z.o(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i8 = i13;
                    Z.u(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case 32:
                    i8 = i13;
                    Z.v(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    i8 = i13;
                    Z.w(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    i8 = i13;
                    Z.x(iArr[i14], (List) unsafe.getObject(obj, j), h6, false);
                    i13 = i8;
                    break;
                case Build.API_LEVELS.API_35 /* 35 */:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.n(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.r(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 37:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.t(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 38:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.z(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 39:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.s(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 40:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.q(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 41:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.p(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 42:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.m(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 43:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.y(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 44:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.o(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 45:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.u(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 46:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.v(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 47:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.w(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 48:
                    i10 = i13;
                    z2 = i5 == true ? 1 : 0;
                    Z.x(iArr[i14], (List) unsafe.getObject(obj, j), h6, z2);
                    i13 = i10;
                    break;
                case 49:
                    i10 = i13;
                    int i27 = iArr[i14];
                    List list4 = (List) unsafe.getObject(obj, j);
                    Y m7 = p6.m(i14);
                    Class cls4 = Z.f5701a;
                    if (list4 != null && !list4.isEmpty()) {
                        h6.getClass();
                        for (int i28 = 0; i28 < list4.size(); i28++) {
                            h6.a(i27, list4.get(i28), m7);
                        }
                    }
                    z2 = true;
                    i13 = i10;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = p6.f5675b[(i14 / 3) * i19];
                        p6.f5685m.getClass();
                        I i29 = ((J) obj2).f5666a;
                        C0632o c0632o3 = (C0632o) h6.f5662a;
                        c0632o3.getClass();
                        for (Map.Entry entry : ((K) object2).entrySet()) {
                            c0632o3.B(i16, i19);
                            c0632o3.D(J.a(i29, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0636t.b(c0632o3, i29.f5663a, i5, key);
                            i19 = 2;
                            C0636t.b(c0632o3, i29.f5664b, 2, value);
                            i13 = i13;
                            i5 = 1;
                        }
                    }
                    i9 = i13;
                    i13 = i9;
                    break;
                case 51:
                    if (p6.q(obj, i16, i14)) {
                        double doubleValue = ((Double) l0.f5760c.h(j, obj)).doubleValue();
                        C0632o c0632o4 = (C0632o) h6.f5662a;
                        c0632o4.getClass();
                        c0632o4.u(i16, Double.doubleToRawLongBits(doubleValue));
                    }
                    break;
                case 52:
                    if (p6.q(obj, i16, i14)) {
                        float floatValue = ((Float) l0.f5760c.h(j, obj)).floatValue();
                        C0632o c0632o5 = (C0632o) h6.f5662a;
                        c0632o5.getClass();
                        c0632o5.s(i16, Float.floatToRawIntBits(floatValue));
                    }
                    break;
                case 53:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).E(i16, A(j, obj));
                    }
                    break;
                case 54:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).E(i16, A(j, obj));
                    }
                    break;
                case 55:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).w(i16, z(j, obj));
                    }
                    break;
                case 56:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).u(i16, A(j, obj));
                    }
                    break;
                case 57:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).s(i16, z(j, obj));
                    }
                    break;
                case 58:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).p(i16, ((Boolean) l0.f5760c.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (p6.q(obj, i16, i14)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((C0632o) h6.f5662a).z(i16, (String) object3);
                        } else {
                            ((C0632o) h6.f5662a).q(i16, (AbstractC0626i) object3);
                        }
                    }
                    break;
                case 60:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).y(i16, (AbstractC0618a) unsafe.getObject(obj, j), p6.m(i14));
                    }
                    break;
                case 61:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).q(i16, (AbstractC0626i) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).C(i16, z(j, obj));
                    }
                    break;
                case 63:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).w(i16, z(j, obj));
                    }
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).s(i16, z(j, obj));
                    }
                    break;
                case 65:
                    if (p6.q(obj, i16, i14)) {
                        ((C0632o) h6.f5662a).u(i16, A(j, obj));
                    }
                    break;
                case 66:
                    if (p6.q(obj, i16, i14)) {
                        int z6 = z(j, obj);
                        ((C0632o) h6.f5662a).C(i16, (z6 >> 31) ^ (z6 << 1));
                    }
                    break;
                case 67:
                    if (p6.q(obj, i16, i14)) {
                        long A6 = A(j, obj);
                        ((C0632o) h6.f5662a).E(i16, (A6 << (i5 == true ? 1L : 0L)) ^ (A6 >> 63));
                    }
                    break;
                case 68:
                    if (p6.q(obj, i16, i14)) {
                        h6.a(i16, unsafe.getObject(obj, j), p6.m(i14));
                    }
                    break;
            }
            i14 += 3;
            i11 = i19;
            i12 = 1048575;
        }
        p6.f5684l.getClass();
        ((AbstractC0641y) obj).unknownFields.d(h6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f5674a;
            if (i5 >= iArr.length) {
                Z.k(this.f5684l, obj, obj2);
                return;
            }
            int M5 = M(i5);
            long j = 1048575 & M5;
            int i6 = iArr[i5];
            switch (L(M5)) {
                case 0:
                    if (n(i5, obj2)) {
                        k0 k0Var = l0.f5760c;
                        obj3 = obj;
                        k0Var.l(obj3, j, k0Var.d(j, obj2));
                        H(i5, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i5, obj2)) {
                        k0 k0Var2 = l0.f5760c;
                        k0Var2.m(obj, j, k0Var2.e(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i5, obj2)) {
                        l0.n(obj, j, l0.f5760c.g(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i5, obj2)) {
                        l0.n(obj, j, l0.f5760c.g(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i5, obj2)) {
                        l0.n(obj, j, l0.f5760c.g(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i5, obj2)) {
                        k0 k0Var3 = l0.f5760c;
                        k0Var3.j(obj, j, k0Var3.c(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i5, obj2)) {
                        l0.o(j, obj, l0.f5760c.h(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    t(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i5, obj2)) {
                        l0.o(j, obj, l0.f5760c.h(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i5, obj2)) {
                        l0.n(obj, j, l0.f5760c.g(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i5, obj2)) {
                        l0.m(obj, j, l0.f5760c.f(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i5, obj2)) {
                        l0.n(obj, j, l0.f5760c.g(j, obj2));
                        H(i5, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    t(i5, obj, obj2);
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
                    this.f5683k.getClass();
                    k0 k0Var4 = l0.f5760c;
                    InterfaceC0642z interfaceC0642z = (InterfaceC0642z) k0Var4.h(j, obj);
                    InterfaceC0642z interfaceC0642z2 = (InterfaceC0642z) k0Var4.h(j, obj2);
                    W w3 = (W) interfaceC0642z;
                    int i7 = w3.f5696U;
                    int i8 = ((W) interfaceC0642z2).f5696U;
                    if (i7 > 0 && i8 > 0) {
                        if (!((AbstractC0619b) interfaceC0642z).f5710S) {
                            interfaceC0642z = w3.c(i8 + i7);
                        }
                        ((AbstractC0619b) interfaceC0642z).addAll(interfaceC0642z2);
                    }
                    if (i7 > 0) {
                        interfaceC0642z2 = interfaceC0642z;
                    }
                    l0.o(j, obj, interfaceC0642z2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = Z.f5701a;
                    k0 k0Var5 = l0.f5760c;
                    Object h6 = k0Var5.h(j, obj);
                    Object h7 = k0Var5.h(j, obj2);
                    this.f5685m.getClass();
                    l0.o(j, obj, L.a(h6, h7));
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
                    if (q(obj2, i6, i5)) {
                        l0.o(j, obj, l0.f5760c.h(j, obj2));
                        I(obj, i6, i5);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    u(i5, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (q(obj2, i6, i5)) {
                        l0.o(j, obj, l0.f5760c.h(j, obj2));
                        I(obj, i6, i5);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    u(i5, obj, obj2);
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

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof AbstractC0641y) {
                AbstractC0641y abstractC0641y = (AbstractC0641y) obj;
                abstractC0641y.k(Integer.MAX_VALUE);
                abstractC0641y.memoizedHashCode = 0;
                abstractC0641y.h();
            }
            int[] iArr = this.f5674a;
            int length = iArr.length;
            for (int i5 = 0; i5 < length; i5 += 3) {
                int M5 = M(i5);
                long j = 1048575 & M5;
                int L5 = L(M5);
                if (L5 != 9) {
                    if (L5 != 60 && L5 != 68) {
                        switch (L5) {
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
                                this.f5683k.getClass();
                                AbstractC0619b abstractC0619b = (AbstractC0619b) ((InterfaceC0642z) l0.f5760c.h(j, obj));
                                if (abstractC0619b.f5710S) {
                                    abstractC0619b.f5710S = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = f5673o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f5685m.getClass();
                                    ((K) object).f5668S = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(obj, iArr[i5], i5)) {
                        m(i5).b(f5673o.getObject(obj, j));
                    }
                }
                if (n(i5, obj)) {
                    m(i5).b(f5673o.getObject(obj, j));
                }
            }
            this.f5684l.getClass();
            f0 f0Var = ((AbstractC0641y) obj).unknownFields;
            if (f0Var.f5735e) {
                f0Var.f5735e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean c(Object obj) {
        int i5;
        int i6;
        int i7;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < this.f5681h) {
            int i11 = this.f5680g[i10];
            int[] iArr = this.f5674a;
            int i12 = iArr[i11];
            int M5 = M(i11);
            int i13 = iArr[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i8) {
                if (i14 != 1048575) {
                    i9 = f5673o.getInt(obj, i14);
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
            if ((268435456 & M5) == 0 || o(obj, i6, i5, i7, i15)) {
                int L5 = L(M5);
                if (L5 == 9 || L5 == 17) {
                    if (o(obj, i6, i5, i7, i15)) {
                        if (!m(i6).c(l0.f5760c.h(M5 & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i10++;
                    i8 = i5;
                    i9 = i7;
                } else {
                    if (L5 != 27) {
                        if (L5 == 60 || L5 == 68) {
                            if (q(obj, i12, i6)) {
                                if (!m(i6).c(l0.f5760c.h(M5 & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i10++;
                            i8 = i5;
                            i9 = i7;
                        } else if (L5 != 49) {
                            if (L5 != 50) {
                                continue;
                            } else {
                                Object h6 = l0.f5760c.h(M5 & 1048575, obj);
                                this.f5685m.getClass();
                                K k6 = (K) h6;
                                if (k6.isEmpty()) {
                                    continue;
                                } else {
                                    if (((J) this.f5675b[(i6 / 3) * 2]).f5666a.f5664b.f5791S != u0.MESSAGE) {
                                        continue;
                                    } else {
                                        Y y6 = null;
                                        for (Object obj2 : k6.values()) {
                                            if (y6 == null) {
                                                y6 = V.f5691c.a(obj2.getClass());
                                            }
                                            if (!y6.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i10++;
                            i8 = i5;
                            i9 = i7;
                        }
                    }
                    List list = (List) l0.f5760c.h(M5 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        Y m6 = m(i6);
                        for (int i17 = 0; i17 < list.size(); i17++) {
                            if (m6.c(list.get(i17))) {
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

    @Override // androidx.datastore.preferences.protobuf.Y
    public final AbstractC0641y d() {
        this.j.getClass();
        return this.f5678e.i();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void e(Object obj, H h6) {
        h6.getClass();
        N(obj, h6);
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
    @Override // androidx.datastore.preferences.protobuf.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(androidx.datastore.preferences.protobuf.AbstractC0641y r12) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.f(androidx.datastore.preferences.protobuf.y):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.Z.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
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
    
        if (androidx.datastore.preferences.protobuf.Z.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.Z.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.Z.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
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
    
        if (androidx.datastore.preferences.protobuf.Z.l(r9.h(r7, r12), r9.h(r7, r13)) != false) goto L105;
     */
    @Override // androidx.datastore.preferences.protobuf.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(androidx.datastore.preferences.protobuf.AbstractC0641y r12, androidx.datastore.preferences.protobuf.AbstractC0641y r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.g(androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.y):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void h(Object obj, C0630m c0630m, C0634q c0634q) {
        c0634q.getClass();
        if (p(obj)) {
            r(this.f5684l, obj, c0630m, c0634q);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final int i(AbstractC0641y abstractC0641y) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int k6;
        int i10;
        int k7;
        int i11;
        int i12;
        int g2;
        int i13;
        int size;
        int i14;
        int i15;
        int i16;
        int size2;
        int i17;
        int j;
        int i18;
        int i19;
        int i20;
        int i21;
        int k8;
        int i22;
        int k9;
        int i23;
        int j6;
        P p6 = this;
        AbstractC0641y abstractC0641y2 = abstractC0641y;
        int i24 = 1;
        Unsafe unsafe = f5673o;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1048575;
        while (true) {
            int[] iArr = p6.f5674a;
            if (i25 >= iArr.length) {
                p6.f5684l.getClass();
                return abstractC0641y2.unknownFields.b() + i27;
            }
            int M5 = p6.M(i25);
            int L5 = L(M5);
            int i29 = iArr[i25];
            int i30 = iArr[i25 + 2];
            int i31 = i30 & 1048575;
            if (L5 <= 17) {
                if (i31 != i28) {
                    i26 = i31 == 1048575 ? 0 : unsafe.getInt(abstractC0641y2, i31);
                    i28 = i31;
                }
                i5 = i24 << (i30 >>> 20);
            } else {
                i5 = 0;
            }
            long j7 = M5 & 1048575;
            if (L5 >= EnumC0637u.f5793T.f5797S) {
                int i32 = EnumC0637u.f5794U.f5797S;
            }
            switch (L5) {
                case 0:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i7 = C0632o.i(i29) + 8;
                        i27 += i7;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i8 = C0632o.i(i29);
                        i12 = i8 + 4;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 2:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        long j8 = unsafe.getLong(abstractC0641y2, j7);
                        i9 = C0632o.i(i29);
                        k6 = C0632o.k(j8);
                        i27 += k6 + i9;
                    }
                    p6 = this;
                    break;
                case 3:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        long j9 = unsafe.getLong(abstractC0641y2, j7);
                        i9 = C0632o.i(i29);
                        k6 = C0632o.k(j9);
                        i27 += k6 + i9;
                    }
                    p6 = this;
                    break;
                case 4:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        int i33 = unsafe.getInt(abstractC0641y2, j7);
                        i10 = C0632o.i(i29);
                        k7 = C0632o.k(i33);
                        g2 = k7 + i10;
                        i27 += g2;
                    }
                    p6 = this;
                    break;
                case 5:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i11 = C0632o.i(i29);
                        i12 = i11 + 8;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 6:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i8 = C0632o.i(i29);
                        i12 = i8 + 4;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 7:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i12 = C0632o.i(i29) + 1;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 8:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        Object object = unsafe.getObject(abstractC0641y2, j7);
                        i27 = (object instanceof AbstractC0626i ? C0632o.g(i29, (AbstractC0626i) object) : C0632o.h((String) object) + C0632o.i(i29)) + i27;
                    }
                    p6 = this;
                    break;
                case 9:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        Object object2 = unsafe.getObject(abstractC0641y2, j7);
                        Y m6 = p6.m(i25);
                        Class cls = Z.f5701a;
                        int i34 = C0632o.i(i29);
                        int a3 = ((AbstractC0618a) object2).a(m6);
                        i27 += C0632o.j(a3) + a3 + i34;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        g2 = C0632o.g(i29, (AbstractC0626i) unsafe.getObject(abstractC0641y2, j7));
                        i27 += g2;
                    }
                    p6 = this;
                    break;
                case 11:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        int i35 = unsafe.getInt(abstractC0641y2, j7);
                        i10 = C0632o.i(i29);
                        k7 = C0632o.j(i35);
                        g2 = k7 + i10;
                        i27 += g2;
                    }
                    p6 = this;
                    break;
                case 12:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        int i36 = unsafe.getInt(abstractC0641y2, j7);
                        i10 = C0632o.i(i29);
                        k7 = C0632o.k(i36);
                        g2 = k7 + i10;
                        i27 += g2;
                    }
                    p6 = this;
                    break;
                case 13:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i8 = C0632o.i(i29);
                        i12 = i8 + 4;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 14:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i11 = C0632o.i(i29);
                        i12 = i11 + 8;
                        i27 += i12;
                    }
                    p6 = this;
                    abstractC0641y2 = abstractC0641y;
                    break;
                case 15:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        int i37 = unsafe.getInt(abstractC0641y2, j7);
                        i10 = C0632o.i(i29);
                        k7 = C0632o.j((i37 >> 31) ^ (i37 << 1));
                        g2 = k7 + i10;
                        i27 += g2;
                    }
                    p6 = this;
                    break;
                case 16:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        long j10 = unsafe.getLong(abstractC0641y2, j7);
                        i9 = C0632o.i(i29);
                        k6 = C0632o.k((j10 >> 63) ^ (j10 << i6));
                        i27 += k6 + i9;
                    }
                    p6 = this;
                    break;
                case 17:
                    i6 = i24;
                    if (p6.o(abstractC0641y2, i25, i28, i26, i5)) {
                        i7 = ((AbstractC0618a) unsafe.getObject(abstractC0641y2, j7)).a(p6.m(i25)) + (C0632o.i(i29) * 2);
                        i27 += i7;
                        break;
                    } else {
                        break;
                    }
                case IWLAN_VALUE:
                    i6 = i24;
                    i7 = Z.c((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case LTE_CA_VALUE:
                    i6 = i24;
                    i7 = Z.b((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case 20:
                    i6 = i24;
                    List list = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls2 = Z.f5701a;
                    if (list.size() != 0) {
                        i13 = (C0632o.i(i29) * list.size()) + Z.e(list);
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_21 /* 21 */:
                    i6 = i24;
                    List list2 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls3 = Z.f5701a;
                    size = list2.size();
                    if (size != 0) {
                        i14 = Z.i(list2);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_22 /* 22 */:
                    i6 = i24;
                    List list3 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls4 = Z.f5701a;
                    size = list3.size();
                    if (size != 0) {
                        i14 = Z.d(list3);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_23 /* 23 */:
                    i6 = i24;
                    i7 = Z.c((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case 24:
                    i6 = i24;
                    i7 = Z.b((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case 25:
                    i6 = i24;
                    List list4 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls5 = Z.f5701a;
                    int size3 = list4.size();
                    i27 += size3 == 0 ? 0 : (C0632o.i(i29) + 1) * size3;
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    i6 = i24;
                    List list5 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls6 = Z.f5701a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        i13 = C0632o.i(i29) * size4;
                        for (int i38 = 0; i38 < size4; i38++) {
                            Object obj = list5.get(i38);
                            if (obj instanceof AbstractC0626i) {
                                int size5 = ((AbstractC0626i) obj).size();
                                i13 = C0632o.j(size5) + size5 + i13;
                            } else {
                                i13 = C0632o.h((String) obj) + i13;
                            }
                        }
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_27 /* 27 */:
                    i6 = i24;
                    List list6 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Y m7 = p6.m(i25);
                    Class cls7 = Z.f5701a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        i16 = 0;
                    } else {
                        i16 = C0632o.i(i29) * size6;
                        for (int i39 = 0; i39 < size6; i39++) {
                            int a6 = ((AbstractC0618a) list6.get(i39)).a(m7);
                            i16 += C0632o.j(a6) + a6;
                        }
                    }
                    i27 += i16;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                    i6 = i24;
                    List list7 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls8 = Z.f5701a;
                    int size7 = list7.size();
                    if (size7 != 0) {
                        i13 = C0632o.i(i29) * size7;
                        for (int i40 = 0; i40 < list7.size(); i40++) {
                            int size8 = ((AbstractC0626i) list7.get(i40)).size();
                            i13 += C0632o.j(size8) + size8;
                        }
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_29 /* 29 */:
                    i6 = i24;
                    List list8 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls9 = Z.f5701a;
                    size = list8.size();
                    if (size != 0) {
                        i14 = Z.h(list8);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_30 /* 30 */:
                    i6 = i24;
                    List list9 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls10 = Z.f5701a;
                    size = list9.size();
                    if (size != 0) {
                        i14 = Z.a(list9);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_31 /* 31 */:
                    i6 = i24;
                    i7 = Z.b((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case 32:
                    i6 = i24;
                    i7 = Z.c((List) unsafe.getObject(abstractC0641y2, j7), i29);
                    i27 += i7;
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    i6 = i24;
                    List list10 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls11 = Z.f5701a;
                    size = list10.size();
                    if (size != 0) {
                        i14 = Z.f(list10);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_34 /* 34 */:
                    i6 = i24;
                    List list11 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls12 = Z.f5701a;
                    size = list11.size();
                    if (size != 0) {
                        i14 = Z.g(list11);
                        i15 = C0632o.i(i29);
                        i13 = (i15 * size) + i14;
                        i27 += i13;
                        break;
                    }
                    i13 = 0;
                    i27 += i13;
                case Build.API_LEVELS.API_35 /* 35 */:
                    i6 = i24;
                    List list12 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls13 = Z.f5701a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case Build.API_LEVELS.API_36 /* 36 */:
                    i6 = i24;
                    List list13 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls14 = Z.f5701a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i6 = i24;
                    size2 = Z.e((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i6 = i24;
                    size2 = Z.i((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i6 = i24;
                    size2 = Z.d((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i6 = i24;
                    List list14 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls15 = Z.f5701a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i6 = i24;
                    List list15 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls16 = Z.f5701a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i6 = i24;
                    List list16 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls17 = Z.f5701a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i6 = i24;
                    size2 = Z.h((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i6 = i24;
                    size2 = Z.a((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i6 = i24;
                    List list17 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls18 = Z.f5701a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i6 = i24;
                    List list18 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Class cls19 = Z.f5701a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i6 = i24;
                    size2 = Z.f((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i6 = i24;
                    size2 = Z.g((List) unsafe.getObject(abstractC0641y2, j7));
                    if (size2 > 0) {
                        i17 = C0632o.i(i29);
                        j = C0632o.j(size2);
                        i27 += j + i17 + size2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    i6 = i24;
                    List list19 = (List) unsafe.getObject(abstractC0641y2, j7);
                    Y m8 = p6.m(i25);
                    Class cls20 = Z.f5701a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        i18 = 0;
                    } else {
                        i18 = 0;
                        for (int i41 = 0; i41 < size9; i41++) {
                            i18 += ((AbstractC0618a) list19.get(i41)).a(m8) + (C0632o.i(i29) * 2);
                        }
                    }
                    i27 += i18;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC0641y2, j7);
                    Object obj2 = p6.f5675b[(i25 / 3) * 2];
                    p6.f5685m.getClass();
                    K k10 = (K) object3;
                    J j11 = (J) obj2;
                    if (k10.isEmpty()) {
                        i16 = 0;
                    } else {
                        i16 = 0;
                        for (Map.Entry entry : k10.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            j11.getClass();
                            int i42 = C0632o.i(i29);
                            int i43 = i24;
                            int a7 = J.a(j11.f5666a, key, value);
                            i16 += C0632o.j(a7) + a7 + i42;
                            i24 = i43;
                        }
                    }
                    i6 = i24;
                    i27 += i16;
                    break;
                case 51:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i19 = C0632o.i(i29);
                        i23 = i19 + 8;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 52:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i20 = C0632o.i(i29);
                        i23 = i20 + 4;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 53:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        long A6 = A(j7, abstractC0641y2);
                        i21 = C0632o.i(i29);
                        k8 = C0632o.k(A6);
                        j6 = k8 + i21;
                        i27 += j6;
                    }
                    i6 = i24;
                    break;
                case 54:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        long A7 = A(j7, abstractC0641y2);
                        i21 = C0632o.i(i29);
                        k8 = C0632o.k(A7);
                        j6 = k8 + i21;
                        i27 += j6;
                    }
                    i6 = i24;
                    break;
                case 55:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        int z2 = z(j7, abstractC0641y2);
                        i22 = C0632o.i(i29);
                        k9 = C0632o.k(z2);
                        i23 = k9 + i22;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 56:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i19 = C0632o.i(i29);
                        i23 = i19 + 8;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 57:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i20 = C0632o.i(i29);
                        i23 = i20 + 4;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 58:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i23 = C0632o.i(i29) + i24;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 59:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        Object object4 = unsafe.getObject(abstractC0641y2, j7);
                        i27 = (object4 instanceof AbstractC0626i ? C0632o.g(i29, (AbstractC0626i) object4) : C0632o.h((String) object4) + C0632o.i(i29)) + i27;
                    }
                    i6 = i24;
                    break;
                case 60:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        Object object5 = unsafe.getObject(abstractC0641y2, j7);
                        Y m9 = p6.m(i25);
                        Class cls21 = Z.f5701a;
                        int i44 = C0632o.i(i29);
                        int a8 = ((AbstractC0618a) object5).a(m9);
                        j6 = C0632o.j(a8) + a8 + i44;
                        i27 += j6;
                    }
                    i6 = i24;
                    break;
                case 61:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i23 = C0632o.g(i29, (AbstractC0626i) unsafe.getObject(abstractC0641y2, j7));
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 62:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        int z6 = z(j7, abstractC0641y2);
                        i22 = C0632o.i(i29);
                        k9 = C0632o.j(z6);
                        i23 = k9 + i22;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 63:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        int z7 = z(j7, abstractC0641y2);
                        i22 = C0632o.i(i29);
                        k9 = C0632o.k(z7);
                        i23 = k9 + i22;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case UserMetadata.MAX_ATTRIBUTES /* 64 */:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i20 = C0632o.i(i29);
                        i23 = i20 + 4;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 65:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i19 = C0632o.i(i29);
                        i23 = i19 + 8;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 66:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        int z8 = z(j7, abstractC0641y2);
                        i22 = C0632o.i(i29);
                        k9 = C0632o.j((z8 >> 31) ^ (z8 << 1));
                        i23 = k9 + i22;
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                case 67:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        long A8 = A(j7, abstractC0641y2);
                        i21 = C0632o.i(i29);
                        k8 = C0632o.k((A8 << i24) ^ (A8 >> 63));
                        j6 = k8 + i21;
                        i27 += j6;
                    }
                    i6 = i24;
                    break;
                case 68:
                    if (p6.q(abstractC0641y2, i29, i25)) {
                        i23 = ((AbstractC0618a) unsafe.getObject(abstractC0641y2, j7)).a(p6.m(i25)) + (C0632o.i(i29) * 2);
                        i27 += i23;
                    }
                    i6 = i24;
                    break;
                default:
                    i6 = i24;
                    break;
            }
            i25 += 3;
            i24 = i6;
        }
    }

    public final boolean j(AbstractC0641y abstractC0641y, AbstractC0641y abstractC0641y2, int i5) {
        return n(i5, abstractC0641y) == n(i5, abstractC0641y2);
    }

    public final void k(int i5, Object obj, Object obj2) {
        int i6 = this.f5674a[i5];
        if (l0.f5760c.h(M(i5) & 1048575, obj) == null) {
            return;
        }
        l(i5);
    }

    public final void l(int i5) {
        if (this.f5675b[((i5 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Y m(int i5) {
        int i6 = (i5 / 3) * 2;
        Object[] objArr = this.f5675b;
        Y y6 = (Y) objArr[i6];
        if (y6 != null) {
            return y6;
        }
        Y a3 = V.f5691c.a((Class) objArr[i6 + 1]);
        objArr[i6] = a3;
        return a3;
    }

    public final boolean n(int i5, Object obj) {
        int i6 = this.f5674a[i5 + 2];
        long j = i6 & 1048575;
        if (j == 1048575) {
            int M5 = M(i5);
            long j6 = M5 & 1048575;
            switch (L(M5)) {
                case 0:
                    if (Double.doubleToRawLongBits(l0.f5760c.d(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(l0.f5760c.e(j6, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (l0.f5760c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (l0.f5760c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (l0.f5760c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return l0.f5760c.c(j6, obj);
                case 8:
                    Object h6 = l0.f5760c.h(j6, obj);
                    if (h6 instanceof String) {
                        return !((String) h6).isEmpty();
                    }
                    if (h6 instanceof AbstractC0626i) {
                        return !AbstractC0626i.f5737T.equals(h6);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (l0.f5760c.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC0626i.f5737T.equals(l0.f5760c.h(j6, obj));
                case 11:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (l0.f5760c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (l0.f5760c.f(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (l0.f5760c.g(j6, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (l0.f5760c.h(j6, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i6 >>> 20)) & l0.f5760c.f(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean o(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? n(i5, obj) : (i7 & i8) != 0;
    }

    public final boolean q(Object obj, int i5, int i6) {
        return l0.f5760c.f((long) (this.f5674a[i6 + 2] & 1048575), obj) == i5;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void r(androidx.datastore.preferences.protobuf.g0 r19, java.lang.Object r20, androidx.datastore.preferences.protobuf.C0630m r21, androidx.datastore.preferences.protobuf.C0634q r22) {
        /*
            Method dump skipped, instructions count: 1802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.r(androidx.datastore.preferences.protobuf.g0, java.lang.Object, androidx.datastore.preferences.protobuf.m, androidx.datastore.preferences.protobuf.q):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        r0.d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C0634q r12, androidx.datastore.preferences.protobuf.C0630m r13) {
        /*
            r8 = this;
            int r10 = r8.M(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.k0 r10 = androidx.datastore.preferences.protobuf.l0.f5760c
            java.lang.Object r10 = r10.h(r0, r9)
            androidx.datastore.preferences.protobuf.L r2 = r8.f5685m
            if (r10 != 0) goto L20
            r2.getClass()
            androidx.datastore.preferences.protobuf.K r10 = androidx.datastore.preferences.protobuf.K.f5667T
            androidx.datastore.preferences.protobuf.K r10 = r10.e()
            androidx.datastore.preferences.protobuf.l0.o(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.K r3 = (androidx.datastore.preferences.protobuf.K) r3
            boolean r3 = r3.f5668S
            if (r3 != 0) goto L37
            androidx.datastore.preferences.protobuf.K r3 = androidx.datastore.preferences.protobuf.K.f5667T
            androidx.datastore.preferences.protobuf.K r3 = r3.e()
            androidx.datastore.preferences.protobuf.L.a(r3, r10)
            androidx.datastore.preferences.protobuf.l0.o(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            androidx.datastore.preferences.protobuf.K r10 = (androidx.datastore.preferences.protobuf.K) r10
            androidx.datastore.preferences.protobuf.J r11 = (androidx.datastore.preferences.protobuf.J) r11
            androidx.datastore.preferences.protobuf.I r9 = r11.f5666a
            r11 = 2
            r13.S(r11)
            java.lang.Object r0 = r13.f5769e
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.AbstractC0629l) r0
            int r1 = r0.v()
            int r1 = r0.e(r1)
            java.lang.String r2 = ""
            F0.i r3 = r9.f5665c
            r4 = r3
        L55:
            int r5 = r13.b()     // Catch: java.lang.Throwable -> L79
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9b
            boolean r6 = r0.c()     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L65
            goto L9b
        L65:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L7b
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            if (r5 == 0) goto L73
            goto L55
        L73:
            androidx.datastore.preferences.protobuf.C r5 = new androidx.datastore.preferences.protobuf.C     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            throw r5     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
        L79:
            r9 = move-exception
            goto La2
        L7b:
            androidx.datastore.preferences.protobuf.r0 r5 = r9.f5664b     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            java.lang.Object r4 = r13.r(r5, r6, r12)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            goto L55
        L86:
            androidx.datastore.preferences.protobuf.p0 r5 = r9.f5663a     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            r6 = 0
            java.lang.Object r2 = r13.r(r5, r6, r6)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.B -> L8e
            goto L55
        L8e:
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L95
            goto L55
        L95:
            androidx.datastore.preferences.protobuf.C r9 = new androidx.datastore.preferences.protobuf.C     // Catch: java.lang.Throwable -> L79
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L79
            throw r9     // Catch: java.lang.Throwable -> L79
        L9b:
            r10.put(r2, r4)     // Catch: java.lang.Throwable -> L79
            r0.d(r1)
            return
        La2:
            r0.d(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.P.s(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.q, androidx.datastore.preferences.protobuf.m):void");
    }

    public final void t(int i5, Object obj, Object obj2) {
        if (n(i5, obj2)) {
            long M5 = M(i5) & 1048575;
            Unsafe unsafe = f5673o;
            Object object = unsafe.getObject(obj2, M5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f5674a[i5] + " is present but null: " + obj2);
            }
            Y m6 = m(i5);
            if (!n(i5, obj)) {
                if (p(object)) {
                    AbstractC0641y d4 = m6.d();
                    m6.a(d4, object);
                    unsafe.putObject(obj, M5, d4);
                } else {
                    unsafe.putObject(obj, M5, object);
                }
                H(i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, M5);
            if (!p(object2)) {
                AbstractC0641y d6 = m6.d();
                m6.a(d6, object2);
                unsafe.putObject(obj, M5, d6);
                object2 = d6;
            }
            m6.a(object2, object);
        }
    }

    public final void u(int i5, Object obj, Object obj2) {
        int[] iArr = this.f5674a;
        int i6 = iArr[i5];
        if (q(obj2, i6, i5)) {
            long M5 = M(i5) & 1048575;
            Unsafe unsafe = f5673o;
            Object object = unsafe.getObject(obj2, M5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2);
            }
            Y m6 = m(i5);
            if (!q(obj, i6, i5)) {
                if (p(object)) {
                    AbstractC0641y d4 = m6.d();
                    m6.a(d4, object);
                    unsafe.putObject(obj, M5, d4);
                } else {
                    unsafe.putObject(obj, M5, object);
                }
                I(obj, i6, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, M5);
            if (!p(object2)) {
                AbstractC0641y d6 = m6.d();
                m6.a(d6, object2);
                unsafe.putObject(obj, M5, d6);
                object2 = d6;
            }
            m6.a(object2, object);
        }
    }

    public final Object v(int i5, Object obj) {
        Y m6 = m(i5);
        long M5 = M(i5) & 1048575;
        if (!n(i5, obj)) {
            return m6.d();
        }
        Object object = f5673o.getObject(obj, M5);
        if (p(object)) {
            return object;
        }
        AbstractC0641y d4 = m6.d();
        if (object != null) {
            m6.a(d4, object);
        }
        return d4;
    }

    public final Object w(Object obj, int i5, int i6) {
        Y m6 = m(i6);
        if (!q(obj, i5, i6)) {
            return m6.d();
        }
        Object object = f5673o.getObject(obj, M(i6) & 1048575);
        if (p(object)) {
            return object;
        }
        AbstractC0641y d4 = m6.d();
        if (object != null) {
            m6.a(d4, object);
        }
        return d4;
    }
}
