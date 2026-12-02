package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import androidx.datastore.preferences.protobuf.AbstractC0687j;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class A extends AbstractC0873a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, A> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected l0 unknownFields;

    public A() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = l0.f7048f;
    }

    public static void g(A a6) {
        if (m(a6, true)) {
        } else {
            throw new IOException(new j0().getMessage());
        }
    }

    public static A j(Class cls) {
        A a6 = defaultInstanceMap.get(cls);
        if (a6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a6 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (a6 == null) {
            A a7 = ((A) u0.b(cls)).a();
            if (a7 != null) {
                defaultInstanceMap.put(cls, a7);
                return a7;
            }
            throw new IllegalStateException();
        }
        return a6;
    }

    public static Object l(Method method, A a6, Object... objArr) {
        try {
            return method.invoke(a6, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean m(A a6, boolean z3) {
        byte byteValue = ((Byte) a6.i(EnumC0897z.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        e0 e0Var = e0.f7004c;
        e0Var.getClass();
        boolean c6 = e0Var.a(a6.getClass()).c(a6);
        if (z3) {
            a6.i(EnumC0897z.SET_MEMOIZED_IS_INITIALIZED);
        }
        return c6;
    }

    public static A r(A a6, AbstractC0880h abstractC0880h, C0888p c0888p) {
        C0879g c0879g = (C0879g) abstractC0880h;
        C0881i h6 = AbstractC0687j.h(c0879g.f7012Q, c0879g.i(), c0879g.size(), true);
        A s6 = s(a6, h6, c0888p);
        h6.b(0);
        g(s6);
        return s6;
    }

    public static A s(A a6, AbstractC0687j abstractC0687j, C0888p c0888p) {
        A q6 = a6.q();
        try {
            e0 e0Var = e0.f7004c;
            e0Var.getClass();
            h0 a7 = e0Var.a(q6.getClass());
            C0883k c0883k = (C0883k) abstractC0687j.f5929b;
            if (c0883k == null) {
                c0883k = new C0883k(abstractC0687j);
            }
            a7.f(q6, c0883k, c0888p);
            a7.b(q6);
            return q6;
        } catch (G e5) {
            if (e5.f6967H) {
                throw new IOException(e5.getMessage(), e5);
            }
            throw e5;
        } catch (j0 e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            if (e7.getCause() instanceof G) {
                throw ((G) e7.getCause());
            }
            throw new IOException(e7.getMessage(), e7);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof G) {
                throw ((G) e8.getCause());
            }
            throw e8;
        }
    }

    public static void t(Class cls, A a6) {
        a6.o();
        defaultInstanceMap.put(cls, a6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0873a
    public final int b(h0 h0Var) {
        int e5;
        int e6;
        if (n()) {
            if (h0Var == null) {
                e0 e0Var = e0.f7004c;
                e0Var.getClass();
                e6 = e0Var.a(getClass()).e(this);
            } else {
                e6 = h0Var.e(this);
            }
            if (e6 >= 0) {
                return e6;
            }
            throw new IllegalStateException(AbstractC0025m0.i(e6, "serialized size must be non-negative, was "));
        }
        int i6 = this.memoizedSerializedSize;
        if ((i6 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i6 & Integer.MAX_VALUE;
        }
        if (h0Var == null) {
            e0 e0Var2 = e0.f7004c;
            e0Var2.getClass();
            e5 = e0Var2.a(getClass()).e(this);
        } else {
            e5 = h0Var.e(this);
        }
        u(e5);
        return e5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e0 e0Var = e0.f7004c;
        e0Var.getClass();
        return e0Var.a(getClass()).g(this, (A) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0873a
    public final void f(C0884l c0884l) {
        e0 e0Var = e0.f7004c;
        e0Var.getClass();
        h0 a6 = e0Var.a(getClass());
        P p6 = c0884l.f7044a;
        if (p6 == null) {
            p6 = new P(c0884l);
        }
        a6.h(this, p6);
    }

    public final AbstractC0895x h() {
        return (AbstractC0895x) i(EnumC0897z.NEW_BUILDER);
    }

    public final int hashCode() {
        if (n()) {
            e0 e0Var = e0.f7004c;
            e0Var.getClass();
            return e0Var.a(getClass()).j(this);
        }
        if (this.memoizedHashCode == 0) {
            e0 e0Var2 = e0.f7004c;
            e0Var2.getClass();
            this.memoizedHashCode = e0Var2.a(getClass()).j(this);
        }
        return this.memoizedHashCode;
    }

    public abstract Object i(EnumC0897z enumC0897z);

    @Override // com.google.crypto.tink.shaded.protobuf.V
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final A a() {
        return (A) i(EnumC0897z.GET_DEFAULT_INSTANCE);
    }

    public final boolean n() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void o() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0873a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC0895x d() {
        return (AbstractC0895x) i(EnumC0897z.NEW_BUILDER);
    }

    public final A q() {
        return (A) i(EnumC0897z.NEW_MUTABLE_INSTANCE);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = W.f6979a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        W.c(this, sb, 0);
        return sb.toString();
    }

    public final void u(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(AbstractC0025m0.i(i6, "serialized size must be non-negative, was "));
    }

    public final AbstractC0895x v() {
        AbstractC0895x abstractC0895x = (AbstractC0895x) i(EnumC0897z.NEW_BUILDER);
        if (!abstractC0895x.f7076H.equals(this)) {
            abstractC0895x.e();
            AbstractC0895x.f(abstractC0895x.f7077L, this);
        }
        return abstractC0895x;
    }
}
