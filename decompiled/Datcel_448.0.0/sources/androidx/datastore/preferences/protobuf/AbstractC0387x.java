package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0387x extends AbstractC0365a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0387x> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected e0 unknownFields;

    public AbstractC0387x() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = e0.f8946f;
    }

    public static AbstractC0387x d(Class cls) {
        AbstractC0387x abstractC0387x = defaultInstanceMap.get(cls);
        if (abstractC0387x == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0387x = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC0387x != null) {
            return abstractC0387x;
        }
        AbstractC0387x abstractC0387x2 = (AbstractC0387x) ((AbstractC0387x) k0.d(cls)).c(6);
        if (abstractC0387x2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0387x2);
        return abstractC0387x2;
    }

    public static Object e(Method method, AbstractC0365a abstractC0365a, Object... objArr) {
        try {
            return method.invoke(abstractC0365a, objArr);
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

    public static final boolean f(AbstractC0387x abstractC0387x, boolean z8) {
        byte byteValue = ((Byte) abstractC0387x.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        U u6 = U.f8909c;
        u6.getClass();
        boolean c3 = u6.a(abstractC0387x.getClass()).c(abstractC0387x);
        if (z8) {
            abstractC0387x.c(2);
        }
        return c3;
    }

    public static void j(Class cls, AbstractC0387x abstractC0387x) {
        abstractC0387x.h();
        defaultInstanceMap.put(cls, abstractC0387x);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365a
    public final int a(X x8) {
        int h9;
        int h10;
        if (g()) {
            if (x8 == null) {
                U u6 = U.f8909c;
                u6.getClass();
                h10 = u6.a(getClass()).h(this);
            } else {
                h10 = x8.h(this);
            }
            if (h10 >= 0) {
                return h10;
            }
            throw new IllegalStateException(h.e.i(h10, "serialized size must be non-negative, was "));
        }
        int i9 = this.memoizedSerializedSize;
        if ((i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) != Integer.MAX_VALUE) {
            return i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        if (x8 == null) {
            U u9 = U.f8909c;
            u9.getClass();
            h9 = u9.a(getClass()).h(this);
        } else {
            h9 = x8.h(this);
        }
        k(h9);
        return h9;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365a
    public final void b(C0378n c0378n) {
        U u6 = U.f8909c;
        u6.getClass();
        X a2 = u6.a(getClass());
        G g2 = c0378n.f8990e;
        if (g2 == null) {
            g2 = new G(c0378n);
        }
        a2.d(this, g2);
    }

    public abstract Object c(int i9);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U u6 = U.f8909c;
        u6.getClass();
        return u6.a(getClass()).f(this, (AbstractC0387x) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final int hashCode() {
        if (g()) {
            U u6 = U.f8909c;
            u6.getClass();
            return u6.a(getClass()).e(this);
        }
        if (this.memoizedHashCode == 0) {
            U u9 = U.f8909c;
            u9.getClass();
            this.memoizedHashCode = u9.a(getClass()).e(this);
        }
        return this.memoizedHashCode;
    }

    public final AbstractC0387x i() {
        return (AbstractC0387x) c(4);
    }

    public final void k(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException(h.e.i(i9, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = N.f8890a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        N.c(this, sb, 0);
        return sb.toString();
    }
}
