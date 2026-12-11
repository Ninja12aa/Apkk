package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0641y extends AbstractC0618a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0641y> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected f0 unknownFields;

    public AbstractC0641y() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = f0.f5730f;
    }

    public static AbstractC0641y d(Class cls) {
        AbstractC0641y abstractC0641y = defaultInstanceMap.get(cls);
        if (abstractC0641y == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0641y = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (abstractC0641y != null) {
            return abstractC0641y;
        }
        AbstractC0641y abstractC0641y2 = (AbstractC0641y) ((AbstractC0641y) l0.d(cls)).c(6);
        if (abstractC0641y2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0641y2);
        return abstractC0641y2;
    }

    public static Object e(Method method, AbstractC0618a abstractC0618a, Object... objArr) {
        try {
            return method.invoke(abstractC0618a, objArr);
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

    public static final boolean f(AbstractC0641y abstractC0641y, boolean z2) {
        byte byteValue = ((Byte) abstractC0641y.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        V v3 = V.f5691c;
        v3.getClass();
        boolean c6 = v3.a(abstractC0641y.getClass()).c(abstractC0641y);
        if (z2) {
            abstractC0641y.c(2);
        }
        return c6;
    }

    public static void j(Class cls, AbstractC0641y abstractC0641y) {
        abstractC0641y.h();
        defaultInstanceMap.put(cls, abstractC0641y);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0618a
    public final int a(Y y6) {
        int i5;
        int i6;
        if (g()) {
            if (y6 == null) {
                V v3 = V.f5691c;
                v3.getClass();
                i6 = v3.a(getClass()).i(this);
            } else {
                i6 = y6.i(this);
            }
            if (i6 >= 0) {
                return i6;
            }
            throw new IllegalStateException(android.support.v4.media.session.a.l(i6, "serialized size must be non-negative, was "));
        }
        int i7 = this.memoizedSerializedSize;
        if ((i7 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i7 & Integer.MAX_VALUE;
        }
        if (y6 == null) {
            V v4 = V.f5691c;
            v4.getClass();
            i5 = v4.a(getClass()).i(this);
        } else {
            i5 = y6.i(this);
        }
        k(i5);
        return i5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0618a
    public final void b(C0632o c0632o) {
        V v3 = V.f5691c;
        v3.getClass();
        Y a3 = v3.a(getClass());
        H h6 = c0632o.f5773a;
        if (h6 == null) {
            h6 = new H(c0632o);
        }
        a3.e(this, h6);
    }

    public abstract Object c(int i5);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        V v3 = V.f5691c;
        v3.getClass();
        return v3.a(getClass()).g(this, (AbstractC0641y) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            V v3 = V.f5691c;
            v3.getClass();
            return v3.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            V v4 = V.f5691c;
            v4.getClass();
            this.memoizedHashCode = v4.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    public final AbstractC0641y i() {
        return (AbstractC0641y) c(4);
    }

    public final void k(int i5) {
        if (i5 < 0) {
            throw new IllegalStateException(android.support.v4.media.session.a.l(i5, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i5 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = O.f5671a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        O.c(this, sb, 0);
        return sb.toString();
    }
}
