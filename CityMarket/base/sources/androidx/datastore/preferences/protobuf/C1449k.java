package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1449k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1448j f14768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14771d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$a */
    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14772a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f14772a = iArr;
            try {
                iArr[WireFormat$FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14772a[WireFormat$FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14772a[WireFormat$FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14772a[WireFormat$FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14772a[WireFormat$FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14772a[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14772a[WireFormat$FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14772a[WireFormat$FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14772a[WireFormat$FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14772a[WireFormat$FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14772a[WireFormat$FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14772a[WireFormat$FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14772a[WireFormat$FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14772a[WireFormat$FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14772a[WireFormat$FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14772a[WireFormat$FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14772a[WireFormat$FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C1449k(AbstractC1448j abstractC1448j) {
        C1463z.a(abstractC1448j, "input");
        this.f14768a = abstractC1448j;
        abstractC1448j.f14747d = this;
    }

    public static void A(int i10) throws A {
        if ((i10 & 3) != 0) {
            throw new A("Failed to parse the message.");
        }
    }

    public static void B(int i10) throws A {
        if ((i10 & 7) != 0) {
            throw new A("Failed to parse the message.");
        }
    }

    public static C1449k a(AbstractC1448j abstractC1448j) {
        C1449k c1449k = abstractC1448j.f14747d;
        return c1449k != null ? c1449k : new C1449k(abstractC1448j);
    }

    public final int b() {
        int i10 = this.f14771d;
        if (i10 != 0) {
            this.f14769b = i10;
            this.f14771d = 0;
        } else {
            this.f14769b = this.f14768a.v();
        }
        int i11 = this.f14769b;
        if (i11 == 0 || i11 == this.f14770c) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    public final <T> void c(T t10, f0<T> f0Var, C1455q c1455q) {
        int i10 = this.f14770c;
        this.f14770c = ((this.f14769b >>> 3) << 3) | 4;
        try {
            f0Var.i(t10, this, c1455q);
            if (this.f14769b != this.f14770c) {
                throw new A("Failed to parse the message.");
            }
            this.f14770c = i10;
        } catch (Throwable th) {
            this.f14770c = i10;
            throw th;
        }
    }

    public final <T> void d(T t10, f0<T> f0Var, C1455q c1455q) throws A {
        AbstractC1448j abstractC1448j = this.f14768a;
        int iW = abstractC1448j.w();
        if (abstractC1448j.f14744a >= abstractC1448j.f14745b) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iF = abstractC1448j.f(iW);
        abstractC1448j.f14744a++;
        f0Var.i(t10, this, c1455q);
        abstractC1448j.a(0);
        abstractC1448j.f14744a--;
        abstractC1448j.e(iF);
    }

    public final void e(List<Boolean> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1444f;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC1448j.g()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Boolean.valueOf(abstractC1448j.g()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        C1444f c1444f = (C1444f) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                c1444f.c(abstractC1448j.g());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            c1444f.c(abstractC1448j.g());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final AbstractC1447i f() throws A.a {
        y(2);
        return this.f14768a.h();
    }

    public final void g(List<AbstractC1447i> list) throws A.a {
        int iV;
        if ((this.f14769b & 7) != 2) {
            throw A.b();
        }
        do {
            list.add(f());
            AbstractC1448j abstractC1448j = this.f14768a;
            if (abstractC1448j.c()) {
                return;
            } else {
                iV = abstractC1448j.v();
            }
        } while (iV == this.f14769b);
        this.f14771d = iV;
    }

    public final void h(List<Double> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1452n;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC1448j.i()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iW = abstractC1448j.w();
            B(iW);
            int iB = abstractC1448j.b() + iW;
            do {
                list.add(Double.valueOf(abstractC1448j.i()));
            } while (abstractC1448j.b() < iB);
            return;
        }
        C1452n c1452n = (C1452n) list;
        int i11 = this.f14769b & 7;
        if (i11 == 1) {
            do {
                c1452n.c(abstractC1448j.i());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iW2 = abstractC1448j.w();
        B(iW2);
        int iB2 = abstractC1448j.b() + iW2;
        do {
            c1452n.c(abstractC1448j.i());
        } while (abstractC1448j.b() < iB2);
    }

    public final void i(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1448j.j()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Integer.valueOf(abstractC1448j.j()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                c1462y.c(abstractC1448j.j());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            c1462y.c(abstractC1448j.j());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final Object j(WireFormat$FieldType wireFormat$FieldType, Class<?> cls, C1455q c1455q) throws A.a {
        int i10 = a.f14772a[wireFormat$FieldType.ordinal()];
        AbstractC1448j abstractC1448j = this.f14768a;
        switch (i10) {
            case 1:
                y(0);
                return Boolean.valueOf(abstractC1448j.g());
            case 2:
                return f();
            case 3:
                y(1);
                return Double.valueOf(abstractC1448j.i());
            case 4:
                y(0);
                return Integer.valueOf(abstractC1448j.j());
            case 5:
                y(5);
                return Integer.valueOf(abstractC1448j.k());
            case 6:
                y(1);
                return Long.valueOf(abstractC1448j.l());
            case 7:
                y(5);
                return Float.valueOf(abstractC1448j.m());
            case 8:
                y(0);
                return Integer.valueOf(abstractC1448j.n());
            case 9:
                y(0);
                return Long.valueOf(abstractC1448j.o());
            case 10:
                return p(cls, c1455q);
            case 11:
                y(5);
                return Integer.valueOf(abstractC1448j.p());
            case 12:
                y(1);
                return Long.valueOf(abstractC1448j.q());
            case 13:
                y(0);
                return Integer.valueOf(abstractC1448j.r());
            case 14:
                y(0);
                return Long.valueOf(abstractC1448j.s());
            case 15:
                y(2);
                return abstractC1448j.u();
            case 16:
                y(0);
                return Integer.valueOf(abstractC1448j.w());
            case 17:
                y(0);
                return Long.valueOf(abstractC1448j.x());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void k(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 2) {
                int iW = abstractC1448j.w();
                A(iW);
                int iB = abstractC1448j.b() + iW;
                do {
                    list.add(Integer.valueOf(abstractC1448j.k()));
                } while (abstractC1448j.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw A.b();
            }
            do {
                list.add(Integer.valueOf(abstractC1448j.k()));
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV = abstractC1448j.v();
                }
            } while (iV == this.f14769b);
            this.f14771d = iV;
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 2) {
            int iW2 = abstractC1448j.w();
            A(iW2);
            int iB2 = abstractC1448j.b() + iW2;
            do {
                c1462y.c(abstractC1448j.k());
            } while (abstractC1448j.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw A.b();
        }
        do {
            c1462y.c(abstractC1448j.k());
            if (abstractC1448j.c()) {
                return;
            } else {
                iV2 = abstractC1448j.v();
            }
        } while (iV2 == this.f14769b);
        this.f14771d = iV2;
    }

    public final void l(List<Long> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof H;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1448j.l()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iW = abstractC1448j.w();
            B(iW);
            int iB = abstractC1448j.b() + iW;
            do {
                list.add(Long.valueOf(abstractC1448j.l()));
            } while (abstractC1448j.b() < iB);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f14769b & 7;
        if (i11 == 1) {
            do {
                h10.c(abstractC1448j.l());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iW2 = abstractC1448j.w();
        B(iW2);
        int iB2 = abstractC1448j.b() + iW2;
        do {
            h10.c(abstractC1448j.l());
        } while (abstractC1448j.b() < iB2);
    }

    public final void m(List<Float> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1460w;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 2) {
                int iW = abstractC1448j.w();
                A(iW);
                int iB = abstractC1448j.b() + iW;
                do {
                    list.add(Float.valueOf(abstractC1448j.m()));
                } while (abstractC1448j.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw A.b();
            }
            do {
                list.add(Float.valueOf(abstractC1448j.m()));
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV = abstractC1448j.v();
                }
            } while (iV == this.f14769b);
            this.f14771d = iV;
            return;
        }
        C1460w c1460w = (C1460w) list;
        int i11 = this.f14769b & 7;
        if (i11 == 2) {
            int iW2 = abstractC1448j.w();
            A(iW2);
            int iB2 = abstractC1448j.b() + iW2;
            do {
                c1460w.c(abstractC1448j.m());
            } while (abstractC1448j.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw A.b();
        }
        do {
            c1460w.c(abstractC1448j.m());
            if (abstractC1448j.c()) {
                return;
            } else {
                iV2 = abstractC1448j.v();
            }
        } while (iV2 == this.f14769b);
        this.f14771d = iV2;
    }

    public final void n(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1448j.n()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Integer.valueOf(abstractC1448j.n()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                c1462y.c(abstractC1448j.n());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            c1462y.c(abstractC1448j.n());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final void o(List<Long> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof H;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1448j.o()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Long.valueOf(abstractC1448j.o()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC1448j.o());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            h10.c(abstractC1448j.o());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final <T> T p(Class<T> cls, C1455q c1455q) throws A {
        y(2);
        f0<T> f0VarA = c0.f14696c.a(cls);
        T tB = f0VarA.b();
        d(tB, f0VarA, c1455q);
        f0VarA.c(tB);
        return tB;
    }

    public final void q(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 2) {
                int iW = abstractC1448j.w();
                A(iW);
                int iB = abstractC1448j.b() + iW;
                do {
                    list.add(Integer.valueOf(abstractC1448j.p()));
                } while (abstractC1448j.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw A.b();
            }
            do {
                list.add(Integer.valueOf(abstractC1448j.p()));
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV = abstractC1448j.v();
                }
            } while (iV == this.f14769b);
            this.f14771d = iV;
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 2) {
            int iW2 = abstractC1448j.w();
            A(iW2);
            int iB2 = abstractC1448j.b() + iW2;
            do {
                c1462y.c(abstractC1448j.p());
            } while (abstractC1448j.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw A.b();
        }
        do {
            c1462y.c(abstractC1448j.p());
            if (abstractC1448j.c()) {
                return;
            } else {
                iV2 = abstractC1448j.v();
            }
        } while (iV2 == this.f14769b);
        this.f14771d = iV2;
    }

    public final void r(List<Long> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof H;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1448j.q()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iW = abstractC1448j.w();
            B(iW);
            int iB = abstractC1448j.b() + iW;
            do {
                list.add(Long.valueOf(abstractC1448j.q()));
            } while (abstractC1448j.b() < iB);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f14769b & 7;
        if (i11 == 1) {
            do {
                h10.c(abstractC1448j.q());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iW2 = abstractC1448j.w();
        B(iW2);
        int iB2 = abstractC1448j.b() + iW2;
        do {
            h10.c(abstractC1448j.q());
        } while (abstractC1448j.b() < iB2);
    }

    public final void s(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1448j.r()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Integer.valueOf(abstractC1448j.r()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                c1462y.c(abstractC1448j.r());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            c1462y.c(abstractC1448j.r());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final void t(List<Long> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof H;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1448j.s()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Long.valueOf(abstractC1448j.s()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC1448j.s());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            h10.c(abstractC1448j.s());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final void u(List<String> list, boolean z10) throws A.a {
        String strT;
        int iV;
        int iV2;
        if ((this.f14769b & 7) != 2) {
            throw A.b();
        }
        boolean z11 = list instanceof D;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (z11 && !z10) {
            D d10 = (D) list;
            do {
                f();
                d10.n();
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        do {
            if (z10) {
                y(2);
                strT = abstractC1448j.u();
            } else {
                y(2);
                strT = abstractC1448j.t();
            }
            list.add(strT);
            if (abstractC1448j.c()) {
                return;
            } else {
                iV = abstractC1448j.v();
            }
        } while (iV == this.f14769b);
        this.f14771d = iV;
    }

    public final void v(List<Integer> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof C1462y;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1448j.w()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Integer.valueOf(abstractC1448j.w()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        C1462y c1462y = (C1462y) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                c1462y.c(abstractC1448j.w());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            c1462y.c(abstractC1448j.w());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final void w(List<Long> list) throws A {
        int iV;
        int iV2;
        boolean z10 = list instanceof H;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (!z10) {
            int i10 = this.f14769b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1448j.x()));
                    if (abstractC1448j.c()) {
                        return;
                    } else {
                        iV = abstractC1448j.v();
                    }
                } while (iV == this.f14769b);
                this.f14771d = iV;
                return;
            }
            if (i10 != 2) {
                throw A.b();
            }
            int iB = abstractC1448j.b() + abstractC1448j.w();
            do {
                list.add(Long.valueOf(abstractC1448j.x()));
            } while (abstractC1448j.b() < iB);
            x(iB);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f14769b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC1448j.x());
                if (abstractC1448j.c()) {
                    return;
                } else {
                    iV2 = abstractC1448j.v();
                }
            } while (iV2 == this.f14769b);
            this.f14771d = iV2;
            return;
        }
        if (i11 != 2) {
            throw A.b();
        }
        int iB2 = abstractC1448j.b() + abstractC1448j.w();
        do {
            h10.c(abstractC1448j.x());
        } while (abstractC1448j.b() < iB2);
        x(iB2);
    }

    public final void x(int i10) throws A {
        if (this.f14768a.b() != i10) {
            throw A.e();
        }
    }

    public final void y(int i10) throws A.a {
        if ((this.f14769b & 7) != i10) {
            throw A.b();
        }
    }

    public final boolean z() {
        int i10;
        AbstractC1448j abstractC1448j = this.f14768a;
        if (abstractC1448j.c() || (i10 = this.f14769b) == this.f14770c) {
            return false;
        }
        return abstractC1448j.y(i10);
    }
}
