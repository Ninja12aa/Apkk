package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class B extends AbstractC0678a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, B> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected j0 unknownFields;

    public B() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = j0.f5930f;
    }

    public static B d(Class cls) {
        B b6 = defaultInstanceMap.get(cls);
        if (b6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b6 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (b6 == null) {
            B b7 = (B) ((B) p0.d(cls)).c(A.GET_DEFAULT_INSTANCE);
            if (b7 != null) {
                defaultInstanceMap.put(cls, b7);
                return b7;
            }
            throw new IllegalStateException();
        }
        return b6;
    }

    public static Object e(Method method, B b6, Object... objArr) {
        try {
            return method.invoke(b6, objArr);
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

    public static final boolean f(B b6, boolean z3) {
        byte byteValue = ((Byte) b6.c(A.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        Z z4 = Z.f5873c;
        z4.getClass();
        boolean c6 = z4.a(b6.getClass()).c(b6);
        if (z3) {
            b6.c(A.SET_MEMOIZED_IS_INITIALIZED);
        }
        return c6;
    }

    public static void j(Class cls, B b6) {
        b6.h();
        defaultInstanceMap.put(cls, b6);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0678a
    public final int a(c0 c0Var) {
        int i6;
        int i7;
        if (g()) {
            if (c0Var == null) {
                Z z3 = Z.f5873c;
                z3.getClass();
                i7 = z3.a(getClass()).i(this);
            } else {
                i7 = c0Var.i(this);
            }
            if (i7 >= 0) {
                return i7;
            }
            throw new IllegalStateException(AbstractC0025m0.i(i7, "serialized size must be non-negative, was "));
        }
        int i8 = this.memoizedSerializedSize;
        if ((i8 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i8 & Integer.MAX_VALUE;
        }
        if (c0Var == null) {
            Z z4 = Z.f5873c;
            z4.getClass();
            i6 = z4.a(getClass()).i(this);
        } else {
            i6 = c0Var.i(this);
        }
        k(i6);
        return i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0678a
    public final void b(C0691n c0691n) {
        Z z3 = Z.f5873c;
        z3.getClass();
        c0 a6 = z3.a(getClass());
        K k6 = c0691n.f5944a;
        if (k6 == null) {
            k6 = new K(c0691n);
        }
        a6.e(this, k6);
    }

    public abstract Object c(A a6);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Z z3 = Z.f5873c;
        z3.getClass();
        return z3.a(getClass()).g(this, (B) obj);
    }

    public final boolean g() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            Z z3 = Z.f5873c;
            z3.getClass();
            return z3.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            Z z4 = Z.f5873c;
            z4.getClass();
            this.memoizedHashCode = z4.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    public final B i() {
        return (B) c(A.NEW_MUTABLE_INSTANCE);
    }

    public final void k(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(AbstractC0025m0.i(i6, "serialized size must be non-negative, was "));
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = S.f5853a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        S.c(this, sb, 0);
        return sb.toString();
    }
}
