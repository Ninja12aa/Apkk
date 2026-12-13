package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0376l;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0607x extends AbstractC0585a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0607x> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected g0 unknownFields;

    public AbstractC0607x() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g0.f10861f;
    }

    public static void g(AbstractC0607x abstractC0607x) {
        if (!m(abstractC0607x, true)) {
            throw new D(new f0().getMessage());
        }
    }

    public static AbstractC0607x j(Class cls) {
        AbstractC0607x abstractC0607x = defaultInstanceMap.get(cls);
        if (abstractC0607x == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0607x = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC0607x != null) {
            return abstractC0607x;
        }
        AbstractC0607x a2 = ((AbstractC0607x) p0.b(cls)).a();
        if (a2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, a2);
        return a2;
    }

    public static Object l(Method method, AbstractC0585a abstractC0585a, Object... objArr) {
        try {
            return method.invoke(abstractC0585a, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean m(AbstractC0607x abstractC0607x, boolean z8) {
        byte byteValue = ((Byte) abstractC0607x.i(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        a0 a0Var = a0.f10838c;
        a0Var.getClass();
        boolean c3 = a0Var.a(abstractC0607x.getClass()).c(abstractC0607x);
        if (z8) {
            abstractC0607x.i(2);
        }
        return c3;
    }

    public static AbstractC0607x r(AbstractC0607x abstractC0607x, AbstractC0593i abstractC0593i, C0600p c0600p) {
        C0592h c0592h = (C0592h) abstractC0593i;
        C0594j h9 = E4.e.h(c0592h.f10867d, c0592h.z(), c0592h.size(), true);
        AbstractC0607x s5 = s(abstractC0607x, h9, c0600p);
        h9.b(0);
        g(s5);
        return s5;
    }

    public static AbstractC0607x s(AbstractC0607x abstractC0607x, E4.e eVar, C0600p c0600p) {
        AbstractC0607x q4 = abstractC0607x.q();
        try {
            a0 a0Var = a0.f10838c;
            a0Var.getClass();
            d0 a2 = a0Var.a(q4.getClass());
            C0376l c0376l = (C0376l) eVar.f2060b;
            if (c0376l == null) {
                c0376l = new C0376l(eVar, (byte) 0);
            }
            a2.i(q4, c0376l, c0600p);
            a2.b(q4);
            return q4;
        } catch (D e9) {
            if (e9.f10794a) {
                throw new D(e9.getMessage(), e9);
            }
            throw e9;
        } catch (f0 e10) {
            throw new D(e10.getMessage());
        } catch (IOException e11) {
            if (e11.getCause() instanceof D) {
                throw ((D) e11.getCause());
            }
            throw new D(e11.getMessage(), e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof D) {
                throw ((D) e12.getCause());
            }
            throw e12;
        }
    }

    public static void t(Class cls, AbstractC0607x abstractC0607x) {
        abstractC0607x.o();
        defaultInstanceMap.put(cls, abstractC0607x);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0585a
    public final int b(d0 d0Var) {
        int d4;
        int d7;
        if (n()) {
            if (d0Var == null) {
                a0 a0Var = a0.f10838c;
                a0Var.getClass();
                d7 = a0Var.a(getClass()).d(this);
            } else {
                d7 = d0Var.d(this);
            }
            if (d7 >= 0) {
                return d7;
            }
            throw new IllegalStateException(h.e.i(d7, "serialized size must be non-negative, was "));
        }
        int i9 = this.memoizedSerializedSize;
        if ((i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) != Integer.MAX_VALUE) {
            return i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        if (d0Var == null) {
            a0 a0Var2 = a0.f10838c;
            a0Var2.getClass();
            d4 = a0Var2.a(getClass()).d(this);
        } else {
            d4 = d0Var.d(this);
        }
        u(d4);
        return d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a0 a0Var = a0.f10838c;
        a0Var.getClass();
        return a0Var.a(getClass()).f(this, (AbstractC0607x) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0585a
    public final void f(C0596l c0596l) {
        a0 a0Var = a0.f10838c;
        a0Var.getClass();
        d0 a2 = a0Var.a(getClass());
        M m = c0596l.f10891c;
        if (m == null) {
            m = new M(c0596l);
        }
        a2.g(this, m);
    }

    public final AbstractC0605v h() {
        return (AbstractC0605v) i(5);
    }

    public final int hashCode() {
        if (n()) {
            a0 a0Var = a0.f10838c;
            a0Var.getClass();
            return a0Var.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            a0 a0Var2 = a0.f10838c;
            a0Var2.getClass();
            this.memoizedHashCode = a0Var2.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public abstract Object i(int i9);

    @Override // com.google.crypto.tink.shaded.protobuf.S
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final AbstractC0607x a() {
        return (AbstractC0607x) i(6);
    }

    public final boolean n() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void o() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0585a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC0605v d() {
        return (AbstractC0605v) i(5);
    }

    public final AbstractC0607x q() {
        return (AbstractC0607x) i(4);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = T.f10818a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        T.c(this, sb, 0);
        return sb.toString();
    }

    public final void u(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException(h.e.i(i9, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final AbstractC0605v v() {
        AbstractC0605v abstractC0605v = (AbstractC0605v) i(5);
        if (!abstractC0605v.f10918a.equals(this)) {
            abstractC0605v.e();
            AbstractC0605v.f(abstractC0605v.f10919b, this);
        }
        return abstractC0605v;
    }
}
