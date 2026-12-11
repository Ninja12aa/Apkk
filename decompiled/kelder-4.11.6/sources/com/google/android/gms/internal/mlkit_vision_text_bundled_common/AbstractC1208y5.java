package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.y5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1208y5 extends AbstractC1032b5 {
    private static final Map zbb = new ConcurrentHashMap();
    protected C1049d6 zbc;
    private int zbd;

    public AbstractC1208y5() {
        this.zba = 0;
        this.zbd = -1;
        this.zbc = C1049d6.f7857f;
    }

    public static void d(Class cls, AbstractC1208y5 abstractC1208y5) {
        abstractC1208y5.c();
        zbb.put(cls, abstractC1208y5);
    }

    public static final boolean f(AbstractC1208y5 abstractC1208y5, boolean z2) {
        byte byteValue = ((Byte) abstractC1208y5.i(1, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c6 = U5.f7778c.a(abstractC1208y5.getClass()).c(abstractC1208y5);
        if (z2) {
            abstractC1208y5.i(2, true == c6 ? abstractC1208y5 : null);
        }
        return c6;
    }

    public static AbstractC1208y5 l(Class cls) {
        Map map = zbb;
        AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) map.get(cls);
        if (abstractC1208y5 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1208y5 = (AbstractC1208y5) map.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (abstractC1208y5 != null) {
            return abstractC1208y5;
        }
        AbstractC1208y5 abstractC1208y52 = (AbstractC1208y5) ((AbstractC1208y5) AbstractC1089i6.f(cls)).i(6, null);
        if (abstractC1208y52 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC1208y52);
        return abstractC1208y52;
    }

    public static AbstractC1208y5 m(AbstractC1208y5 abstractC1208y5, byte[] bArr, C1120m5 c1120m5) {
        int length = bArr.length;
        if (length != 0) {
            AbstractC1208y5 abstractC1208y52 = (AbstractC1208y5) abstractC1208y5.i(4, null);
            try {
                X5 a3 = U5.f7778c.a(abstractC1208y52.getClass());
                a3.d(abstractC1208y52, bArr, 0, length, new C1064f5(c1120m5));
                a3.f(abstractC1208y52);
                abstractC1208y5 = abstractC1208y52;
            } catch (H5 e6) {
                throw e6;
            } catch (C1041c6 e7) {
                throw new H5(e7.getMessage());
            } catch (IOException e8) {
                if (e8.getCause() instanceof H5) {
                    throw ((H5) e8.getCause());
                }
                throw new H5(e8.getMessage(), e8);
            } catch (IndexOutOfBoundsException unused) {
                throw new H5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC1208y5 == null || f(abstractC1208y5, true)) {
            return abstractC1208y5;
        }
        throw new H5(new C1041c6().getMessage());
    }

    public static Object n(Method method, AbstractC1032b5 abstractC1032b5, Object... objArr) {
        try {
            return method.invoke(abstractC1032b5, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1032b5
    public final int a(X5 x52) {
        if (g()) {
            int g2 = x52.g(this);
            if (g2 >= 0) {
                return g2;
            }
            throw new IllegalStateException(android.support.v4.media.session.a.l(g2, "serialized size must be non-negative, was "));
        }
        int i5 = this.zbd & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int g6 = x52.g(this);
        if (g6 < 0) {
            throw new IllegalStateException(android.support.v4.media.session.a.l(g6, "serialized size must be non-negative, was "));
        }
        this.zbd = (this.zbd & Integer.MIN_VALUE) | g6;
        return g6;
    }

    public final void c() {
        this.zbd &= Integer.MAX_VALUE;
    }

    public final void e() {
        this.zbd = (this.zbd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return U5.f7778c.a(getClass()).a(this, (AbstractC1208y5) obj);
    }

    public final boolean g() {
        return (this.zbd & Integer.MIN_VALUE) != 0;
    }

    public final void h(C1104k5 c1104k5) {
        X5 a3 = U5.f7778c.a(getClass());
        L5 l52 = c1104k5.f7897a;
        if (l52 == null) {
            l52 = new L5(c1104k5);
        }
        a3.h(this, l52);
    }

    public final int hashCode() {
        if (g()) {
            return U5.f7778c.a(getClass()).b(this);
        }
        int i5 = this.zba;
        if (i5 != 0) {
            return i5;
        }
        int b2 = U5.f7778c.a(getClass()).b(this);
        this.zba = b2;
        return b2;
    }

    public abstract Object i(int i5, AbstractC1208y5 abstractC1208y5);

    public final int j() {
        if (g()) {
            int g2 = U5.f7778c.a(getClass()).g(this);
            if (g2 >= 0) {
                return g2;
            }
            throw new IllegalStateException(android.support.v4.media.session.a.l(g2, "serialized size must be non-negative, was "));
        }
        int i5 = this.zbd & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int g6 = U5.f7778c.a(getClass()).g(this);
        if (g6 < 0) {
            throw new IllegalStateException(android.support.v4.media.session.a.l(g6, "serialized size must be non-negative, was "));
        }
        this.zbd = (this.zbd & Integer.MIN_VALUE) | g6;
        return g6;
    }

    public final AbstractC1173t5 k() {
        return (AbstractC1173t5) i(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = Q5.f7759a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        Q5.c(this, sb, 0);
        return sb.toString();
    }
}
