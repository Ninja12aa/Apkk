package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2418k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2417j f21339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21342d = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$a */
    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21343a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f21343a = iArr;
            try {
                iArr[WireFormat$FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21343a[WireFormat$FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21343a[WireFormat$FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21343a[WireFormat$FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21343a[WireFormat$FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21343a[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21343a[WireFormat$FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21343a[WireFormat$FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21343a[WireFormat$FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21343a[WireFormat$FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21343a[WireFormat$FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21343a[WireFormat$FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21343a[WireFormat$FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21343a[WireFormat$FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21343a[WireFormat$FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21343a[WireFormat$FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21343a[WireFormat$FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C2418k(AbstractC2417j abstractC2417j) {
        C2432z.a(abstractC2417j, "input");
        this.f21339a = abstractC2417j;
        abstractC2417j.f21322e = this;
    }

    public static void A(int i10) throws A {
        if ((i10 & 3) != 0) {
            throw A.f();
        }
    }

    public static void B(int i10) throws A {
        if ((i10 & 7) != 0) {
            throw A.f();
        }
    }

    public static C2418k a(AbstractC2417j abstractC2417j) {
        C2418k c2418k = abstractC2417j.f21322e;
        return c2418k != null ? c2418k : new C2418k(abstractC2417j);
    }

    public final int b() {
        int i10 = this.f21342d;
        if (i10 != 0) {
            this.f21340b = i10;
            this.f21342d = 0;
        } else {
            this.f21340b = this.f21339a.x();
        }
        int i11 = this.f21340b;
        if (i11 == 0 || i11 == this.f21341c) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    public final <T> void c(T t10, e0<T> e0Var, C2424q c2424q) {
        int i10 = this.f21341c;
        this.f21341c = ((this.f21340b >>> 3) << 3) | 4;
        try {
            e0Var.i(t10, this, c2424q);
            if (this.f21340b != this.f21341c) {
                throw A.f();
            }
            this.f21341c = i10;
        } catch (Throwable th) {
            this.f21341c = i10;
            throw th;
        }
    }

    public final <T> void d(T t10, e0<T> e0Var, C2424q c2424q) throws A {
        AbstractC2417j abstractC2417j = this.f21339a;
        int iY = abstractC2417j.y();
        if (abstractC2417j.f21318a + abstractC2417j.f21319b >= abstractC2417j.f21320c) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iH = abstractC2417j.h(iY);
        abstractC2417j.f21318a++;
        e0Var.i(t10, this, c2424q);
        abstractC2417j.a(0);
        abstractC2417j.f21318a--;
        abstractC2417j.g(iH);
    }

    public final void e(List<Boolean> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2413f;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC2417j.i()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Boolean.valueOf(abstractC2417j.i()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        C2413f c2413f = (C2413f) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                c2413f.c(abstractC2417j.i());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            c2413f.c(abstractC2417j.i());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final AbstractC2416i f() throws A.a {
        y(2);
        return this.f21339a.j();
    }

    public final void g(List<AbstractC2416i> list) throws A.a {
        int iX;
        if ((this.f21340b & 7) != 2) {
            throw A.c();
        }
        do {
            list.add(f());
            AbstractC2417j abstractC2417j = this.f21339a;
            if (abstractC2417j.e()) {
                return;
            } else {
                iX = abstractC2417j.x();
            }
        } while (iX == this.f21340b);
        this.f21342d = iX;
    }

    public final void h(List<Double> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2421n;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC2417j.k()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iY = abstractC2417j.y();
            B(iY);
            int iD = abstractC2417j.d() + iY;
            do {
                list.add(Double.valueOf(abstractC2417j.k()));
            } while (abstractC2417j.d() < iD);
            return;
        }
        C2421n c2421n = (C2421n) list;
        int i11 = this.f21340b & 7;
        if (i11 == 1) {
            do {
                c2421n.c(abstractC2417j.k());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iY2 = abstractC2417j.y();
        B(iY2);
        int iD2 = abstractC2417j.d() + iY2;
        do {
            c2421n.c(abstractC2417j.k());
        } while (abstractC2417j.d() < iD2);
    }

    public final void i(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2417j.l()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Integer.valueOf(abstractC2417j.l()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                c2431y.c(abstractC2417j.l());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            c2431y.c(abstractC2417j.l());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final Object j(WireFormat$FieldType wireFormat$FieldType, Class<?> cls, C2424q c2424q) throws A.a {
        int i10 = a.f21343a[wireFormat$FieldType.ordinal()];
        AbstractC2417j abstractC2417j = this.f21339a;
        switch (i10) {
            case 1:
                y(0);
                return Boolean.valueOf(abstractC2417j.i());
            case 2:
                return f();
            case 3:
                y(1);
                return Double.valueOf(abstractC2417j.k());
            case 4:
                y(0);
                return Integer.valueOf(abstractC2417j.l());
            case 5:
                y(5);
                return Integer.valueOf(abstractC2417j.m());
            case 6:
                y(1);
                return Long.valueOf(abstractC2417j.n());
            case 7:
                y(5);
                return Float.valueOf(abstractC2417j.o());
            case 8:
                y(0);
                return Integer.valueOf(abstractC2417j.p());
            case 9:
                y(0);
                return Long.valueOf(abstractC2417j.q());
            case 10:
                return p(cls, c2424q);
            case 11:
                y(5);
                return Integer.valueOf(abstractC2417j.r());
            case 12:
                y(1);
                return Long.valueOf(abstractC2417j.s());
            case 13:
                y(0);
                return Integer.valueOf(abstractC2417j.t());
            case 14:
                y(0);
                return Long.valueOf(abstractC2417j.u());
            case 15:
                y(2);
                return abstractC2417j.w();
            case 16:
                y(0);
                return Integer.valueOf(abstractC2417j.y());
            case 17:
                y(0);
                return Long.valueOf(abstractC2417j.z());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void k(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 2) {
                int iY = abstractC2417j.y();
                A(iY);
                int iD = abstractC2417j.d() + iY;
                do {
                    list.add(Integer.valueOf(abstractC2417j.m()));
                } while (abstractC2417j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2417j.m()));
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX = abstractC2417j.x();
                }
            } while (iX == this.f21340b);
            this.f21342d = iX;
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 2) {
            int iY2 = abstractC2417j.y();
            A(iY2);
            int iD2 = abstractC2417j.d() + iY2;
            do {
                c2431y.c(abstractC2417j.m());
            } while (abstractC2417j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2431y.c(abstractC2417j.m());
            if (abstractC2417j.e()) {
                return;
            } else {
                iX2 = abstractC2417j.x();
            }
        } while (iX2 == this.f21340b);
        this.f21342d = iX2;
    }

    public final void l(List<Long> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof H;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2417j.n()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iY = abstractC2417j.y();
            B(iY);
            int iD = abstractC2417j.d() + iY;
            do {
                list.add(Long.valueOf(abstractC2417j.n()));
            } while (abstractC2417j.d() < iD);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f21340b & 7;
        if (i11 == 1) {
            do {
                h10.c(abstractC2417j.n());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iY2 = abstractC2417j.y();
        B(iY2);
        int iD2 = abstractC2417j.d() + iY2;
        do {
            h10.c(abstractC2417j.n());
        } while (abstractC2417j.d() < iD2);
    }

    public final void m(List<Float> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2429w;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 2) {
                int iY = abstractC2417j.y();
                A(iY);
                int iD = abstractC2417j.d() + iY;
                do {
                    list.add(Float.valueOf(abstractC2417j.o()));
                } while (abstractC2417j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Float.valueOf(abstractC2417j.o()));
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX = abstractC2417j.x();
                }
            } while (iX == this.f21340b);
            this.f21342d = iX;
            return;
        }
        C2429w c2429w = (C2429w) list;
        int i11 = this.f21340b & 7;
        if (i11 == 2) {
            int iY2 = abstractC2417j.y();
            A(iY2);
            int iD2 = abstractC2417j.d() + iY2;
            do {
                c2429w.c(abstractC2417j.o());
            } while (abstractC2417j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2429w.c(abstractC2417j.o());
            if (abstractC2417j.e()) {
                return;
            } else {
                iX2 = abstractC2417j.x();
            }
        } while (iX2 == this.f21340b);
        this.f21342d = iX2;
    }

    public final void n(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2417j.p()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Integer.valueOf(abstractC2417j.p()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                c2431y.c(abstractC2417j.p());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            c2431y.c(abstractC2417j.p());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final void o(List<Long> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof H;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2417j.q()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Long.valueOf(abstractC2417j.q()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC2417j.q());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            h10.c(abstractC2417j.q());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final <T> T p(Class<T> cls, C2424q c2424q) throws A {
        y(2);
        e0<T> e0VarA = b0.f21257c.a(cls);
        T tB = e0VarA.b();
        d(tB, e0VarA, c2424q);
        e0VarA.c(tB);
        return tB;
    }

    public final void q(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 2) {
                int iY = abstractC2417j.y();
                A(iY);
                int iD = abstractC2417j.d() + iY;
                do {
                    list.add(Integer.valueOf(abstractC2417j.r()));
                } while (abstractC2417j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2417j.r()));
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX = abstractC2417j.x();
                }
            } while (iX == this.f21340b);
            this.f21342d = iX;
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 2) {
            int iY2 = abstractC2417j.y();
            A(iY2);
            int iD2 = abstractC2417j.d() + iY2;
            do {
                c2431y.c(abstractC2417j.r());
            } while (abstractC2417j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2431y.c(abstractC2417j.r());
            if (abstractC2417j.e()) {
                return;
            } else {
                iX2 = abstractC2417j.x();
            }
        } while (iX2 == this.f21340b);
        this.f21342d = iX2;
    }

    public final void r(List<Long> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof H;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2417j.s()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iY = abstractC2417j.y();
            B(iY);
            int iD = abstractC2417j.d() + iY;
            do {
                list.add(Long.valueOf(abstractC2417j.s()));
            } while (abstractC2417j.d() < iD);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f21340b & 7;
        if (i11 == 1) {
            do {
                h10.c(abstractC2417j.s());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iY2 = abstractC2417j.y();
        B(iY2);
        int iD2 = abstractC2417j.d() + iY2;
        do {
            h10.c(abstractC2417j.s());
        } while (abstractC2417j.d() < iD2);
    }

    public final void s(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2417j.t()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Integer.valueOf(abstractC2417j.t()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                c2431y.c(abstractC2417j.t());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            c2431y.c(abstractC2417j.t());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final void t(List<Long> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof H;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2417j.u()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Long.valueOf(abstractC2417j.u()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC2417j.u());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            h10.c(abstractC2417j.u());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final void u(List<String> list, boolean z10) throws A.a {
        String strV;
        int iX;
        int iX2;
        if ((this.f21340b & 7) != 2) {
            throw A.c();
        }
        boolean z11 = list instanceof D;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (z11 && !z10) {
            D d10 = (D) list;
            do {
                f();
                d10.n();
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        do {
            if (z10) {
                y(2);
                strV = abstractC2417j.w();
            } else {
                y(2);
                strV = abstractC2417j.v();
            }
            list.add(strV);
            if (abstractC2417j.e()) {
                return;
            } else {
                iX = abstractC2417j.x();
            }
        } while (iX == this.f21340b);
        this.f21342d = iX;
    }

    public final void v(List<Integer> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof C2431y;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2417j.y()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Integer.valueOf(abstractC2417j.y()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        C2431y c2431y = (C2431y) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                c2431y.c(abstractC2417j.y());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            c2431y.c(abstractC2417j.y());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final void w(List<Long> list) throws A {
        int iX;
        int iX2;
        boolean z10 = list instanceof H;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (!z10) {
            int i10 = this.f21340b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2417j.z()));
                    if (abstractC2417j.e()) {
                        return;
                    } else {
                        iX = abstractC2417j.x();
                    }
                } while (iX == this.f21340b);
                this.f21342d = iX;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2417j.d() + abstractC2417j.y();
            do {
                list.add(Long.valueOf(abstractC2417j.z()));
            } while (abstractC2417j.d() < iD);
            x(iD);
            return;
        }
        H h10 = (H) list;
        int i11 = this.f21340b & 7;
        if (i11 == 0) {
            do {
                h10.c(abstractC2417j.z());
                if (abstractC2417j.e()) {
                    return;
                } else {
                    iX2 = abstractC2417j.x();
                }
            } while (iX2 == this.f21340b);
            this.f21342d = iX2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2417j.d() + abstractC2417j.y();
        do {
            h10.c(abstractC2417j.z());
        } while (abstractC2417j.d() < iD2);
        x(iD2);
    }

    public final void x(int i10) throws A {
        if (this.f21339a.d() != i10) {
            throw A.g();
        }
    }

    public final void y(int i10) throws A.a {
        if ((this.f21340b & 7) != i10) {
            throw A.c();
        }
    }

    public final boolean z() {
        int i10;
        AbstractC2417j abstractC2417j = this.f21339a;
        if (abstractC2417j.e() || (i10 = this.f21340b) == this.f21341c) {
            return false;
        }
        return abstractC2417j.A(i10);
    }
}
