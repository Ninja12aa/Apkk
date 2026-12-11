package com.google.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1251s extends F0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f8409d = Logger.getLogger(AbstractC1251s.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f8410e = R0.f8294e;

    /* renamed from: c, reason: collision with root package name */
    public C1229g0 f8411c;

    public static int A(AbstractC1236k abstractC1236k) {
        int size = abstractC1236k.size();
        return E(size) + size;
    }

    public static int B(int i5) {
        if (i5 >= 0) {
            return E(i5);
        }
        return 10;
    }

    public static int C(String str) {
        int length;
        try {
            length = U0.b(str);
        } catch (T0 unused) {
            length = str.getBytes(V.f8300a).length;
        }
        return E(length) + length;
    }

    public static int D(int i5) {
        return E(i5 << 3);
    }

    public static int E(int i5) {
        if ((i5 & (-128)) == 0) {
            return 1;
        }
        if ((i5 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i5) == 0) {
            return 3;
        }
        return (i5 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int F(long j) {
        int i5;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i5 = 6;
        } else {
            i5 = 2;
        }
        if (((-2097152) & j) != 0) {
            i5 += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i5 + 1 : i5;
    }

    public static int z(int i5, AbstractC1236k abstractC1236k) {
        return A(abstractC1236k) + D(i5);
    }

    public final void G(String str, T0 t02) {
        f8409d.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) t02);
        byte[] bytes = str.getBytes(V.f8300a);
        try {
            Y(bytes.length);
            y(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e6) {
            throw new C1248q(e6);
        }
    }

    public abstract void H(byte b2);

    public abstract void I(int i5, boolean z2);

    public abstract void J(byte[] bArr, int i5);

    public abstract void K(int i5, AbstractC1236k abstractC1236k);

    public abstract void L(AbstractC1236k abstractC1236k);

    public abstract void M(int i5, int i6);

    public abstract void N(int i5);

    public abstract void O(int i5, long j);

    public abstract void P(long j);

    public abstract void Q(int i5, int i6);

    public abstract void R(int i5);

    public abstract void S(int i5, InterfaceC1245o0 interfaceC1245o0, A0 a02);

    public abstract void T(InterfaceC1245o0 interfaceC1245o0);

    public abstract void U(int i5, String str);

    public abstract void V(String str);

    public abstract void W(int i5, int i6);

    public abstract void X(int i5, int i6);

    public abstract void Y(int i5);

    public abstract void Z(int i5, long j);

    public abstract void a0(long j);
}
